/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter;

import android.view.View;
import com.transsion.shorttv.bean.AppointSubject;
import com.transsion.shorttv.ui.adapter.q;

public final class n
implements View.OnClickListener {
    public final /* synthetic */ q a;
    public final /* synthetic */ AppointSubject b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ n(q q8, AppointSubject appointSubject, int n8, boolean bl) {
        this.a = q8;
        this.b = appointSubject;
        this.c = n8;
        this.d = bl;
    }

    public final void onClick(View view) {
        q q8 = this.a;
        AppointSubject appointSubject = this.b;
        int n8 = this.c;
        boolean bl = this.d;
        q.E1(q8, appointSubject, n8, bl, view);
    }
}

