/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import com.transsion.ninegridview.preview.ImagePreviewActivity;
import java.io.File;
import kotlin.jvm.functions.Function2;

public final class f
implements Function2 {
    public final /* synthetic */ ImagePreviewActivity a;
    public final /* synthetic */ long b;

    public /* synthetic */ f(ImagePreviewActivity imagePreviewActivity, long l8) {
        this.a = imagePreviewActivity;
        this.b = l8;
    }

    public final Object invoke(Object object, Object object2) {
        ImagePreviewActivity imagePreviewActivity = this.a;
        long l8 = this.b;
        boolean bl = (Boolean)object;
        object2 = (File)object2;
        return ImagePreviewActivity.l0(imagePreviewActivity, l8, bl, (File)object2);
    }
}

