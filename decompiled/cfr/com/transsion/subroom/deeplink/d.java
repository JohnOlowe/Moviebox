/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.deeplink;

import ak.k;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.therouter.TheRouter;
import com.transsion.baselib.report.h;
import com.transsion.baselib.report.l;
import com.transsion.fissionapi.IFissionProvider;
import com.transsion.subroom.activity.MainActivity;
import com.transsion.subroom.activity.SplashActivity;
import com.transsion.subroom.deeplink.ILaunchApi;
import com.transsion.subroom.deeplink.ILaunchApi$a;
import com.transsion.subroom.deeplink.b;
import com.transsion.subroom.deeplink.c;
import com.transsion.subroom.deeplink.d$a;
import com.transsion.subroom.deeplink.d$b;
import com.transsion.subroom.deeplink.d$c;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import uj.a;

public final class d
extends androidx.lifecycle.b
implements Application.ActivityLifecycleCallbacks {
    public static final d$a d;
    private final Lazy b;
    private Uri c;

    static {
        d$a d$a;
        d = d$a = new d$a(null);
    }

    public d(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        object = new c();
        this.b = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ ILaunchApi c() {
        return com.transsion.subroom.deeplink.d.j();
    }

    public static final /* synthetic */ void d(d d9, Uri uri, Uri uri2, Context context, Function0 function0) {
        d9.l(uri, uri2, context, function0);
    }

    private final void e(Uri uri, Function0 function0) {
        Object object = this.f();
        Object object2 = uri.toString();
        Intrinsics.g(object2, "toString(...)");
        object = ILaunchApi$a.a((ILaunchApi)object, (String)object2, null, 2, null);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new d$b(this, uri, function0);
        ((j)object).subscribe((o)object2);
    }

    private final ILaunchApi f() {
        return (ILaunchApi)this.b.getValue();
    }

    private final void g(Context object, Function0 function0) {
        boolean bl;
        Object object2;
        Object object3;
        block11: {
            block10: {
                block9: {
                    try {
                        object3 = this.c;
                        if (object3 == null) break block9;
                        object2 = "miniapp_deeplink";
                    }
                    catch (Throwable throwable) {}
                    object3 = ((Uri)object3).getQueryParameter((String)object2);
                    break block10;
                }
                bl = false;
                object3 = null;
            }
            if (object3 == null) break block11;
            int n8 = object3.length();
            if (n8 == 0 || object == null) break block11;
            object2 = a.a;
            ((a)object2).b((Context)object, (String)object3);
            return;
        }
        if (bl = ((com.transsion.baselib.helper.b)(object3 = com.transsion.baselib.helper.b.a)).e((Uri)(object2 = this.c))) {
            object = this.c;
            if (object != null) {
                this.e((Uri)object, function0);
            }
        } else {
            object3 = this.c;
            this.l(null, (Uri)object3, (Context)object, function0);
        }
    }

    static /* synthetic */ void h(d d9, Context context, Function0 function0, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            function0 = null;
        }
        d9.g(context, function0);
    }

    private static final ILaunchApi j() {
        return (ILaunchApi)zg.c.e.a().h(ILaunchApi.class);
    }

    private final boolean k() {
        boolean bl;
        Iterator iterator = l.a.m().iterator();
        while (bl = iterator.hasNext()) {
            Activity activity = (Activity)iterator.next();
            boolean bl2 = activity instanceof SplashActivity;
            if (!bl2 && !(bl = activity instanceof MainActivity)) continue;
            return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void l(Uri var1_1, Uri var2_3, Context var3_4, Function0 var4_5) {
        block10: {
            var5_6 = "show_enter_home";
            var6_7 /* !! */  = "";
            if (var1_1 == null) ** GOTO lbl11
            var1_1 = var1_1.toString();
            if (var1_1 == null) {
            }
            ** GOTO lbl12
            {
                catch (Exception var1_2) {
                    break block10;
                }
lbl11:
                // 2 sources

                var1_1 = var6_7 /* !! */ ;
lbl12:
                // 2 sources

                if (var2_3 != null && (var7_8 = var2_3.toString()) != null) {
                    var6_7 /* !! */  = var7_8;
                }
                var7_8 = new StringBuilder();
                var8_9 = "toLandingPage short url: ";
                var7_8.append((String)var8_9);
                var7_8.append((String)var1_1);
                var8_9 = " whole url ";
                var7_8.append((String)var8_9);
                var7_8.append(var6_7 /* !! */ );
                var7_8 = null;
                if (var2_3 == null) ** GOTO lbl40
                var8_9 = "inviteCode";
                try {
                    var8_9 = var2_3.getQueryParameter((String)var8_9);
                    if (var8_9 != null) {
                        var9_11 = IFissionProvider.class;
                        var10_12 = new Object[]{};
                        var9_11 = TheRouter.d(var9_11, var10_12);
                        if ((var9_11 = (IFissionProvider)var9_11) != null) {
                            var9_11.a((String)var8_9);
                        }
                    }
                    ** GOTO lbl40
                }
                catch (Exception var8_10) {}
                {
                    var8_10.printStackTrace();
lbl40:
                    // 3 sources

                    var8_9 = h.a;
                    var8_9.i((String)var1_1, var6_7 /* !! */ );
                    var1_1 = yg.b.a;
                    var6_7 /* !! */  = "X-UtmSource";
                    var8_9 = var8_9.b();
                    var1_1.b(var6_7 /* !! */ , (String)var8_9);
                    var1_1 = com.transsion.baselib.helper.b.a;
                    var1_1 = var1_1.g((Uri)var2_3);
                    if (var1_1 != null) {
                        var11_13 = var1_1.getBooleanQueryParameter(var5_6, false);
                        var1_1 = k.m((Uri)var1_1);
                        var1_1 = var1_1.z(var5_6, var11_13);
                        var2_3 = new d$c(var4_5);
                        var1_1.u(var3_4, (bg.c)var2_3);
                        return;
                    }
                    if (var4_5 == null) return;
                    var4_5.invoke();
                    return;
                }
            }
        }
        var1_2.printStackTrace();
    }

    private final void m(Context context, boolean bl) {
        Intent intent = new Intent(context, SplashActivity.class);
        String string2 = "deeplink";
        intent.putExtra("from", string2);
        String string3 = "without_ad";
        intent.putExtra(string3, bl);
        boolean bl2 = context instanceof Activity;
        if (!bl2) {
            int n8 = 0x10000000;
            intent.addFlags(n8);
        }
        context.startActivity(intent);
    }

    public final void i(Context context, Uri object, Function0 function0) {
        boolean bl;
        Intrinsics.h(context, "context");
        Intrinsics.h(object, "uri");
        Intrinsics.h(function0, "onArrival");
        String string2 = "withoutMain";
        boolean bl2 = ((Uri)object).getBooleanQueryParameter(string2, false);
        String string3 = "withoutAd";
        boolean bl3 = ((Uri)object).getBooleanQueryParameter(string3, false);
        b b9 = com.transsion.subroom.deeplink.b.a;
        String string4 = "skipTwiceBack";
        boolean bl4 = ((Uri)object).getBooleanQueryParameter(string4, false);
        b9.b(bl4);
        h h9 = h.a;
        h9.k((Uri)object);
        this.c = object;
        if (bl3) {
            object = hi.b.a;
            ((hi.b)object).b();
        }
        if (bl = this.k()) {
            if (bl2) {
                this.g(context, function0);
            } else {
                object = this.b();
                ((Application)object).registerActivityLifecycleCallbacks(this);
                this.m(context, bl3);
                function0.invoke();
            }
        } else {
            this.g(context, function0);
        }
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.h(activity, "p0");
    }

    public void onActivityDestroyed(Activity activity) {
        Intrinsics.h(activity, "p0");
    }

    public void onActivityPaused(Activity activity) {
        Intrinsics.h(activity, "p0");
    }

    public void onActivityResumed(Activity activity) {
        Object object = "p0";
        Intrinsics.h(activity, (String)object);
        int n8 = activity instanceof MainActivity;
        if (n8 != 0) {
            object = this.b();
            ((Application)object).unregisterActivityLifecycleCallbacks(this);
            n8 = 2;
            try {
                com.transsion.subroom.deeplink.d.h(this, activity, null, n8, null);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Intrinsics.h(activity, "p0");
        Intrinsics.h(bundle, "p1");
    }

    public void onActivityStarted(Activity activity) {
        Intrinsics.h(activity, "p0");
    }

    public void onActivityStopped(Activity activity) {
        Intrinsics.h(activity, "p0");
    }
}

