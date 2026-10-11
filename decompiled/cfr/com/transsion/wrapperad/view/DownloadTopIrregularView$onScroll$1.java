/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view;

import android.view.ViewGroup;
import com.transsion.wrapperad.view.DownloadTopIrregularView;
import jg.c;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;

final class DownloadTopIrregularView$onScroll$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ ViewGroup.MarginLayoutParams $layoutParams;
    final /* synthetic */ int $mCurrentTopMargin;
    final /* synthetic */ int $minTopMargin;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DownloadTopIrregularView this$0;

    DownloadTopIrregularView$onScroll$1(int n8, int n9, DownloadTopIrregularView downloadTopIrregularView, ViewGroup.MarginLayoutParams marginLayoutParams, Continuation continuation) {
        this.$mCurrentTopMargin = n8;
        this.$minTopMargin = n9;
        this.this$0 = downloadTopIrregularView;
        this.$layoutParams = marginLayoutParams;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        int n8 = this.$mCurrentTopMargin;
        int n9 = this.$minTopMargin;
        DownloadTopIrregularView downloadTopIrregularView = this.this$0;
        ViewGroup.MarginLayoutParams marginLayoutParams = this.$layoutParams;
        object = new DownloadTopIrregularView$onScroll$1(n8, n9, downloadTopIrregularView, marginLayoutParams, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadTopIrregularView$onScroll$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadTopIrregularView$onScroll$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block2: {
            block3: {
                var2_2 = IntrinsicsKt.f();
                var3_3 = this.label;
                var4_4 = 1;
                if (var3_3 == 0) break block2;
                if (var3_3 != var4_4) break block3;
                var3_3 = this.I$2;
                var5_5 = this.I$1;
                var6_6 = this.I$0;
                var7_7 = (DownloadTopIrregularView)this.L$1;
                var8_8 = (ViewGroup.MarginLayoutParams)this.L$0;
                ResultKt.b(var1_1);
                ** GOTO lbl40
            }
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
        }
        ResultKt.b(var1_1);
        var9_9 = this.$mCurrentTopMargin;
        var3_3 = this.$minTopMargin;
        var3_3 = (var9_9 - var3_3) / 10;
        var10_10 = this.$layoutParams;
        var11_11 = this.this$0;
        var8_8 = var10_10;
        var5_5 = var9_9;
        var6_6 = var3_3;
        var7_7 = var11_11;
        for (var3_3 = 0; var3_3 < var6_6; var3_3 += var4_4) {
            var9_9 = var3_3 * 10;
            var8_8.topMargin = var9_9 = var5_5 - var9_9;
            this.L$0 = var8_8;
            this.L$1 = var7_7;
            this.I$0 = var6_6;
            this.I$1 = var5_5;
            this.I$2 = var3_3;
            this.label = var4_4;
            var12_12 = 4;
            var1_1 = u0.a(var12_12, this);
            if (var1_1 == var2_2) {
                return var2_2;
            }
lbl40:
            // 3 sources

            var1_1 = DownloadTopIrregularView.access$getMGeminiViewGroup$p(var7_7);
            if (var1_1 == null) continue;
            var1_1.setLayoutParams(var8_8);
        }
        c.g(DownloadTopIrregularView.access$getNativeWrapperAdView$p(this.this$0));
        c.g(DownloadTopIrregularView.access$getCloseImg$p(this.this$0));
        return Unit.a;
    }
}

