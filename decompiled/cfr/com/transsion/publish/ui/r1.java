/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.view.View;
import com.transsion.publish.ui.VideoPreviewActivity;
import kotlin.jvm.functions.Function1;

public final class r1
implements Function1 {
    public final /* synthetic */ VideoPreviewActivity a;

    public /* synthetic */ r1(VideoPreviewActivity videoPreviewActivity) {
        this.a = videoPreviewActivity;
    }

    public final Object invoke(Object object) {
        VideoPreviewActivity videoPreviewActivity = this.a;
        object = (View)object;
        return VideoPreviewActivity.f0(videoPreviewActivity, (View)object);
    }
}

