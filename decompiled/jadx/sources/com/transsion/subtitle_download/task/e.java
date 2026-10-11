package com.transsion.subtitle_download.task;

import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import kotlin.jvm.functions.Function0;

/* compiled from: source */
public final /* synthetic */ class e implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubtitleDownloadTable f67160a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f67161b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ f f67162c;

    public /* synthetic */ e(SubtitleDownloadTable subtitleDownloadTable, String str, f fVar) {
        this.f67160a = subtitleDownloadTable;
        this.f67161b = str;
        this.f67162c = fVar;
    }

    public final Object invoke() {
        return f.p(this.f67160a, this.f67161b, this.f67162c);
    }
}
