/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.nativead;

import android.os.Handler;
import android.os.Looper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.nativead.BiddingListManager$a;
import com.transsion.ad.bidding.nativead.BiddingListManager$getDelegate$1$1;
import com.transsion.ad.bidding.nativead.BiddingListManager$insert$1$1;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.bidding.nativead.e;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import oi.a;

public final class BiddingListManager {
    private Map a;
    private n0 b;
    private BiddingNativeManager c;
    private int d;
    private int e;
    private WeakReference f;
    private Function2 g;
    private final List h;
    private boolean i;
    private String j;
    private String k;
    private boolean l;
    private final long m;
    private final Handler n;
    private Runnable o;

    public BiddingListManager() {
        int n8;
        Object object = new LinkedHashMap();
        this.a = object;
        this.d = n8 = -1;
        this.e = n8;
        this.h = object;
        this.j = object = "";
        this.k = object;
        this.l = true;
        this.m = 300L;
        Looper looper = Looper.getMainLooper();
        this.n = object = new Handler(looper);
        this.o = object = new e(this);
    }

    public static /* synthetic */ void a(BiddingListManager biddingListManager) {
        BiddingListManager.n(biddingListManager);
    }

    public static final /* synthetic */ BiddingNativeManager b(BiddingListManager biddingListManager) {
        return biddingListManager.c;
    }

    public static final /* synthetic */ Map c(BiddingListManager biddingListManager) {
        return biddingListManager.a;
    }

    public static final /* synthetic */ String d(BiddingListManager biddingListManager) {
        return biddingListManager.j;
    }

    public static final /* synthetic */ String e(BiddingListManager biddingListManager) {
        return biddingListManager.k;
    }

    public static final /* synthetic */ int f(BiddingListManager biddingListManager) {
        return biddingListManager.u();
    }

    public static final /* synthetic */ int g(BiddingListManager biddingListManager) {
        return biddingListManager.v();
    }

    public static final /* synthetic */ void h(BiddingListManager biddingListManager) {
        biddingListManager.w();
    }

    public static final /* synthetic */ boolean i(BiddingListManager biddingListManager) {
        return biddingListManager.l;
    }

    public static final /* synthetic */ boolean j(BiddingListManager biddingListManager) {
        return biddingListManager.i;
    }

    public static final /* synthetic */ void k(BiddingListManager biddingListManager) {
        biddingListManager.x();
    }

    public static final /* synthetic */ void l(BiddingListManager biddingListManager, BiddingNativeManager biddingNativeManager) {
        biddingListManager.c = biddingNativeManager;
    }

    public static final /* synthetic */ void m(BiddingListManager biddingListManager, boolean bl) {
        biddingListManager.i = bl;
    }

    private static final void n(BiddingListManager biddingListManager) {
        biddingListManager.q();
    }

