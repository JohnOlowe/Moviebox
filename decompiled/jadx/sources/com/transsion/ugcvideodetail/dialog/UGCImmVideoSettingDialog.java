package com.transsion.ugcvideodetail.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseViewBindingDialog;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoSettingFragment;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoSettingSubtitleFragment;
import hj.i;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qv.c;

@SourceDebugExtension
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 G2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001HB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J!\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0004J\r\u0010\u0014\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0004R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR0\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R0\u0010*\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\"\"\u0004\b)\u0010$R*\u00102\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010+8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u00106\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010+8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b3\u0010-\u001a\u0004\b4\u0010/\"\u0004\b5\u00101R0\u0010;\u001a\u0010\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b8\u0010 \u001a\u0004\b9\u0010\"\"\u0004\b:\u0010$R0\u0010@\u001a\u0010\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b=\u0010 \u001a\u0004\b>\u0010\"\"\u0004\b?\u0010$R.\u0010F\u001a\u001c\u0012\u0004\u0012\u00020B\u0012\u0006\u0012\u0004\u0018\u00010C\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u00020A8VX\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006I"}, d2 = {"Lcom/transsion/ugcvideodetail/dialog/UGCImmVideoSettingDialog;", "Lcom/transsion/baseui/dialog/BaseViewBindingDialog;", "Lqv/c;", "<init>", "()V", "", "q0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onStart", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "w0", "x0", "Lcom/transsion/ugcvideodetail/fragment/UGCImmVideoSettingFragment;", "d", "Lcom/transsion/ugcvideodetail/fragment/UGCImmVideoSettingFragment;", "settingFragment", "Lcom/transsion/ugcvideodetail/fragment/UGCImmVideoSettingSubtitleFragment;", "e", "Lcom/transsion/ugcvideodetail/fragment/UGCImmVideoSettingSubtitleFragment;", "subtitleFragment", "Lkotlin/Function1;", "", "f", "Lkotlin/jvm/functions/Function1;", "getOnSpeedSelected", "()Lkotlin/jvm/functions/Function1;", "u0", "(Lkotlin/jvm/functions/Function1;)V", "onSpeedSelected", "", "g", "getOnQualitySelected", "t0", "onQualitySelected", "Lkotlin/Function0;", "h", "Lkotlin/jvm/functions/Function0;", "getOnSubtitleClick", "()Lkotlin/jvm/functions/Function0;", "setOnSubtitleClick", "(Lkotlin/jvm/functions/Function0;)V", "onSubtitleClick", "i", "getOnCleanModeClick", "s0", "onCleanModeClick", "", "j", "getOnAutoplayChanged", "r0", "onAutoplayChanged", "Leu/a;", "k", "getOnSubtitleSelected", "v0", "onSubtitleSelected", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "n0", "()Lkotlin/jvm/functions/Function3;", "bindingInflater", "l", "a", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCImmVideoSettingDialog extends BaseViewBindingDialog<c> {

    /* renamed from: l  reason: collision with root package name */
    public static final a f68163l = new a((DefaultConstructorMarker) null);

    /* renamed from: d  reason: collision with root package name */
    private UGCImmVideoSettingFragment f68164d;

    /* renamed from: e  reason: collision with root package name */
    private UGCImmVideoSettingSubtitleFragment f68165e;

    /* renamed from: f  reason: collision with root package name */
    private Function1 f68166f;

    /* renamed from: g  reason: collision with root package name */
    private Function1 f68167g;

    /* renamed from: h  reason: collision with root package name */
    private Function0 f68168h;

    /* renamed from: i  reason: collision with root package name */
    private Function0 f68169i;

    /* renamed from: j  reason: collision with root package name */
    private Function1 f68170j;

    /* renamed from: k  reason: collision with root package name */
    private Function1 f68171k;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UGCImmVideoSettingDialog a() {
            return new UGCImmVideoSettingDialog();
        }

        private a() {
        }
    }

    private final void q0() {
        i.f61672a.r("/ugc_video/immersive_detail", MapsKt.f(TuplesKt.a("dialog_name", "half_screen")));
    }

    /* access modifiers changed from: private */
    public static final Unit y0(UGCImmVideoSettingDialog uGCImmVideoSettingDialog) {
        uGCImmVideoSettingDialog.dismissAllowingStateLoss();
        return Unit.f74408a;
    }

    public Function3 n0() {
        return UGCImmVideoSettingDialog$bindingInflater$1.INSTANCE;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BottomDialogTheme);
        q0();
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        com.google.android.material.bottomsheet.c cVar = new com.google.android.material.bottomsheet.c(requireContext, getTheme());
        Window window = cVar.getWindow();
        if (window != null) {
            window.setWindowAnimations(R$style.BaseBottomDialogAnimation);
        }
        Window window2 = cVar.getWindow();
        if (window2 != null) {
            window2.setGravity(80);
            window2.setDimAmount(0.0f);
            WindowManager.LayoutParams attributes = window2.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams();
            }
            attributes.width = -1;
            attributes.height = dk.a.b(470);
            window2.setAttributes(attributes);
        }
        return cVar;
    }

    public void onStart() {
        Dialog dialog;
        Window window;
        super.onStart();
        if (Build.VERSION.SDK_INT >= 29 && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setStatusBarContrastEnforced(false);
            window.setNavigationBarContrastEnforced(false);
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        if (bundle == null) {
            w0();
        }
    }

    public final void r0(Function1 function1) {
        this.f68170j = function1;
    }

    public final void s0(Function0 function0) {
        this.f68169i = function0;
    }

    public final void t0(Function1 function1) {
        this.f68167g = function1;
    }

    public final void u0(Function1 function1) {
        this.f68166f = function1;
    }

    public final void v0(Function1 function1) {
        this.f68171k = function1;
    }

    public final void w0() {
        UGCImmVideoSettingFragment uGCImmVideoSettingFragment;
        FrameLayout frameLayout;
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
        w p11 = childFragmentManager.p();
        Intrinsics.g(p11, "beginTransaction()");
        UGCImmVideoSettingSubtitleFragment uGCImmVideoSettingSubtitleFragment = this.f68165e;
        if (uGCImmVideoSettingSubtitleFragment != null) {
            p11.p(uGCImmVideoSettingSubtitleFragment);
        }
        Fragment k02 = getChildFragmentManager().k0("UGCImmVideoSettingFragment");
        Integer num = null;
        if (k02 instanceof UGCImmVideoSettingFragment) {
            uGCImmVideoSettingFragment = (UGCImmVideoSettingFragment) k02;
        } else {
            uGCImmVideoSettingFragment = null;
        }
        this.f68164d = uGCImmVideoSettingFragment;
        if (uGCImmVideoSettingFragment == null) {
            UGCImmVideoSettingFragment uGCImmVideoSettingFragment2 = new UGCImmVideoSettingFragment();
            uGCImmVideoSettingFragment2.H0(this.f68166f);
            uGCImmVideoSettingFragment2.G0(this.f68167g);
            uGCImmVideoSettingFragment2.I0(this.f68168h);
            uGCImmVideoSettingFragment2.F0(this.f68169i);
            uGCImmVideoSettingFragment2.E0(this.f68170j);
            this.f68164d = uGCImmVideoSettingFragment2;
            c cVar = (c) o0();
            if (!(cVar == null || (frameLayout = cVar.f76793b) == null)) {
                num = Integer.valueOf(frameLayout.getId());
            }
            if (!(num == null || num.intValue() == 0)) {
                int intValue = num.intValue();
                UGCImmVideoSettingFragment uGCImmVideoSettingFragment3 = this.f68164d;
                Intrinsics.e(uGCImmVideoSettingFragment3);
                p11.c(intValue, uGCImmVideoSettingFragment3, "UGCImmVideoSettingFragment");
            }
        } else {
            Intrinsics.e(uGCImmVideoSettingFragment);
            p11.y(uGCImmVideoSettingFragment);
        }
        p11.i();
    }

    public final void x0() {
        UGCImmVideoSettingSubtitleFragment uGCImmVideoSettingSubtitleFragment;
        FrameLayout frameLayout;
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
        w p11 = childFragmentManager.p();
        Intrinsics.g(p11, "beginTransaction()");
        UGCImmVideoSettingFragment uGCImmVideoSettingFragment = this.f68164d;
        if (uGCImmVideoSettingFragment != null) {
            p11.p(uGCImmVideoSettingFragment);
        }
        Fragment k02 = getChildFragmentManager().k0("UGCImmVideoSettingSubtitleFragment");
        Integer num = null;
        if (k02 instanceof UGCImmVideoSettingSubtitleFragment) {
            uGCImmVideoSettingSubtitleFragment = (UGCImmVideoSettingSubtitleFragment) k02;
        } else {
            uGCImmVideoSettingSubtitleFragment = null;
        }
        this.f68165e = uGCImmVideoSettingSubtitleFragment;
        if (uGCImmVideoSettingSubtitleFragment == null) {
            UGCImmVideoSettingSubtitleFragment uGCImmVideoSettingSubtitleFragment2 = new UGCImmVideoSettingSubtitleFragment();
            uGCImmVideoSettingSubtitleFragment2.g0(this.f68171k);
            uGCImmVideoSettingSubtitleFragment2.f0(new i(this));
            this.f68165e = uGCImmVideoSettingSubtitleFragment2;
            c cVar = (c) o0();
            if (!(cVar == null || (frameLayout = cVar.f76793b) == null)) {
                num = Integer.valueOf(frameLayout.getId());
            }
            if (!(num == null || num.intValue() == 0)) {
                int intValue = num.intValue();
                UGCImmVideoSettingSubtitleFragment uGCImmVideoSettingSubtitleFragment3 = this.f68165e;
                Intrinsics.e(uGCImmVideoSettingSubtitleFragment3);
                p11.c(intValue, uGCImmVideoSettingSubtitleFragment3, "UGCImmVideoSettingSubtitleFragment");
            }
        } else {
            Intrinsics.e(uGCImmVideoSettingSubtitleFragment);
            p11.y(uGCImmVideoSettingSubtitleFragment);
        }
        p11.i();
    }
}
