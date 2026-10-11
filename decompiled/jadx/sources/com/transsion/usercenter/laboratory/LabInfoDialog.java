package com.transsion.usercenter.laboratory;

import ak.d;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import bh.a;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.g;
import com.mbridge.msdk.MBridgeConstans;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.util.networkinfo.NetworkType;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import fw.x;
import ih.b;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import ph.c;
import yg.b;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/transsion/usercenter/laboratory/LabInfoDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "keyColor", "valueColor", "Lph/c;", "p0", "(II)Lph/c;", "", "q0", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LabInfoDialog extends BaseDialog {
    public LabInfoDialog() {
        super(R$layout.dialog_lab_info);
    }

    private final c p0(int i11, int i12) {
        String str;
        UserInfo i13;
        c.a c11 = c.e().e("user_id = ").c(i11);
        ILoginApi iLoginApi = (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
        if (iLoginApi == null || (i13 = iLoginApi.i()) == null) {
            str = null;
        } else {
            str = i13.getUserId();
        }
        c.a c12 = c11.e(str + "\n").c(i12).e("device_id = ").c(i11);
        b bVar = b.f2362a;
        String h11 = bVar.h();
        c.a c13 = c12.e(h11 + "\n").c(i12).e("version_name = ").c(i11);
        String h12 = com.blankj.utilcode.util.c.h();
        c.a c14 = c13.e(h12 + "\n").c(i12).e("version_code = ").c(i11);
        int f11 = com.blankj.utilcode.util.c.f();
        c.a c15 = c14.e(f11 + "\n").c(i12).e("os_version = ").c(i11);
        String n11 = bVar.n();
        c.a c16 = c15.e(n11 + "\n").c(i12).e("model = ").c(i11);
        String l11 = bVar.l();
        c.a c17 = c16.e(l11 + "\n").c(i12).e("install_ch = ").c(i11);
        String a11 = a.f21717a.a();
        c.a c18 = c17.e(a11 + "\n").c(i12).e("gaid = ").c(i11);
        String i14 = bVar.i();
        c.a c19 = c18.e(i14 + "\n").c(i12).e("net = ").c(i11);
        NetworkType d11 = m.f34545a.d();
        c.a c20 = c19.e(d11 + "\n").c(i12).e("region = ").c(i11);
        String country = Locale.getDefault().getCountry();
        c.a c21 = c20.e(country + "\n").c(i12).e("timezone = ").c(i11);
        String id2 = TimeZone.getDefault().getID();
        c.a c22 = c21.e(id2 + "\n").c(i12).e("sp_code = ").c(i11);
        String q02 = q0();
        c.a c23 = c22.e(q02 + "\n").c(i12).e("channel = ").c(i11);
        b.a aVar = yg.b.f27678a;
        Application a12 = Utils.a();
        Intrinsics.g(a12, "getApp(...)");
        String e11 = aVar.e(a12);
        c.a c24 = c23.e(e11 + "\n").c(i12).e("package = ").c(i11);
        String e12 = com.blankj.utilcode.util.c.e();
        c.a c25 = c24.e(e12 + "\n").c(i12).e("SignatureMD5 = ").c(i11);
        d dVar = d.f50090a;
        Application a13 = Utils.a();
        Intrinsics.g(a13, "getApp(...)");
        String a14 = dVar.a(a13);
        c.a c26 = c25.e(a14 + "\n").c(i12).e("SignatureSha1 = ").c(i11);
        Application a15 = Utils.a();
        Intrinsics.g(a15, "getApp(...)");
        String c27 = d.c(a15);
        c.a c28 = c26.e(c27 + "\n").c(i12).e("SignatureSHA256 = ").c(i11);
        Application a16 = Utils.a();
        Intrinsics.g(a16, "getApp(...)");
        String b11 = dVar.b(a16);
        c b12 = c28.e(b11 + "\n").c(i12).b();
        Intrinsics.g(b12, "build(...)");
        return b12;
    }

    private final String q0() {
        String string;
        MMKV c11 = a.f21717a.c();
        String str = "";
        if (!(c11 == null || (string = c11.getString("sp_code", str)) == null)) {
            str = string;
        }
        if (TextUtils.isEmpty(str)) {
            return ih.b.f2362a.o();
        }
        return str;
    }

    /* access modifiers changed from: private */
    public static final void r0(LabInfoDialog labInfoDialog, View view) {
        labInfoDialog.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void s0(x xVar, LabInfoDialog labInfoDialog, View view) {
        g.a(xVar.f73600d.getText().toString());
        Toast.makeText(labInfoDialog.getContext(), "copy success", 1).show();
        labInfoDialog.dismiss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BaseDialogStyle);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        x a11 = x.a(view);
        Intrinsics.g(a11, "bind(...)");
        a11.f73600d.setText(p0(androidx.core.content.b.getColor(view.getContext(), R$color.main), androidx.core.content.b.getColor(view.getContext(), R$color.text_02)));
        a11.f73598b.setOnClickListener(new s(this));
        a11.f73599c.setOnClickListener(new t(a11, this));
    }
}
