/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.moviedetailapi.bean.PlayListDeepLink;
import com.transsion.moviedetailapi.bean.PlayListDeepLink$a;
import com.transsion.moviedetailapi.bean.PlayListItemBean;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.shorttv.adapter.ShortTVHeaderViewAdapter;
import com.transsion.postdetail.shorttv.j;
import com.transsion.postdetail.shorttv.widget.ShortTVDiscoverHeaderView$a;
import com.transsion.postdetail.shorttv.widget.ShortTVDiscoverHeaderView$b;
import com.transsion.postdetail.shorttv.widget.e;
import com.transsion.postdetail.shorttv.widget.f;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import p6.d;
import sj.a;
import sj.b;
import so.j0;

public final class ShortTVDiscoverHeaderView
extends LinearLayout {
    private final PlayListItemBean a;
    private final boolean b;
    private final int c;
    private final j0 d;
    private ShortTVHeaderViewAdapter e;
    private b f;
    private final j g;

    public ShortTVDiscoverHeaderView(PlayListItemBean playListItemBean, Context context) {
        Intrinsics.h(playListItemBean, "playListBean");
        Intrinsics.h(context, "context");
        this(playListItemBean, context, null);
    }

    public ShortTVDiscoverHeaderView(PlayListItemBean playListItemBean, Context context, AttributeSet attributeSet) {
        Intrinsics.h(playListItemBean, "playListBean");
        Intrinsics.h(context, "context");
        this(playListItemBean, context, attributeSet, 0);
    }

    public ShortTVDiscoverHeaderView(PlayListItemBean object, Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "playListBean");
        String string2 = "context";
        Intrinsics.h(context, string2);
        super(context, attributeSet, n8);
        this.a = object;
        object = Locale.getDefault();
        int n9 = TextUtils.getLayoutDirectionFromLocale((Locale)object);
        int n10 = 1;
        if (n9 == n10) {
            n9 = n10;
        } else {
            n9 = 0;
            object = null;
        }
        this.b = n9;
        this.c = n9 = a0.a(8.0f);
        this.g = object = new j();
        n9 = R$layout.layout_short_tv_discover_header;
        View.inflate(context, n9, this);
        object = j0.a(this);
        Intrinsics.g(object, "bind(...)");
        this.d = object;
        this.setOrientation(n10);
        this.c();
        this.f();
    }

    public static /* synthetic */ void a(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTVDiscoverHeaderView.e(shortTVDiscoverHeaderView, baseQuickAdapter, view, n8);
    }

    public static final /* synthetic */ int access$getDp8$p(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView) {
        return shortTVDiscoverHeaderView.c;
    }

    public static final /* synthetic */ ShortTVHeaderViewAdapter access$getHeaderAdapter$p(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView) {
        return shortTVDiscoverHeaderView.e;
    }

    public static final /* synthetic */ String access$getItemOptType(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView) {
        return shortTVDiscoverHeaderView.getItemOptType();
    }

    public static final /* synthetic */ j access$getRecReport$p(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView) {
        return shortTVDiscoverHeaderView.g;
    }

    public static final /* synthetic */ boolean access$isRTL$p(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView) {
        return shortTVDiscoverHeaderView.b;
    }

    public static /* synthetic */ void b(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView, View view) {
        ShortTVDiscoverHeaderView.d(shortTVDiscoverHeaderView, view);
    }

    private final void c() {
        b b9;
        Object object = new ShortTVDiscoverHeaderView$a(this);
        Object object2 = b9;
        this.f = b9 = new b(0.6f, (a)object, false, 4, null);
        object2 = this.d.e;
        Object object3 = new e(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object3 = this.f;
        object2 = new ShortTVHeaderViewAdapter((b)object3);
        object3 = new f(this);
        ((BaseQuickAdapter)object2).w1((d)object3);
        this.e = object2;
        object2 = this.d.b;
        object = ((View)object2).getContext();
        object3 = new NpaLinearLayoutManager((Context)object, 0, false);
        ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object3);
        object3 = new ShortTVDiscoverHeaderView$b(this);
        ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object3);
        object3 = this.e;
        ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object3);
        object3 = this.f;
        Intrinsics.e(object3);
        ((RecyclerView)object2).addOnScrollListener((RecyclerView$r)object3);
    }

    private static final void d(ShortTVDiscoverHeaderView object, View object2) {
        object2 = lg.a.a;
        String string2 = null;
        int n8 = 2;
        a$a.g((a$a)object2, "Click view all", false, n8, null);
        Object object3 = PlayListDeepLink.Companion;
        CharSequence charSequence = ((ShortTVDiscoverHeaderView)object).a.getDeepLink();
        object3 = ((PlayListDeepLink$a)object3).a((String)charSequence);
        if (object3 != null) {
            object2 = TheRouter.c("/home/playlist");
            charSequence = ((PlayListDeepLink)object3).getLabel();
            object2 = ((Navigator)object2).K("label", (String)charSequence);
            charSequence = ((PlayListDeepLink)object3).getCategory();
            object2 = ((Navigator)object2).K("category", (String)charSequence);
            string2 = "recType";
            object3 = ((PlayListDeepLink)object3).getRecType();
            object2 = ((Navigator)object2).K(string2, (String)object3);
            object3 = "topIds";
            object2 = ((Navigator)object2).K((String)object3, null);
            object = ((View)object).getContext();
            Navigator.x((Navigator)object2, (Context)object, null, n8, null);
        } else {
            object3 = ((ShortTVDiscoverHeaderView)object).a.getTitle();
            object = ((ShortTVDiscoverHeaderView)object).a.getDeepLink();
            charSequence = new StringBuilder();
            String string3 = "Invalid deeplink for ";
            ((StringBuilder)charSequence).append(string3);
            ((StringBuilder)charSequence).append((String)object3);
            object3 = ", ";
            ((StringBuilder)charSequence).append((String)object3);
            ((StringBuilder)charSequence).append((String)object);
            object = ((StringBuilder)charSequence).toString();
            a$a.m((a$a)object2, (String)object, false, n8, null);
        }
    }

    private static final void e(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView, BaseQuickAdapter object, View object2, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "<unused var>";
        Intrinsics.h(object2, string2);
        object = ((BaseQuickAdapter)object).getItem(n8);
        boolean bl = object instanceof Subject;
        if (bl) {
            object2 = shortTVDiscoverHeaderView.g;
            object = (Subject)object;
            string2 = shortTVDiscoverHeaderView.getItemOptType();
            String string3 = "minitv_explore";
            ((j)object2).b(string3, (Subject)object, n8, string2);
            shortTVDiscoverHeaderView.g((Subject)object);
        }
    }

    private final void f() {
        String string2;
        Object object = this.a;
        boolean bl = ((PlayListItemBean)object).isLastOne();
        if (bl) {
            object = this.d.d;
            Intrinsics.g(object, "tvTitleTrending");
            string2 = null;
            ((View)object).setVisibility(0);
        }
        object = this.d.c;
        string2 = this.a.getTitle();
        ((TextView)object).setText(string2);
        object = this.a.getSubjects();
        this.updateList((List)object);
    }

    private final void g(Subject subject) {
        boolean bl;
        Object object;
        Object object2;
        boolean bl2;
        Context context = this.getContext();
        if (context != null && ((bl2 = Intrinsics.c(object2 = this.getItemOptType(), object = "new_release")) || (bl = Intrinsics.c(object2, object = "playlist")))) {
            object2 = DownloadManagerApi.j;
            object = ((DownloadManagerApi$a)object2).a();
            Context context2 = context;
            context2 = (FragmentActivity)context;
            String string2 = subject.getOps();
            int n8 = 384;
            String string3 = "minitv_explore";
            String string4 = "";
            String string5 = "download_subject";
            DownloadManagerApi.e0((DownloadManagerApi)object, (FragmentActivity)context2, string3, string4, string2, string5, false, subject, null, null, n8, null);
        }
    }

    private final String getItemOptType() {
        String string2;
        String string3 = this.a.getId();
        boolean bl = Intrinsics.c(string3, string2 = "10000000000");
        string3 = bl ? "new_release" : "playlist";
        return string3;
    }

    public final void clearExposureCache() {
        b b9 = this.f;
        if (b9 != null) {
            b9.f();
        }
    }

    public final PlayListItemBean getPlayListBean() {
        return this.a;
    }

    public final void updateList(List collection) {
        ShortTVHeaderViewAdapter shortTVHeaderViewAdapter;
        boolean bl;
        if ((collection = (Collection)collection) != null && !(bl = collection.isEmpty()) && (shortTVHeaderViewAdapter = this.e) != null) {
            shortTVHeaderViewAdapter.n1(collection);
        }
    }
}

