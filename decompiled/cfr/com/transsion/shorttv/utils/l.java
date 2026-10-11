/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.utils;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.base.widget.NpaLinearLayoutManager;
import com.transsion.shorttv.utils.ShortTvVideoCtrBean;
import com.transsion.shorttv.utils.j;
import com.transsion.shorttv.utils.k;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.l0;
import p6.d;
import yr.a;

public abstract class l {
    private static final List a;

    static {
        ShortTvVideoCtrBean shortTvVideoCtrBean = new ShortTvVideoCtrBean(0.5f, "0.5x");
        ShortTvVideoCtrBean shortTvVideoCtrBean2 = new ShortTvVideoCtrBean(0.75f, "0.75x");
        ShortTvVideoCtrBean shortTvVideoCtrBean3 = new ShortTvVideoCtrBean(1.0f, "1x");
        ShortTvVideoCtrBean shortTvVideoCtrBean4 = new ShortTvVideoCtrBean(1.25f, "1.25x");
        ShortTvVideoCtrBean shortTvVideoCtrBean5 = new ShortTvVideoCtrBean(1.5f, "1.5x");
        ShortTvVideoCtrBean shortTvVideoCtrBean6 = new ShortTvVideoCtrBean(1.75f, "1.75x");
        ShortTvVideoCtrBean shortTvVideoCtrBean7 = new ShortTvVideoCtrBean(2.0f, "2x");
        Object[] objectArray = new ShortTvVideoCtrBean[]{shortTvVideoCtrBean, shortTvVideoCtrBean2, shortTvVideoCtrBean3, shortTvVideoCtrBean4, shortTvVideoCtrBean5, shortTvVideoCtrBean6, shortTvVideoCtrBean7};
        a = CollectionsKt.q(objectArray);
    }

    public static /* synthetic */ void a(PopupWindow popupWindow, Function1 function1, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        l.d(popupWindow, function1, baseQuickAdapter, view, n8);
    }

    public static final List b() {
        return a;
    }

    public static final void c(View view, List list2, Function1 function1) {
        Intrinsics.h(view, "<this>");
        Intrinsics.h(list2, "dataList");
        Intrinsics.h(function1, "itemClickCallback");
        Object object = view.getContext();
        Object object2 = LayoutInflater.from((Context)object);
        int n8 = R$layout.short_tv_layout_video_pop;
        object2 = ((LayoutInflater)object2).inflate(n8, null);
        int n9 = -2;
        int n10 = 1;
        PopupWindow popupWindow = new PopupWindow((View)object2, n9, n9, n10 != 0);
        object2 = l0.a((View)object2);
        Intrinsics.g(object2, "bind(...)");
        Object object3 = ((l0)object2).b;
        NpaLinearLayoutManager npaLinearLayoutManager = new NpaLinearLayoutManager((Context)object, n10, false);
        ((RecyclerView)object3).setLayoutManager(npaLinearLayoutManager);
        object = ((l0)object2).b;
        object2 = new j(list2);
        object3 = new k(popupWindow, function1);
        ((BaseQuickAdapter)object2).w1((d)object3);
        ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        popupWindow.setOutsideTouchable(n10 != 0);
        int n11 = yr.a.a(38);
        int n12 = list2.size();
        n11 *= n12;
        n12 = yr.a.a(4);
        n11 += n12;
        n12 = yr.a.a(80);
        int n13 = (view.getWidth() - n12) / 2;
        n12 = -view.getHeight() - n11;
        popupWindow.showAsDropDown(view, n13, n12, n10);
    }

    private static final void d(PopupWindow popupWindow, Function1 function1, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(view, "view");
        ds.d d9 = ds.d.a;
        int n9 = view.getId();
        long l8 = 1000L;
        n9 = d9.a(n9, l8) ? 1 : 0;
        if (n9 != 0) {
            return;
        }
        n9 = (object = ((BaseQuickAdapter)object).getItem(n8)) instanceof ShortTvVideoCtrBean;
        if ((object = n9 != 0 ? (ShortTvVideoCtrBean)object : null) != null) {
            function1.invoke(object);
        }
        popupWindow.dismiss();
    }
}

