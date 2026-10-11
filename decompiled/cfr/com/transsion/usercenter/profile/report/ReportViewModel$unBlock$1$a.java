/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.report;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.usercenter.profile.report.ReportViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class ReportViewModel$unBlock$1$a
implements c {
    final /* synthetic */ ReportViewModel a;

    ReportViewModel$unBlock$1$a(ReportViewModel reportViewModel) {
        this.a = reportViewModel;
    }

    public final Object a(BaseDto baseDto, Continuation continuation) {
        this.a.i().q(baseDto);
        return Unit.a;
    }
}

