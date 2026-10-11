/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.report;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.usercenter.profile.report.ReportDialog;
import kotlin.jvm.functions.Function1;

public final class d
implements Function1 {
    public final /* synthetic */ ReportDialog a;

    public /* synthetic */ d(ReportDialog reportDialog) {
        this.a = reportDialog;
    }

    public final Object invoke(Object object) {
        ReportDialog reportDialog = this.a;
        object = (BaseDto)object;
        return ReportDialog.n0(reportDialog, (BaseDto)object);
    }
}

