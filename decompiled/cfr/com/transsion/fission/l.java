/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.fission;

import com.tencent.mmkv.MMKV;

public final class l {
    public static final l a;
    private static final MMKV b;

    static {
        l l8;
        a = l8 = new l();
        b = MMKV.I("one_room_fission");
    }

    private l() {
    }

    public final String a() {
        MMKV mMKV = b;
        String string2 = null;
        if (mMKV != null) {
            String string3 = "KEY_FISSION_INVITATION_CODE";
            string2 = mMKV.getString(string3, null);
        }
        return string2;
    }

    public final String b() {
        MMKV mMKV = b;
        String string2 = null;
        if (mMKV != null) {
            String string3 = "KEY_FISSION_INVITE_REG";
            string2 = mMKV.getString(string3, null);
        }
        return string2;
    }

    public final void c(String string2) {
        MMKV mMKV = b;
        if (mMKV != null) {
            String string3 = "KEY_FISSION_INVITATION_CODE";
            mMKV.putString(string3, string2);
        }
    }
}

