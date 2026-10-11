package com.transsion.ad.scene;

import android.text.TextUtils;
import com.blankj.utilcode.util.o;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mmkv.MMKV;
import com.transsion.ad.monopoly.model.MbAdPlansBean;
import com.transsion.ad.monopoly.model.MbAdPlansDto;
import com.transsion.ad.strategy.f;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import oi.a;

/* compiled from: source */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final d f51562a = new d();

    /* renamed from: b  reason: collision with root package name */
    private static final HashMap f51563b = new HashMap();

    private d() {
    }

    private final String a() {
        String simpleName = d.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final JsonObject b(String str) {
        JsonObject asJsonObject;
        String str2;
        JsonObject jsonObject;
        try {
            Result.Companion companion = Result.Companion;
            HashMap hashMap = f51563b;
            if (hashMap.containsKey(str) && (jsonObject = (JsonObject) hashMap.get(str)) != null) {
                return jsonObject;
            }
            JsonArray<JsonElement> jsonArray = (JsonArray) o.d(f.f51590a.c().getString("non_ad_scene_config_data", ""), JsonArray.class);
            if (jsonArray != null) {
                for (JsonElement jsonElement : jsonArray) {
                    if (!(jsonElement == null || (asJsonObject = jsonElement.getAsJsonObject()) == null)) {
                        JsonElement jsonElement2 = asJsonObject.get("id");
                        if (jsonElement2 == null || (str2 = jsonElement2.getAsString()) == null) {
                            str2 = "";
                        }
                        f51563b.put(str2, asJsonObject);
                    }
                }
            }
            HashMap hashMap2 = f51563b;
            if (hashMap2.containsKey(str)) {
                return (JsonObject) hashMap2.get(str);
            }
            Result.m1constructorimpl(Unit.f74408a);
            return null;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
            return null;
        }
    }

    public final String c() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m1constructorimpl(f.f51590a.c().getString("non_ad_scene_config_data", ""));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) != null) {
            obj = null;
        }
        return (String) obj;
    }

    public final String d() {
        return f.f51590a.c().getString("non_ad_scene_version", "");
    }

    public final boolean e() {
        return !TextUtils.isEmpty(f.f51590a.c().getString("non_ad_scene_config_data", ""));
    }

    public final void f(String str) {
        Intrinsics.h(str, "assetsString");
        f.f51590a.c().putString("non_ad_scene_config_data", str);
        a aVar = a.f62864a;
        String a11 = a();
        a.c(aVar, a11 + " --> setScene4Assets() --> 场景信息保存到MMKV --> success", 0, false, 6, (Object) null);
    }

    public final void g(MbAdPlansDto mbAdPlansDto) {
        String str;
        Intrinsics.h(mbAdPlansDto, "mbAdPlansDto");
        f fVar = f.f51590a;
        String string = fVar.c().getString("non_ad_scene_version", "");
        MbAdPlansBean data = mbAdPlansDto.getData();
        String str2 = null;
        if (data != null) {
            str = data.getVersionAdScene();
        } else {
            str = null;
        }
        if (!TextUtils.equals(string, str)) {
            fVar.c().putString("non_ad_scene_version", str);
            MMKV c11 = fVar.c();
            MbAdPlansBean data2 = mbAdPlansDto.getData();
            if (data2 != null) {
                str2 = data2.getAdSceneConfigData();
            }
            c11.putString("non_ad_scene_config_data", str2);
            a.c(a.f62864a, a() + " --> setSceneConfig() --> 场景信息保存到MMKV --> success --> newVersion = " + str, 0, false, 6, (Object) null);
            return;
        }
        a.c(a.f62864a, a() + " --> setSceneConfig() --> 版本号一致，服务端不会下发list 省流量 --> localAdSceneVersion = " + string + " --> newVersion = " + str, 0, false, 6, (Object) null);
    }
}
