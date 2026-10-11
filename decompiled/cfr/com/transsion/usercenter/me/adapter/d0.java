/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.memberapi.MemberInfo;
import com.transsion.usercenter.me.adapter.f0;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import kotlin.jvm.functions.Function1;

public final class d0
implements Function1 {
    public final /* synthetic */ f0 a;
    public final /* synthetic */ MemberInfo b;
    public final /* synthetic */ BaseViewHolder c;
    public final /* synthetic */ MeItemInfo d;

    public /* synthetic */ d0(f0 f02, MemberInfo memberInfo, BaseViewHolder baseViewHolder, MeItemInfo meItemInfo) {
        this.a = f02;
        this.b = memberInfo;
        this.c = baseViewHolder;
        this.d = meItemInfo;
    }

    public final Object invoke(Object object) {
        f0 f02 = this.a;
        MemberInfo memberInfo = this.b;
        BaseViewHolder baseViewHolder = this.c;
        MeItemInfo meItemInfo = this.d;
        object = (View)object;
        return f0.y(f02, memberInfo, baseViewHolder, meItemInfo, (View)object);
    }
}

