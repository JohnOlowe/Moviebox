package com.transsion.ad.web;

import android.text.TextUtils;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: source */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f51815a = new c();

    private c() {
    }

    public final void a(String str, b bVar) {
        Object obj;
        Intrinsics.h(bVar, "callback");
        if (TextUtils.isEmpty(str)) {
            bVar.onAdStateCallback(H5AdStateEnum.MB_H5_AD_STATE_ON_FAIL.getValue(), "adConfig is empty");
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            if (str == null) {
                str = "{}";
            }
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("sceneId");
            if (TextUtils.isEmpty(optString)) {
                bVar.onAdStateCallback(H5AdStateEnum.MB_H5_AD_STATE_ON_FAIL.getValue(), "sceneId is empty");
                return;
            }
            int optInt = jSONObject.optInt("adType");
            if (optInt == 3) {
                H5VideoAdProvider.f51810a.h(optString, bVar);
            } else if (optInt == 4) {
                H5InterstitialAdProvider.f51806a.f(optString, bVar);
            }
            obj = Result.m1constructorimpl(Unit.f74408a);
            Throwable r32 = Result.m4exceptionOrNullimpl(obj);
            if (r32 != null) {
                bVar.onAdStateCallback(H5AdStateEnum.MB_H5_AD_STATE_ON_FAIL.getValue(), r32.getMessage());
            }
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
    }
}
