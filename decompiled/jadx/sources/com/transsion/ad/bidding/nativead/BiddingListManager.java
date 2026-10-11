package com.transsion.ad.bidding.nativead;

import android.os.Handler;
import android.os.Looper;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;

/* compiled from: source */
public final class BiddingListManager {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public Map f51357a = new LinkedHashMap();

    /* renamed from: b  reason: collision with root package name */
    private n0 f51358b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public BiddingNativeManager f51359c;

    /* renamed from: d  reason: collision with root package name */
    private int f51360d = -1;

    /* renamed from: e  reason: collision with root package name */
    private int f51361e = -1;

    /* renamed from: f  reason: collision with root package name */
    private WeakReference f51362f;

    /* renamed from: g  reason: collision with root package name */
    private Function2 f51363g;

    /* renamed from: h  reason: collision with root package name */
    private final List f51364h = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f51365i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public String f51366j = "";
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public String f51367k = "";
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public boolean f51368l = true;

    /* renamed from: m  reason: collision with root package name */
    private final long f51369m = 300;

    /* renamed from: n  reason: collision with root package name */
    private final Handler f51370n = new Handler(Looper.getMainLooper());

    /* renamed from: o  reason: collision with root package name */
    private Runnable f51371o = new e(this);

    /* compiled from: source */
    public static final class a extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BiddingListManager f51372a;

        a(BiddingListManager biddingListManager) {
            this.f51372a = biddingListManager;
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            LinearLayoutManager linearLayoutManager;
            Intrinsics.h(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i11);
            if (this.f51372a.f51368l) {
                RecyclerView.m layoutManager = recyclerView.getLayoutManager();
                GridLayoutManager gridLayoutManager = null;
                if (layoutManager instanceof LinearLayoutManager) {
                    linearLayoutManager = (LinearLayoutManager) layoutManager;
                } else {
                    linearLayoutManager = null;
                }
                if (linearLayoutManager != null) {
                    this.f51372a.E(linearLayoutManager.findLastVisibleItemPosition());
                }
                if (layoutManager instanceof GridLayoutManager) {
                    gridLayoutManager = (GridLayoutManager) layoutManager;
                }
                if (gridLayoutManager != null) {
                    this.f51372a.E(gridLayoutManager.findLastVisibleItemPosition());
                }
                if (i11 == 0) {
                    this.f51372a.f51365i = true;
                    if (this.f51372a.t() >= this.f51372a.u() && this.f51372a.s() == -1) {
                        this.f51372a.x();
                    } else if (this.f51372a.t() >= this.f51372a.u() && this.f51372a.t() - this.f51372a.s() >= this.f51372a.v()) {
                        this.f51372a.x();
                    }
                } else {
                    this.f51372a.f51365i = false;
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void n(BiddingListManager biddingListManager) {
        biddingListManager.q();
    }

    private final String p() {
        String simpleName = BiddingListManager.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    private final void q() {
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean;
        BiddingNativeManager biddingNativeManager = this.f51359c;
        if (biddingNativeManager != null) {
            biddingIntermediateMaterialBean = biddingNativeManager.n0();
        } else {
            biddingIntermediateMaterialBean = null;
        }
        if (biddingIntermediateMaterialBean != null) {
            w();
        } else if (this.f51359c != null) {
            oi.a.f62864a.n("ad_n", p() + " --> null != delegate", 3, false);
        } else {
            BiddingNativeManager biddingNativeManager2 = new BiddingNativeManager();
            this.f51359c = biddingNativeManager2;
            this.f51364h.add(biddingNativeManager2);
            n0 n0Var = this.f51358b;
            if (n0Var != null) {
                t1 unused = k.d(n0Var, (CoroutineContext) null, (CoroutineStart) null, new BiddingListManager$getDelegate$1$1(biddingNativeManager2, this, (Continuation<? super BiddingListManager$getDelegate$1$1>) null), 3, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public final int u() {
        return com.transsion.ad.scene.a.p(com.transsion.ad.scene.a.f51559a, this.f51366j, 0, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public final int v() {
        return com.transsion.ad.scene.a.r(com.transsion.ad.scene.a.f51559a, this.f51366j, 0, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void w() {
        BiddingNativeManager biddingNativeManager = this.f51359c;
        if (biddingNativeManager != null) {
            int i11 = this.f51360d + 1;
            if (i11 - this.f51361e >= v()) {
                this.f51361e = i11;
                n0 n0Var = this.f51358b;
                if (n0Var != null) {
                    t1 unused = k.d(n0Var, (CoroutineContext) null, (CoroutineStart) null, new BiddingListManager$insert$1$1(this, biddingNativeManager, (Continuation<? super BiddingListManager$insert$1$1>) null), 3, (Object) null);
                }
                oi.a aVar = oi.a.f62864a;
                String p11 = p();
                int i12 = this.f51360d;
                int i13 = this.f51361e;
                aVar.n("ad_n", p11 + " --> insert() --> 触发插入广告 --- mLastItemPosition = " + i12 + " -- mLastAdPosition = " + i13, 3, false);
                this.f51359c = null;
            }
        }
    }

    /* access modifiers changed from: private */
    public final void x() {
        this.f51370n.removeCallbacks(this.f51371o);
        this.f51370n.postDelayed(this.f51371o, this.f51369m);
    }

    public final void A(n0 n0Var) {
        this.f51358b = n0Var;
    }

    public final void B(Map map) {
        Intrinsics.h(map, "ctxMap");
        this.f51357a = map;
    }

    public final void C(boolean z10) {
        this.f51368l = z10;
    }

    public final void D(Function2 function2) {
        this.f51363g = function2;
    }

    public final void E(int i11) {
        this.f51360d = i11;
    }

    public final void F(RecyclerView recyclerView) {
        this.f51362f = new WeakReference(recyclerView);
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new a(this));
        }
    }

    public final void G(String str) {
        Intrinsics.h(str, "sceneId");
        this.f51366j = str;
    }

    public final void H(String str) {
        Intrinsics.h(str, "sceneSubId");
        this.f51367k = str;
    }

    public final void o() {
        y();
        this.f51370n.removeCallbacksAndMessages((Object) null);
        WeakReference weakReference = this.f51362f;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f51363g = null;
    }

    public final Function2 r() {
        return this.f51363g;
    }

    public final int s() {
        return this.f51361e;
    }

    public final int t() {
        return this.f51360d;
    }

    public final void y() {
        oi.a aVar = oi.a.f62864a;
        String p11 = p();
        String str = this.f51366j;
        aVar.n("ad_n", p11 + " --> refresh() --> 资源回收 --> delegateList.forEach{it.destroy()} -- sceneId = " + str, 3, false);
        for (BiddingNativeManager V : this.f51364h) {
            V.V();
        }
        this.f51360d = -1;
        this.f51361e = -1;
        BiddingNativeManager biddingNativeManager = this.f51359c;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.f51359c = null;
    }

    public final void z(Function2 function2) {
        this.f51363g = function2;
    }
}
