/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.attribution;

import android.app.Application;
import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.db.MbAdDatabase;
import com.transsion.ad.db.MbAdDatabase$n;
import com.transsion.ad.db.pslink.AttributionPoint;
import com.transsion.ad.db.pslink.AttributionPoint$AttributionType;
import com.transsion.ad.ps.attribution.BaseAttributionProvider$a;
import com.transsion.ad.ps.attribution.BaseAttributionProvider$delete$2;
import com.transsion.ad.ps.attribution.BaseAttributionProvider$insert$2;
import com.transsion.ad.ps.attribution.BaseAttributionProvider$isAttributionPointExists$2;
import com.transsion.ad.ps.attribution.BaseAttributionProvider$update$2;
import com.transsion.ad.ps.attribution.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.y0;

public class BaseAttributionProvider {
    public static final BaseAttributionProvider$a b;
    private final Lazy a;

    static {
        BaseAttributionProvider$a baseAttributionProvider$a;
        b = baseAttributionProvider$a = new BaseAttributionProvider$a(null);
    }

    public BaseAttributionProvider() {
        Object object = new a();
        this.a = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ com.transsion.ad.db.pslink.a a() {
        return BaseAttributionProvider.i();
    }

    public static final /* synthetic */ com.transsion.ad.db.pslink.a b(BaseAttributionProvider baseAttributionProvider) {
        return baseAttributionProvider.f();
    }

    private final com.transsion.ad.db.pslink.a f() {
        return (com.transsion.ad.db.pslink.a)this.a.getValue();
    }

    private static final com.transsion.ad.db.pslink.a i() {
        MbAdDatabase$n mbAdDatabase$n = MbAdDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return mbAdDatabase$n.b(application).x0();
    }

    protected final Object c(AttributionPoint object, Continuation object2) {
        BaseAttributionProvider$delete$2 baseAttributionProvider$delete$2;
        i0 i02 = y0.b();
        object = i.g(i02, baseAttributionProvider$delete$2 = new BaseAttributionProvider$delete$2(this, (AttributionPoint)object, null), (Continuation)object2);
        if (object == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }

    protected final Object d(Continuation continuation) {
        MbAdDatabase$n mbAdDatabase$n = MbAdDatabase.p;
        Object object = Utils.a();
        Intrinsics.g(object, "getApp(...)");
        object = mbAdDatabase$n.b((Context)object).x0();
        long l8 = System.currentTimeMillis();
        return object.d(l8, 5000L, continuation);
    }

    protected final String e() {
        String string2 = this.getClass().getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    protected final Object g(String object, AttributionPoint$AttributionType object2, String string2, Continuation continuation) {
        BaseAttributionProvider$insert$2 baseAttributionProvider$insert$2;
        i0 i02 = y0.b();
        object = i.g(i02, baseAttributionProvider$insert$2 = new BaseAttributionProvider$insert$2(this, string2, (String)object, (AttributionPoint$AttributionType)((Object)object2), null), continuation);
        if (object == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }

    protected final Object h(String string2, AttributionPoint$AttributionType attributionPoint$AttributionType, String string3, Continuation continuation) {
        i0 i02 = y0.b();
        BaseAttributionProvider$isAttributionPointExists$2 baseAttributionProvider$isAttributionPointExists$2 = new BaseAttributionProvider$isAttributionPointExists$2(this, string2, attributionPoint$AttributionType, string3, null);
        return i.g(i02, baseAttributionProvider$isAttributionPointExists$2, continuation);
    }

    protected final Object j(AttributionPoint object, Continuation object2) {
        BaseAttributionProvider$update$2 baseAttributionProvider$update$2;
        i0 i02 = y0.b();
        object = i.g(i02, baseAttributionProvider$update$2 = new BaseAttributionProvider$update$2((AttributionPoint)object, this, null), (Continuation)object2);
        if (object == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }
}

