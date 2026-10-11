package com.transsion.member.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.member.R$layout;
import gk.b;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import wm.m;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0007\u0018\u0000 02\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0014\u0010\u0011J\u001b\u0010\u0017\u001a\u00020\u00002\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u0019\u001a\u00020\u00002\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0015¢\u0006\u0004\b\u0019\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010#R\u0018\u0010*\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010#R\u001e\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010,¨\u00062"}, d2 = {"Lcom/transsion/member/dialog/PayFailedDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "", "text", "y0", "(Ljava/lang/String;)Lcom/transsion/member/dialog/PayFailedDialog;", "u0", "x0", "t0", "Lkotlin/Function0;", "listener", "w0", "(Lkotlin/jvm/functions/Function0;)Lcom/transsion/member/dialog/PayFailedDialog;", "v0", "Lwm/m;", "c", "Lwm/m;", "bind", "", "d", "Z", "closeVisible", "e", "Ljava/lang/String;", "title", "f", "content", "g", "payBtnText", "h", "cancelBtnText", "i", "Lkotlin/jvm/functions/Function0;", "onPayClick", "j", "onCancelClick", "k", "a", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class PayFailedDialog extends BaseDialog {

    /* renamed from: k  reason: collision with root package name */
    public static final a f55417k = new a((DefaultConstructorMarker) null);

    /* renamed from: l  reason: collision with root package name */
    public static final int f55418l = 8;

    /* renamed from: c  reason: collision with root package name */
    private m f55419c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f55420d = true;

    /* renamed from: e  reason: collision with root package name */
    private String f55421e;

    /* renamed from: f  reason: collision with root package name */
    private String f55422f;

    /* renamed from: g  reason: collision with root package name */
    private String f55423g;

    /* renamed from: h  reason: collision with root package name */
    private String f55424h;

    /* renamed from: i  reason: collision with root package name */
    private Function0 f55425i;

    /* renamed from: j  reason: collision with root package name */
    private Function0 f55426j;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PayFailedDialog a() {
            return new PayFailedDialog();
        }

        private a() {
        }
    }

    public PayFailedDialog() {
        super(R$layout.dialog_pay_failed_dialog);
    }

    /* access modifiers changed from: private */
    public static final void q0(PayFailedDialog payFailedDialog, View view) {
        payFailedDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void r0(PayFailedDialog payFailedDialog, View view) {
        payFailedDialog.dismissAllowingStateLoss();
        Function0 function0 = payFailedDialog.f55425i;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* access modifiers changed from: private */
    public static final void s0(PayFailedDialog payFailedDialog, View view) {
        payFailedDialog.dismissAllowingStateLoss();
        Function0 function0 = payFailedDialog.f55426j;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.center_DialogStyle);
        if (bundle != null) {
            dismissAllowingStateLoss();
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.f55419c = null;
    }

    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Window window2;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (!(dialog == null || (window2 = dialog.getWindow()) == null)) {
            window2.setLayout(b.a(280), b.a(234));
        }
        Dialog dialog2 = getDialog();
        if (!(dialog2 == null || (window = dialog2.getWindow()) == null)) {
            window.setGravity(17);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            dialog3.setCancelable(true);
        }
        Dialog dialog4 = getDialog();
        int i11 = 0;
        if (dialog4 != null) {
            dialog4.setCanceledOnTouchOutside(false);
        }
        m a11 = m.a(view);
        this.f55419c = a11;
        if (a11 != null) {
            ImageView imageView = a11.f64123b;
            Intrinsics.g(imageView, "ivClose");
            if (!this.f55420d) {
                i11 = 8;
            }
            imageView.setVisibility(i11);
            a11.f64123b.setOnClickListener(new b0(this));
            String str = this.f55421e;
            if (str != null) {
                a11.f64127f.setText(str);
            }
            String str2 = this.f55422f;
            if (str2 != null) {
                a11.f64126e.setText(str2);
            }
            String str3 = this.f55423g;
            if (str3 != null) {
                a11.f64124c.setText(str3);
            }
            String str4 = this.f55424h;
            if (str4 != null) {
                a11.f64125d.setText(str4);
            }
            a11.f64124c.setOnClickListener(new c0(this));
            a11.f64125d.setOnClickListener(new d0(this));
        }
    }

    public final PayFailedDialog t0(String str) {
        TextView textView;
        this.f55424h = str;
        m mVar = this.f55419c;
        if (!(mVar == null || (textView = mVar.f64125d) == null)) {
            textView.setText(str);
        }
        return this;
    }

    public final PayFailedDialog u0(String str) {
        TextView textView;
        this.f55422f = str;
        m mVar = this.f55419c;
        if (!(mVar == null || (textView = mVar.f64126e) == null)) {
            textView.setText(str);
        }
        return this;
    }

    public final PayFailedDialog v0(Function0 function0) {
        Intrinsics.h(function0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f55426j = function0;
        return this;
    }

    public final PayFailedDialog w0(Function0 function0) {
        Intrinsics.h(function0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f55425i = function0;
        return this;
    }

    public final PayFailedDialog x0(String str) {
        TextView textView;
        this.f55423g = str;
        m mVar = this.f55419c;
        if (!(mVar == null || (textView = mVar.f64124c) == null)) {
            textView.setText(str);
        }
        return this;
    }

    public final PayFailedDialog y0(String str) {
        TextView textView;
        this.f55421e = str;
        m mVar = this.f55419c;
        if (!(mVar == null || (textView = mVar.f64127f) == null)) {
            textView.setText(str);
        }
        return this;
    }
}
