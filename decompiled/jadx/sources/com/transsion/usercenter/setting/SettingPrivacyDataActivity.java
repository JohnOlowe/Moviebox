package com.transsion.usercenter.setting;

import android.os.Bundle;
import android.view.View;
import com.tn.lib.view.TitleLayout;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.usercenter.R$string;
import fw.k1;
import jg.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import yg.b;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/transsion/usercenter/setting/SettingPrivacyDataActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lfw/k1;", "<init>", "()V", "", "g0", "f0", "()Lfw/k1;", "", "isStatusDark", "()Z", "isTranslucent", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/os/Bundle;)V", "a", "Z", "firstStatus", "b", "shareData", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SettingPrivacyDataActivity extends BaseActivity<k1> {

    /* renamed from: a  reason: collision with root package name */
    private boolean f69468a = true;

    /* renamed from: b  reason: collision with root package name */
    private boolean f69469b = true;

    private final void g0() {
        boolean z10 = b.f1681a.b().getBoolean("k_setting_privacy_idle", true);
        this.f69469b = z10;
        this.f69468a = z10;
        ((k1) getMViewBinding()).f73365b.setChecked(this.f69469b);
        ((k1) getMViewBinding()).f73365b.setOnClickListener(new w(this));
    }

    /* access modifiers changed from: private */
    public static final void h0(SettingPrivacyDataActivity settingPrivacyDataActivity, View view) {
        String str;
        if (settingPrivacyDataActivity.f69469b) {
            b.f1681a.b().putBoolean("k_setting_privacy_idle", false);
        } else {
            b.f1681a.b().putBoolean("k_setting_privacy_idle", true);
        }
        boolean z10 = settingPrivacyDataActivity.f69469b;
        settingPrivacyDataActivity.f69469b = !z10;
        b.a aVar = yg.b.f27678a;
        if (!z10) {
            str = "1";
        } else {
            str = "0";
        }
        aVar.b("X-Idle-Data", str);
        ((k1) settingPrivacyDataActivity.getMViewBinding()).f73365b.setChecked(settingPrivacyDataActivity.f69469b);
    }

    /* renamed from: f0 */
    public k1 getViewBinding() {
        k1 c11 = k1.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initView(Bundle bundle) {
        super.initView(bundle);
        TitleLayout titleLayout = ((k1) getMViewBinding()).f73366c;
        Intrinsics.g(titleLayout, "toolBar");
        c.e(titleLayout);
        ((k1) getMViewBinding()).f73366c.setTitleText(R$string.user_setting);
        g0();
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }
}
