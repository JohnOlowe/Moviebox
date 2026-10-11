package com.transsion.member.premium;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import bk.g;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.R$layout;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.member.view.MemberLayoutView;
import com.transsion.memberapi.MemberSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\bJ\u0019\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001c¨\u0006 "}, d2 = {"Lcom/transsion/member/premium/PremiumHalfScreenDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "traceId", "", "w0", "(Ljava/lang/String;)V", "sceneId", "u0", "subjectId", "v0", "pageName", "t0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lbk/g;", "c", "Lbk/g;", "binding", "d", "Ljava/lang/String;", "e", "f", "g", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PremiumHalfScreenDialog extends BaseDialog {

    /* renamed from: c  reason: collision with root package name */
    private g f55537c;

    /* renamed from: d  reason: collision with root package name */
    private String f55538d = "";

    /* renamed from: e  reason: collision with root package name */
    private String f55539e = "";

    /* renamed from: f  reason: collision with root package name */
    private String f55540f = "";

    /* renamed from: g  reason: collision with root package name */
    private String f55541g = "";

    public PremiumHalfScreenDialog() {
        super(R$layout.premium_half_screen_dialog_layout);
    }

    /* access modifiers changed from: private */
    public static final Unit q0(PremiumHalfScreenDialog premiumHalfScreenDialog) {
        premiumHalfScreenDialog.dismissAllowingStateLoss();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit r0(PremiumHalfScreenDialog premiumHalfScreenDialog) {
        premiumHalfScreenDialog.dismissAllowingStateLoss();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void s0(PremiumHalfScreenDialog premiumHalfScreenDialog, View view) {
        premiumHalfScreenDialog.dismissAllowingStateLoss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BaseDialogStyle);
    }

    public void onViewCreated(View view, Bundle bundle) {
        View view2;
        FrameLayout frameLayout;
        Window window;
        Window window2;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(false);
        }
        Dialog dialog3 = getDialog();
        if (!(dialog3 == null || (window2 = dialog3.getWindow()) == null)) {
            window2.setDimAmount(0.0f);
        }
        Dialog dialog4 = getDialog();
        if (!(dialog4 == null || (window = dialog4.getWindow()) == null)) {
            window.setLayout(-1, -1);
        }
        this.f55537c = g.a(view);
        if (getContext() != null) {
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            MemberLayoutView memberLayoutView = new MemberLayoutView(requireContext, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
            String str = this.f55541g;
            String str2 = "";
            if (str == null) {
                str = str2;
            }
            memberLayoutView.setPageName(str);
            String str3 = this.f55539e;
            if (str3 == null) {
                str3 = str2;
            }
            memberLayoutView.setTraceId(str3);
            String str4 = this.f55538d;
            if (str4 == null) {
                str4 = str2;
            }
            memberLayoutView.setSceneId(str4);
            String str5 = this.f55540f;
            if (str5 != null) {
                str2 = str5;
            }
            memberLayoutView.setSubjectId(str2);
            memberLayoutView.setScreenState(0);
            memberLayoutView.init(new l(this), new m(this), MemberSource.SOURCE_STREAM_RESOLUTION_DIALOG, (Function2<? super DialogFragment, ? super String, Unit>) null);
            g gVar = this.f55537c;
            if (!(gVar == null || (frameLayout = gVar.f50347c) == null)) {
                frameLayout.addView(memberLayoutView);
            }
        }
        g gVar2 = this.f55537c;
        if (gVar2 != null && (view2 = gVar2.f50346b) != null) {
            view2.setOnClickListener(new n(this));
        }
    }

    public final void t0(String str) {
        this.f55541g = str;
    }

    public final void u0(String str) {
        this.f55538d = str;
    }

    public final void v0(String str) {
        this.f55540f = str;
    }

    public final void w0(String str) {
        this.f55539e = str;
    }
}
