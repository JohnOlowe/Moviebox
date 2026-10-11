package com.transsion.subtitle_download.task;

import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import kotlin.jvm.functions.Function0;

/* compiled from: source */
public final /* synthetic */ class h implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubtitleDownloadTable f67164a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f67165b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ i f67166c;

    public /* synthetic */ h(SubtitleDownloadTable subtitleDownloadTable, String str, i iVar) {
        this.f67164a = subtitleDownloadTable;
        this.f67165b = str;
        this.f67166c = iVar;
    }

    public final Object invoke() {
        return i.p(this.f67164a, this.f67165b, this.f67166c);
    }
}
