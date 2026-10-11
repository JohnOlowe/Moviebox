/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import androidx.recyclerview.widget.RecyclerView$s;
import aq.h;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baselib.exposure.ExposureType;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.trending.provider.RoomProvider$PostAdapter;
import com.transsion.home.adapter.trending.provider.RoomProvider$RoomAdapter;
import com.transsion.home.adapter.trending.provider.RoomProvider$a;
import com.transsion.home.adapter.trending.provider.RoomProvider$b;
import com.transsion.home.adapter.trending.provider.RoomProvider$c;
import com.transsion.home.adapter.trending.provider.RoomProvider$d;
import com.transsion.home.adapter.trending.provider.RoomProvider$e;
import com.transsion.home.adapter.trending.provider.RoomProvider$f;
import com.transsion.home.adapter.trending.provider.RoomProvider$g;
import com.transsion.home.adapter.trending.provider.RoomProvider$h;
import com.transsion.home.adapter.trending.provider.RoomProvider$special$$inlined$activityViewModels$default$1;
import com.transsion.home.adapter.trending.provider.RoomProvider$special$$inlined$activityViewModels$default$2;
import com.transsion.home.adapter.trending.provider.r;
import com.transsion.home.adapter.trending.provider.s;
import com.transsion.home.adapter.trending.provider.t;
import com.transsion.home.adapter.trending.provider.u;
import com.transsion.home.adapter.trending.provider.v;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RoomEntranceResponse;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.viewmodel.TrendingViewModel;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.room.helper.l;
import hj.i;
import ig.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a$a;
import sj.a;
import sj.b;

