package com.transsion.commercialization.pslink;

import ak.x;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Xfermode;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.ViewCompat;
import com.tn.lib.widget.R$color;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.commercialization.R$string;
import com.transsion.commercialization.R$styleable;
import com.transsnet.launcherlib.PalmStoreDownLoadTaskInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0005*\u0001f\u0018\u0000 i2\u00020\u0001:\u0001BB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0010H\u0014¢\u0006\u0004\b!\u0010 J\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\t2\u0006\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b(\u0010\u001aJ\u0017\u0010)\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b)\u0010\u001aJ\u0017\u0010\r\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\r\u0010\u001aJ\u0017\u0010*\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b*\u0010\u001aJ\u0017\u0010+\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b+\u0010\u001aJ\u0017\u0010,\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b,\u0010\u001aJ\u0017\u0010-\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b-\u0010\u001aJ#\u00100\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\n\u0010/\u001a\u00020.\"\u00020\tH\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b2\u0010\u001aJ\u0017\u00106\u001a\u0002052\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b6\u00107J\u001f\u00109\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u00108\u001a\u00020\"H\u0002¢\u0006\u0004\b9\u0010:J\u001f\u0010;\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u00108\u001a\u00020\"H\u0002¢\u0006\u0004\b;\u0010:J\u000f\u0010<\u001a\u00020\"H\u0002¢\u0006\u0004\b<\u0010$J\u000f\u0010=\u001a\u00020\tH\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\u00102\u0006\u0010?\u001a\u00020\tH\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0010H\u0002¢\u0006\u0004\bB\u0010 J\u000f\u0010C\u001a\u00020\u0010H\u0002¢\u0006\u0004\bC\u0010 J3\u0010I\u001a\u00020\u00102\u0006\u0010D\u001a\u00020\"2\u0006\u0010E\u001a\u00020\"2\b\u0010G\u001a\u0004\u0018\u00010F2\b\u0010H\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\bI\u0010JJ\u0019\u0010K\u001a\u00020\u00102\b\u0010G\u001a\u0004\u0018\u00010FH\u0002¢\u0006\u0004\bK\u0010LR\u0016\u0010N\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010MR\u0016\u0010Q\u001a\u00020O8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010PR\u0016\u0010R\u001a\u00020O8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u0010PR\u0016\u0010S\u001a\u00020O8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010PR\u0016\u0010T\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010MR\u0016\u0010U\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010MR\u0016\u0010V\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010MR\u0016\u0010W\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010MR\u0016\u0010X\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010MR\u0016\u0010[\u001a\u00020Y8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010ZR\u0016\u0010\\\u001a\u00020Y8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010ZR\u0016\u0010]\u001a\u00020Y8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010ZR\u0016\u0010`\u001a\u00020^8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010_R\u0016\u0010c\u001a\u00020a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010bR\u0018\u0010e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010dR\u0014\u0010h\u001a\u00020f8\u0002X\u0004¢\u0006\u0006\n\u0004\b6\u0010g¨\u0006j"}, d2 = {"Lcom/transsion/commercialization/pslink/PsLinkDownLoadButton;", "Landroid/widget/ProgressBar;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "w", "h", "oldw", "oldh", "", "onSizeChanged", "(IIII)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Lcom/transsion/ad/ps/model/RecommendInfo;", "itemInfo", "setItemInfo", "(Lcom/transsion/ad/ps/model/RecommendInfo;)V", "onAttachedToWindow", "()V", "onDetachedFromWindow", "", "getClassTag", "()Ljava/lang/String;", "res", "o", "(I)I", "d", "n", "f", "e", "i", "m", "", "colors", "l", "(Landroid/graphics/Canvas;[I)V", "j", "Landroid/graphics/RectF;", "mRectF", "Landroid/graphics/LinearGradient;", "p", "(Landroid/graphics/RectF;)Landroid/graphics/LinearGradient;", "text", "k", "(Landroid/graphics/Canvas;Ljava/lang/String;)V", "g", "getPercent", "b", "()I", "state", "setState", "(I)V", "a", "q", "callBackName", "param", "Lcom/transsnet/launcherlib/PalmStoreDownLoadTaskInfo;", "palmStoreDownLoadTaskInfo", "pkgName", "c", "(Ljava/lang/String;Ljava/lang/String;Lcom/transsnet/launcherlib/PalmStoreDownLoadTaskInfo;Ljava/lang/String;)V", "setInnerProgress", "(Lcom/transsnet/launcherlib/PalmStoreDownLoadTaskInfo;)V", "I", "mBgStyle", "", "F", "mBorderRadius", "mBorderWidth", "mTextSize", "mValidWidth", "mValidHeight", "mCurrentState", "mInstallColor", "mProgressColor", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "mPaintBg", "mPaintProgress", "textPaint", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "mProgressPath", "Landroid/graphics/PorterDuffXfermode;", "Landroid/graphics/PorterDuffXfermode;", "mPorterDuffMode", "Lcom/transsion/ad/ps/model/RecommendInfo;", "mItemInfo", "com/transsion/commercialization/pslink/PsLinkDownLoadButton$b", "Lcom/transsion/commercialization/pslink/PsLinkDownLoadButton$b;", "downloadCallback", "Companion", "Commercialization_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PsLinkDownLoadButton extends ProgressBar {
    public static final int BG_STYLE_DEF_BG_08 = 1;
    public static final int BG_STYLE_GRADIENT = 2;
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final int STATE_INSTALLED = 6;
    public static final int STATE_NETWORK_ERROR = 12;
    public static final int STATE_PROGRESS_DOWNLOADING = 2;
    public static final int STATE_PROGRESS_INSTALLED = 5;
    public static final int STATE_PROGRESS_INSTALLING = 4;
    public static final int STATE_PROGRESS_NONE = 0;
    public static final int STATE_PROGRESS_PAUSE = 3;
    public static final int STATE_PROGRESS_WAITING = 1;

    /* renamed from: a  reason: collision with root package name */
    private int f52995a;

    /* renamed from: b  reason: collision with root package name */
    private float f52996b;

    /* renamed from: c  reason: collision with root package name */
    private float f52997c;

    /* renamed from: d  reason: collision with root package name */
    private float f52998d;

    /* renamed from: e  reason: collision with root package name */
    private int f52999e;

    /* renamed from: f  reason: collision with root package name */
    private int f53000f;

    /* renamed from: g  reason: collision with root package name */
    private int f53001g;

    /* renamed from: h  reason: collision with root package name */
    private int f53002h;

    /* renamed from: i  reason: collision with root package name */
    private int f53003i;

    /* renamed from: j  reason: collision with root package name */
    private Paint f53004j;

    /* renamed from: k  reason: collision with root package name */
    private Paint f53005k;

    /* renamed from: l  reason: collision with root package name */
    private Paint f53006l;

    /* renamed from: m  reason: collision with root package name */
    private Path f53007m;

    /* renamed from: n  reason: collision with root package name */
    private PorterDuffXfermode f53008n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public RecommendInfo f53009o;

    /* renamed from: p  reason: collision with root package name */
    private final b f53010p;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PsLinkDownLoadButton f53011a;

        b(PsLinkDownLoadButton psLinkDownLoadButton) {
            this.f53011a = psLinkDownLoadButton;
        }

        public void a(String str, String str2, PalmStoreDownLoadTaskInfo palmStoreDownLoadTaskInfo, String str3) {
            String str4;
            Intrinsics.h(str, "callBackName");
            Intrinsics.h(str2, "param");
            a aVar = a.f53021a;
            aVar.a("callBackCommon: " + str + ", " + str2 + ", " + str3);
            RecommendInfo access$getMItemInfo$p = this.f53011a.f53009o;
            if (access$getMItemInfo$p != null) {
                str4 = access$getMItemInfo$p.getPackageName();
            } else {
                str4 = null;
            }
            if (TextUtils.equals(str4, str3)) {
                this.f53011a.c(str, str2, palmStoreDownLoadTaskInfo, str3);
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public PsLinkDownLoadButton(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    private final void a() {
        PsLinkServiceHelper.f53016a.g(this.f53010p);
    }

    private final int b() {
        return (int) (((float) 100) * ((((float) getProgress()) * 1.0f) / ((float) getMax())));
    }

    /* access modifiers changed from: private */
    public final void c(String str, String str2, PalmStoreDownLoadTaskInfo palmStoreDownLoadTaskInfo, String str3) {
        Integer num;
        Float f11;
        a aVar = a.f53021a;
        String classTag = getClassTag();
        if (palmStoreDownLoadTaskInfo != null) {
            num = Integer.valueOf(palmStoreDownLoadTaskInfo.getStatus());
        } else {
            num = null;
        }
        if (palmStoreDownLoadTaskInfo != null) {
            f11 = Float.valueOf(palmStoreDownLoadTaskInfo.getProgress());
        } else {
            f11 = null;
        }
        aVar.b(classTag + " --> dealWithCallBack() --> 开始刷新数据 -- callBackName = " + str + " -- pkgName = " + str3 + " -- status = " + num + " -- progress = " + f11 + "-- param.length = " + str2.length());
        if (palmStoreDownLoadTaskInfo != null) {
            RecommendInfo recommendInfo = this.f53009o;
            if (recommendInfo != null) {
                recommendInfo.setPalmStoreDownLoadTaskInfo(palmStoreDownLoadTaskInfo);
            }
            int status = palmStoreDownLoadTaskInfo.getStatus();
            if (status == 1) {
                setState(1);
            } else if (status == 2) {
                setInnerProgress(palmStoreDownLoadTaskInfo);
                setState(2);
            } else if (status == 3) {
                setInnerProgress(palmStoreDownLoadTaskInfo);
                setState(3);
                f.f53022a.h(str3, palmStoreDownLoadTaskInfo.getStatus());
            } else if (status == 6) {
                setState(5);
                f.f53022a.h(str3, palmStoreDownLoadTaskInfo.getStatus());
            } else if (status == 11) {
                setState(4);
            } else if (status == 12) {
                setState(12);
                f.f53022a.h(str3, palmStoreDownLoadTaskInfo.getStatus());
            }
        } else if (TextUtils.equals("installApp", str)) {
            RecommendInfo recommendInfo2 = this.f53009o;
            if (recommendInfo2 != null) {
                recommendInfo2.setPalmStoreDownLoadTaskInfo((PalmStoreDownLoadTaskInfo) null);
            }
            setState(5);
        } else if (TextUtils.equals("removedApp", str)) {
            setState(0);
        } else {
            setState(0);
        }
    }

    private final void d(Canvas canvas) {
        l(canvas, o(R$color.brand_gradient_start), o(R$color.brand_gradient_center), o(R$color.brand_gradient_end));
        String string = getContext().getResources().getString(R$string.ps_link_install);
        Intrinsics.g(string, "getString(...)");
        k(canvas, string);
    }

    private final void e(Canvas canvas) {
        int i11 = this.f52995a;
        if (i11 == 1) {
            int i12 = this.f53002h;
            l(canvas, i12, i12, i12);
        } else if (i11 == 2) {
            l(canvas, o(R$color.brand_gradient_start_60), o(R$color.brand_gradient_center_60), o(R$color.brand_gradient_end_60));
        }
        j(canvas);
        k(canvas, "");
        g(canvas, "");
    }

    private final void f(Canvas canvas) {
        int i11 = this.f52995a;
        if (i11 == 1) {
            int i12 = this.f53002h;
            l(canvas, i12, i12, i12);
        } else if (i11 == 2) {
            l(canvas, o(R$color.brand_gradient_start), o(R$color.brand_gradient_center), o(R$color.brand_gradient_end));
        }
        String string = getContext().getResources().getString(R$string.ps_link_open);
        Intrinsics.g(string, "getString(...)");
        k(canvas, string);
    }

    private final void g(Canvas canvas, String str) {
        this.f53006l.setColor(-1);
        if (TextUtils.isEmpty(str)) {
            str = getPercent();
        }
        float measureText = this.f53006l.measureText(str);
        float descent = this.f53006l.descent() + this.f53006l.ascent();
        float f11 = (float) 2;
        float measuredWidth = (((float) getMeasuredWidth()) - measureText) / f11;
        float f12 = ((float) (this.f53000f / 2)) - (descent / f11);
        float progress = (float) (((getProgress() - (100 / getMax())) * getMeasuredWidth()) / 100);
        if (progress > measuredWidth) {
            canvas.translate((float) getPaddingLeft(), (float) getPaddingTop());
        }
        canvas.clipRect(measuredWidth, 0.0f, progress, (float) getMeasuredHeight());
        canvas.drawText(str, measuredWidth, f12, this.f53006l);
    }

    private final String getClassTag() {
        String simpleName = PsLinkDownLoadButton.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    private final String getPercent() {
        return TextUtils.concat(new CharSequence[]{String.valueOf(b()), "%"}).toString();
    }

    private final void h(Canvas canvas) {
        l(canvas, o(R$color.brand_gradient_start), o(R$color.brand_gradient_center), o(R$color.brand_gradient_end));
        String string = getContext().getResources().getString(R$string.ps_link_installing);
        Intrinsics.g(string, "getString(...)");
        k(canvas, string);
    }

    private final void i(Canvas canvas) {
        int i11 = this.f52995a;
        if (i11 == 1) {
            int i12 = this.f53002h;
            l(canvas, i12, i12, i12);
        } else if (i11 == 2) {
            l(canvas, o(R$color.brand_gradient_start_60), o(R$color.brand_gradient_center_60), o(R$color.brand_gradient_end_60));
        }
        j(canvas);
        String string = getContext().getResources().getString(R$string.ps_link_continue);
        Intrinsics.g(string, "getString(...)");
        k(canvas, string);
        String string2 = getContext().getResources().getString(R$string.ps_link_continue);
        Intrinsics.g(string2, "getString(...)");
        g(canvas, string2);
    }

    private final void j(Canvas canvas) {
        Paint paint = this.f53004j;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        float progress = ((float) this.f52999e) * ((((float) getProgress()) * 1.0f) / ((float) getMax()));
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, progress, (float) getHeight(), this.f53004j);
        float f11 = this.f52997c;
        RectF rectF = new RectF(f11, f11, ((float) this.f52999e) - f11, ((float) this.f53000f) - f11);
        this.f53004j.setShader((Shader) null);
        this.f53004j.setColor(InputDeviceCompat.SOURCE_ANY);
        float f12 = this.f52996b;
        canvas.drawRoundRect(rectF, f12, f12, this.f53004j);
        this.f53005k.setStyle(style);
        this.f53005k.setShader(p(rectF));
        this.f53007m.reset();
        this.f53007m.addRect(new RectF(0.0f, 0.0f, progress, (float) this.f53000f), Path.Direction.CCW);
        this.f53005k.setXfermode(this.f53008n);
        canvas.drawPath(this.f53007m, this.f53005k);
        canvas.restoreToCount(saveLayer);
        this.f53005k.setXfermode((Xfermode) null);
    }

    private final void k(Canvas canvas, String str) {
        if (qi.b.f62987a.m()) {
            canvas.rotate(180.0f, ((float) this.f52999e) / 2.0f, ((float) this.f53000f) / 2.0f);
        }
        Paint paint = this.f53006l;
        int i11 = this.f53001g;
        int i12 = -1;
        if (!(i11 == 0 || i11 == 1 || ((i11 != 2 && i11 != 3 && i11 != 5) || this.f52995a == 2 || x.f50116a.a()))) {
            i12 = ViewCompat.MEASURED_STATE_MASK;
        }
        paint.setColor(i12);
        Paint paint2 = this.f53006l;
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        paint2.setTypeface(jg.a.a(context));
        if (TextUtils.isEmpty(str)) {
            str = getPercent();
        }
        float f11 = (float) 2;
        canvas.drawText(str, ((float) (this.f52999e / 2)) - (this.f53006l.measureText(str) / f11), ((float) (this.f53000f / 2)) - ((this.f53006l.descent() + this.f53006l.ascent()) / f11), this.f53006l);
    }

    private final void l(Canvas canvas, int... iArr) {
        this.f53004j.setStyle(Paint.Style.FILL);
        float f11 = this.f52997c;
        RectF rectF = new RectF(f11, f11, ((float) this.f52999e) - f11, ((float) this.f53000f) - f11);
        this.f53004j.setShader(new LinearGradient(0.0f, 0.0f, rectF.right, rectF.bottom, iArr, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        float f12 = this.f52996b;
        canvas.drawRoundRect(rectF, f12, f12, this.f53004j);
    }

    private final void m(Canvas canvas) {
        int i11 = this.f52995a;
        if (i11 == 1) {
            int i12 = this.f53002h;
            l(canvas, i12, i12, i12);
        } else if (i11 == 2) {
            l(canvas, o(R$color.brand_gradient_start_60), o(R$color.brand_gradient_center_60), o(R$color.brand_gradient_end_60));
        }
        j(canvas);
        String string = getContext().getString(com.transsion.baseui.R$string.retry_text);
        Intrinsics.g(string, "getString(...)");
        k(canvas, string);
    }

    private final void n(Canvas canvas) {
        l(canvas, o(R$color.brand_gradient_start), o(R$color.brand_gradient_center), o(R$color.brand_gradient_end));
        String string = getContext().getResources().getString(R$string.ps_link_waiting);
        Intrinsics.g(string, "getString(...)");
        k(canvas, string);
    }

    private final int o(int i11) {
        return getContext().getColor(i11);
    }

    private final LinearGradient p(RectF rectF) {
        return new LinearGradient(0.0f, 0.0f, rectF.right, rectF.bottom, new int[]{o(R$color.brand_gradient_start), o(R$color.brand_gradient_center), o(R$color.brand_gradient_end)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
    }

    private final void q() {
        PsLinkServiceHelper.f53016a.m(this.f53010p);
    }

    private final void setInnerProgress(PalmStoreDownLoadTaskInfo palmStoreDownLoadTaskInfo) {
        int i11;
        if (palmStoreDownLoadTaskInfo != null) {
            i11 = (int) palmStoreDownLoadTaskInfo.getProgress();
        } else {
            i11 = 0;
        }
        if (i11 > 100) {
            i11 = 100;
        }
        setProgress(i11);
    }

    private final void setState(int i11) {
        this.f53001g = i11;
        postInvalidate();
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q();
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        Intrinsics.h(canvas, "canvas");
        if (qi.b.f62987a.m()) {
            canvas.rotate(180.0f, ((float) this.f52999e) / 2.0f, ((float) this.f53000f) / 2.0f);
        }
        int i11 = this.f53001g;
        if (i11 == 0) {
            d(canvas);
        } else if (i11 == 1) {
            n(canvas);
        } else if (i11 == 2) {
            e(canvas);
        } else if (i11 == 3) {
            i(canvas);
        } else if (i11 == 4) {
            h(canvas);
        } else if (i11 == 5) {
            f(canvas);
        } else if (i11 == 12) {
            m(canvas);
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        float f11 = (float) 2;
        int measureText = (int) (this.f53006l.measureText("下载") + (this.f52997c * f11));
        int descent = (int) (this.f53006l.descent() + Math.abs(this.f53006l.ascent()) + (this.f52997c * f11));
        if (getLayoutParams().width == -2 && getLayoutParams().height == -2) {
            setMeasuredDimension(measureText, descent);
        } else if (getLayoutParams().width == -2) {
            setMeasuredDimension(measureText, size2);
        } else if (getLayoutParams().height == -2) {
            setMeasuredDimension(size, descent);
        }
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.f52999e = (getWidth() - getPaddingLeft()) - getPaddingRight();
        this.f53000f = (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    public final void setItemInfo(RecommendInfo recommendInfo) {
        PalmStoreDownLoadTaskInfo palmStoreDownLoadTaskInfo;
        Integer num;
        PalmStoreDownLoadTaskInfo palmStoreDownLoadTaskInfo2;
        String str;
        Intrinsics.h(recommendInfo, "itemInfo");
        this.f53009o = recommendInfo;
        PalmStoreDownLoadTaskInfo palmStoreDownLoadTaskInfo3 = null;
        if (recommendInfo != null) {
            palmStoreDownLoadTaskInfo = recommendInfo.getPalmStoreDownLoadTaskInfo();
        } else {
            palmStoreDownLoadTaskInfo = null;
        }
        if (palmStoreDownLoadTaskInfo == null) {
            qi.b bVar = qi.b.f62987a;
            RecommendInfo recommendInfo2 = this.f53009o;
            if (recommendInfo2 == null || (str = recommendInfo2.getPackageName()) == null) {
                str = "";
            }
            if (bVar.c(str)) {
                setState(5);
            } else {
                setState(0);
            }
        } else {
            RecommendInfo recommendInfo3 = this.f53009o;
            if (recommendInfo3 == null || (palmStoreDownLoadTaskInfo2 = recommendInfo3.getPalmStoreDownLoadTaskInfo()) == null) {
                num = null;
            } else {
                num = Integer.valueOf(palmStoreDownLoadTaskInfo2.getStatus());
            }
            if (num != null && num.intValue() == 1) {
                setState(1);
            } else if (num != null && num.intValue() == 11) {
                setState(4);
            } else if (num != null && num.intValue() == 3) {
                RecommendInfo recommendInfo4 = this.f53009o;
                if (recommendInfo4 != null) {
                    palmStoreDownLoadTaskInfo3 = recommendInfo4.getPalmStoreDownLoadTaskInfo();
                }
                setInnerProgress(palmStoreDownLoadTaskInfo3);
                setState(3);
            } else if (num != null && num.intValue() == 2) {
                RecommendInfo recommendInfo5 = this.f53009o;
                if (recommendInfo5 != null) {
                    palmStoreDownLoadTaskInfo3 = recommendInfo5.getPalmStoreDownLoadTaskInfo();
                }
                setInnerProgress(palmStoreDownLoadTaskInfo3);
                setState(2);
            } else if (num != null && num.intValue() == 12) {
                setState(12);
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public PsLinkDownLoadButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PsLinkDownLoadButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f52995a = 1;
        this.f53002h = o(R$color.bg_08);
        this.f53003i = InputDeviceCompat.SOURCE_ANY;
        this.f53004j = new Paint();
        this.f53005k = new Paint();
        this.f53006l = new Paint();
        this.f53007m = new Path();
        this.f53008n = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
        this.f53010p = new b(this);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.PsLinkDownLoadButton);
        Intrinsics.g(obtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f52996b = obtainStyledAttributes.getDimension(R$styleable.PsLinkDownLoadButton_border_radius, 0.0f);
        this.f52997c = obtainStyledAttributes.getDimension(R$styleable.PsLinkDownLoadButton_border_width, 6.0f);
        this.f52998d = obtainStyledAttributes.getDimension(R$styleable.PsLinkDownLoadButton_progress_textSize, 46.0f);
        this.f52995a = obtainStyledAttributes.getInt(R$styleable.PsLinkDownLoadButton_bg_style, 1);
        obtainStyledAttributes.recycle();
        this.f53004j.setAntiAlias(true);
        this.f53005k.setAntiAlias(true);
        this.f53006l.setTextSize(this.f52998d);
        this.f53006l.setAntiAlias(true);
    }
}
