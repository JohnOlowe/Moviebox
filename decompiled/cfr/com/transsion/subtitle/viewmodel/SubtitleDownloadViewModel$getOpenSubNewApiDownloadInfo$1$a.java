/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.subtitle.bean.OpenSubtitleDownloadInfo;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import eu.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class SubtitleDownloadViewModel$getOpenSubNewApiDownloadInfo$1$a
implements c {
    final /* synthetic */ a a;
    final /* synthetic */ SubtitleDownloadViewModel b;

    SubtitleDownloadViewModel$getOpenSubNewApiDownloadInfo$1$a(a a9, SubtitleDownloadViewModel subtitleDownloadViewModel) {
        this.a = a9;
        this.b = subtitleDownloadViewModel;
    }

    public final Object a(OpenSubtitleDownloadInfo object, Continuation object2) {
        int n8;
        if (object != null && (n8 = (object2 = ((OpenSubtitleDownloadInfo)object).getLink()).length()) > 0) {
            object2 = this.a.b();
            object = ((OpenSubtitleDownloadInfo)object).getLink();
            ((SubtitleDownloadTable)object2).setUrl((String)object);
            object = this.b.l();
            object2 = this.a;
            ((b0)object).n(object2);
        }
        return Unit.a;
    }
}

