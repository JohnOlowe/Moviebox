/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import android.view.View;
import com.transsion.usercenter.me.adapter.h0;
import com.transsion.usercenter.profile.bean.ButtonInfo;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import kotlin.jvm.functions.Function1;

public final class g0
implements Function1 {
    public final /* synthetic */ ButtonInfo a;
    public final /* synthetic */ h0 b;
    public final /* synthetic */ MeItemInfo c;

    public /* synthetic */ g0(ButtonInfo buttonInfo, h0 h02, MeItemInfo meItemInfo) {
        this.a = buttonInfo;
        this.b = h02;
        this.c = meItemInfo;
    }

    public final Object invoke(Object object) {
        ButtonInfo buttonInfo = this.a;
        h0 h02 = this.b;
        MeItemInfo meItemInfo = this.c;
        object = (View)object;
        return h0.y(buttonInfo, h02, meItemInfo, (View)object);
    }
}

