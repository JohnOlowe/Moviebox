/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback;

import android.view.MotionEvent;
import android.view.View;
import com.transsion.usercenter.setting.labelsfeedback.LabelsFeedbackActivity;

public final class k
implements View.OnTouchListener {
    public final /* synthetic */ LabelsFeedbackActivity a;

    public /* synthetic */ k(LabelsFeedbackActivity labelsFeedbackActivity) {
        this.a = labelsFeedbackActivity;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return LabelsFeedbackActivity.j0(this.a, view, motionEvent);
    }
}

