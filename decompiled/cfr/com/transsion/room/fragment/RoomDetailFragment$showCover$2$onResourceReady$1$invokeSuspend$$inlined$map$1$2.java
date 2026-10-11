/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.graphics.Bitmap;
import com.transsion.room.fragment.RoomDetailFragment$showCover$2$onResourceReady$1$invokeSuspend$$inlined$map$1$2$1;
import hg.b;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.c;

public final class RoomDetailFragment$showCover$2$onResourceReady$1$invokeSuspend$$inlined$map$1$2
implements c {
    final /* synthetic */ c a;

    public RoomDetailFragment$showCover$2$onResourceReady$1$invokeSuspend$$inlined$map$1$2(c c9) {
        this.a = c9;
    }

    /*
     * Unable to fully structure code
     */
    public final Object emit(Object var1_1, Continuation var2_2) {
        var3_3 = var2_2 instanceof RoomDetailFragment$showCover$2$onResourceReady$1$invokeSuspend$$inlined$map$1$2$1;
        if (!var3_3) ** GOTO lbl-1000
        var4_4 = var2_2;
        var4_4 = (RoomDetailFragment$showCover$2$onResourceReady$1$invokeSuspend$$inlined$map$1$2$1)var2_2;
        var5_5 = var4_4.label;
        var6_6 = -1 << -1;
        var7_7 = var5_5 & var6_6;
        if (var7_7 != 0) {
            var4_4.label = var5_5 -= var6_6;
        } else lbl-1000:
        // 2 sources

        {
            var4_4 = new RoomDetailFragment$showCover$2$onResourceReady$1$invokeSuspend$$inlined$map$1$2$1(this, (Continuation)var2_2);
        }
        var2_2 = var4_4.result;
        var8_8 = IntrinsicsKt.f();
        var6_6 = var4_4.label;
        var7_7 = 1;
        if (var6_6 == 0) ** GOTO lbl22
        if (var6_6 == var7_7) {
            ResultKt.b(var2_2);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl22:
            // 1 sources

            ResultKt.b(var2_2);
            var2_2 = this.a;
            var1_1 = (Bitmap)var1_1;
            var6_6 = 50;
            var1_1 = b.a((Bitmap)var1_1, var6_6, false);
            var4_4.label = var7_7;
            var1_1 = var2_2.emit(var1_1, var4_4);
            if (var1_1 == var8_8) {
                return var8_8;
            }
        }
        return Unit.a;
    }
}

