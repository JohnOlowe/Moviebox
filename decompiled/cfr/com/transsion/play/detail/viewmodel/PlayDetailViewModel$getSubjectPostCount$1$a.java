/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.play.detail.viewmodel;

import com.transsion.moviedetailapi.bean.SubjectPostCount;
import com.transsion.play.detail.viewmodel.PlayDetailViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class PlayDetailViewModel$getSubjectPostCount$1$a
implements c {
    final /* synthetic */ PlayDetailViewModel a;

    PlayDetailViewModel$getSubjectPostCount$1$a(PlayDetailViewModel playDetailViewModel) {
        this.a = playDetailViewModel;
    }

    public final Object a(SubjectPostCount subjectPostCount, Continuation continuation) {
        PlayDetailViewModel.d(this.a).n(subjectPostCount);
        return Unit.a;
    }
}

