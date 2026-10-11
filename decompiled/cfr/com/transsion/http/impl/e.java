/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.http.impl;

import com.transsion.http.impl.DownloadCallback;
import java.io.File;

class e
implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ File b;
    final /* synthetic */ DownloadCallback c;

    e(DownloadCallback downloadCallback, String string2, File file) {
        this.c = downloadCallback;
        this.a = string2;
        this.b = file;
    }

    public void run() {
        DownloadCallback downloadCallback = this.c;
        String string2 = this.a;
        File file = this.b;
        downloadCallback.B(string2, file);
    }
}

