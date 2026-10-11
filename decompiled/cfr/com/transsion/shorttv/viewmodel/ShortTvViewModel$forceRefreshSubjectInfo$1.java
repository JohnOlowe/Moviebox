/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv.bean.ShortTVFavInfo;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.db.e;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$forceRefreshSubjectInfo$1$3;
import java.util.Collection;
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
import lg.a$a;
import os.a;
import zr.b;

final class ShortTvViewModel$forceRefreshSubjectInfo$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $subjectId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$forceRefreshSubjectInfo$1(ShortTvViewModel shortTvViewModel, String string2, Continuation continuation) {
        this.this$0 = shortTvViewModel;
        this.$subjectId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvViewModel shortTvViewModel = this.this$0;
        String string2 = this.$subjectId;
        ShortTvViewModel$forceRefreshSubjectInfo$1 shortTvViewModel$forceRefreshSubjectInfo$1 = new ShortTvViewModel$forceRefreshSubjectInfo$1(shortTvViewModel, string2, continuation);
        shortTvViewModel$forceRefreshSubjectInfo$1.L$0 = object;
        return shortTvViewModel$forceRefreshSubjectInfo$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvViewModel$forceRefreshSubjectInfo$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$forceRefreshSubjectInfo$1)object).invokeSuspend(object2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block25: {
            block24: {
                block27: {
                    block26: {
                        block28: {
                            var2_4 = IntrinsicsKt.f();
                            var3_5 = this.label;
                            var4_6 = 3;
                            var5_7 = 2;
                            var6_8 = 1;
                            if (var3_5 == 0) break block28;
                            if (var3_5 != var6_8) {
                                if (var3_5 != var5_7) {
                                    if (var3_5 == var4_6) {
                                        ResultKt.b(var1_1);
                                        return Unit.a;
                                    }
                                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw var1_1;
                                }
                                var7_9 = (Subject)this.L$0;
                                try {
                                    ResultKt.b(var1_1);
                                    break block24;
                                }
                                finally {
                                    break block25;
                                }
                            }
                            var7_9 = (n0)this.L$0;
                            try {
                                ResultKt.b(var1_1);
                                ** GOTO lbl-1000
                            }
                            catch (Exception var1_3) {
                                break block26;
                            }
                        }
                        ResultKt.b(var1_1);
                        var1_1 = (n0)this.L$0;
                        {
                            var7_9 = this.this$0;
                            var8_10 = ShortTvViewModel.t((ShortTvViewModel)var7_9);
                            var9_11 = this.$subjectId;
                            this.L$0 = var1_1;
                            this.label = var6_8;
                            var10_12 = null;
                            var11_13 = 2;
                            var1_1 = os.a$a.d((a)var8_10, var9_11, null, this, var11_13, null);
                            if (var1_1 != var2_4) ** GOTO lbl-1000
                            return var2_4;
                        }
lbl-1000:
                        // 2 sources

                        {
                            var1_1 = (BaseDto)var1_1;
                            if (var1_1 != null) {
                                var1_1 = var1_1.getData();
                                var1_1 = (Subject)var1_1;
                            } else {
                                var1_1 = null;
                            }
                            var7_9 = b.a;
                            var7_9.e((Subject)var1_1);
                            if (var1_1 != null) {
                                var7_9 = this.this$0;
                                var7_9 = ShortTvViewModel.C((ShortTvViewModel)var7_9);
                                var7_9 = var7_9.f();
                                if ((var7_9 = (Subject)var7_9) != null) {
                                    var7_9 = var7_9.getOps();
                                } else {
                                    var3_5 = 0;
                                    var7_9 = null;
                                }
                                var1_1.setOps((String)var7_9);
                            }
                            var7_9 = this.this$0;
                            var12_14 = this.$subjectId;
                            var8_10 = var1_1 != null ? var1_1.getShortTVFavInfo() : null;
                            ShortTvViewModel.I((ShortTvViewModel)var7_9, (String)var12_14, (ShortTVFavInfo)var8_10);
                            var7_9 = var1_1;
                            break block27;
                        }
                    }
                    var8_10 = lg.a.a;
                    var7_9 = new StringBuilder();
                    var12_14 = "forceRefreshSubjectInfo error: ";
                    var7_9.append((String)var12_14);
                    var7_9.append(var1_3);
                    var10_12 = var7_9.toString();
                    var11_13 = 4;
                    var9_11 = "ShortTvViewModel";
                    a$a.l((a$a)var8_10, var9_11, var10_12, false, var11_13, null);
                    var3_5 = 0;
                    var7_9 = null;
                }
                if (var7_9 == null) {
                    return Unit.a;
                }
                var1_1 = this.this$0;
                var12_14 = this.$subjectId;
                try {
                    var8_10 = Result.Companion;
                    var1_1 = ShortTvViewModel.n((ShortTvViewModel)var1_1);
                    if (var1_1 != null) {
                    }
                    ** GOTO lbl-1000
                }
                catch (Throwable var1_2) {}
                this.L$0 = var7_9;
                this.label = var5_7;
                if ((var1_1 = var1_1.a((String)var12_14, this)) == var2_4) {
                    return var2_4;
                }
            }
            var1_1 = (e)var1_1;
            if (var1_1 != null && (var1_1 = var1_1.c()) != null) {
                var13_15 = var1_1;
                var13_15 = (Collection)var1_1;
                var5_7 = (int)var13_15.isEmpty();
                if (var5_7 == 0) {
                    var13_15 = var7_9.getAdUnlockedEps();
                    var1_1 = (Collection)var1_1;
                    var13_15.addAll(var1_1);
                }
                var1_1 = Unit.a;
                return Result.constructor-impl(var1_1);
            } else lbl-1000:
            // 2 sources

            {
                var1_1 = null;
            }
            return Result.constructor-impl(var1_1);
        }
        var13_15 = Result.Companion;
        var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        var1_1 = Result.exceptionOrNull-impl(var1_1);
        if (var1_1 != null) {
            var8_10 = lg.a.a;
            var13_15 = new StringBuilder();
            var12_14 = "forceRefreshSubjectInfo loadAdUnlockedEps error: ";
            var13_15.append((String)var12_14);
            var13_15.append(var1_1);
            var10_12 = var13_15.toString();
            var11_13 = 4;
            var9_11 = "ShortTvViewModel";
            a$a.l((a$a)var8_10, var9_11, var10_12, false, var11_13, null);
        }
        var1_1 = y0.c();
        var12_14 = this.this$0;
        var13_15 = new ShortTvViewModel$forceRefreshSubjectInfo$1$3((ShortTvViewModel)var12_14, (Subject)var7_9, null);
        this.L$0 = null;
        this.label = var4_6;
        if ((var1_1 = i.g((CoroutineContext)var1_1, (Function2)var13_15, this)) != var2_4) return Unit.a;
        return var2_4;
    }
}

