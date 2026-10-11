/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import android.app.Application;
import androidx.lifecycle.v0$a;
import com.transsion.home.viewmodel.TrendingUGCViewModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class TrendingUGCViewModel$a {
    private TrendingUGCViewModel$a() {
    }

    public /* synthetic */ TrendingUGCViewModel$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final TrendingUGCViewModel a(Application object) {
        Intrinsics.h(object, "application");
        Object object2 = TrendingUGCViewModel.k();
        if (object2 == null) {
            object = v0$a.e.a((Application)object);
            object2 = TrendingUGCViewModel.class;
            object = (TrendingUGCViewModel)((v0$a)object).create((Class)object2);
            TrendingUGCViewModel.o((TrendingUGCViewModel)object);
        }
        return TrendingUGCViewModel.k();
    }
}

