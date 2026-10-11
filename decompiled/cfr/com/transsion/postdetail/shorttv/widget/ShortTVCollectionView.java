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
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.ShortTVRespData;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.shorttv.adapter.ShortTVHeaderViewAdapter;
import com.transsion.postdetail.shorttv.j;
import com.transsion.postdetail.shorttv.viewmodel.ShortTVContentViewModel;
import com.transsion.postdetail.shorttv.widget.ShortTVCollectionView$a;
import com.transsion.postdetail.shorttv.widget.ShortTVCollectionView$b;
import com.transsion.postdetail.shorttv.widget.ShortTVCollectionView$c;
import com.transsion.postdetail.shorttv.widget.ShortTVCollectionView$d;
import com.transsion.postdetail.shorttv.widget.ShortTVCollectionView$special$$inlined$viewModels$default$1;
import com.transsion.postdetail.shorttv.widget.ShortTVCollectionView$special$$inlined$viewModels$default$2;
import com.transsion.postdetail.shorttv.widget.ShortTVCollectionView$special$$inlined$viewModels$default$3;
import com.transsion.postdetail.shorttv.widget.a;
import com.transsion.postdetail.shorttv.widget.b;
import com.transsion.postdetail.shorttv.widget.c;
import com.transsion.postdetail.shorttv.widget.d;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import com.transsnet.loginapi.ILoginApi;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a$a;
import so.i0;

