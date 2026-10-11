package com.transsion.subtitle_download;

import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public interface a {

    /* renamed from: com.transsion.subtitle_download.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public static final class C0758a {
        public static void a(a aVar, SubtitleDownloadTable subtitleDownloadTable) {
            Intrinsics.h(subtitleDownloadTable, "bean");
        }

        public static void b(a aVar, SubtitleDownloadTable subtitleDownloadTable) {
            Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
        }
    }

    void onComplete(SubtitleDownloadTable subtitleDownloadTable);

    void onDownloading(int i11, SubtitleDownloadTable subtitleDownloadTable);

    void onFail(Exception exc, SubtitleDownloadTable subtitleDownloadTable);

    void onSaveDownload(SubtitleDownloadTable subtitleDownloadTable);

    void onUnGzZip(SubtitleDownloadTable subtitleDownloadTable);
}
