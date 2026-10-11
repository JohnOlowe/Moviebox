/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.viewmodel.subscription;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.transsion.room.sub.fragment.subscription.SubscriptionFragment$TabType;
import com.transsion.room.sub.viewmodel.subscription.UgcTrendingHomeViewModel$a;
import com.transsion.room.sub.viewmodel.subscription.UgcTrendingHomeViewModel$getUgcHomeTrendingData$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;
import lq.c;

public final class UgcTrendingHomeViewModel
extends b {
    public static final UgcTrendingHomeViewModel$a i;
    private Integer b;
    private Integer c;
    private final c d;
    private String e;
    private SubscriptionFragment$TabType f;
    private boolean g;
    private final b0 h;

    static {
        UgcTrendingHomeViewModel$a ugcTrendingHomeViewModel$a;
        i = ugcTrendingHomeViewModel$a = new UgcTrendingHomeViewModel$a(null);
    }

    public UgcTrendingHomeViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        this.b = object = Integer.valueOf(1);
        this.c = object = Integer.valueOf(8);
        this.d = object = (c)zg.c.e.a().h(c.class);
        this.e = "";
        object = SubscriptionFragment$TabType.HOTTEST;
        this.f = object;
        object = new b0();
        this.h = object;
    }

    public static final /* synthetic */ Integer c(UgcTrendingHomeViewModel ugcTrendingHomeViewModel) {
        return ugcTrendingHomeViewModel.c;
    }

    public static final /* synthetic */ c d(UgcTrendingHomeViewModel ugcTrendingHomeViewModel) {
        return ugcTrendingHomeViewModel.d;
    }

    public final void e(Integer n8, String string2) {
        this.e = string2;
        this.b = n8;
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        UgcTrendingHomeViewModel$getUgcHomeTrendingData$1 ugcTrendingHomeViewModel$getUgcHomeTrendingData$1 = new UgcTrendingHomeViewModel$getUgcHomeTrendingData$1(n8, this, string2, null);
        kotlinx.coroutines.i.d(n02, i02, null, ugcTrendingHomeViewModel$getUgcHomeTrendingData$1, 2, null);
    }

    public final b0 f() {
        return this.h;
    }

    public final boolean g() {
        return this.g;
    }

    public final void h(Integer n8) {
        int n9;
        String string2 = null;
        this.g = false;
        boolean bl = true;
        String string3 = "UgcTrendingHomeViewModel";
        if (n8 != null && (n9 = n8.intValue()) <= 0) {
            a.a.x(string3, "loadMore: nextPage is null or empty, cannot load more", bl);
            this.h.n(null);
            return;
        }
        a$a a$a = a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("loadMore: load nextPage=");
        charSequence.append(n8);
        charSequence = charSequence.toString();
        a$a.c(string3, (String)charSequence, bl);
        string2 = this.e;
        this.e(n8, string2);
    }

    public final void i() {
        Object object = a.a;
        int n8 = 1;
        ((a$a)object).c("UgcTrendingHomeViewModel", "refresh: reset page to 1 and load first page", n8 != 0);
        this.b = object = Integer.valueOf(n8);
        this.e = object = this.f.getApiValue();
        this.g = n8;
        Integer n9 = this.b;
        this.e(n9, (String)object);
    }
}

