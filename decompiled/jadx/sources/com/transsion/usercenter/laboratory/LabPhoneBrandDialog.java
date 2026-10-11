package com.transsion.usercenter.laboratory;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatTextView;
import bh.a;
import com.mbridge.msdk.MBridgeConstans;
import com.tencent.mmkv.MMKV;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.widget.EditTextWithClear;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import fw.r;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import uh.b;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u0019\u0010\u000e\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u001e\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/transsion/usercenter/laboratory/LabPhoneBrandDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "text", "", "q0", "(Ljava/lang/String;)V", "value", "u0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "v", "onClick", "(Landroid/view/View;)V", "Lfw/r;", "c", "Lfw/r;", "getViewBinding", "()Lfw/r;", "setViewBinding", "(Lfw/r;)V", "viewBinding", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LabPhoneBrandDialog extends BaseDialog implements View.OnClickListener {

    /* renamed from: c  reason: collision with root package name */
    private r f68934c;

    public LabPhoneBrandDialog() {
        super(R$layout.dialog_lab_brand);
    }

    private final void q0(String str) {
        if (str == null || str.length() == 0) {
            b.f35468a.e("text is null~");
            return;
        }
        u0(str);
        Context context = getContext();
        Toast.makeText(context, "set brand:" + str + " success", 1).show();
        dismiss();
    }

    /* access modifiers changed from: private */
    public static final void r0(LabPhoneBrandDialog labPhoneBrandDialog, View view) {
        labPhoneBrandDialog.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void s0(LabPhoneBrandDialog labPhoneBrandDialog, View view) {
        Editable editable;
        EditTextWithClear editTextWithClear;
        r rVar = labPhoneBrandDialog.f68934c;
        if (rVar == null || (editTextWithClear = rVar.f73503d) == null) {
            editable = null;
        } else {
            editable = editTextWithClear.getText();
        }
        labPhoneBrandDialog.q0(String.valueOf(editable));
        labPhoneBrandDialog.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void t0(LabPhoneBrandDialog labPhoneBrandDialog, View view) {
        Toast.makeText(labPhoneBrandDialog.getContext(), "reset success", 1).show();
        MMKV c11 = a.f21717a.c();
        if (c11 != null) {
            c11.putString("phone_brand", "");
        }
        labPhoneBrandDialog.dismiss();
    }

    private final void u0(String str) {
        MMKV c11 = a.f21717a.c();
        if (c11 != null) {
            c11.putString("phone_brand", str);
        }
    }

    public void onClick(View view) {
        String str;
        if (view instanceof TextView) {
            str = ((TextView) view).getText().toString();
        } else {
            str = "";
        }
        q0(str);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BaseDialogStyle);
    }

    public void onViewCreated(View view, Bundle bundle) {
        String str;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        AppCompatTextView appCompatTextView4;
        AppCompatTextView appCompatTextView5;
        AppCompatTextView appCompatTextView6;
        AppCompatTextView appCompatTextView7;
        AppCompatTextView appCompatTextView8;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        this.f68934c = r.a(view);
        MMKV c11 = a.f21717a.c();
        if (c11 != null) {
            str = c11.getString("phone_brand", "");
        } else {
            str = null;
        }
        r rVar = this.f68934c;
        if (!(rVar == null || (appCompatTextView8 = rVar.f73504e) == null)) {
            appCompatTextView8.setText(str);
        }
        r rVar2 = this.f68934c;
        if (!(rVar2 == null || (appCompatTextView7 = rVar2.f73501b) == null)) {
            appCompatTextView7.setOnClickListener(new b0(this));
        }
        r rVar3 = this.f68934c;
        if (!(rVar3 == null || (appCompatTextView6 = rVar3.f73502c) == null)) {
            appCompatTextView6.setOnClickListener(new c0(this));
        }
        r rVar4 = this.f68934c;
        if (!(rVar4 == null || (appCompatTextView5 = rVar4.f73508i) == null)) {
            appCompatTextView5.setOnClickListener(this);
        }
        r rVar5 = this.f68934c;
        if (!(rVar5 == null || (appCompatTextView4 = rVar5.f73505f) == null)) {
            appCompatTextView4.setOnClickListener(this);
        }
        r rVar6 = this.f68934c;
        if (!(rVar6 == null || (appCompatTextView3 = rVar6.f73506g) == null)) {
            appCompatTextView3.setOnClickListener(this);
        }
        r rVar7 = this.f68934c;
        if (!(rVar7 == null || (appCompatTextView2 = rVar7.f73507h) == null)) {
            appCompatTextView2.setOnClickListener(this);
        }
        r rVar8 = this.f68934c;
        if (rVar8 != null && (appCompatTextView = rVar8.f73509j) != null) {
            appCompatTextView.setOnClickListener(new d0(this));
        }
    }
}
