package com.transsion.commercialization.pslink;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.component_api_ps.ipc.constants.MiniAppIpcConfig;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import ky.b;

/* compiled from: source */
public final class PsLinkServiceHelper {

    /* renamed from: a  reason: collision with root package name */
    public static final PsLinkServiceHelper f53016a = new PsLinkServiceHelper();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static b f53017b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static CopyOnWriteArrayList f53018c = new CopyOnWriteArrayList();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static long f53019d;

    /* renamed from: e  reason: collision with root package name */
    private static final ServiceConnection f53020e = new a();

    /* compiled from: source */
    public static final class a implements ServiceConnection {
        a() {
        }

        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Intrinsics.h(componentName, "componentName");
            Intrinsics.h(iBinder, "iBinder");
            a aVar = a.f53021a;
            PsLinkServiceHelper psLinkServiceHelper = PsLinkServiceHelper.f53016a;
            String a11 = psLinkServiceHelper.j();
            aVar.a(a11 + " --> onServiceConnected() --> 连接成功 --> componentName = " + componentName);
            psLinkServiceHelper.l(iBinder);
        }

        public void onServiceDisconnected(ComponentName componentName) {
            Intrinsics.h(componentName, "componentName");
            a aVar = a.f53021a;
            String a11 = PsLinkServiceHelper.f53016a.j();
            aVar.b(a11 + " --> onServiceDisconnected() --> 断开连接 --> componentName = " + componentName);
            PsLinkServiceHelper.f53017b = null;
            PsLinkInstallReceiver.f53012a.d();
        }
    }

    private PsLinkServiceHelper() {
    }

    /* access modifiers changed from: private */
    public final String j() {
        String simpleName = PsLinkServiceHelper.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: private */
    public final void l(IBinder iBinder) {
        Object obj;
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            b Y0 = b.a.Y0(iBinder);
            f53017b = Y0;
            if (Y0 != null) {
                Y0.c0(new PsLinkServiceHelper$register$1$1(), "Moviebox");
                unit = Unit.f74408a;
            } else {
                unit = null;
            }
            obj = Result.m1constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r42 = Result.m4exceptionOrNullimpl(obj);
        if (r42 != null) {
            a aVar = a.f53021a;
            String j11 = f53016a.j();
            String stackTraceString = Log.getStackTraceString(r42);
            aVar.b(j11 + " --> register() --> it = " + stackTraceString);
        }
    }

    public final void g(b bVar) {
        Intrinsics.h(bVar, "psLinkCallBackCommon");
        if (!f53018c.contains(bVar)) {
            f53018c.add(bVar);
        }
    }

    public final void h() {
        Object obj;
        if (f53017b == null) {
            try {
                Result.Companion companion = Result.Companion;
                a aVar = a.f53021a;
                PsLinkServiceHelper psLinkServiceHelper = f53016a;
                String j11 = psLinkServiceHelper.j();
                aVar.a(j11 + " --> bindService() --> 开始bindService .... ");
                Intent intent = new Intent();
                intent.setClassName(MiniAppIpcConfig.PALM_STORE_PACKAGE_NAME, "com.transsnet.launcherlib.services.DispenseCommonService");
                boolean bindService = Utils.a().bindService(intent, f53020e, 1);
                String j12 = psLinkServiceHelper.j();
                aVar.a(j12 + " --> bindService() --> 开始bindService .... --> isConnect = " + bindService);
                obj = Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            Throwable r02 = Result.m4exceptionOrNullimpl(obj);
            if (r02 != null) {
                a aVar2 = a.f53021a;
                String j13 = f53016a.j();
                String stackTraceString = Log.getStackTraceString(r02);
                aVar2.b(j13 + " --> bindService() --> " + stackTraceString);
            }
            PsLinkInstallReceiver.f53012a.b();
        }
    }

    public final CopyOnWriteArrayList i() {
        return f53018c;
    }

    public final boolean k() {
        if (f53017b == null) {
            return true;
        }
        return false;
    }

    public final void m(b bVar) {
        Intrinsics.h(bVar, "psLinkCallBackCommon");
        f53018c.remove(bVar);
    }
}
