package com.transsion.home.view;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.a0;
import com.tn.lib.widget.R$color;
import com.transsion.home.bean.HomeTabItem;
import com.transsion.home.bean.NameImage;
import ej.f;
import j00.b;
import jg.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import ti.q;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J/\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\u0010H\u0016¢\u0006\u0004\b \u0010\u001eJ\u000f\u0010!\u001a\u00020\u0010H\u0016¢\u0006\u0004\b!\u0010\u001eJ\u0017\u0010\"\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\"\u0010\u000fJ\u001d\u0010%\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u0010¢\u0006\u0004\b%\u0010\u0014J\u0015\u0010'\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u0010¢\u0006\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u001b\u00104\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\f\u00102\u001a\u0004\b3\u0010\u001eR\u001b\u00107\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b5\u00102\u001a\u0004\b6\u0010\u001e¨\u00068"}, d2 = {"Lcom/transsion/home/view/CustomTabAdView;", "Landroid/widget/FrameLayout;", "Lj00/b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/transsion/home/bean/HomeTabItem;", "homeTabItem", "Landroidx/appcompat/widget/AppCompatImageView;", "imageView", "", "d", "(Lcom/transsion/home/bean/HomeTabItem;Landroidx/appcompat/widget/AppCompatImageView;)V", "g", "(Lcom/transsion/home/bean/HomeTabItem;)V", "", "p0", "p1", "onSelected", "(II)V", "onDeselected", "", "p2", "", "p3", "onEnter", "(IIFZ)V", "onLeave", "getContentLeft", "()I", "getContentTop", "getContentRight", "getContentBottom", "showData", "normalColor", "selectedColor", "changeTextColor", "textColor", "setTextColor", "(I)V", "Landroidx/appcompat/widget/AppCompatTextView;", "a", "Landroidx/appcompat/widget/AppCompatTextView;", "textView", "b", "I", "mSelectedColor", "c", "mNormalColor", "Lkotlin/Lazy;", "getMLeftPadding", "mLeftPadding", "e", "getMRightPadding", "mRightPadding", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class CustomTabAdView extends FrameLayout implements b {
    public static final int $stable = 8;

    /* renamed from: a  reason: collision with root package name */
    private AppCompatTextView f54780a;

    /* renamed from: b  reason: collision with root package name */
    private int f54781b;

    /* renamed from: c  reason: collision with root package name */
    private int f54782c;

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f54783d = LazyKt.b(new a());

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f54784e = LazyKt.b(new b());

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CustomTabAdView(Context context) {
        super(context);
        Intrinsics.h(context, "context");
        this.f54781b = androidx.core.content.b.getColor(context, R$color.text_01);
        this.f54782c = androidx.core.content.b.getColor(context, R$color.text_02);
    }

    private final void d(HomeTabItem homeTabItem, AppCompatImageView appCompatImageView) {
        int i11;
        NameImage nameImage;
        Integer width;
        if (homeTabItem == null || (nameImage = homeTabItem.getNameImage()) == null || (width = nameImage.getWidth()) == null) {
            i11 = -2;
        } else {
            i11 = a0.a((float) width.intValue());
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i11, a0.a(22.0f));
        layoutParams.gravity = 17;
        layoutParams.bottomMargin = 20;
        layoutParams.topMargin = 20;
        removeAllViews();
        q.f63668a.a(appCompatImageView);
        addView(appCompatImageView, layoutParams);
    }

    /* access modifiers changed from: private */
    public static final int e() {
        return a0.a(12.0f);
    }

    /* access modifiers changed from: private */
    public static final int f() {
        return a0.a(10.0f);
    }

    private final void g(HomeTabItem homeTabItem) {
        String str;
        removeAllViews();
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f54780a = appCompatTextView;
        if (homeTabItem != null) {
            str = homeTabItem.getName();
        } else {
            str = null;
        }
        appCompatTextView.setText(str);
        appCompatTextView.setTextSize(14.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        appCompatTextView.setPadding(getMLeftPadding(), 0, getMRightPadding(), 0);
        appCompatTextView.setGravity(17);
        layoutParams.gravity = 17;
        addView(appCompatTextView, layoutParams);
    }

    private final int getMLeftPadding() {
        return ((Number) this.f54783d.getValue()).intValue();
    }

    private final int getMRightPadding() {
        return ((Number) this.f54784e.getValue()).intValue();
    }

    /* access modifiers changed from: private */
    public static final Unit h(CustomTabAdView customTabAdView, AppCompatImageView appCompatImageView, HomeTabItem homeTabItem, boolean z10, boolean z11, long j11) {
        if (!z10) {
            customTabAdView.removeView(appCompatImageView);
            customTabAdView.g(homeTabItem);
        }
        return Unit.f74408a;
    }

    public final void changeTextColor(int i11, int i12) {
        this.f54782c = i11;
        this.f54781b = i12;
    }

    public int getContentBottom() {
        return 0;
    }

    public int getContentLeft() {
        return 0;
    }

    public int getContentRight() {
        return 0;
    }

    public int getContentTop() {
        return 0;
    }

    public void onDeselected(int i11, int i12) {
        TextPaint paint;
        AppCompatTextView appCompatTextView = this.f54780a;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(this.f54782c);
        }
        AppCompatTextView appCompatTextView2 = this.f54780a;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setTextSize(14.0f);
        }
        AppCompatTextView appCompatTextView3 = this.f54780a;
        if (!(appCompatTextView3 == null || (paint = appCompatTextView3.getPaint()) == null)) {
            paint.setFakeBoldText(false);
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            paint.setTypeface(a.d(context));
        }
        AppCompatTextView appCompatTextView4 = this.f54780a;
        if (appCompatTextView4 != null) {
            appCompatTextView4.setPadding(getMLeftPadding(), 0, getMRightPadding(), 0);
        }
    }

    public void onEnter(int i11, int i12, float f11, boolean z10) {
        TextPaint paint;
        AppCompatTextView appCompatTextView = this.f54780a;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(this.f54781b);
        }
        AppCompatTextView appCompatTextView2 = this.f54780a;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setTextSize(16.0f);
        }
        AppCompatTextView appCompatTextView3 = this.f54780a;
        if (appCompatTextView3 != null && (paint = appCompatTextView3.getPaint()) != null) {
            paint.setFakeBoldText(true);
            paint.setTypeface(Typeface.DEFAULT_BOLD);
        }
    }

    public void onLeave(int i11, int i12, float f11, boolean z10) {
        TextPaint paint;
        AppCompatTextView appCompatTextView = this.f54780a;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(this.f54782c);
        }
        AppCompatTextView appCompatTextView2 = this.f54780a;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setTextSize(16.0f);
        }
        AppCompatTextView appCompatTextView3 = this.f54780a;
        if (appCompatTextView3 != null && (paint = appCompatTextView3.getPaint()) != null) {
            paint.setFakeBoldText(false);
            paint.setTypeface(Typeface.DEFAULT);
        }
    }

    public void onSelected(int i11, int i12) {
        TextPaint paint;
        AppCompatTextView appCompatTextView = this.f54780a;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(this.f54781b);
        }
        AppCompatTextView appCompatTextView2 = this.f54780a;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setTextSize(16.0f);
        }
        AppCompatTextView appCompatTextView3 = this.f54780a;
        if (!(appCompatTextView3 == null || (paint = appCompatTextView3.getPaint()) == null)) {
            paint.setFakeBoldText(true);
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            paint.setTypeface(a.a(context));
        }
        AppCompatTextView appCompatTextView4 = this.f54780a;
        if (appCompatTextView4 != null) {
            appCompatTextView4.setPadding(getMLeftPadding() - 2, 0, getMRightPadding() - 2, 0);
        }
    }

    public final void setTextColor(int i11) {
        AppCompatTextView appCompatTextView = this.f54780a;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(i11);
        }
    }

    public final void showData(HomeTabItem homeTabItem) {
        NameImage nameImage;
        String url;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("CustomTabAdView --> showData() --> homeTabItem = ");
        sb2.append(homeTabItem);
        sb2.append(" ");
        AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
        d(homeTabItem, appCompatImageView);
        if (homeTabItem != null && (nameImage = homeTabItem.getNameImage()) != null && (url = nameImage.getUrl()) != null) {
            f.a aVar = f.f61182a;
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            aVar.m(context).g(url).i(R$color.transparent).b(new c(this, appCompatImageView, homeTabItem)).d(appCompatImageView);
        }
    }
}
