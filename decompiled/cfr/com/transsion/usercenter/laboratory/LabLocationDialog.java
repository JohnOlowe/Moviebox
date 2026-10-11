/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatEditText;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.dialog.BaseViewBindingDialog;
import com.transsion.usercenter.R$style;
import com.transsion.usercenter.laboratory.LabLocationDialog$a;
import com.transsion.usercenter.laboratory.LabLocationDialog$bindingInflater$1;
import com.transsion.usercenter.laboratory.x;
import com.transsion.usercenter.laboratory.y;
import fw.z;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class LabLocationDialog
extends BaseViewBindingDialog {
    public static final LabLocationDialog$a d;

    static {
        LabLocationDialog$a labLocationDialog$a;
        d = labLocationDialog$a = new LabLocationDialog$a(null);
    }

    public static /* synthetic */ void p0(LabLocationDialog labLocationDialog, View view) {
        LabLocationDialog.s0(labLocationDialog, view);
    }

    public static /* synthetic */ void q0(LabLocationDialog labLocationDialog, View view) {
        LabLocationDialog.r0(labLocationDialog, view);
    }

    private static final void r0(LabLocationDialog labLocationDialog, View object) {
        int n8;
        object = (z)labLocationDialog.o0();
        String string2 = null;
        object = object != null && (object = ((z)object).e) != null && (object = ((AppCompatEditText)object).getText()) != null ? object.toString() : null;
        Object object2 = (z)labLocationDialog.o0();
        object2 = object2 != null && (object2 = ((z)object2).f) != null && (object2 = ((AppCompatEditText)object2).getText()) != null ? object2.toString() : null;
        Object object3 = (z)labLocationDialog.o0();
        object3 = object3 != null && (object3 = ((z)object3).g) != null && (object3 = ((AppCompatEditText)object3).getText()) != null ? object3.toString() : null;
        Object object4 = (z)labLocationDialog.o0();
        if (object4 != null && (object4 = ((z)object4).d) != null && (object4 = ((AppCompatEditText)object4).getText()) != null) {
            string2 = object4.toString();
        }
        int n9 = 1;
        if (object != null && (n8 = object.length()) != 0) {
            if (object2 != null && (n8 = object2.length()) != 0) {
                if (object3 != null && (n8 = object3.length()) != 0) {
                    if (string2 != null && (n8 = string2.length()) != 0) {
                        object4 = b.a.b();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append((String)object);
                        object = "|";
                        stringBuilder.append((String)object);
                        stringBuilder.append((String)object2);
                        stringBuilder.append((String)object);
                        stringBuilder.append((String)object3);
                        stringBuilder.append((String)object);
                        stringBuilder.append(string2);
                        object = stringBuilder.toString();
                        ((MMKV)object4).putString("key_lo_mock_test_lab_lat", (String)object);
                        labLocationDialog.dismiss();
                        return;
                    }
                    Toast.makeText(labLocationDialog.getContext(), "address is empty", n9).show();
                    return;
                }
                Toast.makeText(labLocationDialog.getContext(), "name is empty", n9).show();
                return;
            }
            Toast.makeText(labLocationDialog.getContext(), "lon is empty", n9).show();
            return;
        }
        Toast.makeText(labLocationDialog.getContext(), "lat is empty", n9).show();
    }

    private static final void s0(LabLocationDialog labLocationDialog, View object) {
        object = b.a.b();
        String string2 = "key_lo_mock_test_lab_lat";
        String string3 = "";
        ((MMKV)object).putString(string2, string3);
        object = (z)labLocationDialog.o0();
        if (object != null && (object = ((z)object).e) != null) {
            ((TextView)object).setText(string3);
        }
        if ((object = (z)labLocationDialog.o0()) != null && (object = ((z)object).f) != null) {
            ((TextView)object).setText(string3);
        }
        if ((object = (z)labLocationDialog.o0()) != null && (object = ((z)object).g) != null) {
            ((TextView)object).setText(string3);
        }
        if ((object = (z)labLocationDialog.o0()) != null && (object = ((z)object).d) != null) {
            ((TextView)object).setText(string3);
        }
        labLocationDialog.dismiss();
    }

    public Function3 n0() {
        return LabLocationDialog$bindingInflater$1.INSTANCE;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BaseDialogStyle;
        this.setStyle(0, n8);
    }

    public void onViewCreated(View object, Bundle object2) {
        int n8;
        Intrinsics.h(object, "view");
        super.onViewCreated((View)object, (Bundle)object2);
        object = b.a.b();
        object2 = "key_lo_mock_test_lab_lat";
        Object object3 = "";
        Object object4 = ((MMKV)object).getString((String)object2, (String)object3);
        if (object4 != null && (n8 = object4.length()) != 0) {
            object = null;
            object2 = "|";
            int n9 = 0;
            object3 = null;
            int n10 = 2;
            n8 = StringsKt.c0((CharSequence)object4, (CharSequence)object2, false, n10, null) ? 1 : 0;
            if (n8 != 0) {
                String[] stringArray = new String[]{object2};
                int n11 = 6;
                object = StringsKt.S0((CharSequence)object4, stringArray, false, 0, n11, null);
                object2 = (z)this.o0();
                if (object2 != null) {
                    object4 = ((z)object2).e;
                    object3 = (CharSequence)object.get(0);
                    ((TextView)object4).setText((CharSequence)object3);
                    object3 = ((z)object2).f;
                    int n12 = 1;
                    object4 = (CharSequence)object.get(n12);
                    ((TextView)object3).setText((CharSequence)object4);
                    object3 = ((z)object2).g;
                    object4 = (CharSequence)object.get(n10);
                    ((TextView)object3).setText((CharSequence)object4);
                    object2 = ((z)object2).d;
                    n9 = 3;
                    object = (CharSequence)object.get(n9);
                    ((TextView)object2).setText((CharSequence)object);
                }
            }
        }
        if ((object = (z)this.o0()) != null && (object = ((z)object).b) != null) {
            object2 = new x(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = (z)this.o0()) != null && (object = ((z)object).c) != null) {
            object2 = new y(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }
}

