/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.base.widget.TnTextView;
import com.transsion.shorttv_pugc.ui.widget.ShortTvCategoryView$a;
import com.transsion.shorttv_pugc.ui.widget.h;
import com.transsion.shorttv_pugc.ui.widget.i;
import com.transsion.shorttv_pugc.ui.widget.j;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import ms.g0;

public final class ShortTvCategoryView
extends LinearLayoutCompat {
    public static final ShortTvCategoryView$a Companion;
    private final g0 a;

    static {
        ShortTvCategoryView$a shortTvCategoryView$a;
        Companion = shortTvCategoryView$a = new ShortTvCategoryView$a(null);
    }

    public ShortTvCategoryView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public ShortTvCategoryView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public ShortTvCategoryView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        int n9 = R$layout.pugc_short_tv_layout_category;
        View.inflate((Context)object, n9, this);
        object = g0.a(this);
        Intrinsics.g(object, "bind(...)");
        this.a = object;
        this.g();
    }

    public static /* synthetic */ void d(ShortTvCategoryView shortTvCategoryView, View view) {
        ShortTvCategoryView.h(shortTvCategoryView, view);
    }

    public static /* synthetic */ void e(ShortTvCategoryView shortTvCategoryView, View view) {
        ShortTvCategoryView.i(shortTvCategoryView, view);
    }

    public static /* synthetic */ void f(ShortTvCategoryView shortTvCategoryView, View view) {
        ShortTvCategoryView.j(shortTvCategoryView, view);
    }

    private final void g() {
        TnTextView tnTextView = this.a.d;
        View.OnClickListener onClickListener = new h(this);
        tnTextView.setOnClickListener(onClickListener);
        tnTextView = this.a.c;
        onClickListener = new i(this);
        tnTextView.setOnClickListener(onClickListener);
        tnTextView = this.a.b;
        onClickListener = new j(this);
        tnTextView.setOnClickListener(onClickListener);
    }

    private static final void h(ShortTvCategoryView object, View object2) {
        a$a.f(lg.a.a, "ShortTVDiscoverCategoryView", "click Latest", false, 4, null);
        object2 = TheRouter.c("/home/playlist").K("label", "fresh-releases-list").K("category", "TVSHOW").K("recType", "OPT").K("topIds", null);
        object = ((View)object).getContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }

    private static final void i(ShortTvCategoryView object, View object2) {
        a$a.f(lg.a.a, "ShortTVDiscoverCategoryView", "click Hottest", false, 4, null);
        object2 = TheRouter.c("/home/playlist").K("label", "must-watch-list").K("category", "TVSHOW").K("recType", "OPT").K("topIds", null);
        object = ((View)object).getContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }

    private static final void j(ShortTvCategoryView object, View object2) {
        a$a.f(lg.a.a, "ShortTVDiscoverCategoryView", "click All", false, 4, null);
        object2 = TheRouter.c("/home/movieFilter").F("tabId", 7).K("tabCode", "ShortTV").z("showViewPager", false);
        object = ((View)object).getContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }
}

