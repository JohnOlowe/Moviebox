/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup.pref.consume;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.h;
import com.transsion.startup.pref.consume.AppStartDotState;
import com.transsion.startup.pref.consume.AppStartReport$report$1;
import com.transsnet.downloader.util.DownloadSDCardUtil;
import ih.b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import my.f;

public final class AppStartReport {
    public static final AppStartReport a;
    private static boolean b;
    private static boolean c;
    private static final Map d;
    private static final List e;

    static {
        Cloneable cloneable = new Cloneable();
        a = cloneable;
        d = cloneable = new Cloneable();
        cloneable = new Cloneable();
        e = cloneable;
    }

    private AppStartReport() {
    }

    public static /* synthetic */ long a(long l8, String string2) {
        return AppStartReport.h(l8, string2);
    }

    public static final /* synthetic */ Map b(AppStartReport appStartReport) {
        return appStartReport.g();
    }

    public static final /* synthetic */ Map c() {
        return d;
    }

    public static final /* synthetic */ List d() {
        return e;
    }

    public static final /* synthetic */ void e(boolean bl) {
        b = bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Map g() {
        block28: {
            block27: {
                block29: {
                    var1_1 = "trending_render";
                    var2_4 = "trending_create";
                    var3_5 = "ad_rendering";
                    var4_6 = "ad_end";
                    var5_7 = "ad_loading";
                    var6_8 = "splash_resume";
                    var7_9 = "splash_start";
                    var8_10 = "app_start";
                    var9_11 = "trending_end";
                    var10_12 = "main_create";
                    var11_13 = "app_end";
                    var12_14 = Result.Companion;
                    var12_14 = new HashMap<String, String>();
                    var13_15 = AppStartReport.d;
                    var14_16 = var13_15.get(var8_10);
                    var14_16 = (AppStartDotState)var14_16;
                    var15_17 = var13_15.get(var11_13);
                    var15_17 = (AppStartDotState)var15_17;
                    var16_18 = var13_15.get(var10_12);
                    var16_18 = (AppStartDotState)var16_18;
                    var13_15 = var13_15.get(var9_11);
                    var13_15 = (AppStartDotState)var13_15;
                    var17_19 = "cold";
                    var18_20 = 0L;
                    if (var16_18 != null) {
                        var20_21 = var16_18.getTimestamp();
                        var22_22 = var15_17 != null ? var15_17.getTimestamp() : var16_18.getTimestamp();
                        var20_21 -= var22_22;
                    } else {
                        var20_21 = var18_20;
                    }
                    var22_22 = var15_17 != null ? var15_17.getTimestamp() : var18_20;
                    var24_23 = var22_22 == var18_20 ? 0 : (var22_22 < var18_20 ? -1 : 1);
                    var25_24 = "warm";
                    var15_17 = var24_23 > 0 && (var24_23 = (cfr_temp_0 = var20_21 - (var26_25 = 10000L)) == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1)) <= 0 && (var24_23 = var20_21 == var18_20 ? 0 : (var20_21 < var18_20 ? -1 : 1)) > 0 ? var17_19 : var25_24;
                    var28_26 = Intrinsics.c(var15_17, var25_24);
                    var17_19 = var9_11;
                    var9_11 = "0";
                    var29_27 = var1_1;
                    var1_1 = "act_app_gap";
                    if (!var28_26) break block29;
                    if (var13_15 != null) {
                        var20_21 = var13_15.getTimestamp();
                        var30_28 = var16_18 != null ? var16_18.getTimestamp() : var13_15.getTimestamp();
                        var20_21 -= var30_28;
                    } else {
                        var20_21 = var18_20;
                    }
                    var12_14.put((String)var1_1, var9_11);
                    ** GOTO lbl64
                }
                if (var13_15 != null) {
                    var30_28 = var13_15.getTimestamp();
                    var32_29 = var14_16 != null ? var14_16.getTimestamp() : var13_15.getTimestamp();
                    var30_28 -= var32_29;
                    break block27;
                }
                var30_28 = var18_20;
            }
            try {
                var25_24 = String.valueOf(var20_21);
                var12_14.put((String)var1_1, (String)var25_24);
                var20_21 = var30_28;
lbl64:
                // 2 sources

                var34_30 = var20_21 == var18_20 ? 0 : (var20_21 < var18_20 ? -1 : 1);
                if (var34_30 <= 0) {
                    return null;
                }
                var1_1 = "total_time";
                var25_24 = String.valueOf(var20_21);
                var12_14.put((String)var1_1, (String)var25_24);
                var1_1 = "type";
                var25_24 = h.a;
                var25_24 = var25_24.e();
                var12_14.put((String)var1_1, (String)var25_24);
                var1_1 = "model";
                var12_14.put((String)var1_1, (String)var15_17);
                var1_1 = ih.b.a;
                var25_24 = Utils.a();
                var13_15 = "getApp(...)";
                Intrinsics.g(var25_24, (String)var13_15);
                var1_1 = var1_1.k((Context)var25_24);
                var25_24 = "mem_size";
                var13_15 = var2_4;
                var15_17 = var3_5;
                var35_31 = var1_1.totalMem;
                var2_4 = String.valueOf(var35_31);
                var12_14.put((String)var25_24, (String)var2_4);
                var2_4 = "low_memory";
                var34_30 = (long)var1_1.lowMemory;
                var1_1 = String.valueOf((boolean)var34_30);
                var12_14.put((String)var2_4, (String)var1_1);
                var1_1 = DownloadSDCardUtil.a;
                var1_1 = var1_1.b();
                var1_1 = (Iterable)var1_1;
                var1_1 = var1_1.iterator();
                var35_31 = var18_20;
                while (var28_26 = var1_1.hasNext()) {
                    var25_24 = var1_1.next();
                    var25_24 = (f)var25_24;
                    var20_21 = var25_24.a();
                    var35_31 += var20_21;
                }
                var1_1 = "available";
                var2_4 = String.valueOf(var35_31);
                var12_14.put((String)var1_1, (String)var2_4);
                var1_1 = "cpu_size";
                var2_4 = Runtime.getRuntime();
                var37_32 = var2_4.availableProcessors();
                var2_4 = String.valueOf(var37_32);
                var12_14.put((String)var1_1, (String)var2_4);
                var34_30 = (long)AppStartReport.c;
                if (var34_30 != false) {
                    var2_4 = "first_open";
                    var1_1 = String.valueOf((boolean)var34_30);
                    var12_14.put((String)var2_4, (String)var1_1);
                }
                if (var14_16 != null) {
                    var18_20 = var14_16.getTimestamp();
                }
                var38_33 = var18_20;
                var3_5 = new Iterator<T>(var18_20);
                var12_14.put((String)var8_10, var9_11);
                var8_10 = var3_5.invoke(var11_13);
                var8_10 = (Number)var8_10;
                var40_34 = var8_10.longValue() - var18_20;
            }
            catch (Throwable var1_2) {}
            var8_10 = String.valueOf(var40_34);
            var12_14.put(var11_13, (String)var8_10);
            var8_10 = var3_5.invoke(var7_9);
            var8_10 = (Number)var8_10;
            var40_34 = var8_10.longValue() - var18_20;
            var8_10 = String.valueOf(var40_34);
            var12_14.put((String)var7_9, (String)var8_10);
            var7_9 = var3_5.invoke(var6_8);
            var7_9 = (Number)var7_9;
            var42_35 = var7_9.longValue() - var18_20;
            var7_9 = String.valueOf(var42_35);
            var12_14.put((String)var6_8, (String)var7_9);
            var6_8 = var3_5.invoke(var5_7);
            var6_8 = (Number)var6_8;
            var44_36 = var6_8.longValue() - var18_20;
            var6_8 = String.valueOf(var44_36);
            var12_14.put((String)var5_7, (String)var6_8);
            var5_7 = var3_5.invoke(var4_6);
            var5_7 = (Number)var5_7;
            var46_37 = var5_7.longValue() - var18_20;
            var5_7 = String.valueOf(var46_37);
            var12_14.put((String)var4_6, (String)var5_7);
            var4_6 = var15_17;
            var5_7 = var3_5.invoke(var15_17);
            var5_7 = (Number)var5_7;
            var46_37 = var5_7.longValue() - var18_20;
            var5_7 = String.valueOf(var46_37);
            var12_14.put((String)var15_17, (String)var5_7);
            var4_6 = var3_5.invoke(var10_12);
            var4_6 = (Number)var4_6;
            var48_38 = var4_6.longValue() - var18_20;
            var4_6 = String.valueOf(var48_38);
            var12_14.put(var10_12, (String)var4_6);
            var4_6 = var3_5.invoke(var13_15);
            var4_6 = (Number)var4_6;
            var48_38 = var4_6.longValue() - var18_20;
            var4_6 = String.valueOf(var48_38);
            var12_14.put((String)var13_15, (String)var4_6);
            var4_6 = var29_27;
            var5_7 = var3_5.invoke(var29_27);
            var5_7 = (Number)var5_7;
            var46_37 = var5_7.longValue() - var18_20;
            var5_7 = String.valueOf(var46_37);
            var12_14.put(var29_27, (String)var5_7);
            var4_6 = var17_19;
            var3_5 = var3_5.invoke(var17_19);
            var3_5 = (Number)var3_5;
            var46_37 = var3_5.longValue() - var18_20;
            var3_5 = String.valueOf(var46_37);
            var12_14.put(var17_19, (String)var3_5);
            var3_5 = AppStartReport.e;
            var3_5 = (Iterable)var3_5;
            var3_5 = var3_5.iterator();
            break block28;
            var2_4 = Result.Companion;
            var1_3 = Result.exceptionOrNull-impl(Result.constructor-impl(ResultKt.a(var1_2)));
            if (var1_3 != null) {
                AppStartReport.a.i("error error error --- failed to obtain device information");
                return null;
            }
            var1_3 = new KotlinNothingValueException();
            throw var1_3;
        }
        while (var50_39 = var3_5.hasNext()) {
            var4_6 = var3_5.next();
            var4_6 = (Pair)var4_6;
            var5_7 = var4_6.component1();
            var5_7 = (String)var5_7;
            var4_6 = var4_6.component2();
            var4_6 = (Number)var4_6;
            var44_36 = var4_6.longValue();
            var4_6 = new StringBuilder();
            var8_10 = "trace_";
            var4_6.append((String)var8_10);
            var4_6.append((String)var5_7);
            var4_6 = var4_6.toString();
            {
                var5_7 = String.valueOf(var44_36 -= var38_33);
                var12_14.put((String)var4_6, (String)var5_7);
            }
        }
        return var12_14;
    }

