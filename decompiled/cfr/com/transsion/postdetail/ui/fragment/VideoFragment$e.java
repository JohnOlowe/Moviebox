/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baselib.helper.a;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.control.VideoPagerChangeControl;
import com.transsion.postdetail.ui.fragment.VideoFragment;
import kotlin.jvm.internal.Intrinsics;
import nh.m;

public final class VideoFragment$e
extends RecyclerView$r {
    private long a;
    final /* synthetic */ VideoFragment b;

    VideoFragment$e(VideoFragment videoFragment) {
        this.b = videoFragment;
    }

    public void onScrollStateChanged(RecyclerView object, int n8) {
        Intrinsics.h(object, "recyclerView");
        super.onScrollStateChanged((RecyclerView)object, n8);
        Object object2 = this.b;
        int n9 = VideoFragment.access$isFromDownloaded$p((VideoFragment)object2);
        if (n9 != 0 && (n9 = ((m)(object2 = m.a)).e()) == 0 && n8 != 0) {
            Object object3 = VideoFragment.access$getMPagerChangeControl$p(this.b);
            n9 = 0;
            object2 = null;
            if (object3 != null) {
                n8 = ((VideoPagerChangeControl)object3).h();
            } else {
                n8 = 0;
                object3 = null;
            }
            Object object4 = VideoFragment.access$getMAdapter$p(this.b);
            if (object4 != null && (object4 = ((BaseQuickAdapter)object4).getData()) != null) {
                n9 = object4.size();
            }
            int n10 = 1;
            boolean n11 = ((View)object).canScrollVertically(n10);
            if (n8 >= (n9 -= n10) && !n11) {
                long l8 = System.currentTimeMillis();
                long l9 = this.a;
                long l10 = 2000L;
                long l11 = (l9 = l8 - l9) - l10;
                n9 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                if (n9 > 0) {
                    this.a = l8;
                    int n12 = R$string.shorts_no_more_downloaded;
                    com.transsion.baseui.util.m.e(n12);
                    object = com.transsion.baselib.helper.a.a;
                    object3 = "postdetail_video";
                    object2 = "offline";
                    ((a)object).c((String)object3, (String)object2);
                }
            }
        }
    }
}

