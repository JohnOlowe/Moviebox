/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import com.transsion.edcation.bean.CourseBean;
import com.transsion.home.adapter.suboperate.provider.SubHorizontalBannerProvider;
import com.transsion.home.adapter.suboperate.provider.SubHorizontalBannerProvider$registerCourse$1$1$1$1;
import com.transsion.home.adapter.suboperate.provider.SubHorizontalBannerProvider$registerCourse$1$1$emit$1;
import com.transsion.home.bean.BannerData;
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

final class SubHorizontalBannerProvider$registerCourse$1$1
implements c {
    final /* synthetic */ SubHorizontalBannerProvider a;

    SubHorizontalBannerProvider$registerCourse$1$1(SubHorizontalBannerProvider subHorizontalBannerProvider) {
        this.a = subHorizontalBannerProvider;
    }

    /*
     * Unable to fully structure code
     */
    public final Object a(CourseBean var1_1, Continuation var2_2) {
        block11: {
            block9: {
                block10: {
                    var3_3 = var2_2 instanceof SubHorizontalBannerProvider$registerCourse$1$1$emit$1;
                    if (!var3_3) ** GOTO lbl-1000
                    var4_4 = var2_2;
                    var4_4 = (SubHorizontalBannerProvider$registerCourse$1$1$emit$1)var2_2;
                    var5_5 = var4_4.label;
                    var6_6 = -1 << -1;
                    var7_7 = var5_5 & var6_6;
                    if (var7_7 != 0) {
                        var4_4.label = var5_5 -= var6_6;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var4_4 = new SubHorizontalBannerProvider$registerCourse$1$1$emit$1(this, (Continuation)var2_2);
                    }
                    var2_2 = var4_4.result;
                    var8_8 = IntrinsicsKt.f();
                    var6_6 = var4_4.label;
                    var7_7 = 1;
                    if (var6_6 == 0) break block9;
                    if (var6_6 != var7_7) break block10;
                    var9_9 = var4_4.I$0;
                    var10_10 = (Iterator)var4_4.L$2;
                    var11_11 = (SubHorizontalBannerProvider)var4_4.L$1;
                    var12_12 = (CourseBean)var4_4.L$0;
                    ResultKt.b(var2_2);
                    ** GOTO lbl64
                }
                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw var1_1;
            }
            ResultKt.b(var2_2);
            var2_2 = SubHorizontalBannerProvider.D(this.a);
            if (var2_2 == null || (var2_2 = var2_2.getBanner()) == null || (var2_2 = var2_2.getBanners()) == null) break block11;
            var2_2 = (Iterable)var2_2;
            var10_10 = this.a;
            var2_2 = var2_2.iterator();
            var13_13 = 0;
            var11_11 = null;
            var14_14 = var10_10;
            var10_10 = var2_2;
            var2_2 = var14_14;
            while (var15_15 = var10_10.hasNext()) {
                block12: {
                    var12_12 = var10_10.next();
                    var16_16 = var13_13 + 1;
                    if (var13_13 < 0) {
                        CollectionsKt.u();
                    }
                    var12_12 = (BannerData)var12_12;
                    var11_11 = var1_1.getSubjectId();
                    var13_13 = (int)Intrinsics.c(var11_11, var17_17 = var12_12 != null ? var12_12.getSubjectId() : null);
                    if (var13_13 == 0) break block12;
                    if (var12_12 != null) {
                        var13_13 = var1_1.getSeenStatus();
                        var11_11 = Boxing.d(var13_13);
                        var12_12.setSeenStatus((Integer)var11_11);
                    }
                    var11_11 = y0.c();
                    var12_12 = new SubHorizontalBannerProvider$registerCourse$1$1$1$1((SubHorizontalBannerProvider)var2_2, null);
                    var4_4.L$0 = var1_1;
                    var4_4.L$1 = var2_2;
                    var4_4.L$2 = var10_10;
                    var4_4.I$0 = var16_16;
                    var4_4.label = var7_7;
                    if ((var11_11 = i.g((CoroutineContext)var11_11, (Function2)var12_12, var4_4)) == var8_8) {
                        return var8_8;
                    }
                    var12_12 = var1_1;
                    var11_11 = var2_2;
                    var9_9 = var16_16;
lbl64:
                    // 2 sources

                    var2_2 = var11_11;
                    var13_13 = var9_9;
                    var1_1 = var12_12;
                    continue;
                }
                var13_13 = var16_16;
            }
        }
        return Unit.a;
    }
}

