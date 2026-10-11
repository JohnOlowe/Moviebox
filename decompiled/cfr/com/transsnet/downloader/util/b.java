/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import android.content.Context;
import com.transsnet.downloader.util.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;

public final class b
implements Function0 {
    public final /* synthetic */ Ref$BooleanRef a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ b(Ref$BooleanRef ref$BooleanRef, Context context, String string2, Function0 function0) {
        this.a = ref$BooleanRef;
        this.b = context;
        this.c = string2;
        this.d = function0;
    }

    public final Object invoke() {
        Ref$BooleanRef ref$BooleanRef = this.a;
        Context context = this.b;
        String string2 = this.c;
        Function0 function0 = this.d;
        return com.transsnet.downloader.util.d.b(ref$BooleanRef, context, string2, function0);
    }
}

