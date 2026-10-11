/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.report;

import android.app.Application;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.google.gson.JsonObject;
import com.transsion.usercenter.profile.report.ReportViewModel$block$1;
import com.transsion.usercenter.profile.report.ReportViewModel$report$1;
import com.transsion.usercenter.profile.report.ReportViewModel$unBlock$1;
import com.transsion.usercenter.profile.report.b;
import com.transsion.usercenter.profile.report.h;
import com.transsion.usercenter.profile.report.i;
import com.transsion.usercenter.profile.report.j;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import zg.c;

public final class ReportViewModel
extends androidx.lifecycle.b {
    private final Lazy b;
    private final Lazy c;
    private final Lazy d;

    public ReportViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        object = new h();
        this.b = object = LazyKt.b((Function0)object);
        object = new i();
        this.c = object = LazyKt.b((Function0)object);
        object = new j();
        this.d = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ b0 c() {
        return ReportViewModel.m();
    }

    public static /* synthetic */ b0 d() {
        return ReportViewModel.h();
    }

    public static /* synthetic */ b e() {
        return ReportViewModel.n();
    }

    public static final /* synthetic */ b f(ReportViewModel reportViewModel) {
        return reportViewModel.k();
    }

    private static final b0 h() {
        b0 b02 = new b0();
        return b02;
    }

    private final b k() {
        return (b)this.b.getValue();
    }

    private static final b0 m() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b n() {
        return (b)zg.c.e.a().h(b.class);
    }

    public final void g(String string2) {
        String string3 = "userId";
        Intrinsics.h(string2, string3);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(string3, string2);
        n0 n02 = u0.a(this);
        ReportViewModel$block$1 reportViewModel$block$1 = new ReportViewModel$block$1(jsonObject, this, null);
        kotlinx.coroutines.i.d(n02, null, null, reportViewModel$block$1, 3, null);
    }

    public final b0 i() {
        return (b0)this.d.getValue();
    }

    public final b0 j() {
        return (b0)this.c.getValue();
    }

    public final void l(String string2, String string3, String string4) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", string2);
        jsonObject.addProperty("id", string3);
        jsonObject.addProperty("reason", string4);
        n0 n02 = u0.a(this);
        ReportViewModel$report$1 reportViewModel$report$1 = new ReportViewModel$report$1(jsonObject, this, null);
        kotlinx.coroutines.i.d(n02, null, null, reportViewModel$report$1, 3, null);
    }

    public final void o(String string2) {
        String string3 = "userId";
        Intrinsics.h(string2, string3);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(string3, string2);
        n0 n02 = u0.a(this);
        ReportViewModel$unBlock$1 reportViewModel$unBlock$1 = new ReportViewModel$unBlock$1(jsonObject, this, null);
        kotlinx.coroutines.i.d(n02, null, null, reportViewModel$unBlock$1, 3, null);
    }
}

