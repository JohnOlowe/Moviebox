/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.util;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.u0;

final class TimeUtilKt$countdownByFlow$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $max;
    int I$0;
    private /* synthetic */ Object L$0;
    int label;

    TimeUtilKt$countdownByFlow$1(int n8, Continuation continuation) {
        this.$max = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        int n8 = this.$max;
        TimeUtilKt$countdownByFlow$1 timeUtilKt$countdownByFlow$1 = new TimeUtilKt$countdownByFlow$1(n8, continuation);
        timeUtilKt$countdownByFlow$1.L$0 = object;
        return timeUtilKt$countdownByFlow$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (TimeUtilKt$countdownByFlow$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TimeUtilKt$countdownByFlow$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block4: {
            block5: {
                block6: {
                    var2_2 = IntrinsicsKt.f();
                    var3_3 = this.label;
                    var4_4 = -1;
                    var5_5 = 2;
                    var6_6 = 1;
                    if (var3_3 == 0) break block4;
                    if (var3_3 == var6_6) break block5;
                    if (var3_3 != var5_5) break block6;
                    var3_3 = this.I$0;
                    var7_7 = (c)this.L$0;
                    ResultKt.b(var1_1);
                    ** GOTO lbl40
                }
                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw var1_1;
            }
            var3_3 = this.I$0;
            var7_7 = (c)this.L$0;
            ResultKt.b(var1_1);
            ** GOTO lbl32
        }
        ResultKt.b(var1_1);
        var1_1 = (c)this.L$0;
        for (var3_3 = this.$max; var4_4 < var3_3; var3_3 += var4_4) {
            var7_7 = Boxing.d(var3_3);
            this.L$0 = var1_1;
            this.I$0 = var3_3;
            this.label = var6_6;
            if ((var7_7 = var1_1.emit(var7_7, this)) == var2_2) {
                return var2_2;
            }
            var7_7 = var1_1;
lbl32:
            // 2 sources

            if (var3_3 != 0) {
                this.L$0 = var7_7;
                this.I$0 = var3_3;
                this.label = var5_5;
                var8_8 = 1000L;
                var1_1 = u0.a(var8_8, this);
                if (var1_1 == var2_2) {
                    return var2_2;
                }
            }
lbl40:
            // 5 sources

            var1_1 = var7_7;
        }
        return Unit.a;
    }
}

