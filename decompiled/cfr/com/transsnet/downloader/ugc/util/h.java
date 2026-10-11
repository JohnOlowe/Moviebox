/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.util;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baseui.util.c;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.ugc.util.UGCDownloadResolutionBean;
import com.transsnet.downloader.ugc.util.f;
import com.transsnet.downloader.ugc.util.g;
import dk.a;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p6.d;
import py.d1;

public abstract class h {
    public static /* synthetic */ void a(PopupWindow popupWindow, Function1 function1, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        h.c(popupWindow, function1, baseQuickAdapter, view, n8);
    }

    public static final void b(View view, List object, Function1 function1) {
        Intrinsics.h(view, "<this>");
        Intrinsics.h(object, "dataList");
        Intrinsics.h(function1, "itemClickCallback");
        Object object2 = view.getContext();
        Object object3 = LayoutInflater.from((Context)object2);
        int n8 = R$layout.ugc_layout_resolution_pop;
        object3 = ((LayoutInflater)object3).inflate(n8, null);
        int n9 = -2;
        boolean bl = true;
        PopupWindow popupWindow = new PopupWindow((View)object3, n9, n9, bl);
        object3 = d1.a((View)object3);
        Intrinsics.g(object3, "bind(...)");
        RecyclerView recyclerView = ((d1)object3).b;
        NpaLinearLayoutManager npaLinearLayoutManager = new NpaLinearLayoutManager((Context)object2, bl ? 1 : 0, false);
        recyclerView.setLayoutManager(npaLinearLayoutManager);
        object2 = ((d1)object3).b;
        object3 = new f((List)object);
        object = new g(popupWindow, function1);
        ((BaseQuickAdapter)object3).w1((d)object);
        ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object3);
        popupWindow.setOutsideTouchable(bl);
        int n10 = a.b(140);
        int n11 = view.getWidth() - n10;
        n10 = a.b(4);
        popupWindow.showAsDropDown(view, n11, n10, 0);
    }

    private static final void c(PopupWindow popupWindow, Function1 function1, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(view, "view");
        c c9 = c.a;
        int n9 = view.getId();
        long l8 = 1000L;
        n9 = c9.a(n9, l8) ? 1 : 0;
        if (n9 != 0) {
            return;
        }
        n9 = (object = ((BaseQuickAdapter)object).getItem(n8)) instanceof UGCDownloadResolutionBean;
        if ((object = n9 != 0 ? (UGCDownloadResolutionBean)object : null) != null) {
            function1.invoke(object);
        }
        popupWindow.dismiss();
    }
}

