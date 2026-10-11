package com.transsion.search.speech;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.tn.lib.view.FlowLayout;
import com.transsion.search.R$mipmap;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001LB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0013\u0010\u000eJ\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001aJ\u0015\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\b¢\u0006\u0004\b\"\u0010\u001aJ\u0015\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b'\u0010\u001aR\u0016\u0010*\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010,R\u0016\u0010/\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u0016\u00101\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u00100R\u0016\u00104\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u0002058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u00107R\u0016\u0010=\u001a\u00020#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010?\u001a\u0002058\u0002X\u0004¢\u0006\u0006\n\u0004\b>\u00107R\u0014\u0010A\u001a\u0002058\u0002X\u0004¢\u0006\u0006\n\u0004\b@\u00107R\u0014\u0010E\u001a\u00020B8\u0002X\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010G\u001a\u00020B8\u0002X\u0004¢\u0006\u0006\n\u0004\bF\u0010DR\u0014\u0010K\u001a\u00020H8\u0002X\u0004¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006M"}, d2 = {"Lcom/transsion/search/speech/SpeechRecognizerVolumeCircleView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "dp", "b", "(I)I", "", "d", "()V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "onDetachedFromWindow", "Lcom/transsion/search/speech/SpeechRecognizerVolumeCircleView$MicState;", "state", "setMicState", "(Lcom/transsion/search/speech/SpeechRecognizerVolumeCircleView$MicState;)V", "color", "setActiveCircleColor", "(I)V", "widthDp", "setActiveStrokeWidth", "", "duration", "setActiveAnimationDuration", "(J)V", "size", "setMicIconSize", "", "colors", "setLoadingGradientColors", "([I)V", "setLoadingStrokeWidth", "a", "Lcom/transsion/search/speech/SpeechRecognizerVolumeCircleView$MicState;", "mMicState", "", "F", "mActiveAnnulusRadius", "c", "mLoadingAngle", "J", "mActiveAnimationDuration", "e", "I", "mMicIconSize", "Landroid/graphics/Bitmap;", "f", "Landroid/graphics/Bitmap;", "mScaledMicIconNormal", "g", "mScaledMicIconActive", "h", "[I", "mLoadingGradientColors", "i", "mMicIconNormal", "j", "mMicIconActive", "Landroid/graphics/Paint;", "k", "Landroid/graphics/Paint;", "mActivePaint", "l", "mLoadingPaint", "Landroid/animation/ValueAnimator;", "m", "Landroid/animation/ValueAnimator;", "mActiveRadiusAnimator", "MicState", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SpeechRecognizerVolumeCircleView extends View {

    /* renamed from: a  reason: collision with root package name */
    private MicState f60998a;

    /* renamed from: b  reason: collision with root package name */
    private float f60999b;

    /* renamed from: c  reason: collision with root package name */
    private float f61000c;

    /* renamed from: d  reason: collision with root package name */
    private long f61001d;

    /* renamed from: e  reason: collision with root package name */
    private int f61002e;

    /* renamed from: f  reason: collision with root package name */
    private Bitmap f61003f;

    /* renamed from: g  reason: collision with root package name */
    private Bitmap f61004g;

    /* renamed from: h  reason: collision with root package name */
    private int[] f61005h;

    /* renamed from: i  reason: collision with root package name */
    private final Bitmap f61006i;

    /* renamed from: j  reason: collision with root package name */
    private final Bitmap f61007j;

    /* renamed from: k  reason: collision with root package name */
    private final Paint f61008k;

    /* renamed from: l  reason: collision with root package name */
    private final Paint f61009l;

    /* renamed from: m  reason: collision with root package name */
    private final ValueAnimator f61010m;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/transsion/search/speech/SpeechRecognizerVolumeCircleView$MicState;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "ACTIVE", "LOADING", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public enum MicState {
        NORMAL,
        ACTIVE,
        LOADING;

        static {
            MicState[] $values;
            $ENTRIES = EnumEntriesKt.a($values);
        }

        public static EnumEntries<MicState> getEntries() {
            return $ENTRIES;
        }
    }

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f61011a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.transsion.search.speech.SpeechRecognizerVolumeCircleView$MicState[] r0 = com.transsion.search.speech.SpeechRecognizerVolumeCircleView.MicState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.search.speech.SpeechRecognizerVolumeCircleView$MicState r1 = com.transsion.search.speech.SpeechRecognizerVolumeCircleView.MicState.LOADING     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.search.speech.SpeechRecognizerVolumeCircleView$MicState r1 = com.transsion.search.speech.SpeechRecognizerVolumeCircleView.MicState.ACTIVE     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f61011a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.search.speech.SpeechRecognizerVolumeCircleView.a.<clinit>():void");
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SpeechRecognizerVolumeCircleView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final int b(int i11) {
        return (int) TypedValue.applyDimension(1, (float) i11, getContext().getResources().getDisplayMetrics());
    }

    /* access modifiers changed from: private */
    public static final void c(SpeechRecognizerVolumeCircleView speechRecognizerVolumeCircleView, ValueAnimator valueAnimator) {
        double d11;
        Intrinsics.h(valueAnimator, "animation");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        speechRecognizerVolumeCircleView.f60999b = ((Float) animatedValue).floatValue();
        float animatedFraction = valueAnimator.getAnimatedFraction();
        Paint paint = speechRecognizerVolumeCircleView.f61008k;
        double d12 = (double) animatedFraction;
        if (d12 <= 0.5d) {
            d11 = ((double) 255) * (((double) 1) - (d12 * 0.5d));
        } else {
            d11 = ((double) 255) * (0.5d - ((d12 - 0.5d) * 0.5d));
        }
        paint.setAlpha((int) d11);
        speechRecognizerVolumeCircleView.invalidate();
    }

    private final void d() {
        float min = ((float) (Math.min(getWidth(), getHeight()) / 2)) - (this.f61008k.getStrokeWidth() / ((float) 2));
        this.f61010m.setFloatValues(new float[]{(float) (this.f61002e / 2), min});
        this.f61010m.setDuration(this.f61001d);
        this.f61010m.setRepeatCount(-1);
        this.f61010m.start();
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f61010m.cancel();
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        Intrinsics.h(canvas, "canvas");
        super.onDraw(canvas);
        int i11 = a.f61011a[this.f60998a.ordinal()];
        if (i11 == 1) {
            float width = (float) (getWidth() / 2);
            float height = (float) (getHeight() / 2);
            float f11 = (float) (this.f61002e / 2);
            canvas.drawArc(width - f11, height - f11, width + f11, height + f11, this.f61000c, 270.0f, false, this.f61009l);
            float f12 = this.f61000c + 5.0f;
            this.f61000c = f12;
            if (f12 > 360.0f) {
                this.f61000c = 0.0f;
            }
            postInvalidateOnAnimation();
        } else if (i11 != 2) {
            canvas.drawBitmap(this.f61003f, (float) ((getWidth() - this.f61002e) / 2), (float) ((getHeight() - this.f61002e) / 2), (Paint) null);
        } else {
            Bitmap bitmap = this.f61004g;
            int width2 = (getWidth() - this.f61002e) / 2;
            int height2 = getHeight();
            int i12 = this.f61002e;
            int i13 = (height2 - i12) / 2;
            canvas.drawCircle((float) ((i12 / 2) + width2), (float) ((i12 / 2) + i13), this.f60999b, this.f61008k);
            canvas.drawBitmap(bitmap, (float) width2, (float) i13, (Paint) null);
        }
    }

    public final void setActiveAnimationDuration(long j11) {
        this.f61001d = j11;
    }

    public final void setActiveCircleColor(int i11) {
        this.f61008k.setColor(i11);
        invalidate();
    }

    public final void setActiveStrokeWidth(int i11) {
        this.f61008k.setStrokeWidth((float) b(i11));
        invalidate();
    }

    public final void setLoadingGradientColors(int[] iArr) {
        Intrinsics.h(iArr, "colors");
        this.f61005h = iArr;
        Paint paint = this.f61009l;
        int i11 = iArr[0];
        int i12 = iArr[1];
        paint.setShader(new SweepGradient((float) (getWidth() / 2), (float) (getHeight() / 2), new int[]{i11, i12, i12, i11}, new float[]{0.0f, 0.5f, 0.75f, 1.0f}));
        invalidate();
    }

    public final void setLoadingStrokeWidth(int i11) {
        this.f61009l.setStrokeWidth((float) b(i11));
        invalidate();
    }

    public final void setMicIconSize(int i11) {
        int b11 = b(i11);
        this.f61002e = b11;
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(this.f61006i, b11, b11, true);
        Intrinsics.g(createScaledBitmap, "createScaledBitmap(...)");
        this.f61003f = createScaledBitmap;
        Bitmap bitmap = this.f61007j;
        int i12 = this.f61002e;
        Bitmap createScaledBitmap2 = Bitmap.createScaledBitmap(bitmap, i12, i12, true);
        Intrinsics.g(createScaledBitmap2, "createScaledBitmap(...)");
        this.f61004g = createScaledBitmap2;
        invalidate();
    }

    public final void setMicState(MicState micState) {
        Intrinsics.h(micState, "state");
        this.f60998a = micState;
        if (micState == MicState.ACTIVE) {
            d();
        } else {
            this.f61010m.cancel();
        }
        invalidate();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SpeechRecognizerVolumeCircleView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SpeechRecognizerVolumeCircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        this.f60998a = MicState.NORMAL;
        this.f61001d = 1000;
        this.f61002e = b(80);
        this.f61005h = new int[]{Color.parseColor("#2166E5"), Color.parseColor("#1DD171")};
        Bitmap decodeResource = BitmapFactory.decodeResource(context.getResources(), R$mipmap.sr_icon_normal);
        Intrinsics.g(decodeResource, "decodeResource(...)");
        this.f61006i = decodeResource;
        Bitmap decodeResource2 = BitmapFactory.decodeResource(context.getResources(), R$mipmap.sr_icon_active);
        Intrinsics.g(decodeResource2, "decodeResource(...)");
        this.f61007j = decodeResource2;
        Paint paint = new Paint();
        paint.setColor(FlowLayout.SPACING_AUTO);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(context.getResources().getDisplayMetrics().density);
        paint.setAntiAlias(true);
        this.f61008k = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(style);
        paint2.setStrokeWidth((float) b(2));
        paint2.setAntiAlias(true);
        this.f61009l = paint2;
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator.addUpdateListener(new p(this));
        this.f61010m = valueAnimator;
        int i11 = this.f61002e;
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeResource, i11, i11, true);
        Intrinsics.g(createScaledBitmap, "createScaledBitmap(...)");
        this.f61003f = createScaledBitmap;
        int i12 = this.f61002e;
        Bitmap createScaledBitmap2 = Bitmap.createScaledBitmap(decodeResource2, i12, i12, true);
        Intrinsics.g(createScaledBitmap2, "createScaledBitmap(...)");
        this.f61004g = createScaledBitmap2;
        setLoadingGradientColors(this.f61005h);
    }
}
