/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting;

import android.view.View;
import com.transsion.usercenter.setting.SettingAboutUsActivity;

public final class a
implements View.OnClickListener {
    public final /* synthetic */ SettingAboutUsActivity a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ a(SettingAboutUsActivity settingAboutUsActivity, boolean bl) {
        this.a = settingAboutUsActivity;
        this.b = bl;
    }

    public final void onClick(View view) {
        SettingAboutUsActivity settingAboutUsActivity = this.a;
        boolean bl = this.b;
        SettingAboutUsActivity.e0(settingAboutUsActivity, bl, view);
    }
}

