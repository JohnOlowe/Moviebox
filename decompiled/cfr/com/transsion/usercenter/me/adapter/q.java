/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import android.view.View;
import com.transsion.usercenter.me.adapter.r;
import com.transsion.usercenter.profile.bean.MineNoticeConfig;
import kotlin.jvm.functions.Function1;

public final class q
implements Function1 {
    public final /* synthetic */ MineNoticeConfig a;
    public final /* synthetic */ r b;

    public /* synthetic */ q(MineNoticeConfig mineNoticeConfig, r r8) {
        this.a = mineNoticeConfig;
        this.b = r8;
    }

    public final Object invoke(Object object) {
        MineNoticeConfig mineNoticeConfig = this.a;
        r r8 = this.b;
        object = (View)object;
        return r.y(mineNoticeConfig, r8, (View)object);
    }
}

