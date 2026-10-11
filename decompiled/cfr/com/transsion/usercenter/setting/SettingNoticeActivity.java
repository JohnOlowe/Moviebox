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
import com.transsion.push.feature.toolbar.ToolbarNotificationUtils;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.setting.v;
import fw.j1;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

public final class SettingNoticeActivity
extends BaseActivity {
    private boolean a = true;

    public static /* synthetic */ void e0(SettingNoticeActivity settingNoticeActivity, View view) {
        SettingNoticeActivity.h0(settingNoticeActivity, view);
    }

    private final void g0() {
        boolean bl;
        this.a = bl = b.a.b().getBoolean("k_is_show_ongoing_tool_notice", true);
        SwitchButton switchButton = ((j1)this.getMViewBinding()).b;
        boolean bl2 = this.a;
        switchButton.setChecked(bl2);
        switchButton = ((j1)this.getMViewBinding()).b;
        v v8 = new v(this);
        switchButton.setOnClickListener(v8);
    }

    private static final void h0(SettingNoticeActivity settingNoticeActivity, View object) {
        boolean bl = settingNoticeActivity.a;
        boolean bl2 = true;
        String string2 = "k_is_show_ongoing_tool_notice";
        if (bl) {
            ToolbarNotificationUtils.a.y();
            object = b.a.b();
            ((MMKV)object).putBoolean(string2, false);
        } else {
            b.a.b().putBoolean(string2, bl2);
            object = ToolbarNotificationUtils.a;
            ((ToolbarNotificationUtils)object).G();
        }
        settingNoticeActivity.a = bl = settingNoticeActivity.a ^ bl2;
        object = ((j1)settingNoticeActivity.getMViewBinding()).b;
        boolean bl3 = settingNoticeActivity.a;
        ((SwitchButton)object).setChecked(bl3);
    }

    public j1 f0() {
        j1 j12 = j1.c(this.getLayoutInflater());
        Intrinsics.g(j12, "inflate(...)");
        return j12;
    }

    public void initView(Bundle object) {
        super.initView((Bundle)object);
        object = ((j1)this.getMViewBinding()).c;
        Intrinsics.g(object, "toolBar");
        c.e((View)object);
        object = ((j1)this.getMViewBinding()).c;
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

