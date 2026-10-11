package com.transsion.baseui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import com.noober.background.BackgroundFactory;
import com.tn.lib.widget.TnTextView;
import com.transsion.baseui.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u000eJ\r\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u0010J\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010 ¨\u0006'"}, d2 = {"Lcom/transsion/baseui/widget/AlphaTextView;", "Lcom/tn/lib/widget/TnTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "alpha", "", "setTextAlpha", "(F)V", "getTextAlpha", "()F", "color", "widthPx", "setStroke", "(IF)V", "setStrokeColor", "(I)V", "setStrokeWidth", "getStrokeColor", "()I", "getStrokeWidth", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "b", "F", "textAlpha", "c", "I", "strokeColor", "d", "strokeWidth", "BaseUI_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class AlphaTextView extends TnTextView {
    public static final int $stable = 8;

    /* renamed from: b  reason: collision with root package name */
    private float f52731b;

    /* renamed from: c  reason: collision with root package name */
    private int f52732c;

    /* renamed from: d  reason: collision with root package name */
    private float f52733d;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AlphaTextView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    public final int getStrokeColor() {
        return this.f52732c;
    }

    public final float getStrokeWidth() {
        return this.f52733d;
    }

    public final float getTextAlpha() {
        return this.f52731b;
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        boolean z10;
        Intrinsics.h(canvas, "canvas");
        if (this.f52733d <= 0.0f || this.f52732c == 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        int i11 = (int) (this.f52731b * ((float) 255));
        if (z10) {
            getPaint().setStyle(Paint.Style.STROKE);
            getPaint().setStrokeWidth(this.f52733d);
            int color = getPaint().getColor();
            int alpha = getPaint().getAlpha();
            getPaint().setColor(this.f52732c);
            getPaint().setAlpha(i11);
            super.onDraw(canvas);
            getPaint().setStyle(Paint.Style.FILL);
            getPaint().setStrokeWidth(0.0f);
            getPaint().setColor(color);
            getPaint().setAlpha(i11);
            super.onDraw(canvas);
            getPaint().setAlpha(alpha);
            return;
        }
        int alpha2 = getPaint().getAlpha();
        getPaint().setAlpha(i11);
        super.onDraw(canvas);
        getPaint().setAlpha(alpha2);
    }

    public final void setStroke(int i11, float f11) {
        this.f52732c = i11;
        this.f52733d = RangesKt.e(f11, 0.0f);
        invalidate();
    }

    public final void setStrokeColor(int i11) {
        if (this.f52732c != i11) {
            this.f52732c = i11;
            invalidate();
        }
    }

    public final void setStrokeWidth(float f11) {
        float e11 = RangesKt.e(f11, 0.0f);
        if (this.f52733d != e11) {
            this.f52733d = e11;
            invalidate();
        }
    }

    public final void setTextAlpha(float f11) {
        float l11 = RangesKt.l(f11, 0.0f, 1.0f);
        if (this.f52731b != l11) {
            this.f52731b = l11;
            invalidate();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AlphaTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AlphaTextView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AlphaTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f52731b = 1.0f;
        BackgroundFactory.setViewBackground(context, attributeSet, this);
        int[] iArr = R$styleable.AlphaTextView;
        Intrinsics.g(iArr, "AlphaTextView");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        this.f52731b = RangesKt.l(obtainStyledAttributes.getFloat(R$styleable.AlphaTextView_textAlpha, 1.0f), 0.0f, 1.0f);
        this.f52732c = obtainStyledAttributes.getColor(R$styleable.AlphaTextView_strokeColor, 0);
        this.f52733d = obtainStyledAttributes.getDimension(R$styleable.AlphaTextView_strokeWidth, 0.0f);
        obtainStyledAttributes.recycle();
    }
}
