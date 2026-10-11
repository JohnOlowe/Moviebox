/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import android.view.View;
import com.transsion.usercenter.me.adapter.b;
import com.transsion.usercenter.profile.bean.MineNoticeConfig;
import kotlin.jvm.functions.Function1;

public final class a
implements Function1 {
    public final /* synthetic */ MineNoticeConfig a;

    public /* synthetic */ a(MineNoticeConfig mineNoticeConfig) {
        this.a = mineNoticeConfig;
    }

    public final Object invoke(Object object) {
        MineNoticeConfig mineNoticeConfig = this.a;
        object = (View)object;
        return b.y(mineNoticeConfig, (View)object);
    }
}

