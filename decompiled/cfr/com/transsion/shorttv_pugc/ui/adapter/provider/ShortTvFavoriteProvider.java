/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter.provider;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv_pugc.base.widget.NpaLinearLayoutManager;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.bean.Pager;
import com.transsion.shorttv_pugc.bean.ShortTVRespData;
import com.transsion.shorttv_pugc.bean.ShortTvItemType;
import com.transsion.shorttv_pugc.bean.Subject;
import com.transsion.shorttv_pugc.ui.adapter.ShortTVHeaderViewAdapter;
import com.transsion.shorttv_pugc.ui.adapter.provider.ShortTvFavoriteProvider$a;
import com.transsion.shorttv_pugc.ui.adapter.provider.ShortTvFavoriteProvider$b;
import com.transsion.shorttv_pugc.ui.adapter.provider.ShortTvFavoriteProvider$c;
import com.transsion.shorttv_pugc.ui.adapter.provider.ShortTvFavoriteProvider$d;
import com.transsion.shorttv_pugc.ui.adapter.provider.ShortTvFavoriteProvider$special$$inlined$viewModels$default$1;
import com.transsion.shorttv_pugc.ui.adapter.provider.ShortTvFavoriteProvider$special$$inlined$viewModels$default$2;
import com.transsion.shorttv_pugc.ui.adapter.provider.ShortTvFavoriteProvider$special$$inlined$viewModels$default$3;
import com.transsion.shorttv_pugc.ui.adapter.provider.a;
import com.transsion.shorttv_pugc.ui.adapter.provider.b;
import com.transsion.shorttv_pugc.ui.adapter.provider.c;
import com.transsion.shorttv_pugc.ui.adapter.provider.d;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a$a;

