/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.report.launch;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.transsion.athena.attribution.SpUtils;
import com.transsion.baselib.helper.ReferrerBean;
import com.transsion.baselib.report.launch.RoomInstallReferrer$a;
import com.transsion.baselib.report.launch.RoomInstallReferrer$b;
import com.transsion.baselib.report.launch.RoomInstallReferrer$checkSnowballInstallReferrer$3;
import com.transsion.baselib.report.launch.RoomInstallReferrer$fetchInstallReferrer$1;
import com.transsion.baselib.report.launch.RoomInstallReferrer$fetchInstallReferrerErr$1;
import com.transsion.baselib.report.launch.RoomInstallReferrer$waitForPsReferrerResult$1;
import com.transsion.baselib.report.launch.b;
import com.transsion.baselib.report.launch.c;
import com.transsion.ga.AthenaAnalytics;
import g5.a;
import g5.a$b;
import g5.d;
import java.util.HashMap;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u0;
import kotlinx.coroutines.y0;
import lg.a$a;
import yg.b$a;

public final class RoomInstallReferrer {
    public static final RoomInstallReferrer a;
    private static a b;
    private static RoomInstallReferrer$a c;

    static {
        RoomInstallReferrer roomInstallReferrer;
        a = roomInstallReferrer = new RoomInstallReferrer();
    }

    private RoomInstallReferrer() {
    }

    public static final /* synthetic */ void a(RoomInstallReferrer roomInstallReferrer, Application application, d d9) {
        roomInstallReferrer.g(application, d9);
    }

    public static final /* synthetic */ void b(RoomInstallReferrer roomInstallReferrer, Application application, String string2) {
        roomInstallReferrer.h(application, string2);
    }

    public static final /* synthetic */ a c() {
        return b;
    }

    public static final /* synthetic */ Object d(RoomInstallReferrer roomInstallReferrer, Continuation continuation) {
        return roomInstallReferrer.k(continuation);
    }

    private final void g(Application application, d d9) {
        String string2 = d9.d();
        a$a a$a = lg.a.a;
        Object object = new StringBuilder();
        ((StringBuilder)object).append("fetchInstallReferrer referrerUrl: ");
        ((StringBuilder)object).append(string2);
        String string3 = ((StringBuilder)object).toString();
        a$a.f(a$a, "RoomInstallReferrer", string3, false, 4, null);
        object = o0.a(y0.b());
        RoomInstallReferrer$fetchInstallReferrer$1 roomInstallReferrer$fetchInstallReferrer$1 = new RoomInstallReferrer$fetchInstallReferrer$1(application, string2, d9, null);
        i.d((n0)object, null, null, roomInstallReferrer$fetchInstallReferrer$1, 3, null);
    }

    private final void h(Application application, String string2) {
        Object object = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("fetchInstallReferrerErr msg: ");
        stringBuilder.append(string2);
        String string3 = stringBuilder.toString();
        a$a.f((a$a)object, "RoomInstallReferrer", string3, false, 4, null);
        object = o0.a(y0.b());
        RoomInstallReferrer$fetchInstallReferrerErr$1 roomInstallReferrer$fetchInstallReferrerErr$1 = new RoomInstallReferrer$fetchInstallReferrerErr$1(application, null);
        i.d((n0)object, null, null, roomInstallReferrer$fetchInstallReferrerErr$1, 3, null);
    }

    private final void j(c c9) {
        throw null;
    }

