/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.speech;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import com.transsion.search.R$mipmap;
import com.transsion.search_pugc.speech.SpeechRecognizerVolumeCircleView$MicState;
import com.transsion.search_pugc.speech.SpeechRecognizerVolumeCircleView$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SpeechRecognizerVolumeCircleView
extends View {
    private SpeechRecognizerVolumeCircleView$MicState a;
    private float b;
    private float c;
    private long d;
    private int e;
    private Bitmap f;
    private Bitmap g;
    private int[] h;
    private final Bitmap i;
    private final Bitmap j;
    private final Paint k;
    private final Paint l;
    private final ValueAnimator m;

    public SpeechRecognizerVolumeCircleView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public SpeechRecognizerVolumeCircleView(Context object, AttributeSet object2) {
        int n8;
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2);
        object2 = SpeechRecognizerVolumeCircleView$MicState.NORMAL;
        this.a = object2;
        this.d = 1000L;
        this.e = n8 = this.b(80);
        n8 = Color.parseColor("#2166E5");
        int n9 = Color.parseColor("#1DD171");
        object2 = new int[]{n8, n9};
        this.h = (int[])object2;
        object2 = ((Context)object).getResources();
        n9 = R$mipmap.sr_icon_normal;
        object2 = BitmapFactory.decodeResource((Resources)object2, n9);
        Object object3 = "decodeResource(...)";
        Intrinsics.g(object2, (String)object3);
        this.i = object2;
        Object object4 = ((Context)object).getResources();
        int n10 = R$mipmap.sr_icon_active;
        object4 = BitmapFactory.decodeResource((Resources)object4, n10);
        Intrinsics.g(object4, (String)object3);
        this.j = object4;
        object3 = new Paint();
        ((Paint)object3).setColor(-65536);
        Object object5 = Paint.Style.STROKE;
        ((Paint)object3).setStyle((Paint.Style)((Object)object5));
        float f9 = ((Context)object).getResources().getDisplayMetrics().density;
        ((Paint)object3).setStrokeWidth(f9);
        boolean bl = true;
        ((Paint)object3).setAntiAlias(bl);
        this.k = object3;
        object3 = new Paint();
        ((Paint)object3).setStyle((Paint.Style)((Object)object5));
        float f10 = this.b(2);
        ((Paint)object3).setStrokeWidth(f10);
        ((Paint)object3).setAntiAlias(bl);
        this.l = object3;
        object3 = new ValueAnimator();
        super();
        ((ValueAnimator)object3).setInterpolator((TimeInterpolator)object5);
        super(this);
        ((ValueAnimator)object3).addUpdateListener((ValueAnimator.AnimatorUpdateListener)object5);
        this.m = object3;
        n9 = this.e;
        object2 = Bitmap.createScaledBitmap((Bitmap)object2, n9, n9, bl);
        object3 = "createScaledBitmap(...)";
        Intrinsics.g(object2, (String)object3);
        this.f = object2;
        n8 = this.e;
        object = Bitmap.createScaledBitmap((Bitmap)object4, n8, n8, bl);
        Intrinsics.g(object, (String)object3);
        this.g = object;
        object = this.h;
        this.setLoadingGradientColors((int[])object);
    }

    public /* synthetic */ SpeechRecognizerVolumeCircleView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public static /* synthetic */ void a(SpeechRecognizerVolumeCircleView speechRecognizerVolumeCircleView, ValueAnimator valueAnimator) {
        SpeechRecognizerVolumeCircleView.c(speechRecognizerVolumeCircleView, valueAnimator);
    }

    private final int b(int n8) {
        float f9 = n8;
        DisplayMetrics displayMetrics = this.getContext().getResources().getDisplayMetrics();
        return (int)TypedValue.applyDimension(1, f9, displayMetrics);
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final void c(SpeechRecognizerVolumeCircleView speechRecognizerVolumeCircleView, ValueAnimator valueAnimator) {
        double d9;
        float f9;
        Intrinsics.h(valueAnimator, "animation");
        Object object = valueAnimator.getAnimatedValue();
        String string2 = "null cannot be cast to non-null type kotlin.Float";
        Intrinsics.f(object, string2);
        speechRecognizerVolumeCircleView.b = f9 = ((Float)object).floatValue();
        float f10 = valueAnimator.getAnimatedFraction();
        object = speechRecognizerVolumeCircleView.k;
        double d10 = f10;
        double d11 = 0.5;
        double d12 = d10 == d11 ? 0 : (d10 < d11 ? -1 : 1);
        int n8 = 255;
        if (d12 <= 0) {
            d9 = n8;
            d12 = 1.0;
            f10 = Float.MIN_VALUE;
            double d13 = d12;
            d9 *= (d13 -= (d10 *= d11));
        } else {
            d9 = n8;
            d10 = (d10 - d11) * d11;
            d9 *= (d11 -= d10);
        }
        d12 = (int)d9;
        ((Paint)object).setAlpha((int)d12);
        speechRecognizerVolumeCircleView.invalidate();
    }

    private final void d() {
        int n8 = this.e;
        int n9 = 2;
        float f9 = n8 / n9;
        int n10 = this.getWidth();
        int n11 = this.getHeight();
        float f10 = Math.min(n10, n11) / n9;
        float f11 = this.k.getStrokeWidth();
        float f12 = n9;
        ValueAnimator valueAnimator = this.m;
        float[] fArray = new float[n9];
        fArray[0] = f9;
        fArray[1] = f10 -= (f11 /= f12);
        valueAnimator.setFloatValues(fArray);
        ValueAnimator valueAnimator2 = this.m;
        long l8 = this.d;
        valueAnimator2.setDuration(l8);
        this.m.setRepeatCount(-1);
        this.m.start();
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.m.cancel();
    }

    protected void onDraw(Canvas canvas) {
        Intrinsics.h(canvas, "canvas");
        super.onDraw(canvas);
        Object object = this.a;
        int[] nArray = SpeechRecognizerVolumeCircleView$a.a;
        int n8 = object.ordinal();
        n8 = nArray[n8];
        int n9 = 1;
        float f9 = Float.MIN_VALUE;
        int n10 = 2;
        float f10 = 2.8E-45f;
        if (n8 != n9) {
            n9 = 0;
            f9 = 0.0f;
            nArray = null;
            if (n8 != n10) {
                object = this.f;
                int n11 = this.getWidth();
                int n12 = this.e;
                n11 = (n11 - n12) / n10;
                n12 = this.getHeight();
                int n13 = this.e;
                n12 = (n12 - n13) / n10;
                f10 = n11;
                float f11 = n12;
                canvas.drawBitmap((Bitmap)object, f10, f11, null);
            } else {
                object = this.g;
                int n14 = this.getWidth();
                int n15 = this.e;
                n14 = (n14 - n15) / n10;
                n15 = this.getHeight();
                int n16 = this.e;
                n15 = (n15 - n16) / n10;
                int n17 = n16 / 2 + n14;
                float f12 = n17;
                n16 = n16 / n10 + n15;
                f10 = n16;
                float f13 = this.b;
                Paint paint = this.k;
                canvas.drawCircle(f12, f10, f13, paint);
                f10 = n14;
                float f14 = n15;
                canvas.drawBitmap((Bitmap)object, f10, f14, null);
            }
        } else {
            float f15;
            float f16 = this.getWidth() / n10;
            n9 = this.getHeight() / n10;
            f9 = n9;
            int n18 = this.e / n10;
            f10 = n18;
            float f17 = f16 - f10;
            float f18 = f9 - f10;
            float f19 = f16 + f10;
            float f20 = f9 + f10;
            float f21 = this.c;
            Paint paint = this.l;
            float f22 = 270.0f;
            canvas.drawArc(f17, f18, f19, f20, f21, f22, false, paint);
            this.c = f15 = this.c + 5.0f;
            n8 = 1135869952;
            f16 = 360.0f;
            float f23 = f15 == f16 ? 0 : (f15 > f16 ? 1 : -1);
            if (f23 > 0) {
                f23 = 0.0f;
                f15 = 0.0f;
                canvas = null;
                this.c = 0.0f;
            }
            this.postInvalidateOnAnimation();
        }
    }

    public final void setActiveAnimationDuration(long l8) {
        this.d = l8;
    }

    public final void setActiveCircleColor(int n8) {
        this.k.setColor(n8);
        this.invalidate();
    }

    public final void setActiveStrokeWidth(int n8) {
        Paint paint = this.k;
        float f9 = this.b(n8);
        paint.setStrokeWidth(f9);
        this.invalidate();
    }

    public final void setLoadingGradientColors(int[] nArray) {
        float[] fArray;
        Intrinsics.h(nArray, "colors");
        this.h = nArray;
        float f9 = this.getWidth() / 2;
        float f10 = this.getHeight() / 2;
        Paint paint = this.l;
        int n8 = nArray[0];
        int n9 = nArray[1];
        nArray = new int[]{n8, n9, n9, n8};
        float[] fArray2 = fArray = new float[4];
        float[] fArray3 = fArray;
        fArray2[0] = 0.0f;
        fArray3[1] = 0.5f;
        fArray2[2] = 0.75f;
        fArray3[3] = 1.0f;
        SweepGradient sweepGradient = new SweepGradient(f9, f10, nArray, fArray);
        paint.setShader(sweepGradient);
        this.invalidate();
    }

    public final void setLoadingStrokeWidth(int n8) {
        Paint paint = this.l;
        float f9 = this.b(n8);
        paint.setStrokeWidth(f9);
        this.invalidate();
    }

    public final void setMicIconSize(int n8) {
        this.e = n8 = this.b(n8);
        Object object = this.i;
        boolean bl = true;
        Bitmap bitmap2 = Bitmap.createScaledBitmap((Bitmap)object, n8, n8, bl);
        object = "createScaledBitmap(...)";
        Intrinsics.g(bitmap2, (String)object);
        this.f = bitmap2;
        bitmap2 = this.j;
        int n9 = this.e;
        bitmap2 = Bitmap.createScaledBitmap(bitmap2, n9, n9, bl);
        Intrinsics.g(bitmap2, (String)object);
        this.g = bitmap2;
        this.invalidate();
    }

    public final void setMicState(SpeechRecognizerVolumeCircleView$MicState object) {
        Intrinsics.h(object, "state");
        this.a = object;
        SpeechRecognizerVolumeCircleView$MicState speechRecognizerVolumeCircleView$MicState = SpeechRecognizerVolumeCircleView$MicState.ACTIVE;
        if (object == speechRecognizerVolumeCircleView$MicState) {
            this.d();
        } else {
            object = this.m;
            ((ValueAnimator)object).cancel();
        }
        this.invalidate();
    }
}

