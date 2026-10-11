/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.view.View;
import com.transsion.home.adapter.suboperate.adapter.t;
import com.transsion.moviedetailapi.bean.Subject;

public final class s
implements View.OnClickListener {
    public final /* synthetic */ Subject a;
    public final /* synthetic */ t b;

    public /* synthetic */ s(Subject subject, t t8) {
        this.a = subject;
        this.b = t8;
    }

    public final void onClick(View view) {
        Subject subject = this.a;
        t t8 = this.b;
        t.B1(subject, t8, view);
    }
}

