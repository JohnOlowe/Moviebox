/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.graphics.Bitmap;
import com.transsion.publish.ui.VideoPreviewActivity;

public final class o1
implements Runnable {
    public final /* synthetic */ VideoPreviewActivity a;
    public final /* synthetic */ Bitmap b;

    public /* synthetic */ o1(VideoPreviewActivity videoPreviewActivity, Bitmap bitmap2) {
        this.a = videoPreviewActivity;
        this.b = bitmap2;
    }

    public final void run() {
        VideoPreviewActivity videoPreviewActivity = this.a;
        Bitmap bitmap2 = this.b;
        VideoPreviewActivity.j0(videoPreviewActivity, bitmap2);
    }
}

