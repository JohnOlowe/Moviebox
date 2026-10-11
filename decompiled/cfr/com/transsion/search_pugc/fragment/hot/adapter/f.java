/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.hot.adapter;

import android.view.View;
import com.transsion.search_pugc.fragment.hot.adapter.g;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;

public final class f
implements View.OnClickListener {
    public final /* synthetic */ g a;
    public final /* synthetic */ UGCVideo b;
    public final /* synthetic */ int c;

    public /* synthetic */ f(g g9, UGCVideo uGCVideo, int n8) {
        this.a = g9;
        this.b = uGCVideo;
        this.c = n8;
    }

    public final void onClick(View view) {
        g g9 = this.a;
        UGCVideo uGCVideo = this.b;
        int n8 = this.c;
        g.B1(g9, uGCVideo, n8, view);
    }
}

