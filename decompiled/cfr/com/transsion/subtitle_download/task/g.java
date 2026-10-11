/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.task;

import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.task.i;
import kotlin.jvm.functions.Function1;

public final class g
implements Function1 {
    public final /* synthetic */ SubtitleDownloadTable a;

    public /* synthetic */ g(SubtitleDownloadTable subtitleDownloadTable) {
        this.a = subtitleDownloadTable;
    }

    public final Object invoke(Object object) {
        SubtitleDownloadTable subtitleDownloadTable = this.a;
        int n8 = (Integer)object;
        return i.n(subtitleDownloadTable, n8);
    }
}

