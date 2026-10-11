/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.moviedetailapi.bean.PlayListDeepLink;
import com.transsion.moviedetailapi.bean.PlayListDeepLink$a;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.shorttv.widget.ShortTvCategoryView$a;
import com.transsion.postdetail.shorttv.widget.ShortTvCategoryView$b;
import com.transsion.postdetail.shorttv.widget.k;
import com.transsion.postdetail.shorttv.widget.l;
import com.transsion.postdetail.shorttv.widget.m;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import so.h0;

public final class ShortTvCategoryView
extends LinearLayoutCompat {
    public static final ShortTvCategoryView$a Companion;
    private final h0 a;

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
        int n9 = R$layout.layout_short_tv_category;
        View.inflate((Context)object, n9, this);
        object = h0.a(this);
        Intrinsics.g(object, "bind(...)");
        this.a = object;
        this.g();
    }

    public static final /* synthetic */ h0 access$getViewBinding$p(ShortTvCategoryView shortTvCategoryView) {
        return shortTvCategoryView.a;
    }

    public static /* synthetic */ void d(ShortTvCategoryView shortTvCategoryView, View view) {
        ShortTvCategoryView.i(shortTvCategoryView, view);
    }

    public static /* synthetic */ void e(ShortTvCategoryView shortTvCategoryView, View view) {
        ShortTvCategoryView.h(shortTvCategoryView, view);
    }

    public static /* synthetic */ void f(ShortTvCategoryView shortTvCategoryView, View view) {
        ShortTvCategoryView.j(shortTvCategoryView, view);
    }

    private final void g() {
        Object object = this.getViewTreeObserver();
        Object object2 = new ShortTvCategoryView$b(this);
        ((ViewTreeObserver)object).addOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener)object2);
        object = this.a.d;
        object2 = new k(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.a.c;
        object2 = new l(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.a.b;
        object2 = new m(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    private static final void h(ShortTvCategoryView object, View object2) {
        object2 = lg.a.a;
        int n8 = 4;
        String string2 = null;
        Object object3 = object2;
        a$a.f((a$a)object2, "ShortTVDiscoverCategoryView", "click Latest", false, n8, null);
        object3 = PlayListDeepLink.Companion;
        String string3 = "oneroom://com.community.oneroom?type=/home/playlist&category=TVSHOW&recType=OPT&label=fresh-releases-list";
        object3 = ((PlayListDeepLink$a)object3).a(string3);
        int n9 = 2;
        if (object3 != null) {
            object2 = TheRouter.c("/home/playlist");
            String string4 = ((PlayListDeepLink)object3).getLabel();
            object2 = ((Navigator)object2).K("label", string4);
            string4 = ((PlayListDeepLink)object3).getCategory();
            object2 = ((Navigator)object2).K("category", string4);
            string2 = "recType";
            object3 = ((PlayListDeepLink)object3).getRecType();
            object2 = ((Navigator)object2).K(string2, (String)object3);
            object3 = "topIds";
            object2 = ((Navigator)object2).K((String)object3, null);
            object = ((View)object).getContext();
            Navigator.x((Navigator)object2, (Context)object, null, n9, null);
        } else {
            object = "Invalid deeplink for oneroom://com.community.oneroom?type=/home/playlist&category=TVSHOW&recType=OPT&label=fresh-releases-list";
            object3 = null;
            a$a.m((a$a)object2, (String)object, false, n9, null);
        }
    }

    private static final void i(ShortTvCategoryView object, View object2) {
        object2 = lg.a.a;
        int n8 = 4;
        String string2 = null;
        Object object3 = object2;
        a$a.f((a$a)object2, "ShortTVDiscoverCategoryView", "click Hottest", false, n8, null);
        object3 = PlayListDeepLink.Companion;
        String string3 = "oneroom://com.community.oneroom?type=/home/playlist&category=TVSHOW&recType=OPT&label=must-watch-list";
        object3 = ((PlayListDeepLink$a)object3).a(string3);
        int n9 = 2;
        if (object3 != null) {
            object2 = TheRouter.c("/home/playlist");
            String string4 = ((PlayListDeepLink)object3).getLabel();
            object2 = ((Navigator)object2).K("label", string4);
            string4 = ((PlayListDeepLink)object3).getCategory();
            object2 = ((Navigator)object2).K("category", string4);
            string2 = "recType";
            object3 = ((PlayListDeepLink)object3).getRecType();
            object2 = ((Navigator)object2).K(string2, (String)object3);
            object3 = "topIds";
            object2 = ((Navigator)object2).K((String)object3, null);
            object = ((View)object).getContext();
            Navigator.x((Navigator)object2, (Context)object, null, n9, null);
        } else {
            object = "Invalid deeplink for oneroom://com.community.oneroom?type=/home/playlist&category=TVSHOW&recType=OPT&label=must-watch-list";
            object3 = null;
            a$a.m((a$a)object2, (String)object, false, n9, null);
        }
    }

    private static final void j(ShortTvCategoryView object, View object2) {
        a$a.f(lg.a.a, "ShortTVDiscoverCategoryView", "click All", false, 4, null);
        object2 = TheRouter.c("/home/movieFilter").F("tabId", 7).K("tabCode", "ShortTV").z("showViewPager", false);
        object = ((View)object).getContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }
}

