/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me;

import ak.g;
import com.blankj.utilcode.util.o;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.usercenter.me.MeViewmodel;
import com.transsion.usercenter.profile.b;
import com.transsion.usercenter.profile.b$a;
import com.transsion.usercenter.profile.bean.MinePageInfo;
import com.transsion.usercenter.profile.e0;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import qw.c;

final class MeViewmodel$fetchProfile$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MeViewmodel this$0;

    MeViewmodel$fetchProfile$1(MeViewmodel meViewmodel, Continuation continuation) {
        this.this$0 = meViewmodel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MeViewmodel meViewmodel = this.this$0;
        MeViewmodel$fetchProfile$1 meViewmodel$fetchProfile$1 = new MeViewmodel$fetchProfile$1(meViewmodel, continuation);
        meViewmodel$fetchProfile$1.L$0 = object;
        return meViewmodel$fetchProfile$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MeViewmodel$fetchProfile$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MeViewmodel$fetchProfile$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block13: {
            var2_3 = IntrinsicsKt.f();
            var3_4 = this.label;
            var4_5 = 2;
            var5_6 = 1;
            if (var3_4 == 0) ** GOTO lbl-1000
            if (var3_4 == var5_6) ** GOTO lbl16
            if (var3_4 != var4_5) {
                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw var1_1;
            }
            var2_3 = (MeViewmodel)this.L$0;
            try {
                ResultKt.b(var1_1);
                break block16;
                ** finally { 
lbl15:
                // 1 sources

                break block13;
lbl16:
                // 1 sources

                var2_3 = (MeViewmodel)this.L$0;
                ResultKt.b(var1_1);
                break block14;
            }
            catch (Throwable var1_2) {}
lbl-1000:
            // 1 sources

            {
                block15: {
                    block16: {
                        block14: {
                            ResultKt.b(var1_1);
                            var1_1 = (n0)this.L$0;
                            var1_1 = this.this$0;
                            var6_7 = Result.Companion;
                            MeViewmodel.p((MeViewmodel)var1_1);
                            var6_7 = g.a;
                            var3_4 = (int)var6_7.b();
                            if (var3_4 == 0) ** GOTO lbl44
                            var7_8 = MeViewmodel.n((MeViewmodel)var1_1);
                            this.L$0 = var1_1;
                            this.label = var5_6;
                            var8_10 = false;
                            var9_12 = 3;
                            var6_7 = b$a.j(var7_8, null, null, this, var9_12, null);
                            if (var6_7 == var2_3) {
                                return var2_3;
                            }
                            var2_3 = var1_1;
                            var1_1 = var6_7;
                        }
                        var1_1 = (BaseDto)var1_1;
                        break block15;
lbl44:
                        // 1 sources

                        var6_7 = MeViewmodel.n((MeViewmodel)var1_1);
                        this.L$0 = var1_1;
                        this.label = var4_5;
                        var4_5 = 0;
                        var10_13 = null;
                        var5_6 = 0;
                        var11_14 = null;
                        var8_11 = 3;
                        var7_9 = this;
                        if ((var6_7 = b$a.c((b)var6_7, null, null, this, var8_11, null)) == var2_3) {
                            return var2_3;
                        }
                        var2_3 = var1_1;
                        var1_1 = var6_7;
                    }
                    var1_1 = (BaseDto)var1_1;
                }
                var6_7 = new StringBuilder();
                var10_13 = "fetchProfile, result:";
                var6_7.append((String)var10_13);
                var6_7.append(var1_1);
                var6_7 = var1_1.getCode();
                var10_13 = "0";
                var3_4 = (int)Intrinsics.c(var6_7, var10_13);
                if (var3_4 != 0) {
                    var1_1 = var1_1.getData();
                    if ((var1_1 = (MinePageInfo)var1_1) != null) {
                        var6_7 = var1_1.getUserInfo();
                        if (var6_7 != null) {
                            var10_13 = e0.a;
                            var10_13 = var10_13.b();
                            var11_14 = "PROFILE_JSON";
                            var6_7 = o.j(var6_7);
                            var10_13.putString(var11_14, (String)var6_7);
                        }
                        MeViewmodel.x((MeViewmodel)var2_3, (MinePageInfo)var1_1);
                        var6_7 = c.a;
                        var1_1 = var1_1.getUserInfo();
                        var1_1 = var1_1 != null ? var1_1.getUsername() : null;
                        var6_7.d((String)var1_1);
                        MeViewmodel.v((MeViewmodel)var2_3);
                    }
                }
                var1_1 = Unit.a;
                var1_1 = Result.constructor-impl(var1_1);
                return var1_1;
            }
        }
        var2_3 = Result.Companion;
        var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        var1_1 = Result.exceptionOrNull-impl(var1_1);
        if (var1_1 == null) return Unit.a;
        var2_3 = new StringBuilder();
        var6_7 = "fetchProfile, error:";
        var2_3.append((String)var6_7);
        var2_3.append(var1_1);
        return Unit.a;
    }
}

