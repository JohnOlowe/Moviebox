/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.view.View;
import com.transsion.baselib.helper.a;
import com.transsion.baseui.util.m;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.control.VideoPagerChangeControl;
import com.transsion.postdetail.ui.adapter.e;
import com.transsion.postdetail.ui.fragment.VideoFragment;
import com.transsion.shorttv.base.pager.PagerLayoutManager;
import java.util.ArrayList;

public final class VideoFragment$d
extends VideoPagerChangeControl {
    final /* synthetic */ VideoFragment p;

    VideoFragment$d(VideoFragment videoFragment, boolean bl, e e9, g g9, ORPlayerView oRPlayerView, PagerLayoutManager pagerLayoutManager, String string2) {
        this.p = videoFragment;
        super(videoFragment, bl, e9, g9, oRPlayerView, pagerLayoutManager, string2);
    }

    public void f(int n8, boolean n9, View object) {
        super.f(n8, n9 != 0, (View)object);
        Object object2 = this.p;
        n9 = VideoFragment.access$isFromDownloaded$p((VideoFragment)object2);
        if (n9 != 0) {
            object2 = VideoFragment.access$getDownloadedShortsList$p(this.p);
            object = null;
            if (object2 != null) {
                n9 = ((ArrayList)object2).size();
            } else {
                n9 = 0;
                object2 = null;
            }
            VideoFragment videoFragment = this.p;
            int n10 = VideoFragment.access$getStartDownloadedIndex$p(videoFragment);
            if (n10 >= 0) {
                videoFragment = this.p;
                n10 = VideoFragment.access$getStartDownloadedIndex$p(videoFragment);
                n9 -= n10;
            } else {
                n9 = 0;
                object2 = null;
            }
            if (n9 > 0 && n8 >= n9) {
                Object object3 = this.p;
                n8 = VideoFragment.access$getHasShownOnlineToast$p((VideoFragment)object3) ? 1 : 0;
                if (n8 == 0) {
                    object3 = this.p;
                    n9 = 1;
                    VideoFragment.access$setHasShownOnlineToast$p((VideoFragment)object3, n9 != 0);
                    n8 = R$string.shorts_view_online_content;
                    m.a(n8);
                    object3 = a.a;
                    object2 = "postdetail_video";
                    object = "online";
                    ((a)object3).c((String)object2, (String)object);
                }
            } else {
                VideoFragment videoFragment2 = this.p;
                VideoFragment.access$setHasShownOnlineToast$p(videoFragment2, false);
            }
        }
    }
}

