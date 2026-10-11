/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.animation.RotateAnimation;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$style;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.util.o;
import com.transsion.commercialization.R$layout;
import com.transsion.commercialization.pslink.f;
import com.transsion.commercialization.task.AdInterceptDialog$a;
import com.transsion.commercialization.task.AdInterceptDialog$b;
import com.transsion.commercialization.task.AdInterceptDialog$loadNativeAd$1;
import com.transsion.commercialization.task.a;
import com.transsion.commercialization.task.b;
import com.transsion.commercialization.task.c;
import com.transsion.commercialization.task.d;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IMemberApi$a;
import com.transsion.memberapi.MemberSource;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import uh.b$a;

public final class AdInterceptDialog
extends BaseDialog {
    public static final AdInterceptDialog$a n;
    private String c;
    private BiddingNativeManager d;
    private kk.b e;
    private BiddingIntermediateMaterialBean f;
    private Function1 g;
    private boolean h;
    private String i;
    private boolean j;
    private boolean k;
    private int l;
    private final Lazy m;

    static {
        AdInterceptDialog$a adInterceptDialog$a;
        n = adInterceptDialog$a = new AdInterceptDialog$a(null);
    }

    public AdInterceptDialog() {
        int n8 = R$layout.dialog_ad_intercept_layout;
        super(n8);
        Object object = new d(this);
        this.m = object = LazyKt.b((Function0)object);
    }

    private final int A0() {
        return ((Number)this.m.getValue()).intValue();
    }

    private final int B0() {
        Object object = com.transsion.ad.scene.d.a;
        String string2 = "DownloadInterceptDialogNativeScene";
        int n8 = (object = ((com.transsion.ad.scene.d)object).b(string2)) != null && (object = ((JsonObject)object).get(string2 = "changeMax")) != null ? ((JsonElement)object).getAsInt() : 3;
        return n8;
    }

    private final void C0() {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        AdInterceptDialog$loadNativeAd$1 adInterceptDialog$loadNativeAd$1 = new AdInterceptDialog$loadNativeAd$1(this, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, adInterceptDialog$loadNativeAd$1, 3, null);
    }

    private static final int D0(AdInterceptDialog adInterceptDialog) {
        return adInterceptDialog.B0();
    }

    private final void J0() {
        View[] viewArray;
        Object object = this.e;
        if (object != null && (object = ((kk.b)object).e) != null) {
            viewArray = new a(this);
            ((View)object).setOnClickListener((View.OnClickListener)viewArray);
        }
        if ((object = this.e) != null && (object = ((kk.b)object).d) != null) {
            viewArray = new b(this);
            ((View)object).setOnClickListener((View.OnClickListener)viewArray);
        }
        object = o.a;
        viewArray = this.e;
        Object object2 = null;
        TextView textView = viewArray != null ? viewArray.p : null;
        if (viewArray != null) {
            object2 = viewArray.h;
        }
        viewArray = new View[]{textView, object2};
        object2 = new c(this);
        ((o)object).a(viewArray, (View.OnClickListener)object2);
    }

    private static final void K0(AdInterceptDialog adInterceptDialog, View view) {
        adInterceptDialog.dismissAllowingStateLoss();
    }

    private static final void L0(AdInterceptDialog adInterceptDialog, View object) {
        com.transsion.commercialization.pslink.f.a.e();
        object = new Object[]{};
        Object object2 = object = TheRouter.d(IMemberApi.class, object);
        object2 = (IMemberApi)object;
        if (object2 != null) {
            FragmentActivity fragmentActivity = adInterceptDialog.getActivity();
            MemberSource memberSource = MemberSource.SOURCE_AD_DIALOG;
            AdInterceptDialog$b adInterceptDialog$b = new AdInterceptDialog$b(adInterceptDialog);
            int n8 = 24;
            IMemberApi$a.c((IMemberApi)object2, fragmentActivity, memberSource, adInterceptDialog$b, false, null, n8, null);
        }
    }

    private static final void M0(AdInterceptDialog adInterceptDialog, View object) {
        int n8 = adInterceptDialog.k;
        if (n8 != 0) {
            return;
        }
        object = com.transsion.commercialization.pslink.f.a;
        ((f)object).d();
        adInterceptDialog.l = n8 = adInterceptDialog.l + 1;
        int n9 = adInterceptDialog.A0();
        if (n8 >= n9) {
            n8 = 0;
            object = null;
            adInterceptDialog.j = false;
            adInterceptDialog.E0();
        } else {
            adInterceptDialog.Q0();
        }
    }

    private final void O0() {
        boolean bl = this.j;
        if (!bl) {
            return;
        }
        b$a b$a = uh.b.a;
        int n8 = R$layout.download_toast_layout;
        int n9 = a0.a(66.0f);
        b$a.h(b$a, n8, "+1 download granted", 80, 0, n9, 8, null);
    }

    private final void P0() {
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
        if (object != null && (object = ((kk.b)object).h) != null) {
            ((View)object).startAnimation(rotateAnimation);
        }
    }

    private final void Q0() {
        this.k = true;
        this.P0();
        this.C0();
    }

    private final void R0() {
        this.k = false;
        this.z0();
    }

    public static /* synthetic */ void n0(AdInterceptDialog adInterceptDialog, View view) {
        AdInterceptDialog.L0(adInterceptDialog, view);
    }

    public static /* synthetic */ int o0(AdInterceptDialog adInterceptDialog) {
        return AdInterceptDialog.D0(adInterceptDialog);
    }

    public static /* synthetic */ void p0(AdInterceptDialog adInterceptDialog, View view) {
        AdInterceptDialog.K0(adInterceptDialog, view);
    }

    public static /* synthetic */ void q0(AdInterceptDialog adInterceptDialog, View view) {
        AdInterceptDialog.M0(adInterceptDialog, view);
    }

    public static final /* synthetic */ void r0(AdInterceptDialog adInterceptDialog) {
        adInterceptDialog.y0();
    }

    public static final /* synthetic */ String s0(AdInterceptDialog adInterceptDialog) {
        return adInterceptDialog.c;
    }

    public static final /* synthetic */ BiddingNativeManager t0(AdInterceptDialog adInterceptDialog) {
        return adInterceptDialog.d;
    }

    public static final /* synthetic */ void u0(AdInterceptDialog adInterceptDialog, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        adInterceptDialog.f = biddingIntermediateMaterialBean;
    }

    public static final /* synthetic */ void v0(AdInterceptDialog adInterceptDialog, BiddingNativeManager biddingNativeManager) {
        adInterceptDialog.d = biddingNativeManager;
    }

    public static final /* synthetic */ void w0(AdInterceptDialog adInterceptDialog, boolean bl) {
        adInterceptDialog.h = bl;
    }

    public static final /* synthetic */ void x0(AdInterceptDialog adInterceptDialog) {
        adInterceptDialog.R0();
    }

    private final void y0() {
        Object object = this.getContext();
        if (object != null) {
            Object object2 = cy.b.a;
            Object object3 = this.d;
            object3 = object3 != null ? ((AbsAdBidding)object3).getSceneId() : null;
            object = ((cy.b)object2).a((Context)object, (String)object3);
            object2 = this.e;
            if (object2 != null && (object2 = ((kk.b)object2).j) != null) {
                object3 = this.d;
                BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.f;
                ((NativeWrapperAdView)object2).bindNativeView((BiddingNativeManager)object3, (r)object, biddingIntermediateMaterialBean);
            }
        }
    }

    private final void z0() {
        Object object = this.e;
        if (object != null && (object = ((kk.b)object).h) != null) {
            ((View)object).clearAnimation();
        }
    }

    public final void E0() {
        this.h = true;
        this.dismissAllowingStateLoss();
        this.O0();
    }

    public final AdInterceptDialog F0(BiddingNativeManager biddingNativeManager, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        this.d = biddingNativeManager;
        this.f = biddingIntermediateMaterialBean;
        return this;
    }

    public final AdInterceptDialog G0(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.g = function1;
        return this;
    }

    public final AdInterceptDialog H0(boolean bl) {
        this.j = bl ^= true;
        return this;
    }

    public final AdInterceptDialog I0(String string2) {
        this.c = string2;
        return this;
    }

    public final AdInterceptDialog N0(String string2) {
        this.i = string2;
        return this;
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        int n8 = R$style.BaseDialogStyle;
        this.setStyle(0, n8);
        Object object2 = com.transsion.commercialization.pslink.a.a;
        String string2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onCreate() --> \u89c2\u770b\u5e7f\u544a\u5f39\u7a97");
        string2 = stringBuilder.toString();
        ((com.transsion.commercialization.pslink.a)object2).a(string2);
        if (object != null && (object = ((BaseBundle)object).getString((String)(object2 = "memberPrice"))) != null) {
            this.i = object;
        }
    }

    public void onDismiss(DialogInterface object) {
        boolean bl;
        Object object2 = "dialog";
        Intrinsics.h(object, (String)object2);
        super.onDismiss((DialogInterface)object);
        object = this.d;
        if (object != null) {
            ((BiddingNativeManager)object).V();
        }
        if (bl = this.h) {
            object = this.g;
            if (object != null) {
                int n8 = 2;
                object2 = n8;
                object = (Unit)object.invoke(object2);
            }
        } else {
            object = this.g;
            if (object != null) {
                int n9 = 1;
                object2 = n9;
                object = (Unit)object.invoke(object2);
            }
        }
        this.z0();
    }

    public void onResume() {
        super.onResume();
        boolean bl = this.h;
        if (bl) {
            this.dismissAllowingStateLoss();
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        String string2 = this.i;
        bundle.putString("memberPrice", string2);
    }

    public void onViewCreated(View object, Bundle object2) {
        boolean bl;
        Intrinsics.h(object, "view");
        super.onViewCreated((View)object, (Bundle)object2);
        int n8 = y.e();
        float f9 = 80.0f;
        int n9 = a0.a(f9);
        n8 -= n9;
        Object[] objectArray = this.getDialog();
        if (objectArray != null && (objectArray = objectArray.getWindow()) != null) {
            int n10 = -2;
            objectArray.setLayout(n8, n10);
        }
        if ((object2 = this.getDialog()) != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            n9 = 17;
            f9 = 2.4E-44f;
            ((Window)object2).setGravity(n9);
        }
        com.transsion.commercialization.pslink.f.a.f();
        this.e = object = kk.b.a((View)object);
        n8 = 0;
        object2 = null;
        objectArray = new Object[]{};
        object = (IMemberApi)TheRouter.d(IMemberApi.class, objectArray);
        if (object != null) {
            bl = object.B();
        } else {
            bl = false;
            object = null;
        }
        if (!bl) {
            object = this.e;
            if (object != null && (object = ((kk.b)object).d) != null) {
                n8 = 8;
                ((View)object).setVisibility(n8);
            }
        } else {
            object = this.e;
            if (object != null && (object = ((kk.b)object).d) != null) {
                ((View)object).setVisibility(0);
            }
        }
        this.J0();
        this.y0();
    }
}

