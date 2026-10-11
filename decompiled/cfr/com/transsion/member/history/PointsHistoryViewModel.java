/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.history;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.member.history.PointsHistoryViewModel$fetchHistory$1;
import com.transsion.member.history.e;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import vm.a;
import zg.c;

public final class PointsHistoryViewModel
extends t0 {
    private final Lazy a;
    private final b0 b;

    public PointsHistoryViewModel() {
        Object object = new e();
        this.a = object = LazyKt.b((Function0)object);
        this.b = object = new b0();
    }

    public static /* synthetic */ a b() {
        return PointsHistoryViewModel.g();
    }

    public static final /* synthetic */ a c(PointsHistoryViewModel pointsHistoryViewModel) {
        return pointsHistoryViewModel.f();
    }

    private final a f() {
        return (a)this.a.getValue();
    }

    private static final a g() {
        return (a)c.e.a().h(a.class);
    }

    public final void d(String string2) {
        Intrinsics.h(string2, "page");
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        PointsHistoryViewModel$fetchHistory$1 pointsHistoryViewModel$fetchHistory$1 = new PointsHistoryViewModel$fetchHistory$1(this, string2, null);
        i.d(n02, i02, null, pointsHistoryViewModel$fetchHistory$1, 2, null);
    }

    public final b0 e() {
        return this.b;
    }
}

