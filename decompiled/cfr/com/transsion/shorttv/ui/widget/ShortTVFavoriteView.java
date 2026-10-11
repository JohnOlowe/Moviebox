/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.base.widget.NpaLinearLayoutManager;
import com.transsion.shorttv.bean.Pager;
import com.transsion.shorttv.bean.ShortTVRespData;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.activity.ShortTvListActivity;
import com.transsion.shorttv.ui.activity.ShortTvListActivity$a;
import com.transsion.shorttv.ui.adapter.ShortTVHeaderViewAdapter;
import com.transsion.shorttv.ui.widget.ShortTVFavoriteView$a;
import com.transsion.shorttv.ui.widget.ShortTVFavoriteView$b;
import com.transsion.shorttv.ui.widget.ShortTVFavoriteView$c;
import com.transsion.shorttv.ui.widget.ShortTVFavoriteView$d;
import com.transsion.shorttv.ui.widget.ShortTVFavoriteView$special$$inlined$viewModels$default$1;
import com.transsion.shorttv.ui.widget.ShortTVFavoriteView$special$$inlined$viewModels$default$2;
import com.transsion.shorttv.ui.widget.ShortTVFavoriteView$special$$inlined$viewModels$default$3;
import com.transsion.shorttv.ui.widget.g;
import com.transsion.shorttv.ui.widget.h;
import com.transsion.shorttv.ui.widget.i;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a$a;
import ms.i0;
import ns.a;
import p6.d;
import xr.b;

