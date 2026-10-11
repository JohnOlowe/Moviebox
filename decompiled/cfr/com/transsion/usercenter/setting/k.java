/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting;

import com.transsion.usercenter.setting.SettingActivity;
import com.transsion.usercenterapi.UpdateResultEvent;
import kotlin.jvm.functions.Function1;

public final class k
implements Function1 {
    public final /* synthetic */ SettingActivity a;

    public /* synthetic */ k(SettingActivity settingActivity) {
        this.a = settingActivity;
    }

    public final Object invoke(Object object) {
        SettingActivity settingActivity = this.a;
        object = (UpdateResultEvent)object;
        return SettingActivity.o0(settingActivity, (UpdateResultEvent)object);
    }
}

