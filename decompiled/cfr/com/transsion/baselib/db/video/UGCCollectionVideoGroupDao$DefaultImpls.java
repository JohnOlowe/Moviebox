/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.UGCCollectionVideoGroup;
import com.transsion.baselib.db.video.UGCCollectionVideoGroupDao;
import com.transsion.baselib.db.video.UGCCollectionVideoGroupDao$addUgcVideoIds$1;
import com.transsion.baselib.db.video.UGCCollectionVideoGroupDao$getCollectionIdByUgcVideoId$1;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

public abstract class UGCCollectionVideoGroupDao$DefaultImpls {
    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static Object a(UGCCollectionVideoGroupDao var0, String var1_1, List var2_2, Continuation var3_3) {
        block17: {
            block13: {
                block16: {
                    block14: {
                        block15: {
                            block9: {
                                block10: {
                                    block11: {
                                        block12: {
                                            var4_4 = var3_3 instanceof UGCCollectionVideoGroupDao$addUgcVideoIds$1;
                                            if (!var4_4) ** GOTO lbl-1000
                                            var5_5 = var3_3;
                                            var5_5 = (UGCCollectionVideoGroupDao$addUgcVideoIds$1)var3_3;
                                            var6_6 = var5_5.label;
                                            var7_7 = -1 << -1;
                                            var8_8 = var6_6 & var7_7;
                                            if (var8_8 != 0) {
                                                var5_5.label = var6_6 -= var7_7;
                                            } else lbl-1000:
                                            // 2 sources

                                            {
                                                var5_5 = new UGCCollectionVideoGroupDao$addUgcVideoIds$1((Continuation)var3_3);
                                            }
                                            var3_3 = var5_5.result;
                                            var9_9 = IntrinsicsKt.f();
                                            var7_7 = var5_5.label;
                                            var8_8 = 3;
                                            var10_10 = 2;
                                            var11_11 = 1;
                                            if (var7_7 == 0) break block9;
                                            if (var7_7 == var11_11) break block10;
                                            if (var7_7 == var10_10) break block11;
                                            if (var7_7 != var8_8) break block12;
                                            ResultKt.b(var3_3);
                                            break block13;
                                        }
                                        var0 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        throw var0;
                                    }
                                    ResultKt.b(var3_3);
                                    break block14;
                                }
                                var2_2 = var0 = var5_5.L$2;
                                var2_2 = (List)var0;
                                var1_1 = var0 = var5_5.L$1;
                                var1_1 = (String)var0;
                                var0 = (UGCCollectionVideoGroupDao)var5_5.L$0;
                                ResultKt.b(var3_3);
                                break block15;
                            }
                            ResultKt.b(var3_3);
                            var12_12 = var2_2.isEmpty();
                            if (var12_12) {
                                return Unit.a;
                            }
                            var5_5.L$0 = var0;
                            var5_5.L$1 = var1_1;
                            var5_5.L$2 = var2_2;
                            var5_5.label = var11_11;
                            var3_3 = var0.d((String)var1_1, var5_5);
                            if (var3_3 == var9_9) {
                                return var9_9;
                            }
                        }
                        var3_3 = (UGCCollectionVideoGroup)var3_3;
                        var7_7 = 0;
                        if (var3_3 == null) {
                            var2_2 = CollectionsKt.c0((Iterable)var2_2);
                            var13_13 = new ArrayList<E>(var2_2);
                            var3_3 = new UGCCollectionVideoGroup((String)var1_1, var13_13);
                            var5_5.L$0 = null;
                            var5_5.L$1 = null;
                            var5_5.L$2 = null;
                            var5_5.label = var10_10;
                            if ((var0 = var0.b((UGCCollectionVideoGroup)var3_3, var5_5)) == var9_9) {
                                return var9_9;
                            } else {
                                ** GOTO lbl64
                            }
                        }
                        break block16;
                    }
                    return Unit.a;
                }
                var1_1 = CollectionsKt.W0(var3_3.getUgcVideoIds());
                var2_2 = (Iterable)var2_2;
                var14_14 = new ArrayList<T>();
                var2_2 = var2_2.iterator();
                while (var15_15 = var2_2.hasNext()) {
                    var17_17 /* !! */  = var16_16 = var2_2.next();
                    var17_17 /* !! */  = (String)var16_16;
                    var18_18 = var1_1.contains(var17_17 /* !! */ );
                    if (var18_18) continue;
                    var14_14.add(var16_16);
                }
                var19_19 = var14_14.isEmpty();
                if (!var19_19) {
                    var2_2 = var3_3.getUgcVideoIds();
                    var1_1 = new ArrayList(var2_2);
                    var1_1.addAll(var14_14);
                    var1_1 = UGCCollectionVideoGroup.copy$default((UGCCollectionVideoGroup)var3_3, null, var1_1, var11_11, null);
                    var5_5.L$0 = null;
                    var5_5.L$1 = null;
                    var5_5.L$2 = null;
                    var5_5.label = var8_8;
                    var0 = var0.b((UGCCollectionVideoGroup)var1_1, var5_5);
                    if (var0 == var9_9) {
                        return var9_9;
                    } else {
                        ** GOTO lbl94
                    }
                }
                break block17;
            }
            return Unit.a;
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    public static Object b(UGCCollectionVideoGroupDao var0, String var1_1, Continuation var2_2) {
        block8: {
            var3_3 = var2_2 instanceof UGCCollectionVideoGroupDao$getCollectionIdByUgcVideoId$1;
            if (!var3_3) ** GOTO lbl-1000
            var4_4 = var2_2;
            var4_4 = (UGCCollectionVideoGroupDao$getCollectionIdByUgcVideoId$1)var2_2;
            var5_5 = var4_4.label;
            var6_6 = -1 << -1;
            var7_7 = var5_5 & var6_6;
            if (var7_7 != 0) {
                var4_4.label = var5_5 -= var6_6;
            } else lbl-1000:
            // 2 sources

            {
                var4_4 = new UGCCollectionVideoGroupDao$getCollectionIdByUgcVideoId$1((Continuation)var2_2);
            }
            var2_2 = var4_4.result;
            var8_8 = IntrinsicsKt.f();
            var6_6 = var4_4.label;
            var7_7 = 1;
            if (var6_6 == 0) ** GOTO lbl24
            if (var6_6 == var7_7) {
                var1_1 = var0 = var4_4.L$0;
                var1_1 = (String)var0;
                ResultKt.b(var2_2);
            } else {
                var0 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw var0;
lbl24:
                // 1 sources

                ResultKt.b(var2_2);
                var4_4.L$0 = var1_1;
                var4_4.label = var7_7;
                var2_2 = var0.e((Continuation)var4_4);
                if (var2_2 == var8_8) {
                    return var8_8;
                }
            }
            var2_2 = (List)var2_2;
            var0 = null;
            if (var2_2 == null) {
                return null;
            }
            var2_2 = ((Iterable)var2_2).iterator();
            while (var3_3 = var2_2.hasNext()) {
                var8_8 = var4_4 = var2_2.next();
                var8_8 = ((UGCCollectionVideoGroup)var4_4).getUgcVideoIds();
                var5_5 = (int)var8_8.contains(var1_1);
                if (var5_5 == 0) continue;
                break block8;
            }
            var3_3 = false;
            var4_4 = null;
        }
        var4_4 = (UGCCollectionVideoGroup)var4_4;
        if (var4_4 != null) {
            var0 = var4_4.getCollectionId();
        }
        return var0;
    }
}

