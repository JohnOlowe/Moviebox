/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.core.content.b;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$color;
import com.transsion.usercenter.setting.SettingAboutUsActivity;
import kotlin.jvm.internal.Intrinsics;

public final class SettingAboutUsActivity$a
extends ClickableSpan {
    final /* synthetic */ SettingAboutUsActivity a;

    SettingAboutUsActivity$a(SettingAboutUsActivity settingAboutUsActivity) {
        this.a = settingAboutUsActivity;
    }

    public void onClick(View object) {
        Intrinsics.h(object, "widget");
        object = TheRouter.c("/web/web").K("url", "https://h5-static.aoneroom.com/spa/html/moviebox-privacy-policy.html");
        SettingAboutUsActivity settingAboutUsActivity = this.a;
        Navigator.x((Navigator)object, settingAboutUsActivity, null, 2, null);
    }

    public void updateDrawState(TextPaint textPaint) {
        Intrinsics.h(textPaint, "ds");
        super.updateDrawState(textPaint);
        SettingAboutUsActivity settingAboutUsActivity = this.a;
        int n8 = R$color.main;
        int n9 = b.getColor(settingAboutUsActivity, n8);
        textPaint.setColor(n9);
        textPaint.setUnderlineText(false);
        textPaint.clearShadowLayer();
    }
}

