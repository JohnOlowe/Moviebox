/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.animation.RotateAnimation;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hisavana.common.bean.TAdNativeInfo;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$style;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.ad.bidding.icon.BiddingWrapperIconBean;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager$Companion;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.ad.bidding.video.BiddingVideoManager$Companion;
import com.transsion.ad.scene.d;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.util.o;
import com.transsion.commercialization.R$layout;
import com.transsion.commercialization.R$string;
import com.transsion.commercialization.pslink.a;
import com.transsion.commercialization.pslink.f;
import com.transsion.commercialization.task.DownloadInterceptDialog$a;
import com.transsion.commercialization.task.DownloadInterceptDialog$b;
import com.transsion.commercialization.task.DownloadInterceptDialog$c;
import com.transsion.commercialization.task.DownloadInterceptDialog$d;
import com.transsion.commercialization.task.DownloadInterceptDialog$e;
import com.transsion.commercialization.task.DownloadInterceptDialog$loadData$1;
import com.transsion.commercialization.task.DownloadInterceptDialog$loadInterstitialAd$1$1;
import com.transsion.commercialization.task.DownloadInterceptDialog$loadRewardedAd$1$1;
import com.transsion.commercialization.task.DownloadInterceptDialog$onAdRewarded$1;
import com.transsion.commercialization.task.DownloadInterceptDialog$onRewardAdClose$1;
import com.transsion.commercialization.task.DownloadInterceptDialog$onRewardLoadError$1;
import com.transsion.commercialization.task.DownloadInterceptDialog$onRewardShowError$1;
import com.transsion.commercialization.task.DownloadInterceptDialog$onRewardedLoad$1;
import com.transsion.commercialization.task.DownloadInterceptDialog$showInterstitialAd$1$1;
import com.transsion.commercialization.task.DownloadInterceptDialog$showRewardedAd$1$1;
import com.transsion.commercialization.task.g;
import com.transsion.commercialization.task.h;
import com.transsion.commercialization.task.i;
import com.transsion.commercialization.task.j;
import com.transsion.commercialization.task.k;
import com.transsion.commercialization.task.l;
import com.transsion.commercialization.task.n;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IMemberApi$a;
import com.transsion.memberapi.MemberSource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import uh.b;
import uh.b$a;

