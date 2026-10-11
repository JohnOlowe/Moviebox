/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting;

import android.os.Bundle;
import android.view.View;
import com.tencent.mmkv.MMKV;
import com.tn.lib.view.SwitchButton;
import com.tn.lib.view.TitleLayout;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.setting.w;
import fw.k1;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import yg.b$a;

public final class SettingPrivacyDataActivity
extends BaseActivity {
    private boolean a;
    private boolean b;

    public SettingPrivacyDataActivity() {
        boolean bl;
        this.a = bl = true;
        this.b = bl;
    }

    public static /* synthetic */ void e0(SettingPrivacyDataActivity settingPrivacyDataActivity, View view) {
        SettingPrivacyDataActivity.h0(settingPrivacyDataActivity, view);
    }

    private final void g0() {
        boolean bl;
        this.b = bl = com.transsion.baselib.report.launch.b.a.b().getBoolean("k_setting_privacy_idle", true);
        this.a = bl;
        SwitchButton switchButton = ((k1)this.getMViewBinding()).b;
        boolean bl2 = this.b;
        switchButton.setChecked(bl2);
        switchButton = ((k1)this.getMViewBinding()).b;
        w w8 = new w(this);
        switchButton.setOnClickListener(w8);
    }

    private static final void h0(SettingPrivacyDataActivity settingPrivacyDataActivity, View object) {
        boolean bl;
        boolean bl2 = settingPrivacyDataActivity.b;
        Object object2 = "k_setting_privacy_idle";
        if (bl2) {
            object = com.transsion.baselib.report.launch.b.a.b();
            boolean bl3 = false;
            ((MMKV)object).putBoolean((String)object2, false);
        } else {
            object = com.transsion.baselib.report.launch.b.a.b();
            boolean bl4 = true;
            ((MMKV)object).putBoolean((String)object2, bl4);
        }
        bl2 = settingPrivacyDataActivity.b;
        settingPrivacyDataActivity.b = bl = bl2 ^ true;
        object2 = yg.b.a;
        object = !bl2 ? "1" : "0";
        ((b$a)object2).b("X-Idle-Data", (String)object);
        object = ((k1)settingPrivacyDataActivity.getMViewBinding()).b;
        boolean bl5 = settingPrivacyDataActivity.b;
        ((SwitchButton)object).setChecked(bl5);
    }

    public k1 f0() {
        k1 k12 = k1.c(this.getLayoutInflater());
        Intrinsics.g(k12, "inflate(...)");
        return k12;
    }

    public void initView(Bundle object) {
        super.initView((Bundle)object);
        object = ((k1)this.getMViewBinding()).c;
        Intrinsics.g(object, "toolBar");
        c.e((View)object);
        object = ((k1)this.getMViewBinding()).c;
        int n8 = R$string.user_setting;
        ((TitleLayout)object).setTitleText(n8);
        this.g0();
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }
}

