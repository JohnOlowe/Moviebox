/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import android.content.Context;
import com.transsion.baseui.activity.BaseCommonActivity;
import com.transsion.ninegridview.preview.GifImagePreviewActivity;
import com.transsion.ninegridview.preview.GifImagePreviewFragment;
import com.transsion.photoview.i;
import kotlin.jvm.internal.Intrinsics;

public final class GifImagePreviewFragment$b
implements i {
    final /* synthetic */ GifImagePreviewFragment a;

    GifImagePreviewFragment$b(GifImagePreviewFragment gifImagePreviewFragment) {
        this.a = gifImagePreviewFragment;
    }

    public void a() {
        Context context = this.a.getContext();
        boolean bl = context instanceof GifImagePreviewActivity;
        if (bl) {
            context = this.a.getContext();
            String string2 = "null cannot be cast to non-null type com.transsion.ninegridview.preview.GifImagePreviewActivity";
            Intrinsics.f(context, string2);
            context = (GifImagePreviewActivity)context;
            ((BaseCommonActivity)context).finish();
        }
    }
}

