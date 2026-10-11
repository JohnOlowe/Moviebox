/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv_pugc.bean.AppointSubject;
import com.transsion.shorttv_pugc.ui.adapter.n;
import kotlin.jvm.functions.Function0;

public final class l
implements Function0 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ n b;
    public final /* synthetic */ AppointSubject c;
    public final /* synthetic */ BaseViewHolder d;

    public /* synthetic */ l(boolean bl, n n8, AppointSubject appointSubject, BaseViewHolder baseViewHolder) {
        this.a = bl;
        this.b = n8;
        this.c = appointSubject;
        this.d = baseViewHolder;
    }

    public final Object invoke() {
        boolean bl = this.a;
        n n8 = this.b;
        AppointSubject appointSubject = this.c;
        BaseViewHolder baseViewHolder = this.d;
        return n.B1(bl, n8, appointSubject, baseViewHolder);
    }
}

