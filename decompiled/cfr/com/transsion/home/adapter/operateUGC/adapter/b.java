/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.adapter;

import android.view.View;
import com.transsion.home.adapter.operateUGC.adapter.MovieRankUGCAdapter;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;

public final class b
implements View.OnClickListener {
    public final /* synthetic */ UGCVideo a;
    public final /* synthetic */ MovieRankUGCAdapter b;
    public final /* synthetic */ int c;

    public /* synthetic */ b(UGCVideo uGCVideo, MovieRankUGCAdapter movieRankUGCAdapter, int n8) {
        this.a = uGCVideo;
        this.b = movieRankUGCAdapter;
        this.c = n8;
    }

    public final void onClick(View view) {
        UGCVideo uGCVideo = this.a;
        MovieRankUGCAdapter movieRankUGCAdapter = this.b;
        int n8 = this.c;
        MovieRankUGCAdapter.B1(uGCVideo, movieRankUGCAdapter, n8, view);
    }
}

