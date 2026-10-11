/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import bh.a;
import com.tencent.mmkv.MMKV;
import com.tn.lib.net.dns.or.CacheIpPool;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import com.transsion.usercenter.laboratory.p;
import com.transsion.usercenter.laboratory.q;
import com.transsion.usercenter.laboratory.r;
import fw.w;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import uh.b;

public final class LabHttpHostDialog
extends BaseDialog
implements View.OnClickListener {
    public LabHttpHostDialog() {
        int n8 = R$layout.dialog_lab_http_host;
        super(n8);
    }

    public static /* synthetic */ void n0(w w8, LabHttpHostDialog labHttpHostDialog, View view) {
        LabHttpHostDialog.s0(w8, labHttpHostDialog, view);
    }

    public static /* synthetic */ void o0(LabHttpHostDialog labHttpHostDialog, View view) {
        LabHttpHostDialog.t0(labHttpHostDialog, view);
    }

    public static /* synthetic */ void p0(LabHttpHostDialog labHttpHostDialog, View view) {
        LabHttpHostDialog.r0(labHttpHostDialog, view);
    }

    private final boolean q0(String string2) {
        Regex regex = new Regex("^((?=[a-zA-Z0-9-]{1,63}\\.)(xn--)?[a-zA-Z0-9]+(-[a-zA-Z0-9]+)*\\.)+[a-zA-Z]{2,6}(:\\d{1,5})?$");
        return regex.matches(string2);
    }

    private static final void r0(LabHttpHostDialog labHttpHostDialog, View view) {
        labHttpHostDialog.dismiss();
    }

    private static final void s0(w object, LabHttpHostDialog labHttpHostDialog, View view) {
        int n8;
        object = ((w)object).d.getText();
        if (object != null && (n8 = object.length()) != 0) {
            object = object.toString();
            labHttpHostDialog.u0((String)object);
            labHttpHostDialog.dismiss();
            return;
        }
        b.a.e("text is null~");
    }

    private static final void t0(LabHttpHostDialog labHttpHostDialog, View view) {
        Toast.makeText(labHttpHostDialog.getContext(), "reset success", 1).show();
        labHttpHostDialog.u0("");
        labHttpHostDialog.dismiss();
    }

    private final void u0(String string2) {
        boolean bl = TextUtils.isEmpty(string2);
        int n8 = 1;
        if (!bl && !(bl = this.q0(string2))) {
            Context context = this.getContext();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append("\" invalidate,please fix");
            string2 = stringBuilder.toString();
            Toast.makeText(context, string2, n8).show();
            return;
        }
        Object object = this.getContext();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("set \"");
        charSequence.append(string2);
        String string3 = "\" success";
        charSequence.append(string3);
        charSequence = charSequence.toString();
        Toast.makeText((Context)object, charSequence, n8).show();
        object = a.a.c();
        if (object != null) {
            String string4 = "mock_host_key";
            ((MMKV)object).putString(string4, string2);
        }
    }

    public void onClick(View object) {
        Intrinsics.f(object, "null cannot be cast to non-null type android.widget.TextView");
        object = ((Object)((TextView)object).getText()).toString();
        this.u0((String)object);
        this.dismiss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BaseDialogStyle;
        this.setStyle(0, n8);
    }

    public void onViewCreated(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        super.onViewCreated((View)object, (Bundle)object2);
        object = w.a((View)object);
        Intrinsics.g(object, "bind(...)");
        object2 = CacheIpPool.a.l();
        ((w)object).m.setText((CharSequence)object2);
        object2 = ((w)object).b;
        View.OnClickListener onClickListener = new p(this);
        ((View)object2).setOnClickListener(onClickListener);
        object2 = ((w)object).c;
        onClickListener = new q((w)object, this);
        ((View)object2).setOnClickListener(onClickListener);
        ((w)object).e.setOnClickListener(this);
        ((w)object).f.setOnClickListener(this);
        ((w)object).g.setOnClickListener(this);
        ((w)object).h.setOnClickListener(this);
        ((w)object).i.setOnClickListener(this);
        ((w)object).j.setOnClickListener(this);
        ((w)object).k.setOnClickListener(this);
        ((w)object).l.setOnClickListener(this);
        object = ((w)object).n;
        object2 = new r(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }
}

