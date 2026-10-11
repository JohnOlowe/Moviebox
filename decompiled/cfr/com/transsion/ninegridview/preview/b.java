/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import com.transsion.ninegridview.preview.GifImagePreviewActivity;
import com.transsion.ninegridview.preview.GifImagePreviewActivity$g;
import kotlin.jvm.internal.Ref$ObjectRef;

public final class b
implements Runnable {
    public final /* synthetic */ Ref$ObjectRef a;
    public final /* synthetic */ GifImagePreviewActivity b;
    public final /* synthetic */ int c;

    public /* synthetic */ b(Ref$ObjectRef ref$ObjectRef, GifImagePreviewActivity gifImagePreviewActivity, int n8) {
        this.a = ref$ObjectRef;
        this.b = gifImagePreviewActivity;
        this.c = n8;
    }

    public final void run() {
        Ref$ObjectRef ref$ObjectRef = this.a;
        GifImagePreviewActivity gifImagePreviewActivity = this.b;
        int n8 = this.c;
        GifImagePreviewActivity$g.a(ref$ObjectRef, gifImagePreviewActivity, n8);
    }
}

