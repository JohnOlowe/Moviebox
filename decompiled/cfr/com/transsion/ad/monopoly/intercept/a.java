/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.model.AdPlansHitResponse;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

public abstract class a {
    private a a;

    public static final /* synthetic */ void a(a a9, a a10) {
        a9.f(a10);
    }

    private final void f(a a9) {
        this.a = a9;
    }

    public abstract Object b(String var1, MbAdDbPlans var2, Map var3, Continuation var4);

    public final a c() {
        return this.a;
    }

    protected final String d() {
        String string2 = this.getClass().getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    protected final AdPlansHitResponse e() {
        AdPlansHitResponse adPlansHitResponse = new AdPlansHitResponse(true, "default");
        return adPlansHitResponse;
    }
}

