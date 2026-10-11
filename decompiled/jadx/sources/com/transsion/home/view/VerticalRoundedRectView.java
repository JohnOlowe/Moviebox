package com.transsion.home.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.transsion.home.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u0012J\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u0017J\u0015\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u0012R\u0016\u0010 \u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0016\u0010%\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010\u001fR\u0016\u0010)\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010$R\u0016\u0010+\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010\u001fR\u0014\u0010/\u001a\u00020,8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/transsion/home/view/VerticalRoundedRectView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Canvas;", "canvas", "", "onDraw", "(Landroid/graphics/Canvas;)V", "", "width", "setRectWidth", "(F)V", "height", "setRectHeight", "count", "setRectCount", "(I)V", "spacing", "setRectSpacing", "color", "setRectColor", "radius", "setCornerRadius", "a", "F", "rectWidth", "b", "rectHeight", "c", "I", "rectCount", "d", "rectSpacing", "e", "rectColor", "f", "cornerRadius", "Landroid/graphics/Paint;", "g", "Landroid/graphics/Paint;", "paint", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class VerticalRoundedRectView extends View {
    public static final int $stable = 8;

    /* renamed from: a  reason: collision with root package name */
    private float f54796a;

    /* renamed from: b  reason: collision with root package name */
    private float f54797b;

    /* renamed from: c  reason: collision with root package name */
    private int f54798c;

    /* renamed from: d  reason: collision with root package name */
    private float f54799d;

    /* renamed from: e  reason: collision with root package name */
    private int f54800e;

    /* renamed from: f  reason: collision with root package name */
    private float f54801f;

    /* renamed from: g  reason: collision with root package name */
    private final Paint f54802g;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VerticalRoundedRectView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        Intrinsics.h(canvas, "canvas");
        super.onDraw(canvas);
        int i11 = this.f54798c;
        for (int i12 = 0; i12 < i11; i12++) {
            float f11 = ((float) i12) * (this.f54797b + this.f54799d);
            RectF rectF = new RectF(0.0f, f11, this.f54796a, this.f54797b + f11);
            float f12 = this.f54801f;
            canvas.drawRoundRect(rectF, f12, f12, this.f54802g);
        }
    }

    public final void setCornerRadius(float f11) {
        this.f54801f = f11;
        invalidate();
    }

    public final void setRectColor(int i11) {
        this.f54800e = i11;
        this.f54802g.setColor(i11);
        invalidate();
    }

    public final void setRectCount(int i11) {
        this.f54798c = i11;
        invalidate();
    }

    public final void setRectHeight(float f11) {
        this.f54797b = f11;
        invalidate();
    }

    public final void setRectSpacing(float f11) {
        this.f54799d = f11;
        invalidate();
    }

    public final void setRectWidth(float f11) {
        this.f54796a = f11;
        invalidate();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VerticalRoundedRectView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VerticalRoundedRectView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VerticalRoundedRectView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f54796a = 100.0f;
        this.f54797b = 50.0f;
        this.f54798c = 5;
        this.f54799d = 20.0f;
        this.f54800e = -16776961;
        this.f54801f = 4.0f;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.f54802g = paint;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.VerticalRoundedRectView);
            Intrinsics.g(obtainStyledAttributes, "obtainStyledAttributes(...)");
            this.f54796a = obtainStyledAttributes.getDimension(R$styleable.VerticalRoundedRectView_rectWidth, this.f54796a);
            this.f54797b = obtainStyledAttributes.getDimension(R$styleable.VerticalRoundedRectView_rectHeight, this.f54797b);
            this.f54798c = obtainStyledAttributes.getInt(R$styleable.VerticalRoundedRectView_rectCount, this.f54798c);
            this.f54799d = obtainStyledAttributes.getDimension(R$styleable.VerticalRoundedRectView_rectSpacing, this.f54799d);
            this.f54800e = obtainStyledAttributes.getColor(R$styleable.VerticalRoundedRectView_rectColor, this.f54800e);
            this.f54801f = obtainStyledAttributes.getDimension(R$styleable.VerticalRoundedRectView_rectCorner, this.f54801f);
            obtainStyledAttributes.recycle();
        }
        paint.setColor(this.f54800e);
    }
}