public final class DownloadInterceptDialog
extends BaseDialog {
    public static final DownloadInterceptDialog$a x;
    private BiddingIconAdManager c;
    private final List d;
    private kk.d e;
    private Function1 f;
    private int g;
    private n h;
    private boolean i;
    private boolean j;
    private final Lazy k;
    private boolean l;
    private boolean m;
    private int n;
    private final Lazy o;
    private final boolean p;
    private final boolean q;
    private String r;
    private BiddingVideoManager s;
    private BiddingInterstitialManager t;
    private boolean u;
    private final di.a v;
    private final DownloadInterceptDialog$d w;

    static {
        DownloadInterceptDialog$a downloadInterceptDialog$a;
        x = downloadInterceptDialog$a = new DownloadInterceptDialog$a(null);
    }

    public DownloadInterceptDialog() {
        int n8 = R$layout.dialog_download_intercept_v2_layout;
        super(n8);
        Object object = new BiddingIconAdManager();
        this.c = object;
        object = new ArrayList();
        this.d = object;
        this.g = n8 = 1;
        Object object2 = new g(this);
        this.k = object2 = LazyKt.b((Function0)object2);
        this.m = n8;
        object2 = new h(this);
        this.o = object2 = LazyKt.b((Function0)object2);
        this.p = n8;
        this.q = n8;
        this.r = "";
        this.v = object = new DownloadInterceptDialog$c(this);
        this.w = object = new DownloadInterceptDialog$d(this);
    }

    public static final /* synthetic */ BiddingInterstitialManager A0(DownloadInterceptDialog downloadInterceptDialog) {
        return downloadInterceptDialog.t;
    }

    private static final void A1(DownloadInterceptDialog downloadInterceptDialog, View view) {
        downloadInterceptDialog.D1();
        com.transsion.commercialization.pslink.f.a.b();
    }

    public static final /* synthetic */ di.a B0(DownloadInterceptDialog downloadInterceptDialog) {
        return downloadInterceptDialog.v;
    }

    private final void B1() {
        Object object;
        int n8 = this.isDetached();
        if (n8 == 0 && (object = this.getActivity()) != null) {
            Object object2;
            object = new ArrayList();
            Object object3 = this.d;
            boolean bl = object3.isEmpty();
            String string2 = null;
            if (!bl) {
                object3 = this.d.get(0);
                object.add(object3);
                object3 = this.d;
                object3.remove(0);
            }
            if (!(bl = object.isEmpty())) {
                this.u1();
                object3 = this.h;
                if (object3 != null) {
                    ((BaseQuickAdapter)object3).n1((Collection)object);
                }
            } else {
                bl = this.m;
                if (bl) {
                    object3 = this.e;
                    if (object3 != null && (object3 = ((kk.d)object3).b) != null) {
                        jg.c.g((View)object3);
                    }
                    if (bl = this.p) {
                        this.Z0();
                    }
                } else {
                    object3 = b.a;
                    object2 = this.e;
                    if (object2 != null && (object2 = ((kk.d)object2).j) != null && (object2 = ((kk.h)object2).c) != null && (object2 = ((View)object2).getContext()) != null) {
                        int n9 = com.tn.lib.widget.R$string.no_more_ad_tips;
                        object2 = ((Context)object2).getString(n9);
                    } else {
                        object2 = null;
                    }
                    ((b$a)object3).e((CharSequence)object2);
                }
            }
            this.m = false;
            this.i = false;
            this.W0();
            object3 = a.a;
            string2 = this.getClassTag();
            n8 = object.size();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append(string2);
            string2 = " --> show() --> \u7ec4\u88c5\u6570\u636e ..... --> excessiveList.size = ";
            ((StringBuilder)object2).append(string2);
            ((StringBuilder)object2).append(n8);
            ((StringBuilder)object2).append(" \u4e00\u6b21\u6570\u636e\u52a0\u8f7d\u7ed3\u675f -- isLoading = false");
            object = ((StringBuilder)object2).toString();
            ((a)object3).b((String)object);
        }
    }

    public static final /* synthetic */ Function1 C0(DownloadInterceptDialog downloadInterceptDialog) {
        return downloadInterceptDialog.f;
    }

    private final void C1() {
        boolean bl = this.j;
        if (bl) {
            return;
        }
        b$a b$a = b.a;
        int n8 = R$layout.download_toast_layout;
        int n9 = a0.a(66.0f);
        b$a.h(b$a, n8, "+1 download granted", 80, 0, n9, 8, null);
    }

    public static final /* synthetic */ DownloadInterceptDialog$d D0(DownloadInterceptDialog downloadInterceptDialog) {
        return downloadInterceptDialog.w;
    }

    private final void D1() {
        String string2 = this.r;
        String string3 = "DownloadInterceptRewarded";
        boolean bl = Intrinsics.c(string2, string3);
        if (bl) {
            this.j1();
        } else {
            string3 = "DownloadInterceptInterstitial";
            boolean bl2 = Intrinsics.c(string2, string3);
            if (bl2) {
                this.i1();
            }
        }
    }

    public static final /* synthetic */ BiddingVideoManager E0(DownloadInterceptDialog downloadInterceptDialog) {
        return downloadInterceptDialog.s;
    }

    private final void E1(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        Context context = this.getContext();
        if (context != null) {
            this.r = "DownloadInterceptInterstitial";
            LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
            DownloadInterceptDialog$showInterstitialAd$1$1 downloadInterceptDialog$showInterstitialAd$1$1 = new DownloadInterceptDialog$showInterstitialAd$1$1(this, context, biddingIntermediateMaterialBean, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, downloadInterceptDialog$showInterstitialAd$1$1, n8, null);
        }
    }

    public static final /* synthetic */ void F0(DownloadInterceptDialog downloadInterceptDialog) {
        downloadInterceptDialog.h1();
    }

    private final void F1(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        Context context = this.getContext();
        if (context != null) {
            this.r = "DownloadInterceptRewarded";
            LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
            DownloadInterceptDialog$showRewardedAd$1$1 downloadInterceptDialog$showRewardedAd$1$1 = new DownloadInterceptDialog$showRewardedAd$1$1(this, context, biddingIntermediateMaterialBean, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, downloadInterceptDialog$showRewardedAd$1$1, n8, null);
        }
    }

    public static final /* synthetic */ void G0(DownloadInterceptDialog downloadInterceptDialog) {
        downloadInterceptDialog.l1();
    }

    private final void G1() {
        RotateAnimation rotateAnimation;
        int n8 = 1;
        float f9 = 0.5f;
        float f10 = 360.0f;
        int n9 = 1;
        float f11 = 0.5f;
        Object object = rotateAnimation;
        rotateAnimation = new RotateAnimation(0.0f, f10, n9, f11, n8, f9);
        long l8 = 1000L;
        rotateAnimation.setDuration(l8);
        int n10 = -1;
        rotateAnimation.setRepeatCount(n10);
        object = this.e;
        if (object != null && (object = ((kk.d)object).g) != null) {
            ((View)object).startAnimation(rotateAnimation);
        }
    }

    public static final /* synthetic */ void H0(DownloadInterceptDialog downloadInterceptDialog) {
        downloadInterceptDialog.m1();
    }

    public static final /* synthetic */ void I0(DownloadInterceptDialog downloadInterceptDialog) {
        downloadInterceptDialog.n1();
    }

    public static final /* synthetic */ void J0(DownloadInterceptDialog downloadInterceptDialog) {
        downloadInterceptDialog.o1();
    }

    public static final /* synthetic */ void K0(DownloadInterceptDialog downloadInterceptDialog) {
        downloadInterceptDialog.p1();
    }

    public static final /* synthetic */ void L0(DownloadInterceptDialog downloadInterceptDialog, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        downloadInterceptDialog.q1(biddingIntermediateMaterialBean);
    }

    public static final /* synthetic */ void M0(DownloadInterceptDialog downloadInterceptDialog) {
        downloadInterceptDialog.r1();
    }

    public static final /* synthetic */ void N0(DownloadInterceptDialog downloadInterceptDialog) {
        downloadInterceptDialog.v1();
    }

    public static final /* synthetic */ void O0(DownloadInterceptDialog downloadInterceptDialog, int n8) {
        downloadInterceptDialog.g = n8;
    }

    public static final /* synthetic */ void P0(DownloadInterceptDialog downloadInterceptDialog, BiddingInterstitialManager biddingInterstitialManager) {
        downloadInterceptDialog.t = biddingInterstitialManager;
    }

    public static final /* synthetic */ void Q0(DownloadInterceptDialog downloadInterceptDialog, boolean bl) {
        downloadInterceptDialog.u = bl;
    }

    public static final /* synthetic */ void R0(DownloadInterceptDialog downloadInterceptDialog, BiddingVideoManager biddingVideoManager) {
        downloadInterceptDialog.s = biddingVideoManager;
    }

    public static final /* synthetic */ void S0(DownloadInterceptDialog downloadInterceptDialog) {
        downloadInterceptDialog.B1();
    }

    public static final /* synthetic */ void T0(DownloadInterceptDialog downloadInterceptDialog) {
        downloadInterceptDialog.C1();
    }

    public static final /* synthetic */ void U0(DownloadInterceptDialog downloadInterceptDialog, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        downloadInterceptDialog.E1(biddingIntermediateMaterialBean);
    }

    public static final /* synthetic */ void V0(DownloadInterceptDialog downloadInterceptDialog, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        downloadInterceptDialog.F1(biddingIntermediateMaterialBean);
    }

    private final void W0() {
        Object object = this.e;
        if (object != null && (object = ((kk.d)object).g) != null) {
            ((View)object).clearAnimation();
        }
    }

    private final void X0() {
        BiddingInterstitialManager biddingInterstitialManager = this.t;
        if (biddingInterstitialManager != null) {
            biddingInterstitialManager.V();
        }
        this.t = null;
    }

    private final void Y0() {
        BiddingVideoManager biddingVideoManager = this.s;
        if (biddingVideoManager != null) {
            biddingVideoManager.V();
        }
        this.s = null;
    }

    private final void Z0() {
        this.g = 3;
        this.dismissAllowingStateLoss();
    }

    private final int a1() {
        Object object = com.transsion.ad.scene.d.a;
        String string2 = "DownloadInterceptRewarded";
        int n8 = (object = ((d)object).b(string2)) != null && (object = ((JsonObject)object).get(string2 = "iconFetchCount")) != null ? ((JsonElement)object).getAsInt() : 10;
        return n8;
    }

    private final int b1() {
        return ((Number)this.k.getValue()).intValue();
    }

    private final int c1() {
        return ((Number)this.o.getValue()).intValue();
    }

    private final int d1() {
        Object object = com.transsion.ad.scene.d.a;
        String string2 = "DownloadInterceptRewarded";
        int n8 = (object = ((d)object).b(string2)) != null && (object = ((JsonObject)object).get(string2 = "maxShowErrorTimes")) != null ? ((JsonElement)object).getAsInt() : 3;
        return n8;
    }

    private static final int e1(DownloadInterceptDialog downloadInterceptDialog) {
        return downloadInterceptDialog.a1();
    }

    private final void f1() {
        Object object = this.e;
        if (object != null && (object = ((kk.d)object).k) != null) {
            Object object2 = this.c;
            Object object3 = new n((BiddingIconAdManager)object2);
            this.h = object3;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object3);
            object2 = this.getActivity();
            object3 = new LinearLayoutManager((Context)object2);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
            object3 = new DownloadInterceptDialog$b();
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object3);
        }
    }

    private final void g1(View object) {
        boolean bl;
        int n8;
        int n9;
        Object object2 = this.getDialog();
        if (object2 != null && (object2 = object2.getWindow()) != null) {
            n9 = -1;
            n8 = -2;
            object2.setLayout(n9, n8);
        }
        if ((object2 = this.getDialog()) != null && (object2 = object2.getWindow()) != null) {
            n9 = 17;
            object2.setGravity(n9);
        }
        object2 = this.getDialog();
        n9 = 0;
        if (object2 != null) {
            object2.setCancelable(false);
        }
        this.e = object = kk.d.a((View)object);
        object2 = new Object[0];
        object = (IMemberApi)TheRouter.d(IMemberApi.class, object2);
        if (object != null) {
            bl = object.B();
        } else {
            bl = false;
            object = null;
        }
        int n10 = 8;
        if (!bl || (bl = this.j)) {
            object = this.e;
            if (object != null && (object = ((kk.d)object).c) != null) {
                ((View)object).setVisibility(n10);
            }
            if ((object = this.e) != null && (object = ((kk.d)object).i) != null) {
                ((View)object).setVisibility(n10);
            }
        }
        if ((object = this.e) != null && (object = ((kk.d)object).j) != null && (object = ((kk.h)object).c) != null) {
            n8 = this.p ? 1 : 0;
            if (n8 != 0) {
                n9 = n10;
            }
            ((View)object).setVisibility(n9);
        }
    }

    private final void h1() {
        boolean bl;
        this.X0();
        Object object = this.e;
        int n8 = 0;
        String string2 = null;
        if (object != null && (object = ((kk.d)object).b) != null && !(bl = jg.c.i((View)object))) {
            this.Z0();
            object = b.a;
            Object object2 = this.e;
            if (object2 != null && (object2 = ((kk.d)object2).j) != null && (object2 = ((kk.h)object2).c) != null && (object2 = ((View)object2).getContext()) != null) {
                n8 = R$string.reward_intercept_skip;
                string2 = ((Context)object2).getString(n8);
            }
            ((b$a)object).e(string2);
        } else {
            object = b.a;
            Object object3 = this.e;
            if (object3 != null && (object3 = ((kk.d)object3).j) != null && (object3 = ((kk.h)object3).c) != null && (object3 = ((View)object3).getContext()) != null) {
                n8 = com.tn.lib.widget.R$string.common_failed;
                string2 = ((Context)object3).getString(n8);
            }
            ((b$a)object).e(string2);
        }
    }

    private final void i1() {
        boolean bl = this.q;
        if (bl) {
            return;
        }
        Context context = this.getContext();
        if (context != null) {
            this.r = "DownloadInterceptInterstitial";
            LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
            DownloadInterceptDialog$loadInterstitialAd$1$1 downloadInterceptDialog$loadInterstitialAd$1$1 = new DownloadInterceptDialog$loadInterstitialAd$1$1(this, context, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, downloadInterceptDialog$loadInterstitialAd$1$1, n8, null);
        }
    }

    private final void j1() {
        boolean bl = this.p;
        if (bl) {
            return;
        }
        Context context = this.getContext();
        if (context != null) {
            this.r = "DownloadInterceptRewarded";
            LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
            DownloadInterceptDialog$loadRewardedAd$1$1 downloadInterceptDialog$loadRewardedAd$1$1 = new DownloadInterceptDialog$loadRewardedAd$1$1(this, context, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, downloadInterceptDialog$loadRewardedAd$1$1, n8, null);
        }
    }

    private static final int k1(DownloadInterceptDialog downloadInterceptDialog) {
        return downloadInterceptDialog.d1();
    }

    private final void l1() {
        LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
        DownloadInterceptDialog$onAdRewarded$1 downloadInterceptDialog$onAdRewarded$1 = new DownloadInterceptDialog$onAdRewarded$1(this, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, downloadInterceptDialog$onAdRewarded$1, 3, null);
    }

    private final void loadData() {
        this.i = true;
        this.G1();
        LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
        DownloadInterceptDialog$loadData$1 downloadInterceptDialog$loadData$1 = new DownloadInterceptDialog$loadData$1(this, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, downloadInterceptDialog$loadData$1, 3, null);
    }

    private final void m1() {
        this.g = 2;
        this.dismissAllowingStateLoss();
        this.C1();
    }

    public static /* synthetic */ int n0(DownloadInterceptDialog downloadInterceptDialog) {
        return DownloadInterceptDialog.e1(downloadInterceptDialog);
    }

    private final void n1() {
        this.l = false;
        LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
        DownloadInterceptDialog$onRewardAdClose$1 downloadInterceptDialog$onRewardAdClose$1 = new DownloadInterceptDialog$onRewardAdClose$1(this, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, downloadInterceptDialog$onRewardAdClose$1, 3, null);
    }

    public static /* synthetic */ void o0(DownloadInterceptDialog downloadInterceptDialog, View view) {
        DownloadInterceptDialog.A1(downloadInterceptDialog, view);
    }

    private final void o1() {
        LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
        DownloadInterceptDialog$onRewardLoadError$1 downloadInterceptDialog$onRewardLoadError$1 = new DownloadInterceptDialog$onRewardLoadError$1(this, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, downloadInterceptDialog$onRewardLoadError$1, 3, null);
    }

    public static /* synthetic */ void p0(DownloadInterceptDialog downloadInterceptDialog, View view) {
        DownloadInterceptDialog.x1(downloadInterceptDialog, view);
    }

    private final void p1() {
        LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
        DownloadInterceptDialog$onRewardShowError$1 downloadInterceptDialog$onRewardShowError$1 = new DownloadInterceptDialog$onRewardShowError$1(this, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, downloadInterceptDialog$onRewardShowError$1, 3, null);
    }

    public static /* synthetic */ void q0(DownloadInterceptDialog downloadInterceptDialog, View view) {
        DownloadInterceptDialog.y1(downloadInterceptDialog, view);
    }

    private final void q1(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
        DownloadInterceptDialog$onRewardedLoad$1 downloadInterceptDialog$onRewardedLoad$1 = new DownloadInterceptDialog$onRewardedLoad$1(this, biddingIntermediateMaterialBean, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, downloadInterceptDialog$onRewardedLoad$1, 3, null);
    }

    public static /* synthetic */ void r0(DownloadInterceptDialog downloadInterceptDialog, View view) {
        DownloadInterceptDialog.z1(downloadInterceptDialog, view);
    }

    private final void r1() {
        this.l = true;
        this.n = 0;
    }

    public static /* synthetic */ int s0(DownloadInterceptDialog downloadInterceptDialog) {
        return DownloadInterceptDialog.k1(downloadInterceptDialog);
    }

    private final void s1() {
        String string2;
        boolean bl = this.q;
        if (bl) {
            return;
        }
        this.r = string2 = "DownloadInterceptInterstitial";
        BiddingInterstitialManager$Companion.b(BiddingInterstitialManager.w, string2, null, 2, null);
    }

    public static final /* synthetic */ void t0(DownloadInterceptDialog downloadInterceptDialog) {
        downloadInterceptDialog.X0();
    }

    private final void t1() {
        String string2;
        boolean bl = this.p;
        if (bl) {
            return;
        }
        this.r = string2 = "DownloadInterceptRewarded";
        BiddingVideoManager$Companion.b(BiddingVideoManager.w, string2, null, 2, null);
    }

    public static final /* synthetic */ void u0(DownloadInterceptDialog downloadInterceptDialog) {
        downloadInterceptDialog.Y0();
    }

    private final void u1() {
        Object object = this.h;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                int n8;
                Object object2 = (BiddingWrapperIconBean)object.next();
                int n9 = ((BiddingWrapperIconBean)object2).getType();
                if (n9 != (n8 = 2) || (object2 = ((BiddingWrapperIconBean)object2).getNativeInfo()) == null) continue;
                ((TAdNativeInfo)object2).release();
            }
        }
    }

    public static final /* synthetic */ BiddingIconAdManager v0(DownloadInterceptDialog downloadInterceptDialog) {
        return downloadInterceptDialog.c;
    }

    private final void v1() {
        int n8;
        Object object = b.a;
        Object object2 = this.e;
        if (object2 != null && (object2 = ((kk.d)object2).j) != null && (object2 = ((kk.h)object2).c) != null && (object2 = ((View)object2).getContext()) != null) {
            int n9 = com.tn.lib.widget.R$string.common_failed;
            object2 = ((Context)object2).getString(n9);
        } else {
            n8 = 0;
            object2 = null;
        }
        ((b$a)object).e((CharSequence)object2);
        int n10 = this.q;
        if (n10 != 0) {
            this.n = n10 = this.n + 1;
            n8 = this.c1();
            if (n10 >= n8 && (object = this.e) != null && (object = ((kk.d)object).b) != null && (n10 = (int)(jg.c.i((View)object) ? 1 : 0)) == 0) {
                this.Z0();
            }
        } else {
            this.Y0();
            this.s1();
        }
    }

    public static final /* synthetic */ int w0(DownloadInterceptDialog downloadInterceptDialog) {
        return downloadInterceptDialog.g;
    }

    private final void w1() {
        int n8;
        TextView textView;
        Object object;
        Object object2 = this.e;
        if (object2 != null && (object2 = ((kk.d)object2).d) != null) {
            object = new i(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = this.e) != null && (object2 = ((kk.d)object2).c) != null) {
            object = new j(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        object2 = com.transsion.baseui.util.o.a;
        object = this.e;
        Object object3 = null;
        if (object != null) {
            textView = object.p;
        } else {
            n8 = 0;
            textView = null;
        }
        if (object != null) {
            object3 = object.g;
        }
        int n9 = 2;
        object = new View[n9];
        object[0] = textView;
        n8 = 1;
        object[n8] = object3;
        object3 = new k(this);
        ((o)object2).a((View[])object, (View.OnClickListener)object3);
        object2 = this.e;
        if (object2 != null && (object2 = ((kk.d)object2).j) != null && (object2 = ((kk.h)object2).c) != null) {
            object = new l(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
    }

    public static final /* synthetic */ int x0(DownloadInterceptDialog downloadInterceptDialog) {
        return downloadInterceptDialog.b1();
    }

    private static final void x1(DownloadInterceptDialog downloadInterceptDialog, View view) {
        downloadInterceptDialog.dismissAllowingStateLoss();
    }

    public static final /* synthetic */ List y0(DownloadInterceptDialog downloadInterceptDialog) {
        return downloadInterceptDialog.d;
    }

    private static final void y1(DownloadInterceptDialog downloadInterceptDialog, View object) {
        com.transsion.commercialization.pslink.f.a.a();
        object = new Object[]{};
        Object object2 = object = TheRouter.d(IMemberApi.class, object);
        object2 = (IMemberApi)object;
        if (object2 != null) {
            FragmentActivity fragmentActivity = downloadInterceptDialog.getActivity();
            MemberSource memberSource = MemberSource.SOURCE_DOWNLOAD_DIALOG;
            DownloadInterceptDialog$e downloadInterceptDialog$e = new DownloadInterceptDialog$e(downloadInterceptDialog);
            int n8 = 24;
            IMemberApi$a.c((IMemberApi)object2, fragmentActivity, memberSource, downloadInterceptDialog$e, false, null, n8, null);
        }
    }

    public static final /* synthetic */ String z0(DownloadInterceptDialog downloadInterceptDialog) {
        return downloadInterceptDialog.r;
    }

    private static final void z1(DownloadInterceptDialog downloadInterceptDialog, View object) {
        boolean bl = downloadInterceptDialog.i;
        if (bl) {
            return;
        }
        com.transsion.commercialization.pslink.f.a.c();
        object = downloadInterceptDialog.d;
        bl = object.isEmpty();
        if (!bl) {
            downloadInterceptDialog.B1();
        } else {
            downloadInterceptDialog.loadData();
        }
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        int n8 = R$style.center_DialogStyle;
        this.setStyle(0, n8);
        object = a.a;
        String string2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onCreate() --> \u4e0b\u8f7d\u5e94\u7528\u5f39\u7a97");
        string2 = stringBuilder.toString();
        ((a)object).a(string2);
    }

    public void onDestroy() {
        super.onDestroy();
        this.u1();
        this.c.I();
        a a9 = a.a;
        String string2 = this.getClassTag();
        boolean bl = this.l;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onDestroy() -> ");
        stringBuilder.append(bl);
        string2 = stringBuilder.toString();
        a9.a(string2);
        boolean bl2 = this.l;
        if (!bl2) {
            this.Y0();
            this.X0();
        }
    }

    public void onDismiss(DialogInterface object) {
        Intrinsics.h(object, "dialog");
        super.onDismiss((DialogInterface)object);
        object = a.a;
        Object object2 = this.getClassTag();
        boolean bl = this.l;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> onDismiss() --> ");
        stringBuilder.append(bl);
        object2 = stringBuilder.toString();
        ((a)object).a((String)object2);
        boolean bl2 = this.l;
        if (!bl2 && (object = this.f) != null) {
            int n8 = this.g;
            object2 = n8;
            object = (Unit)object.invoke(object2);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.t1();
        com.transsion.commercialization.pslink.f.a.g();
        this.g1(view);
        this.f1();
        this.w1();
        this.loadData();
    }
}

