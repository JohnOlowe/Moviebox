package com.transsion.ad.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import vi.b;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0011\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0018\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0018\u0010\fJ\u001f\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u0014\u0010&\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u0014\u0010*\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010)R\u0014\u00100\u001a\u00020-8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u0010\"R\u0016\u00103\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\"R\u0016\u00105\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u0010\"R\u001c\u0010:\u001a\n 7*\u0004\u0018\u000106068\u0002X\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/transsion/ad/view/ShimmerTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "c", "()V", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "onAttachedToWindow", "onDetachedFromWindow", "Landroid/view/View;", "changedView", "visibility", "onVisibilityChanged", "(Landroid/view/View;I)V", "onWindowVisibilityChanged", "(I)V", "", "a", "F", "density", "b", "barWidthPx", "barHeightPx", "Landroid/graphics/Paint;", "d", "Landroid/graphics/Paint;", "corePaint", "e", "glowPaint", "Landroid/graphics/RectF;", "f", "Landroid/graphics/RectF;", "barRect", "g", "shimmerX", "startX", "i", "endX", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "j", "Landroid/animation/ValueAnimator;", "shimmerAnimator", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShimmerTextView extends AppCompatTextView {

    /* renamed from: a  reason: collision with root package name */
    private final float f51758a;

    /* renamed from: b  reason: collision with root package name */
    private final float f51759b;

    /* renamed from: c  reason: collision with root package name */
    private final float f51760c;

    /* renamed from: d  reason: collision with root package name */
    private final Paint f51761d;

    /* renamed from: e  reason: collision with root package name */
    private final Paint f51762e;

    /* renamed from: f  reason: collision with root package name */
    private final RectF f51763f;

    /* renamed from: g  reason: collision with root package name */
    private float f51764g;

    /* renamed from: h  reason: collision with root package name */
    private float f51765h;

    /* renamed from: i  reason: collision with root package name */
    private float f51766i;

    /* renamed from: j  reason: collision with root package name */
    private final ValueAnimator f51767j;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ShimmerTextView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final void c() {
        if (this.f51767j.isPaused()) {
            this.f51767j.resume();
        } else if (!this.f51767j.isRunning()) {
            this.f51767j.start();
        }
    }

    /* access modifiers changed from: private */
    public static final void d(ShimmerTextView shimmerTextView, ValueAnimator valueAnimator) {
        Intrinsics.h(valueAnimator, "va");
        float h11 = RangesKt.h(valueAnimator.getAnimatedFraction() * 3.0f, 1.0f);
        float f11 = shimmerTextView.f51765h;
        shimmerTextView.f51764g = f11 + (h11 * (shimmerTextView.f51766i - f11));
        shimmerTextView.invalidate();
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            this.f51767j.start();
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f51767j.cancel();
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        Intrinsics.h(canvas, "canvas");
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(this.f51764g, ((float) getHeight()) / 2.0f);
        canvas.rotate(30.0f);
        canvas.drawRect(this.f51763f, this.f51762e);
        canvas.drawRect(this.f51763f, this.f51761d);
        canvas.restore();
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        float f11 = ((this.f51759b / 2.0f) * 0.866f) + ((this.f51760c / 2.0f) * 0.5f);
        this.f51765h = -f11;
        this.f51766i = ((float) i11) + f11;
    }

    /* access modifiers changed from: protected */
    public void onVisibilityChanged(View view, int i11) {
        Intrinsics.h(view, "changedView");
        super.onVisibilityChanged(view, i11);
        if (isAttachedToWindow()) {
            if (isShown()) {
                c();
            } else {
                this.f51767j.pause();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onWindowVisibilityChanged(int i11) {
        super.onWindowVisibilityChanged(i11);
        if (i11 != 0) {
            this.f51767j.pause();
        } else if (isShown()) {
            c();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ShimmerTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ShimmerTextView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ShimmerTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        float f11 = context.getResources().getDisplayMetrics().density;
        this.f51758a = f11;
        float f12 = 10.0f * f11;
        this.f51759b = f12;
        float f13 = 46.0f * f11;
        this.f51760c = f13;
        Paint paint = new Paint(1);
        paint.setColor(1308622847);
        PorterDuff.Mode mode = PorterDuff.Mode.ADD;
        paint.setXfermode(new PorterDuffXfermode(mode));
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        paint.setMaskFilter(new BlurMaskFilter(8.0f * f11, blur));
        this.f51761d = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(1728053247);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        paint2.setMaskFilter(new BlurMaskFilter(f11 * 4.0f, blur));
        this.f51762e = paint2;
        this.f51763f = new RectF((-f12) / 2.0f, (-f13) / 2.0f, f12 / 2.0f, f13 / 2.0f);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.setDuration(3000);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new b(this));
        this.f51767j = ofFloat;
        setLayerType(1, (Paint) null);
    }
}
