/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader;

import com.transsion.downloadapi.IDownloadApiProvider;
import com.transsnet.downloader.DownloadManagerApi;

public abstract class u {
    public static final IDownloadApiProvider a() {
        DownloadManagerApi downloadManagerApi = new DownloadManagerApi();
        return downloadManagerApi;
    }
}

