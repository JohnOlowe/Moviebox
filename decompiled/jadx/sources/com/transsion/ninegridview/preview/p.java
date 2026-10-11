package com.transsion.ninegridview.preview;

import com.transsion.ninegridview.ImageInfo;
import com.transsion.photoview.PhotoView;

/* compiled from: source */
public final /* synthetic */ class p implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q f56622a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImageInfo f56623b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PhotoView f56624c;

    public /* synthetic */ p(q qVar, ImageInfo imageInfo, PhotoView photoView) {
        this.f56622a = qVar;
        this.f56623b = imageInfo;
        this.f56624c = photoView;
    }

    public final void run() {
        this.f56622a.j(this.f56623b, this.f56624c);
    }
}
