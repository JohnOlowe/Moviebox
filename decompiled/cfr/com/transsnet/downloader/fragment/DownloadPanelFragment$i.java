/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.net.Network;
import android.net.NetworkCapabilities;
import com.transsnet.downloader.fragment.DownloadPanelFragment;
import kotlin.jvm.internal.Intrinsics;
import nh.n;
import nh.n$a;

public final class DownloadPanelFragment$i
implements n {
    final /* synthetic */ DownloadPanelFragment a;

    DownloadPanelFragment$i(DownloadPanelFragment downloadPanelFragment) {
        this.a = downloadPanelFragment;
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        DownloadPanelFragment.E0(this.a);
        DownloadPanelFragment.I0(this.a);
    }

    public void onDisconnected() {
        DownloadPanelFragment.J0(this.a);
        DownloadPanelFragment.D0(this.a);
    }
}

