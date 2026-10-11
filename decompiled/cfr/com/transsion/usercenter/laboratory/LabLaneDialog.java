/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import bh.a;
import com.tencent.mmkv.MMKV;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import com.transsion.usercenter.laboratory.u;
import com.transsion.usercenter.laboratory.v;
import com.transsion.usercenter.laboratory.w;
import fw.y;
import kotlin.jvm.internal.Intrinsics;
import uh.b;
import yg.b$a;

public final class LabLaneDialog
extends BaseDialog
implements View.OnClickListener {
    public LabLaneDialog() {
        int n8 = R$layout.dialog_lab_lane;
        super(n8);
    }

    public static /* synthetic */ void n0(y y8, LabLaneDialog labLaneDialog, View view) {
        LabLaneDialog.r0(y8, labLaneDialog, view);
    }

    public static /* synthetic */ void o0(LabLaneDialog labLaneDialog, View view) {
        LabLaneDialog.s0(labLaneDialog, view);
    }

    public static /* synthetic */ void p0(LabLaneDialog labLaneDialog, View view) {
        LabLaneDialog.q0(labLaneDialog, view);
    }

    private static final void q0(LabLaneDialog labLaneDialog, View view) {
        labLaneDialog.dismiss();
    }

    private static final void r0(y object, LabLaneDialog labLaneDialog, View view) {
        int n8;
        object = ((y)object).d.getText();
        if (object != null && (n8 = object.length()) != 0) {
            object = object.toString();
            labLaneDialog.t0((String)object);
            labLaneDialog.dismiss();
            return;
        }
        b.a.e("text is null~");
    }

    private static final void s0(LabLaneDialog labLaneDialog, View object) {
        object = labLaneDialog.getContext();
        int n8 = 1;
        Toast.makeText((Context)object, "reset success", n8).show();
        object = yg.b.a;
        String string2 = "x-md-global-color";
        String string3 = "";
        ((b$a)object).b(string2, string3);
        object = a.a.c();
        if (object != null) {
            ((MMKV)object).putString(string2, string3);
        }
        labLaneDialog.dismiss();
    }

    private final void t0(String string2) {
        Object object = this.getContext();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("set \"");
        charSequence.append(string2);
        String string3 = "\" success";
        charSequence.append(string3);
        charSequence = charSequence.toString();
        int n8 = 1;
        Toast.makeText((Context)object, charSequence, n8).show();
        object = yg.b.a;
        charSequence = "x-md-global-color";
        ((b$a)object).b((String)charSequence, string2);
        object = a.a.c();
        if (object != null) {
            ((MMKV)object).putString((String)charSequence, string2);
        }
    }

    public void onClick(View object) {
        Intrinsics.f(object, "null cannot be cast to non-null type android.widget.TextView");
        object = ((Object)((TextView)object).getText()).toString();
        this.t0((String)object);
        this.dismiss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BaseDialogStyle;
        this.setStyle(0, n8);
    }

    public void onViewCreated(View object, Bundle object2) {
        String string2;
        Intrinsics.h(object, "view");
        super.onViewCreated((View)object, (Bundle)object2);
        object = y.a((View)object);
        Intrinsics.g(object, "bind(...)");
        object2 = a.a.c();
        Object object3 = "";
        if (object2 != null && (object2 = ((MMKV)object2).getString(string2 = "x-md-global-color", (String)object3)) != null) {
            object3 = object2;
        }
        ((y)object).n.setText((CharSequence)object3);
        object2 = ((y)object).b;
        object3 = new u(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = ((y)object).c;
        object3 = new v((y)object, this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        ((y)object).e.setOnClickListener(this);
        ((y)object).f.setOnClickListener(this);
        ((y)object).g.setOnClickListener(this);
        ((y)object).h.setOnClickListener(this);
        ((y)object).i.setOnClickListener(this);
        ((y)object).j.setOnClickListener(this);
        ((y)object).k.setOnClickListener(this);
        ((y)object).l.setOnClickListener(this);
        ((y)object).m.setOnClickListener(this);
        object = ((y)object).o;
        object2 = new w(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }
}

