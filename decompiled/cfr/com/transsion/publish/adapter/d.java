/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.adapter;

import android.view.View;
import com.transsion.publish.adapter.c;
import com.transsion.publish.adapter.g;

public final class d
implements View.OnClickListener {
    public final /* synthetic */ g a;
    public final /* synthetic */ c b;
    public final /* synthetic */ int c;

    public /* synthetic */ d(g g9, c c9, int n8) {
        this.a = g9;
        this.b = c9;
        this.c = n8;
    }

    public final void onClick(View view) {
        g g9 = this.a;
        c c9 = this.b;
        int n8 = this.c;
        g.h(g9, c9, n8, view);
    }
}

