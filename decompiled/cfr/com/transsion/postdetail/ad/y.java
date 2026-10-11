/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ad;

import android.view.View;
import com.transsion.postdetail.ad.VideoFloatingView;

public final class y
implements View.OnClickListener {
    public final /* synthetic */ VideoFloatingView a;

    public /* synthetic */ y(VideoFloatingView videoFloatingView) {
        this.a = videoFloatingView;
    }

    public final void onClick(View view) {
        VideoFloatingView.b(this.a, view);
    }
}

