/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.prize;

import android.content.Context;
import android.view.View;
import com.transsion.rewardscenter.prize.b;
import kotlin.jvm.functions.Function1;

public final class a
implements Function1 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ b c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ a(boolean bl, Context context, b b9, boolean bl2) {
        this.a = bl;
        this.b = context;
        this.c = b9;
        this.d = bl2;
    }

    public final Object invoke(Object object) {
        boolean bl = this.a;
        Context context = this.b;
        b b9 = this.c;
        boolean bl2 = this.d;
        object = (View)object;
        return com.transsion.rewardscenter.prize.b.y(bl, context, b9, bl2, (View)object);
    }
}

