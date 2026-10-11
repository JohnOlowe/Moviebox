/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.PlaybackRecordDao;
import com.transsion.baselib.db.video.PlaybackRecordDao$insertOrUpdate$1;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

public abstract class PlaybackRecordDao$DefaultImpls {
    /*
     * Unable to fully structure code
     */
    public static Object a(PlaybackRecordDao var0, PlaybackRecordTable var1_1, Continuation var2_2) {
        block10: {
            block13: {
                block11: {
                    block12: {
                        block6: {
                            block7: {
                                block8: {
                                    block9: {
                                        var3_3 = var2_2 instanceof PlaybackRecordDao$insertOrUpdate$1;
                                        if (!var3_3) ** GOTO lbl-1000
                                        var4_4 = var2_2;
                                        var4_4 = (PlaybackRecordDao$insertOrUpdate$1)var2_2;
                                        var5_5 = var4_4.label;
                                        var6_6 = -1 << -1;
                                        var7_7 = var5_5 & var6_6;
                                        if (var7_7 != 0) {
                                            var4_4.label = var5_5 -= var6_6;
                                        } else lbl-1000:
                                        // 2 sources

                                        {
                                            var4_4 = new PlaybackRecordDao$insertOrUpdate$1((Continuation)var2_2);
                                        }
                                        var2_2 = var4_4.result;
                                        var8_8 = IntrinsicsKt.f();
                                        var6_6 = var4_4.label;
                                        var7_7 = 3;
                                        var9_9 = 2;
                                        var10_10 = 1;
                                        if (var6_6 == 0) break block6;
                                        if (var6_6 == var10_10) break block7;
                                        if (var6_6 == var9_9) break block8;
                                        if (var6_6 != var7_7) break block9;
                                        ResultKt.b(var2_2);
                                        break block10;
                                    }
                                    var0 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw var0;
                                }
                                ResultKt.b(var2_2);
                                break block11;
                            }
                            var1_1 = var0 = var4_4.L$1;
                            var1_1 = (PlaybackRecordTable)var0;
                            var0 = (PlaybackRecordDao)var4_4.L$0;
                            ResultKt.b(var2_2);
                            break block12;
                        }
                        ResultKt.b(var2_2);
                        var2_2 = var1_1.getSubjectId();
                        var6_6 = var1_1.getSe();
                        var11_11 = var1_1.getEp();
                        var4_4.L$0 = var0;
                        var4_4.L$1 = var1_1;
                        var4_4.label = var10_10;
                        var2_2 = var0.a((String)var2_2, var6_6, var11_11, var4_4);
                        if (var2_2 == var8_8) {
                            return var8_8;
                        }
                    }
                    var6_6 = 0;
                    if (var2_2 == null) {
                        var4_4.L$0 = null;
                        var4_4.L$1 = null;
                        var4_4.label = var9_9;
                        if ((var0 = var0.c((PlaybackRecordTable)var1_1, var4_4)) == var8_8) {
                            return var8_8;
                        } else {
                            ** GOTO lbl56
                        }
                    }
                    break block13;
                }
                return Unit.a;
            }
            var4_4.L$0 = null;
            var4_4.L$1 = null;
            var4_4.label = var7_7;
            if ((var0 = var0.d((PlaybackRecordTable)var1_1, var4_4)) == var8_8) {
                return var8_8;
            }
        }
        return Unit.a;
    }
}

