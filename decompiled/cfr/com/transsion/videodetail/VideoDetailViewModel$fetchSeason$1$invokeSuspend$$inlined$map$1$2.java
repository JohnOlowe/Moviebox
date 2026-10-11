/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import com.transsion.videodetail.VideoDetailViewModel;
import com.transsion.videodetail.VideoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1$2$1;
import com.transsion.videodetail.b$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.c;

public final class VideoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1$2
implements c {
    final /* synthetic */ c a;
    final /* synthetic */ VideoDetailViewModel b;
    final /* synthetic */ String c;

    public VideoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1$2(c c9, VideoDetailViewModel videoDetailViewModel, String string2) {
        this.a = c9;
        this.b = videoDetailViewModel;
        this.c = string2;
    }

    /*
     * Unable to fully structure code
     */
    public final Object emit(Object var1_1, Continuation var2_2) {
        block7: {
            block8: {
                block4: {
                    block5: {
                        block6: {
                            var3_3 = var2_2 instanceof VideoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1$2$1;
                            if (!var3_3) ** GOTO lbl-1000
                            var4_4 = var2_2;
                            var4_4 = (VideoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1$2$1)var2_2;
                            var5_5 = var4_4.label;
                            var6_6 = -1 << -1;
                            var7_7 = var5_5 & var6_6;
                            if (var7_7 != 0) {
                                var4_4.label = var5_5 -= var6_6;
                            } else lbl-1000:
                            // 2 sources

                            {
                                var4_4 = new VideoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1$2$1(this, (Continuation)var2_2);
                            }
                            var2_2 = var4_4.result;
                            var8_8 = IntrinsicsKt.f();
                            var5_5 = var4_4.label;
                            var9_9 = 2;
                            var6_6 = 1;
                            if (var5_5 == 0) break block4;
                            if (var5_5 == var6_6) break block5;
                            if (var5_5 != var9_9) break block6;
                            ResultKt.b(var2_2);
                            break block7;
                        }
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    var1_1 = (c)var4_4.L$0;
                    ResultKt.b(var2_2);
                    break block8;
                }
                ResultKt.b(var2_2);
                var2_2 = this.a;
                var1_1 = (String)var1_1;
                var10_10 = VideoDetailViewModel.l(this.b);
                var1_1 = this.c;
                var4_4.L$0 = var2_2;
                var4_4.label = var6_6;
                var7_7 = 0;
                var11_11 = 2;
                var1_1 = b$a.b(var10_10, (String)var1_1, null, var4_4, var11_11, null);
                if (var1_1 == var8_8) {
                    return var8_8;
                }
                var12_12 = var2_2;
                var2_2 = var1_1;
                var1_1 = var12_12;
            }
            var5_5 = 0;
            var10_10 = null;
            var4_4.L$0 = null;
            var4_4.label = var9_9;
            var1_1 = var1_1.emit(var2_2, var4_4);
            if (var1_1 == var8_8) {
                return var8_8;
            }
        }
        return Unit.a;
    }
}