    private static final long h(long l8, String object) {
        Intrinsics.h(object, "dot");
        Map map2 = d;
        object = (AppStartDotState)map2.get(object);
        if (object != null) {
            l8 = ((AppStartDotState)object).getTimestamp();
        }
        return l8;
    }

    private final void i(String string2) {
        Log.w("zxb_log_dot", string2);
    }

    public final void f(AppStartDotState object) {
        String string2;
        boolean bl;
        Object object2 = "dot";
        Intrinsics.h(object, (String)object2);
        boolean bl2 = b;
        if (!bl2 && !(bl = (object2 = d).containsKey(string2 = ((AppStartDotState)object).getState()))) {
            string2 = ((AppStartDotState)object).getState();
            object2.put(string2, object);
            object2 = ((AppStartDotState)object).getState();
            string2 = "main_create";
            bl2 = Intrinsics.c(object2, string2);
            if (bl2) {
                object = com.transsion.baselib.report.launch.b.a;
                object2 = ((com.transsion.baselib.report.launch.b)object).b();
                bl = true;
                String string3 = "first_open";
                c = ((MMKV)object2).getBoolean(string3, bl);
                object = ((com.transsion.baselib.report.launch.b)object).b();
                bl2 = false;
                object2 = null;
                ((MMKV)object).putBoolean(string3, false);
            } else {
                boolean bl3 = Intrinsics.c(object = ((AppStartDotState)object).getState(), object2 = "trending_end");
                if (bl3) {
                    this.j();
                }
            }
        }
    }

    public final void j() {
        boolean bl = b;
        if (bl) {
            return;
        }
        n0 n02 = o0.a(y0.b());
        AppStartReport$report$1 appStartReport$report$1 = new AppStartReport$report$1(null);
        i.d(n02, null, null, appStartReport$report$1, 3, null);
    }

    public final void k() {
        b = false;
    }

    public final void l(String object) {
        Object object2 = "name";
        Intrinsics.h(object, (String)object2);
        boolean bl = b;
        if (!bl) {
            object2 = e;
            long l8 = SystemClock.elapsedRealtime();
            Long l9 = l8;
            object = TuplesKt.a(object, l9);
            object2.add(object);
        }
    }
}

