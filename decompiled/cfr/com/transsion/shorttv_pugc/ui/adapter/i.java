/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter;

import android.view.View;
import com.transsion.shorttv_pugc.bean.AppointSubject;
import com.transsion.shorttv_pugc.ui.adapter.n;

public final class i
implements View.OnClickListener {
    public final /* synthetic */ n a;
    public final /* synthetic */ AppointSubject b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ i(n n8, AppointSubject appointSubject, int n9, boolean bl) {
        this.a = n8;
        this.b = appointSubject;
        this.c = n9;
        this.d = bl;
    }

    public final void onClick(View view) {
        n n8 = this.a;
        AppointSubject appointSubject = this.b;
        int n9 = this.c;
        boolean bl = this.d;
        n.D1(n8, appointSubject, n9, bl, view);
    }
}

