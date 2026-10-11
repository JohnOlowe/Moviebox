/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.view.FlowLayout;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.operateUGC.provider.k;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import hj.i;
import il.b;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class l
extends BaseItemProvider {
    private final Integer e;

    public l(Integer n8) {
        this.e = n8;
    }

    private static final void A(l object, UGCVideoHashTag object2, OperateItem object3, FlowLayout object4, View view, View view2) {
        int n8 = ((ViewGroup)object4).indexOfChild(view);
        ((l)object).C((UGCVideoHashTag)object2, (OperateItem)object3, n8);
        object2 = ((UGCVideoHashTag)object2).getDeepLink();
        if (object2 != null) {
            object = ((l)object).e;
            object3 = new StringBuilder();
            object4 = "&tabId=";
            ((StringBuilder)object3).append((String)object4);
            ((StringBuilder)object3).append(object);
            object = ((StringBuilder)object3).toString();
            ak.k.g((String)object2, (String)object);
        }
    }

    private final void B(UGCVideoHashTag object, OperateItem object2, int n8) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        String string2 = "module_name";
        String string3 = "item";
        hashMap.put(string2, string3);
        if (object == null || (object = ((UGCVideoHashTag)object).getTitle()) == null) {
            object = "";
        }
        string2 = "title";
        hashMap.put(string2, object);
        Object object3 = String.valueOf(n8);
        hashMap.put("position", object3);
        b.a((OperateItem)object2, hashMap);
        object = i.a;
        object2 = SubTabFragment.u;
        object3 = this.e;
        n8 = object3 != null ? (Integer)object3 : 1;
        object2 = ((SubTabFragment$a)object2).a(n8);
        ((i)object).D((String)object2, hashMap);
    }

    private final void C(UGCVideoHashTag object, OperateItem object2, int n8) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        String string2 = "module_name";
        String string3 = "item";
        hashMap.put(string2, string3);
        if (object == null || (object = ((UGCVideoHashTag)object).getTitle()) == null) {
            object = "";
        }
        string2 = "title";
        hashMap.put(string2, object);
        Object object3 = String.valueOf(n8);
        hashMap.put("position", object3);
        b.a((OperateItem)object2, hashMap);
        object = i.a;
        object2 = SubTabFragment.u;
        object3 = this.e;
        n8 = object3 != null ? (Integer)object3 : 1;
        object2 = ((SubTabFragment$a)object2).a(n8);
        ((i)object).p((String)object2, hashMap);
    }

    public static /* synthetic */ void y(l l8, UGCVideoHashTag uGCVideoHashTag, OperateItem operateItem, FlowLayout flowLayout, View view, View view2) {
        l.A(l8, uGCVideoHashTag, operateItem, flowLayout, view, view2);
    }

    public int l() {
        return PostItemType.HASH_TAG.ordinal();
    }

    public int m() {
        return R$layout.provider_ugc_op_hashtag;
    }

    public void z(BaseViewHolder object, OperateItem operateItem) {
        Intrinsics.h(object, "helper");
        Object object2 = "item";
        Intrinsics.h(operateItem, (String)object2);
        int n8 = R$id.tv_op_ugc_hashtag_title;
        Object object3 = operateItem.getTitle();
        if (object3 == null) {
            object3 = "";
        }
        ((BaseViewHolder)object).setText(n8, (CharSequence)object3);
        n8 = R$id.fl_op_ugc_hashtag_layout;
        object = (FlowLayout)((BaseViewHolder)object).getView(n8);
        ((ViewGroup)object).removeAllViews();
        LayoutInflater layoutInflater = LayoutInflater.from(this.k());
        object2 = operateItem.getHashtagList();
        if (object2 == null) {
            object2 = CollectionsKt.l();
        }
        Iterator iterator = object2.iterator();
        while ((n8 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
            k k8;
            Object object4 = object2 = iterator.next();
            object4 = (UGCVideoHashTag)object2;
            n8 = R$layout.item_hashtag_chip;
            View view = layoutInflater.inflate(n8, (ViewGroup)object, false);
            n8 = R$id.hashtag_chip_text;
            object2 = (GradientTextView)view.findViewById(n8);
            object3 = ((UGCVideoHashTag)object4).getTitle();
            if (object3 == null) {
                object3 = ((UGCVideoHashTag)object4).getTag();
            }
            ((TextView)object2).setText((CharSequence)object3);
            object2 = k8;
            object3 = this;
            k8 = new k(this, (UGCVideoHashTag)object4, operateItem, (FlowLayout)object, view);
            view.setOnClickListener(k8);
            ((ViewGroup)object).addView(view);
            n8 = ((ViewGroup)object).indexOfChild(view);
            this.B((UGCVideoHashTag)object4, operateItem, n8);
        }
    }
}

