package com.transsion.usercenter;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0010"}, d2 = {"Lcom/transsion/usercenter/ProfileSettingTitleLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "setTitleTxt", "", "title", "", "setSubtitleTxt", "setTitleTxtSize", "size", "", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ProfileSettingTitleLayout extends ConstraintLayout {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ProfileSettingTitleLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        Intrinsics.h(attributeSet, "attrs");
        LayoutInflater.from(context).inflate(R$layout.profile_setting_title_layout, this, true);
    }

    public final void setSubtitleTxt(String str) {
        Intrinsics.h(str, CampaignEx.JSON_KEY_TITLE);
        TextView textView = (TextView) findViewById(R$id.tvSubtitle);
        textView.setText(str);
        textView.setVisibility(0);
    }

    public final void setTitleTxt(String str) {
        Intrinsics.h(str, CampaignEx.JSON_KEY_TITLE);
        ((TextView) findViewById(R$id.tvTitle)).setText(str);
    }

    public final void setTitleTxtSize(float f11) {
        ((TextView) findViewById(R$id.tvTitle)).setTextSize(f11);
    }
}
