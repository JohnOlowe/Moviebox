/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ad.playeroverlayad;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.transsion.shorttv.ad.AdLoadState;
import com.transsion.shorttv.ad.playeroverlayad.ShortTvPlayerOverlayAdManager$startAutoDestroyTimer$1;
import com.transsion.shorttv.ad.playeroverlayad.a;
import com.transsion.shorttv.ad.playeroverlayad.e;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.t1$a;

public final class ShortTvPlayerOverlayAdManager {
    public static final ShortTvPlayerOverlayAdManager a;
    private static WeakReference b;
    private static ConcurrentHashMap c;
    private static t1 d;
    private static int e;
    private static int f;
    private static boolean g;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        a = concurrentHashMap;
        c = concurrentHashMap = new ConcurrentHashMap();
        f = 3;
    }

    private ShortTvPlayerOverlayAdManager() {
    }

    public static final /* synthetic */ void a(ShortTvPlayerOverlayAdManager shortTvPlayerOverlayAdManager) {
        shortTvPlayerOverlayAdManager.f();
    }

    private final void f() {
        this.j();
    }

    private final boolean g() {
        int n8 = e;
        int n9 = 0;
        if (n8 >= 0 && (n8 = f) >= 0) {
            ConcurrentHashMap concurrentHashMap = c;
            n8 = concurrentHashMap.size();
            int n10 = 1;
            n8 += n10;
            int n11 = g;
            if (n11 == 0) {
                n11 = e;
                if (n11 == 0) {
                    g = n10;
                    n8 = f;
                    if (n8 == 0) {
                        n9 = n10;
                    }
                    return n9 != 0;
                }
                if (n11 == n8) {
                    g = n10;
                    return n10 != 0;
                }
                return false;
            }
            n11 = f;
            if (n11 == 0) {
                return n10 != 0;
            }
            int n12 = e;
            n8 -= n12;
            if ((n8 %= (n11 += n10)) == 0) {
                n9 = n10;
            }
        }
        return n9 != 0;
    }

    private final void h() {
        boolean bl;
        boolean bl2;
        Object object = d;
        if (object != null && (bl2 = object.isActive()) == (bl = true)) {
            return;
        }
        object = b;
        if (object != null) {
            Object object2 = object = ((Reference)object).get();
            object2 = (LifecycleCoroutineScope)object;
            if (object2 != null) {
                bl2 = false;
                ShortTvPlayerOverlayAdManager$startAutoDestroyTimer$1 shortTvPlayerOverlayAdManager$startAutoDestroyTimer$1 = new ShortTvPlayerOverlayAdManager$startAutoDestroyTimer$1(null);
                int n8 = 3;
                d = object = i.d((n0)object2, null, null, shortTvPlayerOverlayAdManager$startAutoDestroyTimer$1, n8, null);
            }
        }
    }

    private final void i() {
        t1 t12 = d;
        if (t12 != null) {
            int n8 = 1;
            t1$a.b(t12, null, n8, null);
        }
        d = null;
    }

    private final void j() {
        boolean bl;
        Object object = c.values();
        Object object2 = "<get-values>(...)";
        Intrinsics.g(object, (String)object2);
        object = ((Iterable)CollectionsKt.R0((Iterable)object)).iterator();
        while (bl = object.hasNext()) {
            long l8;
            int n8;
            AdLoadState adLoadState;
            object2 = (a)object.next();
            Object object3 = ((a)object2).c();
            if (object3 != (adLoadState = AdLoadState.SUCCEED) || (n8 = ((a)object2).e()) != 0 || (object3 = ((a)object2).b()) == null) continue;
            long l9 = ((e)object3).h();
            long l10 = ((Number)(object3 = Long.valueOf(l9))).longValue();
            long l11 = l10 - (l8 = 0L);
            long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
            if (l12 <= 0) {
                n8 = 0;
                object3 = null;
            }
            if (object3 == null) continue;
            l9 = (Long)object3;
            long l13 = System.currentTimeMillis() - l9;
            long l14 = l13 - (l9 = 10000L);
            n8 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
            if (n8 < 0) continue;
            ((a)object2).a();
        }
    }

    public final void b() {
        Object object = ur.a.a;
        int n8 = 4;
        String string2 = "overlay ad manager clear";
        e e9 = null;
        ur.a.g((ur.a)object, "overlay", string2, null, n8, null);
        object = c.values();
        Object object2 = "<get-values>(...)";
        Intrinsics.g(object, (String)object2);
        object = ((Iterable)CollectionsKt.R0((Iterable)object)).iterator();
        while (true) {
            boolean bl = object.hasNext();
            string2 = null;
            if (!bl) break;
            object2 = (a)object.next();
            e9 = ((a)object2).b();
            if (e9 != null) {
                e9.f();
            }
            ((a)object2).f(null);
        }
        c.clear();
        object = b;
        if (object != null) {
            ((Reference)object).clear();
        }
        b = null;
        this.i();
        g = false;
    }

    public final a c(String string2) {
        Intrinsics.h(string2, "key");
        Object object = b;
        if (object != null && (object = (LifecycleCoroutineScope)((Reference)object).get()) != null) {
            Object object2 = ur.a.a;
            int n8 = c.size();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("getAdData, key=");
            charSequence.append(string2);
            charSequence.append(", currentVideoCount=");
            charSequence.append(n8);
            charSequence = charSequence.toString();
            int n9 = 4;
            Object object3 = "overlay";
            ur.a.g((ur.a)object2, (String)object3, (String)charSequence, null, n9, null);
            object2 = (a)c.get(string2);
            if (object2 == null) {
                object2 = new a();
                ((a)object2).h(false);
                object3 = a;
                n8 = super.g() ? 1 : 0;
                if (n8 != 0) {
                    charSequence = "ShortTvPlayerOverlayScene";
                    object3 = new e((String)charSequence, (n0)object);
                    ((a)object2).f((e)object3);
                    boolean bl = true;
                    ((a)object2).h(bl);
                }
                object = c;
                object.put(string2, object2);
            }
            return object2;
        }
        return null;
    }

    public final void d(LifecycleCoroutineScope object) {
        WeakReference<LifecycleCoroutineScope> weakReference;
        Intrinsics.h(object, "scope");
        b = weakReference = new WeakReference<LifecycleCoroutineScope>((LifecycleCoroutineScope)object);
        this.h();
        object = com.transsion.ad.scene.a.a;
        String string2 = "ShortTvPlayerOverlayScene";
        e = ((com.transsion.ad.scene.a)object).o(string2, 0);
        f = ((com.transsion.ad.scene.a)object).q(string2, 3);
    }

    public final void e(String object) {
        Intrinsics.h(object, "key");
        Object object2 = (a)c.get(object);
        if (object2 != null && (object2 = ((a)object2).b()) != null) {
            ((e)object2).j();
        }
        if ((object = (a)((ConcurrentHashMap)(object2 = c)).get(object)) != null) {
            object2 = null;
            ((a)object).i(false);
        }
    }
}

