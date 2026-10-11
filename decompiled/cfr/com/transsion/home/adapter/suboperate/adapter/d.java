/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.view.View;
import com.transsion.home.adapter.suboperate.adapter.e;
import com.transsion.home.bean.AppointSubject;

public final class d
implements View.OnClickListener {
    public final /* synthetic */ e a;
    public final /* synthetic */ AppointSubject b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ d(e e9, AppointSubject appointSubject, int n8, boolean bl) {
        this.a = e9;
        this.b = appointSubject;
        this.c = n8;
        this.d = bl;
    }

    public final void onClick(View view) {
        e e9 = this.a;
        AppointSubject appointSubject = this.b;
        int n8 = this.c;
        boolean bl = this.d;
        e.B1(e9, appointSubject, n8, bl, view);
    }
}

