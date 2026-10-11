/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.videodetail.StreamDetailFragment;

public final class StreamDetailFragment$g
implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ LongVodPlayerView a;
    final /* synthetic */ StreamDetailFragment b;

    StreamDetailFragment$g(LongVodPlayerView longVodPlayerView, StreamDetailFragment streamDetailFragment) {
        this.a = longVodPlayerView;
        this.b = streamDetailFragment;
    }

    public void onGlobalLayout() {
        Object object = this.a;
        int n8 = ((View)object).getWidth();
        if (n8 != 0 && (n8 = ((View)(object = this.a)).getHeight()) != 0) {
            this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            object = this.b;
            long l8 = SystemClock.elapsedRealtime();
            StreamDetailFragment.V0((StreamDetailFragment)object, l8);
        }
    }
}

