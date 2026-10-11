/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import android.net.Uri;
import android.util.Log;
import ds.c;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SplashActivity$toMain$1$1$onResolved$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Uri $uri;
    int label;

    SplashActivity$toMain$1$1$onResolved$2(Uri uri, Continuation continuation) {
        this.$uri = uri;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Uri uri = this.$uri;
        object = new SplashActivity$toMain$1$1$onResolved$2(uri, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SplashActivity$toMain$1$1$onResolved$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SplashActivity$toMain$1$1$onResolved$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$uri;
            try {
                c.j((Uri)object);
            }
            catch (Exception exception) {
                object = exception.getMessage();
                CharSequence charSequence = new StringBuilder();
                String string2 = "error ";
                charSequence.append(string2);
                charSequence.append((String)object);
                object = charSequence.toString();
                charSequence = "DeeplinkHelper";
                Log.e((String)charSequence, (String)object);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

