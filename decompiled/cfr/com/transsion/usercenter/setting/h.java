/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting;

import com.transsion.usercenter.profile.bean.ProfileInfo;
import com.transsion.usercenter.setting.SettingActivity;
import kotlin.jvm.functions.Function1;

public final class h
implements Function1 {
    public final /* synthetic */ SettingActivity a;

    public /* synthetic */ h(SettingActivity settingActivity) {
        this.a = settingActivity;
    }

    public final Object invoke(Object object) {
        SettingActivity settingActivity = this.a;
        object = (ProfileInfo)object;
        return SettingActivity.m0(settingActivity, (ProfileInfo)object);
    }
}

