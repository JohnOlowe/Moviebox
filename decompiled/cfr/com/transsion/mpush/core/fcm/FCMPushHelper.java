/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.fcm;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import androidx.core.app.t;
import com.blankj.utilcode.util.Utils;
import com.tn.lib.net.dns.or.CacheIpPool;
import com.transsion.mpush.core.fcm.FCMPushHelper$sendToServer$1$1;
import com.transsion.mpush.core.fcm.a;
import com.transsion.mpush.core.fcm.b;
import com.transsion.mpush.core.fcm.c;
import com.transsion.mpush.core.fcm.d;
import com.transsion.mpush.core.fcm.e;
import com.transsion.mpush.core.fcm.f;
import com.transsion.mpush.core.fcm.g;
import com.transsion.mpush.core.fcm.m;
import com.transsion.mpush.core.net.PushNetworkApi;
import com.transsion.mpush.core.utils.PushPreference;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.t1$a;
import kotlinx.coroutines.y0;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion;
import org.json.JSONObject;

public final class FCMPushHelper {
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final Lazy g;
    private Application h;
    private t1 i;
    private final n0 j;
    private volatile boolean k;

    public FCMPushHelper() {
        this.a = "PushRegisterManager";
        this.b = "topic_appid_";
        this.c = "topic_zone_";
        this.d = "topic_country_";
        this.e = "topic_language_";
        this.f = "_test";
        Object object = new a();
        this.g = object = LazyKt.b((Function0)object);
        object = l2.b(null, 1, null);
        i0 i02 = y0.b();
        this.j = object = o0.a(object.plus(i02));
    }

    private static final Unit A(Application application, String string2, boolean bl) {
        if (bl) {
            PushPreference pushPreference = PushPreference.a;
            pushPreference.v(application, string2);
        }
        return Unit.a;
    }

    private static final Unit B(Application application, String string2, boolean bl) {
        if (bl) {
            PushPreference pushPreference = PushPreference.a;
            pushPreference.t(application, string2);
        }
        return Unit.a;
    }

    private final void C() {
        boolean bl = this.k;
        if (!bl) {
            this.k = bl = true;
            this.D();
        }
    }

    private static final Unit E(FCMPushHelper fCMPushHelper, JSONObject object, String string2) {
        Intrinsics.h(string2, "regHash");
        t1 t12 = fCMPushHelper.i;
        if (t12 != null) {
            int n8 = 1;
            t1$a.b(t12, null, n8, null);
        }
        n0 n02 = fCMPushHelper.j;
        FCMPushHelper$sendToServer$1$1 fCMPushHelper$sendToServer$1$1 = new FCMPushHelper$sendToServer$1$1(fCMPushHelper, (JSONObject)object, string2, null);
        fCMPushHelper.i = object = kotlinx.coroutines.i.d(n02, null, null, fCMPushHelper$sendToServer$1$1, 3, null);
        return Unit.a;
    }

    public static /* synthetic */ Unit a(Application application, String string2, boolean bl) {
        return FCMPushHelper.y(application, string2, bl);
    }

    public static /* synthetic */ Unit b(Application application, String string2, boolean bl) {
        return FCMPushHelper.A(application, string2, bl);
    }

    public static /* synthetic */ Unit c(Application application, String string2, boolean bl) {
        return FCMPushHelper.B(application, string2, bl);
    }

    public static /* synthetic */ Unit d(FCMPushHelper fCMPushHelper, JSONObject jSONObject, String string2) {
        return FCMPushHelper.E(fCMPushHelper, jSONObject, string2);
    }

    public static /* synthetic */ Unit e(Application application, String string2, boolean bl) {
        return FCMPushHelper.z(application, string2, bl);
    }

    public static /* synthetic */ PushNetworkApi f() {
        return FCMPushHelper.u();
    }

    public static /* synthetic */ Unit g(FCMPushHelper fCMPushHelper, String string2) {
        return FCMPushHelper.q(fCMPushHelper, string2);
    }

    public static final /* synthetic */ Application h(FCMPushHelper fCMPushHelper) {
        return fCMPushHelper.h;
    }

