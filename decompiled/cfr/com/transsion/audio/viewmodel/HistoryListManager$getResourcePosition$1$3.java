/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.viewmodel;

import com.transsion.audio.viewmodel.HistoryListManager;
import com.transsion.audio.viewmodel.HistoryListManager$getResourcePosition$1$3$emit$1;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsnet.downloader.bean.DownloadListBean;
import java.util.Collection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.c;

final class HistoryListManager$getResourcePosition$1$3
implements c {
    final /* synthetic */ HistoryListManager a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;

    HistoryListManager$getResourcePosition$1$3(HistoryListManager historyListManager, String string2, String string3) {
        this.a = historyListManager;
        this.b = string2;
        this.c = string3;
    }

    /*
     * Unable to fully structure code
     */
    public final Object a(DownloadListBean var1_1, Continuation var2_2) {
        block20: {
            block16: {
                block19: {
                    block18: {
                        block17: {
                            block13: {
                                block14: {
                                    block15: {
                                        var3_3 = var2_2 instanceof HistoryListManager$getResourcePosition$1$3$emit$1;
                                        if (!var3_3) ** GOTO lbl-1000
                                        var4_4 = var2_2;
                                        var4_4 = (HistoryListManager$getResourcePosition$1$3$emit$1)var2_2;
                                        var5_5 = var4_4.label;
                                        var6_6 = -1 << -1;
                                        var7_7 = var5_5 & var6_6;
                                        if (var7_7 != 0) {
                                            var4_4.label = var5_5 -= var6_6;
                                        } else lbl-1000:
                                        // 2 sources

                                        {
                                            var4_4 = new HistoryListManager$getResourcePosition$1$3$emit$1(this, (Continuation)var2_2);
                                        }
                                        var2_2 = var4_4.result;
                                        var8_8 = IntrinsicsKt.f();
                                        var6_6 = var4_4.label;
                                        var7_7 = 0;
                                        var9_9 = 2;
                                        var10_10 = 1;
                                        if (var6_6 == 0) break block13;
                                        if (var6_6 == var10_10) break block14;
                                        if (var6_6 != var9_9) break block15;
                                        ResultKt.b(var2_2);
                                        break block16;
                                    }
                                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw var1_1;
                                }
                                var1_1 = (DownloadListBean)var4_4.L$0;
                                ResultKt.b(var2_2);
                                break block17;
                            }
                            ResultKt.b(var2_2);
                            var2_2 = HistoryListManager.e;
                            var6_6 = (int)var2_2.a();
                            if (var6_6 == 0) {
                                var11_11 = this.a.v();
                                var11_11.n(var1_1);
                                var2_2.c((boolean)var10_10);
                            } else if (var1_1 != null) {
                                var2_2 = this.a.v();
                                var2_2.n(var1_1);
                            }
                            var2_2 = HistoryListManager.f(this.a);
                            if (var2_2 != null) {
                                var11_11 = this.b;
                                var12_12 = this.c;
                                var4_4.L$0 = var1_1;
                                var4_4.label = var10_10;
                                if ((var2_2 = var2_2.g((String)var11_11, var12_12, var4_4)) == var8_8) {
                                    return var8_8;
                                } else {
                                    ** GOTO lbl51
                                }
                            }
                            break block18;
                        }
                        var2_2 = (AudioBean)var2_2;
                        break block19;
                    }
                    var2_2 = null;
                }
                if (var1_1 != null && (var1_1 = var1_1.getItems()) != null) {
                    var11_11 = var1_1;
                    var11_11 = (Collection)var1_1;
                    var6_6 = var11_11.isEmpty();
                    if (var6_6 == 0) {
                        var6_6 = 0;
                        var11_11 = null;
                        if (var2_2 != null) {
                            var13_13 = (DownloadItem)var1_1.get(0);
                            var10_10 = var13_13.getSe();
                            var2_2.setSe(var10_10);
                        }
                        if (var2_2 != null) {
                            var1_1 = (DownloadItem)var1_1.get(0);
                            var14_14 = var1_1.getEp();
                            var2_2.setEp(var14_14);
                        }
                    }
                }
                if (var2_2 != null && (var1_1 = HistoryListManager.f(this.a)) != null) {
                    var4_4.L$0 = null;
                    var4_4.label = var9_9;
                    if ((var1_1 = var1_1.f((AudioBean)var2_2, var4_4)) == var8_8) {
                        return var8_8;
                    } else {
                        ** GOTO lbl78
                    }
                }
                break block20;
            }
            return Unit.a;
        }
        return Unit.a;
    }
}

