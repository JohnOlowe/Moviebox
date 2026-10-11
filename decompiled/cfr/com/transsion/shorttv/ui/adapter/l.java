/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.bean.AppointSubject;
import com.transsion.shorttv.ui.adapter.q;
import kotlin.jvm.functions.Function0;

public final class l
implements Function0 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ q b;
    public final /* synthetic */ AppointSubject c;
    public final /* synthetic */ BaseViewHolder d;

    public /* synthetic */ l(boolean bl, q q8, AppointSubject appointSubject, BaseViewHolder baseViewHolder) {
        this.a = bl;
        this.b = q8;
        this.c = appointSubject;
        this.d = baseViewHolder;
    }

    public final Object invoke() {
        boolean bl = this.a;
        q q8 = this.b;
        AppointSubject appointSubject = this.c;
        BaseViewHolder baseViewHolder = this.d;
        return q.D1(bl, q8, appointSubject, baseViewHolder);
    }
}

