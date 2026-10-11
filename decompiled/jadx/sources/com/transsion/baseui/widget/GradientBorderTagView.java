package com.transsion.baseui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.b;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.R$styleable;
import jg.a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0018\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001fR\u0016\u0010$\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u0016\u0010&\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010\u001fR\u0016\u0010(\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010\u001fR\u0016\u0010+\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010*R\u0014\u0010.\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010*R\u0014\u00100\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b/\u0010*R\u0014\u00104\u001a\u0002018\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00106\u001a\u0002018\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00103R\u0014\u0010:\u001a\u0002078\u0002X\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/transsion/baseui/widget/GradientBorderTagView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "w", "", "c", "(F)V", "value", "b", "(F)F", "", "setText", "(Ljava/lang/String;)V", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "a", "I", "borderStartColor", "borderEndColor", "textStartColor", "d", "textEndColor", "e", "fillStartColor", "f", "fillEndColor", "g", "F", "borderWidth", "cornerRadius", "i", "paddingH", "j", "paddingV", "Landroid/graphics/Paint;", "k", "Landroid/graphics/Paint;", "fillPaint", "l", "borderPaint", "Landroid/graphics/RectF;", "m", "Landroid/graphics/RectF;", "rectF", "BaseUI_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class GradientBorderTagView extends AppCompatTextView {
    public static final int $stable = 8;

    /* renamed from: a  reason: collision with root package name */
    private int f52742a;

    /* renamed from: b  reason: collision with root package name */
    private int f52743b;

    /* renamed from: c  reason: collision with root package name */
    private int f52744c;

    /* renamed from: d  reason: collision with root package name */
    private int f52745d;

    /* renamed from: e  reason: collision with root package name */
    private int f52746e;

    /* renamed from: f  reason: collision with root package name */
    private int f52747f;

    /* renamed from: g  reason: collision with root package name */
    private float f52748g;

    /* renamed from: h  reason: collision with root package name */
    private float f52749h;

    /* renamed from: i  reason: collision with root package name */
    private final float f52750i;

    /* renamed from: j  reason: collision with root package name */
    private final float f52751j;

    /* renamed from: k  reason: collision with root package name */
    private final Paint f52752k;

    /* renamed from: l  reason: collision with root package name */
    private final Paint f52753l;

    /* renamed from: m  reason: collision with root package name */
    private final RectF f52754m;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GradientBorderTagView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final float b(float f11) {
        return TypedValue.applyDimension(1, f11, getResources().getDisplayMetrics());
    }

    private final void c(float f11) {
        float f12;
        if (f11 > 0.0f) {
            Paint paint = this.f52752k;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new LinearGradient(0.0f, 0.0f, f11, 0.0f, new int[]{this.f52746e, this.f52747f}, (float[]) null, tileMode));
            this.f52753l.setShader(new LinearGradient(0.0f, 0.0f, f11, 0.0f, new int[]{this.f52742a, this.f52743b}, (float[]) null, tileMode));
            Float valueOf = Float.valueOf(getPaint().measureText(getText().toString()));
            if (valueOf.floatValue() <= 0.0f) {
                valueOf = null;
            }
            if (valueOf != null) {
                f12 = valueOf.floatValue();
            } else {
                f12 = f11;
            }
            getPaint().setShader(new LinearGradient(0.0f, 0.0f, f12, 0.0f, new int[]{this.f52744c, this.f52745d}, (float[]) null, tileMode));
        }
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        Intrinsics.h(canvas, "canvas");
        RectF rectF = this.f52754m;
        float f11 = this.f52749h;
        canvas.drawRoundRect(rectF, f11, f11, this.f52752k);
        RectF rectF2 = this.f52754m;
        float f12 = this.f52749h;
        canvas.drawRoundRect(rectF2, f12, f12, this.f52753l);
        super.onDraw(canvas);
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        float f11 = this.f52748g / 2.0f;
        float f12 = (float) i11;
        this.f52754m.set(f11, f11, f12 - f11, ((float) i12) - f11);
        c(f12);
    }

    public final void setText(String str) {
        Intrinsics.h(str, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        if (!Intrinsics.c(getText().toString(), str)) {
            super.setText(str);
            invalidate();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GradientBorderTagView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GradientBorderTagView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GradientBorderTagView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f52742a = Color.parseColor("#1cb7ff");
        this.f52743b = Color.parseColor("#2ff58b");
        this.f52744c = Color.parseColor("#1cb7ff");
        this.f52745d = Color.parseColor("#2ff58b");
        this.f52746e = Color.parseColor("#331cb7ff");
        this.f52747f = Color.parseColor("#332ff58b");
        this.f52748g = b(1.0f);
        this.f52749h = b(2.0f);
        this.f52750i = b(6.0f);
        this.f52751j = b(3.0f);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.f52752k = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        this.f52753l = paint2;
        this.f52754m = new RectF();
        try {
            Result.Companion companion = Result.Companion;
            this.f52742a = b.getColor(context, R$color.brand_new_gradient_start);
            int color = b.getColor(context, R$color.brand_new_gradient_end);
            this.f52743b = color;
            this.f52744c = this.f52742a;
            this.f52745d = color;
            this.f52746e = b.getColor(context, R$color.brand_new_gradient_start_20);
            this.f52747f = b.getColor(context, R$color.brand_new_gradient_end_20);
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.GradientBorderTagView);
            Intrinsics.g(obtainStyledAttributes, "obtainStyledAttributes(...)");
            this.f52742a = obtainStyledAttributes.getColor(R$styleable.GradientBorderTagView_tagBorderStartColor, this.f52742a);
            this.f52743b = obtainStyledAttributes.getColor(R$styleable.GradientBorderTagView_tagBorderEndColor, this.f52743b);
            this.f52744c = obtainStyledAttributes.getColor(R$styleable.GradientBorderTagView_tagTextStartColor, this.f52744c);
            this.f52745d = obtainStyledAttributes.getColor(R$styleable.GradientBorderTagView_tagTextEndColor, this.f52745d);
            this.f52746e = obtainStyledAttributes.getColor(R$styleable.GradientBorderTagView_tagFillStartColor, this.f52746e);
            this.f52747f = obtainStyledAttributes.getColor(R$styleable.GradientBorderTagView_tagFillEndColor, this.f52747f);
            this.f52748g = obtainStyledAttributes.getDimension(R$styleable.GradientBorderTagView_tagBorderWidth, this.f52748g);
            this.f52749h = obtainStyledAttributes.getDimension(R$styleable.GradientBorderTagView_tagCornerRadius, this.f52749h);
            String string = obtainStyledAttributes.getString(R$styleable.GradientBorderTagView_tagText);
            float dimension = obtainStyledAttributes.getDimension(R$styleable.GradientBorderTagView_tagTextSize, 0.0f);
            obtainStyledAttributes.recycle();
            if (string != null) {
                super.setText(string);
            }
            if (dimension > 0.0f) {
                setTextSize(0, dimension);
            }
        }
        setIncludeFontPadding(false);
        setTypeface(a.d(context));
        setGravity(17);
        int i12 = (int) (this.f52750i + this.f52748g + 0.5f);
        int i13 = (int) this.f52751j;
        setPadding(i12, i13, i12, i13);
        this.f52753l.setStrokeWidth(this.f52748g);
        setBackground((Drawable) null);
    }
}
