/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.utils;

import android.content.Context;
import com.transsion.mbwidget.utils.BitmapUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class BitmapUtils$loadBitmap$bitmap$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $resizeUrl;
    int label;

    BitmapUtils$loadBitmap$bitmap$1(Context context, String string2, Continuation continuation) {
        this.$context = context;
        this.$resizeUrl = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Context context = this.$context;
        String string2 = this.$resizeUrl;
        object = new BitmapUtils$loadBitmap$bitmap$1(context, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BitmapUtils$loadBitmap$bitmap$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BitmapUtils$loadBitmap$bitmap$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            BitmapUtils bitmapUtils = BitmapUtils.a;
            object = this.$context;
            String string2 = this.$resizeUrl;
            this.label = n9;
            int n10 = 4;
            object = BitmapUtils.f(bitmapUtils, (Context)object, string2, 0, this, n10, null);
            if (object != object2) return object;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return object;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

