package com.transsion.transfer.wifi.create;

import android.provider.Settings;
import com.blankj.utilcode.util.Utils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter;
import com.transsion.transfer.wifi.create.adapter.a;
import com.transsion.transfer.wifi.create.adapter.b;
import com.transsion.transfer.wifi.create.adapter.c;
import com.transsion.transfer.wifi.util.WifiUtils;
import com.transsion.transfer.wifi.util.f;
import com.transsion.transfer.wifi.util.g;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;

/* compiled from: source */
public final class WifiCreateManager implements a {

    /* renamed from: a  reason: collision with root package name */
    public static final WifiCreateManager f68017a = new WifiCreateManager();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static a f68018b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static b f68019c;

    /* renamed from: d  reason: collision with root package name */
    private static long f68020d;

    private WifiCreateManager() {
    }

    private final String h() {
        String simpleName = WifiCreateManager.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: private */
    public final b i() {
        if (WifiUtils.f68095a.q()) {
            g gVar = g.f68105a;
            String h11 = h();
            g.b(gVar, h11 + " --> initWifiAdapterWithAndroidVersion() --> wifiManager.isP2pSupported -> P2pWifiAdapter()", false, 2, (Object) null);
            return new P2PWifiAdapter();
        } else if (Settings.System.canWrite(Utils.a().getApplicationContext())) {
            g gVar2 = g.f68105a;
            String h12 = h();
            g.b(gVar2, h12 + " --> initWifiAdapterWithAndroidVersion() --> checkCanWriteSetting(TransBaseApplication.CONTEXT) -> ApWifiAdapter()", false, 2, (Object) null);
            return new a();
        } else {
            g gVar3 = g.f68105a;
            String h13 = h();
            g.b(gVar3, h13 + " --> initWifiAdapterWithAndroidVersion() --> else -> LocalHostWifiAdapter()", false, 2, (Object) null);
            return new c();
        }
    }

    public void a(lv.a aVar, long j11) {
        a aVar2 = f68018b;
        if (aVar2 != null) {
            aVar2.a(aVar, System.currentTimeMillis() - f68020d);
        }
    }

    public void b(int i11, long j11) {
        a aVar = f68018b;
        if (aVar != null) {
            aVar.b(i11, System.currentTimeMillis() - f68020d);
        }
        j();
    }

    public final void g(lv.a aVar, n0 n0Var, a aVar2) {
        Intrinsics.h(aVar, "wifiInfoModel");
        Intrinsics.h(n0Var, "scope");
        Intrinsics.h(aVar2, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        t1 unused = k.d(n0Var, (CoroutineContext) null, (CoroutineStart) null, new WifiCreateManager$createWifi$1(aVar2, aVar, n0Var, (Continuation<? super WifiCreateManager$createWifi$1>) null), 3, (Object) null);
    }

    public final void j() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            f68018b = null;
            g gVar = g.f68105a;
            WifiCreateManager wifiCreateManager = f68017a;
            String h11 = wifiCreateManager.h();
            g.h(gVar, h11 + " --> releaseWifi() --> 发送端开始释放资源", false, 2, (Object) null);
            WifiUtils.f68095a.x();
            kv.a.f75611a.b();
            f.f68102a.c();
            b bVar = f68019c;
            if (bVar != null) {
                bVar.f();
            } else {
                String h12 = wifiCreateManager.h();
                g.b(gVar, h12 + " --> releaseWifi() --> wifiAdapter == null", false, 2, (Object) null);
            }
            f68019c = null;
            obj = Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r32 = Result.m4exceptionOrNullimpl(obj);
        if (r32 != null) {
            g gVar2 = g.f68105a;
            String h13 = f68017a.h();
            g.d(gVar2, h13 + " --> releaseWifi() --> exception = " + r32, false, 2, (Object) null);
        }
    }

    public void onStart() {
        f68020d = System.currentTimeMillis();
        kv.c.f75614a.k();
        a aVar = f68018b;
        if (aVar != null) {
            aVar.onStart();
        }
    }
}
