/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.viewmodel;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.subtitle.bean.SubtitleSearchListBean;
import com.transsion.subtitle.fragment.i;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$searchSubtitleList$1$invokeSuspend$$inlined$map$1$2$1;
import java.util.Collection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.c;

public final class SubtitleDownloadViewModel$searchSubtitleList$1$invokeSuspend$$inlined$map$1$2
implements c {
    final /* synthetic */ c a;
    final /* synthetic */ SubtitleDownloadViewModel b;
    final /* synthetic */ i c;
    final /* synthetic */ String d;
    final /* synthetic */ DownloadBean e;
    final /* synthetic */ String f;
    final /* synthetic */ int g;

    public SubtitleDownloadViewModel$searchSubtitleList$1$invokeSuspend$$inlined$map$1$2(c c9, SubtitleDownloadViewModel subtitleDownloadViewModel, i i8, String string2, DownloadBean downloadBean, String string3, int n8) {
        this.a = c9;
        this.b = subtitleDownloadViewModel;
        this.c = i8;
        this.d = string2;
        this.e = downloadBean;
        this.f = string3;
        this.g = n8;
    }

    /*
     * Unable to fully structure code
     */
    public final Object emit(Object var1_1, Continuation var2_2) {
        block12: {
            block14: {
                block13: {
                    block9: {
                        block10: {
                            block11: {
                                var3_3 = var2_2 instanceof SubtitleDownloadViewModel$searchSubtitleList$1$invokeSuspend$$inlined$map$1$2$1;
                                if (!var3_3) ** GOTO lbl-1000
                                var4_4 = var2_2;
                                var4_4 = (SubtitleDownloadViewModel$searchSubtitleList$1$invokeSuspend$$inlined$map$1$2$1)var2_2;
                                var5_5 = var4_4.label;
                                var6_6 = -1 << -1;
                                var7_7 = var5_5 & var6_6;
                                if (var7_7 != 0) {
                                    var4_4.label = var5_5 -= var6_6;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    var4_4 = new SubtitleDownloadViewModel$searchSubtitleList$1$invokeSuspend$$inlined$map$1$2$1(this, (Continuation)var2_2);
                                }
                                var2_2 = var4_4.result;
                                var8_8 = IntrinsicsKt.f();
                                var5_5 = var4_4.label;
                                var9_9 = 2;
                                var6_6 = 1;
                                if (var5_5 == 0) break block9;
                                if (var5_5 == var6_6) break block10;
                                if (var5_5 != var9_9) break block11;
                                ResultKt.b(var2_2);
                                break block12;
                            }
                            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw var1_1;
                        }
                        var1_1 = (c)var4_4.L$0;
                        ResultKt.b(var2_2);
                        break block13;
                    }
                    ResultKt.b(var2_2);
                    var2_2 = this.a;
                    var1_1 = (SubtitleSearchListBean)var1_1;
                    if (var1_1 != null) {
                        var10_10 = var1_1.getItems();
                    } else {
                        var5_5 = 0;
                        var10_10 = null;
                    }
                    var10_10 = (Collection)var10_10;
                    if (var10_10 != null && (var5_5 = (int)var10_10.isEmpty()) == 0) break block14;
                    var10_10 = this.b;
                    var1_1 = this.c;
                    var11_11 = this.d;
                    var12_12 = this.e;
                    var13_13 = this.f;
                    var14_14 = this.g;
                    var4_4.L$0 = var2_2;
                    var4_4.label = var6_6;
                    if ((var1_1 = SubtitleDownloadViewModel.e((SubtitleDownloadViewModel)var10_10, (i)var1_1, var11_11, var12_12, var13_13, var14_14, var4_4)) == var8_8) {
                        return var8_8;
                    }
                    var15_15 = var2_2;
                    var2_2 = var1_1;
                    var1_1 = var15_15;
                }
                var15_15 = var2_2;
                var2_2 = var1_1;
                var1_1 = var15_15;
            }
            var4_4.L$0 = null;
            var4_4.label = var9_9;
            if ((var1_1 = var2_2.emit(var1_1, var4_4)) == var8_8) {
                return var8_8;
            }
        }
        return Unit.a;
    }
}

