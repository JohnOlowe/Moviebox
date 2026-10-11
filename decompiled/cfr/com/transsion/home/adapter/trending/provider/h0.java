/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import ak.k;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil$e;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$s;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baselib.helper.a;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.trending.adapter.SportLiveAdapter;
import com.transsion.home.adapter.trending.provider.c0;
import com.transsion.home.adapter.trending.provider.f0;
import com.transsion.home.adapter.trending.provider.g0;
import com.transsion.home.adapter.trending.provider.h0$b;
import com.transsion.home.bean.LiveListItem;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.PostItemType;
import il.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p6.d;

public final class h0
extends BaseItemProvider {
    private final int e;
    private final boolean f;
    private final Lazy g;

    public h0(int n8, boolean bl) {
        this.e = n8;
        this.f = bl;
        Object object = new g0();
        this.g = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ void A(List list2, h0 h02, OperateItem operateItem, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        h0.H(list2, h02, operateItem, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void B(h0 h02, OperateItem operateItem, View view) {
        h0.E(h02, operateItem, view);
    }

    public static /* synthetic */ void C(h0 h02, OperateItem operateItem, View view) {
        h0.F(h02, operateItem, view);
    }

    private static final void E(h0 h02, OperateItem operateItem, View view) {
        h02.L(operateItem);
    }

    private static final void F(h0 h02, OperateItem operateItem, View view) {
        h02.L(operateItem);
    }

    private static final void G(SportLiveAdapter sportLiveAdapter, List collection) {
        collection = collection;
        sportLiveAdapter.n1(collection);
    }

    private static final void H(List object, h0 h02, OperateItem operateItem, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(baseQuickAdapter, string2);
        Intrinsics.h(view, string2);
        if (object != null && (object = (LiveListItem)object.get(n8)) != null) {
            h02.K((LiveListItem)object, operateItem, n8);
        }
    }

    private static final h0$b I() {
        h0$b h0$b = new h0$b();
        return h0$b;
    }

    private final h0$b J() {
        return (h0$b)this.g.getValue();
    }

    private final void K(LiveListItem object, OperateItem object2, int n8) {
        String string2;
        Object object3 = ((LiveListItem)object).getDeepLink();
        if (object3 != null) {
            int n9 = 1;
            string2 = null;
            k.h(object3, null, n9, null);
        }
        object3 = new Object();
        string2 = "click_sport_live_item";
        object3.put("event_type", string2);
        Object object4 = String.valueOf(n8);
        object3.put("sequence", object4);
        n8 = this.e;
        object4 = String.valueOf(n8);
        String string3 = "tabId";
        object3.put(string3, object4);
        b.a((OperateItem)object2, object3);
        object2 = ((OperateItem)object2).getType();
        object4 = "";
        if (object2 == null) {
            object2 = object4;
        }
        string3 = "opt_type";
        object3.put(string3, object2);
        object2 = ((LiveListItem)object).getMatchId();
        if (object2 == null) {
            object2 = object4;
        }
        string3 = "match_id";
        object3.put(string3, object2);
        object2 = ((LiveListItem)object).getStatus();
        if (object2 == null) {
            object2 = object4;
        }
        string3 = "match_status";
        object3.put(string3, object2);
        object = ((LiveListItem)object).getOps();
        if (object != null) {
            object4 = object;
        }
        object3.put("ops", object4);
        object = com.transsion.baselib.helper.a.a;
        object2 = SubTabFragment.u;
        n8 = this.e;
        object2 = ((SubTabFragment$a)object2).a(n8);
        ((a)object).f((String)object2, (Map)object3);
    }

    private final void L(OperateItem object) {
        int n8;
        HashMap<String, String> hashMap = ((OperateItem)object).getDeepLink();
        Object object2 = null;
        if (hashMap != null) {
            n8 = 1;
            k.h((String)((Object)hashMap), null, n8, null);
        }
        if ((hashMap = this.g()) != null && (hashMap = ((BaseQuickAdapter)((Object)hashMap)).getData()) != null) {
            int n9 = hashMap.indexOf(object);
            object2 = n9;
        }
        hashMap = new HashMap<String, String>();
        String string2 = "click_sport_live_more";
        hashMap.put("event_type", string2);
        object2 = String.valueOf(object2);
        String string3 = "sequence";
        hashMap.put(string3, (String)object2);
        object2 = ((OperateItem)object).getDeepLink();
        if (object2 == null) {
            object2 = "";
        }
        hashMap.put("deepLink", (String)object2);
        object2 = String.valueOf(this.e);
        hashMap.put("tabId", (String)object2);
        b.a((OperateItem)object, hashMap);
        object = ((OperateItem)object).getType();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append("_MORE");
        object = ((StringBuilder)object2).toString();
        hashMap.put("opt_type", (String)object);
        object = com.transsion.baselib.helper.a.a;
        object2 = SubTabFragment.u;
        n8 = this.e;
        object2 = ((SubTabFragment$a)object2).a(n8);
        ((a)object).f((String)object2, hashMap);
    }

    public static /* synthetic */ void y(SportLiveAdapter sportLiveAdapter, List list2) {
        h0.G(sportLiveAdapter, list2);
    }

    public static /* synthetic */ h0$b z() {
        return h0.I();
    }

    public void D(BaseViewHolder object, OperateItem operateItem) {
        Object object2;
        SportLiveAdapter sportLiveAdapter;
        int n8;
        Intrinsics.h(object, "helper");
        Intrinsics.h(operateItem, "item");
        int n9 = R$id.main_operation_sport_live_title;
        Iterator iterator = (TextView)((BaseViewHolder)object).getView(n9);
        ArrayList<Object> arrayList = operateItem.getTitle();
        ((TextView)((Object)iterator)).setText((CharSequence)((Object)arrayList));
        int bl = R$id.main_operation_sport_more_text;
        arrayList = (TextView)((BaseViewHolder)object).getView(bl);
        Object object3 = operateItem.getDeepLink();
        if (object3 != null && (n8 = object3.length()) != 0) {
            c.k((View)((Object)arrayList));
            object3 = new c0(this, operateItem);
            ((View)((Object)iterator)).setOnClickListener((View.OnClickListener)object3);
            iterator = new Iterator(this, operateItem);
            ((View)((Object)arrayList)).setOnClickListener((View.OnClickListener)((Object)iterator));
        } else {
            c.h((View)((Object)arrayList));
        }
        n9 = R$id.main_operation_sport_live_recycler;
        object = (RecyclerView)((BaseViewHolder)object).getView(n9);
        int n10 = this.e;
        int n11 = this.f;
        int n12 = 1;
        iterator = sportLiveAdapter;
        object3 = operateItem;
        sportLiveAdapter = new SportLiveAdapter(0, operateItem, n10, n11 != 0, n12, null);
        iterator = new Iterator();
        sportLiveAdapter.R0((DiffUtil$e)((Object)iterator));
        ((RecyclerView)object).setAdapter(sportLiveAdapter);
        arrayList = this.k();
        n8 = 0;
        float f9 = 0.0f;
        object3 = null;
        iterator = new Iterator((Context)((Object)arrayList), 0, false);
        boolean bl2 = true;
        ((RecyclerView$m)((Object)iterator)).setItemPrefetchEnabled(bl2);
        ((RecyclerView)object).setLayoutManager((RecyclerView$m)((Object)iterator));
        n9 = ((RecyclerView)object).getItemDecorationCount();
        if (n9 == 0) {
            n12 = 2;
            n8 = 0x41000000;
            f9 = 8.0f;
            n10 = 0;
            object2 = null;
            n11 = 0x41400000;
            float f10 = 12.0f;
            arrayList = iterator;
            iterator = new Iterator(f9, 0.0f, f10, n12, null);
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)((Object)iterator));
        }
        if ((n9 = (int)(Intrinsics.c(iterator = ((RecyclerView)object).getRecycledViewPool(), arrayList = this.J()) ? 1 : 0)) == 0) {
            iterator = this.J();
            ((RecyclerView)object).setRecycledViewPool((RecyclerView$s)((Object)iterator));
        }
        if ((iterator = operateItem.getLiveList()) != null) {
            iterator = (Iterable)((Object)iterator);
            arrayList = new ArrayList<Object>();
            iterator = iterator.iterator();
            while ((n8 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                String string2;
                object2 = object3 = iterator.next();
                object2 = ((LiveListItem)object3).getStatus();
                n10 = Intrinsics.c(object2, string2 = "MatchEnded") ? 1 : 0;
                if (n10 != 0) continue;
                arrayList.add(object3);
            }
        } else {
            boolean bl3 = false;
            arrayList = null;
        }
        iterator = new Iterator(sportLiveAdapter, arrayList);
        ((View)object).post((Runnable)((Object)iterator));
        object = new f0(arrayList, this, operateItem);
        sportLiveAdapter.w1((d)object);
    }

    public int l() {
        return PostItemType.SPORT_LIVE.ordinal();
    }

    public int m() {
        return R$layout.post_list_item_sport_live;
    }
}

