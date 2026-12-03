/* SPDX-License-Identifier: GPL-2.0-or-later */
package org.telegram.messenger.amegram;

import android.content.SharedPreferences;
import org.junit.Test;

import java.io.ByteArrayInputStream;
import java.lang.reflect.Proxy;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.*;

/** Storage-boundary tests with a preference double; actual Android disk tests are separate. */
public class AmeGramSettingsBackupTest {
    @Test
    public void exportUsesAnAllowlistInsteadOfEnumeratingPreferences() throws Exception {
        Store store = new Store();
        store.memory.put("oled_dark_background", true);
        store.memory.put("unrelated", "private-future-preference-fixture");
        String backup = new String(AmeGramBackup.encode(new AmeGramSettings(store.preferences).snapshot()), StandardCharsets.UTF_8);
        assertFalse(backup.contains("unrelated"));
        assertFalse(backup.contains("private-future-preference-fixture"));
        assertEquals(0, store.commits);
    }

    @Test
    public void restoresOnlyFieldsPresentInEachBackupVersion() throws Exception {
        Store store = new Store();
        store.memory.put("unrelated", "keep");
        AmeGramSettings settings = new AmeGramSettings(store.preferences);
        assertEquals(AmeGramAccent.DEFAULT, settings.accent());
        assertEquals(AmeGramTextSize.STANDARD, settings.textSize());
        assertFalse(settings.compactRows());
        settings.setAccent(AmeGramAccent.TEAL);
        settings.setReadingLayout(AmeGramTextSize.LARGE, true);
        byte[] legacy = AmeGramBackup.encode(new AmeGramBackup.Snapshot(true));
        assertTrue(settings.restore(AmeGramBackup.decode(new ByteArrayInputStream(legacy))));
        assertEquals(AmeGramAccent.TEAL, new AmeGramSettings(store.preferences).accent());
        assertTrue(settings.usesOledDarkBackground());
        assertEquals(AmeGramTextSize.LARGE, settings.textSize());
        assertTrue(settings.compactRows());
        assertTrue(settings.restore(new AmeGramBackup.Snapshot(true, AmeGramAccent.ROSE)));
        assertEquals(AmeGramAccent.ROSE.id, store.disk.get("accent"));
        assertTrue(new AmeGramSettings(store.preferences).usesOledDarkBackground());
        assertEquals(true, store.disk.get("oled_dark_background"));
        assertEquals(AmeGramTextSize.LARGE, settings.textSize());
        assertTrue(settings.compactRows());
        assertEquals("keep", store.memory.get("unrelated"));
        byte[] allSettings = AmeGramBackup.encode(settings.snapshot());
        assertTrue(settings.restore(new AmeGramBackup.Snapshot(
                false, AmeGramAccent.DEFAULT, AmeGramTextSize.STANDARD, false)));
        assertFalse(settings.usesOledDarkBackground());
        assertEquals(AmeGramAccent.DEFAULT, settings.accent());
        assertEquals(AmeGramTextSize.STANDARD, settings.textSize());
        assertFalse(settings.compactRows());
        assertTrue(settings.restore(AmeGramBackup.decode(new ByteArrayInputStream(allSettings))));
        assertEquals(AmeGramTextSize.LARGE.id, store.disk.get("text_size"));
        assertEquals(true, store.disk.get("compact_rows"));
        assertEquals(AmeGramAccent.ROSE, settings.accent());
        assertEquals("keep", store.memory.get("unrelated"));
        assertEquals(4, store.commits);
    }

    @Test
    public void failedDiskWriteIsReportedInsteadOfClaimingSuccess() {
        Store store = new Store();
        store.commitSucceeds = false;
        assertFalse(new AmeGramSettings(store.preferences).restore(new AmeGramBackup.Snapshot(true)));
        assertTrue(store.disk.isEmpty());
        assertEquals(1, store.commits);
    }

    private static final class Store {
        final Map<String, Object> memory = new HashMap<>();
        final Map<String, Object> disk = new HashMap<>();
        boolean commitSucceeds = true;
        int commits;
        final SharedPreferences preferences = (SharedPreferences) Proxy.newProxyInstance(
                SharedPreferences.class.getClassLoader(), new Class<?>[]{SharedPreferences.class}, (proxy, method, arguments) -> {
                    if (method.getName().equals("getBoolean") || method.getName().equals("getString")) {
                        return memory.getOrDefault(arguments[0], arguments[1]);
                    }
                    if (method.getName().equals("edit")) return editor();
                    throw new AssertionError("Unexpected preference access: " + method.getName());
                });

        private SharedPreferences.Editor editor() {
            Map<String, Object> pending = new HashMap<>();
            return (SharedPreferences.Editor) Proxy.newProxyInstance(SharedPreferences.Editor.class.getClassLoader(),
                    new Class<?>[]{SharedPreferences.Editor.class}, (proxy, method, arguments) -> {
                        if (method.getName().equals("putBoolean") || method.getName().equals("putString")) {
                            pending.put((String) arguments[0], arguments[1]);
                            return proxy;
                        }
                        if (method.getName().equals("apply")) {
                            memory.putAll(pending);
                            return null;
                        }
                        if (method.getName().equals("commit")) {
                            commits++;
                            memory.putAll(pending);
                            if (commitSucceeds) disk.putAll(memory);
                            return commitSucceeds;
                        }
                        throw new AssertionError("Unexpected editor operation: " + method.getName());
                    });
        }
    }
}
