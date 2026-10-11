/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.util;

import com.transsion.transfer.wifi.util.WifiUtils;
import com.transsion.transfer.wifi.util.g;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;

final class WifiUtils$getCorrectP2pAddress$2
extends SuspendLambda
implements Function2 {
    int I$0;
    int I$1;
    int label;

    WifiUtils$getCorrectP2pAddress$2(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new WifiUtils$getCorrectP2pAddress$2(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (WifiUtils$getCorrectP2pAddress$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((WifiUtils$getCorrectP2pAddress$2)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        var2_2 = IntrinsicsKt.f();
        var3_3 = this.label;
        var4_4 = 1;
        if (var3_3 == 0) ** GOTO lbl14
        if (var3_3 == var4_4) {
            var3_3 = this.I$1;
            var5_5 = this.I$0;
            ResultKt.b(var1_1);
            while (true) {
                var6_6 = var3_3;
                break;
            }
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl14:
            // 1 sources

            ResultKt.b(var1_1);
            var5_5 = 60;
            var6_6 = 0;
            var1_1 = null;
        }
        var7_7 = 0L;
        var3_3 = 0;
        var9_8 = null;
        var10_9 = 2;
        if (var6_6 < var5_5) {
            var11_10 = WifiUtils.a;
            var12_11 = var11_10.k();
            var14_12 = g.a;
            var15_13 = WifiUtils.b(var11_10);
            var16_14 = new StringBuilder();
            var16_14.append(var15_13);
            var16_14.append(" --> getCorrectP2pAddress() --> \u7b2c");
            var16_14.append(var6_6);
            var16_14.append("\u6b21p2p\u8fde\u63a5 -- ip\u4fe1\u606f gateway = ");
            var16_14.append(var12_11);
            var15_13 = var16_14.toString();
            g.b(var14_12, var15_13, false, var10_9, null);
            var3_3 = var12_11 == var7_7 ? 0 : (var12_11 < var7_7 ? -1 : 1);
            if (var3_3 == 0 && (var3_3 = (int)WifiUtils.c(var11_10, var9_8 = var11_10.j())) == 0) {
                var3_3 = var6_6 + 1;
                this.I$0 = var5_5;
                this.I$1 = var3_3;
                this.label = var4_4;
                if ((var1_1 = u0.a(var7_7 = 200L, this)) != var2_2) ** continue;
                return var2_2;
            }
            var17_15 = var11_10.k();
            return var11_10.t(var17_15);
        }
        var1_1 = g.a;
        var2_2 = WifiUtils.a;
        var19_16 = WifiUtils.b((WifiUtils)var2_2);
        var20_17 = new StringBuilder();
        var20_17.append(var19_16);
        var20_17.append(" --> getCorrectP2pAddress() --> \u591a\u6b21\u83b7\u53d6\u5f53\u524dwifi ip\uff0c\u4ecd\u7136\u5f02\u5e38\uff0c\u8fd4\u56de\u9ed8\u8ba4\u76840.0.0.0");
        var19_16 = var20_17.toString();
        g.b((g)var1_1, var19_16, false, var10_9, null);
        return var2_2.t(var7_7);
    }
}

