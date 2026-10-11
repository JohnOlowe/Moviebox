package com.transsion.usercenter.laboratory.developer;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import com.blankj.utilcode.util.ToastUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import fw.q;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qw.b;
import qw.c;
import ti.m;
import ti.p;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00020\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/transsion/usercenter/laboratory/developer/AdDeveloperDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lkotlin/Function0;", "callback", "r0", "(Lkotlin/jvm/functions/Function0;)Lcom/transsion/usercenter/laboratory/developer/AdDeveloperDialog;", "c", "Lkotlin/jvm/functions/Function0;", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class AdDeveloperDialog extends BaseDialog {

    /* renamed from: c  reason: collision with root package name */
    private Function0 f68959c;

    public AdDeveloperDialog() {
        super(R$layout.ad_dialog_developer);
    }

    /* access modifiers changed from: private */
    public static final void p0(AdDeveloperDialog adDeveloperDialog, View view) {
        adDeveloperDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void q0(q qVar, AdDeveloperDialog adDeveloperDialog, View view) {
        String lowerCase = qVar.f73473d.getText().toString().toLowerCase(Locale.ROOT);
        Intrinsics.g(lowerCase, "toLowerCase(...)");
        m mVar = m.f63664a;
        c cVar = c.f76958a;
        if (mVar.d(lowerCase, cVar.a())) {
            Function0 function0 = adDeveloperDialog.f68959c;
            if (function0 != null) {
                function0.invoke();
            }
            cVar.c(p.f63667a.c());
            adDeveloperDialog.dismissAllowingStateLoss();
            return;
        }
        ToastUtils.s("密码错误，请重新输入！", new Object[0]);
        qVar.f73473d.setText("");
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCancelable(false);
        setStyle(0, R$style.BaseDialogStyle);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        q a11 = q.a(view);
        Intrinsics.g(a11, "bind(...)");
        a11.f73471b.setOnClickListener(new qw.a(this));
        a11.f73472c.setOnClickListener(new b(a11, this));
        a11.f73474e.setBoxBackgroundColor(0);
        EditText editText = a11.f73473d;
        Intrinsics.g(editText, "etPwd");
        editText.addTextChangedListener(new a(a11));
    }

    public final AdDeveloperDialog r0(Function0 function0) {
        Intrinsics.h(function0, "callback");
        this.f68959c = function0;
        return this;
    }

    /* compiled from: source */
    public static final class a implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ q f68960a;

        public a(q qVar) {
            this.f68960a = qVar;
        }

        public void afterTextChanged(Editable editable) {
            Editable text = this.f68960a.f73473d.getText();
            if (text == null || text.length() == 0) {
                this.f68960a.f73474e.setErrorEnabled(false);
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