    public static final /* synthetic */ PushNetworkApi i(FCMPushHelper fCMPushHelper) {
        return fCMPushHelper.r();
    }

    public static final /* synthetic */ RequestBody j(FCMPushHelper fCMPushHelper, String string2) {
        return fCMPushHelper.s(string2);
    }

    public static final /* synthetic */ boolean k(FCMPushHelper fCMPushHelper) {
        return fCMPushHelper.k;
    }

    public static final /* synthetic */ String l(FCMPushHelper fCMPushHelper) {
        return fCMPushHelper.a;
    }

    public static final /* synthetic */ void m(FCMPushHelper fCMPushHelper) {
        fCMPushHelper.C();
    }

    private final boolean n() {
        boolean bl;
        Object object = Utils.a();
        object = t.d((Context)object);
        try {
            bl = ((t)object).a();
        }
        catch (Exception exception) {
            bl = true;
        }
        return bl;
    }

    private final void o(Function1 function1) {
        boolean bl;
        String string2 = TimeZone.getDefault().getID();
        Object object = m.a;
        Object object2 = ((m)object).p();
        object2 = object2 != null ? (String)object2.invoke() : null;
        Object object3 = "";
        if (object2 == null) {
            object2 = object3;
        }
        int n8 = com.blankj.utilcode.util.c.f();
        String string3 = Locale.getDefault().getCountry();
        String string4 = Locale.getDefault().getLanguage();
        String string5 = Build.VERSION.RELEASE;
        String string6 = ((m)object).o();
        object = ((m)object).l();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        object2 = "|";
        stringBuilder.append((String)object2);
        stringBuilder.append(string2);
        stringBuilder.append((String)object2);
        stringBuilder.append(n8);
        stringBuilder.append((String)object2);
        stringBuilder.append(string3);
        stringBuilder.append((String)object2);
        stringBuilder.append(string4);
        stringBuilder.append((String)object2);
        stringBuilder.append(string5);
        stringBuilder.append((String)object2);
        stringBuilder.append(string6);
        stringBuilder.append((String)object2);
        stringBuilder.append((String)object);
        string2 = cm.e.a(stringBuilder.toString());
        object = this.h;
        if (object != null && (object = ((PushPreference)(object2 = PushPreference.a)).g((Context)object)) != null) {
            object3 = object;
        }
        if (bl = Intrinsics.c(string2, object3)) {
            return;
        }
        Intrinsics.e(string2);
        function1.invoke(string2);
    }

    private static final Unit q(FCMPushHelper fCMPushHelper, String string2) {
        Intrinsics.h(string2, "it");
        fCMPushHelper.D();
        return Unit.a;
    }

    private final PushNetworkApi r() {
        return (PushNetworkApi)this.g.getValue();
    }

    private final RequestBody s(String string2) {
        RequestBody$Companion requestBody$Companion = RequestBody.Companion;
        MediaType mediaType = MediaType.Companion.parse("application/json");
        return requestBody$Companion.create(string2, mediaType);
    }

    private static final PushNetworkApi u() {
        return (PushNetworkApi)zg.c.e.a().h(PushNetworkApi.class);
    }