public final class RoomProvider
extends BaseItemProvider {
    public static final RoomProvider$a p;
    public static final int q;
    private static final String r;
    private static final String s;
    private static final String t;
    private static final ConfigBean u;
    private final BaseHomeSubFragment e;
    private final TrendingViewModel f;
    private final Lazy g;
    private b h;
    private b i;
    private final String j;
    private final Lazy k;
    private final RoomProvider$e l;
    private final RoomProvider$d m;
    private final Lazy n;
    private final Lazy o;

    static {
        RoomProvider$a roomProvider$a;
        p = roomProvider$a = new RoomProvider$a(null);
        q = 8;
        r = "TrendingRoom";
        s = "Trending";
        t = "room_home_recommend";
        u = sm.f.c.a().c("room_entrance_enable", true);
    }

    public RoomProvider(BaseHomeSubFragment object, TrendingViewModel object2) {
        Intrinsics.h(object, "fragment");
        this.e = object;
        this.f = object2;
        object2 = Reflection.b(aq.i.class);
        RoomProvider$special$$inlined$activityViewModels$default$1 roomProvider$special$$inlined$activityViewModels$default$1 = new RoomProvider$special$$inlined$activityViewModels$default$1((Fragment)object);
        RoomProvider$special$$inlined$activityViewModels$default$2 roomProvider$special$$inlined$activityViewModels$default$2 = new RoomProvider$special$$inlined$activityViewModels$default$2((Fragment)object);
        this.g = object = FragmentViewModelLazyKt.a((Fragment)object, (KClass)object2, roomProvider$special$$inlined$activityViewModels$default$1, roomProvider$special$$inlined$activityViewModels$default$2);
        this.j = object = hj.i.a.i();
        object = new r();
        this.k = object = LazyKt.b((Function0)object);
        this.l = object = new RoomProvider$e();
        this.m = object = new RoomProvider$d(this);
        object = new s();
        this.n = object = LazyKt.b((Function0)object);
        object = new t();
        this.o = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ Unit A(BaseViewHolder baseViewHolder, RecyclerView recyclerView, RoomProvider$RoomAdapter roomProvider$RoomAdapter, RecyclerView recyclerView2, RoomProvider$PostAdapter roomProvider$PostAdapter, RoomEntranceResponse roomEntranceResponse) {
        return RoomProvider.L(baseViewHolder, recyclerView, roomProvider$RoomAdapter, recyclerView2, roomProvider$PostAdapter, roomEntranceResponse);
    }

    public static /* synthetic */ HashSet B() {
        return RoomProvider.S();
    }

    public static /* synthetic */ RoomProvider$g C() {
        return RoomProvider.U();
    }

    public static final /* synthetic */ HashSet D(RoomProvider roomProvider) {
        return roomProvider.N();
    }

    public static final /* synthetic */ String E() {
        return t;
    }

    public static final /* synthetic */ String F() {
        return s;
    }

    public static final /* synthetic */ String G(RoomProvider roomProvider) {
        return roomProvider.j;
    }

    public static final /* synthetic */ ConfigBean H() {
        return u;
    }

    public static final /* synthetic */ String I() {
        return r;
    }

    public static final /* synthetic */ TrendingViewModel J(RoomProvider roomProvider) {
        return roomProvider.f;
    }

    private static final Unit L(BaseViewHolder baseViewHolder, RecyclerView recyclerView, RoomProvider$RoomAdapter roomProvider$RoomAdapter, RecyclerView recyclerView2, RoomProvider$PostAdapter roomProvider$PostAdapter, RoomEntranceResponse roomEntranceResponse) {
        boolean bl;
        boolean bl2;
        boolean bl3;
        ArrayList<Object> arrayList = recyclerView;
        Object object = recyclerView2;
        int bl22 = R$id.main_operation_room_title;
        String string2 = roomEntranceResponse.getTitle();
        baseViewHolder.setText(bl22, string2);
        Object object2 = roomEntranceResponse.getGroups();
        int n8 = 8;
        if (object2 != null && !(bl3 = object2.isEmpty()) && (bl2 = ((RoomProvider$a)(object2 = p)).a())) {
            recyclerView.setVisibility(0);
            arrayList = roomEntranceResponse.getGroups();
            object2 = roomProvider$RoomAdapter;
            roomProvider$RoomAdapter.n1(arrayList);
        } else {
            ((View)((Object)arrayList)).setVisibility(n8);
        }
        arrayList = roomEntranceResponse.getPosts();
        if (arrayList != null && !(bl = arrayList.isEmpty())) {
            ((View)object).setVisibility(0);
            arrayList = new ArrayList<Object>();
            object = roomEntranceResponse.getPosts();
            Intrinsics.e(object);
            object = (Collection)object;
            arrayList.addAll((Collection<Object>)object);
            object2 = object;
            int n9 = 1;
            n8 = 0;
            string2 = null;
            int n10 = -1;
            object = new PostSubjectItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, false, null, false, null, false, false, false, false, null, n10, n9, null);
            boolean bl4 = true;
            ((PostSubjectItem)object).setMore(bl4);
            arrayList.add(object);
            object = roomProvider$PostAdapter;
            roomProvider$PostAdapter.n1(arrayList);
        } else {
            ((View)object).setVisibility(n8);
        }
        return Unit.a;
    }

    private static final void M(View object) {
        object = com.transsion.room.helper.l.a;
        String string2 = s;
        String string3 = t;
        ((l)object).f(string2, string3);
        aq.h.i(aq.h.a, null, null, string2, false, 11, null);
    }

    private final HashSet N() {
        return (HashSet)this.k.getValue();
    }

    private final RoomProvider$f O() {
        return (RoomProvider$f)this.o.getValue();
    }

    private final RoomProvider$g P() {
        return (RoomProvider$g)this.n.getValue();
    }

    private final aq.i Q() {
        return (aq.i)this.g.getValue();
    }

    private final void R(RecyclerView recyclerView, RecyclerView recyclerView2, RoomProvider$RoomAdapter roomProvider$RoomAdapter, RoomProvider$PostAdapter roomProvider$PostAdapter) {
        recyclerView.clearOnScrollListeners();
        recyclerView2.clearOnScrollListeners();
        Object object = new RoomProvider$b(roomProvider$RoomAdapter, this);
        b b9 = new b(0.6f, (a)object, false, 4, null);
        int n8 = 1;
        b9.n(n8);
        ExposureType exposureType = ExposureType.NEST_HORIZONTAL;
        b9.o(exposureType);
        object = recyclerView;
        recyclerView.addOnScrollListener(b9);
        this.h = b9;
        RoomProvider$c roomProvider$c = new RoomProvider$c(roomProvider$PostAdapter, this);
        object = new b(0.6f, roomProvider$c, false, 4, null);
        ((b)object).n(n8);
        ((b)object).o(exposureType);
        recyclerView2.addOnScrollListener((RecyclerView$r)object);
        this.i = object;
    }

    private static final HashSet S() {
        HashSet hashSet = new HashSet();
        return hashSet;
    }

    private static final RoomProvider$f T() {
        RoomProvider$f roomProvider$f = new RoomProvider$f();
        return roomProvider$f;
    }

    private static final RoomProvider$g U() {
        RoomProvider$g roomProvider$g = new RoomProvider$g();
        return roomProvider$g;
    }

    public static /* synthetic */ RoomProvider$f y() {
        return RoomProvider.T();
    }

    public static /* synthetic */ void z(View view) {
        RoomProvider.M(view);
    }

    public void K(BaseViewHolder object, OperateItem object2) {
        Object object3;
        float f9;
        float f10;
        int n8;
        int n9;
        int n10;
        Intrinsics.h(object, "helper");
        Intrinsics.h(object2, "item");
        int bl = R$id.main_operation_room_group_recycler;
        Object object4 = ((BaseViewHolder)object).getView(bl);
        View view = object4;
        view = (RecyclerView)object4;
        int n11 = R$id.main_operation_room_post_recycler;
        object4 = ((BaseViewHolder)object).getView(n11);
        View view2 = object4;
        view2 = (RecyclerView)object4;
        int n12 = R$id.main_operation_room_more_text;
        object4 = (TextView)((BaseViewHolder)object).getView(n12);
        Object object5 = new u();
        ((View)object4).setOnClickListener((View.OnClickListener)object5);
        object4 = ((OperateItem)object2).getTitle();
        if (object4 != null && (n10 = object4.length()) != 0) {
            int n13 = R$id.main_operation_room_title;
            object4 = (TextView)((BaseViewHolder)object).getView(n13);
            object2 = ((OperateItem)object2).getTitle();
            ((TextView)object4).setText((CharSequence)object2);
        }
        if ((n9 = Intrinsics.c(object2 = ((RecyclerView)view).getRecycledViewPool(), object4 = this.P())) == 0) {
            object2 = this.P();
            ((RecyclerView)view).setRecycledViewPool((RecyclerView$s)object2);
        }
        if ((n9 = ((RecyclerView)view).getItemDecorationCount()) == 0) {
            n8 = 2;
            f10 = 8.0f;
            f9 = 12.0f;
            object3 = object2;
            object2 = new f(f10, 0.0f, f9, n8, null);
            ((RecyclerView)view).addItemDecoration((RecyclerView$l)object2);
        }
        object4 = this.e.getContext();
        object5 = null;
        object2 = new LinearLayoutManager((Context)object4, 0, false);
        boolean bl2 = true;
        ((RecyclerView$m)object2).setItemPrefetchEnabled(bl2);
        ((RecyclerView)view).setLayoutManager((RecyclerView$m)object2);
        RoomProvider$RoomAdapter roomProvider$RoomAdapter = new RoomProvider$RoomAdapter();
        ((RecyclerView)view).setAdapter(roomProvider$RoomAdapter);
        object2 = ((RecyclerView)view2).getRecycledViewPool();
        Object object6 = this.O();
        n9 = Intrinsics.c(object2, object6) ? 1 : 0;
        if (n9 == 0) {
            object2 = this.O();
            ((RecyclerView)view2).setRecycledViewPool((RecyclerView$s)object2);
        }
        if ((n9 = ((RecyclerView)view2).getItemDecorationCount()) == 0) {
            n8 = 2;
            f10 = 8.0f;
            f9 = 12.0f;
            object3 = object2;
            object2 = new f(f10, 0.0f, f9, n8, null);
            ((RecyclerView)view2).addItemDecoration((RecyclerView$l)object2);
        }
        object6 = this.e.getContext();
        object2 = new LinearLayoutManager((Context)object6, 0, false);
        ((RecyclerView$m)object2).setItemPrefetchEnabled(bl2);
        ((RecyclerView)view2).setLayoutManager((RecyclerView$m)object2);
        object2 = this.j;
        object4 = this.Q();
        object3 = new RoomProvider$PostAdapter((String)object2, (aq.i)object4);
        ((RecyclerView)view2).setAdapter((RecyclerView$Adapter)object3);
        this.R((RecyclerView)view, (RecyclerView)view2, roomProvider$RoomAdapter, (RoomProvider$PostAdapter)object3);
        object2 = this.f;
        if (object2 != null && (object2 = ((TrendingViewModel)object2).W()) != null) {
            object4 = this.e;
            ((LiveData)object2).p((androidx.lifecycle.u)object4);
        }
        if ((object2 = this.f) != null && (object2 = ((TrendingViewModel)object2).W()) != null) {
            v v8;
            object4 = this.e;
            object5 = v8;
            object6 = object;
            v8 = new v((BaseViewHolder)object, (RecyclerView)view, roomProvider$RoomAdapter, (RecyclerView)view2, (RoomProvider$PostAdapter)object3);
            object = new RoomProvider$h(v8);
            ((LiveData)object2).j((androidx.lifecycle.u)object4, (c0)object);
        }
    }

    public int l() {
        return PostItemType.ROOM.ordinal();
    }

    public int m() {
        return R$layout.post_list_item_room;
    }

    public BaseViewHolder r(ViewGroup viewGroup, int n8) {
        Intrinsics.h(viewGroup, "parent");
        return super.r(viewGroup, n8);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void t(BaseViewHolder object) {
        Throwable throwable2;
        Object object2;
        block4: {
            block3: {
                block2: {
                    object2 = "holder";
                    Intrinsics.h(object, (String)object2);
                    super.t((BaseViewHolder)object);
                    try {
                        object = Result.Companion;
                        object = this.g();
                        if (object == null || (object = ((BaseQuickAdapter)object).getRecyclerView()) == null) break block2;
                        object2 = this.l;
                        ((RecyclerView)object).addOnScrollListener((RecyclerView$r)object2);
                        object = Unit.a;
                        break block3;
                    }
                    catch (Throwable throwable2) {
                        break block4;
                    }
                }
                object = null;
            }
            Result.constructor-impl(object);
            return;
        }
        object2 = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void u(BaseViewHolder object) {
        Throwable throwable2;
        Object object2;
        block6: {
            block5: {
                block4: {
                    object2 = "holder";
                    Intrinsics.h(object, (String)object2);
                    super.u((BaseViewHolder)object);
                    a$a a$a = lg.a.a;
                    String string2 = r;
                    int n8 = 4;
                    String string3 = "room onViewDetachedFromWindow";
                    a$a.v(a$a, string2, string3, false, n8, null);
                    object = this.h;
                    if (object != null) {
                        ((b)object).f();
                    }
                    if ((object = this.i) != null) {
                        ((b)object).f();
                    }
                    try {
                        object = Result.Companion;
                        object = this.g();
                        if (object == null || (object = ((BaseQuickAdapter)object).getRecyclerView()) == null) break block4;
                        object2 = this.l;
                        ((RecyclerView)object).removeOnScrollListener((RecyclerView$r)object2);
                        object = Unit.a;
                        break block5;
                    }
                    catch (Throwable throwable2) {
                        break block6;
                    }
                }
                object = null;
            }
            Result.constructor-impl(object);
            return;
        }
        object2 = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
    }
}

