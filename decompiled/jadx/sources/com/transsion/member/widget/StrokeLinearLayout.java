package com.transsion.member.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.transsion.member.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010 \u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\n¢\u0006\u0004\b \u0010\u0017J\u0015\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\n¢\u0006\u0004\b\"\u0010\u001dJ-\u0010#\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b#\u0010\u0011J/\u0010&\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006H\u0014¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+R\u0014\u0010.\u001a\u00020,8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010-R\u0014\u00101\u001a\u00020/8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u00100R\u0014\u00104\u001a\u0002028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0016\u0010?\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010:¨\u0006@"}, d2 = {"Lcom/transsion/member/widget/StrokeLinearLayout;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "tl", "tr", "bl", "br", "", "b", "(FFFF)V", "a", "()V", "w", "h", "c", "(FF)V", "widthPx", "color", "setStroke", "(FI)V", "setStrokeWidth", "(F)V", "dashWidthPx", "dashGapPx", "setDash", "radiusPx", "setCornerRadius", "setCornerRadii", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "strokePaint", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "strokePath", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "strokeRect", "", "d", "[F", "cornerRadii", "e", "F", "strokeWidth", "f", "dashWidth", "g", "dashGap", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class StrokeLinearLayout extends LinearLayout {
    public static final int $stable = 8;

    /* renamed from: a  reason: collision with root package name */
    private final Paint f55801a;

    /* renamed from: b  reason: collision with root package name */
    private final Path f55802b;

    /* renamed from: c  reason: collision with root package name */
    private final RectF f55803c;

    /* renamed from: d  reason: collision with root package name */
    private final float[] f55804d;

    /* renamed from: e  reason: collision with root package name */
    private float f55805e;

    /* renamed from: f  reason: collision with root package name */
    private float f55806f;

    /* renamed from: g  reason: collision with root package name */
    private float f55807g;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StrokeLinearLayout(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final void a() {
        DashPathEffect dashPathEffect;
        this.f55801a.setStrokeWidth(this.f55805e);
        Paint paint = this.f55801a;
        if (this.f55806f <= 0.0f || this.f55807g <= 0.0f) {
            dashPathEffect = null;
        } else {
            dashPathEffect = new DashPathEffect(new float[]{this.f55806f, this.f55807g}, 0.0f);
        }
        paint.setPathEffect(dashPathEffect);
    }

    private final void b(float f11, float f12, float f13, float f14) {
        float[] fArr = this.f55804d;
        fArr[0] = f11;
        fArr[1] = f11;
        fArr[2] = f12;
        fArr[3] = f12;
        fArr[4] = f14;
        fArr[5] = f14;
        fArr[6] = f13;
        fArr[7] = f13;
    }

    private final void c(float f11, float f12) {
        float f13 = this.f55805e;
        if (f13 > 0.0f) {
            float f14 = f13 / 2.0f;
            this.f55803c.set(f14, f14, f11 - f14, f12 - f14);
            float[] fArr = new float[8];
            for (int i11 = 0; i11 < 8; i11++) {
                fArr[i11] = Math.max(this.f55804d[i11] - f14, 0.0f);
            }
            this.f55802b.reset();
            this.f55802b.addRoundRect(this.f55803c, fArr, Path.Direction.CW);
        }
    }

    public void draw(Canvas canvas) {
        Intrinsics.h(canvas, "canvas");
        super.draw(canvas);
        if (this.f55805e > 0.0f && (this.f55801a.getColor() >>> 24) != 0) {
            canvas.drawPath(this.f55802b, this.f55801a);
        }
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        c((float) i11, (float) i12);
    }

    public final void setCornerRadii(float f11, float f12, float f13, float f14) {
        b(f11, f12, f13, f14);
        c((float) getWidth(), (float) getHeight());
        invalidate();
    }

    public final void setCornerRadius(float f11) {
        b(f11, f11, f11, f11);
        c((float) getWidth(), (float) getHeight());
        invalidate();
    }

    public final void setDash(float f11, float f12) {
        this.f55806f = f11;
        this.f55807g = f12;
        a();
        invalidate();
    }

    public final void setStroke(float f11, int i11) {
        this.f55805e = f11;
        this.f55801a.setStrokeWidth(f11);
        this.f55801a.setColor(i11);
        a();
        c((float) getWidth(), (float) getHeight());
        invalidate();
    }

    public final void setStrokeWidth(float f11) {
        this.f55805e = f11;
        this.f55801a.setStrokeWidth(f11);
        a();
        c((float) getWidth(), (float) getHeight());
        invalidate();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StrokeLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ StrokeLinearLayout(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StrokeLinearLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        this.f55801a = paint;
        this.f55802b = new Path();
        this.f55803c = new RectF();
        this.f55804d = new float[8];
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.StrokeLinearLayout);
        Intrinsics.g(obtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimension = obtainStyledAttributes.getDimension(R$styleable.StrokeLinearLayout_sll_cornerRadius, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(R$styleable.StrokeLinearLayout_sll_cornerTLRadius, dimension);
        float dimension3 = obtainStyledAttributes.getDimension(R$styleable.StrokeLinearLayout_sll_cornerTRRadius, dimension);
        float dimension4 = obtainStyledAttributes.getDimension(R$styleable.StrokeLinearLayout_sll_cornerBLRadius, dimension);
        float dimension5 = obtainStyledAttributes.getDimension(R$styleable.StrokeLinearLayout_sll_cornerBRRadius, dimension);
        this.f55805e = obtainStyledAttributes.getDimension(R$styleable.StrokeLinearLayout_sll_strokeWidth, 0.0f);
        paint.setColor(obtainStyledAttributes.getColor(R$styleable.StrokeLinearLayout_sll_strokeColor, 0));
        this.f55806f = obtainStyledAttributes.getDimension(R$styleable.StrokeLinearLayout_sll_dashWidth, 0.0f);
        this.f55807g = obtainStyledAttributes.getDimension(R$styleable.StrokeLinearLayout_sll_dashGap, 0.0f);
        obtainStyledAttributes.recycle();
        b(dimension2, dimension3, dimension4, dimension5);
        a();
        setWillNotDraw(false);
    }
}
