/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.view.View;
import com.transsion.player.longvideo.intercept.VideoResolutionRatioInterceptView;

public final class r0
implements View.OnClickListener {
    public final /* synthetic */ VideoResolutionRatioInterceptView a;

    public /* synthetic */ r0(VideoResolutionRatioInterceptView videoResolutionRatioInterceptView) {
        this.a = videoResolutionRatioInterceptView;
    }

    public final void onClick(View view) {
        VideoResolutionRatioInterceptView.d(this.a, view);
    }
}

