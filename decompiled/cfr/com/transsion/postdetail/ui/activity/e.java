/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.activity;

import android.view.MotionEvent;
import android.view.View;
import com.transsion.postdetail.ui.activity.PostFeedbackInputActivity;

public final class e
implements View.OnTouchListener {
    public final /* synthetic */ PostFeedbackInputActivity a;

    public /* synthetic */ e(PostFeedbackInputActivity postFeedbackInputActivity) {
        this.a = postFeedbackInputActivity;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return PostFeedbackInputActivity.m0(this.a, view, motionEvent);
    }
}

