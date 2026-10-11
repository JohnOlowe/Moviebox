/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.usercenter.me.adapter.f0;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import kotlin.jvm.functions.Function1;

public final class e0
implements Function1 {
    public final /* synthetic */ f0 a;
    public final /* synthetic */ BaseViewHolder b;
    public final /* synthetic */ MeItemInfo c;

    public /* synthetic */ e0(f0 f02, BaseViewHolder baseViewHolder, MeItemInfo meItemInfo) {
        this.a = f02;
        this.b = baseViewHolder;
        this.c = meItemInfo;
    }

    public final Object invoke(Object object) {
        f0 f02 = this.a;
        BaseViewHolder baseViewHolder = this.b;
        MeItemInfo meItemInfo = this.c;
        object = (View)object;
        return f0.z(f02, baseViewHolder, meItemInfo, (View)object);
    }
}

