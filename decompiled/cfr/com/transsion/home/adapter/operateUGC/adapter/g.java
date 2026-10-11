/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.adapter;

import android.view.View;
import com.transsion.home.adapter.operateUGC.adapter.UGCOptFeedsListAdapter;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;

public final class g
implements View.OnClickListener {
    public final /* synthetic */ UGCVideo a;
    public final /* synthetic */ UGCOptFeedsListAdapter b;
    public final /* synthetic */ int c;

    public /* synthetic */ g(UGCVideo uGCVideo, UGCOptFeedsListAdapter uGCOptFeedsListAdapter, int n8) {
        this.a = uGCVideo;
        this.b = uGCOptFeedsListAdapter;
        this.c = n8;
    }

    public final void onClick(View view) {
        UGCVideo uGCVideo = this.a;
        UGCOptFeedsListAdapter uGCOptFeedsListAdapter = this.b;
        int n8 = this.c;
        UGCOptFeedsListAdapter.B1(uGCVideo, uGCOptFeedsListAdapter, n8, view);
    }
}

