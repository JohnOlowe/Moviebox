/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.usercenter.me.adapter.k;
import com.transsion.usercenter.profile.bean.IconItemInfo;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import kotlin.jvm.functions.Function1;

public final class i
implements Function1 {
    public final /* synthetic */ IconItemInfo a;
    public final /* synthetic */ k b;
    public final /* synthetic */ MeItemInfo c;
    public final /* synthetic */ BaseViewHolder d;

    public /* synthetic */ i(IconItemInfo iconItemInfo, k k8, MeItemInfo meItemInfo, BaseViewHolder baseViewHolder) {
        this.a = iconItemInfo;
        this.b = k8;
        this.c = meItemInfo;
        this.d = baseViewHolder;
    }

    public final Object invoke(Object object) {
        IconItemInfo iconItemInfo = this.a;
        k k8 = this.b;
        MeItemInfo meItemInfo = this.c;
        BaseViewHolder baseViewHolder = this.d;
        object = (View)object;
        return k.A(iconItemInfo, k8, meItemInfo, baseViewHolder, (View)object);
    }
}

