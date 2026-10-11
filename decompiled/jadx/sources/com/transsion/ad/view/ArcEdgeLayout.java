package com.transsion.ad.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.transsion.ad.R$styleable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001>B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0011\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0017\u0010\u0016J7\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020\n2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010,R\u0016\u0010/\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00109\u001a\u0002048\u0002X\u0004¢\u0006\u0006\n\u0004\b8\u00106R\u0014\u0010=\u001a\u00020:8\u0002X\u0004¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006?"}, d2 = {"Lcom/transsion/ad/view/ArcEdgeLayout;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "a", "()V", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "onDraw", "", "changed", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Lcom/transsion/ad/view/ArcEdgeLayout$ArcPosition;", "position", "setArcPosition", "(Lcom/transsion/ad/view/ArcEdgeLayout$ArcPosition;)V", "", "height", "setArcHeight", "(F)V", "Lcom/transsion/ad/view/ArcEdgeLayout$ArcPosition;", "arcPosition", "F", "arcHeight", "Landroid/graphics/Path;", "c", "Landroid/graphics/Path;", "path", "Landroid/graphics/RectF;", "d", "Landroid/graphics/RectF;", "rect", "e", "arcRect", "Landroid/graphics/Paint;", "f", "Landroid/graphics/Paint;", "paint", "ArcPosition", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ArcEdgeLayout extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    private ArcPosition f51732a;

    /* renamed from: b  reason: collision with root package name */
    private float f51733b;

    /* renamed from: c  reason: collision with root package name */
    private final Path f51734c;

    /* renamed from: d  reason: collision with root package name */
    private final RectF f51735d;

    /* renamed from: e  reason: collision with root package name */
    private final RectF f51736e;

    /* renamed from: f  reason: collision with root package name */
    private final Paint f51737f;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/transsion/ad/view/ArcEdgeLayout$ArcPosition;", "", "<init>", "(Ljava/lang/String;I)V", "TOP", "RIGHT", "BOTTOM", "LEFT", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public enum ArcPosition {
        TOP,
        RIGHT,
        BOTTOM,
        LEFT;

        static {
            ArcPosition[] $values;
            $ENTRIES = EnumEntriesKt.a($values);
        }

        public static EnumEntries<ArcPosition> getEntries() {
            return $ENTRIES;
        }
    }

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f51738a;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                com.transsion.ad.view.ArcEdgeLayout$ArcPosition[] r0 = com.transsion.ad.view.ArcEdgeLayout.ArcPosition.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.ad.view.ArcEdgeLayout$ArcPosition r1 = com.transsion.ad.view.ArcEdgeLayout.ArcPosition.TOP     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.ad.view.ArcEdgeLayout$ArcPosition r1 = com.transsion.ad.view.ArcEdgeLayout.ArcPosition.RIGHT     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.ad.view.ArcEdgeLayout$ArcPosition r1 = com.transsion.ad.view.ArcEdgeLayout.ArcPosition.BOTTOM     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.transsion.ad.view.ArcEdgeLayout$ArcPosition r1 = com.transsion.ad.view.ArcEdgeLayout.ArcPosition.LEFT     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                f51738a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.view.ArcEdgeLayout.a.<clinit>():void");
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ArcEdgeLayout(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final void a() {
        this.f51734c.reset();
        int i11 = a.f51738a[this.f51732a.ordinal()];
        if (i11 == 1) {
            float f11 = this.f51733b;
            this.f51736e.set(-this.f51733b, 0.0f, ((float) getWidth()) + f11, f11 * ((float) 2));
            this.f51734c.moveTo(0.0f, this.f51733b);
            this.f51734c.arcTo(this.f51736e, 180.0f, 180.0f, false);
            this.f51734c.lineTo((float) getWidth(), (float) getHeight());
            this.f51734c.lineTo(0.0f, (float) getHeight());
        } else if (i11 == 2) {
            RectF rectF = this.f51736e;
            float f12 = this.f51733b;
            rectF.set(((float) getWidth()) - (((float) 2) * f12), -f12, (float) getWidth(), ((float) getHeight()) + this.f51733b);
            this.f51734c.moveTo(0.0f, 0.0f);
            this.f51734c.lineTo(((float) getWidth()) - this.f51733b, 0.0f);
            this.f51734c.arcTo(this.f51736e, 270.0f, 180.0f, false);
            this.f51734c.lineTo(0.0f, (float) getHeight());
        } else if (i11 == 3) {
            this.f51736e.set(-this.f51733b, ((float) getHeight()) - (this.f51733b * ((float) 2)), ((float) getWidth()) + this.f51733b, (float) getHeight());
            this.f51734c.moveTo(0.0f, 0.0f);
            this.f51734c.lineTo((float) getWidth(), 0.0f);
            this.f51734c.lineTo((float) getWidth(), ((float) getHeight()) - this.f51733b);
            this.f51734c.arcTo(this.f51736e, 0.0f, 180.0f, false);
        } else if (i11 == 4) {
            RectF rectF2 = this.f51736e;
            float f13 = this.f51733b;
            rectF2.set(0.0f, -f13, f13 * ((float) 2), ((float) getHeight()) + this.f51733b);
            this.f51734c.moveTo(this.f51733b, 0.0f);
            this.f51734c.lineTo((float) getWidth(), 0.0f);
            this.f51734c.lineTo((float) getWidth(), (float) getHeight());
            this.f51734c.lineTo(this.f51733b, (float) getHeight());
            this.f51734c.arcTo(this.f51736e, 90.0f, 180.0f, false);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        this.f51734c.close();
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(Canvas canvas) {
        Intrinsics.h(canvas, "canvas");
        canvas.clipPath(this.f51734c);
        super.dispatchDraw(canvas);
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        Intrinsics.h(canvas, "canvas");
        canvas.drawPath(this.f51734c, this.f51737f);
        super.onDraw(canvas);
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i11, int i12, int i13, int i14) {
        int childCount = getChildCount();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            measureChild(getChildAt(i13), i11, i12);
        }
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.f51735d.set(0.0f, 0.0f, (float) i11, (float) i12);
        a();
    }

    public final void setArcHeight(float f11) {
        if (this.f51733b != f11) {
            this.f51733b = f11;
            a();
            invalidate();
        }
    }

    public final void setArcPosition(ArcPosition arcPosition) {
        Intrinsics.h(arcPosition, RequestParameters.POSITION);
        if (this.f51732a != arcPosition) {
            this.f51732a = arcPosition;
            a();
            invalidate();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ArcEdgeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ArcEdgeLayout(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ArcEdgeLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f51732a = ArcPosition.TOP;
        this.f51734c = new Path();
        this.f51735d = new RectF();
        this.f51736e = new RectF();
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.f51737f = paint;
        setLayerType(2, (Paint) null);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ArcEdgeLayout);
        try {
            this.f51732a = ArcPosition.values()[RangesKt.m(obtainStyledAttributes.getInt(R$styleable.ArcEdgeLayout_arcPosition, 0), 0, 3)];
            this.f51733b = obtainStyledAttributes.getDimension(R$styleable.ArcEdgeLayout_arcHeight, 40.0f);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
