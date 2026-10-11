/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.feedback;

import android.content.Context;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.b;
import com.transsion.usercenter.R$color;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.setting.feedback.UserSettingFeedbackActivity;
import fw.i1;
import kotlin.jvm.internal.Intrinsics;

public final class UserSettingFeedbackActivity$b
implements TextWatcher {
    final /* synthetic */ UserSettingFeedbackActivity a;

    public UserSettingFeedbackActivity$b(UserSettingFeedbackActivity userSettingFeedbackActivity) {
        this.a = userSettingFeedbackActivity;
    }

    public void afterTextChanged(Editable editable) {
        int n8;
        int n9 = 1;
        if (editable != null) {
            n8 = editable.length();
        } else {
            n8 = 0;
            editable = null;
        }
        Object object = this.a;
        int n10 = R$string.user_setting_feedback_max_len;
        Object object2 = n8;
        Object[] objectArray = new Object[n9];
        objectArray[0] = object2;
        object = ((Context)object).getString(n10, objectArray);
        Object object3 = "getString(...)";
        Intrinsics.g(object, (String)object3);
        n10 = 500;
        if (n8 < n10) {
            object3 = UserSettingFeedbackActivity.k0(this.a);
            if (object3 != null && (object3 = ((i1)object3).i) != null) {
                ((TextView)object3).setText((CharSequence)object);
            }
        } else {
            object2 = this.a;
            int n11 = R$color.base_color_FA5546;
            int n12 = b.getColor((Context)object2, n11);
            object3 = new ForegroundColorSpan(n12);
            object2 = new SpannableStringBuilder((CharSequence)object);
            int n13 = 3;
            n11 = 33;
            ((SpannableStringBuilder)object2).setSpan(object3, 0, n13, n11);
            object = UserSettingFeedbackActivity.k0(this.a);
            if (object != null && (object = ((i1)object).i) != null) {
                ((TextView)object).setText((CharSequence)object2);
            }
        }
        if ((object = UserSettingFeedbackActivity.k0(this.a)) != null && (object = ((i1)object).b) != null) {
            if (n8 < n9) {
                n9 = 0;
            }
            ((View)object).setEnabled(n9 != 0);
        }
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

