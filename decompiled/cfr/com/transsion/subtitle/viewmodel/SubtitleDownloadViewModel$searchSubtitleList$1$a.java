/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.viewmodel;

import com.transsion.subtitle.bean.SubtitleSearchListBean;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class SubtitleDownloadViewModel$searchSubtitleList$1$a
implements c {
    final /* synthetic */ SubtitleDownloadViewModel a;

    SubtitleDownloadViewModel$searchSubtitleList$1$a(SubtitleDownloadViewModel subtitleDownloadViewModel) {
        this.a = subtitleDownloadViewModel;
    }

    public final Object a(SubtitleSearchListBean subtitleSearchListBean, Continuation continuation) {
        this.a.o().n(subtitleSearchListBean);
        return Unit.a;
    }
}

