/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download;

import com.transsion.subtitle_download.db.SubtitleDownloadTable;

public interface a {
    public void onComplete(SubtitleDownloadTable var1);

    public void onDownloading(int var1, SubtitleDownloadTable var2);

    public void onFail(Exception var1, SubtitleDownloadTable var2);

    public void onSaveDownload(SubtitleDownloadTable var1);

    public void onUnGzZip(SubtitleDownloadTable var1);
}

