/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import com.transsion.ninegridview.ImageInfo;
import com.transsion.ninegridview.preview.q;
import com.transsion.photoview.PhotoView;

public final class p
implements Runnable {
    public final /* synthetic */ q a;
    public final /* synthetic */ ImageInfo b;
    public final /* synthetic */ PhotoView c;

    public /* synthetic */ p(q q8, ImageInfo imageInfo, PhotoView photoView) {
        this.a = q8;
        this.b = imageInfo;
        this.c = photoView;
    }

    public final void run() {
        q q8 = this.a;
        ImageInfo imageInfo = this.b;
        PhotoView photoView = this.c;
        q.c(q8, imageInfo, photoView);
    }
}