public final class ShortTVFavoriteView
extends LinearLayout {
    public static final ShortTVFavoriteView$a Companion;
    public static final String TYPE_COLLECTION = "collection";
    private final Fragment a;
    private final String b;
    private final ss.a c;
    private final boolean d;
    private final int e;
    private final i0 f;
    private final Lazy g;
    private ShortTVHeaderViewAdapter h;
    private b i;
    private String j;

    static {
        ShortTVFavoriteView$a shortTVFavoriteView$a;
        Companion = shortTVFavoriteView$a = new ShortTVFavoriteView$a(null);
    }

    public ShortTVFavoriteView(Fragment fragment, String string2, ss.a a9, Context context) {
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(string2, "type");
        Intrinsics.h(a9, "recReport");
        Intrinsics.h(context, "context");
        this(fragment, string2, a9, context, null);
    }

    public ShortTVFavoriteView(Fragment fragment, String string2, ss.a a9, Context context, AttributeSet attributeSet) {
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(string2, "type");
        Intrinsics.h(a9, "recReport");
        Intrinsics.h(context, "context");
        this(fragment, string2, a9, context, attributeSet, 0);
    }

    public ShortTVFavoriteView(Fragment object, String object2, ss.a a9, Context context, AttributeSet object3, int n8) {
        Intrinsics.h(object, "fragment");
        Intrinsics.h(object2, "type");
        Intrinsics.h(a9, "recReport");
        Object object4 = "context";
        Intrinsics.h(context, (String)object4);
        super(context, (AttributeSet)object3, n8);
        this.a = object;
        this.b = object2;
        this.c = a9;
        object2 = Locale.getDefault();
        int n9 = TextUtils.getLayoutDirectionFromLocale((Locale)object2);
        int n10 = 1;
        if (n9 == n10) {
            n9 = n10;
        } else {
            n9 = 0;
            object2 = null;
        }
        this.d = n9;
        this.e = n9 = a0.a(8.0f);
        object2 = new ShortTVFavoriteView$special$$inlined$viewModels$default$1((Fragment)object);
        object3 = Reflection.b(ShortTvViewModel.class);
        ShortTVFavoriteView$special$$inlined$viewModels$default$2 shortTVFavoriteView$special$$inlined$viewModels$default$2 = new ShortTVFavoriteView$special$$inlined$viewModels$default$2((Function0)object2);
        object4 = new ShortTVFavoriteView$special$$inlined$viewModels$default$3((Function0)object2, (Fragment)object);
        this.g = object = FragmentViewModelLazyKt.a((Fragment)object, (KClass)object3, shortTVFavoriteView$special$$inlined$viewModels$default$2, (Function0)object4);
        this.j = "0";
        int n11 = R$layout.short_tv_layout_favorite;
        View.inflate(context, n11, this);
        object = i0.a(this);
        Intrinsics.g(object, "bind(...)");
        this.f = object;
        this.setOrientation(n10);
        this.d();
        this.g();
    }

    public static /* synthetic */ void a(ShortTVFavoriteView shortTVFavoriteView, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTVFavoriteView.e(shortTVFavoriteView, baseQuickAdapter, view, n8);
    }

    public static final /* synthetic */ int access$getDp8$p(ShortTVFavoriteView shortTVFavoriteView) {
        return shortTVFavoriteView.e;
    }

    public static final /* synthetic */ ShortTVHeaderViewAdapter access$getHeaderAdapter$p(ShortTVFavoriteView shortTVFavoriteView) {
        return shortTVFavoriteView.h;
    }

    public static final /* synthetic */ String access$getItemOptType(ShortTVFavoriteView shortTVFavoriteView) {
        return shortTVFavoriteView.getItemOptType();
    }

    public static final /* synthetic */ ss.a access$getRecReport$p(ShortTVFavoriteView shortTVFavoriteView) {
        return shortTVFavoriteView.c;
    }

    public static final /* synthetic */ boolean access$isRTL$p(ShortTVFavoriteView shortTVFavoriteView) {
        return shortTVFavoriteView.d;
    }

    public static /* synthetic */ void b(ShortTVFavoriteView shortTVFavoriteView, View view) {
        ShortTVFavoriteView.f(shortTVFavoriteView, view);
    }

    public static /* synthetic */ Unit c(ShortTVFavoriteView shortTVFavoriteView, ShortTVRespData shortTVRespData) {
        return ShortTVFavoriteView.h(shortTVFavoriteView, shortTVRespData);
    }

    private final void d() {
        b b9;
        Object object = new ShortTVFavoriteView$b(this);
        Object object2 = b9;
        this.i = b9 = new b(0.6f, (xr.a)object, false, 4, null);
        object2 = new ShortTVHeaderViewAdapter(null, 1, null);
        Object object3 = new h(this);
        ((BaseQuickAdapter)object2).w1((d)object3);
        this.h = object2;
        object2 = this.f.b;
        object = ((View)object2).getContext();
        object3 = new NpaLinearLayoutManager((Context)object, 0, false);
        ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object3);
        object3 = new ShortTVFavoriteView$c(this);
        ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object3);
        object3 = this.h;
        ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object3);
        object3 = this.i;
        Intrinsics.e(object3);
        ((RecyclerView)object2).addOnScrollListener((RecyclerView$r)object3);
        object2 = this.f.e;
        object3 = new i(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
    }

    private static final void e(ShortTVFavoriteView shortTVFavoriteView, BaseQuickAdapter object, View object2, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "<unused var>";
        Intrinsics.h(object2, string2);
        object = ((BaseQuickAdapter)object).getItem(n8);
        boolean bl = object instanceof Subject;
        if (bl) {
            object2 = shortTVFavoriteView.c;
            object = (Subject)object;
            string2 = shortTVFavoriteView.getItemOptType();
            String string3 = "minitv_explore";
            ((ss.a)object2).c(string3, (Subject)object, n8, string2);
            shortTVFavoriteView.i((Subject)object);
        }
    }

    private static final void f(ShortTVFavoriteView object, View object2) {
        object2 = ((ShortTVFavoriteView)object).h;
        object2 = object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (object2 = (Subject)CollectionsKt.k0((List)object2)) != null ? ((Subject)object2).getOps() : null;
        a$a a$a = lg.a.a;
        int n8 = 2;
        a$a.g(a$a, "Click view all", false, n8, null);
        object2 = TheRouter.c(ls.a.a.c()).K("ops", (String)object2);
        object = ((View)object).getContext();
        Navigator.x((Navigator)object2, (Context)object, null, n8, null);
    }

    private final void g() {
        Object object = this.b;
        Object object2 = TYPE_COLLECTION;
        boolean bl = Intrinsics.c(object, object2);
        if (bl) {
            object = this.f.d;
            Intrinsics.g(object, "tvTitleTrending");
            int n8 = 8;
            ((View)object).setVisibility(n8);
            object = this.f.c;
            object2 = this.getContext();
            if (object2 != null) {
                int n9 = R$string.short_tv_my_list;
                object2 = ((Context)object2).getString(n9);
            } else {
                n8 = 0;
                object2 = null;
            }
            ((TextView)object).setText((CharSequence)object2);
            object = this.getViewModel().c0();
            object2 = this.a;
            g g9 = new g(this);
            ShortTVFavoriteView$d shortTVFavoriteView$d = new ShortTVFavoriteView$d(g9);
            ((LiveData)object).j((u)object2, shortTVFavoriteView$d);
        }
    }

    private final String getItemOptType() {
        String string2 = this.b;
        String string3 = TYPE_COLLECTION;
        boolean bl = Intrinsics.c(string2, string3);
        if (!bl) {
            string3 = "continue_watching";
        }
        return string3;
    }

    private final ShortTvViewModel getViewModel() {
        return (ShortTvViewModel)this.g.getValue();
    }

    private static final Unit h(ShortTVFavoriteView shortTVFavoriteView, ShortTVRespData object) {
        if (object == null) {
            return Unit.a;
        }
        Object object2 = ((ShortTVRespData)object).getPager();
        if (object2 == null || (object2 = ((Pager)object2).getNextPage()) == null) {
            object2 = "0";
        }
        shortTVFavoriteView.j = object2;
        object = ((ShortTVRespData)object).getItems();
        shortTVFavoriteView.j((List)object);
        return Unit.a;
    }

    private final void i(Subject subject) {
        Context context = this.getContext();
        if (context != null) {
            Object object;
            Object object2 = this.getItemOptType();
            boolean bl = Intrinsics.c(object2, object = TYPE_COLLECTION);
            if (bl) {
                object = ns.a.a;
                Context context2 = context;
                context2 = (FragmentActivity)context;
                String string2 = subject.getOps();
                int n8 = 192;
                String string3 = "minitv_explore";
                String string4 = "download_subject";
                Object var11_13 = null;
                ns.a.b((a)object, (FragmentActivity)context2, string3, string2, string4, false, subject, null, null, n8, null);
            } else {
                object = subject.getSubjectId();
                if (object != null) {
                    object2 = ShortTvListActivity.o;
                    String string5 = subject.getOps();
                    int n9 = 28;
                    Object var6_7 = null;
                    long l8 = 0L;
                    Object var10_12 = null;
                    ShortTvListActivity$a.b((ShortTvListActivity$a)object2, context, (String)object, null, l8, false, string5, n9, null);
                }
            }
        }
    }

    private final void j(List collection) {
        boolean bl;
        Object object;
        Object object2 = lg.a.a;
        String string2 = this.b;
        if (collection != null) {
            int n8 = collection.size();
            object = n8;
        } else {
            boolean bl2 = false;
            object = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "updateList, type:";
        stringBuilder.append(string3);
        stringBuilder.append(string2);
        stringBuilder.append("\uff0csize:");
        stringBuilder.append(object);
        object = stringBuilder.toString();
        int n9 = 4;
        string2 = "ShortTVCollectionView";
        stringBuilder = null;
        a$a.f((a$a)object2, string2, (String)object, false, n9, null);
        collection = collection;
        if (collection != null && !(bl = collection.isEmpty()) && (object2 = this.h) != null) {
            ((BaseQuickAdapter)object2).n1(collection);
        }
    }

    public final void clearExposureCache() {
        b b9 = this.i;
        if (b9 != null) {
            b9.e();
        }
    }
}

