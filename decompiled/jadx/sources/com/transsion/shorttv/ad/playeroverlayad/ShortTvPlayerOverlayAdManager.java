package com.transsion.shorttv.ad.playeroverlayad;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.transsion.shorttv.ad.AdLoadState;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import ur.a;

/* compiled from: source */
public final class ShortTvPlayerOverlayAdManager {

    /* renamed from: a  reason: collision with root package name */
    public static final ShortTvPlayerOverlayAdManager f64923a = new ShortTvPlayerOverlayAdManager();

    /* renamed from: b  reason: collision with root package name */
    private static WeakReference f64924b;

    /* renamed from: c  reason: collision with root package name */
    private static ConcurrentHashMap f64925c = new ConcurrentHashMap();

    /* renamed from: d  reason: collision with root package name */
    private static t1 f64926d;

    /* renamed from: e  reason: collision with root package name */
    private static int f64927e;

    /* renamed from: f  reason: collision with root package name */
    private static int f64928f = 3;

    /* renamed from: g  reason: collision with root package name */
    private static boolean f64929g;

    private ShortTvPlayerOverlayAdManager() {
    }

    /* access modifiers changed from: private */
    public final void f() {
        j();
    }

    private final boolean g() {
        if (f64927e < 0 || f64928f < 0) {
            return false;
        }
        int size = f64925c.size() + 1;
        if (!f64929g) {
            int i11 = f64927e;
            if (i11 == 0) {
                f64929g = true;
                if (f64928f == 0) {
                    return true;
                }
                return false;
            } else if (i11 != size) {
                return false;
            } else {
                f64929g = true;
                return true;
            }
        } else {
            int i12 = f64928f;
            if (i12 == 0) {
                return true;
            }
            if ((size - f64927e) % (i12 + 1) == 0) {
                return true;
            }
            return false;
        }
    }

    private final void h() {
        WeakReference weakReference;
        LifecycleCoroutineScope lifecycleCoroutineScope;
        t1 t1Var = f64926d;
        if ((t1Var == null || !t1Var.isActive()) && (weakReference = f64924b) != null && (lifecycleCoroutineScope = (LifecycleCoroutineScope) weakReference.get()) != null) {
            f64926d = k.d(lifecycleCoroutineScope, (CoroutineContext) null, (CoroutineStart) null, new ShortTvPlayerOverlayAdManager$startAutoDestroyTimer$1((Continuation<? super ShortTvPlayerOverlayAdManager$startAutoDestroyTimer$1>) null), 3, (Object) null);
        }
    }

    private final void i() {
        t1 t1Var = f64926d;
        if (t1Var != null) {
            t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
        }
        f64926d = null;
    }

    private final void j() {
        e b11;
        Collection values = f64925c.values();
        Intrinsics.g(values, "<get-values>(...)");
        for (a aVar : CollectionsKt.R0(values)) {
            if (aVar.c() == AdLoadState.SUCCEED && !aVar.e() && (b11 = aVar.b()) != null) {
                Long valueOf = Long.valueOf(b11.h());
                if (valueOf.longValue() <= 0) {
                    valueOf = null;
                }
                if (valueOf != null) {
                    if (System.currentTimeMillis() - valueOf.longValue() >= 10000) {
                        aVar.a();
                    }
                }
            }
        }
    }

    public final void b() {
        a.g(a.f77324a, "overlay", "overlay ad manager clear", (String) null, 4, (Object) null);
        Collection values = f64925c.values();
        Intrinsics.g(values, "<get-values>(...)");
        for (a aVar : CollectionsKt.R0(values)) {
            e b11 = aVar.b();
            if (b11 != null) {
                b11.f();
            }
            aVar.f((e) null);
        }
        f64925c.clear();
        WeakReference weakReference = f64924b;
        if (weakReference != null) {
            weakReference.clear();
        }
        f64924b = null;
        i();
        f64929g = false;
    }

    public final a c(String str) {
        LifecycleCoroutineScope lifecycleCoroutineScope;
        Intrinsics.h(str, "key");
        WeakReference weakReference = f64924b;
        if (weakReference == null || (lifecycleCoroutineScope = (LifecycleCoroutineScope) weakReference.get()) == null) {
            return null;
        }
        a aVar = a.f77324a;
        int size = f64925c.size();
        a.g(aVar, "overlay", "getAdData, key=" + str + ", currentVideoCount=" + size, (String) null, 4, (Object) null);
        a aVar2 = (a) f64925c.get(str);
        if (aVar2 == null) {
            aVar2 = new a();
            aVar2.h(false);
            if (f64923a.g()) {
                aVar2.f(new e("ShortTvPlayerOverlayScene", lifecycleCoroutineScope));
                aVar2.h(true);
            }
            f64925c.put(str, aVar2);
        }
        return aVar2;
    }

    public final void d(LifecycleCoroutineScope lifecycleCoroutineScope) {
        Intrinsics.h(lifecycleCoroutineScope, "scope");
        f64924b = new WeakReference(lifecycleCoroutineScope);
        h();
        com.transsion.ad.scene.a aVar = com.transsion.ad.scene.a.f51559a;
        f64927e = aVar.o("ShortTvPlayerOverlayScene", 0);
        f64928f = aVar.q("ShortTvPlayerOverlayScene", 3);
    }

    public final void e(String str) {
        e b11;
        Intrinsics.h(str, "key");
        a aVar = (a) f64925c.get(str);
        if (!(aVar == null || (b11 = aVar.b()) == null)) {
            b11.j();
        }
        a aVar2 = (a) f64925c.get(str);
        if (aVar2 != null) {
            aVar2.i(false);
        }
    }
}
