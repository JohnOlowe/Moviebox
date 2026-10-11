/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http.cache;

import java.util.Comparator;

class RawHeaders$1
implements Comparator {
    RawHeaders$1() {
    }

    public int compare(String string2, String string3) {
        if (string2 == string3) {
            return 0;
        }
        if (string2 == null) {
            return -1;
        }
        if (string3 == null) {
            return 1;
        }
        return String.CASE_INSENSITIVE_ORDER.compare(string2, string3);
    }
}

