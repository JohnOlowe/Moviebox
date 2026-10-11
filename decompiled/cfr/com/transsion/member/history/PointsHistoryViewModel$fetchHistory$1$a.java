/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.history;

import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.m;
import kotlin.jvm.internal.Intrinsics;
import lz.h;

final class PointsHistoryViewModel$fetchHistory$1$a
implements h {
    public static final PointsHistoryViewModel$fetchHistory$1$a a;

    static {
        PointsHistoryViewModel$fetchHistory$1$a pointsHistoryViewModel$fetchHistory$1$a;
        a = pointsHistoryViewModel$fetchHistory$1$a = new PointsHistoryViewModel$fetchHistory$1$a();
    }

    PointsHistoryViewModel$fetchHistory$1$a() {
    }

    public final m a(Throwable throwable) {
        Intrinsics.h(throwable, "it");
        return j.l(throwable);
    }
}

