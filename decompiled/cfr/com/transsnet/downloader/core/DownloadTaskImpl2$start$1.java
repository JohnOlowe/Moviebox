/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.core.DownloadTaskImpl2;
import com.transsnet.downloader.core.task.DownloadTaskUtil;
import com.transsnet.downloader.util.DownloadUtil;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;

final class DownloadTaskImpl2$start$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ DownloadTaskImpl2 this$0;

    DownloadTaskImpl2$start$1(DownloadTaskImpl2 downloadTaskImpl2, Continuation continuation) {
        this.this$0 = downloadTaskImpl2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadTaskImpl2 downloadTaskImpl2 = this.this$0;
        object = new DownloadTaskImpl2$start$1(downloadTaskImpl2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadTaskImpl2$start$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadTaskImpl2$start$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object invokeSuspend(Object var1_1) {
        block14: {
            block17: {
                block18: {
                    block15: {
                        block16: {
                            block10: {
                                block11: {
                                    block12: {
                                        block13: {
                                            var2_2 /* !! */  = IntrinsicsKt.f();
                                            var3_3 = this.label;
                                            var4_4 = 0L;
                                            var6_5 = 3;
                                            var7_6 = 2;
                                            var8_7 = 1;
                                            if (var3_3 == 0) break block10;
                                            if (var3_3 == var8_7) break block11;
                                            if (var3_3 == var7_6) break block12;
                                            if (var3_3 != var6_5) break block13;
                                            ResultKt.b(var1_1);
                                            break block14;
                                        }
                                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        throw var1_1;
                                    }
                                    var9_8 = (DownloadTaskImpl2)this.L$0;
                                    ResultKt.b(var1_1);
                                    break block15;
                                }
                                var9_8 = (DownloadTaskImpl2)this.L$0;
                                ResultKt.b(var1_1);
                                break block16;
                            }
                            ResultKt.b(var1_1);
                            var1_1 = DownloadTaskImpl2.i(this.this$0).getResourceId();
                            if (var1_1 != null) {
                                var9_8 = this.this$0;
                                var10_9 = DownloadTaskImpl2.m((DownloadTaskImpl2)var9_8);
                                this.L$0 = var9_8;
                                this.label = var8_7;
                                if ((var1_1 = var10_9.c((String)var1_1, this)) == var2_2 /* !! */ ) {
                                    return var2_2 /* !! */ ;
                                } else {
                                    ** GOTO lbl35
                                }
                            }
                            break block17;
                        }
                        var1_1 = (List)var1_1;
                        if (var1_1 == null) break block17;
                        var11_10 = new Collection<E>();
                        var1_1 = (Collection)var1_1;
                        var11_10.addAll(var1_1);
                        var1_1 = DownloadTaskImpl2.i((DownloadTaskImpl2)var9_8).getSize();
                        var12_11 = var1_1 != null ? var1_1.longValue() : var4_4;
                        var14_12 = DownloadTaskImpl2.n((DownloadTaskImpl2)var9_8);
                        var12_11 /= var14_12;
                        var14_12 = 1L;
                        var12_11 += var14_12;
                        var16_13 = var11_10.size();
                        var17_14 = var11_10.isEmpty();
                        if (!var17_14 && (var16_13 = (int)((cfr_temp_0 = var12_11 - (var14_12 = (long)var16_13)) == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1))) > 0) {
                            var10_9 = DownloadTaskUtil.a;
                            var18_15 = DownloadTaskImpl2.n((DownloadTaskImpl2)var9_8);
                            var20_16 = DownloadTaskImpl2.i((DownloadTaskImpl2)var9_8);
                            this.L$0 = var9_8;
                            this.label = var7_6;
                            var1_1 = var10_9.d(var18_15, var20_16, (List)var11_10, this);
                            if (var1_1 == var2_2 /* !! */ ) {
                                return var2_2 /* !! */ ;
                            } else {
                                ** GOTO lbl60
                            }
                        }
                        break block18;
                    }
                    var11_10 = var1_1;
                    var11_10 = (List)var1_1;
                }
                var1_1 = DownloadTaskImpl2.i((DownloadTaskImpl2)var9_8).getDownloadRanges();
                var11_10 = var11_10;
                var16_13 = var1_1.addAll(var11_10);
                Boxing.a((boolean)var16_13);
            }
            var1_1 = DownloadTaskImpl2.i(this.this$0).getDownloadRanges();
            var16_13 = var1_1.isEmpty();
            var9_8 = "download";
            if (var16_13 == 0) {
                var1_1 = a.a;
                var2_2 /* !! */  = DownloadTaskImpl2.i(this.this$0).getName();
                var21_17 = new StringBuilder();
                var22_19 = "DownloadTask2 has task, name = ";
                var21_17.append(var22_19);
                var21_17.append((String)var2_2 /* !! */ );
                var2_2 /* !! */  = var21_17.toString();
                var2_2 /* !! */  = new String[]{var2_2 /* !! */ };
                var1_1.p((String)var9_8, var2_2 /* !! */ , (boolean)var8_7);
                var1_1 = DownloadTaskImpl2.k(this.this$0);
                if (var1_1 != null) {
                    var2_2 /* !! */  = DownloadTaskImpl2.i(this.this$0);
                    var3_3 = 0;
                    var9_8 = null;
                    var1_1.c((DownloadBean)var2_2 /* !! */ , false);
                }
                DownloadTaskImpl2.o(this.this$0);
                var1_1 = DownloadTaskImpl2.j(this.this$0);
                var2_2 /* !! */  = DownloadTaskImpl2.i(this.this$0);
                var1_1.a((DownloadBean)var2_2 /* !! */ );
            } else {
                var1_1 = a.a;
                var23_20 = DownloadTaskImpl2.i(this.this$0).getName();
                var10_9 = new StringBuilder();
                var24_21 = "DownloadTask2 stat new task, name = ";
                var10_9.append(var24_21);
                var10_9.append(var23_20);
                var23_20 = var10_9.toString();
                var1_1.c((String)var9_8, var23_20, (boolean)var8_7);
                var1_1 = DownloadTaskUtil.a;
                var9_8 = DownloadTaskImpl2.i(this.this$0);
                var1_1.e((DownloadBean)var9_8);
                var1_1 = DownloadTaskImpl2.i(this.this$0);
                var12_11 = var1_1.getDownloadHeaderSize();
                var16_13 = var12_11 == var4_4 ? 0 : (var12_11 < var4_4 ? -1 : 1);
                if (var16_13 <= 0) {
                    var1_1 = DownloadTaskImpl2.i(this.this$0);
                    var9_8 = DownloadUtil.a;
                    var21_18 = DownloadTaskImpl2.i(this.this$0);
                    var25_22 = var9_8.o(var21_18);
                    var1_1.setDownloadHeaderSize(var25_22);
                }
                if ((var1_1 = DownloadTaskImpl2.k(this.this$0)) != null) {
                    var9_8 = DownloadTaskImpl2.i(this.this$0);
                    var1_1.c((DownloadBean)var9_8, (boolean)var8_7);
                }
                var1_1 = this.this$0;
                var3_3 = 0;
                var9_8 = null;
                this.L$0 = null;
                this.label = var6_5;
                if ((var1_1 = DownloadTaskImpl2.h((DownloadTaskImpl2)var1_1, this)) == var2_2 /* !! */ ) {
                    return var2_2 /* !! */ ;
                }
            }
        }
        return Unit.a;
    }
}

