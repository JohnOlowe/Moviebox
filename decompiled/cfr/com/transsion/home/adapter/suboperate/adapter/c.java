/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.adapter.suboperate.adapter.e;
import com.transsion.home.bean.AppointSubject;

public final class c
implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ e b;
    public final /* synthetic */ AppointSubject c;
    public final /* synthetic */ BaseViewHolder d;
    public final /* synthetic */ int e;

    public /* synthetic */ c(int n8, e e9, AppointSubject appointSubject, BaseViewHolder baseViewHolder, int n9) {
        this.a = n8;
        this.b = e9;
        this.c = appointSubject;
        this.d = baseViewHolder;
        this.e = n9;
    }

    public final void onClick(View view) {
        int n8 = this.a;
        e e9 = this.b;
        AppointSubject appointSubject = this.c;
        BaseViewHolder baseViewHolder = this.d;
        int n9 = this.e;
        com.transsion.home.adapter.suboperate.adapter.e.D1(n8, e9, appointSubject, baseViewHolder, n9, view);
    }
}

