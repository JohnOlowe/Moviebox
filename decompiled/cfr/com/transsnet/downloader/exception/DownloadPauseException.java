/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.exception;

import com.transsion.baselib.db.download.DownloadException;

public final class DownloadPauseException
extends DownloadException {
    public DownloadPauseException(int n8) {
        super(n8);
    }

    public DownloadPauseException(int n8, String string2) {
        super(n8, string2);
    }

    public DownloadPauseException(int n8, String string2, Throwable throwable) {
        super(n8, string2, throwable);
    }

    public DownloadPauseException(int n8, Throwable throwable) {
        super(n8, throwable);
    }
}

