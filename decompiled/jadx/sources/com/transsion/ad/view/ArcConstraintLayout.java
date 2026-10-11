package com.transsion.ad.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.transsion.ad.R$styleable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b*\u0018\u00002\u00020\u0001:\u0001WB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\rJ/\u0010\u0010\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0016\u0010\u0015J\u001d\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\rJ\u001d\u0010\"\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0019¢\u0006\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010&R\u0014\u0010+\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010&R\u0014\u0010-\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b,\u0010&R\u0014\u00101\u001a\u00020.8\u0002X\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00103\u001a\u00020.8\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u00100R\u0014\u00105\u001a\u00020.8\u0002X\u0004¢\u0006\u0006\n\u0004\b4\u00100R*\u0010<\u001a\u00020\u00172\u0006\u00106\u001a\u00020\u00178\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u000b\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R*\u0010C\u001a\u00020\u00192\u0006\u00106\u001a\u00020\u00198\u0006@FX\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR*\u0010J\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00068\u0006@FX\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR*\u0010N\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00068\u0006@FX\u000e¢\u0006\u0012\n\u0004\bK\u0010E\u001a\u0004\bL\u0010G\"\u0004\bM\u0010IR*\u0010R\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00068\u0006@FX\u000e¢\u0006\u0012\n\u0004\bO\u0010E\u001a\u0004\bP\u0010G\"\u0004\bQ\u0010IR*\u0010V\u001a\u00020\u00192\u0006\u00106\u001a\u00020\u00198\u0006@FX\u000e¢\u0006\u0012\n\u0004\bS\u0010>\u001a\u0004\bT\u0010@\"\u0004\bU\u0010B¨\u0006X"}, d2 = {"Lcom/transsion/ad/view/ArcConstraintLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "w", "h", "", "(II)V", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "dispatchDraw", "Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;", "side", "", "depthPx", "setArc", "(Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;F)V", "mainColor", "areaColor", "setArcColors", "color", "widthPx", "setArcStroke", "(IF)V", "Landroid/graphics/Path;", "a", "Landroid/graphics/Path;", "contentClipPath", "b", "arcAreaPath", "c", "mainAreaPath", "d", "arcStrokePath", "Landroid/graphics/Paint;", "e", "Landroid/graphics/Paint;", "mainPaint", "f", "arcAreaPaint", "g", "arcStrokePaint", "value", "Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;", "getArcSide", "()Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;", "setArcSide", "(Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;)V", "arcSide", "i", "F", "getArcDepth", "()F", "setArcDepth", "(F)V", "arcDepth", "j", "I", "getArcMainBackgroundColor", "()I", "setArcMainBackgroundColor", "(I)V", "arcMainBackgroundColor", "k", "getArcAreaColor", "setArcAreaColor", "arcAreaColor", "l", "getArcStrokeColor", "setArcStrokeColor", "arcStrokeColor", "m", "getArcStrokeWidth", "setArcStrokeWidth", "arcStrokeWidth", "ArcSide", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ArcConstraintLayout extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private final Path f51718a;

    /* renamed from: b  reason: collision with root package name */
    private final Path f51719b;

    /* renamed from: c  reason: collision with root package name */
    private final Path f51720c;

    /* renamed from: d  reason: collision with root package name */
    private final Path f51721d;

    /* renamed from: e  reason: collision with root package name */
    private final Paint f51722e;

    /* renamed from: f  reason: collision with root package name */
    private final Paint f51723f;

    /* renamed from: g  reason: collision with root package name */
    private final Paint f51724g;

    /* renamed from: h  reason: collision with root package name */
    private ArcSide f51725h;

    /* renamed from: i  reason: collision with root package name */
    private float f51726i;

    /* renamed from: j  reason: collision with root package name */
    private int f51727j;

    /* renamed from: k  reason: collision with root package name */
    private int f51728k;

    /* renamed from: l  reason: collision with root package name */
    private int f51729l;

    /* renamed from: m  reason: collision with root package name */
    private float f51730m;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "TOP", "BOTTOM", "LEFT", "RIGHT", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public enum ArcSide {
        NONE,
        TOP,
        BOTTOM,
        LEFT,
        RIGHT;

        static {
            ArcSide[] $values;
            $ENTRIES = EnumEntriesKt.a($values);
        }

        public static EnumEntries<ArcSide> getEntries() {
            return $ENTRIES;
        }
    }

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f51731a;

        /* JADX WARNING: Can't wrap try/catch for region: R(13:0|1|2|3|4|5|6|7|8|9|10|11|13) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.transsion.ad.view.ArcConstraintLayout$ArcSide[] r0 = com.transsion.ad.view.ArcConstraintLayout.ArcSide.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.ad.view.ArcConstraintLayout$ArcSide r1 = com.transsion.ad.view.ArcConstraintLayout.ArcSide.NONE     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.ad.view.ArcConstraintLayout$ArcSide r1 = com.transsion.ad.view.ArcConstraintLayout.ArcSide.TOP     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.ad.view.ArcConstraintLayout$ArcSide r1 = com.transsion.ad.view.ArcConstraintLayout.ArcSide.BOTTOM     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.transsion.ad.view.ArcConstraintLayout$ArcSide r1 = com.transsion.ad.view.ArcConstraintLayout.ArcSide.LEFT     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.transsion.ad.view.ArcConstraintLayout$ArcSide r1 = com.transsion.ad.view.ArcConstraintLayout.ArcSide.RIGHT     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                f51731a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.view.ArcConstraintLayout.a.<clinit>():void");
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ArcConstraintLayout(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final void h(int i11, int i12) {
        this.f51718a.reset();
        this.f51719b.reset();
        this.f51720c.reset();
        this.f51721d.reset();
        if (i11 > 0 && i12 > 0) {
            float f11 = (float) i11;
            float f12 = (float) i12;
            float h11 = RangesKt.h(this.f51726i, Math.min(f11, f12) / 2.0f);
            float f13 = this.f51730m / 2.0f;
            int i13 = a.f51731a[this.f51725h.ordinal()];
            if (i13 == 1) {
                Path path = this.f51718a;
                float f14 = f11;
                float f15 = f12;
                Path.Direction direction = Path.Direction.CW;
                path.addRect(0.0f, 0.0f, f14, f15, direction);
                this.f51720c.addRect(0.0f, 0.0f, f14, f15, direction);
            } else if (i13 == 2) {
                this.f51718a.moveTo(0.0f, h11);
                float f16 = f11 / 2.0f;
                float f17 = -h11;
                this.f51718a.quadTo(f16, f17, f11, h11);
                this.f51718a.lineTo(f11, f12);
                this.f51718a.lineTo(0.0f, f12);
                this.f51718a.close();
                this.f51720c.set(this.f51718a);
                this.f51719b.moveTo(0.0f, 0.0f);
                this.f51719b.lineTo(0.0f, h11);
                this.f51719b.quadTo(f16, f17, f11, h11);
                this.f51719b.lineTo(f11, 0.0f);
                this.f51719b.close();
                float f18 = h11 + f13;
                this.f51721d.moveTo(f13, f18);
                this.f51721d.quadTo(f16, f17 + f13, f11 - f13, f18);
            } else if (i13 == 3) {
                this.f51718a.moveTo(0.0f, 0.0f);
                this.f51718a.lineTo(f11, 0.0f);
                float f19 = f12 - h11;
                this.f51718a.lineTo(f11, f19);
                float f20 = f11 / 2.0f;
                float f21 = h11 + f12;
                this.f51718a.quadTo(f20, f21, 0.0f, f19);
                this.f51718a.close();
                this.f51720c.set(this.f51718a);
                this.f51719b.moveTo(0.0f, f12);
                this.f51719b.lineTo(0.0f, f19);
                this.f51719b.quadTo(f20, f21, f11, f19);
                this.f51719b.lineTo(f11, f12);
                this.f51719b.close();
                float f22 = f19 - f13;
                this.f51721d.moveTo(f13, f22);
                this.f51721d.quadTo(f20, f21 - f13, f11 - f13, f22);
            } else if (i13 == 4) {
                this.f51718a.moveTo(h11, 0.0f);
                this.f51718a.lineTo(f11, 0.0f);
                this.f51718a.lineTo(f11, f12);
                this.f51718a.lineTo(h11, f12);
                float f23 = -h11;
                float f24 = f12 / 2.0f;
                this.f51718a.quadTo(f23, f24, h11, 0.0f);
                this.f51718a.close();
                this.f51720c.set(this.f51718a);
                this.f51719b.moveTo(0.0f, 0.0f);
                this.f51719b.lineTo(h11, 0.0f);
                this.f51719b.quadTo(f23, f24, h11, f12);
                this.f51719b.lineTo(0.0f, f12);
                this.f51719b.close();
                float f25 = h11 + f13;
                this.f51721d.moveTo(f25, f13);
                this.f51721d.quadTo(f23 + f13, f24, f25, f12 - f13);
            } else if (i13 == 5) {
                this.f51718a.moveTo(0.0f, 0.0f);
                float f26 = f11 - h11;
                this.f51718a.lineTo(f26, 0.0f);
                float f27 = h11 + f11;
                float f28 = f12 / 2.0f;
                this.f51718a.quadTo(f27, f28, f26, f12);
                this.f51718a.lineTo(0.0f, f12);
                this.f51718a.close();
                this.f51720c.set(this.f51718a);
                this.f51719b.moveTo(f11, 0.0f);
                this.f51719b.lineTo(f26, 0.0f);
                this.f51719b.quadTo(f27, f28, f26, f12);
                this.f51719b.lineTo(f11, f12);
                this.f51719b.close();
                float f29 = f26 - f13;
                this.f51721d.moveTo(f29, f13);
                this.f51721d.quadTo(f27 - f13, f28, f29, f12 - f13);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(Canvas canvas) {
        Intrinsics.h(canvas, "canvas");
        if (this.f51718a.isEmpty()) {
            super.dispatchDraw(canvas);
            return;
        }
        int save = canvas.save();
        canvas.clipPath(this.f51718a);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(save);
    }

    public final int getArcAreaColor() {
        return this.f51728k;
    }

    public final float getArcDepth() {
        return this.f51726i;
    }

    public final int getArcMainBackgroundColor() {
        return this.f51727j;
    }

    public final ArcSide getArcSide() {
        return this.f51725h;
    }

    public final int getArcStrokeColor() {
        return this.f51729l;
    }

    public final float getArcStrokeWidth() {
        return this.f51730m;
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        Intrinsics.h(canvas, "canvas");
        if (!this.f51720c.isEmpty()) {
            canvas.drawPath(this.f51720c, this.f51722e);
        }
        if (!this.f51719b.isEmpty()) {
            canvas.drawPath(this.f51719b, this.f51723f);
        }
        if (!this.f51721d.isEmpty() && this.f51730m > 0.0f && this.f51729l != 0) {
            canvas.drawPath(this.f51721d, this.f51724g);
        }
        super.onDraw(canvas);
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        h(i11, i12);
    }

    public final void setArc(ArcSide arcSide, float f11) {
        Intrinsics.h(arcSide, "side");
        setArcSide(arcSide);
        setArcDepth(f11);
    }

    public final void setArcAreaColor(int i11) {
        if (this.f51728k != i11) {
            this.f51728k = i11;
            this.f51723f.setColor(i11);
            invalidate();
        }
    }

    public final void setArcColors(int i11, int i12) {
        setArcMainBackgroundColor(i11);
        setArcAreaColor(i12);
    }

    public final void setArcDepth(float f11) {
        float e11 = RangesKt.e(f11, 0.0f);
        if (this.f51726i != e11) {
            this.f51726i = e11;
            h(getWidth(), getHeight());
            invalidate();
        }
    }

    public final void setArcMainBackgroundColor(int i11) {
        if (this.f51727j != i11) {
            this.f51727j = i11;
            this.f51722e.setColor(i11);
            invalidate();
        }
    }

    public final void setArcSide(ArcSide arcSide) {
        Intrinsics.h(arcSide, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        if (this.f51725h != arcSide) {
            this.f51725h = arcSide;
            h(getWidth(), getHeight());
            invalidate();
        }
    }

    public final void setArcStroke(int i11, float f11) {
        setArcStrokeColor(i11);
        setArcStrokeWidth(f11);
    }

    public final void setArcStrokeColor(int i11) {
        if (this.f51729l != i11) {
            this.f51729l = i11;
            this.f51724g.setColor(i11);
            invalidate();
        }
    }

    public final void setArcStrokeWidth(float f11) {
        float e11 = RangesKt.e(f11, 0.0f);
        if (this.f51730m != e11) {
            this.f51730m = e11;
            this.f51724g.setStrokeWidth(e11);
            h(getWidth(), getHeight());
            invalidate();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ArcConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ArcConstraintLayout(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ArcConstraintLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f51718a = new Path();
        this.f51719b = new Path();
        this.f51720c = new Path();
        this.f51721d = new Path();
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(0);
        this.f51722e = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(0);
        this.f51723f = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setColor(0);
        paint3.setStrokeWidth(0.0f);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setStrokeJoin(Paint.Join.ROUND);
        paint3.setDither(true);
        this.f51724g = paint3;
        ArcSide arcSide = ArcSide.NONE;
        this.f51725h = arcSide;
        setWillNotDraw(false);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ArcConstraintLayout);
            Intrinsics.g(obtainStyledAttributes, "obtainStyledAttributes(...)");
            int i12 = obtainStyledAttributes.getInt(R$styleable.ArcConstraintLayout_aclArcSide, 0);
            if (i12 == 1) {
                arcSide = ArcSide.TOP;
            } else if (i12 == 2) {
                arcSide = ArcSide.BOTTOM;
            } else if (i12 == 3) {
                arcSide = ArcSide.LEFT;
            } else if (i12 == 4) {
                arcSide = ArcSide.RIGHT;
            }
            setArcSide(arcSide);
            setArcDepth(obtainStyledAttributes.getDimension(R$styleable.ArcConstraintLayout_aclArcDepth, 0.0f));
            setArcMainBackgroundColor(obtainStyledAttributes.getColor(R$styleable.ArcConstraintLayout_aclArcMainBackgroundColor, 0));
            setArcAreaColor(obtainStyledAttributes.getColor(R$styleable.ArcConstraintLayout_aclArcAreaColor, 0));
            setArcStrokeColor(obtainStyledAttributes.getColor(R$styleable.ArcConstraintLayout_aclArcStrokeColor, 0));
            setArcStrokeWidth(obtainStyledAttributes.getDimension(R$styleable.ArcConstraintLayout_aclArcStrokeWidth, 0.0f));
            obtainStyledAttributes.recycle();
        }
    }
}
