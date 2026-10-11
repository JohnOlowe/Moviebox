/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.player.longvideo.intercept.VideoContentInterceptManager;
import com.transsion.player.longvideo.intercept.d;
import com.transsion.player.ui.longvideo.a;
import ho.j;

public final class j0
implements Runnable {
    public final /* synthetic */ VideoContentInterceptManager a;
    public final /* synthetic */ int b;
    public final /* synthetic */ PlaybackRecordTable c;
    public final /* synthetic */ j d;
    public final /* synthetic */ d e;
    public final /* synthetic */ a f;

    public /* synthetic */ j0(VideoContentInterceptManager videoContentInterceptManager, int n8, PlaybackRecordTable playbackRecordTable, j j8, d d9, a a9) {
        this.a = videoContentInterceptManager;
        this.b = n8;
        this.c = playbackRecordTable;
        this.d = j8;
        this.e = d9;
        this.f = a9;
    }

    public final void run() {
        VideoContentInterceptManager videoContentInterceptManager = this.a;
        int n8 = this.b;
        PlaybackRecordTable playbackRecordTable = this.c;
        j j8 = this.d;
        d d9 = this.e;
        a a9 = this.f;
        VideoContentInterceptManager.c(videoContentInterceptManager, n8, playbackRecordTable, j8, d9, a9);
    }
}

