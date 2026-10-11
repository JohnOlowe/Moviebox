/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.viewmodel.subscription;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.transsion.room.sub.viewmodel.subscription.SubscriptionFeedListViewModel$a;
import com.transsion.room.sub.viewmodel.subscription.SubscriptionFeedListViewModel$getSubscriptionFeedData$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a$a;
import lq.a;
import zg.c;

public final class SubscriptionFeedListViewModel
extends b {
    public static final SubscriptionFeedListViewModel$a f;
    private static int g;
    private String b;
    private boolean c;
    private final a d;
    private final b0 e;

    static {
        SubscriptionFeedListViewModel$a subscriptionFeedListViewModel$a;
        f = subscriptionFeedListViewModel$a = new SubscriptionFeedListViewModel$a(null);
        g = 8;
    }

    public SubscriptionFeedListViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        this.d = object = (a)zg.c.e.a().h(a.class);
        this.e = object = new b0();
    }

    public static final /* synthetic */ int c() {
        return g;
    }

    public static final /* synthetic */ a d(SubscriptionFeedListViewModel subscriptionFeedListViewModel) {
        return subscriptionFeedListViewModel.d;
    }

    public final b0 e() {
        return this.e;
    }

    public final void f(String string2) {
        this.b = string2;
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        SubscriptionFeedListViewModel$getSubscriptionFeedData$1 subscriptionFeedListViewModel$getSubscriptionFeedData$1 = new SubscriptionFeedListViewModel$getSubscriptionFeedData$1(this, string2, null);
        i.d(n02, i02, null, subscriptionFeedListViewModel$getSubscriptionFeedData$1, 2, null);
    }

    public final boolean g() {
        return this.c;
    }

    public final void h(String string2) {
        int n8;
        this.c = false;
        boolean bl = true;
        String string3 = "SubscriptionFeedListViewModel";
        if (string2 != null && (n8 = string2.length()) != 0) {
            a$a a$a = lg.a.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("loadMore: load nextCursor=");
            charSequence.append(string2);
            charSequence = charSequence.toString();
            a$a.c(string3, (String)charSequence, bl);
            this.f(string2);
            return;
        }
        lg.a.a.x(string3, "loadMore: nextCursor is null or empty, cannot load more", bl);
        this.e.n(null);
    }

    public final void i() {
        a$a a$a = lg.a.a;
        boolean bl = true;
        a$a.c("SubscriptionFeedListViewModel", "refresh: reset page to 1 and load first page", bl);
        this.c = bl;
        this.f("");
    }
}

