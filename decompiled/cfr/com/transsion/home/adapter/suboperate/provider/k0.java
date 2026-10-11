/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import ak.k;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baselib.helper.a;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.adapter.n;
import com.transsion.home.adapter.suboperate.provider.j0;
import com.transsion.home.bean.BffCommonOpData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.PostItemType;
import ig.f;
import il.b;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import p6.d;

public final class k0
extends BaseItemProvider {
    private final int e;
    private final boolean f;
    private final int g;

    public k0(int n8, boolean bl) {
        float f9;
        this.e = n8;
        this.f = bl;
        if (bl) {
            n8 = 4;
            f9 = 5.6E-45f;
        } else {
            n8 = 3;
            f9 = 4.2E-45f;
        }
        int n9 = y.e();
        int n10 = y.c();
        int n11 = a0.b(RangesKt.i(n9, n10)) + -12;
        n10 = n8 * 8;
        float f10 = (float)(n11 - n10 + -12) * 1.0f;
        f9 = n8;
        n8 = (int)((float)a0.a(f10 / f9) * 1.39f);
        int n12 = a0.a(26.0f);
        this.g = n8 += n12;
    }

    private static final void A(List list2, k0 k02, OperateItem operateItem, BaseQuickAdapter object, View view, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(object, string2);
        Intrinsics.h(view, string2);
        object = (BffCommonOpData)CollectionsKt.l0(list2, n8);
        if (object == null) {
            return;
        }
        int n9 = list2.size() + -1;
        if (n8 == n9) {
            k02.B(operateItem, (BffCommonOpData)object);
            k02.D((BffCommonOpData)object, n8, operateItem);
        } else {
            k02.B(operateItem, (BffCommonOpData)object);
            k02.D((BffCommonOpData)object, n8, operateItem);
        }
    }

    private final void B(OperateItem object, BffCommonOpData bffCommonOpData) {
        object = bffCommonOpData.getDeepLink();
        if (object != null) {
            int n8 = 1;
            k.h((String)object, null, n8, null);
        }
    }

    private final void C(OperateItem object) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string2 = "browse_post_list";
        hashMap.put("event_type", string2);
        Object object2 = "";
        if (object == null || (string2 = ((OperateItem)object).getTitle()) == null) {
            string2 = object2;
        }
        String string3 = "title";
        hashMap.put(string3, string2);
        if (object != null && (string2 = ((OperateItem)object).getOpId()) != null) {
            object2 = string2;
        }
        hashMap.put("opId", (String)object2);
        int n8 = this.e;
        object2 = String.valueOf(n8);
        string2 = "tabId";
        hashMap.put(string2, (String)object2);
        if (object != null) {
            b.a((OperateItem)object, hashMap);
        }
        object = com.transsion.baselib.helper.a.a;
        object2 = SubTabFragment.u;
        int n9 = this.e;
        object2 = ((SubTabFragment$a)object2).a(n9);
        ((a)object).e((String)object2, hashMap);
    }

    private final void D(BffCommonOpData object, int n8, OperateItem operateItem) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("event_type", "click_post_list_item");
        Object object2 = String.valueOf(n8);
        hashMap.put("sequence", (String)object2);
        object2 = String.valueOf(this.e);
        hashMap.put("tabId", (String)object2);
        b.d((BffCommonOpData)object, hashMap);
        b.a(operateItem, hashMap);
        object = com.transsion.baselib.helper.a.a;
        object2 = SubTabFragment.u;
        int n9 = this.e;
        object2 = ((SubTabFragment$a)object2).a(n9);
        ((a)object).f((String)object2, hashMap);
    }

    public static /* synthetic */ void y(List list2, k0 k02, OperateItem operateItem, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        k0.A(list2, k02, operateItem, baseQuickAdapter, view, n8);
    }

    public int l() {
        return PostItemType.POST_LIST.ordinal();
    }

    public int m() {
        return R$layout.item_sub_operation_variable;
    }

    public void z(BaseViewHolder object, OperateItem operateItem) {
        Object object2;
        Intrinsics.h(object, "helper");
        Intrinsics.h(operateItem, "item");
        List list2 = operateItem.getPostData();
        if (list2 == null) {
            list2 = CollectionsKt.l();
        }
        Object object3 = ((RecyclerView$b0)object).itemView;
        int n8 = list2.isEmpty();
        boolean bl = false;
        if (n8 != 0) {
            n8 = 8;
        } else {
            n8 = 0;
            object2 = null;
        }
        ((View)object3).setVisibility(n8);
        int n9 = list2.isEmpty();
        if (n9 != 0) {
            return;
        }
        n9 = R$id.sub_operation_variable_title;
        object3 = (TextView)((BaseViewHolder)object).getView(n9);
        object2 = operateItem.getTitle();
        ((TextView)object3).setText((CharSequence)object2);
        n9 = R$id.sub_operation_variable_recycle;
        object = (RecyclerView)((BaseViewHolder)object).getView(n9);
        list2 = CollectionsKt.K0(list2, 10);
        n9 = this.g;
        if (n9 > 0) {
            object3 = ((View)object).getLayoutParams();
            ((ViewGroup.LayoutParams)object3).height = n8 = this.g;
            ((View)object).setLayoutParams((ViewGroup.LayoutParams)object3);
        }
        if ((n8 = (object3 = ((View)object).getTag()) instanceof n) != 0) {
            object3 = (n)object3;
        } else {
            n9 = 0;
            object3 = null;
        }
        if (object3 == null) {
            int n10 = this.e;
            boolean bl2 = this.f;
            int n11 = 1;
            Object object4 = object3;
            object3 = new n(0, operateItem, n10, bl2, n11, null);
            object4 = this.k();
            object2 = new LinearLayoutManager((Context)object4, 0, false);
            bl = true;
            ((RecyclerView$m)object2).setItemPrefetchEnabled(bl);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object3);
            ((View)object).setTag(object3);
            n8 = ((RecyclerView)object).getItemDecorationCount();
            if (n8 == 0) {
                n10 = 2;
                bl2 = false;
                float f9 = 8.0f;
                float f10 = 12.0f;
                object2 = new f(f9, 0.0f, f10, n10, null);
                ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
            }
        } else {
            ((n)object3).E1(operateItem);
        }
        object = list2;
        object = list2;
        ((BaseQuickAdapter)object3).n1((Collection)object);
        object = new j0(list2, this, operateItem);
        ((BaseQuickAdapter)object3).w1((d)object);
        this.C(operateItem);
    }
}

