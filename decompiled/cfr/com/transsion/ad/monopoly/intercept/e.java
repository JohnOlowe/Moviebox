/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.monopoly.intercept.AdResourceDownloadedHandler$a;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;

public final class e
implements Function {
    public final /* synthetic */ Function1 a;

    public /* synthetic */ e(Function1 function1) {
        this.a = function1;
    }

    public final Object apply(Object object) {
        return AdResourceDownloadedHandler$a.a(this.a, object);
    }
}

