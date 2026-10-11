package com.transsion.fission;

import com.tencent.mmkv.MMKV;

/* compiled from: source */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    public static final l f53297a = new l();

    /* renamed from: b  reason: collision with root package name */
    private static final MMKV f53298b = MMKV.I("one_room_fission");

    private l() {
    }

    public final String a() {
        MMKV mmkv = f53298b;
        if (mmkv != null) {
            return mmkv.getString("KEY_FISSION_INVITATION_CODE", (String) null);
        }
        return null;
    }

    public final String b() {
        MMKV mmkv = f53298b;
        if (mmkv != null) {
            return mmkv.getString("KEY_FISSION_INVITE_REG", (String) null);
        }
        return null;
    }

    public final void c(String str) {
        MMKV mmkv = f53298b;
        if (mmkv != null) {
            mmkv.putString("KEY_FISSION_INVITATION_CODE", str);
        }
    }
}
