/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import ak.g;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baselib.helper.a;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.adapter.SubCustomAdapter;
import com.transsion.home.adapter.suboperate.provider.j;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.CustomData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.PostItemType;
import hj.i;
import hl.d$a;
import ig.f;
import il.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p6.d;

public final class k
extends BaseItemProvider {
    private final int e;
    private final boolean f;

    public k(int n8, boolean bl) {
        this.e = n8;
        this.f = bl;
    }

    private static final void A(OperateItem operateItem, k k8, BaseQuickAdapter object, View object2, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(object, string2);
        Intrinsics.h(object2, string2);
        object = operateItem.getCustomData();
        if (object != null && (object = ((CustomData)object).getItems()) != null && (object = (BannerData)object.get(n8)) != null) {
            object2 = operateItem.getOpId();
            k8.D((BannerData)object, (String)object2);
            k8.C((BannerData)object, n8, operateItem);
        }
    }

    private final void B(OperateItem object) {
        HashMap<String, String> hashMap = g.a;
        boolean bl = ((g)((Object)hashMap)).b();
        Object object2 = "tabId";
        String string2 = "title";
        Object object3 = "";
        if (bl) {
            hashMap = new HashMap<String, String>();
            String string3 = "all";
            hashMap.put("module_name", string3);
            Object object4 = this.g();
            if (object4 != null && (object4 = ((BaseQuickAdapter)object4).getData()) != null) {
                int n8 = CollectionsKt.n0((List)object4, object);
                object4 = n8;
            } else {
                boolean bl2 = false;
                object4 = null;
            }
            object4 = String.valueOf(object4);
            string3 = "position";
            hashMap.put(string3, (String)object4);
            if (object != null && (object4 = ((OperateItem)object).getTitle()) != null) {
                object3 = object4;
            }
            hashMap.put(string2, (String)object3);
            int n9 = this.e;
            string2 = String.valueOf(n9);
            hashMap.put((String)object2, string2);
            if (object != null) {
                b.a((OperateItem)object, hashMap);
            }
            object = i.a;
            object2 = SubTabFragment.u;
            n9 = this.e;
            object2 = ((SubTabFragment$a)object2).a(n9);
            ((i)object).D((String)object2, hashMap);
        } else {
            hashMap = new HashMap<String, String>();
            String string4 = "event_type";
            String string5 = "browse_custom";
            hashMap.put(string4, string5);
            if (object == null || (string4 = ((OperateItem)object).getTitle()) == null) {
                string4 = object3;
            }
            hashMap.put(string2, string4);
            if (object != null && (string2 = ((OperateItem)object).getOpId()) != null) {
                object3 = string2;
            }
            hashMap.put("opId", (String)object3);
            int n10 = this.e;
            string2 = String.valueOf(n10);
            hashMap.put((String)object2, string2);
            if (object != null) {
                b.a((OperateItem)object, hashMap);
            }
            object = com.transsion.baselib.helper.a.a;
            object2 = SubTabFragment.u;
            n10 = this.e;
            object2 = ((SubTabFragment$a)object2).a(n10);
            ((a)object).e((String)object2, hashMap);
        }
    }

    private final void C(BannerData object, int n8, OperateItem operateItem) {
        Object object2 = g.a;
        boolean bl = ((g)object2).b();
        if (bl) {
            object2 = hl.d.c;
            int n9 = this.e;
            ((d$a)object2).b(n9, n8, operateItem, (BannerData)object);
        } else {
            object2 = new Object();
            String string2 = "click_custom_item";
            object2.put("event_type", string2);
            String string3 = "sequence";
            Object object3 = String.valueOf(n8);
            object2.put(string3, object3);
            object3 = operateItem.getCustomData();
            if (object3 != null) {
                n8 = ((CustomData)object3).getRowCount();
                object3 = n8;
            } else {
                n8 = 0;
                object3 = null;
            }
            object3 = String.valueOf(object3);
            object2.put("rowCount", object3);
            n8 = this.e;
            object3 = String.valueOf(n8);
            string3 = "tabId";
            object2.put(string3, object3);
            if (object != null) {
                b.c((BannerData)object, object2);
            }
            b.a(operateItem, object2);
            object = com.transsion.baselib.helper.a.a;
            object3 = SubTabFragment.u;
            int n10 = this.e;
            object3 = ((SubTabFragment$a)object3).a(n10);
            ((a)object).f((String)object3, (Map)object2);
        }
    }

    private final void D(BannerData object, String string2) {
        String string3 = ((BannerData)object).getDeepLink();
        if (string3 != null) {
            object = ((BannerData)object).getOps();
            int n8 = this.e;
            StringBuilder stringBuilder = new StringBuilder();
            String string4 = "&module_name=opt_custom&from_opt_id=";
            stringBuilder.append(string4);
            stringBuilder.append(string2);
            string2 = "&ops=";
            stringBuilder.append(string2);
            stringBuilder.append((String)object);
            stringBuilder.append("&tab_id=");
            stringBuilder.append(n8);
            object = stringBuilder.toString();
            ak.k.g(string3, (String)object);
        }
    }

    public static /* synthetic */ void y(OperateItem operateItem, k k8, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        k.A(operateItem, k8, baseQuickAdapter, view, n8);
    }

    public int l() {
        return PostItemType.CUSTOM_DATA.ordinal();
    }

    public int m() {
        return R$layout.item_sub_operation_variable;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void z(BaseViewHolder object, OperateItem operateItem) {
        SubCustomAdapter subCustomAdapter;
        Intrinsics.h(object, "helper");
        Intrinsics.h(operateItem, "item");
        int n8 = R$id.sub_operation_variable_title;
        Object object2 = (TextView)((BaseViewHolder)object).getView(n8);
        Object object3 = operateItem.getTitle();
        ((TextView)object2).setText((CharSequence)object3);
        n8 = R$id.sub_operation_variable_recycle;
        object = (RecyclerView)((BaseViewHolder)object).getView(n8);
        CustomData customData = operateItem.getCustomData();
        object2 = operateItem.getCustomData();
        if (object2 != null && (object2 = ((CustomData)object2).getItems()) != null) {
            object2 = (BannerData)object2.get(0);
        } else {
            n8 = 0;
            object2 = null;
        }
        Object object4 = object2;
        int n9 = this.e;
        boolean bl = this.f;
        int n10 = 1;
        object2 = subCustomAdapter;
        subCustomAdapter = new SubCustomAdapter(0, operateItem, customData, (BannerData)object4, n9, bl, n10, null);
        ((RecyclerView)object).setAdapter(subCustomAdapter);
        object3 = this.k();
        object2 = new LinearLayoutManager((Context)object3, 0, false);
        boolean bl2 = true;
        ((RecyclerView$m)object2).setItemPrefetchEnabled(bl2);
        ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
        n8 = ((RecyclerView)object).getItemDecorationCount();
        if (n8 == 0) {
            n9 = 2;
            bl = false;
            float f9 = 8.0f;
            customData = null;
            float f10 = 12.0f;
            object3 = object2;
            object2 = new f(f9, 0.0f, f10, n9, null);
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
        }
        object = (object = operateItem.getCustomData()) != null && (object = ((CustomData)object).getItems()) != null ? (Collection)object : new ArrayList();
        subCustomAdapter.n1((Collection)object);
        object = new j(operateItem, this);
        subCustomAdapter.w1((d)object);
        this.B(operateItem);
    }
}

