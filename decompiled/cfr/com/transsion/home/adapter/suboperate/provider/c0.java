/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.transsion.home.adapter.suboperate.provider.b0$a;
import com.transsion.home.adapter.suboperate.provider.b0$b;
import com.transsion.moviedetailapi.bean.Subject;

public final class c0
implements View.OnClickListener {
    public final /* synthetic */ Subject a;
    public final /* synthetic */ b0$b b;
    public final /* synthetic */ b0$a c;
    public final /* synthetic */ int d;

    public /* synthetic */ c0(Subject subject, b0$b b0$b, b0$a b0$a, int n8) {
        this.a = subject;
        this.b = b0$b;
        this.c = b0$a;
        this.d = n8;
    }

    public final void onClick(View view) {
        Subject subject = this.a;
        b0$b b0$b = this.b;
        b0$a b0$a = this.c;
        int n8 = this.d;
        b0$b.B1(subject, b0$b, b0$a, n8, view);
    }
}