    private final void x() {
        int n8;
        FCMPushHelper fCMPushHelper = this;
        Application application = this.h;
        if (application == null) {
            return;
        }
        CharSequence charSequence = CacheIpPool.a.l();
        boolean bl = Intrinsics.c(charSequence, "test-mse-api.aoneroom.com");
        Object object = PushPreference.a;
        Object object2 = ((PushPreference)object).j(application);
        Object object3 = ((PushPreference)object).l(application);
        String string2 = ((PushPreference)object).k(application);
        object = ((PushPreference)object).i(application);
        String string3 = this.d;
        String string4 = Locale.getDefault().getCountry();
        Object object4 = "";
        Object object5 = bl ? this.f : object4;
        Object object6 = new StringBuilder();
        ((StringBuilder)object6).append(string3);
        ((StringBuilder)object6).append(string4);
        ((StringBuilder)object6).append((String)object5);
        string3 = ((StringBuilder)object6).toString();
        string4 = fCMPushHelper.c;
        object6 = TimeZone.getDefault().getID();
        Intrinsics.g(object6, "getID(...)");
        int n9 = 4;
        char c9 = '/';
        char c10 = '_';
        object5 = StringsKt.P((String)object6, c9, c10, false, n9, null);
        object6 = bl ? fCMPushHelper.f : object4;
        Object object7 = new StringBuilder();
        ((StringBuilder)object7).append(string4);
        ((StringBuilder)object7).append((String)object5);
        ((StringBuilder)object7).append((String)object6);
        string4 = ((StringBuilder)object7).toString();
        object5 = fCMPushHelper.e;
        object6 = Locale.getDefault().getLanguage();
        object7 = bl ? fCMPushHelper.f : object4;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object5);
        stringBuilder.append((String)object6);
        stringBuilder.append((String)object7);
        object5 = stringBuilder.toString();
        object6 = fCMPushHelper.b;
        object7 = ((Context)Utils.a()).getPackageName();
        if (bl) {
            object4 = fCMPushHelper.f;
        }
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append((String)object6);
        ((StringBuilder)charSequence).append((String)object7);
        ((StringBuilder)charSequence).append((String)object4);
        charSequence = ((StringBuilder)charSequence).toString();
        int n10 = Intrinsics.c(object2, string3);
        if (n10 == 0) {
            n10 = object2.length();
            if (n10 > 0) {
                object4 = m.a;
                ((m)object4).x((String)object2);
            }
            object2 = m.a;
            object4 = new d(application, string3);
            ((m)object2).s(string3, (Function1)object4);
        }
        if ((n8 = Intrinsics.c(object3, string4)) == 0) {
            n8 = object3.length();
            if (n8 > 0) {
                object2 = m.a;
                ((m)object2).x((String)object3);
            }
            object2 = m.a;
            object3 = new e(application, string4);
            ((m)object2).s(string4, (Function1)object3);
        }
        if ((n8 = (int)(Intrinsics.c(string2, object5) ? 1 : 0)) == 0) {
            n8 = string2.length();
            if (n8 > 0) {
                object2 = m.a;
                ((m)object2).x(string2);
            }
            object2 = m.a;
            object3 = new f(application, (String)object5);
            ((m)object2).s((String)object5, (Function1)object3);
        }
        if ((n8 = (int)(Intrinsics.c(object, charSequence) ? 1 : 0)) == 0) {
            n8 = object.length();
            if (n8 > 0) {
                object2 = m.a;
                ((m)object2).x((String)object);
            }
            object = m.a;
            object2 = new g(application, (String)charSequence);
            ((m)object).s((String)charSequence, (Function1)object2);
        }
    }

    private static final Unit y(Application application, String string2, boolean bl) {
        if (bl) {
            PushPreference pushPreference = PushPreference.a;
            pushPreference.u(application, string2);
        }
        return Unit.a;
    }

    private static final Unit z(Application application, String string2, boolean bl) {
        if (bl) {
            PushPreference pushPreference = PushPreference.a;
            pushPreference.w(application, string2);
        }
        return Unit.a;
    }

    public final void D() {
        Object object = m.a;
        String string2 = ((m)object).o();
        int n8 = string2.length();
        if (n8 == 0 || (n8 = (string2 = ((m)object).l()).length()) == 0) {
            return;
        }
        n8 = this.n() ? 1 : 0;
        JSONObject jSONObject = new JSONObject();
        String string3 = ((m)object).o();
        jSONObject.put("firebaseToken", string3);
        object = ((m)object).l();
        jSONObject.put("twibidaClientId", object);
        boolean bl = n8 ^ 1;
        jSONObject.put("notifySwitchOff", bl);
        object = new c(this, jSONObject);
        this.o((Function1)object);
    }

    public final void p() {
        b b9 = new b(this);
        this.o(b9);
    }

    public final void t(Application application) {
        Intrinsics.h(application, "context");
        this.h = application;
    }

    public final void v(String string2) {
        Intrinsics.h(string2, "token");
        this.k = false;
        this.x();
        this.D();
    }

    public final void w(String string2, String string3) {
        this.k = false;
        this.x();
        this.D();
    }
}

