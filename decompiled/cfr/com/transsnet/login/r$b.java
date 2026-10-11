/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login;

import com.tn.lib.net.bean.BaseDto;
import com.transsnet.login.r;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.jvm.internal.Intrinsics;
import lz.h;

final class r$b
implements h {
    final /* synthetic */ r a;

    r$b(r r8) {
        this.a = r8;
    }

    public final BaseDto a(BaseDto baseDto) {
        Intrinsics.h(baseDto, "response");
        UserInfo userInfo = r.v(this.a, "fetchUserInfo");
        UserInfo userInfo2 = (UserInfo)baseDto.getData();
        if (userInfo2 != null) {
            String string2;
            int n8;
            String string3;
            if (userInfo != null) {
                string3 = userInfo.getToken();
            } else {
                n8 = 0;
                string3 = null;
            }
            userInfo2.setToken(string3);
            if (userInfo != null && ((string3 = userInfo2.getUserId()) == null || (n8 = string3.length()) == 0 || (n8 = (int)(Intrinsics.c(string3 = userInfo2.getUserId(), string2 = userInfo.getUserId()) ? 1 : 0)) != 0)) {
                string3 = userInfo2.getUserId();
                if (string3 == null) {
                    string3 = userInfo.getUserId();
                }
                userInfo2.setUserId(string3);
                int n9 = userInfo.getUserType();
                userInfo2.setUserType(n9);
            }
        }
        return baseDto;
    }
}

