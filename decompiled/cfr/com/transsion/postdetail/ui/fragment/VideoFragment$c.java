/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.net.Network;
import android.net.NetworkCapabilities;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.postdetail.ui.fragment.VideoFragment;
import kotlin.jvm.internal.Intrinsics;
import nh.n;
import nh.n$a;
import r6.f;

public final class VideoFragment$c
implements n {
    final /* synthetic */ VideoFragment a;

    VideoFragment$c(VideoFragment videoFragment) {
        this.a = videoFragment;
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network object, NetworkCapabilities object2) {
        String string2 = "network";
        Intrinsics.h(object, string2);
        Intrinsics.h(object2, "networkCapabilities");
        object = (PostSubjectBean)VideoFragment.access$getMVideoViewModel(this.a).v().f();
        if (object == null) {
            object = this.a;
            VideoFragment.access$loadData((VideoFragment)object);
        } else {
            object = VideoFragment.access$getMAdapter$p(this.a);
            object = object != null && (object = ((BaseQuickAdapter)object).h0()) != null ? ((f)object).i() : null;
            if (object == (object2 = LoadMoreStatus.Fail)) {
                object = this.a;
                VideoFragment.access$loadMore((VideoFragment)object);
            }
        }
    }

    public void onDisconnected() {
    }
}

