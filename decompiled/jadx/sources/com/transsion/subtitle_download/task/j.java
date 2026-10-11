package com.transsion.subtitle_download.task;

import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class j implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubtitleDownloadTable f67167a;

    public /* synthetic */ j(SubtitleDownloadTable subtitleDownloadTable) {
        this.f67167a = subtitleDownloadTable;
    }

    public final Object invoke(Object obj) {
        return l.o(this.f67167a, ((Integer) obj).intValue());
    }
}
