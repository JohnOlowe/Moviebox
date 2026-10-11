/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import android.content.Context;
import android.text.TextUtils;
import bh.a;
import com.tencent.mmkv.MMKV;
import com.transsion.ad.strategy.NationalInformationManager$getAllNationalInformationList$2;
import com.transsion.ad.strategy.NationalInformationManager$getMccCache$3;
import com.transsion.ad.strategy.NationalInformationManager$getNationalInformation$1;
import com.transsion.ad.strategy.NationalInformationManager$initLocalMcc$2;
import ih.b;
import java.util.Locale;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.y0;

public final class NationalInformationManager {
    public static final NationalInformationManager a;
    private static volatile Map b;

    static {
        NationalInformationManager nationalInformationManager;
        a = nationalInformationManager = new NationalInformationManager();
    }

    private NationalInformationManager() {
    }

    public static final /* synthetic */ String a(NationalInformationManager nationalInformationManager) {
        return nationalInformationManager.d();
    }

    public static final /* synthetic */ void b(Map map2) {
        b = map2;
    }

    private final String d() {
        String string2 = NationalInformationManager.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final Object f(Continuation continuation) {
        Object object = b;
        if (object != null) {
            return object;
        }
        object = y0.b();
        NationalInformationManager$getMccCache$3 nationalInformationManager$getMccCache$3 = new NationalInformationManager$getMccCache$3(null);
        return i.g((CoroutineContext)object, nationalInformationManager$getMccCache$3, continuation);
    }

    public final Object c(Continuation continuation) {
        i0 i02 = y0.b();
        NationalInformationManager$getAllNationalInformationList$2 nationalInformationManager$getAllNationalInformationList$2 = new NationalInformationManager$getAllNationalInformationList$2(null);
        return i.g(i02, nationalInformationManager$getAllNationalInformationList$2, continuation);
    }

    public final String e() {
        int n8;
        int n9;
        String string2;
        Object object = bh.a.a.c();
        Object object2 = "";
        if (object != null && (object = ((MMKV)object).getString(string2 = "sp_code", (String)object2)) != null) {
            object2 = object;
        }
        if ((n9 = TextUtils.isEmpty((CharSequence)object2)) != 0) {
            object = ih.b.a;
            object2 = ((b)object).o();
        }
        if ((n9 = object2.length()) > 0 && (n9 = ((String)object2).length()) >= (n8 = 3)) {
            n9 = 0;
            object2 = ((String)object2).substring(0, n8);
            object = "substring(...)";
            Intrinsics.g(object2, (String)object);
        }
        return object2;
    }

    /*
     * Unable to fully structure code
     */
    public final Object g(String var1_1, Continuation var2_2) {
        var3_3 = var2_2 instanceof NationalInformationManager$getNationalInformation$1;
        if (!var3_3) ** GOTO lbl-1000
        var4_4 = var2_2;
        var4_4 = (NationalInformationManager$getNationalInformation$1)var2_2;
        var5_5 = var4_4.label;
        var6_6 = -1 << -1;
        var7_7 = var5_5 & var6_6;
        if (var7_7 != 0) {
            var4_4.label = var5_5 -= var6_6;
        } else lbl-1000:
        // 2 sources

        {
            var4_4 = new NationalInformationManager$getNationalInformation$1(this, (Continuation)var2_2);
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
            var4_4.L$0 = var1_1;
            var4_4.label = var7_7;
            var2_2 = this.f((Continuation)var4_4);
            if (var2_2 == var8_8) {
                return var8_8;
            }
        }
        var2_2 = (Map)var2_2;
        var4_4 = Locale.ROOT;
        var1_1 = var1_1.toLowerCase((Locale)var4_4);
        Intrinsics.g(var1_1, "toLowerCase(...)");
        return var2_2.get(var1_1);
    }

    public final Object h(Context object, Continuation object2) {
        NationalInformationManager$initLocalMcc$2 nationalInformationManager$initLocalMcc$2;
        i0 i02 = y0.b();
        object = i.g(i02, nationalInformationManager$initLocalMcc$2 = new NationalInformationManager$initLocalMcc$2((Context)object, null), (Continuation)object2);
        if (object == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }
}