    /*
     * Unable to fully structure code
     */
    private final Object k(Continuation var1_1) {
        var2_4 = var1_1 instanceof RoomInstallReferrer$waitForPsReferrerResult$1;
        if (!var2_4) ** GOTO lbl-1000
        var3_5 = var1_1;
        var3_5 = (RoomInstallReferrer$waitForPsReferrerResult$1)var1_1;
        var4_6 = var3_5.label;
        var5_7 = -1 << -1;
        var6_8 = var4_6 & var5_7;
        if (var6_8 != 0) {
            var3_5.label = var4_6 -= var5_7;
        } else lbl-1000:
        // 2 sources

        {
            var3_5 = new RoomInstallReferrer$waitForPsReferrerResult$1(this, (Continuation)var1_1);
        }
        var1_1 = var3_5.result;
        var7_9 = IntrinsicsKt.f();
        var5_7 = var3_5.label;
        var6_8 = 0;
        var8_10 = 1;
        if (var5_7 == 0) ** GOTO lbl24
        if (var5_7 == var8_10) {
            var9_11 = var3_5.J$0;
            ResultKt.b(var1_1);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl24:
            // 1 sources

            ResultKt.b(var1_1);
            var9_11 = System.currentTimeMillis();
            var1_1 = com.transsion.baselib.report.launch.b.a.b();
            var11_12 = "k_install_referrer";
            var1_1 = var1_1.getString(var11_12, null);
            if (var1_1 != null && (var12_13 = var1_1.length()) != 0) {
                return Unit.a;
            }
        }
        do {
            block17: {
                block16: {
                    block15: {
                        var1_1 = SpUtils.getInstance(Utils.a()).getString("key_referrer_palm_store");
                        var11_12 = "SnowballReferrer";
                        if (var1_1 == null || (var13_14 = var1_1.length()) == 0) break block15;
                        var3_5 = lg.a.a;
                        var7_9 = new StringBuilder();
                        var14_17 = "get referrer: ";
                        var7_9.append(var14_17);
                        var7_9.append((String)var1_1);
                        var7_9 = var7_9.toString();
                        var3_5.c(var11_12, (String)var7_9, (boolean)var8_10);
                        var3_5 = Result.Companion;
                        var3_5 = c.class;
                        var1_1 = o.d((String)var1_1, (Class)var3_5);
                        android.support.v4.media.session.c.a(var1_1);
                        Intrinsics.e(null);
                        this.j(null);
                        var1_1 = Unit.a;
                        try {
                            Result.constructor-impl(var1_1);
                        }
                        catch (Throwable var1_2) {
                            var3_5 = Result.Companion;
                            var1_3 = ResultKt.a(var1_2);
                            Result.constructor-impl(var1_3);
                        }
                        break block16;
                    }
                    var15_15 = System.currentTimeMillis() - var9_11;
                    cfr_temp_0 = var15_15 - (var17_16 = 10000L);
                    var12_13 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                    if (var12_13 <= 0) break block17;
                    var1_1 = lg.a.a;
                    var3_5 = "wait referrer timeout";
                    var1_1.x(var11_12, (String)var3_5, (boolean)var8_10);
                }
                return Unit.a;
            }
            var3_5.J$0 = var9_11;
            var3_5.label = var8_10;
        } while ((var1_1 = u0.a(var15_15 = 500L, (Continuation)var3_5)) != var7_9);
        return var7_9;
    }

    public final void e(Application object, RoomInstallReferrer$a object2) {
        int n8;
        Intrinsics.h(object, "context");
        Intrinsics.h(object2, "lis");
        Object object3 = com.transsion.baselib.report.launch.b.a.b();
        String string2 = "k_install_referrer";
        Object object4 = null;
        object3 = ((MMKV)object3).getString(string2, null);
        if (object3 != null && (n8 = object3.length()) != 0) {
            a$a a$a = lg.a.a;
            object = new StringBuilder();
            object2 = "localReferrerUrl:";
            ((StringBuilder)object).append((String)object2);
            ((StringBuilder)object).append((String)object3);
            String string3 = ((StringBuilder)object).toString();
            int n9 = 4;
            String string4 = "RoomInstallReferrer";
            a$a.f(a$a, string4, string3, false, n9, null);
        } else {
            block11: {
                block10: {
                    c = object2;
                    object2 = g5.a.c((Context)object);
                    object2 = ((a$b)object2).a();
                    b = object2;
                    if (object2 != null) break block10;
                    object2 = "referrerClient";
                    Intrinsics.z((String)object2);
                    break block11;
                }
                object4 = object2;
            }
            object2 = new RoomInstallReferrer$b((Application)object);
            try {
                ((a)object4).d((g5.c)object2);
            }
            catch (Exception exception) {
                object2 = "unknown err";
                this.h((Application)object, (String)object2);
            }
        }
    }

