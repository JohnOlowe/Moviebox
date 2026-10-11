/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.adapter;

import android.view.View;
import com.transsion.moviedetail.adapter.ForYouEduAdapter;
import com.transsion.moviedetailapi.bean.Subject;

public final class d
implements View.OnClickListener {
    public final /* synthetic */ Subject a;

    public /* synthetic */ d(Subject subject) {
        this.a = subject;
    }

    public final void onClick(View view) {
        ForYouEduAdapter.B1(this.a, view);
    }
}

