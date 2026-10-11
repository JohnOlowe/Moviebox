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
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.operateUGC.adapter.UGCOptFeedsListAdapter;
import com.transsion.home.adapter.operateUGC.provider.d0;
import com.transsion.home.adapter.operateUGC.provider.e0;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.PostItemType;
import hj.i;
import il.b;
import java.util.Collection;
import java.util.HashMap;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

public final class f0
extends BaseItemProvider {
    private final int e;

    public f0(int n8) {
        this.e = n8;
    }

    private static final void B(f0 f02, OperateItem operateItem, View view) {
        f02.D(operateItem);
    }

    private static final void C(f0 f02, OperateItem operateItem, View view) {
        f02.D(operateItem);
    }

    private final void D(OperateItem object) {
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
        String string2 = "all";
        hashMap.put("module_name", string2);
        object2 = String.valueOf(object2);
        String string3 = "position";
        hashMap.put(string3, (String)object2);
        object2 = ((OperateItem)object).getTitle();
        if (object2 == null) {
            object2 = "";
        }
        hashMap.put("title", (String)object2);
        object2 = String.valueOf(this.e);
        hashMap.put("tabId", (String)object2);
        b.a((OperateItem)object, hashMap);
        object = i.a;
        object2 = SubTabFragment.u;
        n8 = this.e;
        object2 = ((SubTabFragment$a)object2).a(n8);
        ((i)object).p((String)object2, hashMap);
    }

    public static /* synthetic */ void y(f0 f02, OperateItem operateItem, View view) {
        f0.B(f02, operateItem, view);
    }

    public static /* synthetic */ void z(f0 f02, OperateItem operateItem, View view) {
        f0.C(f02, operateItem, view);
    }

    public void A(BaseViewHolder hashMap, OperateItem object) {
        int n8;
        Intrinsics.h(hashMap, "helper");
        Intrinsics.h(object, "item");
        int n9 = R$id.provider_ugc_common_title;
        Object object2 = (TextView)((BaseViewHolder)((Object)hashMap)).getView(n9);
        Object object3 = ((OperateItem)object).getTitle();
        ((TextView)object2).setText((CharSequence)object3);
        int n10 = R$id.provider_ugc_common_more_text;
        object3 = (TextView)((BaseViewHolder)((Object)hashMap)).getView(n10);
        Object object4 = ((OperateItem)object).getDeepLink();
        if (object4 != null && (n8 = object4.length()) != 0) {
            c.k((View)object3);
            object4 = new d0(this, (OperateItem)object);
            ((View)object2).setOnClickListener((View.OnClickListener)object4);
            object2 = new e0(this, (OperateItem)object);
            ((View)object3).setOnClickListener((View.OnClickListener)object2);
        } else {
            c.h((View)object3);
        }
        n9 = R$id.provider_ugc_common_recycler;
        hashMap = (RecyclerView)((BaseViewHolder)((Object)hashMap)).getView(n9);
        n10 = this.e;
        object2 = new UGCOptFeedsListAdapter((OperateItem)object, n10);
        ((RecyclerView)((Object)hashMap)).setAdapter((RecyclerView$Adapter)object2);
        object4 = this.k();
        int n11 = 1;
        object3 = new LinearLayoutManager((Context)object4, n11, false);
        ((RecyclerView)((Object)hashMap)).setLayoutManager((RecyclerView$m)object3);
        ((RecyclerView)((Object)hashMap)).setNestedScrollingEnabled(false);
        hashMap = ((OperateItem)object).getContentList();
        ((BaseQuickAdapter)object2).n1((Collection)((Object)hashMap));
        hashMap = new HashMap<String, Object>();
        object3 = "all";
        hashMap.put("module_name", object3);
        object2 = this.g();
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            n9 = object2.indexOf(object);
            object2 = n9;
        } else {
            n9 = 0;
            object2 = null;
        }
        object2 = String.valueOf(object2);
        object3 = "position";
        hashMap.put((String)object3, object2);
        object2 = ((OperateItem)object).getTitle();
        if (object2 == null) {
            object2 = "";
        }
        hashMap.put("title", object2);
        object2 = String.valueOf(this.e);
        hashMap.put("tabId", object2);
        b.a((OperateItem)object, hashMap);
        object = i.a;
        object2 = SubTabFragment.u;
        n10 = this.e;
        object2 = ((SubTabFragment$a)object2).a(n10);
        ((i)object).D((String)object2, hashMap);
    }

    public int l() {
        return PostItemType.UGC_VERTICAL_OPT_LIST.ordinal();
    }

    public int m() {
        return R$layout.provider_ugc_op_common;
    }
}

