/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core.thread;

import com.transsion.baselib.db.download.DownloadException;

public final class DownloadPathException
extends DownloadException {
    public DownloadPathException(int n8) {
        super(n8);
    }

    public DownloadPathException(int n8, String string2) {
        super(n8, string2);
    }

    public DownloadPathException(int n8, String string2, Throwable throwable) {
        super(n8, string2, throwable);
    }

    public DownloadPathException(int n8, Throwable throwable) {
        super(n8, throwable);
    }
}

