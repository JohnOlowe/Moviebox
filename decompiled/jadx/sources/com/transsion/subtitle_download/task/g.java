package com.transsion.subtitle_download.task;

import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class g implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubtitleDownloadTable f67163a;

    public /* synthetic */ g(SubtitleDownloadTable subtitleDownloadTable) {
        this.f67163a = subtitleDownloadTable;
    }

    public final Object invoke(Object obj) {
        return i.o(this.f67163a, ((Integer) obj).intValue());
    }
}
