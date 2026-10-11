/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.hot.adapter;

import android.view.View;
import com.transsion.search.bean.HotSubject;
import com.transsion.search.fragment.hot.adapter.h;

public final class g
implements View.OnClickListener {
    public final /* synthetic */ h a;
    public final /* synthetic */ HotSubject b;
    public final /* synthetic */ int c;

    public /* synthetic */ g(h h9, HotSubject hotSubject, int n8) {
        this.a = h9;
        this.b = hotSubject;
        this.c = n8;
    }

    public final void onClick(View view) {
        h h9 = this.a;
        HotSubject hotSubject = this.b;
        int n8 = this.c;
        h.B1(h9, hotSubject, n8, view);
    }
}

