/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.adapter;

import android.view.View;
import com.transsion.home.adapter.operateUGC.adapter.VerticalContentUGCAdapter;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;

public final class h
implements View.OnClickListener {
    public final /* synthetic */ UGCVideo a;
    public final /* synthetic */ VerticalContentUGCAdapter b;
    public final /* synthetic */ int c;

    public /* synthetic */ h(UGCVideo uGCVideo, VerticalContentUGCAdapter verticalContentUGCAdapter, int n8) {
        this.a = uGCVideo;
        this.b = verticalContentUGCAdapter;
        this.c = n8;
    }

    public final void onClick(View view) {
        UGCVideo uGCVideo = this.a;
        VerticalContentUGCAdapter verticalContentUGCAdapter = this.b;
        int n8 = this.c;
        VerticalContentUGCAdapter.B1(uGCVideo, verticalContentUGCAdapter, n8, view);
    }
}

