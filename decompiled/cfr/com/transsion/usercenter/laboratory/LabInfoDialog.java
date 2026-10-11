/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import ak.d;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import bh.a;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.c;
import com.blankj.utilcode.util.g;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import com.transsion.usercenter.laboratory.s;
import com.transsion.usercenter.laboratory.t;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import fw.x;
import ih.b;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import ph.c$a;
import yg.b$a;

public final class LabInfoDialog
extends BaseDialog {
    public LabInfoDialog() {
        int n8 = R$layout.dialog_lab_info;
        super(n8);
    }

    public static /* synthetic */ void n0(LabInfoDialog labInfoDialog, View view) {
        LabInfoDialog.r0(labInfoDialog, view);
    }

    public static /* synthetic */ void o0(x x8, LabInfoDialog labInfoDialog, View view) {
        LabInfoDialog.s0(x8, labInfoDialog, view);
    }

    private final ph.c p0(int n8, int n9) {
        Object object = ph.c.e().e("user_id = ").c(n8);
        Object object2 = new Object[]{};
        Object object3 = ILoginApi.class;
        object2 = (object2 = (ILoginApi)TheRouter.d(object3, (Object[])object2)) != null && (object2 = object2.i()) != null ? ((UserInfo)object2).getUserId() : null;
        object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object2);
        object2 = "\n";
        ((StringBuilder)object3).append((String)object2);
        object3 = ((StringBuilder)object3).toString();
        object = ((c$a)object).e((CharSequence)object3).c(n9).e("device_id = ").c(n8);
        object3 = b.a;
        Object object4 = ((b)object3).h();
        CharSequence charSequence = new StringBuilder();
        charSequence.append((String)object4);
        charSequence.append((String)object2);
        object4 = charSequence.toString();
        object = ((c$a)object).e((CharSequence)object4).c(n9).e("version_name = ").c(n8);
        object4 = c.h();
        charSequence = new StringBuilder();
        charSequence.append((String)object4);
        charSequence.append((String)object2);
        object4 = charSequence.toString();
        object = ((c$a)object).e((CharSequence)object4).c(n9).e("version_code = ").c(n8);
        int n10 = c.f();
        charSequence = new StringBuilder();
        charSequence.append(n10);
        charSequence.append((String)object2);
        object4 = charSequence.toString();
        object = ((c$a)object).e((CharSequence)object4).c(n9).e("os_version = ").c(n8);
        object4 = ((b)object3).n();
        charSequence = new StringBuilder();
        charSequence.append((String)object4);
        charSequence.append((String)object2);
        object4 = charSequence.toString();
        object = ((c$a)object).e((CharSequence)object4).c(n9).e("model = ").c(n8);
        object4 = ((b)object3).l();
        charSequence = new StringBuilder();
        charSequence.append((String)object4);
        charSequence.append((String)object2);
        object4 = charSequence.toString();
        object = ((c$a)object).e((CharSequence)object4).c(n9).e("install_ch = ").c(n8);
        object4 = a.a.a();
        charSequence = new StringBuilder();
        charSequence.append((String)object4);
        charSequence.append((String)object2);
        object4 = charSequence.toString();
        object = ((c$a)object).e((CharSequence)object4).c(n9).e("gaid = ").c(n8);
        object3 = ((b)object3).i();
        object4 = new StringBuilder();
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append((String)object2);
        object3 = ((StringBuilder)object4).toString();
        object = ((c$a)object).e((CharSequence)object3).c(n9).e("net = ").c(n8);
        object3 = m.a.d();
        object4 = new StringBuilder();
        ((StringBuilder)object4).append(object3);
        ((StringBuilder)object4).append((String)object2);
        object3 = ((StringBuilder)object4).toString();
        object = ((c$a)object).e((CharSequence)object3).c(n9).e("region = ").c(n8);
        object3 = Locale.getDefault().getCountry();
        object4 = new StringBuilder();
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append((String)object2);
        object3 = ((StringBuilder)object4).toString();
        object = ((c$a)object).e((CharSequence)object3).c(n9).e("timezone = ").c(n8);
        object3 = TimeZone.getDefault().getID();
        object4 = new StringBuilder();
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append((String)object2);
        object3 = ((StringBuilder)object4).toString();
        object = ((c$a)object).e((CharSequence)object3).c(n9).e("sp_code = ").c(n8);
        object3 = this.q0();
        object4 = new StringBuilder();
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append((String)object2);
        object3 = ((StringBuilder)object4).toString();
        object = ((c$a)object).e((CharSequence)object3).c(n9).e("channel = ").c(n8);
        object3 = yg.b.a;
        object4 = Utils.a();
        charSequence = "getApp(...)";
        Intrinsics.g(object4, (String)charSequence);
        object3 = ((b$a)object3).e((Context)object4);
        object4 = new StringBuilder();
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append((String)object2);
        object3 = ((StringBuilder)object4).toString();
        object = ((c$a)object).e((CharSequence)object3).c(n9).e("package = ").c(n8);
        object3 = c.e();
        object4 = new StringBuilder();
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append((String)object2);
        object3 = ((StringBuilder)object4).toString();
        object = ((c$a)object).e((CharSequence)object3).c(n9).e("SignatureMD5 = ").c(n8);
        object3 = d.a;
        object4 = Utils.a();
        Intrinsics.g(object4, (String)charSequence);
        object4 = ((d)object3).a((Context)object4);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object4);
        stringBuilder.append((String)object2);
        object4 = stringBuilder.toString();
        object = ((c$a)object).e((CharSequence)object4).c(n9).e("SignatureSha1 = ").c(n8);
        object4 = Utils.a();
        Intrinsics.g(object4, (String)charSequence);
        object4 = d.c((Context)object4);
        stringBuilder = new StringBuilder();
        stringBuilder.append((String)object4);
        stringBuilder.append((String)object2);
        object4 = stringBuilder.toString();
        Object object5 = ((c$a)object).e((CharSequence)object4).c(n9).e("SignatureSHA256 = ").c(n8);
        object = Utils.a();
        Intrinsics.g(object, (String)charSequence);
        object = ((d)object3).b((Context)object);
        object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object);
        ((StringBuilder)object3).append((String)object2);
        object = ((StringBuilder)object3).toString();
        object5 = ((c$a)object5).e((CharSequence)object).c(n9).b();
        Intrinsics.g(object5, "build(...)");
        return object5;
    }

    private final String q0() {
        boolean bl;
        String string2;
        Object object = a.a.c();
        Object object2 = "";
        if (object != null && (object = ((MMKV)object).getString(string2 = "sp_code", (String)object2)) != null) {
            object2 = object;
        }
        if (bl = TextUtils.isEmpty((CharSequence)object2)) {
            object = b.a;
            object2 = ((b)object).o();
        }
        return object2;
    }

    private static final void r0(LabInfoDialog labInfoDialog, View view) {
        labInfoDialog.dismiss();
    }

    private static final void s0(x x8, LabInfoDialog labInfoDialog, View view) {
        g.a(((Object)x8.d.getText()).toString());
        Toast.makeText(labInfoDialog.getContext(), "copy success", 1).show();
        labInfoDialog.dismiss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BaseDialogStyle;
        this.setStyle(0, n8);
    }

    public void onViewCreated(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        super.onViewCreated((View)object, (Bundle)object2);
        object2 = x.a((View)object);
        Intrinsics.g(object2, "bind(...)");
        Object object3 = ((x)object2).d;
        Context context = ((View)object).getContext();
        int n8 = R$color.main;
        int n9 = androidx.core.content.b.getColor(context, n8);
        object = ((View)object).getContext();
        n8 = R$color.text_02;
        int n10 = androidx.core.content.b.getColor((Context)object, n8);
        object = this.p0(n9, n10);
        ((TextView)object3).setText((CharSequence)object);
        object = ((x)object2).b;
        object3 = new s(this);
        ((View)object).setOnClickListener((View.OnClickListener)object3);
        object = ((x)object2).c;
        object3 = new t((x)object2, this);
        ((View)object).setOnClickListener((View.OnClickListener)object3);
    }
}

