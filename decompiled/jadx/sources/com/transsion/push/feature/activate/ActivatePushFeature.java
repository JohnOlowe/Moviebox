package com.transsion.push.feature.activate;

import android.content.Context;
import android.content.SharedPreferences;
import com.blankj.utilcode.util.c0;
import com.cloud.tmc.integration.net.UrlKt;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.transsion.ad.ps.activate.PSActivateManager;
import com.transsion.ad.ps.activate.PsActivateBean;
import com.transsion.ad.scene.d;
import com.transsion.lib.push.R$string;
import com.transsion.mpush.api.IPushFeature;
import com.transsion.mpush.api.LocalPushMessage;
import ih.b;
import java.util.Calendar;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import org.json.JSONObject;

/* compiled from: source */
public final class ActivatePushFeature implements IPushFeature {

    /* renamed from: d  reason: collision with root package name */
    public static final a f59690d = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private Context f59691a;

    /* renamed from: b  reason: collision with root package name */
    private final n0 f59692b = o0.a(l2.b((t1) null, 1, (Object) null).plus(y0.b()));

    /* renamed from: c  reason: collision with root package name */
    private final ActivateNotificationRenderer f59693c = new ActivateNotificationRenderer();

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(Context context) {
            Intrinsics.h(context, "context");
            long j11 = context.getSharedPreferences("activate_push_prefs", 0).getLong("key_activate_show_time", 0);
            if (j11 == 0 || !c0.f(j11)) {
                return false;
            }
            return true;
        }

        public final void b(Context context) {
            Intrinsics.h(context, "context");
            a.C0299a.f(lg.a.f27369a, "PushRegisterManager", "【激活广告推送】记录展示时间", false, 4, (Object) null);
            SharedPreferences sharedPreferences = context.getSharedPreferences("activate_push_prefs", 0);
            Intrinsics.g(sharedPreferences, "getSharedPreferences(...)");
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putLong("key_activate_show_time", System.currentTimeMillis());
            edit.apply();
        }