    private final String p() {
        String string2 = BiddingListManager.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final void q() {
        Object object = this.c;
        String string2 = null;
        if ((object = object != null ? ((AbsAdBidding)object).n0() : null) != null) {
            this.w();
            return;
        }
        object = this.c;
        if (object != null) {
            object = oi.a.a;
            string2 = this.p();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> null != delegate");
            string2 = stringBuilder.toString();
            ((a)object).n("ad_n", string2, 3, false);
            return;
        }
        this.c = object = new BiddingNativeManager();
        List list2 = this.h;
        list2.add(object);
        n0 n02 = this.b;
        if (n02 != null) {
            BiddingListManager$getDelegate$1$1 biddingListManager$getDelegate$1$1 = new BiddingListManager$getDelegate$1$1((BiddingNativeManager)object, this, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(n02, null, null, biddingListManager$getDelegate$1$1, n8, null);
        }
    }

    private final int u() {
        com.transsion.ad.scene.a a9 = com.transsion.ad.scene.a.a;
        String string2 = this.j;
        return com.transsion.ad.scene.a.p(a9, string2, 0, 2, null);
    }

    private final int v() {
        com.transsion.ad.scene.a a9 = com.transsion.ad.scene.a.a;
        String string2 = this.j;
        return com.transsion.ad.scene.a.r(a9, string2, 0, 2, null);
    }

    private final void w() {
        Object object = this.c;
        if (object != null) {
            CharSequence charSequence;
            int n8 = this.d + 1;
            int n9 = this.e;
            int n10 = this.v();
            if ((n9 = n8 - n9) < n10) {
                return;
            }
            this.e = n8;
            n0 n02 = this.b;
            n8 = 0;
            if (n02 != null) {
                BiddingListManager$insert$1$1 biddingListManager$insert$1$1 = new BiddingListManager$insert$1$1(this, (BiddingNativeManager)object, null);
                int n11 = 3;
                charSequence = null;
                kotlinx.coroutines.i.d(n02, null, null, biddingListManager$insert$1$1, n11, null);
            }
            object = oi.a.a;
            String string2 = this.p();
            n10 = this.d;
            int n12 = this.e;
            charSequence = new StringBuilder();
            charSequence.append(string2);
            charSequence.append(" --> insert() --> \u89e6\u53d1\u63d2\u5165\u5e7f\u544a --- mLastItemPosition = ");
            charSequence.append(n10);
            charSequence.append(" -- mLastAdPosition = ");
            charSequence.append(n12);
            string2 = charSequence.toString();
            n10 = 3;
            n12 = 0;
            n02 = null;
            charSequence = "ad_n";
            ((a)object).n((String)charSequence, string2, n10, false);
            this.c = null;
        }
    }

    private final void x() {
        Handler handler = this.n;
        Runnable runnable2 = this.o;
        handler.removeCallbacks(runnable2);
        handler = this.n;
        runnable2 = this.o;
        long l8 = this.m;
        handler.postDelayed(runnable2, l8);
    }

    public final void A(n0 n02) {
        this.b = n02;
    }

    public final void B(Map map2) {
        Intrinsics.h(map2, "ctxMap");
        this.a = map2;
    }

    public final void C(boolean bl) {
        this.l = bl;
    }

    public final void D(Function2 function2) {
        this.g = function2;
    }

    public final void E(int n8) {
        this.d = n8;
    }

    public final void F(RecyclerView recyclerView) {
        Object object = new WeakReference(recyclerView);
        this.f = object;
        if (recyclerView != null) {
            object = new BiddingListManager$a(this);
            recyclerView.addOnScrollListener((RecyclerView$r)object);
        }
    }

    public final void G(String string2) {
        Intrinsics.h(string2, "sceneId");
        this.j = string2;
    }

    public final void H(String string2) {
        Intrinsics.h(string2, "sceneSubId");
        this.k = string2;
    }

    public final void o() {
        this.y();
        this.n.removeCallbacksAndMessages(null);
        WeakReference weakReference = this.f;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.g = null;
    }

    public final Function2 r() {
        return this.g;
    }

    public final int s() {
        return this.e;
    }

    public final int t() {
        return this.d;
    }

    public final void y() {
        int n8;
        boolean bl;
        Object object = oi.a.a;
        Object object2 = this.p();
        String string2 = this.j;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> refresh() --> \u8d44\u6e90\u56de\u6536 --> delegateList.forEach{it.destroy()} -- sceneId = ");
        stringBuilder.append(string2);
        object2 = stringBuilder.toString();
        int n9 = 3;
        stringBuilder = null;
        String string3 = "ad_n";
        ((a)object).n(string3, (String)object2, n9, false);
        object = ((Iterable)this.h).iterator();
        while (bl = object.hasNext()) {
            object2 = (BiddingNativeManager)object.next();
            ((BiddingNativeManager)object2).V();
        }
        this.d = n8 = -1;
        this.e = n8;
        object = this.c;
        if (object != null) {
            ((BiddingNativeManager)object).V();
        }
        this.c = null;
    }

    public final void z(Function2 function2) {
        this.g = function2;
    }
}

