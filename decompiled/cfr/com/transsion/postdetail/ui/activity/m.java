/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.activity;

import com.transsion.postdetail.bean.ReportReason;
import com.transsion.postdetail.ui.activity.PostFeedbackInputActivity;
import kotlin.jvm.functions.Function1;

public final class m
implements Function1 {
    public final /* synthetic */ PostFeedbackInputActivity a;

    public /* synthetic */ m(PostFeedbackInputActivity postFeedbackInputActivity) {
        this.a = postFeedbackInputActivity;
    }

    public final Object invoke(Object object) {
        PostFeedbackInputActivity postFeedbackInputActivity = this.a;
        object = (ReportReason)object;
        return PostFeedbackInputActivity.j0(postFeedbackInputActivity, (ReportReason)object);
    }
}

