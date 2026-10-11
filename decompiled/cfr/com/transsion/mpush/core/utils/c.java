/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.net.Uri;
import com.blankj.utilcode.util.ImageUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.TransformationUtils;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

public final class c {
    public static final c a;

    static {
        c c9;
        a = c9 = new c();
    }

    private c() {
    }

    public static /* synthetic */ Bitmap b(c c9, Context context, Bitmap bitmap2, int n8, int n9, int n10, int n11, boolean bl, int n12, Object object) {
        boolean bl2;
        int n13 = n12 & 0x20;
        int n14 = n13 != 0 ? (n13 = 8) : n11;
        n13 = n12 & 0x40;
        if (n13 != 0) {
            n13 = 0;
            bl2 = false;
        } else {
            bl2 = bl;
        }
        return c9.a(context, bitmap2, n8, n9, n10, n14, bl2);
    }

    public static /* synthetic */ Bitmap h(c c9, Bitmap bitmap2, Integer n8, float f9, int n9, int n10, Object object) {
        int n11 = n10 & 2;
        if (n11 != 0) {
            n8 = null;
        }
        if ((n11 = n10 & 4) != 0) {
            f9 = 0.0f;
        }
        if ((n10 &= 8) != 0) {
            n9 = -1;
        }
        return c9.g(bitmap2, n8, f9, n9);
    }

    public final Bitmap a(Context object, Bitmap bitmap2, int n8, int n9, int n10, int n11, boolean bl) {
        block13: {
            Bitmap bitmap3;
            block12: {
                boolean bl2;
                Object object2 = "context";
                Intrinsics.h(object, (String)object2);
                if (bitmap2 != null && !(bl2 = bitmap2.isRecycled())) {
                    bitmap3 = bitmap2;
                } else {
                    object2 = ((Context)object).getResources();
                    bitmap3 = BitmapFactory.decodeResource((Resources)object2, n10);
                }
                bl2 = false;
                object2 = null;
                if (bitmap3 == null) {
                    return null;
                }
                boolean bl3 = bitmap3.isRecycled();
                if (bl3) {
                    return null;
                }
                object = Glide.get((Context)object);
                object = ((Glide)object).getBitmapPool();
                object2 = "getBitmapPool(...)";
                Intrinsics.g(object, (String)object2);
                object2 = TransformationUtils.centerCrop((BitmapPool)object, bitmap3, n8, n9);
                object = TransformationUtils.roundedCorners((BitmapPool)object, (Bitmap)object2, n11);
                if (object2 == bitmap3) break block12;
                this.f((Bitmap)object2);
            }
            if (bitmap3 == bitmap2 && !bl) break block13;
            try {
                this.f(bitmap3);
            }
            catch (Throwable throwable) {
                object = ImageUtils.g(bitmap3, n8, n9, bl);
            }
        }
        return object;
    }

    public final int c(float f9) {
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        return (int)(f9 * f10 + 0.5f);
    }

    public final String d(String object) {
        Intrinsics.h(object, "input");
        Object object2 = "MD5";
        object2 = MessageDigest.getInstance((String)object2);
        Object object3 = Charsets.b;
        object = ((String)object).getBytes((Charset)object3);
        object3 = "getBytes(...)";
        Intrinsics.g(object, (String)object3);
        object = ((MessageDigest)object2).digest((byte[])object);
        object2 = new StringBuilder();
        int n8 = ((Object)object).length;
        for (int i8 = 0; i8 < n8; ++i8) {
            String string2;
            block19: {
                int n9 = object[i8] & 0xFF;
                string2 = Integer.toHexString(n9);
                char c9 = string2.length();
                char c10 = '\u0001';
                if (c9 != c10) break block19;
                c9 = '0';
                ((StringBuilder)object2).append(c9);
            }
            ((StringBuilder)object2).append(string2);
            continue;
        }
        object = ((StringBuilder)object2).toString();
        object2 = "toString(...)";
        Intrinsics.g(object, (String)object2);
        object2 = Locale.getDefault();
        object3 = "getDefault(...)";
        Intrinsics.g(object2, (String)object3);
        object = ((String)object).toLowerCase((Locale)object2);
        object2 = "toLowerCase(...)";
        try {
            Intrinsics.g(object, (String)object2);
        }
        catch (Exception exception) {
            object = "";
        }
        return object;
    }

    public final String e(String object, String object2) {
        int n8;
        Intrinsics.h(object2, "paramKey");
        Object object3 = null;
        if (object != null && (n8 = object.length()) != 0) {
            block8: {
                String string2 = "%%";
                String string3 = "%25%25";
                int n9 = 4;
                object = StringsKt.Q((String)object, string2, string3, false, n9, null);
                object = Uri.parse((String)object);
                object = ((Uri)object).getQueryParameter((String)object2);
                if (object == null) break block8;
                object2 = StandardCharsets.UTF_8;
                object2 = ((Charset)object2).name();
                try {
                    object = URLDecoder.decode((String)object, (String)object2);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
            object3 = object;
        }
        return object3;
    }

    public final void f(Bitmap bitmap2) {
        if (bitmap2 == null) {
            return;
        }
        boolean bl = bitmap2.isRecycled();
        if (bl) {
            return;
        }
        bitmap2.recycle();
    }

    public final Bitmap g(Bitmap object, Integer object2, float f9, int n8) {
        int n9;
        String string2 = "sourceBitmap";
        Intrinsics.h(object, string2);
        if (object2 != null) {
            n9 = object2;
        } else {
            n9 = ((Bitmap)object).getWidth();
            int bl = ((Bitmap)object).getHeight();
            n9 = RangesKt.i(n9, bl);
        }
        boolean bl = true;
        object = Bitmap.createScaledBitmap((Bitmap)object, n9, n9, bl);
        Object object3 = Bitmap.Config.ARGB_8888;
        object3 = Bitmap.createBitmap(n9, n9, object3);
        Canvas canvas = new Canvas((Bitmap)object3);
        Paint paint = new Paint();
        paint.setAntiAlias(bl);
        paint.setDither(bl);
        paint.setFilterBitmap(bl);
        float f10 = (float)n9 - f9;
        RectF rectF = new RectF(f9, f9, f10, f10);
        canvas.drawOval(rectF, paint);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        Object object4 = new PorterDuffXfermode(mode);
        paint.setXfermode((Xfermode)object4);
        int n10 = (int)f9;
        n9 = (int)f10;
        object4 = new Rect(n10, n10, n9, n9);
        canvas.drawBitmap((Bitmap)object, (Rect)object4, rectF, paint);
        object = null;
        float f11 = f9 - 0.0f;
        float f12 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
        if (f12 > 0) {
            object = new Paint();
            ((Paint)object).setAntiAlias(bl);
            ((Paint)object).setColor(n8);
            object2 = Paint.Style.STROKE;
            ((Paint)object).setStyle((Paint.Style)((Object)object2));
            ((Paint)object).setStrokeWidth(f9);
            canvas.drawOval(rectF, (Paint)object);
        }
        return object3;
    }
}

