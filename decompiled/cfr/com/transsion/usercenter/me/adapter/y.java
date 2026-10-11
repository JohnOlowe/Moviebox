/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import android.view.View;
import com.transsion.usercenter.me.adapter.b0;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.jvm.functions.Function1;

public final class y
implements Function1 {
    public final /* synthetic */ UserInfo a;
    public final /* synthetic */ b0 b;

    public /* synthetic */ y(UserInfo userInfo, b0 b02) {
        this.a = userInfo;
        this.b = b02;
    }

    public final Object invoke(Object object) {
        UserInfo userInfo = this.a;
        b0 b02 = this.b;
        object = (View)object;
        return b0.y(userInfo, b02, (View)object);
    }
}

