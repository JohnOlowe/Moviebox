/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view;

import android.view.View;
import com.transsion.wrapperad.view.DownloadMovieAdView;
import di.a;
import java.util.Collection;
import java.util.List;

public final class DownloadMovieAdView$a
extends a {
    final /* synthetic */ DownloadMovieAdView d;

    DownloadMovieAdView$a(DownloadMovieAdView downloadMovieAdView) {
        this.d = downloadMovieAdView;
    }

    public void w(List object) {
        super.w((List)object);
        DownloadMovieAdView downloadMovieAdView = this.d;
        DownloadMovieAdView.access$showData(downloadMovieAdView, (List)object);
        if (object != null) {
            object = (Collection)object;
            boolean bl = object.isEmpty();
            boolean bl2 = true;
            if ((bl ^= bl2) == bl2) {
                object = this.d;
                bl2 = false;
                downloadMovieAdView = null;
                ((View)object).setVisibility(0);
            }
        }
    }
}

