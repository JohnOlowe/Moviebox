/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting;

import com.transsion.usercenter.setting.SettingActivity;
import kotlin.jvm.functions.Function1;

public final class l
implements Function1 {
    public final /* synthetic */ SettingActivity a;

    public /* synthetic */ l(SettingActivity settingActivity) {
        this.a = settingActivity;
    }

    public final Object invoke(Object object) {
        SettingActivity settingActivity = this.a;
        boolean bl = (Boolean)object;
        return SettingActivity.i0(settingActivity, bl);
    }
}

