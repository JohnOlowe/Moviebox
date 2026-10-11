/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.usercenter.profile.bean.ProfileInfo;
import com.transsion.usercenter.profile.e0;
import kotlin.jvm.internal.Intrinsics;
import lz.f;

final class ProfileViewModel$c
implements f {
    public static final ProfileViewModel$c a;

    static {
        ProfileViewModel$c profileViewModel$c;
        a = profileViewModel$c = new ProfileViewModel$c();
    }

    ProfileViewModel$c() {
    }

    public final void a(BaseDto object) {
        Object object2 = "it";
        Intrinsics.h(object, (String)object2);
        object = (ProfileInfo)((BaseDto)object).getData();
        if (object != null) {
            object2 = e0.a.b();
            String string2 = "PROFILE_JSON";
            object = o.j(object);
            ((MMKV)object2).putString(string2, (String)object);
        }
    }
}

