package com.transsion.postdetail.shorttv.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import bg.c;
import com.blankj.utilcode.util.a0;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.core.utils.e;
import com.transsion.moviedetailapi.bean.PlayListDeepLink;
import com.transsion.postdetail.R$layout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import so.h0;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0001\u0010B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/transsion/postdetail/shorttv/widget/ShortTvCategoryView;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "g", "()V", "Lso/h0;", "a", "Lso/h0;", "viewBinding", "Companion", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvCategoryView extends LinearLayoutCompat {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final h0 f58169a;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvCategoryView f58170a;

        b(ShortTvCategoryView shortTvCategoryView) {
            this.f58170a = shortTvCategoryView;
        }

        public void onGlobalLayout() {
            this.f58170a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            int max = Math.max(this.f58170a.f58169a.f63379b.getWidth(), a0.a(48.0f));
            a.C0299a aVar = lg.a.f27369a;
            int width = this.f58170a.f58169a.f63379b.getWidth();
            a.C0299a.f(aVar, "ShortTVDiscoverCategoryView", "渲染结束获取的宽度为 " + max + ", 原始宽度为 " + width, false, 4, (Object) null);
            int f11 = (((e.f() - a0.a(32.0f)) - max) - a0.a(16.0f)) / 2;
            a.C0299a.f(aVar, "ShortTVDiscoverCategoryView", "计算得出, ivAll.width = " + max + ", viewWidth = " + f11, false, 4, (Object) null);
            AppCompatTextView appCompatTextView = this.f58170a.f58169a.f63381d;
            ViewGroup.LayoutParams layoutParams = appCompatTextView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = f11;
            }
            appCompatTextView.setLayoutParams(layoutParams);
            AppCompatTextView appCompatTextView2 = this.f58170a.f58169a.f63380c;
            ViewGroup.LayoutParams layoutParams2 = appCompatTextView2.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = f11;
            }
            appCompatTextView2.setLayoutParams(layoutParams2);
            AppCompatTextView appCompatTextView3 = this.f58170a.f58169a.f63379b;
            ViewGroup.LayoutParams layoutParams3 = appCompatTextView3.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.width = max;
            }
            appCompatTextView3.setLayoutParams(layoutParams3);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTvCategoryView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        View.inflate(context, R$layout.layout_short_tv_category, this);
        h0 a11 = h0.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f58169a = a11;
        g();
    }

    private final void g() {
        getViewTreeObserver().addOnGlobalLayoutListener(new b(this));
        this.f58169a.f63381d.setOnClickListener(new k(this));
        this.f58169a.f63380c.setOnClickListener(new l(this));
        this.f58169a.f63379b.setOnClickListener(new m(this));
    }

    /* access modifiers changed from: private */
    public static final void h(ShortTvCategoryView shortTvCategoryView, View view) {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "ShortTVDiscoverCategoryView", "click Latest", false, 4, (Object) null);
        PlayListDeepLink a11 = PlayListDeepLink.Companion.a("oneroom://com.community.oneroom?type=/home/playlist&category=TVSHOW&recType=OPT&label=fresh-releases-list");
        if (a11 != null) {
            Navigator.x(TheRouter.c("/home/playlist").K("label", a11.getLabel()).K("category", a11.getCategory()).K("recType", a11.getRecType()).K("topIds", (String) null), shortTvCategoryView.getContext(), (c) null, 2, (Object) null);
        } else {
            a.C0299a.m(aVar, "Invalid deeplink for oneroom://com.community.oneroom?type=/home/playlist&category=TVSHOW&recType=OPT&label=fresh-releases-list", false, 2, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void i(ShortTvCategoryView shortTvCategoryView, View view) {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "ShortTVDiscoverCategoryView", "click Hottest", false, 4, (Object) null);
        PlayListDeepLink a11 = PlayListDeepLink.Companion.a("oneroom://com.community.oneroom?type=/home/playlist&category=TVSHOW&recType=OPT&label=must-watch-list");
        if (a11 != null) {
            Navigator.x(TheRouter.c("/home/playlist").K("label", a11.getLabel()).K("category", a11.getCategory()).K("recType", a11.getRecType()).K("topIds", (String) null), shortTvCategoryView.getContext(), (c) null, 2, (Object) null);
        } else {
            a.C0299a.m(aVar, "Invalid deeplink for oneroom://com.community.oneroom?type=/home/playlist&category=TVSHOW&recType=OPT&label=must-watch-list", false, 2, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void j(ShortTvCategoryView shortTvCategoryView, View view) {
        a.C0299a.f(lg.a.f27369a, "ShortTVDiscoverCategoryView", "click All", false, 4, (Object) null);
        Navigator.x(TheRouter.c("/home/movieFilter").F("tabId", 7).K("tabCode", "ShortTV").z("showViewPager", false), shortTvCategoryView.getContext(), (c) null, 2, (Object) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTvCategoryView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTvCategoryView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }
}
