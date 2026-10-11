package com.transsion.commercialization.task;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.animation.RotateAnimation;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$style;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.scene.d;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.util.o;
import com.transsion.commercialization.R$layout;
import com.transsion.commercialization.pslink.f;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberSource;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import uh.b;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u0000 V2\u00020\u0001:\u0001WB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0019\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J!\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ0\u0010$\u001a\u00020\u00002!\u0010#\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u00040\u001f¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00002\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00002\b\u0010*\u001a\u0004\u0018\u00010&¢\u0006\u0004\b+\u0010)J\u0015\u0010.\u001a\u00020\u00002\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J!\u00104\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u0001002\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u0004¢\u0006\u0004\b6\u0010\u0003R\u0018\u00109\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010B\u001a\u0004\u0018\u0001028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010AR&\u0010E\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010H\u001a\u00020,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010J\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u00108R\u0016\u0010L\u001a\u00020,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010GR\u0016\u0010N\u001a\u00020,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010GR\u0016\u0010Q\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u001b\u0010U\u001a\u00020\n8BX\u0002¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010\f¨\u0006X"}, d2 = {"Lcom/transsion/commercialization/task/AdInterceptDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "y0", "J0", "Q0", "R0", "C0", "", "B0", "()I", "P0", "z0", "O0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "isFinish", "callback", "G0", "(Lkotlin/jvm/functions/Function1;)Lcom/transsion/commercialization/task/AdInterceptDialog;", "", "mp", "N0", "(Ljava/lang/String;)Lcom/transsion/commercialization/task/AdInterceptDialog;", "genre", "I0", "", "isTask", "H0", "(Z)Lcom/transsion/commercialization/task/AdInterceptDialog;", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "nativeManager", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "maxEcpmObject", "F0", "(Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;)Lcom/transsion/commercialization/task/AdInterceptDialog;", "E0", "c", "Ljava/lang/String;", "mGenre", "d", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "Lkk/b;", "e", "Lkk/b;", "bind", "f", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "adObject", "g", "Lkotlin/jvm/functions/Function1;", "mCallback", "h", "Z", "isReward", "i", "memberPrice", "j", "isShowGrantedToast", "k", "isAdLoading", "l", "I", "curChangeTimes", "m", "Lkotlin/Lazy;", "A0", "maxChangeTimes", "n", "a", "Commercialization_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class AdInterceptDialog extends BaseDialog {

    /* renamed from: n  reason: collision with root package name */
    public static final a f53023n = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public String f53024c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public BiddingNativeManager f53025d;

    /* renamed from: e  reason: collision with root package name */
    private kk.b f53026e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public BiddingIntermediateMaterialBean f53027f;

    /* renamed from: g  reason: collision with root package name */
    private Function1 f53028g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public boolean f53029h;

    /* renamed from: i  reason: collision with root package name */
    private String f53030i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f53031j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f53032k;

    /* renamed from: l  reason: collision with root package name */
    private int f53033l;

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f53034m = LazyKt.b(new d(this));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements zm.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdInterceptDialog f53035a;

        b(AdInterceptDialog adInterceptDialog) {
            this.f53035a = adInterceptDialog;
        }

        public void a() {
            com.transsion.commercialization.pslink.a aVar = com.transsion.commercialization.pslink.a.f53021a;
            String classTag = this.f53035a.getClassTag();
            aVar.a(classTag + " --> startMemberPage() --> onFailed() --> 开通会员失败");
        }

        public void onSuccess() {
            com.transsion.commercialization.pslink.a aVar = com.transsion.commercialization.pslink.a.f53021a;
            String classTag = this.f53035a.getClassTag();
            aVar.a(classTag + " --> startMemberPage() --> onSuccess() --> 开通会员成功，直接下载不需要做任务了");
            this.f53035a.f53029h = true;
            this.f53035a.dismissAllowingStateLoss();
        }
    }

    public AdInterceptDialog() {
        super(R$layout.dialog_ad_intercept_layout);
    }

    private final int A0() {
        return ((Number) this.f53034m.getValue()).intValue();
    }

    private final int B0() {
        JsonElement jsonElement;
        JsonObject b11 = d.f51562a.b("DownloadInterceptDialogNativeScene");
        if (b11 == null || (jsonElement = b11.get("changeMax")) == null) {
            return 3;
        }
        return jsonElement.getAsInt();
    }

    private final void C0() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new AdInterceptDialog$loadNativeAd$1(this, (Continuation<? super AdInterceptDialog$loadNativeAd$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final int D0(AdInterceptDialog adInterceptDialog) {
        return adInterceptDialog.B0();
    }

    private final void J0() {
        TextView textView;
        ConstraintLayout constraintLayout;
        AppCompatImageView appCompatImageView;
        kk.b bVar = this.f53026e;
        if (!(bVar == null || (appCompatImageView = bVar.f62289e) == null)) {
            appCompatImageView.setOnClickListener(new a(this));
        }
        kk.b bVar2 = this.f53026e;
        if (!(bVar2 == null || (constraintLayout = bVar2.f62288d) == null)) {
            constraintLayout.setOnClickListener(new b(this));
        }
        o oVar = o.f52727a;
        kk.b bVar3 = this.f53026e;
        AppCompatImageView appCompatImageView2 = null;
        if (bVar3 != null) {
            textView = bVar3.f62300p;
        } else {
            textView = null;
        }
        if (bVar3 != null) {
            appCompatImageView2 = bVar3.f62292h;
        }
        oVar.a(new View[]{textView, appCompatImageView2}, new c(this));
    }

    /* access modifiers changed from: private */
    public static final void K0(AdInterceptDialog adInterceptDialog, View view) {
        adInterceptDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void L0(AdInterceptDialog adInterceptDialog, View view) {
        f.f53022a.e();
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            IMemberApi.a.c(iMemberApi, adInterceptDialog.getActivity(), MemberSource.SOURCE_AD_DIALOG, new b(adInterceptDialog), false, (String) null, 24, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void M0(AdInterceptDialog adInterceptDialog, View view) {
        if (!adInterceptDialog.f53032k) {
            f.f53022a.d();
            int i11 = adInterceptDialog.f53033l + 1;
            adInterceptDialog.f53033l = i11;
            if (i11 >= adInterceptDialog.A0()) {
                adInterceptDialog.f53031j = false;
                adInterceptDialog.E0();
                return;
            }
            adInterceptDialog.Q0();
        }
    }

    private final void O0() {
        if (this.f53031j) {
            b.a.h(uh.b.f35468a, R$layout.download_toast_layout, "+1 download granted", 80, 0, a0.a(66.0f), 8, (Object) null);
        }
    }

    private final void P0() {
        AppCompatImageView appCompatImageView;
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(1000);
        rotateAnimation.setRepeatCount(-1);
        kk.b bVar = this.f53026e;
        if (bVar != null && (appCompatImageView = bVar.f62292h) != null) {
            appCompatImageView.startAnimation(rotateAnimation);
        }
    }

    private final void Q0() {
        this.f53032k = true;
        P0();
        C0();
    }

    /* access modifiers changed from: private */
    public final void R0() {
        this.f53032k = false;
        z0();
    }

    /* access modifiers changed from: private */
    public final void y0() {
        String str;
        NativeWrapperAdView nativeWrapperAdView;
        Context context = getContext();
        if (context != null) {
            cy.b bVar = cy.b.f72870a;
            BiddingNativeManager biddingNativeManager = this.f53025d;
            if (biddingNativeManager != null) {
                str = biddingNativeManager.getSceneId();
            } else {
                str = null;
            }
            r a11 = bVar.a(context, str);
            kk.b bVar2 = this.f53026e;
            if (bVar2 != null && (nativeWrapperAdView = bVar2.f62294j) != null) {
                nativeWrapperAdView.bindNativeView(this.f53025d, a11, this.f53027f);
            }
        }
    }

    private final void z0() {
        AppCompatImageView appCompatImageView;
        kk.b bVar = this.f53026e;
        if (bVar != null && (appCompatImageView = bVar.f62292h) != null) {
            appCompatImageView.clearAnimation();
        }
    }

    public final void E0() {
        this.f53029h = true;
        dismissAllowingStateLoss();
        O0();
    }

    public final AdInterceptDialog F0(BiddingNativeManager biddingNativeManager, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        this.f53025d = biddingNativeManager;
        this.f53027f = biddingIntermediateMaterialBean;
        return this;
    }

    public final AdInterceptDialog G0(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.f53028g = function1;
        return this;
    }

    public final AdInterceptDialog H0(boolean z10) {
        this.f53031j = !z10;
        return this;
    }

    public final AdInterceptDialog I0(String str) {
        this.f53024c = str;
        return this;
    }

    public final AdInterceptDialog N0(String str) {
        this.f53030i = str;
        return this;
    }

    public void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        setStyle(0, R$style.BaseDialogStyle);
        com.transsion.commercialization.pslink.a aVar = com.transsion.commercialization.pslink.a.f53021a;
        String classTag = getClassTag();
        aVar.a(classTag + " --> onCreate() --> 观看广告弹窗");
        if (bundle != null && (string = bundle.getString("memberPrice")) != null) {
            this.f53030i = string;
        }
    }

    public void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.h(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        BiddingNativeManager biddingNativeManager = this.f53025d;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        if (this.f53029h) {
            Function1 function1 = this.f53028g;
            if (function1 != null) {
                Unit unit = (Unit) function1.invoke(2);
            }
        } else {
            Function1 function12 = this.f53028g;
            if (function12 != null) {
                Unit unit2 = (Unit) function12.invoke(1);
            }
        }
        z0();
    }

    public void onResume() {
        super.onResume();
        if (this.f53029h) {
            dismissAllowingStateLoss();
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putString("memberPrice", this.f53030i);
    }

    public void onViewCreated(View view, Bundle bundle) {
        boolean z10;
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        Window window;
        Window window2;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        int e11 = y.e() - a0.a(80.0f);
        Dialog dialog = getDialog();
        if (!(dialog == null || (window2 = dialog.getWindow()) == null)) {
            window2.setLayout(e11, -2);
        }
        Dialog dialog2 = getDialog();
        if (!(dialog2 == null || (window = dialog2.getWindow()) == null)) {
            window.setGravity(17);
        }
        f.f53022a.f();
        this.f53026e = kk.b.a(view);
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            z10 = iMemberApi.B();
        } else {
            z10 = false;
        }
        if (!z10) {
            kk.b bVar = this.f53026e;
            if (!(bVar == null || (constraintLayout2 = bVar.f62288d) == null)) {
                constraintLayout2.setVisibility(8);
            }
        } else {
            kk.b bVar2 = this.f53026e;
            if (!(bVar2 == null || (constraintLayout = bVar2.f62288d) == null)) {
                constraintLayout.setVisibility(0);
            }
        }
        J0();
        y0();
    }
}
