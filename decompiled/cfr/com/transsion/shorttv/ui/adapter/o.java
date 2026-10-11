/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.bean.AppointSubject;
import com.transsion.shorttv.ui.adapter.q;

public final class o
implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ q b;
    public final /* synthetic */ BaseViewHolder c;
    public final /* synthetic */ AppointSubject d;
    public final /* synthetic */ int e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ o(int n8, q q8, BaseViewHolder baseViewHolder, AppointSubject appointSubject, int n9, boolean bl) {
        this.a = n8;
        this.b = q8;
        this.c = baseViewHolder;
        this.d = appointSubject;
        this.e = n9;
        this.f = bl;
    }

    public final void onClick(View view) {
        int n8 = this.a;
        q q8 = this.b;
        BaseViewHolder baseViewHolder = this.c;
        AppointSubject appointSubject = this.d;
        int n9 = this.e;
        boolean bl = this.f;
        q.C1(n8, q8, baseViewHolder, appointSubject, n9, bl, view);
    }
}

