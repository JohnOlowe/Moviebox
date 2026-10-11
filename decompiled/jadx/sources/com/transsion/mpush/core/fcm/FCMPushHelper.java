package com.transsion.mpush.core.fcm;

import android.app.Application;
import android.os.Build;
import androidx.core.app.t;
import cm.e;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.c;
import com.tn.lib.net.dns.or.CacheIpPool;
import com.transsion.mpush.core.net.PushNetworkApi;
import com.transsion.mpush.core.utils.PushPreference;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONObject;

/* compiled from: source */
public final class FCMPushHelper {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f56375a = "PushRegisterManager";

    /* renamed from: b  reason: collision with root package name */
    private final String f56376b = "topic_appid_";

    /* renamed from: c  reason: collision with root package name */
    private final String f56377c = "topic_zone_";

    /* renamed from: d  reason: collision with root package name */
    private final String f56378d = "topic_country_";

    /* renamed from: e  reason: collision with root package name */
    private final String f56379e = "topic_language_";

    /* renamed from: f  reason: collision with root package name */
    private final String f56380f = "_test";

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f56381g = LazyKt.b(new a());
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public Application f56382h;

    /* renamed from: i  reason: collision with root package name */
    private t1 f56383i;

    /* renamed from: j  reason: collision with root package name */
    private final n0 f56384j = o0.a(l2.b((t1) null, 1, (Object) null).plus(y0.b()));
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public volatile boolean f56385k;

    /* access modifiers changed from: private */
    public static final Unit A(Application application, String str, boolean z10) {
        if (z10) {
            PushPreference.f56497a.v(application, str);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit B(Application application, String str, boolean z10) {
        if (z10) {
            PushPreference.f56497a.t(application, str);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void C() {
        if (!this.f56385k) {
            this.f56385k = true;
            D();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit E(FCMPushHelper fCMPushHelper, JSONObject jSONObject, String str) {
        Intrinsics.h(str, "regHash");
        t1 t1Var = fCMPushHelper.f56383i;
        if (t1Var != null) {
            t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
        }
        fCMPushHelper.f56383i = k.d(fCMPushHelper.f56384j, (CoroutineContext) null, (CoroutineStart) null, new FCMPushHelper$sendToServer$1$1(fCMPushHelper, jSONObject, str, (Continuation<? super FCMPushHelper$sendToServer$1$1>) null), 3, (Object) null);
        return Unit.f74408a;
    }

    private final boolean n() {
        try {
            return t.d(Utils.a()).a();
        } catch (Exception unused) {
            return true;
        }
    }

    private final void o(Function1 function1) {
        String str;
        String g11;
        String id2 = TimeZone.getDefault().getID();
        m mVar = m.f56400a;
        Function0 p11 = mVar.p();
        if (p11 != null) {
            str = (String) p11.invoke();
        } else {
            str = null;
        }
        String str2 = "";
        if (str == null) {
            str = str2;
        }
        int f11 = c.f();
        String country = Locale.getDefault().getCountry();
        String language = Locale.getDefault().getLanguage();
        String str3 = Build.VERSION.RELEASE;
        String o11 = mVar.o();
        String l11 = mVar.l();
        String a11 = e.a(str + "|" + id2 + "|" + f11 + "|" + country + "|" + language + "|" + str3 + "|" + o11 + "|" + l11);
        Application application = this.f56382h;
        if (!(application == null || (g11 = PushPreference.f56497a.g(application)) == null)) {
            str2 = g11;
        }
        if (!Intrinsics.c(a11, str2)) {
            Intrinsics.e(a11);
            function1.invoke(a11);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit q(FCMPushHelper fCMPushHelper, String str) {
        Intrinsics.h(str, "it");
        fCMPushHelper.D();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final PushNetworkApi r() {
        return (PushNetworkApi) this.f56381g.getValue();
    }

    /* access modifiers changed from: private */
    public final RequestBody s(String str) {
        return RequestBody.Companion.create(str, MediaType.Companion.parse("application/json"));
    }

    /* access modifiers changed from: private */
    public static final PushNetworkApi u() {
        return (PushNetworkApi) zg.c.f2522e.a().h(PushNetworkApi.class);
    }

    private final void x() {
        String str;
        String str2;
        String str3;
        Application application = this.f56382h;
        if (application != null) {
            boolean c11 = Intrinsics.c(CacheIpPool.f1506a.l(), "test-mse-api.aoneroom.com");
            PushPreference pushPreference = PushPreference.f56497a;
            String j11 = pushPreference.j(application);
            String l11 = pushPreference.l(application);
            String k11 = pushPreference.k(application);
            String i11 = pushPreference.i(application);
            String str4 = this.f56378d;
            String country = Locale.getDefault().getCountry();
            String str5 = "";
            if (c11) {
                str = this.f56380f;
            } else {
                str = str5;
            }
            String str6 = str4 + country + str;
            String str7 = this.f56377c;
            String id2 = TimeZone.getDefault().getID();
            Intrinsics.g(id2, "getID(...)");
            String P = StringsKt.P(id2, '/', '_', false, 4, (Object) null);
            if (c11) {
                str2 = this.f56380f;
            } else {
                str2 = str5;
            }
            String str8 = str7 + P + str2;
            String str9 = this.f56379e;
            String language = Locale.getDefault().getLanguage();
            if (c11) {
                str3 = this.f56380f;
            } else {
                str3 = str5;
            }
            String str10 = str9 + language + str3;
            String str11 = this.f56376b;
            String packageName = Utils.a().getPackageName();
            if (c11) {
                str5 = this.f56380f;
            }
            String str12 = str11 + packageName + str5;
            if (!Intrinsics.c(j11, str6)) {
                if (j11.length() > 0) {
                    m.f56400a.x(j11);
                }
                m.f56400a.s(str6, new d(application, str6));
            }
            if (!Intrinsics.c(l11, str8)) {
                if (l11.length() > 0) {
                    m.f56400a.x(l11);
                }
                m.f56400a.s(str8, new e(application, str8));
            }
            if (!Intrinsics.c(k11, str10)) {
                if (k11.length() > 0) {
                    m.f56400a.x(k11);
                }
                m.f56400a.s(str10, new f(application, str10));
            }
            if (!Intrinsics.c(i11, str12)) {
                if (i11.length() > 0) {
                    m.f56400a.x(i11);
                }
                m.f56400a.s(str12, new g(application, str12));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit y(Application application, String str, boolean z10) {
        if (z10) {
            PushPreference.f56497a.u(application, str);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit z(Application application, String str, boolean z10) {
        if (z10) {
            PushPreference.f56497a.w(application, str);
        }
        return Unit.f74408a;
    }

    public final void D() {
        m mVar = m.f56400a;
        if (mVar.o().length() != 0 && mVar.l().length() != 0) {
            boolean n11 = n();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("firebaseToken", mVar.o());
            jSONObject.put("twibidaClientId", mVar.l());
            jSONObject.put("notifySwitchOff", !n11);
            o(new c(this, jSONObject));
        }
    }

    public final void p() {
        o(new b(this));
    }

    public final void t(Application application) {
        Intrinsics.h(application, "context");
        this.f56382h = application;
    }

    public final void v(String str) {
        Intrinsics.h(str, "token");
        this.f56385k = false;
        x();
        D();
    }

    public final void w(String str, String str2) {
        this.f56385k = false;
        x();
        D();
    }
}
