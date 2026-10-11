/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.scene;

import android.text.TextUtils;
import com.transsion.ad.scene.AdSceneDisplayLimitManager;
import com.transsion.ad.scene.SceneInterceptManager$intercept$1;
import com.transsion.ad.scene.b;
import com.transsion.ad.scene.c;
import com.transsion.ad.scene.d;
import com.transsion.ad.strategy.s;
import com.transsion.ad.strategy.t;
import hi.f;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;

public final class SceneInterceptManager {
    public static final SceneInterceptManager a;

    static {
        SceneInterceptManager sceneInterceptManager;
        a = sceneInterceptManager = new SceneInterceptManager();
    }

    private SceneInterceptManager() {
    }

    /*
     * Unable to fully structure code
     */
    public final Object a(String var1_1, Continuation var2_2) {
        var3_3 = var2_2 instanceof SceneInterceptManager$intercept$1;
        if (!var3_3) ** GOTO lbl-1000
        var4_4 = var2_2;
        var4_4 = (SceneInterceptManager$intercept$1)var2_2;
        var5_5 = var4_4.label;
        var6_6 = -1 << -1;
        var7_7 = var5_5 & var6_6;
        if (var7_7 != 0) {
            var4_4.label = var5_5 -= var6_6;
        } else lbl-1000:
        // 2 sources

        {
            var4_4 = new SceneInterceptManager$intercept$1(this, (Continuation)var2_2);
        }
        var2_2 = var4_4.result;
        var8_8 = IntrinsicsKt.f();
        var6_6 = var4_4.label;
        var7_7 = 0;
        var9_9 = 1;
        if (var6_6 == 0) ** GOTO lbl23
        if (var6_6 == var9_9) {
            ResultKt.b(var2_2);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl23:
            // 1 sources

            ResultKt.b(var2_2);
            var10_10 = TextUtils.isEmpty((CharSequence)var1_1);
            if (var10_10) {
                var2_2 = Boxing.a((boolean)var9_9);
                var1_1 = new Pair(var2_2, "sceneId is empty");
                return var1_1;
            }
            var2_2 = f.a;
            var10_10 = var2_2.c();
            if (var10_10) {
                var2_2 = Boxing.a((boolean)var9_9);
                var1_1 = new Pair(var2_2, "\u5ba2\u6237\u7aef \u5168\u5c40\u5173\u95ed\u5e7f\u544a");
                return var1_1;
            }
            var2_2 = d.a.b((String)var1_1);
            if (var2_2 == null) {
                var2_2 = Boxing.a((boolean)var9_9);
                var1_1 = new Pair(var2_2, "\u573a\u666f\u914d\u7f6e\u4e3a\u7a7a");
                return var1_1;
            }
            var2_2 = b.a;
            var10_10 = var2_2.l();
            if (!var10_10) {
                var2_2 = Boxing.a((boolean)var9_9);
                var1_1 = new Pair(var2_2, "\u5168\u5c40\u573a\u666f\u5173\u95ed");
                return var1_1;
            }
            var2_2 = c.a;
            var6_6 = c.f((c)var2_2, (String)var1_1, false, 2, null);
            if (var6_6 != 0) {
                var2_2 = Boxing.a((boolean)var9_9);
                var1_1 = new Pair(var2_2, "\u5f53\u524d\u573a\u666f\u5173\u95ed");
                return var1_1;
            }
            var11_11 = s.a;
            var6_6 = var11_11.c();
            if (var6_6 != 0) {
                var2_2 = Boxing.a((boolean)var9_9);
                var1_1 = new Pair(var2_2, "\u65b0\u7528\u6237\u4fdd\u62a4\u671f\uff0c\u4e0d\u5c55\u793a\u5e7f\u544a");
                return var1_1;
            }
            var10_10 = var2_2.g((String)var1_1);
            if (var10_10) {
                var2_2 = Boxing.a((boolean)var9_9);
                var1_1 = new Pair(var2_2, "\u5f53\u524d\u662f\u4f1a\u5458,\u4e0d\u5c55\u793a\u5e7f\u544a");
                return var1_1;
            }
            var2_2 = AdSceneDisplayLimitManager.a;
            if (var1_1 == null) {
                var1_1 = "";
            }
            var4_4.label = var9_9;
            if ((var2_2 = var2_2.a((String)var1_1, (Continuation)var4_4)) == var8_8) {
                return var8_8;
            }
        }
        var2_2 = (Pair)var2_2;
        var1_1 = (Boolean)var2_2.getFirst();
        var12_12 = var1_1.booleanValue();
        if (!var12_12) {
            var4_4 = Boxing.a((boolean)var9_9);
            var2_2 = var2_2.getSecond();
            var1_1 = new Pair(var4_4, var2_2);
            return var1_1;
        }
        var1_1 = t.a;
        var12_12 = var1_1.a();
        if (var12_12) {
            var2_2 = Boxing.a((boolean)var9_9);
            var1_1 = new Pair(var2_2, "\u9752\u5c11\u5e74\u6a21\u5f0f\uff0c\u4e0d\u5c55\u793a\u5e7f\u544a");
            return var1_1;
        }
        var2_2 = Boxing.a(false);
        var1_1 = new Pair(var2_2, "\u9ed8\u8ba4\u4e0d\u62e6\u622a");
        return var1_1;
    }
}

