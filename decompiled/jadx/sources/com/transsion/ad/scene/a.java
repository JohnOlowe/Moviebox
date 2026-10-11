package com.transsion.ad.scene;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f51559a = new a();

    private a() {
    }

    public static /* synthetic */ int c(a aVar, String str, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return aVar.b(str, i11);
    }

    public static /* synthetic */ int p(a aVar, String str, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 5;
        }
        return aVar.o(str, i11);
    }

    public static /* synthetic */ int r(a aVar, String str, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 5;
        }
        return aVar.q(str, i11);
    }

    public final String a(String str) {
        JsonElement jsonElement;
        String asString;
        JsonObject b11 = d.f51562a.b(str);
        if (b11 == null || (jsonElement = b11.get("adActivityStyle")) == null || (asString = jsonElement.getAsString()) == null) {
            return "";
        }
        return asString;
    }

    public final int b(String str, int i11) {
        JsonElement jsonElement;
        JsonObject b11 = d.f51562a.b(str);
        if (b11 == null || (jsonElement = b11.get("biddingTime")) == null) {
            return i11;
        }
        return jsonElement.getAsInt();
    }

    public final int d(String str) {
        int i11;
        int i12;
        JsonElement jsonElement;
        Intrinsics.h(str, "sceneId");
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(str);
            if (b11 == null || (jsonElement = b11.get("dailyDisplayLimit")) == null) {
                i12 = -1;
            } else {
                i12 = jsonElement.getAsInt();
            }
            i11 = Result.m1constructorimpl(Integer.valueOf(i12));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            i11 = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(i11) != null) {
            i11 = -1;
        }
        return ((Number) i11).intValue();
    }

    public final int e(String str) {
        int i11;
        int i12;
        JsonElement jsonElement;
        Intrinsics.h(str, "sceneId");
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(str);
            if (b11 == null || (jsonElement = b11.get("delayClose")) == null) {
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

    public final int f(String str) {
        int i11;
        int i12;
        JsonElement jsonElement;
        Intrinsics.h(str, "sceneId");
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(str);
            if (b11 == null || (jsonElement = b11.get("displayIntervalTime")) == null) {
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

    public final int g(String str) {
        int i11;
        int i12;
        JsonElement jsonElement;
        Intrinsics.h(str, "sceneId");
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(str);
            if (b11 == null || (jsonElement = b11.get("fillAmount")) == null) {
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

    public final String h(String str) {
        Object obj;
        String str2;
        JsonElement jsonElement;
        String str3 = null;
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(str);
            if (b11 == null || (jsonElement = b11.get("hiId")) == null) {
                str2 = null;
            } else {
                str2 = jsonElement.getAsString();
            }
            obj = Result.m1constructorimpl(str2);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) == null) {
            str3 = obj;
        }
        return str3;
    }

    public final String i(String str) {
        Object obj;
        String str2;
        JsonElement jsonElement;
        String str3 = null;
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(str);
            if (b11 == null || (jsonElement = b11.get("hiSspId")) == null) {
                str2 = null;
            } else {
                str2 = jsonElement.getAsString();
            }
            obj = Result.m1constructorimpl(str2);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) == null) {
            str3 = obj;
        }
        return str3;
    }

    public final Integer j(String str) {
        Object obj;
        Integer num;
        JsonElement jsonElement;
        Integer num2 = null;
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(str);
            if (b11 == null || (jsonElement = b11.get("interstitialCd")) == null) {
                num = null;
            } else {
                num = Integer.valueOf(jsonElement.getAsInt());
            }
            obj = Result.m1constructorimpl(num);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) == null) {
            num2 = obj;
        }
        return num2;
    }

    public final int k(String str) {
        JsonElement jsonElement;
        Intrinsics.h(str, "sceneId");
        JsonObject b11 = d.f51562a.b(str);
        if (b11 == null || (jsonElement = b11.get("interval")) == null) {
            return 10;
        }
        return jsonElement.getAsInt();
    }

    public final boolean l(String str) {
        Object obj;
        boolean z10;
        JsonElement jsonElement;
        Intrinsics.h(str, "sceneId");
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(str);
            if (b11 == null || (jsonElement = b11.get("isShowMemberEntrance")) == null) {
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

    public final int m(String str) {
        Object obj;
        int i11;
        JsonElement jsonElement;
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(str);
            if (b11 == null || (jsonElement = b11.get("nativeCacheUpperLimit")) == null) {
                i11 = b.f51560a.e();
            } else {
                i11 = jsonElement.getAsInt();
            }
            obj = Result.m1constructorimpl(Integer.valueOf(i11));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) != null) {
            obj = Integer.valueOf(b.f51560a.e());
        }
        return ((Number) obj).intValue();
    }

    public final int n(String str) {
        JsonElement jsonElement;
        JsonObject b11 = d.f51562a.b(str);
        if (b11 == null || (jsonElement = b11.get("refreshTime")) == null) {
            return 30;
        }
        return jsonElement.getAsInt();
    }

    public final int o(String str, int i11) {
        Object obj;
        int i12;
        JsonElement jsonElement;
        Intrinsics.h(str, "sceneId");
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(str);
            if (b11 == null || (jsonElement = b11.get("x")) == null) {
                i12 = i11;
            } else {
                i12 = jsonElement.getAsInt();
            }
            obj = Result.m1constructorimpl(Integer.valueOf(i12));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) != null) {
            obj = Integer.valueOf(i11);
        }
        return ((Number) obj).intValue();
    }

    public final int q(String str, int i11) {
        Object obj;
        int i12;
        JsonElement jsonElement;
        Intrinsics.h(str, "sceneId");
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(str);
            if (b11 == null || (jsonElement = b11.get("y")) == null) {
                i12 = i11;
            } else {
                i12 = jsonElement.getAsInt();
            }
            obj = Result.m1constructorimpl(Integer.valueOf(i12));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) != null) {
            obj = Integer.valueOf(i11);
        }
        return ((Number) obj).intValue();
    }

    public final int s(String str) {
        int i11;
        int i12;
        JsonElement jsonElement;
        Intrinsics.h(str, "sceneId");
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(str);
            if (b11 == null || (jsonElement = b11.get("countDown")) == null) {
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

    public final int t(String str) {
        int i11;
        int i12;
        JsonElement jsonElement;
        Intrinsics.h(str, "sceneId");
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(str);
            if (b11 == null || (jsonElement = b11.get("timeOut")) == null) {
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

    public final Integer u(String str) {
        Object obj;
        Integer num;
        JsonElement jsonElement;
        Integer num2 = null;
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(str);
            if (b11 == null || (jsonElement = b11.get("videoCd")) == null) {
                num = null;
            } else {
                num = Integer.valueOf(jsonElement.getAsInt());
            }
            obj = Result.m1constructorimpl(num);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) == null) {
            num2 = obj;
        }
        return num2;
    }

    public final boolean v(String str) {
        Object obj;
        boolean z10;
        JsonElement jsonElement;
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(str);
            if (b11 == null || (jsonElement = b11.get("isSwipeToClick")) == null) {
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

    public final boolean w(String str) {
        Object obj;
        boolean z10;
        JsonElement jsonElement;
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(str);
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
