/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import com.transsion.memberapi.MemberInfo;
import com.transsion.usercenter.me.adapter.x;
import kotlin.jvm.functions.Function1;

public final class v
implements Function1 {
    public final /* synthetic */ MemberInfo a;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ ImageView c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ TextView e;
    public final /* synthetic */ x f;

    public /* synthetic */ v(MemberInfo memberInfo, TextView textView, ImageView imageView, TextView textView2, TextView textView3, x x8) {
        this.a = memberInfo;
        this.b = textView;
        this.c = imageView;
        this.d = textView2;
        this.e = textView3;
        this.f = x8;
    }

    public final Object invoke(Object object) {
        MemberInfo memberInfo = this.a;
        TextView textView = this.b;
        ImageView imageView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        x x8 = this.f;
        Object object2 = object;
        object2 = (Integer)object;
        return x.y(memberInfo, textView, imageView, textView2, textView3, x8, (Integer)object2);
    }
}

