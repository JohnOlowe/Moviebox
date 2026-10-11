package com.transsion.ninegridview.preview;

import com.transsion.ninegridview.preview.GifImagePreviewActivity;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f56600a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ GifImagePreviewActivity f56601b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f56602c;

    public /* synthetic */ b(Ref.ObjectRef objectRef, GifImagePreviewActivity gifImagePreviewActivity, int i11) {
        this.f56600a = objectRef;
        this.f56601b = gifImagePreviewActivity;
        this.f56602c = i11;
    }

    public final void run() {
        GifImagePreviewActivity.g.b(this.f56600a, this.f56601b, this.f56602c);
    }
}
