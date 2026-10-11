/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.view.filter.linear;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.LinearLayoutCompat$a;
import androidx.lifecycle.b0;
import androidx.recyclerview.widget.DiffUtil$e;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.HorizontalRecyclerview;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.home.R$layout;
import com.transsion.home.bean.FilterVal;
import com.transsion.home.bean.Item;
import com.transsion.home.view.filter.linear.FilterView$a;
import com.transsion.home.view.filter.linear.a;
import com.transsion.home.view.filter.linear.b;
import com.transsion.home.viewmodel.MovieViewModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import jg.c;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p6.d;

public class FilterView
extends LinearLayoutCompat {
    public static final int $stable = 8;
    private boolean a;
    private MovieViewModel b;

    public FilterView(Context context) {
        Intrinsics.h(context, "context");
        super(context);
        this.setOrientation(1);
    }

    public FilterView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        Intrinsics.h(attributeSet, "attrs");
        super(context, attributeSet);
        this.setOrientation(1);
    }

    public FilterView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        Intrinsics.h(attributeSet, "attrs");
        super(context, attributeSet, n8);
        this.setOrientation(1);
    }

    public static /* synthetic */ void createTabs$default(FilterView object, List list2, int n8, int n9, Object object2) {
        if (object2 == null) {
            if ((n9 &= 2) != 0) {
                n8 = 0;
            }
            ((FilterView)object).createTabs(list2, n8);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createTabs");
        throw object;
    }

    public static /* synthetic */ void d(FilterView filterView, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        FilterView.e(filterView, baseQuickAdapter, view, n8);
    }

    private static final void e(FilterView filterView, BaseQuickAdapter baseQuickAdapter, View object, int n8) {
        boolean bl;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(object, "view");
        object = ((Iterable)baseQuickAdapter.getData()).iterator();
        int n9 = 0;
        Object object2 = null;
        while (bl = object.hasNext()) {
            boolean bl2;
            Object e9 = object.next();
            int n10 = n9 + 1;
            if (n9 < 0) {
                CollectionsKt.u();
            }
            if (bl2 = e9 instanceof tl.a) {
                Object object3 = e9;
                object3 = (tl.a)e9;
                boolean bl3 = n9 == n8;
                ((tl.a)object3).e(bl3);
                if (n9 == n8 && (object2 = filterView.b) != null && (object2 = ((MovieViewModel)object2).n()) != null) {
                    ((b0)object2).q(e9);
                }
            }
            n9 = n10;
        }
        baseQuickAdapter.notifyDataSetChanged();
    }

    private final List f(String string2, List list2) {
        boolean bl;
        ArrayList<tl.a> arrayList = new ArrayList<tl.a>();
        Object object = list2;
        object = ((Iterable)list2).iterator();
        int n8 = 0;
        while (bl = object.hasNext()) {
            Object object2 = object.next();
            int n9 = n8 + 1;
            if (n8 < 0) {
                CollectionsKt.u();
            }
            object2 = (FilterVal)object2;
            String string3 = ((FilterVal)object2).getId();
            String string4 = ((FilterVal)object2).getName();
            int n10 = n8 == 0 ? (n8 = 1) : 0;
            int n11 = 16;
            tl.a a9 = new tl.a(string3, string4, string2, n10 != 0, null, n11, null);
            arrayList.add(a9);
            n8 = n9;
        }
        return arrayList;
    }

    private final Pair g(String string2, List list2, String string3) {
        boolean bl;
        Object object = string3;
        ArrayList<tl.a> arrayList = new ArrayList<tl.a>();
        Object object2 = list2;
        object2 = ((Iterable)list2).iterator();
        int n8 = 0;
        tl.a a9 = null;
        int n9 = 0;
        tl.a a10 = null;
        while (bl = object2.hasNext()) {
            Object object3 = object2.next();
            int n10 = n9 + 1;
            if (n9 < 0) {
                CollectionsKt.u();
            }
            object3 = (FilterVal)object3;
            String string4 = ((FilterVal)object3).getId();
            Object object4 = Locale.ROOT;
            string4 = string4.toLowerCase((Locale)object4);
            String string5 = "toLowerCase(...)";
            Intrinsics.g(string4, string5);
            if (object != null) {
                object4 = ((String)object).toLowerCase((Locale)object4);
                Intrinsics.g(object4, string5);
            } else {
                object4 = null;
            }
            boolean bl2 = Intrinsics.c(string4, object4);
            if (bl2) {
                string5 = ((FilterVal)object3).getId();
                String string6 = ((FilterVal)object3).getName();
                int n11 = 16;
                boolean bl3 = true;
                object4 = a9;
                a9 = new tl.a(string5, string6, string2, bl3, null, n11, null);
            } else {
                String string7 = ((FilterVal)object3).getId();
                String string8 = ((FilterVal)object3).getName();
                int n12 = 16;
                a10 = new tl.a(string7, string8, string2, false, null, n12, null);
                n9 = n8;
                a9 = a10;
            }
            arrayList.add(a9);
            n8 = n9;
            n9 = n10;
        }
        object2 = n8;
        object = new Pair(object2, arrayList);
        return object;
    }

    private final void h(HorizontalRecyclerview horizontalRecyclerview, int n8, int n9) {
        int n10 = 5;
        if (n8 <= n10 && n8 >= (n9 += -3)) {
            horizontalRecyclerview.scrollToPosition(n8);
        } else {
            horizontalRecyclerview.scrollToPosition(n8 += -3);
        }
    }

    public final void createTabs(List list2, int n8) {
        Intrinsics.h(list2, "datas");
        Object object = this.getContext();
        Intrinsics.g(object, "getContext(...)");
        HorizontalRecyclerview horizontalRecyclerview = new HorizontalRecyclerview((Context)object);
        object = new LinearLayoutCompat$a(-1, -2);
        horizontalRecyclerview.setLayoutParams((ViewGroup.LayoutParams)object);
        Object object2 = this.getContext();
        object = new NpaLinearLayoutManager((Context)object2, 0, false);
        horizontalRecyclerview.setLayoutManager((RecyclerView$m)object);
        int n9 = R$layout.adapter_filter_item;
        object = new a(n9, list2);
        object2 = new b(this);
        ((BaseQuickAdapter)object).w1((d)object2);
        object2 = new FilterView$a();
        ((BaseQuickAdapter)object).R0((DiffUtil$e)object2);
        horizontalRecyclerview.setAdapter((RecyclerView$Adapter)object);
        int n10 = list2.size();
        this.h(horizontalRecyclerview, n8, n10);
        this.addView(horizontalRecyclerview);
    }

    public final boolean getHasInit() {
        return this.a;
    }

    public final MovieViewModel getMovieModel() {
        return this.b;
    }

    public final void setDatas(List object) {
        boolean bl;
        Object object2 = "datas";
        Intrinsics.h(object, (String)object2);
        object = ((Iterable)object).iterator();
        while (bl = object.hasNext()) {
            object2 = (Item)object.next();
            String string2 = ((Item)object2).getFilterType();
            object2 = ((Item)object2).getFilterValsV2();
            object2 = this.f(string2, (List)object2);
            int n8 = 2;
            FilterView.createTabs$default(this, (List)object2, 0, n8, null);
        }
        this.a = true;
    }

    public final void setHasInit(boolean bl) {
        this.a = bl;
    }

    public final void setMovieModel(MovieViewModel movieViewModel) {
        this.b = movieViewModel;
    }

    public final void updateDatas(List list2) {
        String string2 = "datas";
        Intrinsics.h(list2, string2);
        int n8 = list2.size();
        int n9 = this.getChildCount();
        if (n8 <= n9) {
            n8 = this.getChildCount();
            for (n9 = 0; n9 < n8; ++n9) {
                View view = this.getChildAt(n9);
                Object object = "null cannot be cast to non-null type com.tn.lib.view.HorizontalRecyclerview";
                Intrinsics.f(view, (String)object);
                view = (HorizontalRecyclerview)view;
                int n10 = list2.size();
                if (n9 < n10) {
                    c.k(view);
                    object = ((RecyclerView)view).getAdapter();
                    Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.home.view.filter.linear.FilterItemAdapter");
                    object = (a)object;
                    Object object2 = ((Item)list2.get(n9)).getFilterType();
                    List list3 = ((Item)list2.get(n9)).getFilterValsV2();
                    object2 = this.f((String)object2, list3);
                    ((BaseQuickAdapter)object).q1((List)object2);
                    ((RecyclerView)view).scrollToPosition(0);
                    continue;
                }
                c.g(view);
            }
        } else {
            n9 = list2.size();
            for (n8 = this.getChildCount(); n8 < n9; ++n8) {
                Object object = ((Item)list2.get(n8)).getFilterType();
                List list4 = ((Item)list2.get(n8)).getFilterValsV2();
                object = this.f((String)object, list4);
                int n11 = 2;
                Object var8_12 = null;
                FilterView.createTabs$default(this, (List)object, 0, n11, null);
            }
        }
    }

    public final void updateSelectedFilterItems(List list2, HashMap hashMap) {
        String string2 = "datas";
        Intrinsics.h(list2, string2);
        this.a = true;
        int n8 = list2.size();
        int n9 = this.getChildCount();
        if (n8 <= n9) {
            n8 = this.getChildCount();
            for (n9 = 0; n9 < n8; ++n9) {
                View view = this.getChildAt(n9);
                Object object = "null cannot be cast to non-null type com.tn.lib.view.HorizontalRecyclerview";
                Intrinsics.f(view, (String)object);
                view = (HorizontalRecyclerview)view;
                int n10 = list2.size();
                if (n9 < n10) {
                    Object object2;
                    c.k(view);
                    object = ((Item)list2.get(n9)).getFilterType();
                    Object object3 = ((Item)list2.get(n9)).getFilterValsV2();
                    if (hashMap != null) {
                        object2 = ((Item)list2.get(n9)).getFilterType();
                        object2 = (String)hashMap.get(object2);
                    } else {
                        object2 = null;
                    }
                    object = this.g((String)object, (List)object3, (String)object2);
                    object3 = ((RecyclerView)view).getAdapter();
                    Intrinsics.f(object3, "null cannot be cast to non-null type com.transsion.home.view.filter.linear.FilterItemAdapter");
                    object3 = (a)object3;
                    object2 = (List)((Pair)object).getSecond();
                    ((BaseQuickAdapter)object3).q1((List)object2);
                    object = (Number)((Pair)object).getFirst();
                    n10 = ((Number)object).intValue();
                    int n11 = list2.size();
                    this.h((HorizontalRecyclerview)view, n10, n11);
                    continue;
                }
                c.g(view);
            }
        } else {
            n9 = list2.size();
            for (n8 = this.getChildCount(); n8 < n9; ++n8) {
                String string3;
                Object object = ((Item)list2.get(n8)).getFilterType();
                List list3 = ((Item)list2.get(n8)).getFilterValsV2();
                if (hashMap != null) {
                    string3 = ((Item)list2.get(n8)).getFilterType();
                    string3 = (String)hashMap.get(string3);
                } else {
                    boolean bl = false;
                    string3 = null;
                }
                object = this.g((String)object, list3, string3);
                list3 = (List)((Pair)object).getSecond();
                object = (Number)((Pair)object).getFirst();
                int n12 = ((Number)object).intValue();
                this.createTabs(list3, n12);
            }
        }
    }
}

