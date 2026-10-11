/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatEditText;
import bh.a;
import com.tencent.mmkv.MMKV;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import com.transsion.usercenter.laboratory.b0;
import com.transsion.usercenter.laboratory.c0;
import com.transsion.usercenter.laboratory.d0;
import fw.r;
import kotlin.jvm.internal.Intrinsics;
import uh.b;

public final class LabPhoneBrandDialog
extends BaseDialog
implements View.OnClickListener {
    private r c;

    public LabPhoneBrandDialog() {
        int n8 = R$layout.dialog_lab_brand;
        super(n8);
    }

    public static /* synthetic */ void n0(LabPhoneBrandDialog labPhoneBrandDialog, View view) {
        LabPhoneBrandDialog.r0(labPhoneBrandDialog, view);
    }

    public static /* synthetic */ void o0(LabPhoneBrandDialog labPhoneBrandDialog, View view) {
        LabPhoneBrandDialog.s0(labPhoneBrandDialog, view);
    }

    public static /* synthetic */ void p0(LabPhoneBrandDialog labPhoneBrandDialog, View view) {
        LabPhoneBrandDialog.t0(labPhoneBrandDialog, view);
    }

    private final void q0(String string2) {
        int n8;
        if (string2 != null && (n8 = string2.length()) != 0) {
            this.u0(string2);
            Context context = this.getContext();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("set brand:");
            stringBuilder.append(string2);
            stringBuilder.append(" success");
            string2 = stringBuilder.toString();
            Toast.makeText(context, string2, 1).show();
            this.dismiss();
            return;
        }
        b.a.e("text is null~");
    }

    private static final void r0(LabPhoneBrandDialog labPhoneBrandDialog, View view) {
        labPhoneBrandDialog.dismiss();
    }

    private static final void s0(LabPhoneBrandDialog labPhoneBrandDialog, View object) {
        object = labPhoneBrandDialog.c;
        object = object != null && (object = ((r)object).d) != null ? ((AppCompatEditText)object).getText() : null;
        object = String.valueOf(object);
        labPhoneBrandDialog.q0((String)object);
        labPhoneBrandDialog.dismiss();
    }

    private static final void t0(LabPhoneBrandDialog labPhoneBrandDialog, View object) {
        object = labPhoneBrandDialog.getContext();
        String string2 = "reset success";
        int n8 = 1;
        Toast.makeText((Context)object, string2, n8).show();
        object = a.a.c();
        if (object != null) {
            string2 = "phone_brand";
            String string3 = "";
            ((MMKV)object).putString(string2, string3);
        }
        labPhoneBrandDialog.dismiss();
    }

    private final void u0(String string2) {
        MMKV mMKV = a.a.c();
        if (mMKV != null) {
            String string3 = "phone_brand";
            mMKV.putString(string3, string2);
        }
    }

    public void onClick(View object) {
        boolean bl = object instanceof TextView;
        object = bl ? ((Object)((TextView)object).getText()).toString() : "";
        this.q0((String)object);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BaseDialogStyle;
        this.setStyle(0, n8);
    }

    public void onViewCreated(View object, Bundle object2) {
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.onViewCreated((View)object, (Bundle)object2);
        this.c = object = r.a((View)object);
        object = a.a.c();
        if (object != null) {
            object2 = "phone_brand";
            string2 = "";
            object = ((MMKV)object).getString((String)object2, string2);
        } else {
            object = null;
        }
        object2 = this.c;
        if (object2 != null && (object2 = ((r)object2).e) != null) {
            ((TextView)object2).setText((CharSequence)object);
        }
        if ((object = this.c) != null && (object = ((r)object).b) != null) {
            object2 = new b0(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.c) != null && (object = ((r)object).c) != null) {
            object2 = new c0(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.c) != null && (object = ((r)object).i) != null) {
            ((View)object).setOnClickListener(this);
        }
        if ((object = this.c) != null && (object = ((r)object).f) != null) {
            ((View)object).setOnClickListener(this);
        }
        if ((object = this.c) != null && (object = ((r)object).g) != null) {
            ((View)object).setOnClickListener(this);
        }
        if ((object = this.c) != null && (object = ((r)object).h) != null) {
            ((View)object).setOnClickListener(this);
        }
        if ((object = this.c) != null && (object = ((r)object).j) != null) {
            object2 = new d0(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }
}

