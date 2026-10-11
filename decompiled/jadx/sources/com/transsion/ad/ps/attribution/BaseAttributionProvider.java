package com.transsion.ad.ps.attribution;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.db.MbAdDatabase;
import com.transsion.ad.db.pslink.AttributionPoint;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;

/* compiled from: source */
public class BaseAttributionProvider {

    /* renamed from: b  reason: collision with root package name */
    public static final a f51540b = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f51541a = LazyKt.b(new a());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public final com.transsion.ad.db.pslink.a f() {
        return (com.transsion.ad.db.pslink.a) this.f51541a.getValue();
    }

    /* access modifiers changed from: private */
    public static final com.transsion.ad.db.pslink.a i() {
        MbAdDatabase.n nVar = MbAdDatabase.f51428p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return nVar.b(a11).x0();
    }

    /* access modifiers changed from: protected */
    public final Object c(AttributionPoint attributionPoint, Continuation continuation) {
        Object g11 = i.g(y0.b(), new BaseAttributionProvider$delete$2(this, attributionPoint, (Continuation<? super BaseAttributionProvider$delete$2>) null), continuation);
        if (g11 == IntrinsicsKt.f()) {
            return g11;
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: protected */
    public final Object d(Continuation continuation) {
        MbAdDatabase.n nVar = MbAdDatabase.f51428p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return nVar.b(a11).x0().d(System.currentTimeMillis(), 5000, continuation);
    }

    /* access modifiers changed from: protected */
    public final String e() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: protected */
    public final Object g(String str, AttributionPoint.AttributionType attributionType, String str2, Continuation continuation) {
        Object g11 = i.g(y0.b(), new BaseAttributionProvider$insert$2(this, str2, str, attributionType, (Continuation<? super BaseAttributionProvider$insert$2>) null), continuation);
        if (g11 == IntrinsicsKt.f()) {
            return g11;
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: protected */
    public final Object h(String str, AttributionPoint.AttributionType attributionType, String str2, Continuation continuation) {
        return i.g(y0.b(), new BaseAttributionProvider$isAttributionPointExists$2(this, str, attributionType, str2, (Continuation<? super BaseAttributionProvider$isAttributionPointExists$2>) null), continuation);
    }

    /* access modifiers changed from: protected */
    public final Object j(AttributionPoint attributionPoint, Continuation continuation) {
        Object g11 = i.g(y0.b(), new BaseAttributionProvider$update$2(attributionPoint, this, (Continuation<? super BaseAttributionProvider$update$2>) null), continuation);
        if (g11 == IntrinsicsKt.f()) {
            return g11;
        }
        return Unit.f74408a;
    }
}
