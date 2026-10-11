/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.usercenter.profile.ProfileViewModel;
import com.transsion.usercenter.profile.bean.ProfileInfo;
import com.transsion.usercenter.profile.e0;
import com.transsnet.loginapi.bean.UserInfo;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.m;
import kotlin.jvm.internal.Intrinsics;
import lz.h;

final class ProfileViewModel$b
implements h {
    final /* synthetic */ String a;
    final /* synthetic */ ProfileViewModel b;

    ProfileViewModel$b(String string2, ProfileViewModel profileViewModel) {
        this.a = string2;
        this.b = profileViewModel;
    }

    public final m a(Throwable throwable) {
        block12: {
            Object object;
            Object object2;
            int n8;
            Object object3;
            block11: {
                int n9;
                Intrinsics.h(throwable, "it");
                object3 = this.a;
                n8 = 0;
                object2 = null;
                if (object3 == null || (n9 = object3.length()) == 0) break block11;
                object3 = this.a;
                object = ProfileViewModel.f(this.b);
                object = object != null && (object = object.i()) != null ? ((UserInfo)object).getUserId() : null;
                n9 = Intrinsics.c(object3, object) ? 1 : 0;
                if (n9 == 0) break block12;
            }
            object3 = e0.a.b();
            object = "PROFILE_JSON";
            if ((object3 = ((MMKV)object3).getString((String)object, null)) != null && (n8 = object3.length()) != 0) {
                object2 = ProfileInfo.class;
                object3 = o.d((String)object3, object2);
                object3 = (ProfileInfo)object3;
                object2 = new BaseDto();
                object = "0";
                ((BaseDto)object2).setCode((String)object);
                try {
                    ((BaseDto)object2).setData(object3);
                    return j.t(object2);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        }
        return j.l(throwable);
    }
}

