/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.moviedetailapi.AbsSubjectListViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class AbsSubjectListViewModel$deletePost$1$a
implements c {
    final /* synthetic */ AbsSubjectListViewModel a;

    AbsSubjectListViewModel$deletePost$1$a(AbsSubjectListViewModel absSubjectListViewModel) {
        this.a = absSubjectListViewModel;
    }

    public final Object a(BaseDto baseDto, Continuation continuation) {
        this.a.p().q(baseDto);
        return Unit.a;
    }
}

