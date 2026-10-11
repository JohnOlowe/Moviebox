/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting;

import android.content.Context;
import android.content.Intent;
import com.transsion.usercenter.profile.bean.FissionState;
import com.transsion.usercenter.setting.SettingActivity;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SettingActivity$a {
    private SettingActivity$a() {
    }

    public /* synthetic */ SettingActivity$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void a(Context context, FissionState fissionState) {
        Intrinsics.h(context, "context");
        Intent intent = new Intent(context, SettingActivity.class);
        intent.setFlags(0x10000000);
        intent.putExtra("fissionState", fissionState);
        context.startActivity(intent);
    }
}

