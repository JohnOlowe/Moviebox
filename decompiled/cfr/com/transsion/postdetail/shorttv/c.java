/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv;

import ak.k;
import ak.t;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.therouter.router.RouteItem;
import com.transsion.baselib.report.l;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.postdetail.shorttv.b;
import com.transsion.postdetail.shorttv.c$a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ls.a;
import ox.e;
import ox.e$b;

public final class c {
    public static final c$a a;
    private static final Lazy b;

    static {
        Object object = new c$a(null);
        a = object;
        object = new b();
        b = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ c a() {
        return c.c();
    }

    public static final /* synthetic */ Lazy b() {
        return b;
    }

    private static final c c() {
        c c9 = new c();
        return c9;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void d(RouteItem var1_1, bg.b var2_2) {
        block23: {
            block19: {
                block22: {
                    block17: {
                        block18: {
                            block21: {
                                block20: {
                                    block16: {
                                        var3_3 = "is_music_liked_fragment";
                                        Intrinsics.h(var1_1, "postcard");
                                        Intrinsics.h(var2_2, "callback");
                                        var4_6 = ((Iterable)l.a.m()).iterator();
                                        do {
                                            var5_7 = var4_6.hasNext();
                                            var6_8 = 0;
                                            var7_9 /* !! */  = null;
                                            var8_10 = 2;
                                            if (!var5_7) break block16;
                                            var9_11 = var4_6.next();
                                            var10_12 /* !! */  = var9_11;
                                            var10_12 /* !! */  = ((Activity)var9_11).getLocalClassName();
                                            Intrinsics.g(var10_12 /* !! */ , "getLocalClassName(...)");
                                        } while (!(var12_14 = StringsKt.c0(var10_12 /* !! */ , var11_13 = "MainActivity", false, var8_10, null)));
                                        break block20;
                                    }
                                    var5_7 = false;
                                    var9_11 = null;
                                }
                                var9_11 = (Activity)var9_11;
                                if (var9_11 == null) {
                                    var4_6 = l.a;
                                    var9_11 = var4_6.o();
                                }
                                var4_6 = var1_1.getPath();
                                var13_15 = Intrinsics.c(var4_6, "/movie/detail");
                                var10_12 /* !! */  = "/playvideo/music_detail";
                                var11_13 = "subject_type";
                                if (!var13_15) break block21;
                                var4_6 = var1_1.getExtras();
                                var14_16 = "ts_enter";
                                var15_17 = SystemClock.elapsedRealtime();
                                var4_6.putLong((String)var14_16, var15_17);
                                var14_16 = SubjectType.MOVIE;
                                var17_18 = var14_16.getValue();
                                var18_19 = var4_6.getInt(var11_13, var17_18);
                                var14_16 = "without_intercept";
                                var17_18 = (int)var4_6.getBoolean((String)var14_16, false);
                                var19_20 = e.a;
                                var19_20 = var19_20.b();
                                var20_21 = 1;
                                e$b.a((e)var19_20, false, var20_21, null);
                                if (var17_18 == 0 && var18_19 == (var6_8 = (var7_9 /* !! */  = SubjectType.SHORT_TV).getValue())) {
                                    if (var9_11 != null && !(var21_22 = var9_11.isDestroyed()) && !(var21_22 = var9_11.isFinishing())) {
                                        var3_3 = ls.a.a;
                                        var3_3 = var3_3.b();
                                        var3_3 = TheRouter.c((String)var3_3);
                                        var4_6 = var1_1.getExtras();
                                        var3_3 = k.b((Navigator)var3_3, (Bundle)var4_6);
                                        Navigator.x((Navigator)var3_3, (Context)var9_11, null, var8_10, null);
                                    }
                                    xj.b.a(var2_2);
                                    return;
                                }
                                var7_9 /* !! */  = SubjectType.MUSIC;
                                var6_8 = var7_9 /* !! */ .getValue();
                                if (var18_19 != var6_8) ** GOTO lbl82
                                {
                                    catch (Exception v0) {
                                        var2_2.a(var1_1);
                                        return;
                                    }
                                }
                                try {
                                    var7_9 /* !! */  = Result.Companion;
                                    var13_15 = var4_6.getBoolean((String)var3_3);
                                    var7_9 /* !! */  = var1_1.getExtras();
                                    var7_9 /* !! */ .putBoolean((String)var3_3, var13_15);
                                    var3_3 = Unit.a;
                                    Result.constructor-impl(var3_3);
                                    ** GOTO lbl75
                                }
                                catch (Throwable var3_4) {
                                    var4_6 = Result.Companion;
                                    var3_3 = ResultKt.a(var3_4);
                                    Result.constructor-impl(var3_3);
lbl75:
                                    // 2 sources

                                    if (var9_11 != null && !(var21_23 = var9_11.isDestroyed()) && !(var21_23 = var9_11.isFinishing())) {
                                        var3_3 = TheRouter.c(var10_12 /* !! */ );
                                        var4_6 = var1_1.getExtras();
                                        var3_3 = k.b((Navigator)var3_3, (Bundle)var4_6);
                                        Navigator.x((Navigator)var3_3, (Context)var9_11, null, var8_10, null);
                                    }
                                    xj.b.a(var2_2);
                                    return;
lbl82:
                                    // 1 sources

                                    var3_3 = t.a;
                                    var21_24 = var3_3.b();
                                    if (!var21_24) {
                                        var2_2.a(var1_1);
                                        return;
                                    }
                                    if (var9_11 != null && !(var21_24 = var9_11.isDestroyed()) && !(var21_24 = var9_11.isFinishing())) {
                                        var3_3 = "/playvideo/detail";
                                        var3_3 = TheRouter.c((String)var3_3);
                                        var4_6 = var1_1.getExtras();
                                        var3_3 = k.b((Navigator)var3_3, (Bundle)var4_6);
                                        Navigator.x((Navigator)var3_3, (Context)var9_11, null, var8_10, null);
                                    }
                                    xj.b.a(var2_2);
                                    return;
                                }
                            }
                            var3_3 = var1_1.getPath();
                            var21_25 = Intrinsics.c(var3_3, var4_6 = "/video/detail");
                            if (var21_25 == 0) {
                                var2_2.a(var1_1);
                                return;
                            }
                            try {
                                var3_3 = Result.Companion;
                                var3_3 = var1_1.getExtras();
                                var4_6 = SubjectType.MOVIE;
                                var13_15 = var4_6.getValue();
                                var21_25 = var3_3.getInt(var11_13, (int)var13_15);
                                var4_6 = SubjectType.MUSIC;
                                var13_15 = var4_6.getValue();
                                if (var21_25 != var13_15) break block17;
                                if (var9_11 == null || (var21_25 = (int)var9_11.isDestroyed()) != 0 || (var21_25 = (int)var9_11.isFinishing()) != 0) break block18;
                                var3_3 = TheRouter.c(var10_12 /* !! */ );
                                var4_6 = var1_1.getExtras();
                                var3_3 = k.b((Navigator)var3_3, (Bundle)var4_6);
                                Navigator.x((Navigator)var3_3, (Context)var9_11, null, var8_10, null);
                            }
                            catch (Throwable var3_5) {
                                break block19;
                            }
                        }
                        xj.b.a(var2_2);
                        break block22;
                    }
                    var2_2.a(var1_1);
                }
                var3_3 = Unit.a;
                var3_3 = Result.constructor-impl(var3_3);
                break block23;
            }
            var4_6 = Result.Companion;
            var3_3 = Result.constructor-impl(ResultKt.a(var3_5));
        }
        var3_3 = Result.exceptionOrNull-impl(var3_3);
        if (var3_3 == null) {
            return;
        }
        var2_2.a(var1_1);
    }
}

