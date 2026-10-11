/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.scene;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.transsion.ad.scene.b;
import com.transsion.ad.scene.d;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

public final class a {
    public static final a a;

    static {
        a a9;
        a = a9 = new a();
    }

    private a() {
    }

    public static /* synthetic */ int c(a a9, String string2, int n8, int n9, Object object) {
        if ((n9 &= 2) != 0) {
            n8 = 0;
        }
        return a9.b(string2, n8);
    }

    public static /* synthetic */ int p(a a9, String string2, int n8, int n9, Object object) {
        if ((n9 &= 2) != 0) {
            n8 = 5;
        }
        return a9.o(string2, n8);
    }

    public static /* synthetic */ int r(a a9, String string2, int n8, int n9, Object object) {
        if ((n9 &= 2) != 0) {
            n8 = 5;
        }
        return a9.q(string2, n8);
    }

    public final String a(String object) {
        Object object2 = d.a;
        if ((object = ((d)object2).b((String)object)) == null || (object = ((JsonObject)object).get((String)(object2 = "adActivityStyle"))) == null || (object = ((JsonElement)object).getAsString()) == null) {
            object = "";
        }
        return object;
    }

    public final int b(String object, int n8) {
        Object object2 = d.a;
        if ((object = ((d)object2).b((String)object)) != null && (object = ((JsonObject)object).get((String)(object2 = "biddingTime"))) != null) {
            n8 = ((JsonElement)object).getAsInt();
        }
        return n8;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final int d(String object) {
        Object object2;
        int n8;
        block4: {
            Throwable throwable2;
            block3: {
                int n9;
                String string2 = "sceneId";
                Intrinsics.h(object, string2);
                n8 = -1;
                try {
                    object2 = Result.Companion;
                    object2 = d.a;
                    object = ((d)object2).b((String)object);
                    n9 = object != null && (object = ((JsonObject)object).get((String)(object2 = "dailyDisplayLimit"))) != null ? ((JsonElement)object).getAsInt() : n8;
                }
                catch (Throwable throwable2) {
                    break block3;
                }
                object = n9;
                object = Result.constructor-impl(object);
                break block4;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 == null) {
            return ((Number)object).intValue();
        }
        object = n8;
        return ((Number)object).intValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final int e(String object) {
        Object object2;
        block6: {
            Throwable throwable2;
            block5: {
                int n8;
                block4: {
                    block3: {
                        Intrinsics.h(object, "sceneId");
                        try {
                            object2 = Result.Companion;
                            object2 = d.a;
                            object = ((d)object2).b((String)object);
                            if (object == null || (object = ((JsonObject)object).get((String)(object2 = "delayClose"))) == null) break block3;
                            n8 = ((JsonElement)object).getAsInt();
                            break block4;
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    n8 = 0;
                    object = null;
                }
                object = n8;
                object = Result.constructor-impl(object);
                break block6;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 == null) {
            return ((Number)object).intValue();
        }
        object = 0;
        return ((Number)object).intValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final int f(String object) {
        Object object2;
        block6: {
            Throwable throwable2;
            block5: {
                int n8;
                block4: {
                    block3: {
                        Intrinsics.h(object, "sceneId");
                        try {
                            object2 = Result.Companion;
                            object2 = d.a;
                            object = ((d)object2).b((String)object);
                            if (object == null || (object = ((JsonObject)object).get((String)(object2 = "displayIntervalTime"))) == null) break block3;
                            n8 = ((JsonElement)object).getAsInt();
                            break block4;
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    n8 = 0;
                    object = null;
                }
                object = n8;
                object = Result.constructor-impl(object);
                break block6;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 == null) {
            return ((Number)object).intValue();
        }
        object = 0;
        return ((Number)object).intValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final int g(String object) {
        Object object2;
        int n8;
        block4: {
            Throwable throwable2;
            block3: {
                int n9;
                String string2 = "sceneId";
                Intrinsics.h(object, string2);
                n8 = 1;
                try {
                    object2 = Result.Companion;
                    object2 = d.a;
                    object = ((d)object2).b((String)object);
                    n9 = object != null && (object = ((JsonObject)object).get((String)(object2 = "fillAmount"))) != null ? ((JsonElement)object).getAsInt() : n8;
                }
                catch (Throwable throwable2) {
                    break block3;
                }
                object = n9;
                object = Result.constructor-impl(object);
                break block4;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 == null) {
            return ((Number)object).intValue();
        }
        object = n8;
        return ((Number)object).intValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final String h(String object) {
        Object object2;
        Object object3;
        block4: {
            Throwable throwable2;
            block3: {
                object3 = null;
                try {
                    object2 = Result.Companion;
                    object2 = d.a;
                    object = ((d)object2).b((String)object);
                    object = object != null && (object = ((JsonObject)object).get((String)(object2 = "hiId"))) != null ? ((JsonElement)object).getAsString() : null;
                }
                catch (Throwable throwable2) {
                    break block3;
                }
                object = Result.constructor-impl(object);
                break block4;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 == null) {
            object3 = object;
        }
        return (String)object3;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final String i(String object) {
        Object object2;
        Object object3;
        block4: {
            Throwable throwable2;
            block3: {
                object3 = null;
                try {
                    object2 = Result.Companion;
                    object2 = d.a;
                    object = ((d)object2).b((String)object);
                    object = object != null && (object = ((JsonObject)object).get((String)(object2 = "hiSspId"))) != null ? ((JsonElement)object).getAsString() : null;
                }
                catch (Throwable throwable2) {
                    break block3;
                }
                object = Result.constructor-impl(object);
                break block4;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 == null) {
            object3 = object;
        }
        return (String)object3;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Integer j(String object) {
        Object object2;
        Object object3;
        block6: {
            Throwable throwable2;
            block5: {
                block4: {
                    block3: {
                        object3 = null;
                        try {
                            object2 = Result.Companion;
                            object2 = d.a;
                            object = ((d)object2).b((String)object);
                            if (object == null || (object = ((JsonObject)object).get((String)(object2 = "interstitialCd"))) == null) break block3;
                            int n8 = ((JsonElement)object).getAsInt();
                            object = n8;
                            break block4;
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    boolean bl = false;
                    object = null;
                }
                object = Result.constructor-impl(object);
                break block6;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 == null) {
            object3 = object;
        }
        return (Integer)object3;
    }

    public final int k(String object) {
        Intrinsics.h(object, "sceneId");
        Object object2 = d.a;
        object = ((d)object2).b((String)object);
        int n8 = object != null && (object = ((JsonObject)object).get((String)(object2 = "interval"))) != null ? ((JsonElement)object).getAsInt() : 10;
        return n8;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean l(String object) {
        Object object2;
        block4: {
            Throwable throwable2;
            block3: {
                boolean bl;
                object2 = "sceneId";
                Intrinsics.h(object, (String)object2);
                try {
                    object2 = Result.Companion;
                    object2 = d.a;
                    object = ((d)object2).b((String)object);
                    bl = object != null && (object = ((JsonObject)object).get((String)(object2 = "isShowMemberEntrance"))) != null ? ((JsonElement)object).getAsBoolean() : true;
                }
                catch (Throwable throwable2) {
                    break block3;
                }
                object = bl;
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
        object = Boolean.TRUE;
        return (Boolean)object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final int m(String object) {
        int n8;
        Object object2;
        block6: {
            Throwable throwable2;
            block5: {
                block4: {
                    block3: {
                        try {
                            object2 = Result.Companion;
                            object2 = d.a;
                            object = ((d)object2).b((String)object);
                            if (object == null || (object = ((JsonObject)object).get((String)(object2 = "nativeCacheUpperLimit"))) == null) break block3;
                            n8 = ((JsonElement)object).getAsInt();
                            break block4;
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    object = b.a;
                    n8 = ((b)object).e();
                }
                object = n8;
                object = Result.constructor-impl(object);
                break block6;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 == null) {
            return ((Number)object).intValue();
        }
        n8 = b.a.e();
        object = n8;
        return ((Number)object).intValue();
    }

    public final int n(String object) {
        Object object2 = d.a;
        int n8 = (object = ((d)object2).b((String)object)) != null && (object = ((JsonObject)object).get((String)(object2 = "refreshTime"))) != null ? ((JsonElement)object).getAsInt() : 30;
        return n8;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final int o(String object, int n8) {
        Object object2;
        block4: {
            Throwable throwable2;
            block3: {
                int n9;
                object2 = "sceneId";
                Intrinsics.h(object, (String)object2);
                try {
                    object2 = Result.Companion;
                    object2 = d.a;
                    object = ((d)object2).b((String)object);
                    n9 = object != null && (object = ((JsonObject)object).get((String)(object2 = "x"))) != null ? ((JsonElement)object).getAsInt() : n8;
                }
                catch (Throwable throwable2) {
                    break block3;
                }
                object = n9;
                object = Result.constructor-impl(object);
                break block4;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 == null) {
            return ((Number)object).intValue();
        }
        object = n8;
        return ((Number)object).intValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final int q(String object, int n8) {
        Object object2;
        block4: {
            Throwable throwable2;
            block3: {
                int n9;
                object2 = "sceneId";
                Intrinsics.h(object, (String)object2);
                try {
                    object2 = Result.Companion;
                    object2 = d.a;
                    object = ((d)object2).b((String)object);
                    n9 = object != null && (object = ((JsonObject)object).get((String)(object2 = "y"))) != null ? ((JsonElement)object).getAsInt() : n8;
                }
                catch (Throwable throwable2) {
                    break block3;
                }
                object = n9;
                object = Result.constructor-impl(object);
                break block4;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 == null) {
            return ((Number)object).intValue();
        }
        object = n8;
        return ((Number)object).intValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final int s(String object) {
        Object object2;
        int n8;
        block4: {
            Throwable throwable2;
            block3: {
                int n9;
                String string2 = "sceneId";
                Intrinsics.h(object, string2);
                n8 = 5;
                try {
                    object2 = Result.Companion;
                    object2 = d.a;
                    object = ((d)object2).b((String)object);
                    n9 = object != null && (object = ((JsonObject)object).get((String)(object2 = "countDown"))) != null ? ((JsonElement)object).getAsInt() : n8;
                }
                catch (Throwable throwable2) {
                    break block3;
                }
                object = n9;
                object = Result.constructor-impl(object);
                break block4;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 == null) {
            return ((Number)object).intValue();
        }
        object = n8;
        return ((Number)object).intValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final int t(String object) {
        Object object2;
        int n8;
        block4: {
            Throwable throwable2;
            block3: {
                int n9;
                String string2 = "sceneId";
                Intrinsics.h(object, string2);
                n8 = 5;
                try {
                    object2 = Result.Companion;
                    object2 = d.a;
                    object = ((d)object2).b((String)object);
                    n9 = object != null && (object = ((JsonObject)object).get((String)(object2 = "timeOut"))) != null ? ((JsonElement)object).getAsInt() : n8;
                }
                catch (Throwable throwable2) {
                    break block3;
                }
                object = n9;
                object = Result.constructor-impl(object);
                break block4;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 == null) {
            return ((Number)object).intValue();
        }
        object = n8;
        return ((Number)object).intValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Integer u(String object) {
        Object object2;
        Object object3;
        block6: {
            Throwable throwable2;
            block5: {
                block4: {
                    block3: {
                        object3 = null;
                        try {
                            object2 = Result.Companion;
                            object2 = d.a;
                            object = ((d)object2).b((String)object);
                            if (object == null || (object = ((JsonObject)object).get((String)(object2 = "videoCd"))) == null) break block3;
                            int n8 = ((JsonElement)object).getAsInt();
                            object = n8;
                            break block4;
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    boolean bl = false;
                    object = null;
                }
                object = Result.constructor-impl(object);
                break block6;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 == null) {
            object3 = object;
        }
        return (Integer)object3;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean v(String object) {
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
                            object = ((d)object2).b((String)object);
                            if (object == null || (object = ((JsonObject)object).get((String)(object2 = "isSwipeToClick"))) == null) break block3;
                            bl = ((JsonElement)object).getAsBoolean();
                            break block4;
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    bl = false;
                    object = null;
                }
                object = bl;
                object = Result.constructor-impl(object);
                break block6;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 == null) {
            return (Boolean)object;
        }
        object = Boolean.FALSE;
        return (Boolean)object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean w(String object) {
        Object object2;
        block4: {
            Throwable throwable2;
            block3: {
                boolean bl;
                try {
                    object2 = Result.Companion;
                    object2 = d.a;
                    object = ((d)object2).b((String)object);
                    bl = object != null && (object = ((JsonObject)object).get((String)(object2 = "isVipSkipAd"))) != null ? ((JsonElement)object).getAsBoolean() : true;
                }
                catch (Throwable throwable2) {
                    break block3;
                }
                object = bl;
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
        object = Boolean.TRUE;
        return (Boolean)object;
    }
}

