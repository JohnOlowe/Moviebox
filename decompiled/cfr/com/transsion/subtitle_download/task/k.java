/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.task;

import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.task.l;
import kotlin.jvm.functions.Function0;

public final class k
implements Function0 {
    public final /* synthetic */ SubtitleDownloadTable a;
    public final /* synthetic */ String b;
    public final /* synthetic */ l c;

    public /* synthetic */ k(SubtitleDownloadTable subtitleDownloadTable, String string2, l l8) {
        this.a = subtitleDownloadTable;
        this.b = string2;
        this.c = l8;
    }

    public final Object invoke() {
        SubtitleDownloadTable subtitleDownloadTable = this.a;
        String string2 = this.b;
        l l8 = this.c;
        return l.m(subtitleDownloadTable, string2, l8);
    }
}

