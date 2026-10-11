/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.premium;

import android.app.Activity;
import com.transsion.member.premium.PremiumContentController;
import kotlin.jvm.functions.Function0;

public final class b
implements Function0 {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ PremiumContentController b;

    public /* synthetic */ b(Activity activity, PremiumContentController premiumContentController) {
        this.a = activity;
        this.b = premiumContentController;
    }

    public final Object invoke() {
        Activity activity = this.a;
        PremiumContentController premiumContentController = this.b;
        return PremiumContentController.c(activity, premiumContentController);
    }
}

