package com.transsion.ad.scene;

import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.transsion.ad.strategy.AdUrlParameterManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: source */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final b f51560a = new b();

    private b() {
    }

    private final String b() {
        return "GlobConfigScene";
    }

    public final int a() {
        int i11;
        int i12;
        JsonElement jsonElement;
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(f51560a.b());
            if (b11 == null || (jsonElement = b11.get("adConfigRequestIntervalSecond")) == null) {
                i12 = 0;
            } else {
                i12 = jsonElement.getAsInt();
            }
            i11 = Result.m1constructorimpl(Integer.valueOf(i12));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            i11 = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(i11) != null) {
            i11 = 0;
        }
        return ((Number) i11).intValue();
    }

    public final int c() {
        int i11;
        int i12;
        JsonElement jsonElement;
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(f51560a.b());
            if (b11 == null || (jsonElement = b11.get("interstitialCd")) == null) {
                i12 = 5;
            } else {
                i12 = jsonElement.getAsInt();
            }
            i11 = Result.m1constructorimpl(Integer.valueOf(i12));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            i11 = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(i11) != null) {
            i11 = 5;
        }
        return ((Number) i11).intValue();
    }

    public final float d() {
        Object obj;
        float f11;
        JsonElement jsonElement;
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(f51560a.b());
            if (b11 == null || (jsonElement = b11.get("lowMemoryValue")) == null) {
                f11 = 1.0f;
            } else {
                f11 = jsonElement.getAsFloat();
            }
            obj = Result.m1constructorimpl(Float.valueOf(f11));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) != null) {
            obj = Float.valueOf(1.0f);
        }
        return ((Number) obj).floatValue();
    }

    public final int e() {
        int i11;
        int i12;
        JsonElement jsonElement;
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(f51560a.b());
            if (b11 == null || (jsonElement = b11.get("nativeCacheUpperLimit")) == null) {
                i12 = 1;
            } else {
                i12 = jsonElement.getAsInt();
            }
            i11 = Result.m1constructorimpl(Integer.valueOf(i12));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            i11 = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(i11) != null) {
            i11 = 1;
        }
        return ((Number) i11).intValue();
    }

    public final int f() {
        int i11;
        int i12;
        JsonElement jsonElement;
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(f51560a.b());
            if (b11 == null || (jsonElement = b11.get("psLinkInterval")) == null) {
                i12 = 6;
            } else {
                i12 = jsonElement.getAsInt();
            }
            i11 = Result.m1constructorimpl(Integer.valueOf(i12));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            i11 = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(i11) != null) {
            i11 = 6;
        }
        return ((Number) i11).intValue();
    }

    public final List g() {
        Object obj;
        String str;
        JsonElement jsonElement;
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(f51560a.b());
            if (b11 == null || (jsonElement = b11.get("urlParameterReplace")) == null) {
                str = null;
            } else {
                str = jsonElement.getAsString();
            }
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i11 = 0; i11 < length; i11++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i11);
                String string = jSONObject.getString("key");
                Intrinsics.g(string, "getString(...)");
                String string2 = jSONObject.getString(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                Intrinsics.g(string2, "getString(...)");
                String string3 = jSONObject.getString(NativeComponentConstants.KEY_COMPONENT_TYPE);
                Intrinsics.g(string3, "getString(...)");
                arrayList.add(new AdUrlParameterManager.a(string, string2, string3));
            }
            obj = Result.m1constructorimpl(arrayList);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) != null) {
            obj = CollectionsKt.l();
        }
        return (List) obj;
    }

    public final int h() {
        int i11;
        int i12;
        JsonElement jsonElement;
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(f51560a.b());
            if (b11 == null || (jsonElement = b11.get("videoCd")) == null) {
                i12 = 15;
            } else {
                i12 = jsonElement.getAsInt();
            }
            i11 = Result.m1constructorimpl(Integer.valueOf(i12));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            i11 = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(i11) != null) {
            i11 = 15;
        }
        return ((Number) i11).intValue();
    }

    public final boolean i() {
        Object obj;
        boolean z10;
        JsonElement jsonElement;
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(f51560a.b());
            if (b11 == null || (jsonElement = b11.get("adLinkOff")) == null) {
                z10 = false;
            } else {
                z10 = jsonElement.getAsBoolean();
            }
            obj = Result.m1constructorimpl(Boolean.valueOf(z10));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) != null) {
            obj = Boolean.FALSE;
        }
        return ((Boolean) obj).booleanValue();
    }

    public final boolean j() {
        Object obj;
        boolean z10;
        JsonElement jsonElement;
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(f51560a.b());
            if (b11 == null || (jsonElement = b11.get("adTriggerOff")) == null) {
                z10 = false;
            } else {
                z10 = jsonElement.getAsBoolean();
            }
            obj = Result.m1constructorimpl(Boolean.valueOf(z10));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) != null) {
            obj = Boolean.FALSE;
        }
        return ((Boolean) obj).booleanValue();
    }

    public final boolean k() {
        Object obj;
        boolean z10;
        JsonElement jsonElement;
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(f51560a.b());
            if (b11 == null || (jsonElement = b11.get("adRejectOff")) == null) {
                z10 = false;
            } else {
                z10 = jsonElement.getAsBoolean();
            }
            obj = Result.m1constructorimpl(Boolean.valueOf(z10));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) != null) {
            obj = Boolean.FALSE;
        }
        return ((Boolean) obj).booleanValue();
    }

    public final boolean l() {
        Object obj;
        boolean z10;
        JsonElement jsonElement;
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(f51560a.b());
            if (b11 == null || (jsonElement = b11.get("isOpenAd")) == null) {
                z10 = true;
            } else {
                z10 = jsonElement.getAsBoolean();
            }
            obj = Result.m1constructorimpl(Boolean.valueOf(z10));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) != null) {
            obj = Boolean.TRUE;
        }
        return ((Boolean) obj).booleanValue();
    }

    public final boolean m() {
        Object obj;
        boolean z10;
        JsonElement jsonElement;
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(f51560a.b());
            if (b11 == null || (jsonElement = b11.get("showAdTag")) == null) {
                z10 = false;
            } else {
                z10 = jsonElement.getAsBoolean();
            }
            obj = Result.m1constructorimpl(Boolean.valueOf(z10));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) != null) {
            obj = Boolean.FALSE;
        }
        return ((Boolean) obj).booleanValue();
    }

    public final boolean n() {
        Object obj;
        boolean z10;
        JsonElement jsonElement;
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(f51560a.b());
            if (b11 == null || (jsonElement = b11.get("showHiAdTag")) == null) {
                z10 = false;
            } else {
                z10 = jsonElement.getAsBoolean();
            }
            obj = Result.m1constructorimpl(Boolean.valueOf(z10));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) != null) {
            obj = Boolean.FALSE;
        }
        return ((Boolean) obj).booleanValue();
    }

    public final boolean o() {
        Object obj;
        boolean z10;
        JsonElement jsonElement;
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(f51560a.b());
            if (b11 == null || (jsonElement = b11.get("isVipSkipAd")) == null) {
                z10 = true;
            } else {
                z10 = jsonElement.getAsBoolean();
            }
            obj = Result.m1constructorimpl(Boolean.valueOf(z10));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) != null) {
            obj = Boolean.TRUE;
        }
        return ((Boolean) obj).booleanValue();
    }
}
