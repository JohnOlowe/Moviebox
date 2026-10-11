/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.strategy;

import android.app.Activity;
import com.android.billingclient.api.n;
import com.android.billingclient.api.s;
import com.transsion.payment.lib.b;
import com.transsion.payment.lib.strategy.GoogleStrategy;
import java.util.List;

public final class f
implements s {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ String b;
    public final /* synthetic */ GoogleStrategy c;
    public final /* synthetic */ b d;
    public final /* synthetic */ Activity e;

    public /* synthetic */ f(boolean bl, String string2, GoogleStrategy googleStrategy, b b9, Activity activity) {
        this.a = bl;
        this.b = string2;
        this.c = googleStrategy;
        this.d = b9;
        this.e = activity;
    }

    public final void a(n n8, List list2) {
        boolean bl = this.a;
        String string2 = this.b;
        GoogleStrategy googleStrategy = this.c;
        b b9 = this.d;
        Activity activity = this.e;
        GoogleStrategy.d(bl, string2, googleStrategy, b9, activity, n8, list2);
    }
}

