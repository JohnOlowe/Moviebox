/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import android.widget.TextView;
import com.transsion.usercenter.me.adapter.n;
import kotlin.jvm.functions.Function1;

public final class l
implements Function1 {
    public final /* synthetic */ TextView a;

    public /* synthetic */ l(TextView textView) {
        this.a = textView;
    }

    public final Object invoke(Object object) {
        TextView textView = this.a;
        object = (Integer)object;
        return n.y(textView, (Integer)object);
    }
}

