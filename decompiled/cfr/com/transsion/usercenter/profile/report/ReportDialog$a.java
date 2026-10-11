/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.report;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.usercenter.profile.report.ReportDialog;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ReportDialog$a {
    private ReportDialog$a() {
    }

    public /* synthetic */ ReportDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final ReportDialog a(String object, String object2) {
        Pair[] pairArray = "id";
        Intrinsics.h(object2, (String)pairArray);
        ReportDialog reportDialog = new ReportDialog();
        object = TuplesKt.a("report_type", object);
        object2 = TuplesKt.a(pairArray, object2);
        pairArray = new Pair[]{object, object2};
        object = d.b(pairArray);
        reportDialog.setArguments((Bundle)object);
        return reportDialog;
    }
}

