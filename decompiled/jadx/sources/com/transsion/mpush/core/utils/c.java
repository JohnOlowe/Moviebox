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
import android.net.Uri;
import com.blankj.utilcode.util.ImageUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.TransformationUtils;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* compiled from: source */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f56514a = new c();

    private c() {
    }

    public static /* synthetic */ Bitmap b(c cVar, Context context, Bitmap bitmap, int i11, int i12, int i13, int i14, boolean z10, int i15, Object obj) {
        int i16;
        boolean z11;
        if ((i15 & 32) != 0) {
            i16 = 8;
        } else {
            i16 = i14;
        }
        if ((i15 & 64) != 0) {
            z11 = false;
        } else {
            z11 = z10;
        }
        return cVar.a(context, bitmap, i11, i12, i13, i16, z11);
    }

    public static /* synthetic */ Bitmap h(c cVar, Bitmap bitmap, Integer num, float f11, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            num = null;
        }
        if ((i12 & 4) != 0) {
            f11 = 0.0f;
        }
        if ((i12 & 8) != 0) {
            i11 = -1;
        }
        return cVar.g(bitmap, num, f11, i11);
    }

    public final Bitmap a(Context context, Bitmap bitmap, int i11, int i12, int i13, int i14, boolean z10) {
        Bitmap bitmap2;
        Intrinsics.h(context, "context");
        if (bitmap == null || bitmap.isRecycled()) {
            bitmap2 = BitmapFactory.decodeResource(context.getResources(), i13);
        } else {
            bitmap2 = bitmap;
        }
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return null;
        }
        try {
            BitmapPool bitmapPool = Glide.get(context).getBitmapPool();
            Intrinsics.g(bitmapPool, "getBitmapPool(...)");
            Bitmap centerCrop = TransformationUtils.centerCrop(bitmapPool, bitmap2, i11, i12);
            Bitmap roundedCorners = TransformationUtils.roundedCorners(bitmapPool, centerCrop, i14);
            if (centerCrop != bitmap2) {
                f(centerCrop);
            }
            if (bitmap2 == bitmap && !z10) {
                return roundedCorners;
            }
            f(bitmap2);
            return roundedCorners;
        } catch (Throwable unused) {
            return ImageUtils.g(bitmap2, i11, i12, z10);
        }
    }

    public final int c(float f11) {
        return (int) ((f11 * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public final String d(String str) {
        Intrinsics.h(str, "input");
        try {
            MessageDigest instance = MessageDigest.getInstance("MD5");
            byte[] bytes = str.getBytes(Charsets.f74831b);
            Intrinsics.g(bytes, "getBytes(...)");
            byte[] digest = instance.digest(bytes);
            StringBuilder sb2 = new StringBuilder();
            for (byte b11 : digest) {
                String hexString = Integer.toHexString(b11 & 255);
                if (hexString.length() == 1) {
                    sb2.append('0');
                }
                sb2.append(hexString);
            }
            String sb3 = sb2.toString();
            Intrinsics.g(sb3, "toString(...)");
            Locale locale = Locale.getDefault();
            Intrinsics.g(locale, "getDefault(...)");
            String lowerCase = sb3.toLowerCase(locale);
            Intrinsics.g(lowerCase, "toLowerCase(...)");
            return lowerCase;
        } catch (Exception unused) {
            return "";
        }
    }

    public final String e(String str, String str2) {
        Intrinsics.h(str2, "paramKey");
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            String queryParameter = Uri.parse(StringsKt.Q(str, "%%", "%25%25", false, 4, (Object) null)).getQueryParameter(str2);
            if (queryParameter != null) {
                queryParameter = URLDecoder.decode(queryParameter, StandardCharsets.UTF_8.name());
            }
            return queryParameter;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public final void f(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }

    public final Bitmap g(Bitmap bitmap, Integer num, float f11, int i11) {
        int i12;
        Intrinsics.h(bitmap, "sourceBitmap");
        if (num != null) {
            i12 = num.intValue();
        } else {
            i12 = RangesKt.i(bitmap.getWidth(), bitmap.getHeight());
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i12, i12, true);
        Bitmap createBitmap = Bitmap.createBitmap(i12, i12, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setFilterBitmap(true);
        float f12 = ((float) i12) - f11;
        RectF rectF = new RectF(f11, f11, f12, f12);
        canvas.drawOval(rectF, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        int i13 = (int) f11;
        int i14 = (int) f12;
        canvas.drawBitmap(createScaledBitmap, new Rect(i13, i13, i14, i14), rectF, paint);
        if (f11 > 0.0f) {
            Paint paint2 = new Paint();
            paint2.setAntiAlias(true);
            paint2.setColor(i11);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(f11);
            canvas.drawOval(rectF, paint2);
        }
        return createBitmap;
    }
}