    public final Object f(n0 n02, Continuation object) {
        object = Result.Companion;
        int n8 = 2570;
        AthenaAnalytics.Y(n8);
        object = Unit.a;
        try {
            Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            Object object2 = ResultKt.a(throwable);
            Result.constructor-impl(object2);
        }
        RoomInstallReferrer$checkSnowballInstallReferrer$3 roomInstallReferrer$checkSnowballInstallReferrer$3 = new RoomInstallReferrer$checkSnowballInstallReferrer$3(null);
        i.d(n02, null, null, roomInstallReferrer$checkSnowballInstallReferrer$3, 3, null);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void i(Application object, String string2, d d9) {
        Exception exception2;
        HashMap<Object, Object> hashMap;
        block11: {
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            block12: {
                block9: {
                    block10: {
                        Intrinsics.h(object, "context");
                        hashMap = "referrer";
                        Intrinsics.h(string2, (String)((Object)hashMap));
                        try {
                            hashMap = com.transsion.baselib.report.launch.b.a;
                            hashMap = ((b)((Object)hashMap)).b();
                            object5 = "k_install_referrer";
                            ((MMKV)((Object)hashMap)).putString((String)object5, string2);
                            hashMap = new HashMap<Object, Object>();
                            object5 = ((Context)object).getPackageManager();
                            object4 = ((Context)object).getPackageName();
                            object3 = null;
                            object5 = ((PackageManager)object5).getPackageInfo((String)object4, 0);
                            object4 = com.transsion.baselib.helper.b.a;
                            object4 = ((com.transsion.baselib.helper.b)object4).d(string2);
                            object3 = ((ReferrerBean)object4).getUtmSource();
                            if (object3 == null) break block9;
                            int n8 = object3.length();
                            if (n8 != 0) break block10;
                            object3 = yg.b.a;
                            object3 = ((b$a)object3).e((Context)object);
                        }
                        catch (Exception exception2) {
                            Exception exception3 = exception2;
                            break block11;
                        }
                    }
                    if (object3 != null) break block12;
                }
                object3 = ((ReferrerBean)object4).getUtmSource();
            }
            if (object3 != null) {
                object2 = bh.a.a;
                ((bh.a$a)object2).e((String)object3);
            }
            if ((object3 = ((ReferrerBean)object4).getUtmCampaign()) != null) {
                object2 = bh.a.a;
                ((bh.a$a)object2).g((String)object3);
            }
            object3 = bh.a.a;
            object2 = UUID.randomUUID();
            object2 = ((UUID)object2).toString();
            String string3 = "toString(...)";
            Intrinsics.g(object2, string3);
            ((bh.a$a)object3).f((String)object2);
            object3 = "install_time";
            long l8 = ((PackageInfo)object5).lastUpdateTime;
            object2 = String.valueOf(l8);
            hashMap.put(object3, object2);
            object3 = "install_version";
            object5 = ((PackageInfo)object5).versionName;
            hashMap.put(object3, object5);
            object5 = "install_referrer";
            hashMap.put(object5, string2);
            string2 = "install_store";
            object5 = yg.b.a;
            object = ((b$a)object5).e((Context)object);
            hashMap.put(string2, object);
            if (d9 != null) {
                object = "referrer_click_timestamp_seconds";
                long l9 = d9.f();
                string2 = String.valueOf(l9);
                hashMap.put(object, string2);
                object = "install_begin_timestamp_seconds";
                l9 = d9.b();
                string2 = String.valueOf(l9);
                hashMap.put(object, string2);
                object = "google_play_instant";
                boolean bl = d9.a();
                string2 = String.valueOf(bl);
                hashMap.put(object, string2);
                object = "referrer_click_timestamp_server_seconds";
                l9 = d9.g();
                string2 = String.valueOf(l9);
                hashMap.put(object, string2);
                object = "install_begin_timestamp_server_seconds";
                long l10 = d9.g();
                string2 = String.valueOf(l10);
                hashMap.put(object, string2);
            }
            object = hj.i.a;
            string2 = "app_install";
            ((hj.i)object).t(string2, hashMap);
            object = c;
            if (object != null) {
                object.a((ReferrerBean)object4);
            }
            object = null;
            c = null;
            return;
        }
        hashMap = lg.a.a;
        int n9 = 8;
        String string4 = "RoomInstallReferrer";
        String string5 = "";
        boolean bl = false;
        Object var9_15 = null;
        a$a.e(hashMap, string4, string5, exception2, false, n9, null);
    }
}

