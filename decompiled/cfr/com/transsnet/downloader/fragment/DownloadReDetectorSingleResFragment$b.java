/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.DownloadReDetectorSingleResFragment;
import ok.b;
import ok.b$a;
import ok.c;

public final class DownloadReDetectorSingleResFragment$b
implements b {
    final /* synthetic */ DownloadReDetectorSingleResFragment a;

    DownloadReDetectorSingleResFragment$b(DownloadReDetectorSingleResFragment downloadReDetectorSingleResFragment) {
        this.a = downloadReDetectorSingleResFragment;
    }

    public void a(boolean bl) {
        b$a.a(this, bl);
    }

    public void onFail() {
        c c9 = c.a;
        String string2 = this.a.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> interception() --> onFail() --> \u5931\u8d25\u4e86");
        string2 = stringBuilder.toString();
        c9.a(string2);
    }

    public void onSuccess() {
        this.a.R0();
    }
}

