/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.activate;

import android.content.Context;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.transsion.ad.ps.activate.PSActivateManager;
import com.transsion.ad.ps.activate.PsActivateBean;
import com.transsion.ad.scene.d;
import com.transsion.baseui.util.a;
import com.transsion.lib.push.R$string;
import com.transsion.mpush.api.IPushFeature;
import com.transsion.mpush.api.IPushFeature$DefaultImpls;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.push.feature.activate.ActivateNotificationRenderer;
import com.transsion.push.feature.activate.ActivatePushFeature$a;
import com.transsion.push.feature.activate.ActivatePushFeature$onTrigger$1;
import ih.b;
import java.util.Calendar;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import org.json.JSONObject;

public final class ActivatePushFeature
implements IPushFeature {
    public static final ActivatePushFeature$a d;
    private Context a;
    private final n0 b;
    private final ActivateNotificationRenderer c;

    static {
        ActivatePushFeature$a activatePushFeature$a;
        d = activatePushFeature$a = new ActivatePushFeature$a(null);
    }

    public ActivatePushFeature() {
        Object object = l2.b(null, 1, null);
        i0 i02 = y0.b();
        this.b = object = o0.a(object.plus(i02));
        this.c = object = new ActivateNotificationRenderer();
    }

    public static final /* synthetic */ void a(ActivatePushFeature activatePushFeature) {
        activatePushFeature.d();
    }

    private final boolean b(String string2) {
        a a9 = com.transsion.baseui.util.a.a;
        Context context = this.a;
        if (context == null) {
            Intrinsics.z("context");
            context = null;
        }
        return a9.c(context, string2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean c() {
        Object object;
        Object object2 = com.transsion.ad.scene.d.a;
        Object object3 = "ActivatePushScene";
        int n8 = (object2 = ((d)object2).b((String)object3)) != null && (object3 = ((JsonObject)object2).get("pushStart")) != null ? ((JsonElement)object3).getAsInt() : 13;
        int n9 = object2 != null && (object2 = ((JsonObject)object2).get((String)(object = "pushSlot"))) != null ? ((JsonElement)object2).getAsInt() : 4;
        a$a a$a = lg.a.a;
        object = new StringBuilder();
        ((StringBuilder)object).append("\u3010\u6fc0\u6d3b\u5e7f\u544a\u63a8\u9001\u3011\u65f6\u95f4\u7a97\u53e3\u914d\u7f6e\uff1astartHour=");
        ((StringBuilder)object).append(n8);
        ((StringBuilder)object).append(", timeSpan=");
        ((StringBuilder)object).append(n9);
        String string2 = ((StringBuilder)object).toString();
        int n10 = 4;
        String string3 = "PushRegisterManager";
        int n11 = 0;
        StringBuilder stringBuilder = null;
        object = a$a;
        a$a.f(a$a, string3, string2, false, n10, null);
        boolean bl = false;
        if (n9 <= 0) {
            a$a.f(a$a, "PushRegisterManager", "\u3010\u6fc0\u6d3b\u5e7f\u544a\u63a8\u9001\u3011\u63a8\u9001\u65f6\u95f4\u8de8\u5ea6\u4e3a 0\uff0c\u5df2\u7981\u7528", false, 4, null);
            return false;
        }
        int n12 = 24;
        boolean bl2 = true;
        if (n9 >= n12) {
            return bl2;
        }
        object = Calendar.getInstance();
        int n13 = 11;
        int n14 = ((Calendar)object).get(n13) * 60;
        n11 = 12;
        n10 = ((Calendar)object).get(n11);
        int n15 = n14 + n10;
        n9 = n9 * 60 + (n8 *= 60);
        n13 = ((Calendar)object).get(n13);
        n12 = ((Calendar)object).get(n11);
        int n16 = 1440;
        n14 = n9 <= n16 ? n9 : n9 % 1440;
        stringBuilder = new StringBuilder();
        String string4 = "\u3010\u6fc0\u6d3b\u5e7f\u544a\u63a8\u9001\u3011\u5f53\u524d\u65f6\u95f4 ";
        stringBuilder.append(string4);
        stringBuilder.append(n13);
        stringBuilder.append(":");
        stringBuilder.append(n12);
        stringBuilder.append("\uff0c\u8f6c\u6362\u4e3a\u5206\u949f\uff1a");
        stringBuilder.append(n15);
        stringBuilder.append("\uff0c\u7a97\u53e3\uff1a");
        stringBuilder.append(n8);
        stringBuilder.append("..");
        stringBuilder.append(n14);
        string2 = stringBuilder.toString();
        n10 = 4;
        string3 = "PushRegisterManager";
        n11 = 0;
        stringBuilder = null;
        object = a$a;
        a$a.f(a$a, string3, string2, false, n10, null);
        if (n9 <= n16) {
            if (n8 > n15) return bl;
            if (n15 >= n9) return bl;
            return bl2;
        }
        if (n15 >= n8) return bl2;
        if (n15 >= (n9 %= n16)) return bl;
        return bl2;
    }

    private final void d() {
        int n8;
        int n9;
        ActivatePushFeature activatePushFeature = this;
        int n10 = 2;
        Object object = null;
        int n11 = 1;
        Object object2 = d;
        Object object3 = this.a;
        Object object4 = null;
        String string2 = "context";
        if (object3 == null) {
            Intrinsics.z(string2);
            boolean n92 = false;
            object3 = null;
        }
        if ((n9 = ((ActivatePushFeature$a)object2).a((Context)object3)) != 0) {
            a$a.f(lg.a.a, "PushRegisterManager", "\u3010\u6fc0\u6d3b\u5e7f\u544a\u63a8\u9001\u3011\u5f53\u5929\u5df2\u5c55\u793a\uff0c\u8df3\u8fc7", false, 4, null);
            return;
        }
        n9 = this.c();
        if (n9 == 0) {
            a$a.f(lg.a.a, "PushRegisterManager", "\u3010\u6fc0\u6d3b\u5e7f\u544a\u63a8\u9001\u3011\u4e0d\u5728\u63a8\u9001\u65f6\u95f4\u6bb5\u5185\uff0c\u8df3\u8fc7", false, 4, null);
            return;
        }
        object2 = PSActivateManager.a;
        boolean bl = ((PSActivateManager)object2).d();
        Object object5 = "4";
        Object object6 = "trigger_source";
        Object object7 = "reason";
        if (!bl) {
            a$a.f(lg.a.a, "PushRegisterManager", "\u3010\u6fc0\u6d3b\u5e7f\u544a\u63a8\u9001\u3011\u65e0\u53ef\u7528\u5e7f\u544a\uff0c\u8df3\u8fc7\u95f4\u9694\u9650\u5236\u8bf7\u6c42\u5e7f\u544a", false, 4, null);
            object3 = TuplesKt.a(object7, "no_ad");
            object4 = TuplesKt.a(object6, object5);
            Object object12 = new Pair[n10];
            object12[0] = object3;
            object12[n11] = object4;
            object = MapsKt.l(object12);
            object12 = this;
            ActivatePushFeature.f(this, (Map)object, null, null, 6, null);
            ((PSActivateManager)object2).f(n11 != 0);
            return;
        }
        n9 = 0;
        object2 = null;
        while (n9 < (n8 = 10)) {
            Object object8;
            n9 += n11;
            object3 = PSActivateManager.a.b();
            if (object3 == null) break;
            Object object9 = ((PsActivateBean)object3).getPackageName();
            boolean bl2 = activatePushFeature.b((String)object9);
            if (!bl2) {
                object8 = lg.a.a;
                object3 = ((PsActivateBean)object3).getAppName();
                object9 = new StringBuilder();
                ((StringBuilder)object9).append("\u3010\u6fc0\u6d3b\u5e7f\u544a\u63a8\u9001\u3011\u5e94\u7528\u672a\u5b89\u88c5\uff0c\u8df3\u8fc7\uff1a");
                ((StringBuilder)object9).append((String)object3);
                object3 = ((StringBuilder)object9).toString();
                String[] stringArray = new String[]{object3};
                int n12 = 4;
                String string3 = "PushRegisterManager";
                a$a.r((a$a)object8, string3, stringArray, false, n12, null);
                continue;
            }
            a$a a$a = lg.a.a;
            object2 = ((PsActivateBean)object3).getAppName();
            object9 = new StringBuilder();
            object8 = "\u3010\u6fc0\u6d3b\u5e7f\u544a\u63a8\u9001\u3011\u6709\u53ef\u7528\u5e7f\u544a\uff0c\u51c6\u5907\u5c55\u793a\uff0c\u5e94\u7528\uff1a";
            ((StringBuilder)object9).append((String)object8);
            ((StringBuilder)object9).append((String)object2);
            object2 = ((StringBuilder)object9).toString();
            String[] stringArray = new String[]{object2};
            int n13 = 4;
            String string4 = "PushRegisterManager";
            a$a.r(a$a, string4, stringArray, false, n13, null);
            object7 = TuplesKt.a(object7, "ad_available");
            object5 = TuplesKt.a(object6, object5);
            object2 = ((PsActivateBean)object3).getPackageName();
            object6 = "";
            if (object2 == null) {
                object2 = object6;
            }
            object9 = TuplesKt.a("packageName", object2);
            object2 = Result.Companion;
            object2 = ih.b.a;
            object2 = ((b)object2).i();
            try {
                object2 = Result.constructor-impl(object2);
            }
            catch (Throwable throwable) {
                object8 = Result.Companion;
                object2 = Result.constructor-impl(ResultKt.a(throwable));
            }
            boolean bl3 = Result.isFailure-impl(object2);
            if (!bl3) {
                object6 = object2;
            }
            object2 = TuplesKt.a("gaid", object6);
            int n14 = 4;
            object6 = new Pair[n14];
            object6[0] = object7;
            object6[n11] = object5;
            object6[n10] = object9;
            n10 = 3;
            object6[n10] = object2;
            object2 = MapsKt.l(object6);
            Object object10 = activatePushFeature.a;
            if (object10 == null) {
                Intrinsics.z(string2);
                n10 = 0;
                object10 = null;
            }
            int n15 = R$string.notification_activate_title;
            object6 = ((PsActivateBean)object3).getAppName();
            object7 = new Object[n11];
            object7[0] = object6;
            object10 = ((Context)object10).getString(n15, object7);
            object5 = activatePushFeature.a;
            if (object5 == null) {
                Intrinsics.z(string2);
                n15 = 0;
                object5 = null;
            }
            n14 = R$string.notification_activate_content;
            object7 = ((PsActivateBean)object3).getAppName();
            Object[] objectArray = new Object[n11];
            objectArray[0] = object7;
            object = ((Context)object5).getString(n14, objectArray);
            object2 = activatePushFeature.e((Map)object2, (String)object10, (String)object);
            object10 = activatePushFeature.c;
            object = activatePushFeature.a;
            if (object == null) {
                Intrinsics.z(string2);
            } else {
                object4 = object;
            }
            ((ActivateNotificationRenderer)object10).T((Context)object4, (LocalPushMessage)object2, (PsActivateBean)object3);
            return;
        }
        a$a.f(lg.a.a, "PushRegisterManager", "\u3010\u6fc0\u6d3b\u5e7f\u544a\u63a8\u9001\u3011\u6709\u5e7f\u544a\u4f46\u5168\u90e8\u672a\u5b89\u88c5\uff0c\u8df3\u8fc7\u95f4\u9694\u9650\u5236\u8bf7\u6c42\u5e7f\u544a", false, 4, null);
        object2 = TuplesKt.a(object7, "ad_unavailable");
        object3 = TuplesKt.a(object6, object5);
        Object object11 = new Pair[n10];
        object11[0] = object2;
        object11[n11] = object3;
        object = MapsKt.l(object11);
        object11 = this;
        ActivatePushFeature.f(this, (Map)object, null, null, 6, null);
        PSActivateManager.a.f(n11 != 0);
    }

    private final LocalPushMessage e(Map map2, String string2, String string3) {
        LocalPushMessage localPushMessage;
        Object object = string2;
        Object object2 = string3;
        Object object3 = localPushMessage;
        int n8 = 262143;
        long l8 = 0L;
        LocalPushMessage localPushMessage2 = localPushMessage;
        localPushMessage = null;
        long l9 = 0L;
        ((LocalPushMessage)object3)(0, null, null, null, null, null, null, null, null, null, l8, 0, l9, false, false, null, false, 0, n8, null);
        long l10 = System.currentTimeMillis();
        Object object4 = new StringBuilder();
        String string4 = "activate_push_message_";
        ((StringBuilder)object4).append(string4);
        ((StringBuilder)object4).append(l10);
        object3 = ((StringBuilder)object4).toString();
        LocalPushMessage localPushMessage3 = localPushMessage2;
        localPushMessage2.setMessageId((String)object3);
        object3 = "activate_push";
        localPushMessage2.setSource((String)object3);
        localPushMessage2.setType((String)object3);
        object4 = map2;
        object3 = new JSONObject(map2);
        object3 = ((JSONObject)object3).toString();
        localPushMessage2.setExtraMap((String)object3);
        if (string2 != null) {
            localPushMessage2.setTitle(string2);
        }
        if (object2 != null) {
            localPushMessage3.setDesc((String)object2);
        }
        localPushMessage3.setDeeplink("oneroom://com.community.oneroom?type=/main/tab&channel=activate_push&utm_source=activate_push");
        object = ln.b.a;
        object2 = this;
        object3 = this.a;
        if (object3 == null) {
            Intrinsics.z("context");
            object3 = null;
        }
        ((ln.b)object).j((Context)object3, localPushMessage3);
        return localPushMessage3;
    }

    static /* synthetic */ LocalPushMessage f(ActivatePushFeature activatePushFeature, Map map2, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n8 &= 4) != 0) {
            string3 = null;
        }
        return activatePushFeature.e(map2, string2, string3);
    }

    public void destroy() {
        o0.d(this.b, null, 1, null);
        this.c.N();
    }

    public void init(Context context) {
        Intrinsics.h(context, "context");
        this.a = context;
    }

    public void onMessageReceive(String string2, Object object) {
        IPushFeature$DefaultImpls.onMessageReceive(this, string2, object);
    }

    public void onTrigger(int n8) {
        int n9 = 4;
        if (n8 != n9) {
            return;
        }
        a$a.f(lg.a.a, "PushRegisterManager", "\u3010\u6fc0\u6d3b\u5e7f\u544a\u63a8\u9001\u3011\u6536\u5230 TIMER \u89e6\u53d1", false, 4, null);
        n0 n02 = this.b;
        ActivatePushFeature$onTrigger$1 activatePushFeature$onTrigger$1 = new ActivatePushFeature$onTrigger$1(this, null);
        i.d(n02, null, null, activatePushFeature$onTrigger$1, 3, null);
    }

    public boolean refreshMessage(Object object) {
        Intrinsics.h(object, "message");
        return false;
    }
}

