package com.transsion.shorttv._channel.ui.widget;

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
import com.transsion.core.utils.e;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$mipmap;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.R$styleable;
import com.transsion.shorttv.base.widget.TnTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ms.u;
import tr.c;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b \u0018\u0000 E2\u00020\u0001:\u0001\rB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014JE\u0010\u001b\u001a\u00020\f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u0010J1\u0010\"\u001a\u00020\f2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\t¢\u0006\u0004\b$\u0010%R$\u0010,\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010-R\u0016\u00101\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00100R\u0016\u00105\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00100R\u0016\u00107\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00100R\u0016\u00109\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00100R\u0018\u0010<\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010?\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\"\u0010D\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b@\u00100\u001a\u0004\bA\u0010%\"\u0004\bB\u0010C¨\u0006F"}, d2 = {"Lcom/transsion/shorttv/_channel/ui/widget/ShortTvDownloadView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "res", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "a", "(Landroid/util/AttributeSet;)V", "b", "()V", "", "pageName", "setPageFrom", "(Ljava/lang/String;)V", "subjectId", "resourceId", "", "isSeries", "mutiRatio", "downloadTextResId", "setShowType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ZI)V", "setShowPlayType", "tipTextColor", "", "tipsTextSize", "iconSrc", "setAttrs", "(Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;)V", "getShowType", "()I", "Lms/u;", "Lms/u;", "getMViewBinding", "()Lms/u;", "setMViewBinding", "(Lms/u;)V", "mViewBinding", "F", "textSize", "c", "I", "downloadIconSrc", "d", "playIconSrc", "e", "textVisibility", "f", "textStyle", "g", "textColor", "h", "Ljava/lang/Integer;", "icTintColor", "i", "Ljava/lang/String;", "pageFrom", "j", "getType", "setType", "(I)V", "type", "Companion", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ShortTvDownloadView extends FrameLayout {
    public static final int ADD_COURSE = 2;
    public static final int COURSE_ADDED = 3;
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final int DOWNLOAD = 0;
    public static final int PLAY = 1;

    /* renamed from: a  reason: collision with root package name */
    private u f64853a;

    /* renamed from: b  reason: collision with root package name */
    private float f64854b;

    /* renamed from: c  reason: collision with root package name */
    private int f64855c;

    /* renamed from: d  reason: collision with root package name */
    private int f64856d;

    /* renamed from: e  reason: collision with root package name */
    private int f64857e;

    /* renamed from: f  reason: collision with root package name */
    private int f64858f;

    /* renamed from: g  reason: collision with root package name */
    private int f64859g;

    /* renamed from: h  reason: collision with root package name */
    private Integer f64860h;

    /* renamed from: i  reason: collision with root package name */
    private String f64861i;

    /* renamed from: j  reason: collision with root package name */
    private int f64862j;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTvDownloadView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    private final void a(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.short_tv_download_view);
        Intrinsics.g(obtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            this.f64854b = obtainStyledAttributes.getDimension(R$styleable.short_tv_download_view_tips_textSize, this.f64854b);
            this.f64855c = obtainStyledAttributes.getResourceId(R$styleable.short_tv_download_view_iconSrc, this.f64855c);
            this.f64856d = obtainStyledAttributes.getResourceId(R$styleable.short_tv_download_view_playIconSrc, this.f64856d);
            this.f64858f = obtainStyledAttributes.getInteger(R$styleable.short_tv_download_view_short_tv_tips_textStyle, 1);
            this.f64859g = obtainStyledAttributes.getColor(R$styleable.short_tv_download_view_tips_textColor, b.getColor(getContext(), R$color.short_tv_white));
            if (obtainStyledAttributes.hasValue(R$styleable.short_tv_download_view_tips_textColor)) {
                this.f64860h = Integer.valueOf(obtainStyledAttributes.getColor(R$styleable.short_tv_download_view_tips_textColor, b.getColor(getContext(), R$color.short_tv_white)));
            }
            this.f64857e = obtainStyledAttributes.getColor(R$styleable.short_tv_download_view_tips_textVisibility, 0);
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
        u uVar;
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        View.inflate(getContext(), R$layout.short_tv_download_view_type_list, this);
        u a11 = u.a(this);
        this.f64853a = a11;
        if (!(a11 == null || (appCompatImageView2 = a11.f75935b) == null)) {
            appCompatImageView2.setImageResource(this.f64855c);
        }
        Integer num = this.f64860h;
        if (!(num == null || (uVar = this.f64853a) == null || (appCompatImageView = uVar.f75935b) == null)) {
            Intrinsics.e(num);
            appCompatImageView.setImageTintList(ColorStateList.valueOf(num.intValue()));
        }
        u uVar2 = this.f64853a;
        if (!(uVar2 == null || (tnTextView4 = uVar2.f75937d) == null)) {
            tnTextView4.setTextSize(0, this.f64854b);
        }
        u uVar3 = this.f64853a;
        if (!(uVar3 == null || (tnTextView3 = uVar3.f75937d) == null)) {
            tnTextView3.setTextColor(this.f64859g);
        }
        u uVar4 = this.f64853a;
        if (!(uVar4 == null || (tnTextView2 = uVar4.f75937d) == null)) {
            tnTextView2.setVisibility(this.f64857e);
        }
        u uVar5 = this.f64853a;
        if (uVar5 != null && (tnTextView = uVar5.f75937d) != null) {
            int i11 = this.f64858f;
            if (i11 == 0) {
                Context context = getContext();
                Intrinsics.g(context, "getContext(...)");
                typeface = c.d(context);
            } else if (i11 == 1) {
                Context context2 = getContext();
                Intrinsics.g(context2, "getContext(...)");
                typeface = c.c(context2);
            } else if (i11 == 2) {
                Context context3 = getContext();
                Intrinsics.g(context3, "getContext(...)");
                typeface = c.a(context3);
            } else if (i11 != 3) {
                Context context4 = getContext();
                Intrinsics.g(context4, "getContext(...)");
                typeface = c.c(context4);
            } else {
                Context context5 = getContext();
                Intrinsics.g(context5, "getContext(...)");
                typeface = c.b(context5);
            }
            tnTextView.setTypeface(typeface);
        }
    }

    public static /* synthetic */ void setAttrs$default(ShortTvDownloadView shortTvDownloadView, Integer num, Float f11, Integer num2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = null;
        }
        if ((i11 & 2) != 0) {
            f11 = null;
        }
        if ((i11 & 4) != 0) {
            num2 = null;
        }
        shortTvDownloadView.setAttrs(num, f11, num2);
    }

    public static /* synthetic */ void setShowType$default(ShortTvDownloadView shortTvDownloadView, String str, String str2, Boolean bool, boolean z10, int i11, int i12, Object obj) {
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
            i11 = R$string.short_tv_download;
        }
        shortTvDownloadView.setShowType(str, str2, bool, z10, i11);
    }

    public final u getMViewBinding() {
        return this.f64853a;
    }

    public final int getShowType() {
        return this.f64862j;
    }

    public final int getType() {
        return this.f64862j;
    }

    public final void setAttrs(Integer num, Float f11, Integer num2) {
        u uVar;
        TnTextView tnTextView;
        TnTextView tnTextView2;
        AppCompatImageView appCompatImageView;
        if (num2 != null) {
            int intValue = num2.intValue();
            u uVar2 = this.f64853a;
            if (!(uVar2 == null || (appCompatImageView = uVar2.f75935b) == null)) {
                appCompatImageView.setImageResource(intValue);
            }
        }
        if (f11 != null) {
            float floatValue = f11.floatValue();
            u uVar3 = this.f64853a;
            if (!(uVar3 == null || (tnTextView2 = uVar3.f75937d) == null)) {
                tnTextView2.setTextSize(0, floatValue);
            }
        }
        if (num != null && (uVar = this.f64853a) != null && (tnTextView = uVar.f75937d) != null) {
            tnTextView.setTextColor(num.intValue());
        }
    }

    public final void setMViewBinding(u uVar) {
        this.f64853a = uVar;
    }

    public final void setPageFrom(String str) {
        Intrinsics.h(str, "pageName");
        this.f64861i = str;
    }

    public final void setShowPlayType() {
        Drawable drawable;
        u uVar;
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        TnTextView tnTextView;
        AppCompatImageView appCompatImageView3;
        this.f64862j = 1;
        u uVar2 = this.f64853a;
        if (!(uVar2 == null || (appCompatImageView3 = uVar2.f75935b) == null)) {
            appCompatImageView3.setImageResource(this.f64856d);
        }
        u uVar3 = this.f64853a;
        if (!(uVar3 == null || (tnTextView = uVar3.f75937d) == null)) {
            tnTextView.setTextById(R$string.short_tv_play);
        }
        u uVar4 = this.f64853a;
        if (uVar4 == null || (appCompatImageView2 = uVar4.f75935b) == null) {
            drawable = null;
        } else {
            drawable = appCompatImageView2.getDrawable();
        }
        if (drawable != null && (uVar = this.f64853a) != null && (appCompatImageView = uVar.f75935b) != null) {
            appCompatImageView.setImageDrawable(drawable);
        }
    }

    public final void setShowType(String str, String str2, Boolean bool, boolean z10, int i11) {
        TnTextView tnTextView;
        AppCompatImageView appCompatImageView;
        this.f64862j = 0;
        u uVar = this.f64853a;
        if (!(uVar == null || (appCompatImageView = uVar.f75935b) == null)) {
            appCompatImageView.setImageResource(this.f64855c);
        }
        u uVar2 = this.f64853a;
        if (uVar2 != null && (tnTextView = uVar2.f75937d) != null) {
            tnTextView.setTextById(i11);
        }
    }

    public final void setType(int i11) {
        this.f64862j = i11;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTvDownloadView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTvDownloadView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f64854b = (float) e.a(12.0f);
        this.f64855c = R$mipmap.short_tv_ic_download_red;
        this.f64856d = R$mipmap.short_tv_icon_play_white;
        this.f64858f = 1;
        this.f64859g = -1;
        this.f64861i = "";
        a(attributeSet);
        b();
    }
}
