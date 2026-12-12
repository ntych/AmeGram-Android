/* SPDX-License-Identifier: GPL-2.0-or-later
 * Copyright (c) 2026 Umi.
 */
package org.telegram.messenger.amegram;

/** Stable size presets. Android still applies the user's system font scale. */
public enum AmeGramTextSize {
    STANDARD("standard", 0),
    LARGE("large", 2),
    EXTRA_LARGE("extra_large", 4);

    public final String id;
    public final int extraSp;

    AmeGramTextSize(String id, int extraSp) {
        this.id = id;
        this.extraSp = extraSp;
    }

    public static AmeGramTextSize fromId(String id) {
        for (AmeGramTextSize size : values()) {
            if (size.id.equals(id)) {
                return size;
            }
        }
        return null;
    }
}
