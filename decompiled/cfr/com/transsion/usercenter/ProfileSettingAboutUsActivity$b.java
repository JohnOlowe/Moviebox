/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter;

import android.app.Application;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.core.content.b;
import com.blankj.utilcode.util.Utils;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.R$color;
import kotlin.jvm.internal.Intrinsics;

public final class ProfileSettingAboutUsActivity$b
extends ClickableSpan {
    ProfileSettingAboutUsActivity$b() {
    }

    public void onClick(View view) {
        Intrinsics.h(view, "widget");
        h.a.a(" H5 User Agreement");
    }

    public void updateDrawState(TextPaint textPaint) {
        Intrinsics.h(textPaint, "ds");
        super.updateDrawState(textPaint);
        Application application = Utils.a();
        int n8 = R$color.base_color_395CFF;
        int n9 = b.getColor(application, n8);
        textPaint.setColor(n9);
        textPaint.setUnderlineText(false);
    }
}

