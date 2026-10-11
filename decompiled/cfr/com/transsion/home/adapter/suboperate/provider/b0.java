/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import ak.k;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.n;
import androidx.recyclerview.widget.r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baselib.helper.a;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.provider.a0;
import com.transsion.home.adapter.suboperate.provider.b0$a;
import com.transsion.home.adapter.suboperate.provider.b0$b;
import com.transsion.home.adapter.suboperate.provider.y;
import com.transsion.home.adapter.suboperate.provider.z;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.PostItemType;
import il.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

public final class b0
extends BaseItemProvider {
    private final int e;
    private final boolean f;

    public b0(int n8, boolean bl) {
        this.e = n8;
        this.f = bl;
    }

    public static /* synthetic */ void A(Function0 function0, View view) {
        b0.E(function0, view);
    }

    /*
     * Unable to fully structure code
     */
    private static final Unit C(OperateItem var0, b0 var1_1) {
        var2_2 = var0.getDeepLink();
        if (var2_2 == null) ** GOTO lbl-1000
        var3_3 = null;
        var5_5 = "&showType=";
        var4_4 = 2;
        var6_6 = (int)StringsKt.c0(var2_2, var5_5, false, var4_4, null);
        if (var6_6 == (var7_7 = 1)) {
            var2_2 = var0.getDeepLink();
            if (var2_2 != null) {
                k.h(var2_2, null, var7_7, null);
            }
        } else if ((var2_2 = var0.getDeepLink()) != null) {
            var3_3 = "&showType=2";
            k.g(var2_2, var3_3);
        }
        var1_1.G(var0);
        return Unit.a;
    }

    private static final void D(Function0 function0, View view) {
        function0.invoke();
    }

    private static final void E(Function0 function0, View view) {
        function0.invoke();
    }

    private final void F(OperateItem object) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        Object object2 = "browse_music_rank_more";
        hashMap.put("event_type", object2);
        Object object3 = this.g();
        if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null) {
            int n8 = object3.indexOf(object);
            object3 = n8;
        } else {
            boolean bl = false;
            object3 = null;
        }
        object3 = String.valueOf(object3);
        hashMap.put("sequence", object3);
        object3 = ((OperateItem)object).getDeepLink();
        object2 = "";
        if (object3 == null) {
            object3 = object2;
        }
        String string2 = "deepLink";
        hashMap.put(string2, object3);
        object3 = ((OperateItem)object).getTitle();
        if (object3 != null) {
            object2 = object3;
        }
        hashMap.put("title", object2);
        object3 = String.valueOf(this.e);
        hashMap.put("tabId", object3);
        b.a((OperateItem)object, hashMap);
        object = PostItemType.RANKING_LIST_MUSIC.getValue();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object);
        ((StringBuilder)object3).append("_MORE");
        object = ((StringBuilder)object3).toString();
        hashMap.put("opt_type", object);
        object = com.transsion.baselib.helper.a.a;
        object3 = SubTabFragment.u;
        int n9 = this.e;
        object3 = ((SubTabFragment$a)object3).a(n9);
        ((a)object).e((String)object3, hashMap);
    }

    private final void G(OperateItem object) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        Object object2 = "click_music_rank_more";
        hashMap.put("event_type", object2);
        Object object3 = this.g();
        if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null) {
            int n8 = object3.indexOf(object);
            object3 = n8;
        } else {
            boolean bl = false;
            object3 = null;
        }
        object3 = String.valueOf(object3);
        hashMap.put("sequence", object3);
        object3 = ((OperateItem)object).getDeepLink();
        object2 = "";
        if (object3 == null) {
            object3 = object2;
        }
        String string2 = "deepLink";
        hashMap.put(string2, object3);
        object3 = ((OperateItem)object).getTitle();
        if (object3 != null) {
            object2 = object3;
        }
        hashMap.put("title", object2);
        object3 = String.valueOf(this.e);
        hashMap.put("tabId", object3);
        b.a((OperateItem)object, hashMap);
        object = PostItemType.RANKING_LIST_MUSIC.getValue();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object);
        ((StringBuilder)object3).append("_MORE");
        object = ((StringBuilder)object3).toString();
        hashMap.put("opt_type", object);
        object = com.transsion.baselib.helper.a.a;
        object3 = SubTabFragment.u;
        int n9 = this.e;
        object3 = ((SubTabFragment$a)object3).a(n9);
        ((a)object).f((String)object3, hashMap);
    }

    public static /* synthetic */ void y(Function0 function0, View view) {
        b0.D(function0, view);
    }

    public static /* synthetic */ Unit z(OperateItem operateItem, b0 b02) {
        return b0.C(operateItem, b02);
    }

    public void B(BaseViewHolder arrayList, OperateItem object) {
        b0$b b0$b;
        Object object2;
        int n8;
        Intrinsics.h(arrayList, "helper");
        Intrinsics.h(object, "item");
        int n9 = R$id.main_operation_movie_rank_title;
        Object object3 = (TextView)((BaseViewHolder)((Object)arrayList)).getView(n9);
        Object object4 = ((OperateItem)object).getTitle();
        ((TextView)object3).setText((CharSequence)object4);
        int n10 = R$id.main_operation_movie_more_text;
        object4 = (TextView)((BaseViewHolder)((Object)arrayList)).getView(n10);
        Object object5 = ((OperateItem)object).getDeepLink();
        if (object5 != null && (n8 = object5.length()) != 0) {
            object5 = new y((OperateItem)object, this);
            c.k((View)object4);
            object2 = new z((Function0)object5);
            ((View)object3).setOnClickListener((View.OnClickListener)object2);
            object3 = new a0((Function0)object5);
            ((View)object4).setOnClickListener((View.OnClickListener)object3);
            this.F((OperateItem)object);
        } else {
            c.h((View)object4);
        }
        n9 = R$id.main_operation_movie_rank_recycler;
        arrayList = (RecyclerView)((BaseViewHolder)((Object)arrayList)).getView(n9);
        int n11 = this.e;
        int n12 = this.f;
        int n13 = 1;
        object3 = b0$b;
        object5 = object;
        b0$b = new b0$b(0, (OperateItem)object, n11, n12 != 0, n13, null);
        ((RecyclerView)((Object)arrayList)).setAdapter(b0$b);
        object4 = this.k();
        n8 = 0;
        object5 = null;
        object3 = new LinearLayoutManager((Context)object4, 0, false);
        ((RecyclerView$m)object3).setItemPrefetchEnabled(true);
        ((RecyclerView)((Object)arrayList)).setLayoutManager((RecyclerView$m)object3);
        n9 = this.f ? 1 : 0;
        n10 = 0;
        object4 = null;
        if (n9 == 0) {
            ((RecyclerView)((Object)arrayList)).setOnFlingListener(null);
            object3 = new n();
            ((r)object3).attachToRecyclerView((RecyclerView)((Object)arrayList));
        }
        arrayList = new ArrayList<Object>();
        if ((object = ((OperateItem)object).getSubjects()) != null) {
            n9 = RangesKt.i(object.size(), 9);
            n11 = 0;
            object2 = null;
            while (n8 < n9) {
                Object object6;
                Object object7;
                if (object2 == null) {
                    n12 = n8 / 3;
                    object7 = n12;
                    object6 = new Object();
                    object2 = new b0$a((Integer)object7, (List)object6);
                }
                object7 = ((b0$a)object2).b();
                object6 = object.get(n8);
                object7.add(object6);
                object7 = ((b0$a)object2).b();
                n12 = object7.size();
                n13 = 3;
                if (n12 == n13) {
                    arrayList.add(object2);
                    n11 = 0;
                    object2 = null;
                }
                ++n8;
            }
            b0$b.n1(arrayList);
        }
    }

    public int l() {
        return PostItemType.RANKING_LIST_MUSIC.ordinal();
    }

    public int m() {
        return R$layout.post_list_item_op_movie_rank;
    }
}

