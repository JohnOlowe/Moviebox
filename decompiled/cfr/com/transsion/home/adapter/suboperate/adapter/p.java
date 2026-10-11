/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.view.View;
import com.transsion.home.adapter.suboperate.adapter.q;
import com.transsion.moviedetailapi.bean.Subject;

public final class p
implements View.OnClickListener {
    public final /* synthetic */ Subject a;
    public final /* synthetic */ q b;

    public /* synthetic */ p(Subject subject, q q8) {
        this.a = subject;
        this.b = q8;
    }

    public final void onClick(View view) {
        Subject subject = this.a;
        q q8 = this.b;
        q.C1(subject, q8, view);
    }
}

