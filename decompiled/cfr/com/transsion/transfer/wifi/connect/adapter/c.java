/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect.adapter;

import com.transsion.transfer.wifi.connect.adapter.DirectConnectAdapter;

public final class c
implements Runnable {
    public final /* synthetic */ DirectConnectAdapter a;

    public /* synthetic */ c(DirectConnectAdapter directConnectAdapter) {
        this.a = directConnectAdapter;
    }

    public final void run() {
        DirectConnectAdapter.o(this.a);
    }
}

