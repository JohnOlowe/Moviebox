/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.viewmodel.subscription;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.transsion.room.sub.viewmodel.subscription.SubscriptionViewModel$a;
import com.transsion.room.sub.viewmodel.subscription.SubscriptionViewModel$getSubscriptionStatsData$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lq.a;
import zg.c;

public final class SubscriptionViewModel
extends b {
    public static final SubscriptionViewModel$a k;
    private final b0 b;
    private final b0 c;
    private final b0 d;
    private final b0 e;
    private final b0 f;
    private final b0 g;
    private int h;
    private final a i;
    private String j;

    static {
        SubscriptionViewModel$a subscriptionViewModel$a;
        k = subscriptionViewModel$a = new SubscriptionViewModel$a(null);
    }

    public SubscriptionViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        this.b = object = new b0();
        this.c = object = new b0();
        this.d = object = new b0();
        this.e = object = new b0();
        this.f = object = new b0();
        this.g = object = new b0();
        this.h = 1;
        this.i = object = (a)zg.c.e.a().h(a.class);
    }

    public static final /* synthetic */ a c(SubscriptionViewModel subscriptionViewModel) {
        return subscriptionViewModel.i;
    }

    public final b0 d() {
        return this.b;
    }

    public final void e(String string2) {
        Intrinsics.h(string2, "uid");
        this.j = string2;
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        SubscriptionViewModel$getSubscriptionStatsData$1 subscriptionViewModel$getSubscriptionStatsData$1 = new SubscriptionViewModel$getSubscriptionStatsData$1(this, string2, null);
        kotlinx.coroutines.i.d(n02, i02, null, subscriptionViewModel$getSubscriptionStatsData$1, 2, null);
    }
}

