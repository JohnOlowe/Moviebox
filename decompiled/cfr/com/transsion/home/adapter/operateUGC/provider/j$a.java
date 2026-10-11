/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import ak.k;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.operateUGC.provider.i;
import com.transsion.home.bean.FilterItem;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.Cover;
import ej.f;
import ej.f$a;
import ej.f$b;
import il.b;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

public final class j$a
extends BaseQuickAdapter {
    public static final int H = 8;
    private final Integer F;
    private final OperateItem G;

    public j$a(Integer n8, OperateItem operateItem) {
        Intrinsics.h(operateItem, "operateItem");
        int n9 = R$layout.item_ugc_education_filter;
        super(n9, null, 2, null);
        this.F = n8;
        this.G = operateItem;
    }

    public static /* synthetic */ void B1(FilterItem filterItem, j$a j$a, BaseViewHolder baseViewHolder, View view) {
        j$a.D1(filterItem, j$a, baseViewHolder, view);
    }

    private static final void D1(FilterItem filterItem, j$a j$a, BaseViewHolder baseViewHolder, View object) {
        object = filterItem.getDeepLink();
        if (object != null) {
            int n8 = 1;
            k.h((String)object, null, n8, null);
        }
        int n9 = baseViewHolder.getLayoutPosition();
        j$a.F1(filterItem, n9);
    }

    private final void E1(FilterItem object, int n8) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        Object object2 = "module_name";
        String string2 = "item";
        hashMap.put((String)object2, string2);
        if (object == null || (object = ((FilterItem)object).getTitle()) == null) {
            object = "";
        }
        hashMap.put("title", object);
        Object object3 = String.valueOf(n8);
        hashMap.put("position", object3);
        b.a(this.G, hashMap);
        object = hj.i.a;
        object3 = SubTabFragment.u;
        object2 = this.F;
        int n9 = object2 != null ? (Integer)object2 : 1;
        object3 = ((SubTabFragment$a)object3).a(n9);
        ((hj.i)object).D((String)object3, hashMap);
    }

    private final void F1(FilterItem object, int n8) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        Object object2 = "module_name";
        String string2 = "item";
        hashMap.put((String)object2, string2);
        if (object == null || (object = ((FilterItem)object).getTitle()) == null) {
            object = "";
        }
        hashMap.put("title", object);
        Object object3 = String.valueOf(n8);
        hashMap.put("position", object3);
        b.a(this.G, hashMap);
        object = hj.i.a;
        object3 = SubTabFragment.u;
        object2 = this.F;
        int n9 = object2 != null ? (Integer)object2 : 1;
        object3 = ((SubTabFragment$a)object3).a(n9);
        ((hj.i)object).p((String)object3, hashMap);
    }

    protected void C1(BaseViewHolder baseViewHolder, FilterItem filterItem) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(filterItem, "item");
        int n8 = R$id.tv_op_ugc_item_filter;
        Object object = filterItem.getTitle();
        baseViewHolder.setText(n8, (CharSequence)object);
        Object object2 = f.a;
        object = this.getContext();
        object2 = ((f$a)object2).m((Context)object);
        object = filterItem.getImage();
        Object object3 = "";
        if (object == null || (object = ((Cover)object).getUrl()) == null) {
            object = object3;
        }
        object2 = ((f$b)object2).g((String)object);
        object = filterItem.getImage();
        if (object != null && (object = ((Cover)object).getThumbnail()) != null) {
            object3 = object;
        }
        object2 = ((f$b)object2).l((String)object3);
        int n9 = a0.a(32.0f);
        object2 = ((f$b)object2).m(n9);
        n9 = R$id.iv_op_ugc_item_filter;
        object = (ImageView)baseViewHolder.getView(n9);
        ((f$b)object2).d((ImageView)object);
        object2 = baseViewHolder.itemView;
        object = new i(filterItem, this, baseViewHolder);
        ((View)object2).setOnClickListener((View.OnClickListener)object);
        int n10 = baseViewHolder.getLayoutPosition();
        this.E1(filterItem, n10);
    }
}

