package com.transsion.member.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import com.blankj.utilcode.util.KeyboardUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.member.R$layout;
import com.transsion.member.R$string;
import com.transsion.member.n0;
import com.transsion.member.y0;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import uh.b;
import wm.j;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u00020\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u001e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001b\u0010*\u001a\u00020%8BX\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/transsion/member/dialog/MemberPromoCodeDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lkotlin/Function0;", "callBack", "z0", "(Lkotlin/jvm/functions/Function0;)V", "", "msg", "A0", "(Ljava/lang/String;)V", "c", "Lkotlin/jvm/functions/Function0;", "callback", "Lwm/j;", "d", "Lwm/j;", "bind", "Lcom/transsion/member/n0;", "e", "Lkotlin/Lazy;", "t0", "()Lcom/transsion/member/n0;", "promoCodeViewModel", "f", "a", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class MemberPromoCodeDialog extends BaseDialog {

    /* renamed from: f  reason: collision with root package name */
    public static final a f55397f = new a((DefaultConstructorMarker) null);

    /* renamed from: g  reason: collision with root package name */
    public static final int f55398g = 8;

    /* renamed from: c  reason: collision with root package name */
    private Function0 f55399c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public j f55400d;

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f55401e;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MemberPromoCodeDialog a(Function0 function0) {
            Intrinsics.h(function0, "callBack");
            MemberPromoCodeDialog memberPromoCodeDialog = new MemberPromoCodeDialog();
            memberPromoCodeDialog.z0(function0);
            return memberPromoCodeDialog;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MemberPromoCodeDialog f55402a;

        b(MemberPromoCodeDialog memberPromoCodeDialog) {
            this.f55402a = memberPromoCodeDialog;
        }

        public void afterTextChanged(Editable editable) {
            AppCompatEditText appCompatEditText;
            AppCompatEditText appCompatEditText2;
            Intrinsics.h(editable, "s");
            String obj = editable.toString();
            if (!Intrinsics.c(editable.toString(), obj)) {
                j s02 = this.f55402a.f55400d;
                if (!(s02 == null || (appCompatEditText2 = s02.f64082f) == null)) {
                    appCompatEditText2.setText(obj);
                }
                j s03 = this.f55402a.f55400d;
                if (s03 != null && (appCompatEditText = s03.f64082f) != null) {
                    appCompatEditText.setSelection(obj.length());
                }
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            Intrinsics.h(charSequence, "s");
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            ImageView imageView;
            AppCompatEditText appCompatEditText;
            Editable text;
            ImageView imageView2;
            Intrinsics.h(charSequence, "s");
            this.f55402a.A0("");
            j s02 = this.f55402a.f55400d;
            if (s02 == null || (appCompatEditText = s02.f64082f) == null || (text = appCompatEditText.getText()) == null || text.length() == 0) {
                j s03 = this.f55402a.f55400d;
                if (s03 != null && (imageView = s03.f64079c) != null) {
                    jg.c.g(imageView);
                    return;
                }
                return;
            }
            j s04 = this.f55402a.f55400d;
            if (s04 != null && (imageView2 = s04.f64079c) != null) {
                jg.c.k(imageView2);
            }
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f55403a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f55403a = function1;
        }

        public final Function a() {
            return this.f55403a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f55403a.invoke(obj);
        }
    }

    public MemberPromoCodeDialog() {
        super(R$layout.dialog_member_promo_code_layout);
        MemberPromoCodeDialog$special$$inlined$viewModels$default$1 memberPromoCodeDialog$special$$inlined$viewModels$default$1 = new MemberPromoCodeDialog$special$$inlined$viewModels$default$1(this);
        this.f55401e = FragmentViewModelLazyKt.a(this, Reflection.b(n0.class), new MemberPromoCodeDialog$special$$inlined$viewModels$default$2(memberPromoCodeDialog$special$$inlined$viewModels$default$1), new MemberPromoCodeDialog$special$$inlined$viewModels$default$3(memberPromoCodeDialog$special$$inlined$viewModels$default$1, this));
    }

    private final void initView() {
        TextView textView;
        ImageView imageView;
        ImageView imageView2;
        AppCompatEditText appCompatEditText;
        j jVar = this.f55400d;
        if (!(jVar == null || (appCompatEditText = jVar.f64082f) == null)) {
            appCompatEditText.addTextChangedListener(new b(this));
        }
        j jVar2 = this.f55400d;
        if (!(jVar2 == null || (imageView2 = jVar2.f64078b) == null)) {
            imageView2.setOnClickListener(new s(this));
        }
        j jVar3 = this.f55400d;
        if (!(jVar3 == null || (imageView = jVar3.f64079c) == null)) {
            imageView.setOnClickListener(new t(this));
        }
        j jVar4 = this.f55400d;
        if (!(jVar4 == null || (textView = jVar4.f64080d) == null)) {
            textView.setOnClickListener(new u(this));
        }
        t0().e().j(getViewLifecycleOwner(), new c(new v(this)));
    }

    private final n0 t0() {
        return (n0) this.f55401e.getValue();
    }

    /* access modifiers changed from: private */
    public static final void u0(MemberPromoCodeDialog memberPromoCodeDialog, View view) {
        memberPromoCodeDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void v0(MemberPromoCodeDialog memberPromoCodeDialog, View view) {
        AppCompatEditText appCompatEditText;
        j jVar = memberPromoCodeDialog.f55400d;
        if (jVar != null && (appCompatEditText = jVar.f64082f) != null) {
            appCompatEditText.setText("");
        }
    }

    /* access modifiers changed from: private */
    public static final void w0(MemberPromoCodeDialog memberPromoCodeDialog, View view) {
        String str;
        TextView textView;
        AppCompatEditText appCompatEditText;
        Editable text;
        String obj;
        j jVar = memberPromoCodeDialog.f55400d;
        if (jVar == null || (appCompatEditText = jVar.f64082f) == null || (text = appCompatEditText.getText()) == null || (obj = text.toString()) == null || (str = StringsKt.n1(obj).toString()) == null) {
            str = "";
        }
        if (str.length() == 0) {
            String string = memberPromoCodeDialog.getString(R$string.member_promo_code_empty_tips);
            Intrinsics.g(string, "getString(...)");
            memberPromoCodeDialog.A0(string);
            return;
        }
        j jVar2 = memberPromoCodeDialog.f55400d;
        if (!(jVar2 == null || (textView = jVar2.f64080d) == null)) {
            textView.setEnabled(false);
        }
        memberPromoCodeDialog.t0().h(str);
    }

    /* access modifiers changed from: private */
    public static final Unit x0(MemberPromoCodeDialog memberPromoCodeDialog, y0 y0Var) {
        TextView textView;
        if (!y0Var.c()) {
            if (Intrinsics.c(y0Var.a(), "400")) {
                String string = memberPromoCodeDialog.getString(R$string.member_promo_code_error_tips);
                Intrinsics.g(string, "getString(...)");
                memberPromoCodeDialog.A0(string);
            } else {
                h.f33286a.k(com.tn.lib.widget.R$string.error_load_failed);
            }
            j jVar = memberPromoCodeDialog.f55400d;
            if (!(jVar == null || (textView = jVar.f64080d) == null)) {
                textView.setEnabled(true);
            }
        } else if (y0Var.b() == null) {
            String string2 = memberPromoCodeDialog.getString(R$string.member_promo_code_error_tips);
            Intrinsics.g(string2, "getString(...)");
            memberPromoCodeDialog.A0(string2);
        } else {
            Context context = memberPromoCodeDialog.getContext();
            if (context != null) {
                if (y0Var.b().getVipDurationDays() > 0) {
                    b.a aVar = uh.b.f35468a;
                    int i11 = R$layout.claim_succeed_layout;
                    String string3 = context.getString(R$string.member_claimed_succeed_days, new Object[]{Integer.valueOf(y0Var.b().getVipDurationDays())});
                    Intrinsics.g(string3, "getString(...)");
                    b.a.h(aVar, i11, string3, 17, 0, 0, 8, (Object) null);
                } else {
                    h.f33286a.k(R$string.member_enjoy_your_benefits_now);
                }
            }
            memberPromoCodeDialog.dismissAllowingStateLoss();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void y0(AppCompatEditText appCompatEditText) {
        appCompatEditText.requestFocus();
        KeyboardUtils.i(appCompatEditText);
    }

    public final void A0(String str) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        if (str.length() > 0) {
            j jVar = this.f55400d;
            if (!(jVar == null || (textView3 = jVar.f64081e) == null)) {
                textView3.setText(str);
            }
            j jVar2 = this.f55400d;
            if (jVar2 != null && (textView2 = jVar2.f64081e) != null) {
                jg.c.k(textView2);
                return;
            }
            return;
        }
        j jVar3 = this.f55400d;
        if (jVar3 != null && (textView = jVar3.f64081e) != null) {
            jg.c.h(textView);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BottomInputDialogTheme);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        com.google.android.material.bottomsheet.c cVar = new com.google.android.material.bottomsheet.c(requireContext(), getTheme());
        Window window = cVar.getWindow();
        if (window != null) {
            window.setGravity(80);
        }
        cVar.k().U0(3);
        cVar.k().T0(true);
        return cVar;
    }

    public void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.h(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        Function0 function0 = this.f55399c;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public void onStart() {
        AppCompatEditText appCompatEditText;
        super.onStart();
        j jVar = this.f55400d;
        if (jVar != null && (appCompatEditText = jVar.f64082f) != null) {
            appCompatEditText.postDelayed(new r(appCompatEditText), 200);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(true);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(false);
        }
        this.f55400d = j.a(view);
        initView();
    }

    public final void z0(Function0 function0) {
        Intrinsics.h(function0, "callBack");
        this.f55399c = function0;
    }
}
