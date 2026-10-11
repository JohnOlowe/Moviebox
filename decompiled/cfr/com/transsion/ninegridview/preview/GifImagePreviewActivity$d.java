/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.ninegridview.R$string;
import com.transsion.ninegridview.preview.GifImagePreviewActivity;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import uh.b;
import uh.b$a;

public final class GifImagePreviewActivity$d
implements RequestListener {
    final /* synthetic */ GifImagePreviewActivity a;
    final /* synthetic */ Image b;

    GifImagePreviewActivity$d(GifImagePreviewActivity gifImagePreviewActivity, Image image) {
        this.a = gifImagePreviewActivity;
        this.b = image;
    }

    public boolean a(File file, Object object, Target object2, DataSource dataSource, boolean bl) {
        Intrinsics.h(file, "resource");
        String string2 = "model";
        Intrinsics.h(object, string2);
        Intrinsics.h(object2, "target");
        Intrinsics.h((Object)dataSource, "dataSource");
        object = this.a;
        object2 = this.b;
        object2 = object2 != null ? ((Image)object2).getUrl() : null;
        GifImagePreviewActivity.access$saveToAlbum((GifImagePreviewActivity)object, file, (String)object2);
        return false;
    }

    public boolean onLoadFailed(GlideException object, Object object2, Target target, boolean bl) {
        Intrinsics.h(target, "target");
        object = uh.b.a;
        int n8 = R$string.download_failed;
        ((b$a)object).d(n8);
        return false;
    }
}

