/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.viewmodel.subscription;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.transsion.room.sub.viewmodel.subscription.SubFollowingsViewModel$a;
import com.transsion.room.sub.viewmodel.subscription.SubFollowingsViewModel$getSubscriptionFollowingsData$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;
import zg.c;

public final class SubFollowingsViewModel
extends b {
    public static final SubFollowingsViewModel$a g;
    private String b;
    private int c;
    private boolean d;
    private final lq.b e;
    private final b0 f;

    static {
        SubFollowingsViewModel$a subFollowingsViewModel$a;
        g = subFollowingsViewModel$a = new SubFollowingsViewModel$a(null);
    }

    public SubFollowingsViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        this.c = 8;
        this.e = object = (lq.b)zg.c.e.a().h(lq.b.class);
        this.f = object = new b0();
    }

    public static final /* synthetic */ int c(SubFollowingsViewModel subFollowingsViewModel) {
        return subFollowingsViewModel.c;
    }

    public static final /* synthetic */ lq.b d(SubFollowingsViewModel subFollowingsViewModel) {
        return subFollowingsViewModel.e;
    }

    public final b0 e() {
        return this.f;
    }

    public final void f(String string2) {
        this.b = string2;
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        SubFollowingsViewModel$getSubscriptionFollowingsData$1 subFollowingsViewModel$getSubscriptionFollowingsData$1 = new SubFollowingsViewModel$getSubscriptionFollowingsData$1(this, string2, null);
        i.d(n02, i02, null, subFollowingsViewModel$getSubscriptionFollowingsData$1, 2, null);
    }

    public final boolean g() {
        return this.d;
    }

    public final void h(String string2) {
        int n8;
        this.d = false;
        boolean bl = true;
        String string3 = "SubFollowingsViewModel";
        if (string2 != null && (n8 = string2.length()) != 0) {
            a$a a$a = a.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("loadMore: load nextCursor=");
            charSequence.append(string2);
            charSequence = charSequence.toString();
            a$a.c(string3, (String)charSequence, bl);
            this.f(string2);
            return;
        }
        a.a.x(string3, "loadMore: nextPage is null or empty, cannot load more", bl);
        this.f.n(null);
    }

    public final void i() {
        Object object = a.a;
        boolean bl = true;
        ((a$a)object).c("SubFollowingsViewModel", "refresh: reset page to 1 and load first page", bl);
        this.b = object = "";
        this.d = bl;
        this.f((String)object);
    }
}

