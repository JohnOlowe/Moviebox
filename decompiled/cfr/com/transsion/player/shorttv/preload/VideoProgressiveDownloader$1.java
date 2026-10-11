/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.shorttv.preload;

import androidx.media3.common.util.RunnableFutureTask;
import com.transsion.player.shorttv.preload.VideoProgressiveDownloader;

class VideoProgressiveDownloader$1
extends RunnableFutureTask {
    final /* synthetic */ VideoProgressiveDownloader this$0;

    VideoProgressiveDownloader$1(VideoProgressiveDownloader videoProgressiveDownloader) {
        this.this$0 = videoProgressiveDownloader;
    }

    protected void cancelWork() {
        VideoProgressiveDownloader.c(this.this$0).b();
    }

    protected Void doWork() {
        VideoProgressiveDownloader.c(this.this$0).a();
        return null;
    }
}

