/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.scene;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.transsion.ad.scene.d;
import com.transsion.ad.strategy.AdUrlParameterManager$a;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

public final class b {
    public static final b a;

    static {
        b b9;
        a = b9 = new b();
    }

    private b() {
    }

    private final String b() {
        return "GlobConfigScene";
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final int a() {
        Object object;
        Object object2;
        block6: {
            Throwable throwable2;
            block5: {
                int n8;
                block4: {
                    block3: {
                        try {
                            object2 = Result.Companion;
                            object2 = d.a;
                            object = a;
                            object = super.b();
                            object2 = ((d)object2).b((String)object);
                            if (object2 == null || (object2 = ((JsonObject)object2).get((String)(object = "adConfigRequestIntervalSecond"))) == null) break block3;
                            n8 = ((JsonElement)object2).getAsInt();
                            break block4;
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    n8 = 0;
                    object2 = null;
                }
                object2 = n8;
                object2 = Result.constructor-impl(object2);
                break block6;
            }
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object2);
        if (object == null) {
            return ((Number)object2).intValue();
        }
        object2 = 0;
        return ((Number)object2).intValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final int c() {
        Object object;
        Object object2;
        int n8;
        block4: {
            Throwable throwable2;
            block3: {
                int n9;
                n8 = 5;
                try {
                    object2 = Result.Companion;
                    object2 = d.a;
                    object = a;
                    object = super.b();
                    object2 = ((d)object2).b((String)object);
                    n9 = object2 != null && (object2 = ((JsonObject)object2).get((String)(object = "interstitialCd"))) != null ? ((JsonElement)object2).getAsInt() : n8;
                }
                catch (Throwable throwable2) {
                    break block3;
                }
                object2 = n9;
                object2 = Result.constructor-impl(object2);
                break block4;
            }
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object2);
        if (object == null) {
            return ((Number)object2).intValue();
        }
        object2 = n8;
        return ((Number)object2).intValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final float d() {
        Object object;
        Object object2;
        float f9;
        block4: {
            Throwable throwable2;
            block3: {
                float f10;
                f9 = 1.0f;
                try {
                    object2 = Result.Companion;
                    object2 = d.a;
                    object = a;
                    object = super.b();
                    object2 = ((d)object2).b((String)object);
                    f10 = object2 != null && (object2 = ((JsonObject)object2).get((String)(object = "lowMemoryValue"))) != null ? ((JsonElement)object2).getAsFloat() : f9;
                }
                catch (Throwable throwable2) {
                    break block3;
                }
                object2 = Float.valueOf(f10);
                object2 = Result.constructor-impl(object2);
                break block4;
            }
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object2);
        if (object == null) {
            return ((Number)object2).floatValue();
        }
        object2 = Float.valueOf(f9);
        return ((Number)object2).floatValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final int e() {
        Object object;
        Object object2;
        int n8;
        block4: {
            Throwable throwable2;
            block3: {
                int n9;
                n8 = 1;
                try {
                    object2 = Result.Companion;
                    object2 = d.a;
                    object = a;
                    object = super.b();
                    object2 = ((d)object2).b((String)object);
                    n9 = object2 != null && (object2 = ((JsonObject)object2).get((String)(object = "nativeCacheUpperLimit"))) != null ? ((JsonElement)object2).getAsInt() : n8;
                }
                catch (Throwable throwable2) {
                    break block3;
                }
                object2 = n9;
                object2 = Result.constructor-impl(object2);
                break block4;
            }
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object2);
        if (object == null) {
            return ((Number)object2).intValue();
        }
        object2 = n8;
        return ((Number)object2).intValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final int f() {
        Object object;
        Object object2;
        int n8;
        block4: {
            Throwable throwable2;
            block3: {
                int n9;
                n8 = 6;
                try {
                    object2 = Result.Companion;
                    object2 = d.a;
                    object = a;
                    object = super.b();
                    object2 = ((d)object2).b((String)object);
                    n9 = object2 != null && (object2 = ((JsonObject)object2).get((String)(object = "psLinkInterval"))) != null ? ((JsonElement)object2).getAsInt() : n8;
                }
                catch (Throwable throwable2) {
                    break block3;
                }
                object2 = n9;
                object2 = Result.constructor-impl(object2);
                break block4;
            }
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object2);
        if (object == null) {
            return ((Number)object2).intValue();
        }
        object2 = n8;
        return ((Number)object2).intValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final List g() {
        Object object;
        Object object2;
        block5: {
            Throwable throwable2;
            block4: {
                String string2;
                Object object3;
                Object object4;
                object2 = "getString(...)";
                try {
                    object = Result.Companion;
                    object = d.a;
                    object4 = a;
                    object4 = ((b)object4).b();
                    object = ((d)object).b((String)object4);
                    object = object != null && (object = ((JsonObject)object).get((String)(object4 = "urlParameterReplace"))) != null ? ((JsonElement)object).getAsString() : null;
                }
                catch (Throwable throwable2) {
                    break block4;
                }
                object4 = new JSONArray((String)object);
                object = new Object();
                int n8 = ((JSONArray)object4).length();
                for (int n9 = 0; n9 < n8; object3 = ((JSONObject)object3).getString(string2), ++n9) {
                    object3 = ((JSONArray)object4).getJSONObject(n9);
                    String string3 = "key";
                    string3 = ((JSONObject)object3).getString(string3);
                    Intrinsics.g(string3, (String)object2);
                    String string4 = "value";
                    string4 = ((JSONObject)object3).getString(string4);
                    Intrinsics.g(string4, (String)object2);
                    string2 = "type";
                    Intrinsics.g(object3, (String)object2);
                    AdUrlParameterManager$a adUrlParameterManager$a = new AdUrlParameterManager$a(string3, string4, (String)object3);
                    object.add(adUrlParameterManager$a);
                }
                object2 = Result.constructor-impl(object);
                break block5;
            }
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object2);
        if (object == null) {
            return (List)object2;
        }
        object2 = CollectionsKt.l();
        return (List)object2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final int h() {
        Object object;
        Object object2;
        int n8;
        block4: {
            Throwable throwable2;
            block3: {
                int n9;
                n8 = 15;
                try {
                    object2 = Result.Companion;
                    object2 = d.a;
                    object = a;
                    object = super.b();
                    object2 = ((d)object2).b((String)object);
                    n9 = object2 != null && (object2 = ((JsonObject)object2).get((String)(object = "videoCd"))) != null ? ((JsonElement)object2).getAsInt() : n8;
                }
                catch (Throwable throwable2) {
                    break block3;
                }
                object2 = n9;
                object2 = Result.constructor-impl(object2);
                break block4;
            }
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object2);
        if (object == null) {
            return ((Number)object2).intValue();
        }
        object2 = n8;
        return ((Number)object2).intValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean i() {
        Object object;
        Object object2;
        block6: {
            Throwable throwable2;
            block5: {
                boolean bl;
                block4: {
                    block3: {
                        try {
                            object2 = Result.Companion;
                            object2 = d.a;
                            object = a;
                            object = super.b();
                            object2 = ((d)object2).b((String)object);
                            if (object2 == null || (object2 = ((JsonObject)object2).get((String)(object = "adLinkOff"))) == null) break block3;
                            bl = ((JsonElement)object2).getAsBoolean();
                            break block4;
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    bl = false;
                    object2 = null;
                }
                object2 = bl;
                object2 = Result.constructor-impl(object2);
                break block6;
            }
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object2);
        if (object == null) {
            return (Boolean)object2;
        }
        object2 = Boolean.FALSE;
        return (Boolean)object2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean j() {
        Object object;
        Object object2;
        block6: {
            Throwable throwable2;
            block5: {
                boolean bl;
                block4: {
                    block3: {
                        try {
                            object2 = Result.Companion;
                            object2 = d.a;
                            object = a;
                            object = super.b();
                            object2 = ((d)object2).b((String)object);
                            if (object2 == null || (object2 = ((JsonObject)object2).get((String)(object = "adTriggerOff"))) == null) break block3;
                            bl = ((JsonElement)object2).getAsBoolean();
                            break block4;
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    bl = false;
                    object2 = null;
                }
                object2 = bl;
                object2 = Result.constructor-impl(object2);
                break block6;
            }
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object2);
        if (object == null) {
            return (Boolean)object2;
        }
        object2 = Boolean.FALSE;
        return (Boolean)object2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean k() {
        Object object;
        Object object2;
        block6: {
            Throwable throwable2;
            block5: {
                boolean bl;
                block4: {
                    block3: {
                        try {
                            object2 = Result.Companion;
                            object2 = d.a;
                            object = a;
                            object = super.b();
                            object2 = ((d)object2).b((String)object);
                            if (object2 == null || (object2 = ((JsonObject)object2).get((String)(object = "adRejectOff"))) == null) break block3;
                            bl = ((JsonElement)object2).getAsBoolean();
                            break block4;
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    bl = false;
                    object2 = null;
                }
                object2 = bl;
                object2 = Result.constructor-impl(object2);
                break block6;
            }
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object2);
        if (object == null) {
            return (Boolean)object2;
        }
        object2 = Boolean.FALSE;
        return (Boolean)object2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean l() {
        Object object;
        Object object2;
        block4: {
            Throwable throwable2;
            block3: {
                boolean bl;
                try {
                    object2 = Result.Companion;
                    object2 = d.a;
                    object = a;
                    object = super.b();
                    object2 = ((d)object2).b((String)object);
                    bl = object2 != null && (object2 = ((JsonObject)object2).get((String)(object = "isOpenAd"))) != null ? ((JsonElement)object2).getAsBoolean() : true;
                }
                catch (Throwable throwable2) {
                    break block3;
                }
                object2 = bl;
                object2 = Result.constructor-impl(object2);
                break block4;
            }
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object2);
        if (object == null) {
            return (Boolean)object2;
        }
        object2 = Boolean.TRUE;
        return (Boolean)object2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean m() {
        Object object;
        Object object2;
        block6: {
            Throwable throwable2;
            block5: {
                boolean bl;
                block4: {
                    block3: {
                        try {
                            object2 = Result.Companion;
                            object2 = d.a;
                            object = a;
                            object = super.b();
                            object2 = ((d)object2).b((String)object);
                            if (object2 == null || (object2 = ((JsonObject)object2).get((String)(object = "showAdTag"))) == null) break block3;
                            bl = ((JsonElement)object2).getAsBoolean();
                            break block4;
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    bl = false;
                    object2 = null;
                }
                object2 = bl;
                object2 = Result.constructor-impl(object2);
                break block6;
            }
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object2);
        if (object == null) {
            return (Boolean)object2;
        }
        object2 = Boolean.FALSE;
        return (Boolean)object2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean n() {
        Object object;
        Object object2;
        block6: {
            Throwable throwable2;
            block5: {
                boolean bl;
                block4: {
                    block3: {
                        try {
                            object2 = Result.Companion;
                            object2 = d.a;
                            object = a;
                            object = super.b();
                            object2 = ((d)object2).b((String)object);
                            if (object2 == null || (object2 = ((JsonObject)object2).get((String)(object = "showHiAdTag"))) == null) break block3;
                            bl = ((JsonElement)object2).getAsBoolean();
                            break block4;
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    bl = false;
                    object2 = null;
                }
                object2 = bl;
                object2 = Result.constructor-impl(object2);
                break block6;
            }
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object2);
        if (object == null) {
            return (Boolean)object2;
        }
        object2 = Boolean.FALSE;
        return (Boolean)object2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean o() {
        Object object;
        Object object2;
        block4: {
            Throwable throwable2;
            block3: {
                boolean bl;
                try {
                    object2 = Result.Companion;
                    object2 = d.a;
                    object = a;
                    object = super.b();
                    object2 = ((d)object2).b((String)object);
                    bl = object2 != null && (object2 = ((JsonObject)object2).get((String)(object = "isVipSkipAd"))) != null ? ((JsonElement)object2).getAsBoolean() : true;
                }
                catch (Throwable throwable2) {
                    break block3;
                }
                object2 = bl;
                object2 = Result.constructor-impl(object2);
                break block4;
            }
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object2);
        if (object == null) {
            return (Boolean)object2;
        }
        object2 = Boolean.TRUE;
        return (Boolean)object2;
    }
}

