/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.hot;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.search.R$drawable;
import com.transsion.search.bean.GroupInfo;
import com.transsion.search.bean.HotRankItem;
import com.transsion.search.bean.HotSubject;
import com.transsion.search.f;
import com.transsion.search.fragment.hot.SearchRankPagerFragment$a;
import com.transsion.search.fragment.hot.adapter.c;
import com.transsion.search.fragment.hot.adapter.h;
import com.transsion.search.viewmodel.SearchViewModel;
import com.transsion.search.widget.d;
import com.transsion.search.widget.d$a;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class SearchRankPagerFragment
extends BaseFragment {
    public static final SearchRankPagerFragment$a c;
    private boolean a;
    private SearchViewModel b;

    static {
        SearchRankPagerFragment$a searchRankPagerFragment$a;
        c = searchRankPagerFragment$a = new SearchRankPagerFragment$a(null);
    }

    public rq.f a0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = rq.f.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void b0() {
        boolean bl = this.a;
        if (!bl) {
            int n8;
            String string2;
            Iterator iterator;
            boolean bl2;
            String string3;
            ak.h h9 = ak.h.a;
            bl = h9.a();
            Object object = this.getArguments();
            Object object2 = null;
            if (object != null) {
                string3 = "hotRankItem";
                object = (HotRankItem)((Bundle)object).getParcelable(string3);
            } else {
                bl2 = false;
                object = null;
            }
            int n9 = object instanceof HotRankItem;
            Object object3 = n9 != 0 ? object : null;
            object = this.b;
            if (object == null || (object = ((SearchViewModel)object).s()) == null) {
                object = "mb_sug";
            }
            Object object4 = object;
            int n10 = 0;
            if (object3 != null && (object = ((HotRankItem)object3).getItems()) != null) {
                object = (Iterable)object;
                iterator = object.iterator();
                n9 = 0;
                string3 = null;
                while (bl2 = iterator.hasNext()) {
                    object = iterator.next();
                    int n11 = n9 + 1;
                    if (n9 < 0) {
                        CollectionsKt.u();
                    }
                    object2 = object;
                    object2 = (HotSubject)object;
                    object = d.a;
                    string2 = ((HotRankItem)object3).getCategory();
                    n8 = ((HotRankItem)object3).getIndex();
                    ((d$a)object).n((HotSubject)object2, n9, string2, n8, bl, (String)object4);
                    n9 = n11;
                }
            }
            if (object3 != null && (object = ((HotRankItem)object3).getGroups()) != null) {
                object = (Iterable)object;
                iterator = object.iterator();
                while (true) {
                    n9 = n10++;
                    bl2 = iterator.hasNext();
                    if (!bl2) break;
                    object = iterator.next();
                    if (n9 < 0) {
                        CollectionsKt.u();
                    }
                    object2 = object;
                    object2 = (GroupInfo)object;
                    object = d.a;
                    string2 = ((HotRankItem)object3).getCategory();
                    n8 = ((HotRankItem)object3).getIndex();
                    ((d$a)object).l((GroupInfo)object2, n9, string2, n8, bl, (String)object4);
                }
            }
            this.a = bl = true;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void initView(View var1_1, Bundle var2_2) {
        block15: {
            block18: {
                block16: {
                    block17: {
                        Intrinsics.h(var1_1, "view");
                        var1_1 = this.getArguments();
                        var2_2 = null;
                        if (var1_1 != null) {
                            var3_3 = "hotRankItem";
                            var1_1 = (HotRankItem)var1_1.getParcelable((String)var3_3);
                        } else {
                            var4_4 = false;
                            var1_1 = null;
                        }
                        var5_5 = var1_1 instanceof HotRankItem;
                        if (var5_5) {
                            var2_2 = var1_1;
                        }
                        if (var2_2 == null) {
                            return;
                        }
                        var1_1 = ((HotRankItem)var2_2).getCategory();
                        var4_4 = Intrinsics.c(var1_1, var3_3 = "Group");
                        if (!var4_4 && ((var3_3 = (Collection)((HotRankItem)var2_2).getItems()) == null || (var5_5 = var3_3.isEmpty())) || var4_4 && ((var3_3 = (Collection)((HotRankItem)var2_2).getGroups()) == null || (var5_5 = var3_3.isEmpty()))) {
                            return;
                        }
                        var3_3 = (rq.f)this.getMViewBinding();
                        var6_6 = "TV";
                        var7_7 = "Movie";
                        if (var3_3 == null || (var3_3 = var3_3.c) == null) break block15;
                        var8_8 = ((HotRankItem)var2_2).getCategory();
                        var9_9 = var8_8.hashCode();
                        if (var9_9 == (var10_10 = 2690)) break block16;
                        var10_10 = 74534672;
                        if (var9_9 == var10_10) break block17;
                        var10_10 = 74710533;
                        if (var9_9 != var10_10 || !(var12_12 = (boolean)var8_8.equals(var11_11 = "Music"))) ** GOTO lbl-1000
                        var12_12 = R$drawable.rank_type_music;
                        break block18;
                    }
                    var12_12 = var8_8.equals(var7_7);
                    if (!var12_12) ** GOTO lbl-1000
                    var12_12 = R$drawable.rank_type_movie;
                    break block18;
                }
                var12_12 = var8_8.equals(var6_6);
                if (!var12_12) lbl-1000:
                // 3 sources

                {
                    var12_12 = R$drawable.rank_type_community;
                } else {
                    var12_12 = R$drawable.rank_type_tv;
                }
            }
            var3_3.setImageResource((int)var12_12);
        }
        if ((var3_3 = (rq.f)this.getMViewBinding()) != null && (var3_3 = var3_3.b) != null) {
            var8_8 = var3_3.getResources();
            var11_11 = "getResources(...)";
            Intrinsics.g(var8_8, (String)var11_11);
            var12_12 = f.e((Resources)var8_8);
            if (var12_12) {
                var13_13 = var3_3.getContext();
                var14_14 = 2;
                var15_15 = 2.8E-45f;
                var11_11 = new NpaGridLayoutManager((Context)var13_13, var14_14);
            } else {
                var13_13 = var3_3.getContext();
                var11_11 = new LinearLayoutManager((Context)var13_13);
            }
            var3_3.setLayoutManager((RecyclerView$m)var11_11);
            var11_11 = ((HotRankItem)var2_2).getCategory();
            var16_16 = Intrinsics.c(var11_11, var6_6);
            if (var16_16 == 0 && (var16_16 = Intrinsics.c(var6_6 = ((HotRankItem)var2_2).getCategory(), var7_7)) == 0 && (var16_16 = var3_3.getItemDecorationCount()) == 0) {
                var17_17 = 5;
                var10_10 = 0;
                var13_13 = null;
                var14_14 = 0x41000000;
                var15_15 = 8.0f;
                var11_11 = var6_6;
                var6_6 = new ig.f(0.0f, var15_15, 0.0f, var17_17, null);
                var3_3.addItemDecoration((RecyclerView$l)var6_6);
            }
            var6_6 = "mb_sug";
            if (var4_4) {
                var7_7 = ((HotRankItem)var2_2).getCategory();
                var12_12 = ((HotRankItem)var2_2).getIndex();
                var11_11 = this.b;
                if (var11_11 != null && (var11_11 = var11_11.s()) != null) {
                    var6_6 = var11_11;
                }
                var1_1 = new c(var7_7, (int)var12_12, (String)var6_6);
                var2_2 = ((HotRankItem)var2_2).getGroups();
                var1_1.n1((Collection)var2_2);
            } else {
                var7_7 = ((HotRankItem)var2_2).getCategory();
                var9_9 = ((HotRankItem)var2_2).getIndex();
                var13_13 = this.b;
                if (var13_13 != null && (var13_13 = var13_13.s()) != null) {
                    var6_6 = var13_13;
                }
                var1_1 = new h(var7_7, var9_9, var12_12, (String)var6_6);
                var2_2 = ((HotRankItem)var2_2).getItems();
                var1_1.n1((Collection)var2_2);
            }
            var3_3.setAdapter((RecyclerView$Adapter)var1_1);
        }
    }

    public void lazyLoadData() {
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = Result.Companion;
        Class<SearchViewModel> clazz = this.requireActivity();
        String string2 = "requireActivity(...)";
        Intrinsics.g(clazz, string2);
        object = new v0((y0)((Object)clazz));
        clazz = SearchViewModel.class;
        object = ((v0)object).a(clazz);
        object = (SearchViewModel)object;
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            clazz = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        boolean bl = Result.isFailure-impl(object);
        if (bl) {
            object = null;
        }
        this.b = object = (SearchViewModel)object;
    }
}

