package com.transsnet.downloader.widget;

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
import com.tn.lib.widget.R$mipmap;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import py.e1;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001a\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001a\u0010\u001dR\u0016\u0010 \u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020\u00068\u0002XD¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/transsnet/downloader/widget/DownloadInfoExtendView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "m", "()V", "r", "", "l", "()Z", "o", "k", "", "getNewTextByConfig", "()Ljava/lang/String;", "Lcom/transsion/moviedetailapi/bean/Subject;", "bean", "showData", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "desc", "(Ljava/lang/String;)V", "a", "Z", "isExtend", "Lpy/e1;", "b", "Lpy/e1;", "mViewBinding", "c", "Ljava/lang/String;", "description", "d", "I", "mMaxLinesOnShrink", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownloadInfoExtendView extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private boolean f72069a;

    /* renamed from: b  reason: collision with root package name */
    private e1 f72070b;

    /* renamed from: c  reason: collision with root package name */
    private String f72071c;

    /* renamed from: d  reason: collision with root package name */
    private final int f72072d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DownloadInfoExtendView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        m();
        this.f72069a = true;
        this.f72072d = 3;
    }

    private final String getNewTextByConfig() {
        AppCompatTextView appCompatTextView;
        StaticLayout staticLayout;
        AppCompatTextView appCompatTextView2;
        e1 e1Var;
        AppCompatTextView appCompatTextView3;
        String str = this.f72071c;
        if (str == null) {
            str = "";
        }
        e1 e1Var2 = this.f72070b;
        if (e1Var2 == null || (appCompatTextView = e1Var2.f76395c) == null) {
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
        if (staticLayout.getLineCount() > this.f72072d) {
            e1 e1Var3 = this.f72070b;
            if (!(e1Var3 == null || (appCompatTextView2 = e1Var3.f76394b) == null)) {
                appCompatTextView2.setVisibility(appCompatTextView.getVisibility());
            }
            CharSequence subSequence = str.subSequence(0, staticLayout.getLineEnd(this.f72072d - 1) - 3);
            return subSequence + "...";
        } else if (l() || (e1Var = this.f72070b) == null || (appCompatTextView3 = e1Var.f76394b) == null) {
            return str;
        } else {
            appCompatTextView3.setVisibility(8);
            return str;
        }
    }

    private final void k() {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        this.f72069a = true;
        e1 e1Var = this.f72070b;
        if (!(e1Var == null || (appCompatTextView2 = e1Var.f76394b) == null)) {
            appCompatTextView2.setText(appCompatTextView2.getContext().getString(R$string.str_hide));
            Drawable drawable = appCompatTextView2.getContext().getDrawable(R$mipmap.libui_ic_up_hide);
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            }
            appCompatTextView2.setCompoundDrawables((Drawable) null, (Drawable) null, drawable, (Drawable) null);
        }
        e1 e1Var2 = this.f72070b;
        if (e1Var2 != null && (appCompatTextView = e1Var2.f76395c) != null) {
            appCompatTextView.setText(this.f72071c);
        }
    }

    private final boolean l() {
        return false;
    }

    private final void m() {
        AppCompatTextView appCompatTextView;
        e1 a11 = e1.a(View.inflate(getContext(), R$layout.view_download_info_extend_layout, this));
        this.f72070b = a11;
        if (a11 != null && (appCompatTextView = a11.f76394b) != null) {
            appCompatTextView.setOnClickListener(new g(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void n(DownloadInfoExtendView downloadInfoExtendView, View view) {
        if (downloadInfoExtendView.f72069a) {
            downloadInfoExtendView.o();
        } else {
            downloadInfoExtendView.k();
        }
    }

    private final void o() {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        this.f72069a = false;
        e1 e1Var = this.f72070b;
        if (!(e1Var == null || (appCompatTextView2 = e1Var.f76394b) == null)) {
            appCompatTextView2.setText(appCompatTextView2.getContext().getString(R$string.str_more));
            Drawable drawable = appCompatTextView2.getContext().getDrawable(R$mipmap.libui_ic_down_more);
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            }
            appCompatTextView2.setCompoundDrawables((Drawable) null, (Drawable) null, drawable, (Drawable) null);
        }
        e1 e1Var2 = this.f72070b;
        if (e1Var2 != null && (appCompatTextView = e1Var2.f76395c) != null) {
            appCompatTextView.setText(getNewTextByConfig());
        }
    }

    /* access modifiers changed from: private */
    public static final void p(DownloadInfoExtendView downloadInfoExtendView) {
        downloadInfoExtendView.r();
    }

    /* access modifiers changed from: private */
    public static final void q(DownloadInfoExtendView downloadInfoExtendView) {
        downloadInfoExtendView.r();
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
        this.f72071c = str;
        e1 e1Var = this.f72070b;
        if (e1Var != null && (b11 = e1Var.getRoot()) != null) {
            b11.post(new h(this));
        }
    }

    public final void showData(String str) {
        ConstraintLayout b11;
        if (str == null) {
            str = "";
        }
        this.f72071c = str;
        e1 e1Var = this.f72070b;
        if (e1Var != null && (b11 = e1Var.getRoot()) != null) {
            b11.post(new i(this));
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public DownloadInfoExtendView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public DownloadInfoExtendView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }
}
