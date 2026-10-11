/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.baselib.helper.a;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.provider.b0$a;
import com.transsion.home.adapter.suboperate.provider.c0;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import ej.f;
import ej.f$b;
import il.b;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rl.h;

public final class b0$b
extends BaseQuickAdapter {
    public static final int I = 8;
    private final OperateItem F;
    private final int G;
    private final boolean H;

    public b0$b(int n8, OperateItem operateItem, int n9, boolean bl) {
        Intrinsics.h(operateItem, "operateItem");
        super(n8, null, 2, null);
        this.F = operateItem;
        this.G = n9;
        this.H = bl;
    }

    public /* synthetic */ b0$b(int n8, OperateItem operateItem, int n9, boolean bl, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n10 &= 1) != 0) {
            n8 = R$layout.item_provider_ranklist;
        }
        this(n8, operateItem, n9, bl);
    }

    public static /* synthetic */ void B1(Subject subject, b0$b b0$b, b0$a b0$a, int n8, View view) {
        b0$b.D1(subject, b0$b, b0$a, n8, view);
    }

    private static final void D1(Subject subject, b0$b b0$b, b0$a b0$a, int n8, View view) {
        h.f(subject, "opt_ranking_list");
        b0$b.H1(b0$a, n8);
    }

    private final View E1(Context object, Subject object2, ViewGroup view, int n8) {
        Object object3 = LayoutInflater.from((Context)object);
        int n9 = R$layout.item_provider_music_rank_item;
        view = ((LayoutInflater)object3).inflate(n9, (ViewGroup)view, false);
        int n10 = R$id.ivCover;
        object3 = view.findViewById(n10);
        Intrinsics.g(object3, "findViewById(...)");
        object3 = (ShapeableImageView)object3;
        object = f.a.m((Context)object);
        Object object4 = ((Subject)object2).getCover();
        if (object4 == null || (object4 = ((Cover)object4).getUrl()) == null) {
            object4 = "";
        }
        ((f$b)object).g((String)object4).d((ImageView)object3);
        int n11 = R$id.tvTitle;
        object = (TextView)view.findViewById(n11);
        object2 = ((Subject)object2).getTitle();
        ((TextView)object).setText((CharSequence)object2);
        n11 = R$id.tvRankNum;
        object = (TextView)view.findViewById(n11);
        object2 = String.valueOf(n8 + 1);
        ((TextView)object).setText((CharSequence)object2);
        Intrinsics.e(view);
        return view;
    }

    private final int F1() {
        int n8 = y.e();
        int n9 = dk.a.b(68);
        n8 -= n9;
        n9 = this.H ? 1 : 0;
        n9 = n9 != 0 ? 2 : 1;
        return n8 / n9;
    }

    private final void G1(b0$a object, int n8) {
        object = (Subject)((b0$a)object).b().get(n8);
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("event_type", "browse_music_rank_list_item");
        Object object2 = String.valueOf(n8);
        hashMap.put("sequence", (String)object2);
        object2 = String.valueOf(this.G);
        hashMap.put("tabId", (String)object2);
        b.a(this.F, hashMap);
        b.e((Subject)object, hashMap);
        object = a.a;
        object2 = SubTabFragment.u;
        int n9 = this.G;
        object2 = ((SubTabFragment$a)object2).a(n9);
        ((a)object).e((String)object2, hashMap);
    }

    private final void H1(b0$a object, int n8) {
        object = (Subject)((b0$a)object).b().get(n8);
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("event_type", "click_music_rank_list_item");
        Object object2 = String.valueOf(n8);
        hashMap.put("sequence", (String)object2);
        object2 = String.valueOf(this.G);
        hashMap.put("tabId", (String)object2);
        b.a(this.F, hashMap);
        b.e((Subject)object, hashMap);
        object = a.a;
        object2 = SubTabFragment.u;
        int n9 = this.G;
        object2 = ((SubTabFragment$a)object2).a(n9);
        ((a)object).f((String)object2, hashMap);
    }

    protected void C1(BaseViewHolder object, b0$a b0$a) {
        boolean bl;
        int n8;
        Intrinsics.h(object, "holder");
        Intrinsics.h(b0$a, "item");
        int n9 = R$id.sub_operation_rankinglist_root;
        object = (LinearLayout)((BaseViewHolder)object).getView(n9);
        ((ViewGroup)object).removeAllViews();
        Object object2 = ((View)object).getLayoutParams();
        Intrinsics.f(object2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        object2 = (ViewGroup.MarginLayoutParams)object2;
        ((ViewGroup.MarginLayoutParams)object2).width = n8 = this.F1();
        ((ViewGroup.MarginLayoutParams)object2).rightMargin = n8 = dk.a.b(8);
        ((View)object).setLayoutParams((ViewGroup.LayoutParams)object2);
        n9 = 0;
        ((View)object).setBackground(null);
        object2 = b0$a.a();
        n8 = 0;
        if (object2 != null) {
            n9 = (Integer)object2;
        } else {
            n9 = 0;
            object2 = null;
        }
        Iterator iterator = ((Iterable)b0$a.b()).iterator();
        while (bl = iterator.hasNext()) {
            Object object3 = iterator.next();
            int n10 = n8 + 1;
            if (n8 < 0) {
                CollectionsKt.u();
            }
            object3 = (Subject)object3;
            Object object4 = this.getContext();
            int n11 = n9 * 3 + n8;
            object4 = this.E1((Context)object4, (Subject)object3, (ViewGroup)object, n11);
            ((ViewGroup)object).addView((View)object4);
            c0 c02 = new c0((Subject)object3, this, b0$a, n8);
            ((View)object4).setOnClickListener(c02);
            this.G1(b0$a, n8);
            n8 = n10;
        }
    }
}

