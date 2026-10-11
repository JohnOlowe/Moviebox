/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import com.transsnet.downloader.adapter.DownloadedHolder;
import kotlin.jvm.functions.Function0;

public final class c0
implements Function0 {
    public final /* synthetic */ String a;

    public /* synthetic */ c0(String string2) {
        this.a = string2;
    }

    public final Object invoke() {
        return DownloadedHolder.i(this.a);
    }
}

