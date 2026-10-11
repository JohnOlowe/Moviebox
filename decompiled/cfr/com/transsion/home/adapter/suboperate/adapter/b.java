/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.adapter.suboperate.adapter.e;
import com.transsion.home.bean.AppointSubject;
import kotlin.jvm.functions.Function1;

public final class b
implements Function1 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ e b;
    public final /* synthetic */ AppointSubject c;
    public final /* synthetic */ BaseViewHolder d;

    public /* synthetic */ b(boolean bl, e e9, AppointSubject appointSubject, BaseViewHolder baseViewHolder) {
        this.a = bl;
        this.b = e9;
        this.c = appointSubject;
        this.d = baseViewHolder;
    }

    public final Object invoke(Object object) {
        boolean bl = this.a;
        e e9 = this.b;
        AppointSubject appointSubject = this.c;
        BaseViewHolder baseViewHolder = this.d;
        boolean bl2 = (Boolean)object;
        return e.C1(bl, e9, appointSubject, baseViewHolder, bl2);
    }
}

