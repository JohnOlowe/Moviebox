/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import com.transsion.moviedetail.fragment.MovieDetailFragment;
import com.transsion.player.longvideo.ui.LongVodPlayerView;

public final class MovieDetailFragment$f
implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ LongVodPlayerView a;
    final /* synthetic */ MovieDetailFragment b;

    MovieDetailFragment$f(LongVodPlayerView longVodPlayerView, MovieDetailFragment movieDetailFragment) {
        this.a = longVodPlayerView;
        this.b = movieDetailFragment;
    }

    public void onGlobalLayout() {
        Object object = this.a;
        int n8 = ((View)object).getWidth();
        if (n8 != 0 && (n8 = ((View)(object = this.a)).getHeight()) != 0) {
            this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            object = this.b;
            long l8 = SystemClock.elapsedRealtime();
            MovieDetailFragment.N0((MovieDetailFragment)object, l8);
        }
    }
}

