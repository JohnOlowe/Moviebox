package com.transsnet.downloader;

import com.transsion.downloadapi.IDownloadApiProvider;

/* compiled from: source */
public abstract class u {
    public static final IDownloadApiProvider a() {
        return new DownloadManagerApi();
    }
}
