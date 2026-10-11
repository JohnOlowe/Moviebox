/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.toolbar;

import android.graphics.Bitmap;
import com.transsion.push.feature.toolbar.ToolbarNotificationUtils$loadImages$1$image1Deferred$1;
import com.transsion.push.feature.toolbar.ToolbarNotificationUtils$loadImages$1$image2Deferred$1;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.y0;

final class ToolbarNotificationUtils$loadImages$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function2 $callback;
    final /* synthetic */ Pair $pair;
    private /* synthetic */ Object L$0;
    int label;

    ToolbarNotificationUtils$loadImages$1(Function2 function2, Pair pair, Continuation continuation) {
        this.$callback = function2;
        this.$pair = pair;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function2 function2 = this.$callback;
        Pair pair = this.$pair;
        ToolbarNotificationUtils$loadImages$1 toolbarNotificationUtils$loadImages$1 = new ToolbarNotificationUtils$loadImages$1(function2, pair, continuation);
        toolbarNotificationUtils$loadImages$1.L$0 = object;
        return toolbarNotificationUtils$loadImages$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ToolbarNotificationUtils$loadImages$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ToolbarNotificationUtils$loadImages$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3;
        block28: {
            int n8;
            block29: {
                object3 = IntrinsicsKt.f();
                int n9 = this.label;
                n8 = 2;
                int n10 = 1;
                if (n9 != 0) {
                    if (n9 != n10) {
                        if (n9 == n8) {
                            object3 = (Bitmap)this.L$0;
                            ResultKt.b(object);
                            break block28;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    object2 = (r0)this.L$0;
                    ResultKt.b(object);
                    break block29;
                }
                ResultKt.b(object);
                object = (n0)this.L$0;
                i0 i02 = y0.b();
                object2 = this.$pair;
                SuspendLambda suspendLambda = new ToolbarNotificationUtils$loadImages$1$image1Deferred$1((Pair)object2, null);
                int n11 = 2;
                Object object4 = object;
                object2 = i.b((n0)object, i02, null, suspendLambda, n11, null);
                i02 = y0.b();
                object4 = this.$pair;
                suspendLambda = new ToolbarNotificationUtils$loadImages$1$image2Deferred$1((Pair)object4, null);
                n11 = 2;
                object4 = object;
                object = i.b((n0)object, i02, null, suspendLambda, n11, null);
                this.L$0 = object;
                this.label = n10;
                object2 = object2.i(this);
                if (object2 == object3) {
                    return object3;
                }
                Object object5 = object2;
                object2 = object;
                object = object5;
            }
            object = (Bitmap)object;
            this.L$0 = object;
            this.label = n8;
            object2 = object2.i(this);
            if (object2 == object3) {
                return object3;
            }
            object3 = object;
            object = object2;
        }
        object = (Bitmap)object;
        object2 = this.$callback;
        try {
            object2.invoke(object3, object);
        }
        catch (TimeoutCancellationException timeoutCancellationException) {
            object = this.$callback;
            object.invoke(null, null);
        }
        return Unit.a;
    }
}

