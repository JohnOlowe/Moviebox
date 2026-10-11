/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.infras_config;

import com.google.gson.Gson;
import com.transsion.base.infras_config.InfraInitManager$a;
import com.transsion.base.infras_config.InfraInitManager$b;
import com.transsion.base.infras_config.InfraInitManager$c;
import com.transsion.base.infras_config.InfraInitManager$init$1;
import com.transsion.base.infras_config.InfraInitManager$init$2;
import com.transsion.base.infras_config.InfraInitManager$initIfNeeded$1;
import com.transsion.base.infras_config.InfraInitManager$initIfNeeded$2;
import com.transsion.base.infras_config.a;
import com.transsion.base.infras_config.api.InfraInitApi;
import com.transsion.base.infras_config.model.ConfigInitDataItem;
import com.transsion.base.infras_config.model.ConfigInitMobileInfraReq;
import com.transsion.base.infras_config.model.InfrasSourceType;
import gj.b;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.n;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;
import lg.a$a;
import lz.d;
import lz.f;
import lz.h;
import zg.c;

public final class InfraInitManager {
    public static final InfraInitManager a;
    private static final Lazy b;

    static {
        Object object = new InfraInitManager();
        a = object;
        object = new a();
        b = LazyKt.b((Function0)object);
    }

    private InfraInitManager() {
    }

    public static /* synthetic */ InfraInitApi a() {
        return InfraInitManager.b();
    }

    private static final InfraInitApi b() {
        return (InfraInitApi)c.e.a().h(InfraInitApi.class);
    }

    private final InfraInitApi c() {
        return (InfraInitApi)b.getValue();
    }

    public static /* synthetic */ Object g(InfraInitManager infraInitManager, List list2, String string2, long l8, String string3, Continuation continuation, int n8, Object object) {
        long l9;
        int n9 = n8 & 2;
        String string4 = n9 != 0 ? null : string2;
        n9 = n8 & 4;
        long l10 = n9 != 0 ? (l9 = 3600000L) : l8;
        n9 = n8 & 8;
        String string5 = n9 != 0 ? null : string3;
        return infraInitManager.f(list2, string4, l10, string5, continuation);
    }

    public final ConfigInitDataItem d(InfrasSourceType infrasSourceType) {
        Intrinsics.h((Object)infrasSourceType, "sourceType");
        return gj.b.a.c(infrasSourceType);
    }

    /*
     * Unable to fully structure code
     */
    public final Object e(List var1_1, String var2_2, String var3_3, Continuation var4_4) {
        var5_5 = var4_4 instanceof InfraInitManager$init$1;
        if (!var5_5) ** GOTO lbl-1000
        var6_6 = var4_4;
        var6_6 = (InfraInitManager$init$1)var4_4;
        var7_7 = var6_6.label;
        var8_8 = -1 << -1;
        var9_9 = var7_7 & var8_8;
        if (var9_9 != 0) {
            var6_6.label = var7_7 -= var8_8;
        } else lbl-1000:
        // 2 sources

        {
            var6_6 = new InfraInitManager$init$1(this, (Continuation)var4_4);
        }
        var4_4 = var6_6.result;
        var10_10 = IntrinsicsKt.f();
        var8_8 = var6_6.label;
        var9_9 = 1;
        if (var8_8 == 0) ** GOTO lbl22
        if (var8_8 == var9_9) {
            ResultKt.b(var4_4);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl22:
            // 1 sources

            ResultKt.b(var4_4);
            var4_4 = y0.b();
            var11_11 = new InfraInitManager$init$2((List)var1_1, var2_2, var3_3, null);
            var6_6.label = var9_9;
            var4_4 = i.g((CoroutineContext)var4_4, var11_11, var6_6);
            if (var4_4 == var10_10) {
                return var10_10;
            }
        }
        return ((Result)var4_4).unbox-impl();
    }

    /*
     * Unable to fully structure code
     */
    public final Object f(List var1_1, String var2_2, long var3_3, String var5_4, Continuation var6_5) {
        var7_6 = var6_5;
        var8_7 = var6_5 instanceof InfraInitManager$initIfNeeded$1;
        if (!var8_7) ** GOTO lbl-1000
        var9_8 = var6_5;
        var9_8 = (InfraInitManager$initIfNeeded$1)var6_5;
        var10_9 = var9_8.label;
        var11_10 = -1 << -1;
        var12_11 = var10_9 & var11_10;
        if (var12_11 != 0) {
            var9_8.label = var10_9 -= var11_10;
        } else lbl-1000:
        // 2 sources

        {
            var9_8 = new InfraInitManager$initIfNeeded$1(this, (Continuation)var7_6);
        }
        var7_6 = var9_8.result;
        var13_12 = IntrinsicsKt.f();
        var12_11 = var9_8.label;
        var14_13 = 1;
        if (var12_11 == 0) ** GOTO lbl23
        if (var12_11 == var14_13) {
            ResultKt.b(var7_6);
        } else {
            var7_6 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var7_6;
lbl23:
            // 1 sources

            ResultKt.b(var7_6);
            var7_6 = y0.b();
            var15_14 = new InfraInitManager$initIfNeeded$2(var3_3, var1_1, var2_2, var5_4, null);
            var9_8.label = var14_13;
            var7_6 = i.g((CoroutineContext)var7_6, var15_14, var9_8);
            if (var7_6 == var13_12) {
                return var13_12;
            }
        }
        return ((Result)var7_6).unbox-impl();
    }

    public final j h(List object, String object2, String string2) {
        String string3 = "sourceVersions";
        Intrinsics.h(object, string3);
        long l8 = System.currentTimeMillis();
        Object object3 = lg.a.a;
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append("initRx() start, sourceCount=");
        int n8 = object.size();
        ((StringBuilder)object4).append(n8);
        ((StringBuilder)object4).append(", version=");
        ((StringBuilder)object4).append((String)object2);
        ((StringBuilder)object4).append(", baseUrl=");
        ((StringBuilder)object4).append(string2);
        String string4 = ((StringBuilder)object4).toString();
        int n9 = 4;
        object4 = "InfraInitManager";
        a$a.f((a$a)object3, (String)object4, string4, false, n9, null);
        object3 = gj.b.a;
        object = (Collection)object;
        boolean bl = object.isEmpty();
        n8 = 0;
        string4 = null;
        if (bl) {
            bl = false;
            object4 = null;
        } else {
            object4 = object;
        }
        object4 = (List)object4;
        ((b)object3).l((List)object4);
        boolean bl2 = object.isEmpty();
        if (bl2) {
            object = null;
        }
        object = (List)object;
        object3 = new ConfigInitMobileInfraReq((List)object, (String)object2);
        object = new Gson();
        ((Gson)object).toJson(object3);
        object = this.c().initMobileInfra(string2, (ConfigInitMobileInfraReq)object3);
        object2 = sg.d.a.e();
        object = ((j)object).f((n)object2);
        object2 = InfraInitManager$a.a;
        object = ((j)object).y((d)object2);
        object2 = new InfraInitManager$b(l8);
        object = ((j)object).u((h)object2);
        object2 = new InfraInitManager$c(l8);
        object = ((j)object).j((f)object2);
        Intrinsics.g(object, "doOnError(...)");
        return object;
    }
}