public final class ShortTvFavoriteProvider
extends BaseItemProvider {
    public static final ShortTvFavoriteProvider$a m;
    private final Fragment e;
    private final Lazy f;
    private final Lazy g;
    private String h;
    private final boolean i;
    private final int j;
    private ShortTVHeaderViewAdapter k;
    private bt.b l;

    static {
        ShortTvFavoriteProvider$a shortTvFavoriteProvider$a;
        m = shortTvFavoriteProvider$a = new ShortTvFavoriteProvider$a(null);
    }

    public ShortTvFavoriteProvider(Fragment object) {
        Intrinsics.h(object, "fragment");
        this.e = object;
        ShortTvFavoriteProvider$special$$inlined$viewModels$default$1 shortTvFavoriteProvider$special$$inlined$viewModels$default$1 = new ShortTvFavoriteProvider$special$$inlined$viewModels$default$1((Fragment)object);
        KClass kClass = Reflection.b(ShortTvViewModel.class);
        ShortTvFavoriteProvider$special$$inlined$viewModels$default$2 shortTvFavoriteProvider$special$$inlined$viewModels$default$2 = new ShortTvFavoriteProvider$special$$inlined$viewModels$default$2(shortTvFavoriteProvider$special$$inlined$viewModels$default$1);
        ShortTvFavoriteProvider$special$$inlined$viewModels$default$3 shortTvFavoriteProvider$special$$inlined$viewModels$default$3 = new ShortTvFavoriteProvider$special$$inlined$viewModels$default$3(shortTvFavoriteProvider$special$$inlined$viewModels$default$1, (Fragment)object);
        this.f = object = FragmentViewModelLazyKt.a((Fragment)object, kClass, shortTvFavoriteProvider$special$$inlined$viewModels$default$2, shortTvFavoriteProvider$special$$inlined$viewModels$default$3);
        object = new d();
        this.g = object = LazyKt.b((Function0)object);
        this.h = "0";
        object = Locale.getDefault();
        int n8 = TextUtils.getLayoutDirectionFromLocale((Locale)object);
        int n9 = 1;
        if (n8 != n9) {
            n9 = 0;
            shortTvFavoriteProvider$special$$inlined$viewModels$default$1 = null;
        }
        this.i = n9;
        this.j = n8 = a0.a(8.0f);
    }

    public static /* synthetic */ void A(BaseViewHolder baseViewHolder, View view) {
        ShortTvFavoriteProvider.K(baseViewHolder, view);
    }

    public static /* synthetic */ void B(ShortTvFavoriteProvider shortTvFavoriteProvider, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTvFavoriteProvider.J(shortTvFavoriteProvider, baseQuickAdapter, view, n8);
    }

    public static final /* synthetic */ int C(ShortTvFavoriteProvider shortTvFavoriteProvider) {
        return shortTvFavoriteProvider.j;
    }

    public static final /* synthetic */ ShortTVHeaderViewAdapter D(ShortTvFavoriteProvider shortTvFavoriteProvider) {
        return shortTvFavoriteProvider.k;
    }

    public static final /* synthetic */ String E(ShortTvFavoriteProvider shortTvFavoriteProvider) {
        return shortTvFavoriteProvider.L();
    }

    public static final /* synthetic */ ut.b F(ShortTvFavoriteProvider shortTvFavoriteProvider) {
        return shortTvFavoriteProvider.M();
    }

    public static final /* synthetic */ boolean G(ShortTvFavoriteProvider shortTvFavoriteProvider) {
        return shortTvFavoriteProvider.i;
    }

    private static final Unit I(ShortTvFavoriteProvider shortTvFavoriteProvider, ShortTVRespData object) {
        if (object == null) {
            return Unit.a;
        }
        Object object2 = ((ShortTVRespData)object).getPager();
        if (object2 == null || (object2 = ((Pager)object2).getNextPage()) == null) {
            object2 = "0";
        }
        shortTvFavoriteProvider.h = object2;
        object = ((ShortTVRespData)object).getItems();
        shortTvFavoriteProvider.Q((List)object);
        return Unit.a;
    }

    private static final void J(ShortTvFavoriteProvider shortTvFavoriteProvider, BaseQuickAdapter object, View object2, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "<unused var>";
        Intrinsics.h(object2, string2);
        object = ((BaseQuickAdapter)object).getItem(n8);
        boolean bl = object instanceof Subject;
        if (bl) {
            object2 = shortTvFavoriteProvider.M();
            object = (Subject)object;
            string2 = shortTvFavoriteProvider.L();
            String string3 = "minitv_explore";
            ((ut.b)object2).b(string3, (Subject)object, n8, string2);
            shortTvFavoriteProvider.O((Subject)object);
        }
    }

    private static final void K(BaseViewHolder object, View object2) {
        object2 = lg.a.a;
        int n8 = 2;
        a$a.g((a$a)object2, "Click view all", false, n8, null);
        object2 = TheRouter.c(ls.a.a.c());
        object = ((RecyclerView$b0)object).itemView.getContext();
        Navigator.x((Navigator)object2, (Context)object, null, n8, null);
    }

    private final String L() {
        return "collection";
    }

    private final ut.b M() {
        return (ut.b)this.g.getValue();
    }

    private final ShortTvViewModel N() {
        return (ShortTvViewModel)this.f.getValue();
    }

    private final void O(Subject subject) {
        qt.a a9 = qt.a.a;
        Context context = this.k();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        context = (FragmentActivity)context;
        String string2 = subject.getOps();
        qt.a.b(a9, (FragmentActivity)context, "minitv_explore", string2, "download_subject", false, subject, null, null, 192, null);
    }

    private static final ut.b P() {
        ut.b b9 = new ut.b();
        return b9;
    }

    private final void Q(List collection) {
        boolean bl;
        Object object;
        Object object2 = lg.a.a;
        if (collection != null) {
            int n8 = collection.size();
            object = n8;
        } else {
            boolean bl2 = false;
            object = null;
        }
        CharSequence charSequence = new StringBuilder();
        charSequence.append("updateList, size:");
        charSequence.append(object);
        charSequence = charSequence.toString();
        int n9 = 4;
        object = "ShortTvFavorite";
        a$a.f((a$a)object2, (String)object, (String)charSequence, false, n9, null);
        collection = collection;
        if (collection != null && !(bl = collection.isEmpty()) && (object2 = this.k) != null) {
            ((BaseQuickAdapter)object2).n1(collection);
        }
    }

    public static /* synthetic */ Unit y(ShortTvFavoriteProvider shortTvFavoriteProvider, ShortTVRespData shortTVRespData) {
        return ShortTvFavoriteProvider.I(shortTvFavoriteProvider, shortTVRespData);
    }

    public static /* synthetic */ ut.b z() {
        return ShortTvFavoriteProvider.P();
    }

    public void H(BaseViewHolder baseViewHolder, OperateItem object) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(object, "item");
        int n8 = R$id.tv_title;
        object = (TextView)baseViewHolder.getView(n8);
        Object object2 = Utils.a();
        int n9 = R$string.short_tv_my_list;
        object2 = ((Context)object2).getString(n9);
        ((TextView)object).setText((CharSequence)object2);
        object = this.N().x();
        object2 = this.e;
        Object object3 = new a(this);
        ShortTvFavoriteProvider$d shortTvFavoriteProvider$d = new ShortTvFavoriteProvider$d((Function1)object3);
        ((LiveData)object).j((u)object2, shortTvFavoriteProvider$d);
        ShortTvFavoriteProvider$b shortTvFavoriteProvider$b = new ShortTvFavoriteProvider$b(this);
        this.l = object = new bt.b(0.6f, shortTvFavoriteProvider$b, false, 4, null);
        object = new ShortTVHeaderViewAdapter(null, 1, null);
        object2 = new b(this);
        ((BaseQuickAdapter)object).w1((p6.d)object2);
        this.k = object;
        n8 = R$id.recycler_view;
        object = (RecyclerView)baseViewHolder.getView(n8);
        object3 = ((View)object).getContext();
        object2 = new NpaLinearLayoutManager((Context)object3, 0, false);
        ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
        object2 = new ShortTvFavoriteProvider$c(this);
        ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
        object2 = this.k;
        ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        object2 = this.l;
        Intrinsics.e(object2);
        ((RecyclerView)object).addOnScrollListener((RecyclerView$r)object2);
        n8 = R$id.tv_view_all;
        object = (TextView)baseViewHolder.getView(n8);
        object2 = new c(baseViewHolder);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    public int l() {
        return ShortTvItemType.FAVORITE.ordinal();
    }

    public int m() {
        return R$layout.pugc_short_tv_layout_favorite;
    }
}

