package com.transsion.transfer.wifi.connect.adapter;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import com.transsion.transfer.wifi.connect.b;
import com.transsion.transfer.wifi.util.g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import lv.a;

/* compiled from: source */
public abstract class BaseWifiConnectAdapter {

    /* renamed from: a  reason: collision with root package name */
    private n0 f67991a;

    /* renamed from: b  reason: collision with root package name */
    private b f67992b;

    /* renamed from: c  reason: collision with root package name */
    private a f67993c;

    /* renamed from: d  reason: collision with root package name */
    private AppCompatActivity f67994d;

    public static /* synthetic */ void b(BaseWifiConnectAdapter baseWifiConnectAdapter, AppCompatActivity appCompatActivity, a aVar, n0 n0Var, b bVar, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 1) != 0) {
                appCompatActivity = null;
            }
            baseWifiConnectAdapter.a(appCompatActivity, aVar, n0Var, bVar);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: connect");
    }

    public final void a(AppCompatActivity appCompatActivity, a aVar, n0 n0Var, b bVar) {
        this.f67994d = appCompatActivity;
        this.f67993c = aVar;
        this.f67991a = n0Var;
        this.f67992b = bVar;
        if (n0Var != null) {
            t1 unused = k.d(n0Var, (CoroutineContext) null, (CoroutineStart) null, new BaseWifiConnectAdapter$connect$1(this, (Continuation<? super BaseWifiConnectAdapter$connect$1>) null), 3, (Object) null);
        }
    }

    public abstract void c();

    public abstract void d();

    public final String e() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final AppCompatActivity f() {
        return this.f67994d;
    }

    public final n0 g() {
        return this.f67991a;
    }

    public final b h() {
        return this.f67992b;
    }

    public final a i() {
        return this.f67993c;
    }

    public final void j(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        g gVar = g.f68105a;
        String e11 = e();
        g.b(gVar, e11 + " --> " + str, false, 2, (Object) null);
    }

    public final void k() {
        c();
        this.f67991a = null;
        this.f67994d = null;
        this.f67992b = null;
        this.f67993c = null;
    }
}
