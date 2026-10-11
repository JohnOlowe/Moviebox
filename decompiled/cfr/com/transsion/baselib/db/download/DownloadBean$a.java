/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.download;

import kotlin.jvm.internal.DefaultConstructorMarker;

public final class DownloadBean$a {
    private DownloadBean$a() {
    }

    public /* synthetic */ DownloadBean$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final int a(Integer n8) {
        int n9;
        int n10;
        int n11 = 1;
        int n12 = 2;
        if (n8 != null && (n10 = n8.intValue()) == n12) return n11;
        if (n8 != null && (n10 = n8.intValue()) == (n9 = 3)) {
            return n12;
        }
        if (n8 != null && (n12 = n8.intValue()) == n11) {
            return 4;
        }
        if (n8 != null && (n12 = n8.intValue()) == (n10 = 5)) {
            return n10;
        }
        if (n8 == null) return n11;
        int n13 = n8;
        if (n13 != (n12 = 6)) return n11;
        return n12;
    }

    public final boolean b(int n8) {
        int n9 = 2;
        n8 = n8 != n9 && n8 != (n9 = 3) && n8 != (n9 = 5) && n8 != (n9 = 6) ? 0 : 1;
        return n8 != 0;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final int c(Integer n8) {
        int n9;
        int n10;
        int n11;
        int n12 = 2;
        int n13 = 1;
        if (n8 != null && (n11 = n8.intValue()) == n13) {
            return n12;
        }
        n11 = 3;
        if (n8 != null) {
            n10 = n8;
            if (n10 == n12) return n11;
        }
        if (n8 != null && (n10 = n8.intValue()) == (n9 = 4)) {
            return n13;
        }
        if (n8 != null) {
            n13 = n8;
            if (n13 == (n10 = 5)) return n10;
        }
        if (n8 != null && (n13 = n8.intValue()) == (n10 = 6)) {
            return n10;
        }
        if (n8 == null) {
            return n12;
        }
        int n14 = n8;
        if (n14 != (n13 = 7)) return n12;
        return n11;
    }
}

