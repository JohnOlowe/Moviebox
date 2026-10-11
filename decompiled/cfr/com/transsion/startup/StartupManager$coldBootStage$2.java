/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup;

import android.content.Context;
import com.therouter.TheRouter;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IMemberApi$a;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.payment.lib.f;
import com.transsion.push.utils.k;
import com.transsion.spwaitkiller.SpWaitKiller;
import com.transsion.spwaitkiller.gchacker.GCHacker;
import com.transsion.startup.StartupManager;
import com.transsion.startup.work.a;
import com.transsion.subtitle.h;
import com.transsion.usercenter.setting.labelsfeedback.UploadInit;
import com.transsion.wrapperadapi.IWrapperAdApi;
import com.transsnet.downloader.manager.p;
import ih.b;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import lg.a$a;
import om.e;

final class StartupManager$coldBootStage$2
extends SuspendLambda
implements Function2 {
    int I$0;
    int I$1;
    Object L$0;
    int label;
    final /* synthetic */ StartupManager this$0;

    StartupManager$coldBootStage$2(StartupManager startupManager, Continuation continuation) {
        this.this$0 = startupManager;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        StartupManager startupManager = this.this$0;
        object = new StartupManager$coldBootStage$2(startupManager, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (StartupManager$coldBootStage$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((StartupManager$coldBootStage$2)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block26: {
            block22: {
                block23: {
                    block24: {
                        block25: {
                            var2_2 = IntrinsicsKt.f();
                            var3_3 = this.label;
                            var4_4 = 1;
                            var5_5 = 0;
                            var6_6 = "app";
                            switch (var3_3) {
                                default: {
                                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw var1_1;
                                }
                                case 6: {
                                    var3_3 = this.I$1;
                                    var5_5 = this.I$0;
                                    var7_7 = (StartupManager)this.L$0;
                                    ResultKt.b(var1_1);
                                    while (true) {
                                        var1_1 = var7_7;
                                        break block22;
                                        break;
                                    }
                                }
                                case 5: {
                                    var3_3 = this.I$1;
                                    var5_5 = this.I$0;
                                    var7_7 = (StartupManager)this.L$0;
                                    ResultKt.b(var1_1);
                                    ** GOTO lbl140
                                }
                                case 4: {
                                    ResultKt.b(var1_1);
                                    break block23;
                                }
                                case 3: {
                                    ResultKt.b(var1_1);
                                    break block24;
                                }
                                case 2: {
                                    ResultKt.b(var1_1);
                                    break block25;
                                }
                                case 1: {
                                    ResultKt.b(var1_1);
                                    break;
                                }
                                case 0: {
                                    ResultKt.b(var1_1);
                                    StartupManager.r(this.this$0);
                                    StartupManager.i(this.this$0);
                                    var1_1 = b.a;
                                    var8_8 = StartupManager.f(this.this$0);
                                    if (var8_8 == null) {
                                        Intrinsics.z(var6_6);
                                        var3_3 = 0;
                                        var8_8 = null;
                                    }
                                    var1_1.b((Context)var8_8);
                                    StartupManager.k(this.this$0);
                                    f.b.a().g();
                                    var8_8 = new Object[]{};
                                    var1_1 = (IMemberApi)TheRouter.d(IMemberApi.class, (Object[])var8_8);
                                    if (var1_1 != null) {
                                        IMemberApi$a.a((IMemberApi)var1_1, null, var4_4, null);
                                    }
                                    if ((var1_1 = (IPremiumApi)TheRouter.d(IPremiumApi.class, (Object[])(var8_8 = new Object[0]))) != null) {
                                        var1_1.g(null);
                                    }
                                    var1_1 = lg.a.a;
                                    var9_9 = 4;
                                    var10_10 = "StartupManager";
                                    var11_11 = "stage 2 end";
                                    var7_7 = var1_1;
                                    a$a.f((a$a)var1_1, (String)var10_10, var11_11, false, var9_9, null);
                                    StartupManager.o(this.this$0);
                                    StartupManager.t(this.this$0);
                                    StartupManager.j(this.this$0);
                                    StartupManager.p(this.this$0);
                                    StartupManager.s(this.this$0);
                                    StartupManager.q(this.this$0);
                                    StartupManager.m(this.this$0);
                                    var8_8 = SpWaitKiller.Companion;
                                    var7_7 = StartupManager.f(this.this$0);
                                    if (var7_7 == null) {
                                        Intrinsics.z(var6_6);
                                        var12_12 = 0;
                                        var7_7 = null;
                                    }
                                    var8_8.builder((Context)var7_7).build().work();
                                    GCHacker.INSTANCE.hookGCTimeout();
                                    var9_9 = 4;
                                    var10_10 = "StartupManager";
                                    var11_11 = "stage 3 end";
                                    var7_7 = var1_1;
                                    a$a.f((a$a)var1_1, (String)var10_10, var11_11, false, var9_9, null);
                                    StartupManager.l(this.this$0, (boolean)var4_4);
                                    var8_8 = new Object[]{};
                                    var1_1 = (IWrapperAdApi)TheRouter.d(IWrapperAdApi.class, (Object[])var8_8);
                                    if (var1_1 == null) break;
                                    this.label = var4_4;
                                    if ((var1_1 = var1_1.a(this)) != var2_2) break;
                                    return var2_2;
                                }
                            }
                            this.label = var13_13 = 2;
                            var14_14 = 5000L;
                            var1_1 = u0.a(var14_14, this);
                            if (var1_1 == var2_2) {
                                return var2_2;
                            }
                        }
                        k.a.q();
                        var1_1 = a.a;
                        var8_8 = StartupManager.f(this.this$0);
                        if (var8_8 == null) {
                            Intrinsics.z(var6_6);
                            var3_3 = 0;
                            var8_8 = null;
                        }
                        var1_1.a((Context)var8_8);
                        this.label = var13_13 = 3;
                        var14_14 = 10000L;
                        var1_1 = u0.a(var14_14, this);
                        if (var1_1 == var2_2) {
                            return var2_2;
                        }
                    }
                    h.a.b().init();
                    var1_1 = p.a;
                    var8_8 = StartupManager.f(this.this$0);
                    if (var8_8 == null) {
                        Intrinsics.z(var6_6);
                        var3_3 = 0;
                        var8_8 = null;
                    }
                    var1_1.a((Context)var8_8);
                    e.a.d();
                    UploadInit.a.g();
                    var1_1 = this.this$0;
                    this.label = var3_3 = 4;
                    var1_1 = StartupManager.y((StartupManager)var1_1, this);
                    if (var1_1 == var2_2) {
                        return var2_2;
                    }
                }
                var1_1 = this.this$0;
                var3_3 = -1 >>> 1;
lbl127:
                // 2 sources

                while (var5_5 < var3_3) {
                    this.L$0 = var1_1;
                    this.I$0 = var3_3;
                    this.I$1 = var5_5;
                    this.label = var12_12 = 5;
                    var14_14 = 240000L;
                    var7_7 = u0.a(var14_14, this);
                    if (var7_7 == var2_2) {
                        return var2_2;
                    }
                    var7_7 = var1_1;
                    var16_15 = var5_5;
                    var5_5 = var3_3;
                    var3_3 = var16_15;
lbl140:
                    // 2 sources

                    var1_1 = p.a;
                    var10_10 = StartupManager.f((StartupManager)var7_7);
                    if (var10_10 == null) {
                        Intrinsics.z(var6_6);
                        var17_16 = 0;
                        var10_10 = null;
                    }
                    var1_1 = var1_1.a((Context)var10_10);
                    this.L$0 = var7_7;
                    this.I$0 = var5_5;
                    this.I$1 = var3_3;
                    this.label = var17_16 = 6;
                    if ((var1_1 = var1_1.C(this)) != var2_2) ** continue;
                    return var2_2;
                }
                break block26;
            }
            var16_15 = var5_5;
            var5_5 = var3_3 += var4_4;
            var3_3 = var16_15;
            ** GOTO lbl127
        }
        return Unit.a;
    }
}

