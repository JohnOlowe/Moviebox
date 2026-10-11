/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import com.blankj.utilcode.util.o;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baselib.report.launch.b;
import com.transsnet.downloader.bean.StartRequestBean;
import com.transsnet.downloader.manager.StartDownloadHelper;
import com.transsnet.downloader.manager.UGCStartRequestBean;
import com.transsnet.downloader.manager.f;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import lg.a$a;
import okhttp3.RequestBody;
import vg.a;

final class StartDownloadHelper$startDownloadResource$1$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ ArrayList $normalList;
    final /* synthetic */ ArrayList $ugcList;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ StartDownloadHelper this$0;

    StartDownloadHelper$startDownloadResource$1$2(ArrayList arrayList, StartDownloadHelper startDownloadHelper, ArrayList arrayList2, Continuation continuation) {
        this.$ugcList = arrayList;
        this.this$0 = startDownloadHelper;
        this.$normalList = arrayList2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ArrayList arrayList = this.$ugcList;
        StartDownloadHelper startDownloadHelper = this.this$0;
        ArrayList arrayList2 = this.$normalList;
        StartDownloadHelper$startDownloadResource$1$2 startDownloadHelper$startDownloadResource$1$2 = new StartDownloadHelper$startDownloadResource$1$2(arrayList, startDownloadHelper, arrayList2, continuation);
        startDownloadHelper$startDownloadResource$1$2.L$0 = object;
        return startDownloadHelper$startDownloadResource$1$2;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (StartDownloadHelper$startDownloadResource$1$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((StartDownloadHelper$startDownloadResource$1$2)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block10: {
            block14: {
                block11: {
                    block13: {
                        block12: {
                            block7: {
                                block8: {
                                    block9: {
                                        var2_2 = IntrinsicsKt.f();
                                        var3_3 = this.label;
                                        var4_4 = "toJson(...)";
                                        var5_5 = 4;
                                        var6_6 = 3;
                                        var7_7 = 2;
                                        var8_8 = 1;
                                        if (var3_3 == 0) break block7;
                                        if (var3_3 == var8_8) break block8;
                                        if (var3_3 == var7_7) break block9;
                                        if (var3_3 != var6_6 && var3_3 != var5_5) {
                                            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            throw var1_1;
                                        }
                                        ResultKt.b(var1_1);
                                        break block10;
                                    }
                                    var9_9 = (c)this.L$0;
                                    ResultKt.b(var1_1);
                                    break block11;
                                }
                                var9_9 = (c)this.L$0;
                                ResultKt.b(var1_1);
                                break block12;
                            }
                            ResultKt.b(var1_1);
                            var9_9 = var1_1 = this.L$0;
                            var9_9 = (c)var1_1;
                            var1_1 = b.a.b();
                            var10_10 = f.a.b();
                            var11_11 = System.currentTimeMillis();
                            var1_1.putLong((String)var10_10, var11_11);
                            var1_1 = this.$ugcList;
                            var13_12 = (int)var1_1.isEmpty();
                            if (var13_12 == 0) {
                                var1_1 = StartDownloadHelper.b(this.this$0);
                                var10_10 = a.a.a();
                                var14_13 = bh.b.a;
                                var16_15 = this.$ugcList;
                                var15_14 = new UGCStartRequestBean(var16_15);
                                var15_14 = o.j(var15_14);
                                Intrinsics.g(var15_14, (String)var4_4);
                                var14_13 = var14_13.a(var15_14);
                                this.L$0 = var9_9;
                                this.label = var8_8;
                                var1_1 = var1_1.i((String)var10_10, (RequestBody)var14_13, this);
                                if (var1_1 == var2_2) {
                                    return var2_2;
                                } else {
                                    ** GOTO lbl50
                                }
                            }
                            break block13;
                        }
                        var1_1 = (BaseDto)var1_1;
                        var10_10 = lg.a.a;
                        var14_13 = StartDownloadHelper.c(this.this$0);
                        var1_1 = this.$ugcList;
                        var13_12 = var1_1.size();
                        var17_16 = new StringBuilder();
                        var17_16.append("startDownloadUGCResource success, count = ");
                        var17_16.append(var13_12);
                        var15_14 = var17_16.toString();
                        var18_17 = 4;
                        var16_15 = null;
                        a$a.f((a$a)var10_10, (String)var14_13, (String)var15_14, false, var18_17, null);
                    }
                    if ((var13_12 = (int)(var1_1 = this.$normalList).isEmpty()) == 0) {
                        var1_1 = StartDownloadHelper.b(this.this$0);
                        var19_18 = a.a.a();
                        var17_16 = bh.b.a;
                        var14_13 = this.$normalList;
                        var10_10 = new StartRequestBean((List)var14_13);
                        var10_10 = o.j(var10_10);
                        Intrinsics.g(var10_10, (String)var4_4);
                        var4_4 = var17_16.a(var10_10);
                        this.L$0 = var9_9;
                        this.label = var7_7;
                        var1_1 = var1_1.d(var19_18, (RequestBody)var4_4, this);
                        if (var1_1 == var2_2) {
                            return var2_2;
                        } else {
                            ** GOTO lbl81
                        }
                    }
                    break block14;
                }
                var1_1 = ((BaseDto)var1_1).getData();
                this.L$0 = null;
                this.label = var6_6;
                var1_1 = var9_9.emit(var1_1, this);
                if (var1_1 == var2_2) {
                    return var2_2;
                }
                break block10;
            }
            this.L$0 = null;
            this.label = var5_5;
            var1_1 = var9_9.emit(null, this);
            if (var1_1 == var2_2) {
                return var2_2;
            }
        }
        return Unit.a;
    }
}

