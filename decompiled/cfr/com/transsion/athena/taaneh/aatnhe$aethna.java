/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.taaneh;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.transsion.athena.taaneh.aatnhe;

class aatnhe$aethna
extends ConnectivityManager.NetworkCallback {
    private aatnhe$aethna() {
    }

    public void onAvailable(Network network) {
        super.onAvailable(network);
        aatnhe.a();
    }

    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        super.onCapabilitiesChanged(network, networkCapabilities);
        aatnhe.a();
    }

    public void onLost(Network network) {
        super.onLost(network);
        aatnhe.a();
    }
}

