/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.view.View;
import android.widget.TextView;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.usercenter.ProfileSettingAboutUsActivity$a;
import com.transsion.usercenter.ProfileSettingAboutUsActivity$b;
import fw.j;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class ProfileSettingAboutUsActivity
extends BaseActivity {
    private final void f0() {
        Object object = ((Object)((j)this.getMViewBinding()).d.getText()).toString();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence)object);
        int n8 = 6;
        Object object2 = object;
        int n9 = StringsKt.o0((CharSequence)object, "Privacy Policy", 0, false, n8, null);
        ProfileSettingAboutUsActivity$a profileSettingAboutUsActivity$a = new ProfileSettingAboutUsActivity$a();
        int n10 = n9 + 14;
        spannableStringBuilder.setSpan(profileSettingAboutUsActivity$a, n9, n10, 0);
        int n11 = StringsKt.v0((CharSequence)object, "User Agreement", 0, false, n8, null);
        object2 = new ProfileSettingAboutUsActivity$b();
        int n12 = n11 + 14;
        spannableStringBuilder.setSpan(object2, n11, n12, 0);
        object = ((j)this.getMViewBinding()).d;
        object2 = LinkMovementMethod.getInstance();
        ((TextView)object).setMovementMethod((MovementMethod)object2);
        ((j)this.getMViewBinding()).d.setHighlightColor(0);
        object = ((j)this.getMViewBinding()).d;
        object2 = TextView.BufferType.SPANNABLE;
        ((TextView)object).setText(spannableStringBuilder, (TextView.BufferType)((Object)object2));
    }

    public j e0() {
        j j8 = j.c(this.getLayoutInflater());
        Intrinsics.g(j8, "inflate(...)");
        return j8;
    }

    public boolean isTranslucent() {
        return true;
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = ((j)this.getMViewBinding()).b();
        Intrinsics.g(object, "getRoot(...)");
        c.e((View)object);
        ((j)this.getMViewBinding()).c.goneRightViewLayout();
        this.f0();
        ((j)this.getMViewBinding()).f.setText("V 1.0  todo \u8fd9\u91cc\u901a\u8fc7\u5de5\u5177\u7c7b\u83b7\u53d6");
        ((j)this.getMViewBinding()).e.setText("Oneroom   todo \u8fd9\u91cc\u901a\u8fc7\u5de5\u5177\u7c7b\u83b7\u53d6");
    }
}

