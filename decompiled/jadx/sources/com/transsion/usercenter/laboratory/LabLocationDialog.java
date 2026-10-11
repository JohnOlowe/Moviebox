package com.transsion.usercenter.laboratory;

import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatTextView;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.dialog.BaseViewBindingDialog;
import com.transsion.baseui.widget.EditTextWithClear;
import com.transsion.usercenter.R$style;
import fw.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\f\u0010\rR.\u0010\u0014\u001a\u001c\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00020\u000e8VX\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/transsion/usercenter/laboratory/LabLocationDialog;", "Lcom/transsion/baseui/dialog/BaseViewBindingDialog;", "Lfw/z;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "", "n0", "()Lkotlin/jvm/functions/Function3;", "bindingInflater", "d", "a", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LabLocationDialog extends BaseViewBindingDialog<z> {

    /* renamed from: d  reason: collision with root package name */
    public static final a f68932d = new a((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final void r0(LabLocationDialog labLocationDialog, View view) {
        String str;
        String str2;
        String str3;
        EditTextWithClear editTextWithClear;
        Editable text;
        EditTextWithClear editTextWithClear2;
        Editable text2;
        EditTextWithClear editTextWithClear3;
        Editable text3;
        EditTextWithClear editTextWithClear4;
        Editable text4;
        z zVar = (z) labLocationDialog.o0();
        String str4 = null;
        if (zVar == null || (editTextWithClear4 = zVar.f73639e) == null || (text4 = editTextWithClear4.getText()) == null) {
            str = null;
        } else {
            str = text4.toString();
        }
        z zVar2 = (z) labLocationDialog.o0();
        if (zVar2 == null || (editTextWithClear3 = zVar2.f73640f) == null || (text3 = editTextWithClear3.getText()) == null) {
            str2 = null;
        } else {
            str2 = text3.toString();
        }
        z zVar3 = (z) labLocationDialog.o0();
        if (zVar3 == null || (editTextWithClear2 = zVar3.f73641g) == null || (text2 = editTextWithClear2.getText()) == null) {
            str3 = null;
        } else {
            str3 = text2.toString();
        }
        z zVar4 = (z) labLocationDialog.o0();
        if (!(zVar4 == null || (editTextWithClear = zVar4.f73638d) == null || (text = editTextWithClear.getText()) == null)) {
            str4 = text.toString();
        }
        if (str == null || str.length() == 0) {
            Toast.makeText(labLocationDialog.getContext(), "lat is empty", 1).show();
        } else if (str2 == null || str2.length() == 0) {
            Toast.makeText(labLocationDialog.getContext(), "lon is empty", 1).show();
        } else if (str3 == null || str3.length() == 0) {
            Toast.makeText(labLocationDialog.getContext(), "name is empty", 1).show();
        } else if (str4 == null || str4.length() == 0) {
            Toast.makeText(labLocationDialog.getContext(), "address is empty", 1).show();
        } else {
            b.f1681a.b().putString("key_lo_mock_test_lab_lat", str + "|" + str2 + "|" + str3 + "|" + str4);
            labLocationDialog.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static final void s0(LabLocationDialog labLocationDialog, View view) {
        EditTextWithClear editTextWithClear;
        EditTextWithClear editTextWithClear2;
        EditTextWithClear editTextWithClear3;
        EditTextWithClear editTextWithClear4;
        b.f1681a.b().putString("key_lo_mock_test_lab_lat", "");
        z zVar = (z) labLocationDialog.o0();
        if (!(zVar == null || (editTextWithClear4 = zVar.f73639e) == null)) {
            editTextWithClear4.setText("");
        }
        z zVar2 = (z) labLocationDialog.o0();
        if (!(zVar2 == null || (editTextWithClear3 = zVar2.f73640f) == null)) {
            editTextWithClear3.setText("");
        }
        z zVar3 = (z) labLocationDialog.o0();
        if (!(zVar3 == null || (editTextWithClear2 = zVar3.f73641g) == null)) {
            editTextWithClear2.setText("");
        }
        z zVar4 = (z) labLocationDialog.o0();
        if (!(zVar4 == null || (editTextWithClear = zVar4.f73638d) == null)) {
            editTextWithClear.setText("");
        }
        labLocationDialog.dismiss();
    }

    public Function3 n0() {
        return LabLocationDialog$bindingInflater$1.INSTANCE;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BaseDialogStyle);
    }

    public void onViewCreated(View view, Bundle bundle) {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        String string = b.f1681a.b().getString("key_lo_mock_test_lab_lat", "");
        if (!(string == null || string.length() == 0 || !StringsKt.c0(string, "|", false, 2, (Object) null))) {
            List S0 = StringsKt.S0(string, new String[]{"|"}, false, 0, 6, (Object) null);
            z zVar = (z) o0();
            if (zVar != null) {
                zVar.f73639e.setText((CharSequence) S0.get(0));
                zVar.f73640f.setText((CharSequence) S0.get(1));
                zVar.f73641g.setText((CharSequence) S0.get(2));
                zVar.f73638d.setText((CharSequence) S0.get(3));
            }
        }
        z zVar2 = (z) o0();
        if (!(zVar2 == null || (appCompatTextView2 = zVar2.f73636b) == null)) {
            appCompatTextView2.setOnClickListener(new x(this));
        }
        z zVar3 = (z) o0();
        if (zVar3 != null && (appCompatTextView = zVar3.f73637c) != null) {
            appCompatTextView.setOnClickListener(new y(this));
        }
    }
}
