package com.transsion.shorttv_pugc.ui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$mipmap;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv_pugc.bean.Subject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ms.s0;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001a\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001a\u0010\u001dR\u0016\u0010 \u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020\u00068\u0002XD¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/transsion/shorttv_pugc/ui/widget/ShortTvDownloadInfoExtendView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "m", "()V", "r", "", "l", "()Z", "o", "k", "", "getNewTextByConfig", "()Ljava/lang/String;", "Lcom/transsion/shorttv_pugc/bean/Subject;", "bean", "showData", "(Lcom/transsion/shorttv_pugc/bean/Subject;)V", "desc", "(Ljava/lang/String;)V", "a", "Z", "isExtend", "Lms/s0;", "b", "Lms/s0;", "mViewBinding", "c", "Ljava/lang/String;", "description", "d", "I", "mMaxLinesOnShrink", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvDownloadInfoExtendView extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private boolean f66527a;

    /* renamed from: b  reason: collision with root package name */
    private s0 f66528b;

    /* renamed from: c  reason: collision with root package name */
    private String f66529c;

    /* renamed from: d  reason: collision with root package name */
    private final int f66530d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTvDownloadInfoExtendView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        m();
        this.f66527a = true;
        this.f66530d = 3;
    }

    private final String getNewTextByConfig() {
        AppCompatTextView appCompatTextView;
        StaticLayout staticLayout;
        AppCompatTextView appCompatTextView2;
        s0 s0Var;
        AppCompatTextView appCompatTextView3;
        String str = this.f66529c;
        if (str == null) {
            str = "";
        }
        s0 s0Var2 = this.f66528b;
        if (s0Var2 == null || (appCompatTextView = s0Var2.f75927c) == null) {
            return str;
        }
        TextPaint paint = appCompatTextView.getPaint();
        Intrinsics.g(paint, "getPaint(...)");
        if (Build.VERSION.SDK_INT > 23) {
            staticLayout = StaticLayout.Builder.obtain(str, 0, str.length(), paint, appCompatTextView.getWidth()).build();
        } else {
            staticLayout = new StaticLayout(str, paint, appCompatTextView.getWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        }
        Intrinsics.e(staticLayout);
        if (staticLayout.getLineCount() > this.f66530d) {
            s0 s0Var3 = this.f66528b;
            if (!(s0Var3 == null || (appCompatTextView2 = s0Var3.f75926b) == null)) {
                appCompatTextView2.setVisibility(appCompatTextView.getVisibility());
            }
            CharSequence subSequence = str.subSequence(0, staticLayout.getLineEnd(this.f66530d - 1) - 3);
            return subSequence + "...";
        } else if (l() || (s0Var = this.f66528b) == null || (appCompatTextView3 = s0Var.f75926b) == null) {
            return str;
        } else {
            appCompatTextView3.setVisibility(8);
            return str;
        }
    }

    private final void k() {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        this.f66527a = true;
        s0 s0Var = this.f66528b;
        if (!(s0Var == null || (appCompatTextView2 = s0Var.f75926b) == null)) {
            appCompatTextView2.setText(appCompatTextView2.getContext().getString(R$string.short_tv_str_hide));
            Drawable drawable = appCompatTextView2.getContext().getDrawable(R$mipmap.short_tv_ic_up_hide);
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            }
            appCompatTextView2.setCompoundDrawables((Drawable) null, (Drawable) null, drawable, (Drawable) null);
        }
        s0 s0Var2 = this.f66528b;
        if (s0Var2 != null && (appCompatTextView = s0Var2.f75927c) != null) {
            appCompatTextView.setText(this.f66529c);
        }
    }

    private final boolean l() {
        return false;
    }

    private final void m() {
        AppCompatTextView appCompatTextView;
        s0 a11 = s0.a(View.inflate(getContext(), R$layout.short_tv_view_download_info_extend_layout, this));
        this.f66528b = a11;
        if (a11 != null && (appCompatTextView = a11.f75926b) != null) {
            appCompatTextView.setOnClickListener(new m(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void n(ShortTvDownloadInfoExtendView shortTvDownloadInfoExtendView, View view) {
        if (shortTvDownloadInfoExtendView.f66527a) {
            shortTvDownloadInfoExtendView.o();
        } else {
            shortTvDownloadInfoExtendView.k();
        }
    }

    private final void o() {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        this.f66527a = false;
        s0 s0Var = this.f66528b;
        if (!(s0Var == null || (appCompatTextView2 = s0Var.f75926b) == null)) {
            appCompatTextView2.setText(appCompatTextView2.getContext().getString(R$string.short_tv_str_more));
            Drawable drawable = appCompatTextView2.getContext().getDrawable(R$mipmap.short_tv_ic_down_more);
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            }
            appCompatTextView2.setCompoundDrawables((Drawable) null, (Drawable) null, drawable, (Drawable) null);
        }
        s0 s0Var2 = this.f66528b;
        if (s0Var2 != null && (appCompatTextView = s0Var2.f75927c) != null) {
            appCompatTextView.setText(getNewTextByConfig());
        }
    }

    /* access modifiers changed from: private */
    public static final void p(ShortTvDownloadInfoExtendView shortTvDownloadInfoExtendView) {
        shortTvDownloadInfoExtendView.r();
    }

    /* access modifiers changed from: private */
    public static final void q(ShortTvDownloadInfoExtendView shortTvDownloadInfoExtendView) {
        shortTvDownloadInfoExtendView.r();
    }

    private final void r() {
        o();
    }

    public final void showData(Subject subject) {
        String str;
        ConstraintLayout b11;
        if (subject == null || (str = subject.getDescription()) == null) {
            str = "";
        }
        this.f66529c = str;
        s0 s0Var = this.f66528b;
        if (s0Var != null && (b11 = s0Var.getRoot()) != null) {
            b11.post(new l(this));
        }
    }

    public final void showData(String str) {
        ConstraintLayout b11;
        if (str == null) {
            str = "";
        }
        this.f66529c = str;
        s0 s0Var = this.f66528b;
        if (s0Var != null && (b11 = s0Var.getRoot()) != null) {
            b11.post(new k(this));
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTvDownloadInfoExtendView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTvDownloadInfoExtendView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }
}
