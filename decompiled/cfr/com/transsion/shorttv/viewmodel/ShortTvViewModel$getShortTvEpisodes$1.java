/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv.bean.ShortTVFavInfo;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.ShortTvInnerPlayBean;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.db.ShortTvFavoriteStateBean;
import com.transsion.shorttv.db.e;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$getShortTvEpisodes$1$invokeSuspend$$inlined$sortedBy$1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a$a;
import lr.c;
import nh.m;
import os.a;
import zr.b;

final class ShortTvViewModel$getShortTvEpisodes$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $currentSubjectId;
    final /* synthetic */ Integer $dataSource;
    final /* synthetic */ int $ep;
    final /* synthetic */ boolean $isHistoryFirst;
    final /* synthetic */ Subject $subject;
    final /* synthetic */ String $subjectId;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$getShortTvEpisodes$1(Integer n8, ShortTvViewModel shortTvViewModel, String string2, String string3, Subject subject, int n9, boolean bl, Continuation continuation) {
        this.$dataSource = n8;
        this.this$0 = shortTvViewModel;
        this.$subjectId = string2;
        this.$currentSubjectId = string3;
        this.$subject = subject;
        this.$ep = n9;
        this.$isHistoryFirst = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Integer n8 = this.$dataSource;
        ShortTvViewModel shortTvViewModel = this.this$0;
        String string2 = this.$subjectId;
        String string3 = this.$currentSubjectId;
        Subject subject = this.$subject;
        int n9 = this.$ep;
        boolean bl = this.$isHistoryFirst;
        ShortTvViewModel$getShortTvEpisodes$1 shortTvViewModel$getShortTvEpisodes$1 = new ShortTvViewModel$getShortTvEpisodes$1(n8, shortTvViewModel, string2, string3, subject, n9, bl, continuation);
        shortTvViewModel$getShortTvEpisodes$1.L$0 = object;
        return shortTvViewModel$getShortTvEpisodes$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvViewModel$getShortTvEpisodes$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$getShortTvEpisodes$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block123: {
            block124: {
                block125: {
                    block97: {
                        block121: {
                            block122: {
                                block118: {
                                    block120: {
                                        block119: {
                                            block98: {
                                                block117: {
                                                    block116: {
                                                        block99: {
                                                            block115: {
                                                                block95: {
                                                                    block94: {
                                                                        block93: {
                                                                            block86: {
                                                                                block89: {
                                                                                    block92: {
                                                                                        block113: {
                                                                                            block114: {
                                                                                                block100: {
                                                                                                    block91: {
                                                                                                        block87: {
                                                                                                            block90: {
                                                                                                                block109: {
                                                                                                                    block108: {
                                                                                                                        block102: {
                                                                                                                            block88: {
                                                                                                                                block106: {
                                                                                                                                    block107: {
                                                                                                                                        block101: {
                                                                                                                                            block105: {
                                                                                                                                                block104: {
                                                                                                                                                    block103: {
                                                                                                                                                        var2_2 = this;
                                                                                                                                                        var3_3 = IntrinsicsKt.f();
                                                                                                                                                        var4_4 = this.label;
                                                                                                                                                        var5_5 = 2;
                                                                                                                                                        var6_6 = 1;
                                                                                                                                                        var7_7 = null;
                                                                                                                                                        switch (var4_4) {
                                                                                                                                                            default: {
                                                                                                                                                                var8_8 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                                                                                                                throw var8_8;
                                                                                                                                                            }
                                                                                                                                                            case 11: {
                                                                                                                                                                var8_9 = (Subject)this.L$1;
                                                                                                                                                                var9_13 = (List)this.L$0;
                                                                                                                                                                ResultKt.b(var1_1);
                                                                                                                                                                var10_14 = var8_9;
                                                                                                                                                                var8_9 = var1_1;
                                                                                                                                                                break block97;
                                                                                                                                                            }
                                                                                                                                                            case 10: {
                                                                                                                                                                var4_4 = this.I$0;
                                                                                                                                                                var9_13 = (List)this.L$2;
                                                                                                                                                                var11_15 = (List)this.L$1;
                                                                                                                                                                var10_14 = (Subject)this.L$0;
                                                                                                                                                                ResultKt.b(var1_1);
                                                                                                                                                                var12_16 = var9_13;
                                                                                                                                                                var9_13 = var1_1;
                                                                                                                                                                break block98;
                                                                                                                                                            }
                                                                                                                                                            case 9: {
                                                                                                                                                                var4_4 = this.I$0;
                                                                                                                                                                var13_17 = this.Z$0;
                                                                                                                                                                var11_15 = (Subject)this.L$0;
                                                                                                                                                                ResultKt.b(var1_1);
                                                                                                                                                                var10_14 = var1_1;
                                                                                                                                                                break block99;
                                                                                                                                                            }
                                                                                                                                                            case 8: {
                                                                                                                                                                var13_17 = this.Z$0;
                                                                                                                                                                var11_15 = var8_9 = this.L$0;
                                                                                                                                                                var11_15 = (Subject)var8_9;
                                                                                                                                                                ResultKt.b(var1_1);
                                                                                                                                                                var8_9 = var1_1;
                                                                                                                                                                break block86;
                                                                                                                                                            }
                                                                                                                                                            case 7: {
                                                                                                                                                                var4_4 = (int)this.Z$0;
                                                                                                                                                                var9_13 = (n0)this.L$0;
                                                                                                                                                                ResultKt.b(var1_1);
                                                                                                                                                                var9_13 = var1_1;
                                                                                                                                                                ** GOTO lbl381
                                                                                                                                                            }
                                                                                                                                                            case 6: {
                                                                                                                                                                var4_4 = (int)this.Z$0;
                                                                                                                                                                var9_13 = (n0)this.L$0;
                                                                                                                                                                ResultKt.b(var1_1);
                                                                                                                                                                var9_13 = var1_1;
                                                                                                                                                                break block100;
                                                                                                                                                            }
                                                                                                                                                            case 5: {
                                                                                                                                                                var13_17 = this.Z$0;
                                                                                                                                                                var11_15 = var8_9 = this.L$0;
                                                                                                                                                                var11_15 = (n0)var8_9;
                                                                                                                                                                ResultKt.b(var1_1);
                                                                                                                                                                var8_9 = var1_1;
                                                                                                                                                                break block87;
                                                                                                                                                            }
                                                                                                                                                            case 4: {
                                                                                                                                                                var4_4 = (int)this.Z$0;
                                                                                                                                                                var9_13 = (n0)this.L$0;
                                                                                                                                                                ResultKt.b(var1_1);
                                                                                                                                                                var14_18 = var9_13;
                                                                                                                                                                var9_13 = var1_1;
                                                                                                                                                                ** GOTO lbl361
                                                                                                                                                            }
                                                                                                                                                            case 3: {
                                                                                                                                                                var4_4 = (int)this.Z$0;
                                                                                                                                                                var9_13 = (Subject)this.L$3;
                                                                                                                                                                var11_15 = (js.e)this.L$2;
                                                                                                                                                                var10_14 = (List)this.L$1;
                                                                                                                                                                var12_16 = (n0)this.L$0;
                                                                                                                                                                ResultKt.b(var1_1);
                                                                                                                                                                var14_18 = var12_16;
                                                                                                                                                                var12_16 = var1_1;
                                                                                                                                                                break block101;
                                                                                                                                                            }
                                                                                                                                                            case 2: {
                                                                                                                                                                var4_4 = (int)this.Z$0;
                                                                                                                                                                var9_13 = (List)this.L$1;
                                                                                                                                                                var11_15 = (n0)this.L$0;
                                                                                                                                                                ResultKt.b(var1_1);
                                                                                                                                                                var10_14 = var9_13;
                                                                                                                                                                var9_13 = var1_1;
                                                                                                                                                                ** GOTO lbl205
                                                                                                                                                            }
                                                                                                                                                            case 1: {
                                                                                                                                                                var4_4 = (int)this.Z$0;
                                                                                                                                                                var9_13 = (n0)this.L$0;
                                                                                                                                                                ResultKt.b(var1_1);
                                                                                                                                                                var11_15 = var1_1;
                                                                                                                                                                break;
                                                                                                                                                            }
                                                                                                                                                            case 0: {
                                                                                                                                                                ResultKt.b(var1_1);
                                                                                                                                                                var9_13 = var8_9 = this.L$0;
                                                                                                                                                                var9_13 = (n0)var8_9;
                                                                                                                                                                var8_9 = m.a;
                                                                                                                                                                var4_4 = (int)var8_9.e();
                                                                                                                                                                var11_15 = this.$dataSource;
                                                                                                                                                                if (var11_15 != null) break block102;
                                                                                                                                                                var11_15 = this.this$0.A0();
                                                                                                                                                                if (var11_15 != null) {
                                                                                                                                                                    var10_14 = this.$subjectId;
                                                                                                                                                                    this.L$0 = var9_13;
                                                                                                                                                                    this.Z$0 = var4_4;
                                                                                                                                                                    this.label = var6_6;
                                                                                                                                                                    if ((var11_15 = var11_15.c((String)var10_14, this)) != var3_3) break;
                                                                                                                                                                    return var3_3;
                                                                                                                                                                }
                                                                                                                                                                break block103;
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        var11_15 = (ShortTvInnerPlayBean)var11_15;
                                                                                                                                                        var14_18 = var9_13;
                                                                                                                                                        var15_19 = var11_15;
                                                                                                                                                        break block104;
                                                                                                                                                    }
                                                                                                                                                    var14_18 = var9_13;
                                                                                                                                                    var16_20 = 0;
                                                                                                                                                    var15_19 = null;
                                                                                                                                                }
                                                                                                                                                if (var15_19 != null) {
                                                                                                                                                    var9_13 = lg.a.a;
                                                                                                                                                    var11_15 = new StringBuilder();
                                                                                                                                                    var11_15.append("\u83b7\u53d6\u5230\u5386\u53f2\uff1a");
                                                                                                                                                    var11_15.append(var15_19);
                                                                                                                                                    var10_14 = var11_15.toString();
                                                                                                                                                    var17_21 = 4;
                                                                                                                                                    var18_22 = 0;
                                                                                                                                                    var19_23 = null;
                                                                                                                                                    var11_15 = "ShortTvViewModel";
                                                                                                                                                    var20_24 = 0;
                                                                                                                                                    var12_16 = null;
                                                                                                                                                    a$a.f((a$a)var9_13, (String)var11_15, (String)var10_14, false, var17_21, null);
                                                                                                                                                    var9_13 = ShortTvViewModel.z(var2_2.this$0);
                                                                                                                                                    var9_13.q(var15_19);
                                                                                                                                                }
                                                                                                                                                var9_13 = var2_2.$currentSubjectId;
                                                                                                                                                var11_15 = var2_2.$subjectId;
                                                                                                                                                var13_17 = Intrinsics.c(var9_13, var11_15);
                                                                                                                                                var21_25 = -1;
                                                                                                                                                if (var13_17 != 0 && (var9_13 = (Integer)var2_2.this$0.j0().f()) != null) {
                                                                                                                                                    var21_25 = var9_13.intValue();
                                                                                                                                                }
                                                                                                                                                var18_22 = var21_25;
                                                                                                                                                var9_13 = var2_2.this$0;
                                                                                                                                                var12_16 = var2_2.$subject;
                                                                                                                                                var17_21 = var2_2.$ep;
                                                                                                                                                var22_26 = var2_2.$isHistoryFirst;
                                                                                                                                                var10_14 = var15_19;
                                                                                                                                                var23_27 = var21_25;
                                                                                                                                                var18_22 = var22_26;
                                                                                                                                                var13_17 = var9_13.S(var21_25, (ShortTvInnerPlayBean)var15_19, (Subject)var12_16, var17_21, (boolean)var22_26);
                                                                                                                                                var11_15 = lg.a.a;
                                                                                                                                                var10_14 = new Object();
                                                                                                                                                var10_14.append("lastEp: ");
                                                                                                                                                var10_14.append(var21_25);
                                                                                                                                                var10_14.append(", historyItem: ");
                                                                                                                                                var10_14.append(var15_19);
                                                                                                                                                var10_14.append(", firstSelectEp:");
                                                                                                                                                var10_14.append(var13_17);
                                                                                                                                                var24_28 /* !! */  = var10_14.toString();
                                                                                                                                                var25_29 = 4;
                                                                                                                                                var26_30 = 0;
                                                                                                                                                var27_31 = "ShortTvViewModel";
                                                                                                                                                var28_32 = var11_15;
                                                                                                                                                a$a.f((a$a)var11_15, (String)var27_31, (String)var24_28 /* !! */ , false, var25_29, null);
                                                                                                                                                var10_14 = new Object();
                                                                                                                                                var12_16 = var2_2.$subject;
                                                                                                                                                if (var12_16 != null) {
                                                                                                                                                    var12_16 = var12_16.getTrailer();
                                                                                                                                                } else {
                                                                                                                                                    var20_24 = 0;
                                                                                                                                                    var12_16 = null;
                                                                                                                                                }
                                                                                                                                                if (var12_16 == null || (var12_16 = var2_2.$subject.getShortTVFirstEp()) == null || var4_4 == 0) break block105;
                                                                                                                                                if (var13_17 == 0 && (var13_17 = (int)(var9_13 = c.a.b()).b()) != 0) {
                                                                                                                                                    var9_13 = var2_2.$subject.getTrailer();
                                                                                                                                                    var12_16 = new StringBuilder();
                                                                                                                                                    var29_33 = "\u5b58\u5728\u9884\u544a\u7247 ";
                                                                                                                                                    var12_16.append((String)var29_33);
                                                                                                                                                    var12_16.append(var9_13);
                                                                                                                                                    var24_28 /* !! */  = var12_16.toString();
                                                                                                                                                    var25_29 = 4;
                                                                                                                                                    var26_30 = 0;
                                                                                                                                                    var27_31 = "ShortTvViewModel";
                                                                                                                                                    var28_32 = var11_15;
                                                                                                                                                    a$a.f((a$a)var11_15, (String)var27_31, (String)var24_28 /* !! */ , false, var25_29, null);
                                                                                                                                                    var9_13 = var2_2.this$0;
                                                                                                                                                    var11_15 = var2_2.$subjectId;
                                                                                                                                                    var12_16 = var2_2.$subject;
                                                                                                                                                    var2_2.L$0 = var14_18;
                                                                                                                                                    var2_2.L$1 = var10_14;
                                                                                                                                                    var2_2.Z$0 = var4_4;
                                                                                                                                                    var2_2.label = var5_5;
                                                                                                                                                    var9_13 = ShortTvViewModel.u((ShortTvViewModel)var9_13, (String)var11_15, (Subject)var12_16, var2_2);
                                                                                                                                                    if (var9_13 == var3_3) {
                                                                                                                                                        return var3_3;
                                                                                                                                                    }
                                                                                                                                                    var11_15 = var14_18;
lbl205:
                                                                                                                                                    // 2 sources

                                                                                                                                                    var9_13 = (js.e)var9_13;
                                                                                                                                                    var10_14.add(var9_13);
                                                                                                                                                    var9_13 = ShortTvViewModel.D(var2_2.this$0);
                                                                                                                                                    var12_16 = Boxing.a((boolean)var6_6);
                                                                                                                                                    var9_13.q(var12_16);
                                                                                                                                                    var2_2.this$0.g1(false);
                                                                                                                                                    var9_13 = ShortTvViewModel.C(var2_2.this$0);
                                                                                                                                                    var12_16 = var2_2.$subject;
                                                                                                                                                    var9_13.q(var12_16);
                                                                                                                                                    var9_13 = ShortTvViewModel.B(var2_2.this$0);
                                                                                                                                                    var9_13.q(var10_14);
                                                                                                                                                    var14_18 = var11_15;
                                                                                                                                                    break block88;
                                                                                                                                                } else {
                                                                                                                                                    var25_29 = 4;
                                                                                                                                                    var26_30 = 0;
                                                                                                                                                    var27_31 = "ShortTvViewModel";
                                                                                                                                                    var24_28 /* !! */  = "\u4e0d\u9700\u8981\u52a0\u8f7d\u9884\u544a\u7247";
                                                                                                                                                    var28_32 = var11_15;
                                                                                                                                                    a$a.f((a$a)var11_15, (String)var27_31, (String)var24_28 /* !! */ , false, var25_29, null);
                                                                                                                                                }
                                                                                                                                                break block88;
                                                                                                                                            }
                                                                                                                                            var12_16 = ShortTvViewModel.D(var2_2.this$0);
                                                                                                                                            var29_33 = Boxing.a(false);
                                                                                                                                            var12_16.q(var29_33);
                                                                                                                                            var25_29 = 4;
                                                                                                                                            var26_30 = 0;
                                                                                                                                            var27_31 = "ShortTvViewModel";
                                                                                                                                            var24_28 /* !! */  = "\u4e0d\u5b58\u5728\u9884\u544a\u7247";
                                                                                                                                            var28_32 = var11_15;
                                                                                                                                            a$a.f((a$a)var11_15, (String)var27_31, (String)var24_28 /* !! */ , false, var25_29, null);
                                                                                                                                            var12_16 = var2_2.$subject;
                                                                                                                                            if (var12_16 != null) {
                                                                                                                                                var12_16 = var12_16.getShortTVFirstEp();
                                                                                                                                            } else {
                                                                                                                                                var20_24 = 0;
                                                                                                                                                var12_16 = null;
                                                                                                                                            }
                                                                                                                                            if (var12_16 == null || var4_4 == 0) break block88;
                                                                                                                                            var17_21 = var12_16.getEp();
                                                                                                                                            if (var17_21 != var13_17) break block106;
                                                                                                                                            var24_28 /* !! */  = "\u9700\u8981\u9884\u52a0\u8f7d\u7b2c\u4e00\u96c6";
                                                                                                                                            var28_32 = var11_15;
                                                                                                                                            a$a.f((a$a)var11_15, "ShortTvViewModel", (String)var24_28 /* !! */ , false, 4, null);
                                                                                                                                            var9_13 = var2_2.$subjectId;
                                                                                                                                            var30_34 = var12_16.getEp();
                                                                                                                                            var26_30 = 8;
                                                                                                                                            var25_29 = 0;
                                                                                                                                            var28_32 = var11_15;
                                                                                                                                            var27_31 = var9_13;
                                                                                                                                            var11_15 = new js.e((String)var9_13, var30_34, (ShortTVItem)var12_16, 0, var26_30, null);
                                                                                                                                            var9_13 = var2_2.$subject.getShortTVFavInfo();
                                                                                                                                            if (var9_13 != null) break block107;
                                                                                                                                            var9_13 = var2_2.$subject;
                                                                                                                                            var12_16 = ShortTvViewModel.p(var2_2.this$0);
                                                                                                                                            if (var12_16 != null) {
                                                                                                                                                var29_33 = var2_2.$subjectId;
                                                                                                                                                var2_2.L$0 = var14_18;
                                                                                                                                                var2_2.L$1 = var10_14;
                                                                                                                                                var2_2.L$2 = var11_15;
                                                                                                                                                var2_2.L$3 = var9_13;
                                                                                                                                                var2_2.Z$0 = var4_4;
                                                                                                                                                var2_2.label = var18_22 = 3;
                                                                                                                                                if ((var12_16 = var12_16.a((String)var29_33, var2_2)) == var3_3) {
                                                                                                                                                    return var3_3;
                                                                                                                                                } else {
                                                                                                                                                    ** GOTO lbl270
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            ** GOTO lbl-1000
                                                                                                                                        }
                                                                                                                                        var12_16 = (ShortTvFavoriteStateBean)var12_16;
                                                                                                                                        if (var12_16 != null) {
                                                                                                                                            var19_23 = var12_16.getFavoriteNum();
                                                                                                                                            var23_27 = var12_16.getHasFavorite();
                                                                                                                                            var12_16 = var12_16.getFavoriteTime();
                                                                                                                                            var29_33 = new ShortTVFavInfo((String)var19_23, (boolean)var23_27, (String)var12_16);
                                                                                                                                        } else lbl-1000:
                                                                                                                                        // 2 sources

                                                                                                                                        {
                                                                                                                                            var17_21 = 0;
                                                                                                                                            var29_33 = null;
                                                                                                                                        }
                                                                                                                                        var9_13.setShortTVFavInfo((ShortTVFavInfo)var29_33);
                                                                                                                                    }
                                                                                                                                    var10_14.add(var11_15);
                                                                                                                                    var2_2.this$0.g1(false);
                                                                                                                                    var9_13 = ShortTvViewModel.C(var2_2.this$0);
                                                                                                                                    var11_15 = var2_2.$subject;
                                                                                                                                    var9_13.q(var11_15);
                                                                                                                                    ShortTvViewModel.B(var2_2.this$0).q(var10_14);
                                                                                                                                    var9_13 = var2_2.this$0;
                                                                                                                                    var11_15 = var2_2.$subjectId;
                                                                                                                                    var9_13.w0((String)var11_15, var5_5);
                                                                                                                                    break block88;
                                                                                                                                }
                                                                                                                                var25_29 = 4;
                                                                                                                                var26_30 = 0;
                                                                                                                                var27_31 = "ShortTvViewModel";
                                                                                                                                var24_28 /* !! */  = "\u4e0d\u9700\u8981\u9884\u52a0\u8f7d\u7b2c\u4e00\u96c6";
                                                                                                                                var28_32 = var11_15;
                                                                                                                                a$a.f((a$a)var11_15, (String)var27_31, (String)var24_28 /* !! */ , false, var25_29, null);
                                                                                                                            }
                                                                                                                            var9_13 = ShortTvViewModel.o(var2_2.this$0);
                                                                                                                            var11_15 = var2_2.$subjectId;
                                                                                                                            var22_26 = var2_2.$ep;
                                                                                                                            var12_16 = new StringBuilder();
                                                                                                                            var12_16.append((String)var11_15);
                                                                                                                            var12_16.append(var22_26);
                                                                                                                            var11_15 = var12_16.toString();
                                                                                                                            var10_14 = Boxing.d(0);
                                                                                                                            var9_13.put(var11_15, var10_14);
                                                                                                                            break block108;
                                                                                                                        }
                                                                                                                        var14_18 = var9_13;
                                                                                                                    }
                                                                                                                    if (var4_4 == 0) ** GOTO lbl367
                                                                                                                    var9_13 = var2_2.$subject;
                                                                                                                    if (var9_13 != null) {
                                                                                                                        var9_13 = var9_13.getUnlockedEps();
                                                                                                                    } else {
                                                                                                                        var13_17 = 0;
                                                                                                                        var9_13 = null;
                                                                                                                    }
                                                                                                                    var9_13 = (Collection)var9_13;
                                                                                                                    if (var9_13 == null || (var13_17 = (int)var9_13.isEmpty()) != 0) break block109;
                                                                                                                    var9_13 = var2_2.$subject;
                                                                                                                    ** GOTO lbl382
                                                                                                                }
                                                                                                                try {
                                                                                                                    var28_32 = lg.a.a;
                                                                                                                    var27_31 = "ShortTvViewModel";
                                                                                                                    var9_13 = var2_2.$subjectId;
                                                                                                                    var11_15 = new StringBuilder();
                                                                                                                    var10_14 = "getShortTvInfo,subjectId:";
                                                                                                                    var11_15.append((String)var10_14);
                                                                                                                    var11_15.append((String)var9_13);
                                                                                                                    var24_28 /* !! */  = var11_15.toString();
                                                                                                                    var25_29 = 4;
                                                                                                                    var26_30 = 0;
                                                                                                                    a$a.f((a$a)var28_32, (String)var27_31, (String)var24_28 /* !! */ , false, var25_29, null);
                                                                                                                    var9_13 = var2_2.this$0;
                                                                                                                    var9_13 = ShortTvViewModel.t((ShortTvViewModel)var9_13);
                                                                                                                    var11_15 = var2_2.$subjectId;
                                                                                                                    var2_2.L$0 = var14_18;
                                                                                                                    var2_2.L$1 = null;
                                                                                                                    var2_2.L$2 = null;
                                                                                                                    var2_2.L$3 = null;
                                                                                                                    var2_2.Z$0 = var4_4;
                                                                                                                    var2_2.label = var22_26 = 4;
                                                                                                                    var22_26 = 0;
                                                                                                                    var10_14 = null;
                                                                                                                    var17_21 = 2;
                                                                                                                    var18_22 = 0;
                                                                                                                    var19_23 = null;
                                                                                                                    var12_16 = this;
                                                                                                                    var9_13 = os.a$a.d((a)var9_13, (String)var11_15, null, this, var17_21, null);
                                                                                                                    if (var9_13 == var3_3) {
                                                                                                                        return var3_3;
                                                                                                                    }
lbl361:
                                                                                                                    // 3 sources

                                                                                                                    var9_13 = (BaseDto)var9_13;
                                                                                                                    var21_25 = var4_4;
                                                                                                                }
                                                                                                                catch (Exception v0) {
                                                                                                                    block110: {
                                                                                                                        block112: {
                                                                                                                            block111: {
                                                                                                                                var9_13 = var14_18;
                                                                                                                                break block110;
lbl367:
                                                                                                                                // 1 sources

                                                                                                                                var9_13 = var2_2.$subject;
                                                                                                                                if (var9_13 != null) break block111;
                                                                                                                                var9_13 = var2_2.this$0.s0();
                                                                                                                                if (var9_13 != null) {
                                                                                                                                    var11_15 = var2_2.$subjectId;
                                                                                                                                    var2_2.L$0 = var14_18;
                                                                                                                                    var2_2.L$1 = null;
                                                                                                                                    var2_2.L$2 = null;
                                                                                                                                    var2_2.L$3 = null;
                                                                                                                                    var2_2.Z$0 = var4_4;
                                                                                                                                    var2_2.label = var22_26 = 7;
                                                                                                                                    if ((var9_13 = var9_13.k((String)var11_15, var2_2)) == var3_3) {
                                                                                                                                        return var3_3;
                                                                                                                                    } else {
                                                                                                                                        ** GOTO lbl381
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                break block112;
lbl381:
                                                                                                                                // 3 sources

                                                                                                                                var9_13 = (Subject)var9_13;
                                                                                                                            }
                                                                                                                            var11_15 = var9_13;
                                                                                                                            var13_17 = var4_4;
                                                                                                                            break block89;
                                                                                                                        }
                                                                                                                        var13_17 = var4_4;
                                                                                                                        var21_25 = 0;
                                                                                                                        var11_15 = null;
                                                                                                                        break block89;
                                                                                                                        catch (Exception v1) {}
                                                                                                                    }
                                                                                                                    var21_25 = var4_4;
                                                                                                                    var14_18 = var9_13;
                                                                                                                    var13_17 = 0;
                                                                                                                    var9_13 = null;
                                                                                                                }
                                                                                                                if (var9_13 != null) {
                                                                                                                    try {
                                                                                                                        var8_9 = var9_13.getData();
                                                                                                                        var8_9 = (Subject)var8_9;
                                                                                                                        break block90;
                                                                                                                    }
                                                                                                                    catch (Exception var8_12) {
                                                                                                                        var9_13 = var8_12;
                                                                                                                        var4_4 = var21_25;
                                                                                                                        var11_15 = var14_18;
                                                                                                                        break block91;
                                                                                                                    }
                                                                                                                }
                                                                                                                var4_4 = 0;
                                                                                                                var8_9 = null;
                                                                                                            }
                                                                                                            var9_13 = b.a;
                                                                                                            var9_13.e((Subject)var8_9);
                                                                                                            if (var8_9 != null) {
                                                                                                                var9_13 = var2_2.$subject;
                                                                                                                if (var9_13 != null) {
                                                                                                                    var9_13 = var9_13.getOps();
                                                                                                                } else {
                                                                                                                    var13_17 = 0;
                                                                                                                    var9_13 = null;
                                                                                                                }
                                                                                                                var8_9.setOps((String)var9_13);
                                                                                                                var9_13 = Unit.a;
                                                                                                            }
                                                                                                            var9_13 = var2_2.this$0;
                                                                                                            var10_14 = var2_2.$subjectId;
                                                                                                            if (var8_9 != null) {
                                                                                                                var12_16 = var8_9.getShortTVFavInfo();
                                                                                                            } else {
                                                                                                                var20_24 = 0;
                                                                                                                var12_16 = null;
                                                                                                            }
                                                                                                            ShortTvViewModel.I((ShortTvViewModel)var9_13, (String)var10_14, (ShortTVFavInfo)var12_16);
                                                                                                            if (var8_9 != null) break block92;
                                                                                                            var8_9 = var2_2.this$0;
                                                                                                            if ((var8_9 = var8_9.s0()) == null) break block113;
                                                                                                            var9_13 = var2_2.$subjectId;
                                                                                                            var2_2.L$0 = var14_18;
                                                                                                            var2_2.L$1 = null;
                                                                                                            var2_2.L$2 = null;
                                                                                                            var2_2.L$3 = null;
                                                                                                            var2_2.Z$0 = var21_25;
                                                                                                            var2_2.label = var22_26 = 5;
                                                                                                            if ((var8_9 = var8_9.k((String)var9_13, var2_2)) == var3_3) {
                                                                                                                return var3_3;
                                                                                                            }
                                                                                                            var13_17 = var21_25;
                                                                                                            var11_15 = var14_18;
                                                                                                        }
                                                                                                        try {
                                                                                                            var8_9 = (Subject)var8_9;
                                                                                                            var21_25 = var13_17;
                                                                                                            break block92;
                                                                                                        }
                                                                                                        catch (Exception var8_11) {
                                                                                                            var9_13 = var8_11;
                                                                                                            var4_4 = var13_17;
                                                                                                        }
                                                                                                    }
                                                                                                    var9_13.printStackTrace();
                                                                                                    var28_32 = lg.a.a;
                                                                                                    var10_14 = new Object();
                                                                                                    var12_16 = "getShortTvInfo, error:";
                                                                                                    var10_14.append((String)var12_16);
                                                                                                    var10_14.append(var9_13);
                                                                                                    var24_28 /* !! */  = var10_14.toString();
                                                                                                    var25_29 = 4;
                                                                                                    var26_30 = 0;
                                                                                                    var27_31 = "ShortTvViewModel";
                                                                                                    a$a.l((a$a)var28_32, (String)var27_31, (String)var24_28 /* !! */ , false, var25_29, null);
                                                                                                    var9_13 = var2_2.this$0.s0();
                                                                                                    if (var9_13 != null) {
                                                                                                        var10_14 = var2_2.$subjectId;
                                                                                                        var2_2.L$0 = var11_15;
                                                                                                        var2_2.L$1 = null;
                                                                                                        var2_2.L$2 = null;
                                                                                                        var2_2.L$3 = null;
                                                                                                        var2_2.Z$0 = var4_4;
                                                                                                        var2_2.label = var21_25 = 6;
                                                                                                        if ((var9_13 = var9_13.k((String)var10_14, var2_2)) == var3_3) {
                                                                                                            return var3_3;
                                                                                                        } else {
                                                                                                            ** GOTO lbl477
                                                                                                        }
                                                                                                    }
                                                                                                    break block114;
                                                                                                }
                                                                                                var9_13 = (Subject)var9_13;
                                                                                                var21_25 = var4_4;
                                                                                                var8_9 = var9_13;
                                                                                                break block92;
                                                                                            }
                                                                                            var21_25 = var4_4;
                                                                                        }
                                                                                        var4_4 = 0;
                                                                                        var8_9 = null;
                                                                                    }
                                                                                    var13_17 = var21_25;
                                                                                    var11_15 = var8_9;
                                                                                }
                                                                                if (var11_15 == null) {
                                                                                    var2_2.this$0.g1(false);
                                                                                    ShortTvViewModel.C(var2_2.this$0).q(null);
                                                                                    var8_9 = ShortTvViewModel.B(var2_2.this$0);
                                                                                    var9_13 = CollectionsKt.l();
                                                                                    var8_9.q(var9_13);
                                                                                    return Unit.a;
                                                                                }
                                                                                var8_9 = var2_2.this$0;
                                                                                var10_14 = var2_2.$subjectId;
                                                                                try {
                                                                                    var12_16 = Result.Companion;
                                                                                    var28_32 = lg.a.a;
                                                                                    var27_31 = "ShortTvViewModel";
                                                                                    var12_16 = "will loadAdUnlockedEps";
                                                                                    var24_28 /* !! */  = new String[]{var12_16};
                                                                                    var25_29 = 4;
                                                                                    var26_30 = 0;
                                                                                    a$a.r((a$a)var28_32, (String)var27_31, var24_28 /* !! */ , false, var25_29, null);
                                                                                    var8_9 = ShortTvViewModel.n((ShortTvViewModel)var8_9);
                                                                                    if (var8_9 == null) break block93;
                                                                                    var2_2.L$0 = var11_15;
                                                                                    var2_2.L$1 = null;
                                                                                    var2_2.L$2 = null;
                                                                                    var2_2.L$3 = null;
                                                                                    var2_2.Z$0 = var13_17;
                                                                                    var2_2.label = var20_24 = 8;
                                                                                    if ((var8_9 = var8_9.a((String)var10_14, var2_2)) != var3_3) break block86;
                                                                                    return var3_3;
                                                                                }
                                                                                catch (Throwable var8_10) {
                                                                                    break block95;
                                                                                }
                                                                            }
                                                                            var8_9 = (e)var8_9;
                                                                            if (var8_9 == null || (var8_9 = var8_9.c()) == null) break block93;
                                                                            var28_32 = lg.a.a;
                                                                            var27_31 = "ShortTvViewModel";
                                                                            var10_14 = new Object();
                                                                            var12_16 = "loadAdUnlockedEps result=";
                                                                            var10_14.append((String)var12_16);
                                                                            var10_14.append(var8_9);
                                                                            var10_14 = var10_14.toString();
                                                                            var24_28 /* !! */  = new String[]{var10_14};
                                                                            var25_29 = 4;
                                                                            var26_30 = 0;
                                                                            a$a.r((a$a)var28_32, (String)var27_31, var24_28 /* !! */ , false, var25_29, null);
                                                                            var10_14 = var8_9;
                                                                            var10_14 = (Collection)var8_9;
                                                                            var22_26 = (int)var10_14.isEmpty();
                                                                            if (var22_26 == 0) {
                                                                                var10_14 = var11_15.getAdUnlockedEps();
                                                                                var8_9 = (Collection)var8_9;
                                                                                var10_14.addAll(var8_9);
                                                                            }
                                                                            var8_9 = Unit.a;
                                                                            break block94;
                                                                        }
                                                                        var4_4 = 0;
                                                                        var8_9 = null;
                                                                    }
                                                                    var8_9 = Result.constructor-impl(var8_9);
                                                                    break block115;
                                                                }
                                                                var10_14 = Result.Companion;
                                                                var8_9 = Result.constructor-impl(ResultKt.a(var8_10));
                                                            }
                                                            var8_9 = Result.exceptionOrNull-impl(var8_9);
                                                            if (var8_9 != null) {
                                                                var28_32 = lg.a.a;
                                                                var10_14 = new Object();
                                                                var12_16 = "loadAdUnlockedEps error: ";
                                                                var10_14.append((String)var12_16);
                                                                var10_14.append(var8_9);
                                                                var24_28 /* !! */  = var10_14.toString();
                                                                var25_29 = 4;
                                                                var26_30 = 0;
                                                                var27_31 = "ShortTvViewModel";
                                                                a$a.l((a$a)var28_32, (String)var27_31, (String)var24_28 /* !! */ , false, var25_29, null);
                                                            }
                                                            if ((var4_4 = (int)Intrinsics.c(var11_15, var8_9 = ShortTvViewModel.C(var2_2.this$0).f())) == 0) {
                                                                var28_32 = lg.a.a;
                                                                var8_9 = var2_2.$subjectId;
                                                                var10_14 = new Object();
                                                                var12_16 = "getShortTvInfo,set newSubject:";
                                                                var10_14.append((String)var12_16);
                                                                var10_14.append((String)var8_9);
                                                                var24_28 /* !! */  = var10_14.toString();
                                                                var25_29 = 4;
                                                                var26_30 = 0;
                                                                var27_31 = "ShortTvViewModel";
                                                                a$a.f((a$a)var28_32, (String)var27_31, (String)var24_28 /* !! */ , false, var25_29, null);
                                                                ShortTvViewModel.C(var2_2.this$0).q(var11_15);
                                                                var8_9 = ShortTvViewModel.x(var2_2.this$0);
                                                                var10_14 = var11_15.getShortTVFavInfo();
                                                                if (var10_14 != null) {
                                                                    var22_26 = (int)var10_14.getHasFavorite();
                                                                    var10_14 = Boxing.a((boolean)var22_26);
                                                                } else {
                                                                    var22_26 = 0;
                                                                    var10_14 = null;
                                                                }
                                                                var8_9.q(var10_14);
                                                            }
                                                            var4_4 = var11_15.getTotalEpisode();
                                                            var10_14 = var2_2.this$0.s0();
                                                            if (var10_14 != null) {
                                                                var12_16 = var2_2.$subjectId;
                                                                var2_2.L$0 = var11_15;
                                                                var2_2.L$1 = null;
                                                                var2_2.L$2 = null;
                                                                var2_2.L$3 = null;
                                                                var2_2.Z$0 = var13_17;
                                                                var2_2.I$0 = var4_4;
                                                                var2_2.label = var17_21 = 9;
                                                                if ((var10_14 = var10_14.b((String)var12_16, var2_2)) == var3_3) {
                                                                    return var3_3;
                                                                } else {
                                                                    ** GOTO lbl610
                                                                }
                                                            }
                                                            break block116;
                                                        }
                                                        var31_35 = (List)var10_14;
                                                        var10_14 = var11_15;
                                                        var11_15 = var31_35;
                                                        break block117;
                                                    }
                                                    var10_14 = var11_15;
                                                    var21_25 = 0;
                                                    var11_15 = null;
                                                }
                                                var12_16 = new ArrayList();
                                                if (var13_17 == 0) break block118;
                                                var9_13 = var10_14.getTrailer();
                                                if (var9_13 != null && (var9_13 = var10_14.getShortTVFirstEp()) != null && (var13_17 = (int)(var9_13 = c.a.b()).b()) != 0) {
                                                    var9_13 = ShortTvViewModel.D(var2_2.this$0);
                                                    var29_33 = Boxing.a((boolean)var6_6);
                                                    var9_13.q(var29_33);
                                                    var9_13 = var2_2.this$0;
                                                    var29_33 = var2_2.$subjectId;
                                                    var2_2.L$0 = var10_14;
                                                    var2_2.L$1 = var11_15;
                                                    var2_2.L$2 = var12_16;
                                                    var2_2.L$3 = null;
                                                    var2_2.I$0 = var4_4;
                                                    var2_2.label = var18_22 = 10;
                                                    var9_13 = ShortTvViewModel.u((ShortTvViewModel)var9_13, (String)var29_33, (Subject)var10_14, var2_2);
                                                    if (var9_13 == var3_3) {
                                                        return var3_3;
                                                    } else {
                                                        ** GOTO lbl639
                                                    }
                                                }
                                                break block119;
                                            }
                                            var9_13 = (js.e)var9_13;
                                            var13_17 = (int)var12_16.add(var9_13);
                                            Boxing.a((boolean)var13_17);
                                            break block120;
                                        }
                                        var9_13 = ShortTvViewModel.D(var2_2.this$0);
                                        var29_33 = Boxing.a(false);
                                        var9_13.q(var29_33);
                                        var9_13 = Unit.a;
                                    }
                                    var9_13 = var12_16;
                                    if (var6_6 > var4_4) break block121;
                                    break block122;
                                }
                                var8_9 = var2_2.$dataSource;
                                if (var8_9 != null && (var4_4 = var8_9.intValue()) == var6_6) {
                                    return Unit.a;
                                }
                                var8_9 = lg.a.a;
                                if (var11_15 != null) {
                                    var13_17 = var11_15.size();
                                    var7_7 = Boxing.d(var13_17);
                                }
                                var9_13 = new StringBuilder();
                                var10_14 = "\u65e0\u7f51\uff0c\u663e\u793a\u4e0b\u8f7d\u6570\u636e, ";
                                var9_13.append((String)var10_14);
                                var9_13.append(var7_7);
                                var14_18 = var9_13.toString();
                                var33_37 = 4;
                                var34_38 = 0;
                                var28_32 = null;
                                var15_19 = "ShortTvViewModel";
                                var7_7 = var8_9;
                                a$a.f((a$a)var8_9, (String)var15_19, (String)var14_18, false, var33_37, null);
                                if (var11_15 != null) {
                                    var11_15 = (Iterable)var11_15;
                                    var8_9 = new ShortTvViewModel$getShortTvEpisodes$1$invokeSuspend$$inlined$sortedBy$1();
                                    if ((var8_9 = CollectionsKt.I0((Iterable)var11_15, (Comparator)var8_9)) != null) {
                                        var8_9 = (Iterable)var8_9;
                                        var9_13 = var2_2.$subjectId;
                                        var8_9 = var8_9.iterator();
                                        while ((var21_25 = (int)var8_9.hasNext()) != 0) {
                                            var11_15 = (ShortTVItem)var8_9.next();
                                            var35_39 = var11_15.getEp();
                                            var34_38 = 12;
                                            var27_31 = null;
                                            var33_37 = 0;
                                            var7_7 = var10_14;
                                            var15_19 = var9_13;
                                            var10_14 = new Object((String)var9_13, var35_39, null, 0, var34_38, null);
                                            var17_21 = var11_15.getDownloadStatus();
                                            var10_14.g(var17_21);
                                            var10_14.h((ShortTVItem)var11_15);
                                            var12_16.add(var10_14);
                                        }
                                        var8_9 = Unit.a;
                                    }
                                }
                                var8_9 = ShortTvViewModel.o(var2_2.this$0);
                                var9_13 = var2_2.$subjectId;
                                var21_25 = var2_2.$ep;
                                var10_14 = new Object();
                                var10_14.append((String)var9_13);
                                var10_14.append(var21_25);
                                var9_13 = var10_14.toString();
                                var11_15 = Boxing.d(var6_6);
                                var8_9.put(var9_13, var11_15);
                                break block123;
                            }
                            var20_24 = var6_6;
                            while (true) {
                                if (var11_15 != null) {
                                    block96: {
                                        var29_33 = var11_15;
                                        var29_33 = ((Iterable)var11_15).iterator();
                                        while ((var18_22 = (int)var29_33.hasNext()) != 0) {
                                            var32_36 = var19_23 = var29_33.next();
                                            var32_36 = (ShortTVItem)var19_23;
                                            var23_27 = var32_36.getEp();
                                            if (var23_27 != var20_24) continue;
                                            break block96;
                                        }
                                        var18_22 = 0;
                                        var19_23 = null;
                                    }
                                    var19_23 = (ShortTVItem)var19_23;
                                } else {
                                    var18_22 = 0;
                                    var19_23 = null;
                                }
                                if (var20_24 == var6_6) {
                                    var32_36 = var2_2.$subjectId;
                                    var26_30 = 12;
                                    var25_29 = 0;
                                    var28_32 = var29_33;
                                    var27_31 = var32_36;
                                    var30_34 = var20_24;
                                    var29_33 = new js.e((String)var32_36, var20_24, null, 0, var26_30, null);
                                    if (var19_23 != null) {
                                        var23_27 = var19_23.getDownloadStatus();
                                    } else {
                                        var23_27 = 0;
                                        var32_36 = null;
                                    }
                                    var29_33.g(var23_27);
                                    var23_27 = var29_33.b();
                                    var16_20 = 5;
                                    if (var23_27 != var16_20) {
                                        var19_23 = var10_14.getShortTVFirstEp();
                                    }
                                    var29_33.h((ShortTVItem)var19_23);
                                    var9_13.add(var29_33);
                                    var16_20 = 5;
                                } else {
                                    var32_36 = var2_2.$subjectId;
                                    var26_30 = 12;
                                    var25_29 = 0;
                                    var28_32 = var29_33;
                                    var27_31 = var32_36;
                                    var30_34 = var20_24;
                                    var29_33 = new js.e((String)var32_36, var20_24, null, 0, var26_30, null);
                                    if (var19_23 != null) {
                                        var23_27 = var19_23.getDownloadStatus();
                                    } else {
                                        var23_27 = 0;
                                        var32_36 = null;
                                    }
                                    var29_33.g(var23_27);
                                    var23_27 = var29_33.b();
                                    var16_20 = 5;
                                    if (var23_27 != var16_20) {
                                        var18_22 = 0;
                                        var19_23 = null;
                                    }
                                    var29_33.h((ShortTVItem)var19_23);
                                    var9_13.add(var29_33);
                                }
                                if (var20_24 == var4_4) break;
                                var20_24 += var6_6;
                            }
                        }
                        if ((var8_9 = var10_14.getShortTVFavInfo()) != null) break block124;
                        var8_9 = ShortTvViewModel.p(var2_2.this$0);
                        if (var8_9 != null) {
                            var11_15 = var2_2.$subjectId;
                            var2_2.L$0 = var9_13;
                            var2_2.L$1 = var10_14;
                            var2_2.L$2 = null;
                            var2_2.L$3 = null;
                            var2_2.label = var20_24 = 11;
                            if ((var8_9 = var8_9.a((String)var11_15, var2_2)) == var3_3) {
                                return var3_3;
                            } else {
                                ** GOTO lbl790
                            }
                        }
                        break block125;
                    }
                    var8_9 = (ShortTvFavoriteStateBean)var8_9;
                    if (var8_9 != null) {
                        var11_15 = var8_9.getFavoriteNum();
                        var20_24 = var8_9.getHasFavorite();
                        var8_9 = var8_9.getFavoriteTime();
                        var7_7 = new ArrayList<E>((String)var11_15, (boolean)var20_24, (String)var8_9);
                    }
                }
                var10_14.setShortTVFavInfo((ShortTVFavInfo)var7_7);
            }
            var12_16 = var9_13;
            var8_9 = ShortTvViewModel.o(var2_2.this$0);
            var9_13 = var2_2.$subjectId;
            var21_25 = var2_2.$ep;
            var10_14 = new Object();
            var10_14.append((String)var9_13);
            var10_14.append(var21_25);
            var9_13 = var10_14.toString();
            var11_15 = Boxing.d(var5_5);
            var8_9.put(var9_13, var11_15);
        }
        var2_2.this$0.g1(false);
        ShortTvViewModel.B(var2_2.this$0).q(var12_16);
        return Unit.a;
    }
}

