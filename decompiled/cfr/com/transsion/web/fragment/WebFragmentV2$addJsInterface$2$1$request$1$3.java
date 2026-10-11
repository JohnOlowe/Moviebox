/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.fragment;

import com.transsion.web.fragment.WebFragmentV2;
import com.transsion.web.fragment.WebFragmentV2$addJsInterface$2$1;
import com.transsion.web.fragment.WebFragmentV2$addJsInterface$2$1$request$1$3$1;
import com.transsion.web.fragment.WebFragmentV2$addJsInterface$2$1$request$1$3$emit$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;
import lg.a;

final class WebFragmentV2$addJsInterface$2$1$request$1$3
implements c {
    final /* synthetic */ WebFragmentV2 a;
    final /* synthetic */ String b;
    final /* synthetic */ WebFragmentV2$addJsInterface$2$1 c;

    WebFragmentV2$addJsInterface$2$1$request$1$3(WebFragmentV2 webFragmentV2, String string2, WebFragmentV2$addJsInterface$2$1 webFragmentV2$addJsInterface$2$1) {
        this.a = webFragmentV2;
        this.b = string2;
        this.c = webFragmentV2$addJsInterface$2$1;
    }

    /*
     * Unable to fully structure code
     */
    public final Object a(String var1_1, Continuation var2_2) {
        var3_3 = var2_2 instanceof WebFragmentV2$addJsInterface$2$1$request$1$3$emit$1;
        if (!var3_3) ** GOTO lbl-1000
        var4_4 = var2_2;
        var4_4 = (WebFragmentV2$addJsInterface$2$1$request$1$3$emit$1)var2_2;
        var5_5 = var4_4.label;
        var6_6 = -1 << -1;
        var7_7 = var5_5 & var6_6;
        if (var7_7) {
            var4_4.label = var5_5 -= var6_6;
        } else lbl-1000:
        // 2 sources

        {
            var4_4 = new WebFragmentV2$addJsInterface$2$1$request$1$3$emit$1(this, (Continuation)var2_2);
        }
        var2_2 = var4_4.result;
        var8_8 = IntrinsicsKt.f();
        var6_6 = var4_4.label;
        var7_7 = 1;
        if (var6_6 == 0) ** GOTO lbl23
        if (var6_6 == var7_7) {
            var1_1 = (String)var4_4.L$0;
            ResultKt.b(var2_2);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl23:
            // 1 sources

            ResultKt.b(var2_2);
            var2_2 = y0.c();
            var9_9 = new WebFragmentV2$addJsInterface$2$1$request$1$3$1(null);
            var4_4.L$0 = var1_1;
            var4_4.label = var7_7;
            var2_2 = i.g((CoroutineContext)var2_2, (Function2)var9_9, (Continuation)var4_4);
            if (var2_2 == var8_8) {
                return var8_8;
            }
        }
        if (var1_1 != null && (var10_10 = var1_1.length()) != 0) {
            var2_2 = lg.a.a;
            var4_4 = this.c.getTAG();
            var8_8 = new StringBuilder();
            var9_9 = "requestApiData, success :";
            var8_8.append((String)var9_9);
            var8_8.append((String)var1_1);
            var8_8 = var8_8.toString();
            var2_2.c((String)var4_4, (String)var8_8, (boolean)var7_7);
            var2_2 = this.a.o0();
            if (var2_2 != null) {
                var4_4 = this.b;
                var2_2.sendResponse(var1_1, (String)var4_4);
            }
        } else {
            var1_1 = this.a.o0();
            if (var1_1 != null) {
                var2_2 = "";
                var4_4 = this.b;
                var1_1.sendResponse(var2_2, (String)var4_4);
            }
        }
        return Unit.a;
    }
}

