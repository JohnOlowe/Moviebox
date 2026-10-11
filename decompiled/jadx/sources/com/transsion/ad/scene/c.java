package com.transsion.ad.scene;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import hi.e;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f51561a = new c();

    private c() {
    }

    public static /* synthetic */ boolean b(c cVar, String str, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return cVar.a(str, z10);
    }

    public static /* synthetic */ boolean d(c cVar, String str, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return cVar.c(str, z10);
    }

    public static /* synthetic */ boolean f(c cVar, String str, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return cVar.e(str, z10);
    }

    public final boolean a(String str, boolean z10) {
        Object obj;
        boolean z11;
        JsonElement jsonElement;
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(str);
            if (b11 == null || (jsonElement = b11.get("hiOff")) == null) {
                z11 = z10;
            } else {
                z11 = jsonElement.getAsBoolean();
            }
            obj = Result.m1constructorimpl(Boolean.valueOf(z11));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) != null) {
            obj = Boolean.valueOf(z10);
        }
        return ((Boolean) obj).booleanValue();
    }

    public final boolean c(String str, boolean z10) {
        Object obj;
        boolean z11;
        JsonElement jsonElement;
        Intrinsics.h(str, "sceneId");
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(str);
            if (b11 == null || (jsonElement = b11.get("nonOff")) == null) {
                z11 = z10;
            } else {
                z11 = jsonElement.getAsBoolean();
            }
            obj = Result.m1constructorimpl(Boolean.valueOf(z11));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) != null) {
            obj = Boolean.valueOf(z10);
        }
        return ((Boolean) obj).booleanValue();
    }

    public final boolean e(String str, boolean z10) {
        Object obj;
        boolean z11;
        JsonElement jsonElement;
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(str);
            if (b11 == null || (jsonElement = b11.get("sceneOff")) == null) {
                z11 = z10;
            } else {
                z11 = jsonElement.getAsBoolean();
            }
            obj = Result.m1constructorimpl(Boolean.valueOf(z11));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) != null) {
            obj = Boolean.valueOf(z10);
        }
        return ((Boolean) obj).booleanValue();
    }

    public final boolean g(String str) {
        if (!e.f88a.a()) {
            return false;
        }
        if (!b.f51560a.o() && !a.f51559a.w(str)) {
            return false;
        }
        return true;
    }
}
