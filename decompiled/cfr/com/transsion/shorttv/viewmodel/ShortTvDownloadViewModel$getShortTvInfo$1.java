/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.db.e;
import com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel;
import com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel$getShortTvInfo$1$3;
import java.util.Collection;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a$a;
import os.a;
import zr.b;

final class ShortTvDownloadViewModel$getShortTvInfo$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $forLoginRefresh;
    final /* synthetic */ String $subjectId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShortTvDownloadViewModel this$0;

    ShortTvDownloadViewModel$getShortTvInfo$1(String string2, ShortTvDownloadViewModel shortTvDownloadViewModel, boolean bl, Continuation continuation) {
        this.$subjectId = string2;
        this.this$0 = shortTvDownloadViewModel;
        this.$forLoginRefresh = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$subjectId;
        ShortTvDownloadViewModel shortTvDownloadViewModel = this.this$0;
        boolean bl = this.$forLoginRefresh;
        ShortTvDownloadViewModel$getShortTvInfo$1 shortTvDownloadViewModel$getShortTvInfo$1 = new ShortTvDownloadViewModel$getShortTvInfo$1(string2, shortTvDownloadViewModel, bl, continuation);
        shortTvDownloadViewModel$getShortTvInfo$1.L$0 = object;
        return shortTvDownloadViewModel$getShortTvInfo$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvDownloadViewModel$getShortTvInfo$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvDownloadViewModel$getShortTvInfo$1)object).invokeSuspend(object2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block24: {
            block21: {
                block20: {
                    block22: {
                        block23: {
                            var2_3 = IntrinsicsKt.f();
                            var3_4 = this.label;
                            var4_5 = 3;
                            var5_6 = 2;
                            var6_7 = 1;
                            if (var3_4 == 0) break block23;
                            if (var3_4 != var6_7) {
                                if (var3_4 != var5_6) {
                                    if (var3_4 == var4_5) {
                                        ResultKt.b(var1_1);
                                        return Unit.a;
                                    }
                                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw var1_1;
                                }
                                var7_8 = (Subject)this.L$0;
                                try {
                                    ResultKt.b(var1_1);
                                    break block20;
                                }
                                finally {
                                    break block21;
                                }
                            }
                            var7_8 = (n0)this.L$0;
                            try {
                                ResultKt.b(var1_1);
                                ** GOTO lbl-1000
                            }
                            catch (Exception v0) {
                                var3_4 = 0;
                                var7_8 = null;
                                break block22;
                            }
                        }
                        ResultKt.b(var1_1);
                        var1_1 = (n0)this.L$0;
                        var8_9 = lg.a.a;
                        var7_8 = this.$subjectId;
                        var9_10 /* !! */  = new StringBuilder();
                        var9_10 /* !! */ .append("getShortTvInfo, subjectId = ");
                        var9_10 /* !! */ .append((String)var7_8);
                        var10_11 = var9_10 /* !! */ .toString();
                        var11_12 = 4;
                        var9_10 /* !! */  = "ShortTvDownload";
                        a$a.f((a$a)var8_9, (String)var9_10 /* !! */ , (String)var10_11, false, var11_12, null);
                        {
                            var7_8 = this.this$0;
                            var8_9 = ShortTvDownloadViewModel.e((ShortTvDownloadViewModel)var7_8);
                            var9_10 /* !! */  = this.$subjectId;
                            this.L$0 = var1_1;
                            this.label = var6_7;
                            var10_11 = null;
                            var11_12 = 2;
                            var1_1 = os.a$a.d((a)var8_9, (String)var9_10 /* !! */ , null, this, var11_12, null);
                            if (var1_1 != var2_3) ** GOTO lbl-1000
                            return var2_3;
                        }
lbl-1000:
                        // 2 sources

                        {
                            var1_1 = (BaseDto)var1_1;
                            var7_8 = var1_1.getCode();
                            var12_13 = "0";
                            var3_4 = (int)Intrinsics.c(var7_8, var12_13);
                            if (var3_4 != 0) {
                                var1_1 = var1_1.getData();
                                var1_1 = (Subject)var1_1;
                            } else {
                                var1_1 = null;
                            }
                            var7_8 = var1_1;
                        }
                    }
                    if (var7_8 == null) break block24;
                    var1_1 = this.this$0;
                    var12_13 = this.$subjectId;
                    try {
                        var8_9 = Result.Companion;
                        var1_1 = ShortTvDownloadViewModel.d((ShortTvDownloadViewModel)var1_1);
                        if (var1_1 != null) {
                        }
                        ** GOTO lbl-1000
                    }
                    catch (Throwable var1_2) {}
                    this.L$0 = var7_8;
                    this.label = var5_6;
                    if ((var1_1 = var1_1.a((String)var12_13, this)) == var2_3) {
                        return var2_3;
                    }
                }
                var1_1 = (e)var1_1;
                if (var1_1 != null && (var1_1 = var1_1.c()) != null) {
                    var8_9 = lg.a.a;
                    var9_10 /* !! */  = "ShortTvDownload";
                    var13_14 = new StringBuilder();
                    var12_13 = "loadAdUnlockedEps result=";
                    var13_14.append((String)var12_13);
                    var13_14.append(var1_1);
                    var13_14 = var13_14.toString();
                    var10_11 = new String[]{var13_14};
                    var11_12 = 4;
                    a$a.r((a$a)var8_9, (String)var9_10 /* !! */ , var10_11, false, var11_12, null);
                    var13_14 = var1_1;
                    var13_14 = (Collection)var1_1;
                    var5_6 = (int)var13_14.isEmpty();
                    if (var5_6 == 0) {
                        var13_14 = var7_8.getAdUnlockedEps();
                        var1_1 = (Collection)var1_1;
                        var13_14.addAll(var1_1);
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
            var13_14 = Result.Companion;
            var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
            var1_1 = Result.exceptionOrNull-impl(var1_1);
            if (var1_1 != null) {
                var8_9 = lg.a.a;
                var13_14 = new StringBuilder();
                var12_13 = "loadAdUnlockedEps error: ";
                var13_14.append((String)var12_13);
                var13_14.append(var1_1);
                var10_11 = var13_14.toString();
                var11_12 = 4;
                var9_10 /* !! */  = "ShortTvDownload";
                a$a.l((a$a)var8_9, (String)var9_10 /* !! */ , (String)var10_11, false, var11_12, null);
            }
        }
        b.a.e((Subject)var7_8);
        var1_1 = y0.c();
        var12_13 = this.this$0;
        var14_15 = this.$forLoginRefresh;
        var13_14 = new ShortTvDownloadViewModel$getShortTvInfo$1$3((ShortTvDownloadViewModel)var12_13, (Subject)var7_8, var14_15, null);
        this.L$0 = null;
        this.label = var4_5;
        var1_1 = i.g((CoroutineContext)var1_1, (Function2)var13_14, this);
        if (var1_1 != var2_3) return Unit.a;
        return var2_3;
    }
}

