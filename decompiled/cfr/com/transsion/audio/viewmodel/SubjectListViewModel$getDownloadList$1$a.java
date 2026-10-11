/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.viewmodel;

import com.transsion.audio.viewmodel.SubjectListViewModel;
import com.transsnet.downloader.bean.DownloadListBean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class SubjectListViewModel$getDownloadList$1$a
implements c {
    final /* synthetic */ SubjectListViewModel a;

    SubjectListViewModel$getDownloadList$1$a(SubjectListViewModel subjectListViewModel) {
        this.a = subjectListViewModel;
    }

    public final Object a(DownloadListBean downloadListBean, Continuation continuation) {
        this.a.f().n(downloadListBean);
        return Unit.a;
    }
}

