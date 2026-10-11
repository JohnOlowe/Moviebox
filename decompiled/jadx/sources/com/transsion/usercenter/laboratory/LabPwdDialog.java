package com.transsion.usercenter.laboratory;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import com.blankj.utilcode.util.b0;
import com.blankj.utilcode.util.l;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import fw.a0;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00020\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002XD¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118\u0002XD¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/transsion/usercenter/laboratory/LabPwdDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lkotlin/Function0;", "callback", "r0", "(Lkotlin/jvm/functions/Function0;)Lcom/transsion/usercenter/laboratory/LabPwdDialog;", "", "c", "Ljava/lang/String;", "SALT", "d", "PASSWORD_MD5", "e", "Lkotlin/jvm/functions/Function0;", "f", "a", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class LabPwdDialog extends BaseDialog {

    /* renamed from: f  reason: collision with root package name */
    public static final a f68935f = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private final String f68936c = "-321";

    /* renamed from: d  reason: collision with root package name */
    private final String f68937d = "031A68C3912D796E235A72EE0BF89C16";

    /* renamed from: e  reason: collision with root package name */
    private Function0 f68938e;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public LabPwdDialog() {
        super(R$layout.dialog_lab_pwd);
    }

    /* access modifiers changed from: private */
    public static final void p0(LabPwdDialog labPwdDialog, View view) {
        labPwdDialog.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void q0(a0 a0Var, LabPwdDialog labPwdDialog, View view) {
        String lowerCase = a0Var.f73195d.getText().toString().toLowerCase(Locale.ROOT);
        Intrinsics.g(lowerCase, "toLowerCase(...)");
        String str = labPwdDialog.f68936c;
        if (b0.b(l.b(lowerCase + str), labPwdDialog.f68937d)) {
            com.transsion.baselib.report.launch.b.f1681a.b().putLong("lab_enter_password_time", System.currentTimeMillis());
            Function0 function0 = labPwdDialog.f68938e;
            if (function0 != null) {
                function0.invoke();
            }
            labPwdDialog.dismiss();
            return;
        }
        a0Var.f73196e.setErrorEnabled(true);
        a0Var.f73196e.setError("wrong password");
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCancelable(false);
        setStyle(0, R$style.BaseDialogStyle);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        a0 a11 = a0.a(view);
        Intrinsics.g(a11, "bind(...)");
        a11.f73196e.setHelperText("input password");
        a11.f73193b.setOnClickListener(new e0(this));
        a11.f73194c.setOnClickListener(new f0(a11, this));
        a11.f73196e.setBoxBackgroundColor(0);
        EditText editText = a11.f73195d;
        Intrinsics.g(editText, "etPwd");
        editText.addTextChangedListener(new b(a11));
    }

    public final LabPwdDialog r0(Function0 function0) {
        Intrinsics.h(function0, "callback");
        this.f68938e = function0;
        return this;
    }

    /* compiled from: source */
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a0 f68939a;

        public b(a0 a0Var) {
            this.f68939a = a0Var;
        }

        public void afterTextChanged(Editable editable) {
            Editable text = this.f68939a.f73195d.getText();
            if (text == null || text.length() == 0) {
                this.f68939a.f73196e.setErrorEnabled(false);
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
