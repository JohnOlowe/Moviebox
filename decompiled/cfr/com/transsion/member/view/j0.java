/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.view.View;
import com.transsion.member.view.PremiumContentView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class j0
implements Function1 {
    public final /* synthetic */ Function0 a;

    public /* synthetic */ j0(Function0 function0) {
        this.a = function0;
    }

    public final Object invoke(Object object) {
        Function0 function0 = this.a;
        object = (View)object;
        return PremiumContentView.a(function0, (View)object);
    }
}