public final class ShortTVCollectionView
extends LinearLayout {
    public static final ShortTVCollectionView$a Companion;
    public static final String TYPE_COLLECTION = "collection";
    private final Fragment a;
    private final String b;
    private final j c;
    private final boolean d;
    private final int e;
    private final i0 f;
    private final Lazy g;
    private ShortTVHeaderViewAdapter h;
    private sj.b i;
    private String j;
    private final Lazy k;

    static {
        ShortTVCollectionView$a shortTVCollectionView$a;
        Companion = shortTVCollectionView$a = new ShortTVCollectionView$a(null);
    }

    public ShortTVCollectionView(Fragment fragment, String string2, j j8, Context context) {
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(string2, "type");
        Intrinsics.h(j8, "recReport");
        Intrinsics.h(context, "context");
        this(fragment, string2, j8, context, null);
    }

    public ShortTVCollectionView(Fragment fragment, String string2, j j8, Context context, AttributeSet attributeSet) {
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(string2, "type");
        Intrinsics.h(j8, "recReport");
        Intrinsics.h(context, "context");
        this(fragment, string2, j8, context, attributeSet, 0);
    }

    public ShortTVCollectionView(Fragment object, String object2, j j8, Context context, AttributeSet object3, int n8) {
        Intrinsics.h(object, "fragment");
        Intrinsics.h(object2, "type");
        Intrinsics.h(j8, "recReport");
        Object object4 = "context";
        Intrinsics.h(context, (String)object4);
        super(context, (AttributeSet)object3, n8);
        this.a = object;
        this.b = object2;
        this.c = j8;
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
        object2 = new ShortTVCollectionView$special$$inlined$viewModels$default$1((Fragment)object);
        object3 = Reflection.b(ShortTVContentViewModel.class);
        ShortTVCollectionView$special$$inlined$viewModels$default$2 shortTVCollectionView$special$$inlined$viewModels$default$2 = new ShortTVCollectionView$special$$inlined$viewModels$default$2((Function0)object2);
        object4 = new ShortTVCollectionView$special$$inlined$viewModels$default$3((Function0)object2, (Fragment)object);
        this.g = object = FragmentViewModelLazyKt.a((Fragment)object, (KClass)object3, shortTVCollectionView$special$$inlined$viewModels$default$2, (Function0)object4);
        this.j = "0";
        object = new a();
        this.k = object = LazyKt.b((Function0)object);
        int n11 = R$layout.layout_short_tv_collection;
        View.inflate(context, n11, this);
        object = i0.a(this);
        Intrinsics.g(object, "bind(...)");
        this.f = object;
        this.setOrientation(n10);
        this.e();
        this.h();
    }

    public static /* synthetic */ void a(ShortTVCollectionView shortTVCollectionView, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTVCollectionView.f(shortTVCollectionView, baseQuickAdapter, view, n8);
    }

    public static final /* synthetic */ int access$getDp8$p(ShortTVCollectionView shortTVCollectionView) {
        return shortTVCollectionView.e;
    }

    public static final /* synthetic */ ShortTVHeaderViewAdapter access$getHeaderAdapter$p(ShortTVCollectionView shortTVCollectionView) {
        return shortTVCollectionView.h;
    }

    public static final /* synthetic */ String access$getItemOptType(ShortTVCollectionView shortTVCollectionView) {
        return shortTVCollectionView.getItemOptType();
    }

    public static final /* synthetic */ j access$getRecReport$p(ShortTVCollectionView shortTVCollectionView) {
        return shortTVCollectionView.c;
    }

    public static final /* synthetic */ boolean access$isRTL$p(ShortTVCollectionView shortTVCollectionView) {
        return shortTVCollectionView.d;
    }

    public static /* synthetic */ void b(ShortTVCollectionView shortTVCollectionView, View view) {
        ShortTVCollectionView.g(shortTVCollectionView, view);
    }

    public static /* synthetic */ Unit c(ShortTVCollectionView shortTVCollectionView, ShortTVRespData shortTVRespData) {
        return ShortTVCollectionView.i(shortTVCollectionView, shortTVRespData);
    }

    public static /* synthetic */ ILoginApi d() {
        return ShortTVCollectionView.j();
    }

    private final void e() {
        sj.b b9;
        Object object = new ShortTVCollectionView$b(this);
        Object object2 = b9;
        this.i = b9 = new sj.b(0.6f, (sj.a)object, false, 4, null);
        object2 = new ShortTVHeaderViewAdapter(null, 1, null);
        Object object3 = new c(this);
        ((BaseQuickAdapter)object2).w1((p6.d)object3);
        this.h = object2;
        object2 = this.f.b;
        object = ((View)object2).getContext();
        object3 = new NpaLinearLayoutManager((Context)object, 0, false);
        ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object3);
        object3 = new ShortTVCollectionView$c(this);
        ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object3);
        object3 = this.h;
        ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object3);
        object3 = this.i;
        Intrinsics.e(object3);
        ((RecyclerView)object2).addOnScrollListener((RecyclerView$r)object3);
        object2 = this.f.e;
        object3 = new d(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
    }

    private static final void f(ShortTVCollectionView shortTVCollectionView, BaseQuickAdapter object, View object2, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "<unused var>";
        Intrinsics.h(object2, string2);
        object = ((BaseQuickAdapter)object).getItem(n8);
        boolean bl = object instanceof Subject;
        if (bl) {
            object2 = shortTVCollectionView.c;
            object = (Subject)object;
            string2 = shortTVCollectionView.getItemOptType();
            String string3 = "minitv_explore";
            ((j)object2).b(string3, (Subject)object, n8, string2);
            shortTVCollectionView.k((Subject)object);
        }
    }

    private static final void g(ShortTVCollectionView object, View object2) {
        object2 = lg.a.a;
        int n8 = 2;
        a$a.g((a$a)object2, "Click view all", false, n8, null);
        object2 = TheRouter.c("/shorts/favorite");
        object = ((View)object).getContext();
        Navigator.x((Navigator)object2, (Context)object, null, n8, null);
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

    private final ILoginApi getLoginApi() {
        return (ILoginApi)this.k.getValue();
    }

    private final ShortTVContentViewModel getViewModel() {
        return (ShortTVContentViewModel)this.g.getValue();
    }

    private final void h() {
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
            object = this.getViewModel().h();
            object2 = this.a;
            b b9 = new b(this);
            ShortTVCollectionView$d shortTVCollectionView$d = new ShortTVCollectionView$d(b9);
            ((LiveData)object).j((u)object2, shortTVCollectionView$d);
        }
    }

    private static final Unit i(ShortTVCollectionView shortTVCollectionView, ShortTVRespData object) {
        if (object == null) {
            return Unit.a;
        }
        Object object2 = ((ShortTVRespData)object).getPager();
        if (object2 == null || (object2 = ((Pager)object2).getNextPage()) == null) {
            object2 = "0";
        }
        shortTVCollectionView.j = object2;
        object = ((ShortTVRespData)object).getItems();
        shortTVCollectionView.l((List)object);
        return Unit.a;
    }

    private static final ILoginApi j() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private final void k(Subject subject) {
        Object object;
        Object object2;
        boolean bl;
        Context context = this.getContext();
        if (context != null && (bl = Intrinsics.c(object2 = this.getItemOptType(), object = TYPE_COLLECTION))) {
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

    private final void l(List collection) {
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
        sj.b b9 = this.i;
        if (b9 != null) {
            b9.f();
        }
    }
}

