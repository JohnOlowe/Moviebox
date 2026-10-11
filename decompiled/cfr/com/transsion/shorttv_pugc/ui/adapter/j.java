/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv_pugc.bean.AppointSubject;
import com.transsion.shorttv_pugc.ui.adapter.n;

public final class j
implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ n b;
    public final /* synthetic */ BaseViewHolder c;
    public final /* synthetic */ AppointSubject d;
    public final /* synthetic */ int e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ j(int n8, n n9, BaseViewHolder baseViewHolder, AppointSubject appointSubject, int n10, boolean bl) {
        this.a = n8;
        this.b = n9;
        this.c = baseViewHolder;
        this.d = appointSubject;
        this.e = n10;
        this.f = bl;
    }

    public final void onClick(View view) {
        int n8 = this.a;
        n n9 = this.b;
        BaseViewHolder baseViewHolder = this.c;
        AppointSubject appointSubject = this.d;
        int n10 = this.e;
        boolean bl = this.f;
        n.F1(n8, n9, baseViewHolder, appointSubject, n10, bl, view);
    }
}

