package com.transsnet.downloader.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$styleable;
import com.tn.lib.widget.TnTextView;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.R$string;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.R$layout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import py.q;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u0000 K2\u00020\u0001:\u0001\rB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014JE\u0010\u001b\u001a\u00020\f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u0010J\r\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u0010J\r\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010\u0010J1\u0010$\u001a\u00020\f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\f2\u0006\u0010&\u001a\u00020\t¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\t¢\u0006\u0004\b+\u0010,R$\u00103\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0016\u00105\u001a\u00020!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u00104R\u0016\u00108\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u00107R\u0016\u0010<\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u00107R\u0016\u0010>\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u00107R\u0016\u0010@\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u00107R\u0018\u0010C\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010F\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\"\u0010J\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bG\u00107\u001a\u0004\bH\u0010,\"\u0004\bI\u0010(¨\u0006L"}, d2 = {"Lcom/transsnet/downloader/widget/DownloadView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "res", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "a", "(Landroid/util/AttributeSet;)V", "b", "()V", "", "pageName", "setPageFrom", "(Ljava/lang/String;)V", "subjectId", "resourceId", "", "isSeries", "mutiRatio", "downloadTextResId", "setShowType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ZI)V", "setShowPlayType", "setAddCourse", "setCourseAdded", "tipTextColor", "", "tipsTextSize", "iconSrc", "setAttrs", "(Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;)V", "id", "setDownloadIconSrc", "(I)V", "setIcTintColor", "(Ljava/lang/Integer;)V", "getShowType", "()I", "Lpy/q;", "Lpy/q;", "getMViewBinding", "()Lpy/q;", "setMViewBinding", "(Lpy/q;)V", "mViewBinding", "F", "textSize", "c", "I", "downloadIconSrc", "d", "playIconSrc", "e", "textVisibility", "f", "textStyle", "g", "textColor", "h", "Ljava/lang/Integer;", "icTintColor", "i", "Ljava/lang/String;", "pageFrom", "j", "getType", "setType", "type", "Companion", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class DownloadView extends FrameLayout {
    public static final int ADD_COURSE = 2;
    public static final int COURSE_ADDED = 3;
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final int DOWNLOAD = 0;
    public static final int PLAY = 1;

    /* renamed from: a  reason: collision with root package name */
    private q f2301a;

    /* renamed from: b  reason: collision with root package name */
    private float f2302b;

    /* renamed from: c  reason: collision with root package name */
    private int f2303c;

    /* renamed from: d  reason: collision with root package name */
    private int f2304d;

    /* renamed from: e  reason: collision with root package name */
    private int f2305e;

    /* renamed from: f  reason: collision with root package name */
    private int f2306f;

    /* renamed from: g  reason: collision with root package name */
    private int f2307g;

    /* renamed from: h  reason: collision with root package name */
    private Integer f2308h;

    /* renamed from: i  reason: collision with root package name */
    private String f2309i;

    /* renamed from: j  reason: collision with root package name */
    private int f2310j;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public DownloadView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    private final void a(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.download_view);
        Intrinsics.g(obtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            this.f2302b = obtainStyledAttributes.getDimension(R$styleable.download_view_tips_textSize, this.f2302b);
            this.f2303c = obtainStyledAttributes.getResourceId(R$styleable.download_view_iconSrc, this.f2303c);
            this.f2304d = obtainStyledAttributes.getResourceId(R$styleable.download_view_playIconSrc, this.f2304d);
            this.f2306f = obtainStyledAttributes.getInteger(R$styleable.download_view_tips_textStyle, 1);
            this.f2307g = obtainStyledAttributes.getColor(R$styleable.download_view_tips_textColor, b.getColor(getContext(), R$color.white));
            if (obtainStyledAttributes.hasValue(R$styleable.download_view_tips_textColor)) {
                this.f2308h = Integer.valueOf(obtainStyledAttributes.getColor(R$styleable.download_view_tips_textColor, b.getColor(getContext(), R$color.white)));
            }
            this.f2305e = obtainStyledAttributes.getColor(R$styleable.download_view_tips_textVisibility, 0);
        } catch (Exception e11) {
            e11.printStackTrace();
        } catch (Throwable th2) {
            obtainStyledAttributes.recycle();
            throw th2;
        }
        obtainStyledAttributes.recycle();
    }

    private final void b() {
        TnTextView tnTextView;
        Typeface typeface;
        TnTextView tnTextView2;
        TnTextView tnTextView3;
        TnTextView tnTextView4;
        q qVar;
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        View.inflate(getContext(), R$layout.download_view_type_list, this);
        q a11 = q.a(this);
        this.f2301a = a11;
        if (!(a11 == null || (appCompatImageView2 = a11.f76601b) == null)) {
            appCompatImageView2.setImageResource(this.f2303c);
        }
        Integer num = this.f2308h;
        if (!(num == null || (qVar = this.f2301a) == null || (appCompatImageView = qVar.f76601b) == null)) {
            Intrinsics.e(num);
            appCompatImageView.setImageTintList(ColorStateList.valueOf(num.intValue()));
        }
        q qVar2 = this.f2301a;
        if (!(qVar2 == null || (tnTextView4 = qVar2.f76603d) == null)) {
            tnTextView4.setTextSize(0, this.f2302b);
        }
        q qVar3 = this.f2301a;
        if (!(qVar3 == null || (tnTextView3 = qVar3.f76603d) == null)) {
            tnTextView3.setTextColor(this.f2307g);
        }
        q qVar4 = this.f2301a;
        if (!(qVar4 == null || (tnTextView2 = qVar4.f76603d) == null)) {
            tnTextView2.setVisibility(this.f2305e);
        }
        q qVar5 = this.f2301a;
        if (qVar5 != null && (tnTextView = qVar5.f76603d) != null) {
            int i11 = this.f2306f;
            if (i11 == 0) {
                Context context = getContext();
                Intrinsics.g(context, "getContext(...)");
                typeface = jg.a.d(context);
            } else if (i11 == 1) {
                Context context2 = getContext();
                Intrinsics.g(context2, "getContext(...)");
                typeface = jg.a.c(context2);
            } else if (i11 == 2) {
                Context context3 = getContext();
                Intrinsics.g(context3, "getContext(...)");
                typeface = jg.a.a(context3);
            } else if (i11 != 3) {
                Context context4 = getContext();
                Intrinsics.g(context4, "getContext(...)");
                typeface = jg.a.c(context4);
            } else {
                Context context5 = getContext();
                Intrinsics.g(context5, "getContext(...)");
                typeface = jg.a.b(context5);
            }
            tnTextView.setTypeface(typeface);
        }
    }

    public static /* synthetic */ void setAttrs$default(DownloadView downloadView, Integer num, Float f11, Integer num2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = null;
        }
        if ((i11 & 2) != 0) {
            f11 = null;
        }
        if ((i11 & 4) != 0) {
            num2 = null;
        }
        downloadView.setAttrs(num, f11, num2);
    }

    public static /* synthetic */ void setShowType$default(DownloadView downloadView, String str, String str2, Boolean bool, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = "";
        }
        if ((i12 & 2) != 0) {
            str2 = "";
        }
        if ((i12 & 4) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i12 & 8) != 0) {
            z10 = false;
        }
        if ((i12 & 16) != 0) {
            i11 = R$string.download_movie;
        }
        downloadView.setShowType(str, str2, bool, z10, i11);
    }

    public final q getMViewBinding() {
        return this.f2301a;
    }

    public final int getShowType() {
        return this.f2310j;
    }

    public final int getType() {
        return this.f2310j;
    }

    public final void setAddCourse() {
        TnTextView tnTextView;
        AppCompatImageView appCompatImageView;
        this.f2310j = 2;
        q qVar = this.f2301a;
        if (!(qVar == null || (appCompatImageView = qVar.f76601b) == null)) {
            appCompatImageView.setImageResource(R$mipmap.ic_add);
        }
        q qVar2 = this.f2301a;
        if (qVar2 != null && (tnTextView = qVar2.f76603d) != null) {
            tnTextView.setTextById(R$string.education_add_course);
        }
    }

    public final void setAttrs(Integer num, Float f11, Integer num2) {
        q qVar;
        TnTextView tnTextView;
        TnTextView tnTextView2;
        AppCompatImageView appCompatImageView;
        if (num2 != null) {
            int intValue = num2.intValue();
            q qVar2 = this.f2301a;
            if (!(qVar2 == null || (appCompatImageView = qVar2.f76601b) == null)) {
                appCompatImageView.setImageResource(intValue);
            }
        }
        if (f11 != null) {
            float floatValue = f11.floatValue();
            q qVar3 = this.f2301a;
            if (!(qVar3 == null || (tnTextView2 = qVar3.f76603d) == null)) {
                tnTextView2.setTextSize(0, floatValue);
            }
        }
        if (num != null && (qVar = this.f2301a) != null && (tnTextView = qVar.f76603d) != null) {
            tnTextView.setTextColor(num.intValue());
        }
    }

    public final void setCourseAdded() {
        TnTextView tnTextView;
        AppCompatImageView appCompatImageView;
        this.f2310j = 3;
        q qVar = this.f2301a;
        if (!(qVar == null || (appCompatImageView = qVar.f76601b) == null)) {
            appCompatImageView.setImageResource(R$mipmap.ic_added);
        }
        q qVar2 = this.f2301a;
        if (qVar2 != null && (tnTextView = qVar2.f76603d) != null) {
            tnTextView.setTextById(R$string.education_added);
        }
    }

    public final void setDownloadIconSrc(int i11) {
        this.f2303c = i11;
        postInvalidate();
    }

    public final void setIcTintColor(Integer num) {
        this.f2308h = num;
        postInvalidate();
    }

    public final void setMViewBinding(q qVar) {
        this.f2301a = qVar;
    }

    public final void setPageFrom(String str) {
        Intrinsics.h(str, "pageName");
        this.f2309i = str;
    }

    public final void setShowPlayType() {
        Drawable drawable;
        q qVar;
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        TnTextView tnTextView;
        AppCompatImageView appCompatImageView3;
        this.f2310j = 1;
        q qVar2 = this.f2301a;
        if (!(qVar2 == null || (appCompatImageView3 = qVar2.f76601b) == null)) {
            appCompatImageView3.setImageResource(this.f2304d);
        }
        q qVar3 = this.f2301a;
        if (!(qVar3 == null || (tnTextView = qVar3.f76603d) == null)) {
            tnTextView.setTextById(R$string.play);
        }
        q qVar4 = this.f2301a;
        if (qVar4 == null || (appCompatImageView2 = qVar4.f76601b) == null) {
            drawable = null;
        } else {
            drawable = appCompatImageView2.getDrawable();
        }
        if (drawable != null && (qVar = this.f2301a) != null && (appCompatImageView = qVar.f76601b) != null) {
            appCompatImageView.setImageDrawable(drawable);
        }
    }

    public final void setShowType(String str, String str2, Boolean bool, boolean z10, int i11) {
        boolean z11;
        Drawable drawable;
        q qVar;
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        TnTextView tnTextView;
        AppCompatImageView appCompatImageView3;
        TnTextView tnTextView2;
        AppCompatImageView appCompatImageView4;
        DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
        if (bool != null) {
            z11 = bool.booleanValue();
        } else {
            z11 = false;
        }
        boolean w02 = a11.w0(str, str2, z11, z10);
        this.f2310j = w02 ? 1 : 0;
        if (!w02) {
            q qVar2 = this.f2301a;
            if (!(qVar2 == null || (appCompatImageView4 = qVar2.f76601b) == null)) {
                appCompatImageView4.setImageResource(this.f2303c);
            }
            q qVar3 = this.f2301a;
            if (qVar3 != null && (tnTextView2 = qVar3.f76603d) != null) {
                tnTextView2.setTextById(i11);
                return;
            }
            return;
        }
        q qVar4 = this.f2301a;
        if (!(qVar4 == null || (appCompatImageView3 = qVar4.f76601b) == null)) {
            appCompatImageView3.setImageResource(this.f2304d);
        }
        q qVar5 = this.f2301a;
        if (!(qVar5 == null || (tnTextView = qVar5.f76603d) == null)) {
            tnTextView.setTextById(R$string.play);
        }
        q qVar6 = this.f2301a;
        if (qVar6 == null || (appCompatImageView2 = qVar6.f76601b) == null) {
            drawable = null;
        } else {
            drawable = appCompatImageView2.getDrawable();
        }
        if (drawable != null && (qVar = this.f2301a) != null && (appCompatImageView = qVar.f76601b) != null) {
            appCompatImageView.setImageDrawable(drawable);
        }
    }

    public final void setType(int i11) {
        this.f2310j = i11;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public DownloadView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DownloadView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f2302b = (float) a0.a(12.0f);
        this.f2303c = R$mipmap.ic_download_red;
        this.f2304d = com.tn.lib.widget.R$mipmap.icon_play_white;
        this.f2306f = 1;
        this.f2307g = -1;
        this.f2309i = "";
        a(attributeSet);
        b();
    }
}
