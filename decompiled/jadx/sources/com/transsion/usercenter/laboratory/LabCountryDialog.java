package com.transsion.usercenter.laboratory;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatTextView;
import bh.a;
import com.blankj.utilcode.util.Utils;
import com.mbridge.msdk.MBridgeConstans;
import com.tencent.mmkv.MMKV;
import com.transsion.ad.db.MbAdDatabase;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.widget.EditTextWithClear;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import fw.u;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import uh.b;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR$\u0010&\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/transsion/usercenter/laboratory/LabCountryDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "text", "", "w0", "(Ljava/lang/String;)V", "value", "mcc", "D0", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "v", "onClick", "(Landroid/view/View;)V", "Lki/a;", "c", "Lkotlin/Lazy;", "v0", "()Lki/a;", "localMccDao", "Lfw/u;", "d", "Lfw/u;", "getViewBinding", "()Lfw/u;", "setViewBinding", "(Lfw/u;)V", "viewBinding", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LabCountryDialog extends BaseDialog implements View.OnClickListener {

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f68929c = LazyKt.b(new l());

    /* renamed from: d  reason: collision with root package name */
    private u f68930d;

    public LabCountryDialog() {
        super(R$layout.dialog_lab_country);
    }

    /* access modifiers changed from: private */
    public static final void A0(LabCountryDialog labCountryDialog, View view) {
        String str;
        AppCompatTextView appCompatTextView;
        CharSequence text;
        u uVar = labCountryDialog.f68930d;
        if (uVar == null || (appCompatTextView = uVar.f73561g) == null || (text = appCompatTextView.getText()) == null) {
            str = null;
        } else {
            str = text.toString();
        }
        labCountryDialog.w0(str);
    }

    /* access modifiers changed from: private */
    public static final void B0(LabCountryDialog labCountryDialog, View view) {
        String str;
        AppCompatTextView appCompatTextView;
        CharSequence text;
        u uVar = labCountryDialog.f68930d;
        if (uVar == null || (appCompatTextView = uVar.f73560f) == null || (text = appCompatTextView.getText()) == null) {
            str = null;
        } else {
            str = text.toString();
        }
        labCountryDialog.w0(str);
    }

    /* access modifiers changed from: private */
    public static final void C0(LabCountryDialog labCountryDialog, View view) {
        Toast.makeText(labCountryDialog.getContext(), "reset success", 1).show();
        MMKV c11 = a.f21717a.c();
        if (c11 != null) {
            c11.putString("sp_code", "");
        }
        labCountryDialog.dismiss();
    }

    /* access modifiers changed from: private */
    public final void D0(String str, String str2) {
        Context context = getContext();
        Toast.makeText(context, "set value:" + str + " mcc: \"" + str2 + "\" success", 1).show();
        MMKV c11 = a.f21717a.c();
        if (c11 != null) {
            c11.putString("sp_code", str2);
        }
    }

    /* access modifiers changed from: private */
    public final ki.a v0() {
        return (ki.a) this.f68929c.getValue();
    }

    private final void w0(String str) {
        if (str == null || str.length() == 0) {
            b.f35468a.e("text is null~");
        } else {
            t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new LabCountryDialog$handleMcc$1(this, str, (Continuation<? super LabCountryDialog$handleMcc$1>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final ki.a x0() {
        MbAdDatabase.n nVar = MbAdDatabase.f51428p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return nVar.b(a11).y0();
    }

    /* access modifiers changed from: private */
    public static final void y0(LabCountryDialog labCountryDialog, View view) {
        labCountryDialog.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void z0(LabCountryDialog labCountryDialog, View view) {
        Editable editable;
        EditTextWithClear editTextWithClear;
        u uVar = labCountryDialog.f68930d;
        if (uVar == null || (editTextWithClear = uVar.f73558d) == null) {
            editable = null;
        } else {
            editable = editTextWithClear.getText();
        }
        labCountryDialog.w0(String.valueOf(editable));
    }

    public void onClick(View view) {
        String str;
        Editable editable;
        EditTextWithClear editTextWithClear;
        if (view instanceof AppCompatTextView) {
            str = ((AppCompatTextView) view).getText().toString();
        } else {
            u uVar = this.f68930d;
            if (uVar == null || (editTextWithClear = uVar.f73558d) == null) {
                editable = null;
            } else {
                editable = editTextWithClear.getText();
            }
            str = String.valueOf(editable);
        }
        w0(str);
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
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        this.f68930d = u.a(view);
        MMKV c11 = a.f21717a.c();
        if (c11 != null) {
            str = c11.getString("sp_code", "");
        } else {
            str = null;
        }
        u uVar = this.f68930d;
        if (!(uVar == null || (appCompatTextView6 = uVar.f73559e) == null)) {
            appCompatTextView6.setText(str);
        }
        u uVar2 = this.f68930d;
        if (!(uVar2 == null || (appCompatTextView5 = uVar2.f73556b) == null)) {
            appCompatTextView5.setOnClickListener(new g(this));
        }
        u uVar3 = this.f68930d;
        if (!(uVar3 == null || (appCompatTextView4 = uVar3.f73557c) == null)) {
            appCompatTextView4.setOnClickListener(new h(this));
        }
        u uVar4 = this.f68930d;
        if (!(uVar4 == null || (appCompatTextView3 = uVar4.f73561g) == null)) {
            appCompatTextView3.setOnClickListener(new i(this));
        }
        u uVar5 = this.f68930d;
        if (!(uVar5 == null || (appCompatTextView2 = uVar5.f73560f) == null)) {
            appCompatTextView2.setOnClickListener(new j(this));
        }
        u uVar6 = this.f68930d;
        if (uVar6 != null && (appCompatTextView = uVar6.f73562h) != null) {
            appCompatTextView.setOnClickListener(new k(this));
        }
    }
}
