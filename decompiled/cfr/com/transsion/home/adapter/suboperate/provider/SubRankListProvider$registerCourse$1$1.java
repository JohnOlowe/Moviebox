/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import com.transsion.edcation.bean.CourseBean;
import com.transsion.home.adapter.suboperate.provider.SubRankListProvider;
import com.transsion.home.adapter.suboperate.provider.SubRankListProvider$registerCourse$1$1$1$1$1;
import com.transsion.home.adapter.suboperate.provider.SubRankListProvider$registerCourse$1$1$emit$1;
import com.transsion.home.bean.RankingListItem;
import com.transsion.moviedetailapi.bean.Subject;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;

final class SubRankListProvider$registerCourse$1$1
implements c {
    final /* synthetic */ SubRankListProvider a;

    SubRankListProvider$registerCourse$1$1(SubRankListProvider subRankListProvider) {
        this.a = subRankListProvider;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object a(CourseBean var1_1, Continuation var2_2) {
        block10: {
            block8: {
                block9: {
                    var3_3 = var2_2 instanceof SubRankListProvider$registerCourse$1$1$emit$1;
                    if (!var3_3) ** GOTO lbl-1000
                    var4_4 = var2_2;
                    var4_4 = (SubRankListProvider$registerCourse$1$1$emit$1)var2_2;
                    var5_5 = var4_4.label;
                    var6_6 = -1 << -1;
                    var7_7 = var5_5 & var6_6;
                    if (var7_7 != 0) {
                        var4_4.label = var5_5 -= var6_6;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var4_4 = new SubRankListProvider$registerCourse$1$1$emit$1(this, (Continuation)var2_2);
                    }
                    var2_2 = var4_4.result;
                    var8_8 = IntrinsicsKt.f();
                    var6_6 = var4_4.label;
                    var7_7 = 1;
                    if (var6_6 == 0) break block8;
                    if (var6_6 != var7_7) break block9;
                    var9_9 = var4_4.I$1;
                    var6_6 = var4_4.I$0;
                    var10_10 = (Iterator<T>)var4_4.L$3;
                    var11_11 = (Iterator)var4_4.L$2;
                    var12_12 = (SubRankListProvider)var4_4.L$1;
                    var13_13 = (CourseBean)var4_4.L$0;
                    ResultKt.b(var2_2);
                    ** GOTO lbl51
                }
                var1_1 /* !! */  = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw var1_1 /* !! */ ;
            }
            ResultKt.b(var2_2);
            var2_2 = SubRankListProvider.B(this.a);
            if (var2_2 == null || (var2_2 = var2_2.getRankingListData()) == null || (var2_2 = var2_2.getItems()) == null) break block10;
            var2_2 = (Iterable)var2_2;
            var14_14 = this.a;
            var2_2 = var2_2.iterator();
            var15_15 = 0;
            var10_10 = null;
            while (var16_16 = var2_2.hasNext()) {
                block11: {
                    var11_11 = var2_2.next();
                    var17_17 = var15_15 + 1;
                    if (var15_15 < 0) {
                        CollectionsKt.u();
                    }
                    if ((var11_11 = ((RankingListItem)var11_11).getSubjects()) == null) break block11;
                    var11_11 = ((Iterable)var11_11).iterator();
                    var13_13 = var1_1 /* !! */ ;
                    var9_9 = var15_15;
                    var10_10 = var11_11;
                    var11_11 = var2_2;
                    var12_12 = var14_14;
                    var6_6 = var17_17;
lbl51:
                    // 4 sources

                    while (var18_18 = var10_10.hasNext()) {
                        var2_2 = (Subject)var10_10.next();
                        var19_19 = var13_13.getSubjectId();
                        var21_21 = Intrinsics.c(var19_19, var20_20 = var2_2.getSubjectId());
                        if (var21_21 == 0) continue;
                        var21_21 = var13_13.getSeenStatus();
                        var19_19 = Boxing.d(var21_21);
                        var2_2.setSeenStatus((Integer)var19_19);
                        var19_19 = y0.c();
                        var20_20 = new SubRankListProvider$registerCourse$1$1$1$1$1(var12_12, var9_9, (Subject)var2_2, null);
                        var4_4.L$0 = var13_13;
                        var4_4.L$1 = var12_12;
                        var4_4.L$2 = var11_11;
                        var4_4.L$3 = var10_10;
                        var4_4.I$0 = var6_6;
                        var4_4.I$1 = var9_9;
                        var4_4.label = var7_7;
                        var2_2 = i.g((CoroutineContext)var19_19, (Function2)var20_20, var4_4);
                        if (var2_2 != var8_8) continue;
                        return var8_8;
                    }
                    var15_15 = var6_6;
                    var2_2 = var11_11;
                    var14_14 = var12_12;
                    var1_1 /* !! */  = var13_13;
                    continue;
                }
                var15_15 = var17_17;
            }
        }
        return Unit.a;
    }
}

