/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.tinker.lib.custom.config;

import com.transsion.tinker.lib.custom.config.PatchInfoLoader$LoadStatus;
import ou.d;

public final class PatchInfoLoader$a {
    public final PatchInfoLoader$LoadStatus a;
    public final d b;

    private PatchInfoLoader$a(PatchInfoLoader$LoadStatus patchInfoLoader$LoadStatus, d d9) {
        this.a = patchInfoLoader$LoadStatus;
        this.b = d9;
    }

    public static PatchInfoLoader$a a(d d9) {
        PatchInfoLoader$LoadStatus patchInfoLoader$LoadStatus = PatchInfoLoader$LoadStatus.AVAILABLE;
        PatchInfoLoader$a patchInfoLoader$a = new PatchInfoLoader$a(patchInfoLoader$LoadStatus, d9);
        return patchInfoLoader$a;
    }

    public static PatchInfoLoader$a b() {
        PatchInfoLoader$LoadStatus patchInfoLoader$LoadStatus = PatchInfoLoader$LoadStatus.NETWORK_ERROR;
        PatchInfoLoader$a patchInfoLoader$a = new PatchInfoLoader$a(patchInfoLoader$LoadStatus, null);
        return patchInfoLoader$a;
    }

    public static PatchInfoLoader$a c() {
        PatchInfoLoader$LoadStatus patchInfoLoader$LoadStatus = PatchInfoLoader$LoadStatus.REVOKED_BY_SERVER;
        PatchInfoLoader$a patchInfoLoader$a = new PatchInfoLoader$a(patchInfoLoader$LoadStatus, null);
        return patchInfoLoader$a;
    }
}

