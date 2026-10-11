/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.toolbar;

import com.transsion.push.feature.toolbar.ToolbarNotificationUtils$loadImageAsBitmap$2$a;
import ej.f;
import ej.f$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.n0;
import oh.c;
import oh.c$a;

final class ToolbarNotificationUtils$loadImageAsBitmap$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $dp20;
    final /* synthetic */ String $url;
    int I$0;
    Object L$0;
    int label;

    ToolbarNotificationUtils$loadImageAsBitmap$2(String string2, int n8, Continuation continuation) {
        this.$url = string2;
        this.$dp20 = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$url;
        int n8 = this.$dp20;
        object = new ToolbarNotificationUtils$loadImageAsBitmap$2(string2, n8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ToolbarNotificationUtils$loadImageAsBitmap$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ToolbarNotificationUtils$loadImageAsBitmap$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                object2 = (String)this.L$0;
                ResultKt.b(object);
                return object;
            }
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = this.$url;
        int n10 = this.$dp20;
        this.L$0 = object;
        this.I$0 = n10;
        this.label = n9;
        Object object3 = IntrinsicsKt.c(this);
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl((Continuation)object3, n9);
        cancellableContinuationImpl.initCancellability();
        c$a c$a = c.a;
        object3 = f.a;
        int n11 = 4;
        boolean bl = true;
        object = f$a.e((f$a)object3, (String)object, n10, false, bl, n11, null);
        object3 = new ToolbarNotificationUtils$loadImageAsBitmap$2$a(cancellableContinuationImpl);
        c$a.b((String)object, (Function1)object3);
        object = cancellableContinuationImpl.getResult();
        object3 = IntrinsicsKt.f();
        if (object == object3) {
            DebugProbesKt.c(this);
        }
        if (object != object2) return object;
        return object2;
    }
}

