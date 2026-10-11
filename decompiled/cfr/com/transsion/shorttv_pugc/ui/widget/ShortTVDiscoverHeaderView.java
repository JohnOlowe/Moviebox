/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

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
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.base.widget.NpaLinearLayoutManager;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.bean.PlayListItem;
import com.transsion.shorttv_pugc.bean.Subject;
import com.transsion.shorttv_pugc.ui.activity.ShortTvListActivity;
import com.transsion.shorttv_pugc.ui.activity.ShortTvListActivity$a;
import com.transsion.shorttv_pugc.ui.adapter.ShortTVHeaderViewAdapter;
import com.transsion.shorttv_pugc.ui.widget.ShortTVDiscoverHeaderView$a;
import com.transsion.shorttv_pugc.ui.widget.ShortTVDiscoverHeaderView$b;
import com.transsion.shorttv_pugc.ui.widget.b;
import com.transsion.shorttv_pugc.ui.widget.c;
import java.util.Collection;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import ms.f;
import p6.d;
import qt.a;

public final class ShortTVDiscoverHeaderView
extends LinearLayout {
    private final String a;
    private final OperateItem b;
    private final int c;
    private final boolean d;
    private final boolean e;
    private final int f;
    private final f g;
    private ShortTVHeaderViewAdapter h;
    private bt.b i;
    private final ut.b j;

    public ShortTVDiscoverHeaderView(String string2, OperateItem operateItem, int n8, boolean bl, Context context) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(operateItem, "item");
        Intrinsics.h(context, "context");
        this(string2, operateItem, n8, bl, context, null);
    }

    public ShortTVDiscoverHeaderView(String string2, OperateItem operateItem, int n8, boolean bl, Context context, AttributeSet attributeSet) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(operateItem, "item");
        Intrinsics.h(context, "context");
        this(string2, operateItem, n8, bl, context, attributeSet, 0);
    }

    public ShortTVDiscoverHeaderView(String object, OperateItem operateItem, int n8, boolean bl, Context context, AttributeSet attributeSet, int n9) {
        Intrinsics.h(object, "pageName");
        Intrinsics.h(operateItem, "item");
        String string2 = "context";
        Intrinsics.h(context, string2);
        super(context, attributeSet, n9);
        this.a = object;
        this.b = operateItem;
        this.c = n8;
        this.d = bl;
        object = Locale.getDefault();
        int n10 = TextUtils.getLayoutDirectionFromLocale((Locale)object);
        int n11 = 1;
        if (n10 == n11) {
            n10 = n11;
        } else {
            n10 = 0;
            object = null;
        }
        this.e = n10;
        this.f = n10 = a0.a(8.0f);
        this.j = object = new ut.b();
        n10 = R$layout.pugc_short_tv_layout_discover_header;
        View.inflate(context, n10, this);
        object = ms.f.a(this);
        Intrinsics.g(object, "bind(...)");
        this.g = object;
        this.setOrientation(n11);
        this.c();
        this.f();
    }

    public static /* synthetic */ void a(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView, View view) {
        ShortTVDiscoverHeaderView.d(shortTVDiscoverHeaderView, view);
    }

    public static final /* synthetic */ int access$getDp8$p(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView) {
        return shortTVDiscoverHeaderView.f;
    }

    public static final /* synthetic */ ShortTVHeaderViewAdapter access$getHeaderAdapter$p(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView) {
        return shortTVDiscoverHeaderView.h;
    }

    public static final /* synthetic */ String access$getItemOptType(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView) {
        return shortTVDiscoverHeaderView.getItemOptType();
    }

    public static final /* synthetic */ ut.b access$getRecReport$p(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView) {
        return shortTVDiscoverHeaderView.j;
    }

    public static final /* synthetic */ boolean access$isRTL$p(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView) {
        return shortTVDiscoverHeaderView.e;
    }

    public static /* synthetic */ void b(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTVDiscoverHeaderView.e(shortTVDiscoverHeaderView, baseQuickAdapter, view, n8);
    }

    private final void c() {
        bt.b b9;
        Object object = new ShortTVDiscoverHeaderView$a(this);
        Object object2 = b9;
        this.i = b9 = new bt.b(0.6f, (bt.a)object, false, 4, null);
        object2 = this.g.d;
        Object object3 = new b(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object3 = this.i;
        object2 = new ShortTVHeaderViewAdapter((bt.b)object3);
        object3 = new c(this);
        ((BaseQuickAdapter)object2).w1((d)object3);
        this.h = object2;
        object2 = this.g.b;
        object = ((View)object2).getContext();
        object3 = new NpaLinearLayoutManager((Context)object, 0, false);
        ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object3);
        object3 = new ShortTVDiscoverHeaderView$b(this);
        ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object3);
        object3 = this.h;
        ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object3);
        object3 = this.i;
        Intrinsics.e(object3);
        ((RecyclerView)object2).addOnScrollListener((RecyclerView$r)object3);
    }

    private static final void d(ShortTVDiscoverHeaderView object, View object2) {
        object2 = lg.a.a;
        String string2 = "Click view all";
        int n8 = 2;
        a$a.g((a$a)object2, string2, false, n8, null);
        object2 = ((ShortTVDiscoverHeaderView)object).b.getDeepLink();
        if (object2 == null) {
            object = ((ShortTVDiscoverHeaderView)object).b.getPlayListData();
            object2 = object != null ? ((PlayListItem)object).getDeepLink() : null;
        }
        if (object2 != null) {
            int n9 = 1;
            ht.b.d((String)object2, null, n9, null);
        }
    }

    private static final void e(ShortTVDiscoverHeaderView shortTVDiscoverHeaderView, BaseQuickAdapter object, View object2, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "<unused var>";
        Intrinsics.h(object2, string2);
        object = ((BaseQuickAdapter)object).getItem(n8);
        boolean bl = object instanceof Subject;
        if (bl) {
            object2 = shortTVDiscoverHeaderView.j;
            object = (Subject)object;
            string2 = shortTVDiscoverHeaderView.getItemOptType();
            String string3 = "minitv_explore";
            ((ut.b)object2).b(string3, (Subject)object, n8, string2);
            shortTVDiscoverHeaderView.g((Subject)object);
        }
    }

    private final void f() {
        Object object = this.g.c;
        String string2 = this.b.getTitle();
        ((TextView)object).setText(string2);
        object = this.b;
        this.updateData((OperateItem)object);
    }

    private final void g(Subject subject) {
        Context context = this.getContext();
        if (context != null) {
            boolean bl;
            String string2;
            Object object = this.getItemOptType();
            boolean bl2 = Intrinsics.c(object, string2 = "new_release");
            if (!bl2 && !(bl = Intrinsics.c(object, string2 = "playlist"))) {
                string2 = subject.getSubjectId();
                if (string2 != null) {
                    object = ShortTvListActivity.p;
                    int n8 = 28;
                    long l8 = 0L;
                    ShortTvListActivity$a.b((ShortTvListActivity$a)object, context, string2, null, l8, false, n8, null);
                }
            } else {
                a a9 = qt.a.a;
                Context context2 = context;
                context2 = (FragmentActivity)context;
                String string3 = subject.getOps();
                int n9 = 192;
                String string4 = "minitv_explore";
                String string5 = "download_subject";
                qt.a.b(a9, (FragmentActivity)context2, string4, string3, string5, false, subject, null, null, n9, null);
            }
        }
    }

    private final String getItemOptType() {
        return "playlist";
    }

    public final void clearExposureCache() {
        bt.b b9 = this.i;
        if (b9 != null) {
            b9.e();
        }
    }

    public final void updateData(OperateItem object) {
        ShortTVHeaderViewAdapter shortTVHeaderViewAdapter;
        Intrinsics.h(object, "item");
        Object object2 = ((OperateItem)object).getSubjects();
        if (object2 != null && (shortTVHeaderViewAdapter = this.h) != null) {
            object2 = (Collection)object2;
            shortTVHeaderViewAdapter.n1((Collection)object2);
        }
        object2 = this.g.c;
        object = ((OperateItem)object).getTitle();
        ((TextView)object2).setText((CharSequence)object);
    }
}

