/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.task;

import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.task.f;
import kotlin.jvm.functions.Function0;

public final class e
implements Function0 {
    public final /* synthetic */ SubtitleDownloadTable a;
    public final /* synthetic */ String b;
    public final /* synthetic */ f c;

    public /* synthetic */ e(SubtitleDownloadTable subtitleDownloadTable, String string2, f f9) {
        this.a = subtitleDownloadTable;
        this.b = string2;
        this.c = f9;
    }

    public final Object invoke() {
        SubtitleDownloadTable subtitleDownloadTable = this.a;
        String string2 = this.b;
        f f9 = this.c;
        return f.m(subtitleDownloadTable, string2, f9);
    }
}