        private a() {
        }
    }

    private final boolean b(String str) {
        com.transsion.baseui.util.a aVar = com.transsion.baseui.util.a.f52697a;
        Context context = this.f59691a;
        if (context == null) {
            Intrinsics.z("context");
            context = null;
        }
        return aVar.c(context, str);
    }

    private final boolean c() {
        int i11;
        int i12;
        int i13;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        JsonObject b11 = d.f51562a.b("ActivatePushScene");
        if (b11 == null || (jsonElement2 = b11.get("pushStart")) == null) {
            i11 = 13;
        } else {
            i11 = jsonElement2.getAsInt();
        }
        if (b11 == null || (jsonElement = b11.get("pushSlot")) == null) {
            i12 = 4;
        } else {
            i12 = jsonElement.getAsInt();
        }
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "PushRegisterManager", "【激活广告推送】时间窗口配置：startHour=" + i11 + ", timeSpan=" + i12, false, 4, (Object) null);
        if (i12 <= 0) {
            a.C0299a.f(aVar, "PushRegisterManager", "【激活广告推送】推送时间跨度为 0，已禁用", false, 4, (Object) null);
            return false;
        } else if (i12 >= 24) {
            return true;
        } else {
            Calendar instance = Calendar.getInstance();
            int i14 = (instance.get(11) * 60) + instance.get(12);
            int i15 = i11 * 60;
            int i16 = (i12 * 60) + i15;
            int i17 = instance.get(11);
            int i18 = instance.get(12);
            if (i16 <= 1440) {
                i13 = i16;
            } else {
                i13 = i16 % 1440;
            }
            a.C0299a.f(aVar, "PushRegisterManager", "【激活广告推送】当前时间 " + i17 + ":" + i18 + "，转换为分钟：" + i14 + "，窗口：" + i15 + ".." + i13, false, 4, (Object) null);
            if (i16 <= 1440) {
                if (i15 > i14 || i14 >= i16) {
                    return false;
                }
            } else if (i14 < i15 && i14 >= i16 % 1440) {
                return false;
            }
            return true;
        }
    }

    /* access modifiers changed from: private */
    public final void d() {
        Object obj;
        a aVar = f59690d;
        Context context = this.f59691a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.z("context");
            context = null;
        }
        if (aVar.a(context)) {
            a.C0299a.f(lg.a.f27369a, "PushRegisterManager", "【激活广告推送】当天已展示，跳过", false, 4, (Object) null);
        } else if (!c()) {
            a.C0299a.f(lg.a.f27369a, "PushRegisterManager", "【激活广告推送】不在推送时间段内，跳过", false, 4, (Object) null);
        } else {
            PSActivateManager pSActivateManager = PSActivateManager.f51529a;
            if (!pSActivateManager.d()) {
                a.C0299a.f(lg.a.f27369a, "PushRegisterManager", "【激活广告推送】无可用广告，跳过间隔限制请求广告", false, 4, (Object) null);
                f(this, MapsKt.l(TuplesKt.a("reason", "no_ad"), TuplesKt.a("trigger_source", "4")), (String) null, (String) null, 6, (Object) null);
                pSActivateManager.f(true);
                return;
            }
            int i11 = 0;
            while (i11 < 10) {
                i11++;
                PsActivateBean b11 = PSActivateManager.f51529a.b();
                if (b11 == null) {
                    break;
                } else if (!b(b11.getPackageName())) {
                    a.C0299a.r(lg.a.f27369a, "PushRegisterManager", new String[]{"【激活广告推送】应用未安装，跳过：" + b11.getAppName()}, false, 4, (Object) null);
                } else {
                    a.C0299a.r(lg.a.f27369a, "PushRegisterManager", new String[]{"【激活广告推送】有可用广告，准备展示，应用：" + b11.getAppName()}, false, 4, (Object) null);
                    Pair a11 = TuplesKt.a("reason", "ad_available");
                    Pair a12 = TuplesKt.a("trigger_source", "4");
                    Object packageName = b11.getPackageName();
                    Object obj2 = "";
                    if (packageName == null) {
                        packageName = obj2;
                    }
                    Pair a13 = TuplesKt.a("packageName", packageName);
                    try {
                        Result.Companion companion = Result.Companion;
                        obj = Result.m1constructorimpl(b.f2362a.i());
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m1constructorimpl(ResultKt.a(th2));
                    }
                    if (!Result.m7isFailureimpl(obj)) {
                        obj2 = obj;
                    }
                    Map l11 = MapsKt.l(a11, a12, a13, TuplesKt.a(UrlKt.KEY_MINI_GAID, obj2));
                    Context context3 = this.f59691a;
                    if (context3 == null) {
                        Intrinsics.z("context");
                        context3 = null;
                    }
                    String string = context3.getString(R$string.notification_activate_title, new Object[]{b11.getAppName()});
                    Context context4 = this.f59691a;
                    if (context4 == null) {
                        Intrinsics.z("context");
                        context4 = null;
                    }
                    LocalPushMessage e11 = e(l11, string, context4.getString(R$string.notification_activate_content, new Object[]{b11.getAppName()}));
                    ActivateNotificationRenderer activateNotificationRenderer = this.f59693c;
                    Context context5 = this.f59691a;
                    if (context5 == null) {
                        Intrinsics.z("context");
                    } else {
                        context2 = context5;
                    }
                    activateNotificationRenderer.T(context2, e11, b11);
                    return;
                }
            }
            a.C0299a.f(lg.a.f27369a, "PushRegisterManager", "【激活广告推送】有广告但全部未安装，跳过间隔限制请求广告", false, 4, (Object) null);
            f(this, MapsKt.l(TuplesKt.a("reason", "ad_unavailable"), TuplesKt.a("trigger_source", "4")), (String) null, (String) null, 6, (Object) null);
            PSActivateManager.f51529a.f(true);
        }
    }

    private final LocalPushMessage e(Map map, String str, String str2) {
        String str3 = str;
        String str4 = str2;
        LocalPushMessage localPushMessage = r2;
        LocalPushMessage localPushMessage2 = new LocalPushMessage(0, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, false, false, (String) null, false, 0, 262143, (DefaultConstructorMarker) null);
        long currentTimeMillis = System.currentTimeMillis();
        LocalPushMessage localPushMessage3 = localPushMessage;
        localPushMessage3.setMessageId("activate_push_message_" + currentTimeMillis);
        localPushMessage3.setSource("activate_push");
        localPushMessage3.setType("activate_push");
        localPushMessage3.setExtraMap(new JSONObject(map).toString());
        if (str3 != null) {
            localPushMessage3.setTitle(str3);
        }
        if (str4 != null) {
            localPushMessage3.setDesc(str4);
        }
        localPushMessage3.setDeeplink("oneroom://com.community.oneroom?type=/main/tab&channel=activate_push&utm_source=activate_push");
        ln.b bVar = ln.b.f62645a;
        Context context = this.f59691a;
        if (context == null) {
            Intrinsics.z("context");
            context = null;
        }
        bVar.j(context, localPushMessage3);
        return localPushMessage3;
    }

    static /* synthetic */ LocalPushMessage f(ActivatePushFeature activatePushFeature, Map map, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        return activatePushFeature.e(map, str, str2);
    }

    public void destroy() {
        o0.d(this.f59692b, (CancellationException) null, 1, (Object) null);
        this.f59693c.N();
    }

    public void init(Context context) {
        Intrinsics.h(context, "context");
        this.f59691a = context;
    }

    public void onMessageReceive(String str, Object obj) {
        IPushFeature.DefaultImpls.onMessageReceive(this, str, obj);
    }

    public void onTrigger(int i11) {
        if (i11 == 4) {
            a.C0299a.f(lg.a.f27369a, "PushRegisterManager", "【激活广告推送】收到 TIMER 触发", false, 4, (Object) null);
            t1 unused = k.d(this.f59692b, (CoroutineContext) null, (CoroutineStart) null, new ActivatePushFeature$onTrigger$1(this, (Continuation<? super ActivatePushFeature$onTrigger$1>) null), 3, (Object) null);
        }
    }

    public boolean refreshMessage(Object obj) {
        Intrinsics.h(obj, "message");
        return false;
    }
}
