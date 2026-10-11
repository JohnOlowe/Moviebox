package com.transsion.subtitle_download.task;

import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class d implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubtitleDownloadTable f67159a;

    public /* synthetic */ d(SubtitleDownloadTable subtitleDownloadTable) {
        this.f67159a = subtitleDownloadTable;
    }

    public final Object invoke(Object obj) {
        return f.o(this.f67159a, ((Integer) obj).intValue());
    }
}
