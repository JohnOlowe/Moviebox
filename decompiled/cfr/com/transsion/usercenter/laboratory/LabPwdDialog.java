/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import android.os.Bundle;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.blankj.utilcode.util.b0;
import com.blankj.utilcode.util.l;
import com.google.android.material.textfield.TextInputLayout;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import com.transsion.usercenter.laboratory.LabPwdDialog$a;
import com.transsion.usercenter.laboratory.LabPwdDialog$b;
import com.transsion.usercenter.laboratory.e0;
import com.transsion.usercenter.laboratory.f0;
import fw.a0;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class LabPwdDialog
extends BaseDialog {
    public static final LabPwdDialog$a f;
    private final String c;
    private final String d;
    private Function0 e;

    static {
        LabPwdDialog$a labPwdDialog$a;
        f = labPwdDialog$a = new LabPwdDialog$a(null);
    }

    public LabPwdDialog() {
        int n8 = R$layout.dialog_lab_pwd;
        super(n8);
        this.c = "-321";
        this.d = "031A68C3912D796E235A72EE0BF89C16";
    }

    public static /* synthetic */ void n0(a0 a02, LabPwdDialog labPwdDialog, View view) {
        LabPwdDialog.q0(a02, labPwdDialog, view);
    }

    public static /* synthetic */ void o0(LabPwdDialog labPwdDialog, View view) {
        LabPwdDialog.p0(labPwdDialog, view);
    }

    private static final void p0(LabPwdDialog labPwdDialog, View view) {
        labPwdDialog.dismiss();
    }

    private static final void q0(a0 object, LabPwdDialog object2, View object3) {
        object3 = ((a0)object).d.getText().toString();
        Object object4 = Locale.ROOT;
        object3 = ((String)object3).toLowerCase((Locale)object4);
        Intrinsics.g(object3, "toLowerCase(...)");
        object4 = ((LabPwdDialog)object2).c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object3);
        stringBuilder.append((String)object4);
        object3 = l.b(stringBuilder.toString());
        object4 = ((LabPwdDialog)object2).d;
        boolean bl = b0.b((String)object3, (String)object4);
        if (bl) {
            object = b.a.b();
            object3 = "lab_enter_password_time";
            long l8 = System.currentTimeMillis();
            ((MMKV)object).putLong((String)object3, l8);
            object = ((LabPwdDialog)object2).e;
            if (object != null) {
                object.invoke();
            }
            ((DialogFragment)object2).dismiss();
        } else {
            object2 = ((a0)object).e;
            bl = true;
            ((TextInputLayout)object2).setErrorEnabled(bl);
            object = ((a0)object).e;
            object2 = "wrong password";
            ((TextInputLayout)object).setError((CharSequence)object2);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.setCancelable(false);
        int n8 = R$style.BaseDialogStyle;
        this.setStyle(0, n8);
    }

    public void onViewCreated(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        super.onViewCreated((View)object, (Bundle)object2);
        object = a0.a((View)object);
        Intrinsics.g(object, "bind(...)");
        ((a0)object).e.setHelperText("input password");
        object2 = ((a0)object).b;
        Object object3 = new e0(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = ((a0)object).c;
        object3 = new f0((a0)object, this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        ((a0)object).e.setBoxBackgroundColor(0);
        object2 = ((a0)object).d;
        Intrinsics.g(object2, "etPwd");
        object3 = new LabPwdDialog$b((a0)object);
        ((TextView)object2).addTextChangedListener((TextWatcher)object3);
    }

    public final LabPwdDialog r0(Function0 function0) {
        Intrinsics.h(function0, "callback");
        this.e = function0;
        return this;
    }
}

