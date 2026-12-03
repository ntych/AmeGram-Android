/* SPDX-License-Identifier: GPL-2.0-or-later
 * Copyright (c) 2026 Umi.
 */
package org.telegram.messenger.amegram;

/** Stable identifiers shared by local preferences and AmeBackup. */
public enum AmeGramAccent {
    PURPLE("purple"),
    BLUE("blue"),
    TEAL("teal"),
    ROSE("rose");

    public static final AmeGramAccent DEFAULT = PURPLE;
    public final String id;

    AmeGramAccent(String id) {
        this.id = id;
    }

    public static AmeGramAccent fromId(String id) {
        for (AmeGramAccent accent : values()) {
            if (accent.id.equals(id)) {
                return accent;
            }
        }
        return null;
    }
}
