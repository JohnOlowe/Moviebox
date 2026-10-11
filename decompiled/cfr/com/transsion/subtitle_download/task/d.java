/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.task;

import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.task.f;
import kotlin.jvm.functions.Function1;

public final class d
implements Function1 {
    public final /* synthetic */ SubtitleDownloadTable a;

    public /* synthetic */ d(SubtitleDownloadTable subtitleDownloadTable) {
        this.a = subtitleDownloadTable;
    }

    public final Object invoke(Object object) {
        SubtitleDownloadTable subtitleDownloadTable = this.a;
        int n8 = (Integer)object;
        return f.n(subtitleDownloadTable, n8);
    }
}

