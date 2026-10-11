/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.wheel;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.target.Target;
import com.transsion.bean.lottery.LotteryDrawResultEntity$LotteryResultBean;
import com.transsion.bean.lottery.LotteryUserActivityInfoPriceBean;
import com.transsion.bean.lottery.LotteryUserActivityInfoPriceItemsBean;
import com.transsion.commercialization.task.wheel.LuckyWheelView$IndicatorState;
import com.transsion.commercialization.task.wheel.LuckyWheelView$a;
import com.transsion.commercialization.task.wheel.LuckyWheelView$b;
import com.transsion.commercialization.task.wheel.LuckyWheelView$c;
import com.transsion.commercialization.task.wheel.LuckyWheelView$d;
import com.transsion.commercialization.task.wheel.a;
import com.transsion.commercialization.task.wheel.b;
import com.transsion.commercialization.task.wheel.c;
import com.transsion.commercialization.task.wheel.d;
import com.transsion.commercialization.task.wheel.e;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class LuckyWheelView
extends View {
    private LuckyWheelView$IndicatorState a;
    private e b;
    private final List c;
    private final Map d;
    private float e;
    private final List f;
    private boolean g;
    private final Paint h;
    private final Paint i;
    private final Paint j;
    private final RectF k;
    private final Path l;
    private final Path m;
    private final RectF n;
    private final int o;
    private final int p;
    private final float q;
    private Bitmap r;
    private final float s;
    private float t;
    private float u;
    private float v;
    private ValueAnimator w;
    private float x;
    private float y;

    public LuckyWheelView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public LuckyWheelView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public LuckyWheelView(Context context, AttributeSet object, int n8) {
        float f9;
        int n9;
        Intrinsics.h(context, "context");
        super(context, (AttributeSet)object, n8);
        n8 = 1;
        this.setLayerType(n8, null);
        object = LuckyWheelView$IndicatorState.IDLE;
        this.a = object;
        super();
        this.c = object;
        super();
        this.d = object;
        super();
        this.f = object;
        super(n8);
        this.h = object;
        super(n8);
        ((Paint)object).setColor(-65536);
        float f10 = 3.0f;
        ((Paint)object).setStrokeWidth(f10);
        this.i = object;
        object = new Paint(n8);
        ((Paint)object).setColor(-16776961);
        ((Paint)object).setStrokeWidth(f10);
        this.j = object;
        this.k = object = new RectF();
        this.l = object = new Path();
        this.m = object = new Path();
        this.n = object = new RectF();
        this.o = n9 = Color.parseColor("#FFF5E2");
        this.p = n9 = Color.parseColor("#FFFFFF");
        this.q = 0.05f;
        this.s = f9 = context.getResources().getDisplayMetrics().density * 96.0f;
        this.u = 20.0f;
        this.x = 0.33f;
        this.y = 0.65f;
    }

    public /* synthetic */ LuckyWheelView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ void a(LuckyWheelView luckyWheelView, ValueAnimator valueAnimator) {
        LuckyWheelView.k(luckyWheelView, valueAnimator);
    }

    public static final /* synthetic */ Map access$getBitmapCache$p(LuckyWheelView luckyWheelView) {
        return luckyWheelView.d;
    }

    public static final /* synthetic */ e access$getStateListener$p(LuckyWheelView luckyWheelView) {
        return luckyWheelView.b;
    }

    public static final /* synthetic */ void access$setCurrentAngularSpeed$p(LuckyWheelView luckyWheelView, float f9) {
        luckyWheelView.v = f9;
    }

    public static final /* synthetic */ void access$setIndicatorState$p(LuckyWheelView luckyWheelView, LuckyWheelView$IndicatorState luckyWheelView$IndicatorState) {
        luckyWheelView.a = luckyWheelView$IndicatorState;
    }

    public static final /* synthetic */ void access$setIndicatorWorldAngle$p(LuckyWheelView luckyWheelView, float f9) {
        luckyWheelView.t = f9;
    }

    public static final /* synthetic */ void access$startStableSpin(LuckyWheelView luckyWheelView) {
        luckyWheelView.m();
    }

    public static /* synthetic */ void b(LuckyWheelView luckyWheelView, ValueAnimator valueAnimator) {
        LuckyWheelView.h(luckyWheelView, valueAnimator);
    }

    public static /* synthetic */ void c(LuckyWheelView luckyWheelView, ValueAnimator valueAnimator) {
        LuckyWheelView.n(luckyWheelView, valueAnimator);
    }

    public static /* synthetic */ void d(LuckyWheelView luckyWheelView, ValueAnimator valueAnimator) {
        LuckyWheelView.l(luckyWheelView, valueAnimator);
    }

    private final void e(Path path, float f9, float f10, float f11, float f12, float f13, boolean bl) {
        float f14;
        RectF rectF = this.n;
        float f15 = (f11 += f9) - f12;
        float f16 = f10 - f12;
        float f17 = f11 + f12;
        rectF.set(f15, f16, f17, f12 += f10);
        Path path2 = new Path();
        path2.moveTo(f11, f10);
        Object object = this.n;
        if (bl) {
            int n8 = -1028390912;
            f14 = -90.0f;
        } else {
            int n9 = 1119092736;
            f14 = 90.0f;
        }
        path2.arcTo((RectF)object, 180.0f, f14);
        path2.close();
        object = new Matrix();
        ((Matrix)object).setRotate(f13, f9, f10);
        path2.transform((Matrix)object);
        path.addPath(path2);
    }

    private final void f(Canvas canvas, float f9, float f10) {
        Bitmap bitmap2 = this.r;
        if (bitmap2 == null) {
            return;
        }
        float f11 = this.s / 2.0f;
        canvas.save();
        float f12 = this.t;
        canvas.rotate(f12, f9, f10);
        float f13 = f9 - f11;
        float f14 = f10 - f11;
        float f15 = f9 + f11;
        float f16 = f10 + f11;
        RectF rectF = new RectF(f13, f14, f15, f16);
        f10 = 0.0f;
        canvas.drawBitmap(bitmap2, null, rectF, null);
        boolean bl = this.g;
        if (bl) {
            Paint paint = this.j;
            canvas.drawLine(f9, f14, f9, f16, paint);
        }
        canvas.restore();
    }

    private final void g(Canvas canvas, Bitmap bitmap2, float f9, float f10, float f11, float f12, float f13) {
        float f14 = 2.0f;
        double d9 = Math.toRadians(f9 + (f10 /= f14));
        float f15 = this.y * f13;
        double d10 = f11;
        double d11 = f15;
        double d12 = Math.cos(d9) * d11;
        f11 = (float)(d10 + d12);
        double d13 = f12;
        d9 = Math.sin(d9);
        f9 = (float)(d13 + (d11 *= d9));
        f10 = this.x;
        f13 = f13 * f10 / f14;
        f12 = f11 - f13;
        f14 = f9 - f13;
        RectF rectF = new RectF(f12, f14, f11 += f13, f9 += f13);
        canvas.drawBitmap(bitmap2, null, rectF, null);
    }

    private static final void h(LuckyWheelView luckyWheelView, ValueAnimator object) {
        float f9;
        Intrinsics.h(object, "it");
        object = ((ValueAnimator)object).getAnimatedValue();
        Intrinsics.f(object, "null cannot be cast to non-null type kotlin.Float");
        luckyWheelView.t = f9 = ((Float)object).floatValue();
        luckyWheelView.invalidate();
    }

    private final void i() {
        boolean bl;
        Iterator iterator = ((Iterable)this.c).iterator();
        while (bl = iterator.hasNext()) {
            LotteryUserActivityInfoPriceItemsBean lotteryUserActivityInfoPriceItemsBean = (LotteryUserActivityInfoPriceItemsBean)iterator.next();
            RequestBuilder requestBuilder = Glide.with(this).asBitmap();
            Object object = lotteryUserActivityInfoPriceItemsBean.getImgUrl();
            requestBuilder = requestBuilder.load((String)object);
            object = new LuckyWheelView$b(this, lotteryUserActivityInfoPriceItemsBean);
            requestBuilder.into((Target)object);
        }
    }

    private final void j() {
        Object object = this.w;
        if (object != null) {
            ((ValueAnimator)object).cancel();
        }
        object = LuckyWheelView$IndicatorState.STOPPING;
        this.a = object;
        float f9 = this.t;
        float f10 = 360.0f;
        float f11 = f9 % f10;
        float f12 = 1.0f;
        float f13 = (f11 = (f10 - f11) % f10) - f12;
        float f14 = f13 == 0.0f ? 0 : (f13 < 0.0f ? -1 : 1);
        if (f14 < 0) {
            f11 += f10;
        }
        Object object2 = new float[]{f9, f11 += f9};
        object = ValueAnimator.ofFloat(object2);
        ((ValueAnimator)object).setDuration(1200L);
        object2 = new DecelerateInterpolator;
        object2();
        ((ValueAnimator)object).setInterpolator((TimeInterpolator)object2);
        object2 = new d;
        object2(this);
        ((ValueAnimator)object).addUpdateListener((ValueAnimator.AnimatorUpdateListener)object2);
        object2 = new LuckyWheelView$c;
        object2(this);
        ((Animator)object).addListener((Animator.AnimatorListener)object2);
        ((ValueAnimator)object).start();
        this.w = object;
    }

    private static final void k(LuckyWheelView luckyWheelView, ValueAnimator object) {
        float f9;
        Intrinsics.h(object, "it");
        object = ((ValueAnimator)object).getAnimatedValue();
        Intrinsics.f(object, "null cannot be cast to non-null type kotlin.Float");
        luckyWheelView.t = f9 = ((Float)object).floatValue();
        luckyWheelView.invalidate();
    }

    private static final void l(LuckyWheelView luckyWheelView, ValueAnimator object) {
        float f9;
        float f10;
        Intrinsics.h(object, "it");
        object = ((ValueAnimator)object).getAnimatedValue();
        Intrinsics.f(object, "null cannot be cast to non-null type kotlin.Float");
        luckyWheelView.v = f10 = ((Float)object).floatValue();
        luckyWheelView.t = f9 = (luckyWheelView.t + f10) % 360.0f;
        luckyWheelView.invalidate();
    }

    private final void m() {
        Object object = this.a;
        Object object2 = LuckyWheelView$IndicatorState.ACCELERATING;
        if (object != object2) {
            return;
        }
        object = LuckyWheelView$IndicatorState.SPINNING;
        this.a = object;
        object = this.b;
        if (object != null) {
            object.a();
        }
        if ((object = this.w) != null) {
            ((ValueAnimator)object).cancel();
        }
        object = new float[2];
        Object object3 = object;
        object3[0] = (LuckyWheelView$IndicatorState)0.0f;
        object3[1] = (LuckyWheelView$IndicatorState)1.0f;
        object = ValueAnimator.ofFloat((float[])object);
        ((ValueAnimator)object).setDuration(16);
        ((ValueAnimator)object).setRepeatCount(-1);
        object2 = new a(this);
        ((ValueAnimator)object).addUpdateListener((ValueAnimator.AnimatorUpdateListener)object2);
        ((ValueAnimator)object).start();
        this.w = object;
    }

    private static final void n(LuckyWheelView luckyWheelView, ValueAnimator valueAnimator) {
        float f9;
        float f10;
        Intrinsics.h(valueAnimator, "it");
        luckyWheelView.v = f10 = luckyWheelView.u;
        luckyWheelView.t = f9 = (luckyWheelView.t + f10) % 360.0f;
        luckyWheelView.invalidate();
    }

    private final Bitmap o(Drawable object) {
        int n8 = object instanceof BitmapDrawable;
        if (n8 != 0) {
            object = ((BitmapDrawable)object).getBitmap();
            Intrinsics.g(object, "getBitmap(...)");
            return object;
        }
        n8 = ((Drawable)object).getIntrinsicWidth();
        int n9 = ((Drawable)object).getIntrinsicHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmap2 = Bitmap.createBitmap(n8, n9, config);
        Intrinsics.g(bitmap2, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmap2);
        int n10 = canvas.getWidth();
        int n11 = canvas.getHeight();
        ((Drawable)object).setBounds(0, 0, n10, n11);
        ((Drawable)object).draw(canvas);
        return bitmap2;
    }

    public final void endIndicator(LotteryDrawResultEntity$LotteryResultBean object) {
        Object object2;
        Object object3;
        float f9;
        int n8;
        int n9;
        float f10;
        int n10;
        Object object4;
        Object object5;
        block8: {
            int n11 = 1;
            object5 = null;
            object4 = this.a;
            LuckyWheelView$IndicatorState luckyWheelView$IndicatorState = LuckyWheelView$IndicatorState.SPINNING;
            if (object4 != luckyWheelView$IndicatorState) {
                return;
            }
            object4 = this.c.iterator();
            n10 = 0;
            luckyWheelView$IndicatorState = null;
            f10 = 0.0f;
            while (true) {
                n9 = object4.hasNext();
                n8 = -1;
                f9 = 0.0f / 0.0f;
                if (n9 == 0) break;
                object3 = ((LotteryUserActivityInfoPriceItemsBean)object4.next()).getId();
                n9 = Intrinsics.c(object3, object2 = object != null && (object2 = ((LotteryDrawResultEntity$LotteryResultBean)object).getPrice()) != null ? ((LotteryUserActivityInfoPriceBean)object2).getId() : null);
                if (n9 == 0) {
                    n10 += n11;
                    continue;
                }
                break block8;
                break;
            }
            n10 = n8;
            f10 = f9;
        }
        if (n10 == n8) {
            object = this.b;
            if (object != null) {
                String string2 = "\u5956\u54c1\u5217\u8868\u4e2d\u6ca1\u6709\u76ee\u6807ID";
                object.f(string2);
            }
            this.j();
            return;
        }
        object4 = (LotteryUserActivityInfoPriceItemsBean)this.c.get(n10);
        object3 = LuckyWheelView$IndicatorState.STOPPING;
        this.a = object3;
        object3 = this.b;
        if (object3 != null) {
            object3.b((LotteryUserActivityInfoPriceItemsBean)object4);
        }
        if ((object4 = this.w) != null) {
            ((ValueAnimator)object4).cancel();
        }
        float f11 = n10;
        f10 = this.e;
        f11 *= f10;
        f10 = this.t;
        n9 = 1135869952;
        float f12 = 360.0f;
        f9 = f10 % f12;
        f11 -= f9;
        f9 = 0.0f;
        float f13 = f11 - 0.0f;
        n8 = f13 == 0.0f ? 0 : (f13 < 0.0f ? -1 : 1);
        if (n8 < 0) {
            f11 += f12;
        }
        f10 += (f11 += 720.0f);
        f11 = this.v / 20.0f;
        long l8 = RangesKt.n((long)((float)2200L * f11), 1500L, 3500L);
        f11 = this.t;
        object2 = new float[2];
        object2[0] = f11;
        object2[n11] = f10;
        ValueAnimator valueAnimator = ValueAnimator.ofFloat((float[])object2);
        valueAnimator.setDuration(l8);
        object5 = new DecelerateInterpolator();
        valueAnimator.setInterpolator((TimeInterpolator)object5);
        object5 = new b(this);
        valueAnimator.addUpdateListener((ValueAnimator.AnimatorUpdateListener)object5);
        object5 = new LuckyWheelView$a(this, (LotteryDrawResultEntity$LotteryResultBean)object);
        valueAnimator.addListener((Animator.AnimatorListener)object5);
        valueAnimator.start();
        this.w = valueAnimator;
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Object object = this.w;
        if (object != null) {
            object.cancel();
        }
        object = LuckyWheelView$IndicatorState.IDLE;
        this.a = object;
        this.d.clear();
    }

    protected void onDraw(Canvas canvas) {
        float f9;
        int n8;
        Object object;
        float f10;
        float f11;
        LuckyWheelView luckyWheelView = this;
        Canvas canvas2 = canvas;
        Intrinsics.h(canvas, "canvas");
        super.onDraw(canvas);
        Object object2 = this.c;
        boolean bl = object2.isEmpty();
        if (bl) {
            return;
        }
        float f12 = this.k.centerX();
        float f13 = this.k.centerY();
        object2 = this.k;
        float f14 = ((RectF)object2).width();
        float f15 = 2.0f;
        float f16 = f14 / f15;
        f14 = this.q;
        float f17 = f16 * f14;
        f14 = this.e / f15;
        int n9 = -1028390912;
        float f18 = -90.0f;
        f14 = f18 - f14;
        Object object3 = this.c;
        Iterator iterator = object3.iterator();
        int n10 = 0;
        float f19 = f14;
        int n11 = 0;
        float f20 = 0.0f;
        while (bl = iterator.hasNext()) {
            object2 = iterator.next();
            int n12 = n11 + 1;
            if (n11 < 0) {
                CollectionsKt.u();
            }
            object2 = (LotteryUserActivityInfoPriceItemsBean)object2;
            luckyWheelView.l.reset();
            luckyWheelView.l.moveTo(f12, f13);
            object2 = luckyWheelView.l;
            object3 = luckyWheelView.k;
            float f21 = luckyWheelView.e;
            ((Path)object2).arcTo((RectF)object3, f19, f21);
            luckyWheelView.l.close();
            luckyWheelView.m.reset();
            object3 = luckyWheelView.m;
            boolean bl2 = true;
            float f22 = Float.MIN_VALUE;
            object2 = this;
            f21 = f12;
            f11 = f13;
            f10 = f16;
            n9 = n11;
            f20 = f19;
            float f23 = f19;
            f19 = f22;
            this.e((Path)object3, f12, f13, f16, f17, f20, bl2);
            object3 = luckyWheelView.m;
            f14 = luckyWheelView.e;
            f19 = 0.0f;
            this.e((Path)object3, f12, f13, f16, f17, f20 += f14, false);
            object2 = luckyWheelView.l;
            object3 = luckyWheelView.m;
            object = Path.Op.DIFFERENCE;
            ((Path)object2).op((Path)object3, (Path.Op)((Object)object));
            object2 = luckyWheelView.h;
            n8 = (n11 %= 2) == 0 ? luckyWheelView.o : luckyWheelView.p;
            ((Paint)object2).setColor(n8);
            object2 = luckyWheelView.l;
            object3 = luckyWheelView.h;
            canvas2.drawPath((Path)object2, (Paint)object3);
            bl = luckyWheelView.g;
            if (bl) {
                double d9 = ((Number)luckyWheelView.f.get(n9)).doubleValue();
                double d10 = Math.cos(d9);
                f21 = (float)d10 * f16;
                f11 = f12 + f21;
                d9 = Math.sin(d9);
                f14 = (float)d9 * f16;
                f10 = f13 + f14;
                Paint paint = luckyWheelView.i;
                object2 = canvas;
                f9 = f12;
                f21 = f13;
                canvas.drawLine(f12, f13, f11, f10, paint);
            }
            f14 = luckyWheelView.e;
            f19 = f23 + f14;
            n11 = n12;
            n9 = -1028390912;
            f18 = -90.0f;
        }
        f14 = luckyWheelView.e / f15;
        n8 = -1028390912;
        f9 = -90.0f;
        f18 = f9 - f14;
        object2 = luckyWheelView.c;
        Iterator iterator2 = object2.iterator();
        while (bl = iterator2.hasNext()) {
            object2 = iterator2.next();
            int n13 = n10 + 1;
            if (n10 < 0) {
                CollectionsKt.u();
            }
            object2 = (LotteryUserActivityInfoPriceItemsBean)object2;
            object3 = luckyWheelView.d;
            object2 = ((LotteryUserActivityInfoPriceItemsBean)object2).getImgUrl();
            object = object2 = object3.get(object2);
            object = (Bitmap)object2;
            if (object != null) {
                f10 = luckyWheelView.e;
                object2 = this;
                object3 = canvas;
                f11 = f18;
                f20 = f13;
                f19 = f16;
                this.g(canvas, (Bitmap)object, f18, f10, f12, f13, f16);
            }
            f14 = luckyWheelView.e;
            f18 += f14;
            n10 = n13;
        }
        luckyWheelView.f(canvas2, f12, f13);
    }

    protected void onSizeChanged(int n8, int n9, int n10, int n11) {
        super.onSizeChanged(n8, n9, n10, n11);
        float f9 = Math.min(n8, n9);
        this.k.set(0.0f, 0.0f, f9, f9);
    }

    public final void resetIndicator() {
        this.j();
    }

    public final void setCenterIndicator(int n8) {
        Context context = this.getContext();
        Object object = androidx.core.content.b.getDrawable(context, n8);
        if (object != null) {
            object = this.o((Drawable)object);
        } else {
            n8 = 0;
            object = null;
        }
        this.r = object;
        this.invalidate();
    }

    public final void setDebugMidLineEnabled(boolean bl) {
        this.g = bl;
        this.invalidate();
    }

    public final void setImageRadiusRatio(float f9) {
        this.y = f9 = RangesKt.l(f9, 0.3f, 0.9f);
        this.invalidate();
    }

    public final void setImageSizeRatio(float f9) {
        this.x = f9 = RangesKt.l(f9, 0.1f, 0.6f);
        this.invalidate();
    }

    public final void setOnWheelStateListener(e e9) {
        this.b = e9;
    }

    public final void setStartAngularSpeed(float f9) {
        float f10 = f9 - 0.0f;
        float f11 = f10 == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1);
        if (f11 <= 0) {
            return;
        }
        this.u = f9;
    }

    public final void setWheelItems(List collection) {
        int n8;
        if ((collection = (Collection)collection) != null && (n8 = collection.isEmpty()) == 0) {
            float f9;
            this.c.clear();
            this.d.clear();
            this.f.clear();
            this.c.addAll(collection);
            float f10 = this.c.size();
            this.e = f9 = 360.0f / f10;
            collection = this.c;
            int n9 = collection.size();
            f9 = 0.0f;
            for (n8 = 0; n8 < n9; ++n8) {
                float f11 = n8;
                float f12 = this.e;
                f11 *= f12;
                f12 = 90.0f;
                List list2 = this.f;
                double d9 = Math.toRadians(f11 -= f12);
                Double d10 = d9;
                list2.add(d10);
            }
            this.i();
            this.invalidate();
        }
    }

    public final void startIndicator() {
        Object object = this.a;
        Object object2 = LuckyWheelView$IndicatorState.IDLE;
        if (object != object2) {
            return;
        }
        object = LuckyWheelView$IndicatorState.ACCELERATING;
        this.a = object;
        object = this.b;
        if (object != null) {
            object.d();
        }
        if ((object = this.b) != null) {
            object.e();
        }
        if ((object = this.w) != null) {
            ((ValueAnimator)object).cancel();
        }
        float f9 = this.u;
        object2 = new float[2];
        object2[0] = (LuckyWheelView$IndicatorState)0.0f;
        object2[1] = (LuckyWheelView$IndicatorState)f9;
        object = ValueAnimator.ofFloat((float[])object2);
        ((ValueAnimator)object).setDuration(200L);
        object2 = new c(this);
        ((ValueAnimator)object).addUpdateListener((ValueAnimator.AnimatorUpdateListener)object2);
        object2 = new LuckyWheelView$d(this);
        ((Animator)object).addListener((Animator.AnimatorListener)object2);
        ((ValueAnimator)object).start();
        this.w = object;
    }
}

