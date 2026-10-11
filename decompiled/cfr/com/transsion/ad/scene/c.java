/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.scene;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.transsion.ad.scene.a;
import com.transsion.ad.scene.b;
import com.transsion.ad.scene.d;
import hi.e;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

public final class c {
    public static final c a;

    static {
        c c9;
        a = c9 = new c();
    }

    private c() {
    }

    public static /* synthetic */ boolean b(c c9, String string2, boolean bl, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl = false;
        }
        return c9.a(string2, bl);
    }

    public static /* synthetic */ boolean d(c c9, String string2, boolean bl, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl = false;
        }
        return c9.c(string2, bl);
    }

    public static /* synthetic */ boolean f(c c9, String string2, boolean bl, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl = false;
        }
        return c9.e(string2, bl);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean a(String object, boolean bl) {
        Object object2;
        block4: {
            Throwable throwable2;
            block3: {
                boolean bl2;
                try {
                    object2 = Result.Companion;
                    object2 = d.a;
                    object = ((d)object2).b((String)object);
                    bl2 = object != null && (object = ((JsonObject)object).get((String)(object2 = "hiOff"))) != null ? ((JsonElement)object).getAsBoolean() : bl;
                }
                catch (Throwable throwable2) {
                    break block3;
                }
                object = bl2;
                object = Result.constructor-impl(object);
                break block4;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 == null) {
            return (Boolean)object;
        }
        object = bl;
        return (Boolean)object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean c(String object, boolean bl) {
        Object object2;
        block4: {
            Throwable throwable2;
            block3: {
                boolean bl2;
                object2 = "sceneId";
                Intrinsics.h(object, (String)object2);
                try {
                    object2 = Result.Companion;
                    object2 = d.a;
                    object = ((d)object2).b((String)object);
                    bl2 = object != null && (object = ((JsonObject)object).get((String)(object2 = "nonOff"))) != null ? ((JsonElement)object).getAsBoolean() : bl;
                }
                catch (Throwable throwable2) {
                    break block3;
                }
                object = bl2;
                object = Result.constructor-impl(object);
                break block4;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 == null) {
            return (Boolean)object;
        }
        object = bl;
        return (Boolean)object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean e(String object, boolean bl) {
        Object object2;
        block4: {
            Throwable throwable2;
            block3: {
                boolean bl2;
                try {
                    object2 = Result.Companion;
                    object2 = d.a;
                    object = ((d)object2).b((String)object);
                    bl2 = object != null && (object = ((JsonObject)object).get((String)(object2 = "sceneOff"))) != null ? ((JsonElement)object).getAsBoolean() : bl;
                }
                catch (Throwable throwable2) {
                    break block3;
                }
                object = bl2;
                object = Result.constructor-impl(object);
                break block4;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 == null) {
            return (Boolean)object;
        }
        object = bl;
        return (Boolean)object;
    }

    public final boolean g(String string2) {
        Object object = e.a;
        boolean bl = ((e)object).a();
        if (bl) {
            object = b.a;
            bl = ((b)object).o();
            boolean bl2 = true;
            if (bl) {
                return bl2;
            }
            object = com.transsion.ad.scene.a.a;
            boolean bl3 = ((a)object).w(string2);
            if (bl3) {
                return bl2;
            }
        }
        return false;
    }
}

