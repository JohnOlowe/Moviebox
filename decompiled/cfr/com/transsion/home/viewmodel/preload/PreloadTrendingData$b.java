/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel.preload;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j0$a;
import lg.a;
import lg.a$a;

public final class PreloadTrendingData$b
extends AbstractCoroutineContextElement
implements j0 {
    public PreloadTrendingData$b(j0$a j0$a) {
        super(j0$a);
    }

    public void o(CoroutineContext object, Throwable throwable) {
        object = a.a;
        String string2 = throwable.getMessage();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("coroutineExceptionHandler ");
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        ((a$a)object).i("PreloadTrending", string2, true);
        throwable.printStackTrace();
    }
}

