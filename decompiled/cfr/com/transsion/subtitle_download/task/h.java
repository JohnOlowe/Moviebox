/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.task;

import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.task.i;
import kotlin.jvm.functions.Function0;

public final class h
implements Function0 {
    public final /* synthetic */ SubtitleDownloadTable a;
    public final /* synthetic */ String b;
    public final /* synthetic */ i c;

    public /* synthetic */ h(SubtitleDownloadTable subtitleDownloadTable, String string2, i i8) {
        this.a = subtitleDownloadTable;
        this.b = string2;
        this.c = i8;
    }

    public final Object invoke() {
        SubtitleDownloadTable subtitleDownloadTable = this.a;
        String string2 = this.b;
        i i8 = this.c;
        return i.m(subtitleDownloadTable, string2, i8);
    }
}

