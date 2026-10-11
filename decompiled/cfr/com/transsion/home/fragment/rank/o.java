/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.rank;

import android.widget.TextView;
import com.transsion.home.fragment.rank.RankListFragment$b;
import com.transsion.moviedetailapi.bean.Subject;

public final class o
implements Runnable {
    public final /* synthetic */ TextView a;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ Subject c;

    public /* synthetic */ o(TextView textView, TextView textView2, Subject subject) {
        this.a = textView;
        this.b = textView2;
        this.c = subject;
    }

    public final void run() {
        TextView textView = this.a;
        TextView textView2 = this.b;
        Subject subject = this.c;
        RankListFragment$b.C1(textView, textView2, subject);
    }
}

