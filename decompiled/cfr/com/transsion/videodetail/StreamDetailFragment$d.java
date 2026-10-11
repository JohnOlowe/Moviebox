/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import android.net.Network;
import android.net.NetworkCapabilities;
import com.transsion.videodetail.StreamDetailFragment;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import com.transsion.videodetail.bean.VideoDetailStreamList;
import kotlin.jvm.internal.Intrinsics;
import nh.n;
import nh.n$a;

public final class StreamDetailFragment$d
implements n {
    final /* synthetic */ StreamDetailFragment a;

    StreamDetailFragment$d(StreamDetailFragment streamDetailFragment) {
        this.a = streamDetailFragment;
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network object, NetworkCapabilities object2) {
        int n8;
        int n9;
        int n10;
        Object object3 = "network";
        Intrinsics.h(object, (String)object3);
        Intrinsics.h(object2, "networkCapabilities");
        StreamDetailFragment.L0(this.a);
        object = (VideoDetailMediaSource)StreamDetailFragment.S0(this.a).x().f();
        if (object != null && ((object3 = (VideoDetailStreamList)StreamDetailFragment.S0((StreamDetailFragment)(object2 = this.a)).w().f()) == null || (n10 = ((VideoDetailMediaSource)object).getSe()) != (n9 = ((VideoDetailStreamList)object3).getSe()) || (n10 = ((VideoDetailMediaSource)object).getEp()) != (n8 = ((VideoDetailStreamList)object3).getEp()))) {
            StreamDetailFragment.M0((StreamDetailFragment)object2, (VideoDetailMediaSource)object);
        }
    }

    public void onDisconnected() {
    }
}

