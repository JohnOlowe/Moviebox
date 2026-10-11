/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import ak.k;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.n;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baselib.helper.a;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.operateUGC.provider.q;
import com.transsion.home.adapter.operateUGC.provider.r;
import com.transsion.home.adapter.operateUGC.provider.s$a;
import com.transsion.home.adapter.operateUGC.provider.s$b;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.PostItemType;
import il.b;
import java.util.ArrayList;
import java.util.HashMap;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class s
extends BaseItemProvider {
    private final int e;

    public s(int n8) {
        this.e = n8;
    }

    private static final void B(OperateItem operateItem, s s8, View object) {
        object = operateItem.getDeepLink();
        if (object != null) {
            String string2 = operateItem.getTitle();
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "&filmListTitle=";
            stringBuilder.append(string3);
            stringBuilder.append(string2);
            string2 = stringBuilder.toString();
            k.g((String)object, string2);
        }
        s8.E(operateItem);
    }

    private static final void C(OperateItem operateItem, s s8, View object) {
        object = operateItem.getDeepLink();
        if (object != null) {
            String string2 = operateItem.getTitle();
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "&filmListTitle=";
            stringBuilder.append(string3);
            stringBuilder.append(string2);
            string2 = stringBuilder.toString();
            k.g((String)object, string2);
        }
        s8.E(operateItem);
    }

    private final void D(OperateItem object) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        String string2 = "all";
        hashMap.put("module_name", string2);
        Object object2 = this.g();
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            int n8 = object2.indexOf(object);
            object2 = n8;
        } else {
            boolean bl = false;
            object2 = null;
        }
        object2 = String.valueOf(object2);
        string2 = "position";
        hashMap.put(string2, object2);
        object2 = ((OperateItem)object).getTitle();
        if (object2 == null) {
            object2 = "";
        }
        hashMap.put("title", object2);
        object2 = String.valueOf(this.e);
        hashMap.put("tabId", object2);
        b.a((OperateItem)object, hashMap);
        object = com.transsion.baselib.helper.a.a;
        object2 = SubTabFragment.u;
        int n9 = this.e;
        object2 = ((SubTabFragment$a)object2).a(n9);
        ((a)object).e((String)object2, hashMap);
    }

    private final void E(OperateItem object) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        String string2 = "all";
        hashMap.put("module_name", string2);
        Object object2 = this.g();
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            int n8 = object2.indexOf(object);
            object2 = n8;
        } else {
            boolean bl = false;
            object2 = null;
        }
        object2 = String.valueOf(object2);
        string2 = "position";
        hashMap.put(string2, object2);
        object2 = ((OperateItem)object).getTitle();
        if (object2 == null) {
            object2 = "";
        }
        hashMap.put("title", object2);
        object2 = String.valueOf(this.e);
        hashMap.put("tabId", object2);
        b.a((OperateItem)object, hashMap);
        object = com.transsion.baselib.helper.a.a;
        object2 = SubTabFragment.u;
        int n9 = this.e;
        object2 = ((SubTabFragment$a)object2).a(n9);
        ((a)object).f((String)object2, hashMap);
    }

    public static /* synthetic */ void y(OperateItem operateItem, s s8, View view) {
        s.B(operateItem, s8, view);
    }

    public static /* synthetic */ void z(OperateItem operateItem, s s8, View view) {
        s.C(operateItem, s8, view);
    }

    public void A(BaseViewHolder arrayList, OperateItem object) {
        s$b s$b;
        int n8;
        Intrinsics.h(arrayList, "helper");
        Intrinsics.h(object, "item");
        int n9 = R$id.provider_ugc_common_title;
        Object object2 = (TextView)((BaseViewHolder)((Object)arrayList)).getView(n9);
        Object object3 = ((OperateItem)object).getTitle();
        ((TextView)object2).setText((CharSequence)object3);
        int n10 = R$id.provider_ugc_common_more_text;
        object3 = (TextView)((BaseViewHolder)((Object)arrayList)).getView(n10);
        Object object4 = ((OperateItem)object).getDeepLink();
        if (object4 != null && (n8 = object4.length()) != 0) {
            c.k((View)object3);
            object4 = new q((OperateItem)object, this);
            ((View)object2).setOnClickListener((View.OnClickListener)object4);
            object2 = new r((OperateItem)object, this);
            ((View)object3).setOnClickListener((View.OnClickListener)object2);
            this.D((OperateItem)object);
        } else {
            c.h((View)object3);
        }
        n9 = R$id.provider_ugc_common_recycler;
        arrayList = (RecyclerView)((BaseViewHolder)((Object)arrayList)).getView(n9);
        int n11 = this.e;
        int n12 = 1;
        int n13 = 0;
        ArrayList arrayList2 = null;
        object2 = s$b;
        object4 = object;
        s$b = new s$b(0, (OperateItem)object, n11, n12, null);
        ((RecyclerView)((Object)arrayList)).setAdapter(s$b);
        object3 = this.k();
        object4 = null;
        object2 = new LinearLayoutManager((Context)object3, 0, false);
        n10 = 1;
        ((RecyclerView$m)object2).setItemPrefetchEnabled(n10 != 0);
        ((RecyclerView)((Object)arrayList)).setLayoutManager((RecyclerView$m)object2);
        n9 = 0;
        object2 = null;
        ((RecyclerView)((Object)arrayList)).setOnFlingListener(null);
        object3 = new n();
        ((androidx.recyclerview.widget.r)object3).attachToRecyclerView((RecyclerView)((Object)arrayList));
        arrayList = new ArrayList<s$a>();
        object = ((OperateItem)object).getContentList();
        if (object != null) {
            n10 = RangesKt.i(object.size(), 9);
            n11 = 0;
            s$a s$a = null;
            for (n8 = 0; n8 < n10; ++n8) {
                Object object5;
                if (s$a == null) {
                    n12 = n8 / 3;
                    object5 = n12;
                    arrayList2 = new ArrayList();
                    s$a = new s$a((Integer)object5, arrayList2);
                }
                object5 = s$a.a();
                arrayList2 = (ArrayList)object.get(n8);
                object5.add(arrayList2);
                object5 = s$a.a();
                n12 = object5.size();
                n13 = 3;
                if (n12 != n13) continue;
                arrayList.add(s$a);
                n11 = 0;
                s$a = null;
            }
            s$b.n1(arrayList);
        }
    }

    public int l() {
        return PostItemType.UGC_MUSIC_RANK.ordinal();
    }

    public int m() {
        return R$layout.provider_ugc_op_common;
    }
}

