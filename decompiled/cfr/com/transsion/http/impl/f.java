/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.http.impl;

import com.transsion.http.impl.DownloadCallback;

class f
implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ long b;
    final /* synthetic */ long c;
    final /* synthetic */ DownloadCallback d;

    f(DownloadCallback downloadCallback, String string2, long l8, long l9) {
        this.d = downloadCallback;
        this.a = string2;
        this.b = l8;
        this.c = l9;
    }

    public void run() {
        DownloadCallback downloadCallback = this.d;
        String string2 = this.a;
        long l8 = this.b;
        long l9 = this.c;
        downloadCallback.z(string2, l8, l9);
    }
}

