package com.transsion.member.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.a0;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.cloud.tmc.miniapp.utils.toast.ToastStrategy;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.member.R$layout;
import com.transsion.member.R$mipmap;
import com.transsion.member.R$string;
import com.transsion.member.a;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberTaskItem;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.i1;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import wm.h;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0003R$\u0010\u001a\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002XD¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010)¨\u0006-"}, d2 = {"Lcom/transsion/member/dialog/ClaimMemberDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/view/View;", "view", "", "t0", "(Landroid/view/View;)V", "x0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroy", "onStart", "r0", "Lcom/transsion/memberapi/MemberTaskItem;", "c", "Lcom/transsion/memberapi/MemberTaskItem;", "s0", "()Lcom/transsion/memberapi/MemberTaskItem;", "y0", "(Lcom/transsion/memberapi/MemberTaskItem;)V", "info", "", "d", "I", "getMBottomMargin", "()I", "z0", "(I)V", "mBottomMargin", "", "e", "J", "showTime", "Lkotlinx/coroutines/t1;", "f", "Lkotlinx/coroutines/t1;", "dismissJob", "g", "infoJob", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ClaimMemberDialog extends BaseDialog {

    /* renamed from: c  reason: collision with root package name */
    private MemberTaskItem f55353c;

    /* renamed from: d  reason: collision with root package name */
    private int f55354d = a0.a(50.0f);
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final long f55355e = ToastStrategy.LONG_DURATION_TIMEOUT;

    /* renamed from: f  reason: collision with root package name */
    private t1 f55356f;

    /* renamed from: g  reason: collision with root package name */
    private t1 f55357g;

    public ClaimMemberDialog() {
        super(R$layout.dialog_member_claim_layout);
    }

    private final void t0(View view) {
        h a11 = h.a(view);
        Intrinsics.g(a11, "bind(...)");
        a11.f64068d.setOnClickListener(new b(this));
        a11.f64066b.setOnClickListener(new c(this));
        MemberTaskItem memberTaskItem = this.f55353c;
        if (memberTaskItem != null) {
            TextView textView = a11.f64071g;
            String title = memberTaskItem.getTitle();
            String str = "";
            if (title == null) {
                title = str;
            }
            textView.setText(title);
            TextView textView2 = a11.f64070f;
            String subTitle = memberTaskItem.getSubTitle();
            if (subTitle != null) {
                str = subTitle;
            }
            textView2.setText(str);
            TextView textView3 = a11.f64066b;
            String buttonName = memberTaskItem.getButtonName();
            if (buttonName == null) {
                buttonName = getString(R$string.member_claim_now);
                Intrinsics.g(buttonName, "getString(...)");
            }
            textView3.setText(buttonName);
            ((RequestBuilder) ((RequestBuilder) Glide.with(requireContext()).load(memberTaskItem.getIcon()).placeholder(R$mipmap.ic_premium_mask)).error(R$mipmap.ic_premium_mask)).into((ImageView) a11.f64069e);
        }
    }

    /* access modifiers changed from: private */
    public static final void u0(ClaimMemberDialog claimMemberDialog, View view) {
        claimMemberDialog.r0();
    }

    /* access modifiers changed from: private */
    public static final void v0(ClaimMemberDialog claimMemberDialog, View view) {
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            IMemberApi.a.b(iMemberApi, (Function2) null, new d(claimMemberDialog), 1, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit w0(ClaimMemberDialog claimMemberDialog) {
        claimMemberDialog.r0();
        return Unit.f74408a;
    }

    private final void x0() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            Dialog dialog2 = getDialog();
            if (dialog2 != null) {
                dialog2.setCanceledOnTouchOutside(true);
            }
            window.setDimAmount(0.0f);
            window.setLayout(-1, -2);
            window.setGravity(48);
            WindowManager.LayoutParams attributes = window.getAttributes();
            Intrinsics.g(attributes, "getAttributes(...)");
            attributes.flags |= 32;
            window.setAttributes(attributes);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.center_DialogStyle);
    }

    public void onDestroy() {
        super.onDestroy();
        t1 t1Var = this.f55356f;
        if (t1Var != null) {
            t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
        }
        this.f55356f = null;
        t1 t1Var2 = this.f55357g;
        if (t1Var2 != null) {
            t1.a.b(t1Var2, (CancellationException) null, 1, (Object) null);
        }
        this.f55357g = null;
    }

    public void onStart() {
        i1 i1Var;
        try {
            super.onStart();
        } catch (Exception unused) {
            dismiss();
        }
        this.f55356f = k.d(v.a(this), y0.c(), (CoroutineStart) null, new ClaimMemberDialog$onStart$1(this, (Continuation<? super ClaimMemberDialog$onStart$1>) null), 2, (Object) null);
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            i1Var = iMemberApi.d();
        } else {
            i1Var = null;
        }
        this.f55357g = k.d(v.a(this), y0.c(), (CoroutineStart) null, new ClaimMemberDialog$onStart$2(i1Var, this, (Continuation<? super ClaimMemberDialog$onStart$2>) null), 2, (Object) null);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        x0();
        t0(view);
    }

    public final void r0() {
        a aVar = a.f55325a;
        Lifecycle.State b11 = getLifecycle().b();
        aVar.a("ClaimMemberDialog lifecycle:" + b11);
        t1 t1Var = this.f55356f;
        if (t1Var != null) {
            t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
        }
        t1 t1Var2 = this.f55357g;
        if (t1Var2 != null) {
            t1.a.b(t1Var2, (CancellationException) null, 1, (Object) null);
        }
        if (getLifecycle().b().isAtLeast(Lifecycle.State.RESUMED)) {
            try {
                dismiss();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    public final MemberTaskItem s0() {
        return this.f55353c;
    }

    public final void y0(MemberTaskItem memberTaskItem) {
        this.f55353c = memberTaskItem;
    }

    public final void z0(int i11) {
        this.f55354d = i11;
    }
}
