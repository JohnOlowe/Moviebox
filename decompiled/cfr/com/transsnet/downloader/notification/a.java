/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.notification;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.blankj.utilcode.util.ImageUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.TransformationUtils;
import com.transsion.lib.push.R$mipmap;
import kotlin.jvm.internal.Intrinsics;

public final class a {
    public static final a a;

    static {
        a a9;
        a = a9 = new a();
    }

    private a() {
    }

    public static /* synthetic */ Bitmap d(a a9, Context context, Bitmap bitmap2, int n8, int n9, boolean bl, int n10, int n11, Object object) {
        if ((n11 &= 0x20) != 0) {
            n10 = dk.a.b(8);
        }
        return a9.c(context, bitmap2, n8, n9, bl, n10);
    }

    public final Bitmap a(Context object, Bitmap bitmap2, int n8, int n9, boolean bl, int n10, int n11) {
        block12: {
            String string2 = "context";
            Intrinsics.h(object, string2);
            if (bitmap2 != null) {
                block13: {
                    boolean bl2 = bitmap2.isRecycled();
                    if (bl2) break block12;
                    object = Glide.get((Context)object);
                    object = ((Glide)object).getBitmapPool();
                    Object object2 = "getBitmapPool(...)";
                    Intrinsics.g(object, (String)object2);
                    object2 = TransformationUtils.centerCrop((BitmapPool)object, bitmap2, n8, n9);
                    object = TransformationUtils.roundedCorners((BitmapPool)object, (Bitmap)object2, n11);
                    this.b((Bitmap)object2);
                    if (!bl) break block13;
                    this.b(bitmap2);
                }
                return object;
            }
        }
        try {
            object = ((Context)object).getResources();
        }
        catch (Throwable throwable) {
            return ImageUtils.g(bitmap2, n8, n9, bl);
        }
        return BitmapFactory.decodeResource((Resources)object, n10);
    }

    public final void b(Bitmap bitmap2) {
        if (bitmap2 == null) {
            return;
        }
        boolean bl = bitmap2.isRecycled();
        if (bl) {
            return;
        }
        bitmap2.recycle();
    }

    public final Bitmap c(Context object, Bitmap bitmap2, int n8, int n9, boolean bl, int n10) {
        boolean bl2;
        String string2 = "context";
        Intrinsics.h(object, string2);
        if (bitmap2 != null && !(bl2 = bitmap2.isRecycled())) {
            int n11 = R$mipmap.notification_placeholder;
            return this.a((Context)object, bitmap2, n8, n9, bl, n11, n10);
        }
        object = ((Context)object).getResources();
        int n12 = R$mipmap.notification_placeholder;
        return BitmapFactory.decodeResource((Resources)object, n12);
    }
}

