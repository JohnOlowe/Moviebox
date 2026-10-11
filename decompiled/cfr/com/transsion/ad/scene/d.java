/*
 * Decompiled with CFR 0.152.
 */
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
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import oi.a;

public final class d {
    public static final d a;
    private static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        a = hashMap;
        b = hashMap = new HashMap();
    }

    private d() {
    }

    private final String a() {
        String string2 = d.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final JsonObject b(String object) {
        Throwable throwable2;
        Object object2;
        block8: {
            boolean bl;
            boolean bl2;
            Iterator iterator;
            block7: {
                object2 = "";
                try {
                    iterator = Result.Companion;
                    iterator = b;
                    bl2 = iterator.containsKey(object);
                    if (!bl2) break block7;
                    iterator = iterator.get(object);
                    if ((iterator = (JsonObject)((Object)iterator)) != null) {
                        return iterator;
                    }
                }
                catch (Throwable throwable2) {
                    break block8;
                }
            }
            iterator = f.a;
            iterator = ((f)((Object)iterator)).c();
            Object object3 = "non_ad_scene_config_data";
            iterator = ((MMKV)((Object)iterator)).getString((String)object3, (String)object2);
            object3 = JsonArray.class;
            iterator = o.d((String)((Object)iterator), (Class)object3);
            if ((iterator = (JsonArray)((Object)iterator)) != null) {
                iterator = iterator.iterator();
                while (bl2 = iterator.hasNext()) {
                    object3 = iterator.next();
                    if ((object3 = (JsonElement)object3) == null || (object3 = ((JsonElement)object3).getAsJsonObject()) == null) continue;
                    Object object4 = "id";
                    if ((object4 = ((JsonObject)object3).get((String)object4)) == null || (object4 = ((JsonElement)object4).getAsString()) == null) {
                        object4 = object2;
                    }
                    HashMap hashMap = b;
                    hashMap.put(object4, object3);
                }
            }
            if (bl = (object2 = b).containsKey(object)) {
                object = object2.get(object);
                return (JsonObject)object;
            }
            object = Unit.a;
            Result.constructor-impl(object);
            return null;
        }
        object2 = Result.Companion;
        Object object5 = ResultKt.a(throwable2);
        Result.constructor-impl(object5);
        return null;
    }

    public final String c() {
        Object object = Result.Companion;
        object = f.a;
        object = ((f)object).c();
        Object object2 = "non_ad_scene_config_data";
        String string2 = "";
        object = ((MMKV)object).getString((String)object2, string2);
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 != null) {
            object = null;
        }
        return (String)object;
    }

    public final String d() {
        return f.a.c().getString("non_ad_scene_version", "");
    }

    public final boolean e() {
        return TextUtils.isEmpty(f.a.c().getString("non_ad_scene_config_data", "")) ^ true;
    }

    public final void f(String string2) {
        Intrinsics.h(string2, "assetsString");
        f.a.c().putString("non_ad_scene_config_data", string2);
        a a9 = oi.a.a;
        string2 = this.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> setScene4Assets() --> \u573a\u666f\u4fe1\u606f\u4fdd\u5b58\u5230MMKV --> success");
        String string3 = stringBuilder.toString();
        oi.a.c(a9, string3, 0, false, 6, null);
    }

    public final void g(MbAdPlansDto mbAdPlansDto) {
        Intrinsics.h(mbAdPlansDto, "mbAdPlansDto");
        Object object = f.a;
        Object object2 = ((f)object).c();
        CharSequence charSequence = "non_ad_scene_version";
        object2 = ((MMKV)object2).getString((String)charSequence, "");
        Object object3 = mbAdPlansDto.getData();
        String string2 = null;
        object3 = object3 != null ? ((MbAdPlansBean)object3).getVersionAdScene() : null;
        boolean bl = TextUtils.equals((CharSequence)object2, (CharSequence)object3);
        if (!bl) {
            object2 = ((f)object).c();
            ((MMKV)object2).putString((String)charSequence, (String)object3);
            object = ((f)object).c();
            Object object4 = mbAdPlansDto.getData();
            if (object4 != null) {
                string2 = ((MbAdPlansBean)object4).getAdSceneConfigData();
            }
            ((MMKV)object).putString("non_ad_scene_config_data", string2);
            a a9 = oi.a.a;
            object = this.a();
            object4 = new StringBuilder();
            ((StringBuilder)object4).append((String)object);
            object = " --> setSceneConfig() --> \u573a\u666f\u4fe1\u606f\u4fdd\u5b58\u5230MMKV --> success --> newVersion = ";
            ((StringBuilder)object4).append((String)object);
            ((StringBuilder)object4).append((String)object3);
            String string3 = ((StringBuilder)object4).toString();
            int n8 = 6;
            oi.a.c(a9, string3, 0, false, n8, null);
        } else {
            object = oi.a.a;
            String string4 = this.a();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append(string4);
            ((StringBuilder)charSequence).append(" --> setSceneConfig() --> \u7248\u672c\u53f7\u4e00\u81f4\uff0c\u670d\u52a1\u7aef\u4e0d\u4f1a\u4e0b\u53d1list \u7701\u6d41\u91cf --> localAdSceneVersion = ");
            ((StringBuilder)charSequence).append((String)object2);
            ((StringBuilder)charSequence).append(" --> newVersion = ");
            ((StringBuilder)charSequence).append((String)object3);
            string4 = ((StringBuilder)charSequence).toString();
            int n9 = 6;
            string2 = null;
            object2 = null;
            object3 = null;
            oi.a.c((a)object, string4, 0, false, n9, null);
        }
    }
}

