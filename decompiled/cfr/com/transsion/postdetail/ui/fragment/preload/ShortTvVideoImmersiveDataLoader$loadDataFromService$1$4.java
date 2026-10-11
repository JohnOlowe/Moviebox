/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment.preload;

import com.transsion.moviedetailapi.bean.ShortTVRespData;
import com.transsion.postdetail.ui.fragment.preload.ShortTvVideoImmersiveDataLoader;
import com.transsion.postdetail.ui.fragment.preload.ShortTvVideoImmersiveDataLoader$loadDataFromService$1$4$emit$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.c;

final class ShortTvVideoImmersiveDataLoader$loadDataFromService$1$4
implements c {
    final /* synthetic */ ShortTvVideoImmersiveDataLoader a;

    ShortTvVideoImmersiveDataLoader$loadDataFromService$1$4(ShortTvVideoImmersiveDataLoader shortTvVideoImmersiveDataLoader) {
        this.a = shortTvVideoImmersiveDataLoader;
    }

    /*
     * Unable to fully structure code
     */
    public final Object a(ShortTVRespData var1_1, Continuation var2_2) {
        var3_3 = var2_2 instanceof ShortTvVideoImmersiveDataLoader$loadDataFromService$1$4$emit$1;
        if (!var3_3) ** GOTO lbl-1000
        var4_4 = var2_2;
        var4_4 = (ShortTvVideoImmersiveDataLoader$loadDataFromService$1$4$emit$1)var2_2;
        var5_5 = var4_4.label;
        var6_6 = -1 << -1;
        var7_7 = var5_5 & var6_6;
        if (var7_7 != 0) {
            var4_4.label = var5_5 -= var6_6;
        } else lbl-1000:
        // 2 sources

        {
            var4_4 = new ShortTvVideoImmersiveDataLoader$loadDataFromService$1$4$emit$1(this, (Continuation)var2_2);
        }
        var2_2 = var4_4.result;
        var8_8 = IntrinsicsKt.f();
        var6_6 = var4_4.label;
        var7_7 = 1;
        if (var6_6 == 0) ** GOTO lbl23
        if (var6_6 == var7_7) {
            var1_1 = (ShortTVRespData)var4_4.L$0;
            ResultKt.b(var2_2);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl23:
            // 1 sources

            ResultKt.b(var2_2);
            var2_2 = this.a;
            var4_4.L$0 = var1_1;
            var4_4.label = var7_7;
            var2_2 = ShortTvVideoImmersiveDataLoader.m((ShortTvVideoImmersiveDataLoader)var2_2, (ShortTVRespData)var1_1, var4_4);
            if (var2_2 == var8_8) {
                return var8_8;
            }
        }
        this.a.d(var1_1);
        return Unit.a;
    }
}

