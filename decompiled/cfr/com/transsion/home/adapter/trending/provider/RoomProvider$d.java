/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import com.transsion.home.adapter.trending.provider.RoomProvider;
import com.transsion.home.viewmodel.TrendingViewModel;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import dz.a$a;
import kotlin.jvm.internal.Intrinsics;

public final class RoomProvider$d
implements a {
    final /* synthetic */ RoomProvider a;

    RoomProvider$d(RoomProvider roomProvider) {
        this.a = roomProvider;
    }

    public void onLogin(UserInfo object) {
        String string2 = "user";
        Intrinsics.h(object, string2);
        object = RoomProvider.J(this.a);
        if (object != null) {
            string2 = null;
            ((TrendingViewModel)object).T(false);
        }
    }

    public void onLogout() {
        TrendingViewModel trendingViewModel = RoomProvider.J(this.a);
        if (trendingViewModel != null) {
            trendingViewModel.T(false);
        }
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        a$a.c(this, userInfo);
    }
}

