/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import kotlin.jvm.internal.Intrinsics;

public final class ProfileSettingTitleLayout
extends ConstraintLayout {
    public ProfileSettingTitleLayout(Context object, AttributeSet attributeSet) {
        Intrinsics.h(object, "context");
        Intrinsics.h(attributeSet, "attrs");
        super((Context)object, attributeSet);
        object = LayoutInflater.from((Context)object);
        int n8 = R$layout.profile_setting_title_layout;
        ((LayoutInflater)object).inflate(n8, (ViewGroup)this, true);
    }

    public final void setSubtitleTxt(String string2) {
        Intrinsics.h(string2, "title");
        int n8 = R$id.tvSubtitle;
        TextView textView = (TextView)this.findViewById(n8);
        textView.setText(string2);
        textView.setVisibility(0);
    }

    public final void setTitleTxt(String string2) {
        Intrinsics.h(string2, "title");
        int n8 = R$id.tvTitle;
        ((TextView)this.findViewById(n8)).setText(string2);
    }

    public final void setTitleTxtSize(float f9) {
        int n8 = R$id.tvTitle;
        ((TextView)this.findViewById(n8)).setTextSize(f9);
    }
}

