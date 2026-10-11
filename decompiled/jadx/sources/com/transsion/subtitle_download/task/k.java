package com.transsion.subtitle_download.task;

import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import kotlin.jvm.functions.Function0;

/* compiled from: source */
public final /* synthetic */ class k implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubtitleDownloadTable f67168a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f67169b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ l f67170c;

    public /* synthetic */ k(SubtitleDownloadTable subtitleDownloadTable, String str, l lVar) {
        this.f67168a = subtitleDownloadTable;
        this.f67169b = str;
        this.f67170c = lVar;
    }

    public final Object invoke() {
        return l.p(this.f67168a, this.f67169b, this.f67170c);
    }
}
