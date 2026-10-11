package com.transsion.commercialization.task.wheel;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.cloud.tmc.miniapp.utils.toast.ToastStrategy;
import com.tn.lib.view.FlowLayout;
import com.transsion.bean.lottery.LotteryDrawResultEntity;
import com.transsion.bean.lottery.LotteryUserActivityInfoPriceBean;
import com.transsion.bean.lottery.LotteryUserActivityInfoPriceItemsBean;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0002\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015JG\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 JG\u0010%\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0011H\u0002¢\u0006\u0004\b%\u0010&J\u0013\u0010(\u001a\u00020!*\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\n2\b\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u001d¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u00020\n2\u0006\u00101\u001a\u00020\u0011¢\u0006\u0004\b2\u00103J\u001d\u00107\u001a\u00020\n2\u000e\u00106\u001a\n\u0012\u0004\u0012\u000205\u0018\u000104¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\n2\b\b\u0001\u00109\u001a\u00020\u0006¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020\n¢\u0006\u0004\b<\u0010\fJ\u0017\u0010?\u001a\u00020\n2\b\u0010>\u001a\u0004\u0018\u00010=¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020\n¢\u0006\u0004\bA\u0010\fJ/\u0010F\u001a\u00020\n2\u0006\u0010B\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u00062\u0006\u0010D\u001a\u00020\u00062\u0006\u0010E\u001a\u00020\u0006H\u0014¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\bH\u0010IJ\u0015\u0010K\u001a\u00020\n2\u0006\u0010J\u001a\u00020\u0011¢\u0006\u0004\bK\u00103J\u0015\u0010L\u001a\u00020\n2\u0006\u0010J\u001a\u00020\u0011¢\u0006\u0004\bL\u00103J\u000f\u0010M\u001a\u00020\nH\u0014¢\u0006\u0004\bM\u0010\fR\u0016\u0010Q\u001a\u00020N8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010T\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u0002050U8\u0002X\u0004¢\u0006\u0006\n\u0004\bV\u0010WR \u0010]\u001a\u000e\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020!0Y8\u0002X\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010$\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010^R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020_0U8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010WR\u0016\u0010b\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010aR\u0014\u0010e\u001a\u00020c8\u0002X\u0004¢\u0006\u0006\n\u0004\bC\u0010dR\u0014\u0010f\u001a\u00020c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010dR\u0014\u0010g\u001a\u00020c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010dR\u0014\u0010k\u001a\u00020h8\u0002X\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010n\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010o\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010mR\u0014\u0010q\u001a\u00020h8\u0002X\u0004¢\u0006\u0006\n\u0004\bp\u0010jR\u0014\u0010s\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010rR\u0014\u0010u\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\bt\u0010rR\u0014\u0010w\u001a\u00020\u00118\u0002XD¢\u0006\u0006\n\u0004\bv\u0010^R\u0018\u0010z\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010|\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b{\u0010^R\u0016\u0010~\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b}\u0010^R\u0017\u0010\u0001\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010^R\u0018\u0010\u0001\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010^R\u001b\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bB\u0010\u0001R\u0018\u0010\u0001\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010^R\u0018\u0010\u0001\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010^¨\u0006\u0001"}, d2 = {"Lcom/transsion/commercialization/task/wheel/LuckyWheelView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "m", "()V", "j", "i", "Landroid/graphics/Canvas;", "canvas", "", "cx", "cy", "f", "(Landroid/graphics/Canvas;FF)V", "Landroid/graphics/Path;", "path", "centerX", "centerY", "radius", "cutRadius", "edgeAngleDeg", "", "isStartEdge", "e", "(Landroid/graphics/Path;FFFFFZ)V", "Landroid/graphics/Bitmap;", "bitmap", "startAngle", "sweepAngle", "g", "(Landroid/graphics/Canvas;Landroid/graphics/Bitmap;FFFFF)V", "Landroid/graphics/drawable/Drawable;", "o", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;", "Lcom/transsion/commercialization/task/wheel/e;", "listener", "setOnWheelStateListener", "(Lcom/transsion/commercialization/task/wheel/e;)V", "enable", "setDebugMidLineEnabled", "(Z)V", "speed", "setStartAngularSpeed", "(F)V", "", "Lcom/transsion/bean/lottery/LotteryUserActivityInfoPriceItemsBean;", "data", "setWheelItems", "(Ljava/util/List;)V", "resId", "setCenterIndicator", "(I)V", "startIndicator", "Lcom/transsion/bean/lottery/LotteryDrawResultEntity$LotteryResultBean;", "lotteryDrawResult", "endIndicator", "(Lcom/transsion/bean/lottery/LotteryDrawResultEntity$LotteryResultBean;)V", "resetIndicator", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "onDraw", "(Landroid/graphics/Canvas;)V", "ratio", "setImageSizeRatio", "setImageRadiusRatio", "onDetachedFromWindow", "Lcom/transsion/commercialization/task/wheel/LuckyWheelView$IndicatorState;", "a", "Lcom/transsion/commercialization/task/wheel/LuckyWheelView$IndicatorState;", "indicatorState", "b", "Lcom/transsion/commercialization/task/wheel/e;", "stateListener", "", "c", "Ljava/util/List;", "items", "", "", "d", "Ljava/util/Map;", "bitmapCache", "F", "", "sectorMidRadians", "Z", "showDebugMidLine", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "sectorPaint", "sectorMidPaint", "indicatorMidPaint", "Landroid/graphics/RectF;", "k", "Landroid/graphics/RectF;", "wheelRect", "l", "Landroid/graphics/Path;", "sectorPath", "cutPath", "n", "quarterRect", "I", "colorLight", "p", "colorWhite", "q", "quarterRadiusRatio", "r", "Landroid/graphics/Bitmap;", "indicatorBitmap", "s", "indicatorSizePx", "t", "indicatorWorldAngle", "u", "startAngularSpeed", "v", "currentAngularSpeed", "Landroid/animation/ValueAnimator;", "Landroid/animation/ValueAnimator;", "animator", "x", "imageSizeRatio", "y", "imageRadiusRatio", "IndicatorState", "Commercialization_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class LuckyWheelView extends View {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public IndicatorState f53128a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public e f53129b;

    /* renamed from: c  reason: collision with root package name */
    private final List f53130c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final Map f53131d;

    /* renamed from: e  reason: collision with root package name */
    private float f53132e;

    /* renamed from: f  reason: collision with root package name */
    private final List f53133f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f53134g;

    /* renamed from: h  reason: collision with root package name */
    private final Paint f53135h;

    /* renamed from: i  reason: collision with root package name */
    private final Paint f53136i;

    /* renamed from: j  reason: collision with root package name */
    private final Paint f53137j;

    /* renamed from: k  reason: collision with root package name */
    private final RectF f53138k;

    /* renamed from: l  reason: collision with root package name */
    private final Path f53139l;

    /* renamed from: m  reason: collision with root package name */
    private final Path f53140m;

    /* renamed from: n  reason: collision with root package name */
    private final RectF f53141n;

    /* renamed from: o  reason: collision with root package name */
    private final int f53142o;

    /* renamed from: p  reason: collision with root package name */
    private final int f53143p;

    /* renamed from: q  reason: collision with root package name */
    private final float f53144q;

    /* renamed from: r  reason: collision with root package name */
    private Bitmap f53145r;

    /* renamed from: s  reason: collision with root package name */
    private final float f53146s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public float f53147t;

    /* renamed from: u  reason: collision with root package name */
    private float f53148u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public float f53149v;

    /* renamed from: w  reason: collision with root package name */
    private ValueAnimator f53150w;

    /* renamed from: x  reason: collision with root package name */
    private float f53151x;

    /* renamed from: y  reason: collision with root package name */
    private float f53152y;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/transsion/commercialization/task/wheel/LuckyWheelView$IndicatorState;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "ACCELERATING", "SPINNING", "STOPPING", "Commercialization_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    private enum IndicatorState {
        IDLE,
        ACCELERATING,
        SPINNING,
        STOPPING;

        static {
            IndicatorState[] $values;
            $ENTRIES = EnumEntriesKt.a($values);
        }

        public static EnumEntries<IndicatorState> getEntries() {
            return $ENTRIES;
        }
    }

    /* compiled from: source */
    public static final class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LuckyWheelView f53153a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ LotteryDrawResultEntity.LotteryResultBean f53154b;

        a(LuckyWheelView luckyWheelView, LotteryDrawResultEntity.LotteryResultBean lotteryResultBean) {
            this.f53153a = luckyWheelView;
            this.f53154b = lotteryResultBean;
        }

        public void onAnimationEnd(Animator animator) {
            Intrinsics.h(animator, "animation");
            this.f53153a.f53128a = IndicatorState.IDLE;
            this.f53153a.f53149v = 0.0f;
            e access$getStateListener$p = this.f53153a.f53129b;
            if (access$getStateListener$p != null) {
                access$getStateListener$p.c(this.f53154b);
            }
        }
    }

    /* compiled from: source */
    public static final class b extends CustomTarget {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LuckyWheelView f53155a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ LotteryUserActivityInfoPriceItemsBean f53156b;

        b(LuckyWheelView luckyWheelView, LotteryUserActivityInfoPriceItemsBean lotteryUserActivityInfoPriceItemsBean) {
            this.f53155a = luckyWheelView;
            this.f53156b = lotteryUserActivityInfoPriceItemsBean;
        }

        public void onResourceReady(Bitmap bitmap, Transition transition) {
            Intrinsics.h(bitmap, "resource");
            Map access$getBitmapCache$p = this.f53155a.f53131d;
            String imgUrl = this.f53156b.getImgUrl();
            if (imgUrl == null) {
                imgUrl = "";
            }
            access$getBitmapCache$p.put(imgUrl, bitmap);
            this.f53155a.invalidate();
        }

        public void onLoadCleared(Drawable drawable) {
        }
    }

    /* compiled from: source */
    public static final class c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LuckyWheelView f53157a;

        c(LuckyWheelView luckyWheelView) {
            this.f53157a = luckyWheelView;
        }

        public void onAnimationEnd(Animator animator) {
            Intrinsics.h(animator, "animation");
            this.f53157a.f53147t = 0.0f;
            this.f53157a.f53149v = 0.0f;
            this.f53157a.f53128a = IndicatorState.IDLE;
            this.f53157a.invalidate();
        }
    }

    /* compiled from: source */
    public static final class d extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LuckyWheelView f53158a;

        d(LuckyWheelView luckyWheelView) {
            this.f53158a = luckyWheelView;
        }

        public void onAnimationEnd(Animator animator) {
            Intrinsics.h(animator, "animation");
            this.f53158a.m();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LuckyWheelView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final void e(Path path, float f11, float f12, float f13, float f14, float f15, boolean z10) {
        float f16;
        float f17 = f13 + f11;
        this.f53141n.set(f17 - f14, f12 - f14, f17 + f14, f14 + f12);
        Path path2 = new Path();
        path2.moveTo(f17, f12);
        RectF rectF = this.f53141n;
        if (z10) {
            f16 = -90.0f;
        } else {
            f16 = 90.0f;
        }
        path2.arcTo(rectF, 180.0f, f16);
        path2.close();
        Matrix matrix = new Matrix();
        matrix.setRotate(f15, f11, f12);
        path2.transform(matrix);
        path.addPath(path2);
    }

    private final void f(Canvas canvas, float f11, float f12) {
        Bitmap bitmap = this.f53145r;
        if (bitmap != null) {
            float f13 = this.f53146s / 2.0f;
            canvas.save();
            canvas.rotate(this.f53147t, f11, f12);
            float f14 = f12 - f13;
            float f15 = f12 + f13;
            canvas.drawBitmap(bitmap, (Rect) null, new RectF(f11 - f13, f14, f11 + f13, f15), (Paint) null);
            if (this.f53134g) {
                canvas.drawLine(f11, f14, f11, f15, this.f53137j);
            }
            canvas.restore();
        }
    }

    private final void g(Canvas canvas, Bitmap bitmap, float f11, float f12, float f13, float f14, float f15) {
        double radians = Math.toRadians((double) (f11 + (f12 / 2.0f)));
        double d11 = (double) (this.f53152y * f15);
        float cos = (float) (((double) f13) + (Math.cos(radians) * d11));
        float sin = (float) (((double) f14) + (d11 * Math.sin(radians)));
        float f16 = (f15 * this.f53151x) / 2.0f;
        canvas.drawBitmap(bitmap, (Rect) null, new RectF(cos - f16, sin - f16, cos + f16, sin + f16), (Paint) null);
    }

    /* access modifiers changed from: private */
    public static final void h(LuckyWheelView luckyWheelView, ValueAnimator valueAnimator) {
        Intrinsics.h(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        luckyWheelView.f53147t = ((Float) animatedValue).floatValue();
        luckyWheelView.invalidate();
    }

    private final void i() {
        for (LotteryUserActivityInfoPriceItemsBean lotteryUserActivityInfoPriceItemsBean : this.f53130c) {
            Glide.with((View) this).asBitmap().load(lotteryUserActivityInfoPriceItemsBean.getImgUrl()).into(new b(this, lotteryUserActivityInfoPriceItemsBean));
        }
    }

    private final void j() {
        ValueAnimator valueAnimator = this.f53150w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f53128a = IndicatorState.STOPPING;
        float f11 = this.f53147t;
        float f12 = (360.0f - (f11 % 360.0f)) % 360.0f;
        if (f12 < 1.0f) {
            f12 += 360.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{f11, f12 + f11});
        ofFloat.setDuration(1200);
        ofFloat.setInterpolator(new DecelerateInterpolator());
        ofFloat.addUpdateListener(new d(this));
        ofFloat.addListener(new c(this));
        ofFloat.start();
        this.f53150w = ofFloat;
    }

    /* access modifiers changed from: private */
    public static final void k(LuckyWheelView luckyWheelView, ValueAnimator valueAnimator) {
        Intrinsics.h(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        luckyWheelView.f53147t = ((Float) animatedValue).floatValue();
        luckyWheelView.invalidate();
    }

    /* access modifiers changed from: private */
    public static final void l(LuckyWheelView luckyWheelView, ValueAnimator valueAnimator) {
        Intrinsics.h(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        luckyWheelView.f53149v = floatValue;
        luckyWheelView.f53147t = (luckyWheelView.f53147t + floatValue) % 360.0f;
        luckyWheelView.invalidate();
    }

    /* access modifiers changed from: private */
    public final void m() {
        if (this.f53128a == IndicatorState.ACCELERATING) {
            this.f53128a = IndicatorState.SPINNING;
            e eVar = this.f53129b;
            if (eVar != null) {
                eVar.a();
            }
            ValueAnimator valueAnimator = this.f53150w;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
            ofFloat.setDuration(16);
            ofFloat.setRepeatCount(-1);
            ofFloat.addUpdateListener(new a(this));
            ofFloat.start();
            this.f53150w = ofFloat;
        }
    }

    /* access modifiers changed from: private */
    public static final void n(LuckyWheelView luckyWheelView, ValueAnimator valueAnimator) {
        Intrinsics.h(valueAnimator, "it");
        float f11 = luckyWheelView.f53148u;
        luckyWheelView.f53149v = f11;
        luckyWheelView.f53147t = (luckyWheelView.f53147t + f11) % 360.0f;
        luckyWheelView.invalidate();
    }

    private final Bitmap o(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            Intrinsics.g(bitmap, "getBitmap(...)");
            return bitmap;
        }
        Bitmap createBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.g(createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return createBitmap;
    }

    public final void endIndicator(LotteryDrawResultEntity.LotteryResultBean lotteryResultBean) {
        String str;
        LotteryUserActivityInfoPriceBean price;
        if (this.f53128a == IndicatorState.SPINNING) {
            Iterator it = this.f53130c.iterator();
            int i11 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i11 = -1;
                    break;
                }
                String id2 = ((LotteryUserActivityInfoPriceItemsBean) it.next()).getId();
                if (lotteryResultBean == null || (price = lotteryResultBean.getPrice()) == null) {
                    str = null;
                } else {
                    str = price.getId();
                }
                if (Intrinsics.c(id2, str)) {
                    break;
                }
                i11++;
            }
            if (i11 == -1) {
                e eVar = this.f53129b;
                if (eVar != null) {
                    eVar.f("奖品列表中没有目标ID");
                }
                j();
                return;
            }
            LotteryUserActivityInfoPriceItemsBean lotteryUserActivityInfoPriceItemsBean = (LotteryUserActivityInfoPriceItemsBean) this.f53130c.get(i11);
            this.f53128a = IndicatorState.STOPPING;
            e eVar2 = this.f53129b;
            if (eVar2 != null) {
                eVar2.b(lotteryUserActivityInfoPriceItemsBean);
            }
            ValueAnimator valueAnimator = this.f53150w;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f11 = ((float) i11) * this.f53132e;
            float f12 = this.f53147t;
            float f13 = f11 - (f12 % 360.0f);
            if (f13 < 0.0f) {
                f13 += 360.0f;
            }
            long n11 = RangesKt.n((long) (((float) 2200) * (this.f53149v / 20.0f)), 1500, ToastStrategy.LONG_DURATION_TIMEOUT);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{this.f53147t, f12 + f13 + 720.0f});
            ofFloat.setDuration(n11);
            ofFloat.setInterpolator(new DecelerateInterpolator());
            ofFloat.addUpdateListener(new b(this));
            ofFloat.addListener(new a(this, lotteryResultBean));
            ofFloat.start();
            this.f53150w = ofFloat;
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f53150w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f53128a = IndicatorState.IDLE;
        this.f53131d.clear();
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        int i11;
        Canvas canvas2 = canvas;
        Intrinsics.h(canvas2, "canvas");
        super.onDraw(canvas);
        if (!this.f53130c.isEmpty()) {
            float centerX = this.f53138k.centerX();
            float centerY = this.f53138k.centerY();
            float width = this.f53138k.width() / 2.0f;
            float f11 = width * this.f53144q;
            int i12 = 0;
            float f12 = -90.0f - (this.f53132e / 2.0f);
            int i13 = 0;
            for (Object next : this.f53130c) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    CollectionsKt.u();
                }
                LotteryUserActivityInfoPriceItemsBean lotteryUserActivityInfoPriceItemsBean = (LotteryUserActivityInfoPriceItemsBean) next;
                this.f53139l.reset();
                this.f53139l.moveTo(centerX, centerY);
                this.f53139l.arcTo(this.f53138k, f12, this.f53132e);
                this.f53139l.close();
                this.f53140m.reset();
                float f13 = centerX;
                float f14 = centerY;
                float f15 = width;
                float f16 = f11;
                int i15 = i13;
                float f17 = f12;
                e(this.f53140m, f13, f14, f15, f16, f12, true);
                e(this.f53140m, f13, f14, f15, f16, f17 + this.f53132e, false);
                this.f53139l.op(this.f53140m, Path.Op.DIFFERENCE);
                Paint paint = this.f53135h;
                if (i15 % 2 == 0) {
                    i11 = this.f53142o;
                } else {
                    i11 = this.f53143p;
                }
                paint.setColor(i11);
                canvas2.drawPath(this.f53139l, this.f53135h);
                if (this.f53134g) {
                    double doubleValue = ((Number) this.f53133f.get(i15)).doubleValue();
                    canvas.drawLine(centerX, centerY, centerX + (((float) Math.cos(doubleValue)) * width), centerY + (((float) Math.sin(doubleValue)) * width), this.f53136i);
                }
                f12 = f17 + this.f53132e;
                i13 = i14;
            }
            float f18 = -90.0f - (this.f53132e / 2.0f);
            for (Object next2 : this.f53130c) {
                int i16 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.u();
                }
                Bitmap bitmap = (Bitmap) this.f53131d.get(((LotteryUserActivityInfoPriceItemsBean) next2).getImgUrl());
                if (bitmap != null) {
                    g(canvas, bitmap, f18, this.f53132e, centerX, centerY, width);
                }
                f18 += this.f53132e;
                i12 = i16;
            }
            f(canvas2, centerX, centerY);
        }
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        float min = (float) Math.min(i11, i12);
        this.f53138k.set(0.0f, 0.0f, min, min);
    }

    public final void resetIndicator() {
        j();
    }

    public final void setCenterIndicator(int i11) {
        Bitmap bitmap;
        Drawable drawable = androidx.core.content.b.getDrawable(getContext(), i11);
        if (drawable != null) {
            bitmap = o(drawable);
        } else {
            bitmap = null;
        }
        this.f53145r = bitmap;
        invalidate();
    }

    public final void setDebugMidLineEnabled(boolean z10) {
        this.f53134g = z10;
        invalidate();
    }

    public final void setImageRadiusRatio(float f11) {
        this.f53152y = RangesKt.l(f11, 0.3f, 0.9f);
        invalidate();
    }

    public final void setImageSizeRatio(float f11) {
        this.f53151x = RangesKt.l(f11, 0.1f, 0.6f);
        invalidate();
    }

    public final void setOnWheelStateListener(e eVar) {
        this.f53129b = eVar;
    }

    public final void setStartAngularSpeed(float f11) {
        if (f11 > 0.0f) {
            this.f53148u = f11;
        }
    }

    public final void setWheelItems(List<LotteryUserActivityInfoPriceItemsBean> list) {
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            this.f53130c.clear();
            this.f53131d.clear();
            this.f53133f.clear();
            this.f53130c.addAll(collection);
            this.f53132e = 360.0f / ((float) this.f53130c.size());
            int size = this.f53130c.size();
            for (int i11 = 0; i11 < size; i11++) {
                this.f53133f.add(Double.valueOf(Math.toRadians((double) ((((float) i11) * this.f53132e) - 90.0f))));
            }
            i();
            invalidate();
        }
    }

    public final void startIndicator() {
        if (this.f53128a == IndicatorState.IDLE) {
            this.f53128a = IndicatorState.ACCELERATING;
            e eVar = this.f53129b;
            if (eVar != null) {
                eVar.d();
            }
            e eVar2 = this.f53129b;
            if (eVar2 != null) {
                eVar2.e();
            }
            ValueAnimator valueAnimator = this.f53150w;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, this.f53148u});
            ofFloat.setDuration(200);
            ofFloat.addUpdateListener(new c(this));
            ofFloat.addListener(new d(this));
            ofFloat.start();
            this.f53150w = ofFloat;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LuckyWheelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LuckyWheelView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LuckyWheelView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        setLayerType(1, (Paint) null);
        this.f53128a = IndicatorState.IDLE;
        this.f53130c = new ArrayList();
        this.f53131d = new LinkedHashMap();
        this.f53133f = new ArrayList();
        this.f53135h = new Paint(1);
        Paint paint = new Paint(1);
        paint.setColor(FlowLayout.SPACING_AUTO);
        paint.setStrokeWidth(3.0f);
        this.f53136i = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(-16776961);
        paint2.setStrokeWidth(3.0f);
        this.f53137j = paint2;
        this.f53138k = new RectF();
        this.f53139l = new Path();
        this.f53140m = new Path();
        this.f53141n = new RectF();
        this.f53142o = Color.parseColor("#FFF5E2");
        this.f53143p = Color.parseColor("#FFFFFF");
        this.f53144q = 0.05f;
        this.f53146s = context.getResources().getDisplayMetrics().density * 96.0f;
        this.f53148u = 20.0f;
        this.f53151x = 0.33f;
        this.f53152y = 0.65f;
    }
}
