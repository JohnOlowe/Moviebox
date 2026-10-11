/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.http.impl;

import com.transsion.http.impl.DownloadCallback;

class d
implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ String b;
    final /* synthetic */ DownloadCallback c;

    d(DownloadCallback downloadCallback, String string2, String string3) {
        this.c = downloadCallback;
        this.a = string2;
        this.b = string3;
    }

    public void run() {
        DownloadCallback downloadCallback = this.c;
        String string2 = this.a;
        String string3 = this.b;
        downloadCallback.x(string2, string3);
    }
}

