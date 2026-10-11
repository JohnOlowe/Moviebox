/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.toolbar;

import com.blankj.utilcode.util.o;
import com.transsion.push.feature.toolbar.ToolbarNoticeConfig;
import com.transsion.push.feature.toolbar.ToolbarNotificationUtils;
import com.transsion.push.feature.toolbar.ToolbarNotificationUtils$checkNotice$1$1$1;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;
import sm.f;

final class ToolbarNotificationUtils$checkNotice$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;

    ToolbarNotificationUtils$checkNotice$1(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ToolbarNotificationUtils$checkNotice$1 toolbarNotificationUtils$checkNotice$1 = new ToolbarNotificationUtils$checkNotice$1(continuation);
        toolbarNotificationUtils$checkNotice$1.L$0 = object;
        return toolbarNotificationUtils$checkNotice$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ToolbarNotificationUtils$checkNotice$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ToolbarNotificationUtils$checkNotice$1)object).invokeSuspend(object2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block8: {
            block10: {
                block9: {
                    block11: {
                        var2_4 = IntrinsicsKt.f();
                        var3_5 = this.label;
                        var4_6 = 1;
                        if (var3_5 == 0) break block11;
                        if (var3_5 != var4_6) {
                            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw var1_1;
                        }
                        try {
                            ResultKt.b(var1_1);
                            ** GOTO lbl-1000
                        }
                        catch (Throwable var1_2) {
                            break block8;
                        }
                    }
                    ResultKt.b(var1_1);
                    var1_1 = (n0)this.L$0;
                    {
                        var1_1 = Result.Companion;
                        var5_7 = a.a;
                        var6_8 = "ToolbarNo";
                        var7_9 = "checkNotice-----";
                        var8_10 = 4;
                        a$a.v((a$a)var5_7, (String)var6_8, var7_9, false, var8_10, null);
                        var1_1 = null;
                        try {
                            var9_11 = f.c;
                            var9_11 = var9_11.a();
                            var5_7 = "sa_toolbar_notice";
                            var6_8 = null;
                            var10_12 = 2;
                            var9_11 = f.d((f)var9_11, (String)var5_7, false, var10_12, null);
                            if (var9_11 == null || (var9_11 = var9_11.getValue()) == null) break block9;
                            var5_7 = ToolbarNoticeConfig.class;
                            var9_11 = o.d((String)var9_11, (Class)var5_7);
                            var9_11 = (ToolbarNoticeConfig)var9_11;
                            break block10;
                        }
                        catch (Exception v0) {}
                    }
                }
                var3_5 = 0;
                var9_11 = null;
            }
            var11_13 = var9_11 != null ? var9_11.getDays() : 3;
            {
                ToolbarNotificationUtils.g((ToolbarNoticeConfig)var9_11);
                var6_8 = ToolbarNotificationUtils.a;
                ToolbarNotificationUtils.e((ToolbarNotificationUtils)var6_8, (ToolbarNoticeConfig)var9_11);
                var3_5 = (int)ToolbarNotificationUtils.c((ToolbarNotificationUtils)var6_8, var11_13);
                if (var3_5 == 0) ** GOTO lbl-1000
                var9_11 = y0.c();
                var5_7 = new ToolbarNotificationUtils$checkNotice$1$1$1(null);
                this.label = var4_6;
                var1_1 = i.g((CoroutineContext)var9_11, (Function2)var5_7, this);
                if (var1_1 != var2_4) ** GOTO lbl-1000
                return var2_4;
            }
lbl-1000:
            // 3 sources

            {
                var1_1 = Unit.a;
                Result.constructor-impl(var1_1);
                return Unit.a;
            }
        }
        var2_4 = Result.Companion;
        var1_3 = ResultKt.a(var1_2);
        Result.constructor-impl(var1_3);
        return Unit.a;
    }
}

