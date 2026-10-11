/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.pslink;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.blankj.utilcode.util.Utils;
import com.transsion.commercialization.pslink.PsLinkInstallReceiver;
import com.transsion.commercialization.pslink.PsLinkServiceHelper$a;
import com.transsion.commercialization.pslink.PsLinkServiceHelper$register$1$1;
import com.transsion.commercialization.pslink.a;
import com.transsion.commercialization.pslink.b;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import ky.b$a;

public final class PsLinkServiceHelper {
    public static final PsLinkServiceHelper a;
    private static ky.b b;
    private static CopyOnWriteArrayList c;
    private static long d;
    private static final ServiceConnection e;

    static {
        Object object = new PsLinkServiceHelper();
        a = object;
        object = new CopyOnWriteArrayList();
        c = object;
        e = object = new PsLinkServiceHelper$a();
    }

    private PsLinkServiceHelper() {
    }

    public static final /* synthetic */ String a(PsLinkServiceHelper psLinkServiceHelper) {
        return psLinkServiceHelper.j();
    }

    public static final /* synthetic */ long b() {
        return d;
    }

    public static final /* synthetic */ CopyOnWriteArrayList c() {
        return c;
    }

    public static final /* synthetic */ void d(PsLinkServiceHelper psLinkServiceHelper, IBinder iBinder) {
        psLinkServiceHelper.l(iBinder);
    }

    public static final /* synthetic */ void e(long l8) {
        d = l8;
    }

    public static final /* synthetic */ void f(ky.b b9) {
        b = b9;
    }

    private final String j() {
        String string2 = PsLinkServiceHelper.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void l(IBinder object) {
        String string2;
        Object object2;
        block6: {
            Throwable throwable2;
            block5: {
                block4: {
                    block3: {
                        try {
                            object2 = Result.Companion;
                            b = object = b$a.Y0((IBinder)object);
                            if (object == null) break block3;
                            object2 = new PsLinkServiceHelper$register$1$1();
                            string2 = "Moviebox";
                            object.c0((ky.a)object2, string2);
                            object = Unit.a;
                            break block4;
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    object = null;
                }
                object = Result.constructor-impl(object);
                break block6;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object == null) {
            return;
        }
        object2 = com.transsion.commercialization.pslink.a.a;
        string2 = a.j();
        object = Log.getStackTraceString((Throwable)object);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        string2 = " --> register() --> it = ";
        stringBuilder.append(string2);
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        ((a)object2).b((String)object);
    }

    public final void g(b b9) {
        Intrinsics.h(b9, "psLinkCallBackCommon");
        CopyOnWriteArrayList copyOnWriteArrayList = c;
        boolean bl = copyOnWriteArrayList.contains(b9);
        if (!bl) {
            copyOnWriteArrayList = c;
            copyOnWriteArrayList.add(b9);
        }
    }

    public final void h() {
        Object object = b;
        if (object != null) {
            return;
        }
        object = Result.Companion;
        object = com.transsion.commercialization.pslink.a.a;
        Object object2 = a;
        Object object3 = super.j();
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append((String)object3);
        object3 = " --> bindService() --> \u5f00\u59cbbindService .... ";
        ((StringBuilder)object4).append((String)object3);
        object3 = ((StringBuilder)object4).toString();
        ((a)object).a((String)object3);
        object3 = new Intent();
        object4 = "com.transsnet.store";
        Object object5 = "com.transsnet.launcherlib.services.DispenseCommonService";
        ((Intent)object3).setClassName((String)object4, (String)object5);
        object4 = Utils.a();
        object5 = e;
        int n8 = 1;
        boolean bl = ((Context)object4).bindService((Intent)object3, (ServiceConnection)object5, n8);
        object2 = super.j();
        object4 = new StringBuilder();
        ((StringBuilder)object4).append((String)object2);
        object2 = " --> bindService() --> \u5f00\u59cbbindService .... --> isConnect = ";
        ((StringBuilder)object4).append((String)object2);
        ((StringBuilder)object4).append(bl);
        object2 = ((StringBuilder)object4).toString();
        ((a)object).a((String)object2);
        object = Unit.a;
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object != null) {
            object2 = com.transsion.commercialization.pslink.a.a;
            object3 = a.j();
            object = Log.getStackTraceString((Throwable)object);
            object4 = new StringBuilder();
            ((StringBuilder)object4).append((String)object3);
            object3 = " --> bindService() --> ";
            ((StringBuilder)object4).append((String)object3);
            ((StringBuilder)object4).append((String)object);
            object = ((StringBuilder)object4).toString();
            ((a)object2).b((String)object);
        }
        PsLinkInstallReceiver.a.b();
    }

    public final CopyOnWriteArrayList i() {
        return c;
    }

    public final boolean k() {
        boolean bl;
        ky.b b9 = b;
        if (b9 == null) {
            bl = true;
        } else {
            bl = false;
            b9 = null;
        }
        return bl;
    }

    public final void m(b b9) {
        Intrinsics.h(b9, "psLinkCallBackCommon");
        c.remove(b9);
    }
}

