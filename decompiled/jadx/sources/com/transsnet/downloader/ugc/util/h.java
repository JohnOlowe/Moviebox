package com.transsnet.downloader.ugc.util;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baseui.util.c;
import com.transsnet.downloader.R$layout;
import dk.a;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import py.d1;

/* compiled from: source */
public abstract class h {
    public static final void b(View view, List list, Function1 function1) {
        Intrinsics.h(view, "<this>");
        Intrinsics.h(list, "dataList");
        Intrinsics.h(function1, "itemClickCallback");
        Context context = view.getContext();
        View inflate = LayoutInflater.from(context).inflate(R$layout.ugc_layout_resolution_pop, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(inflate, -2, -2, true);
        d1 a11 = d1.a(inflate);
        Intrinsics.g(a11, "bind(...)");
        a11.f76382b.setLayoutManager(new NpaLinearLayoutManager(context, 1, false));
        RecyclerView recyclerView = a11.f76382b;
        f fVar = new f(list);
        fVar.w1(new g(popupWindow, function1));
        recyclerView.setAdapter(fVar);
        popupWindow.setOutsideTouchable(true);
        popupWindow.showAsDropDown(view, view.getWidth() - a.b(140), a.b(4), 0);
    }

    /* access modifiers changed from: private */
    public static final void c(PopupWindow popupWindow, Function1 function1, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        UGCDownloadResolutionBean uGCDownloadResolutionBean;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!c.f52699a.a(view.getId(), 1000)) {
            Object item = baseQuickAdapter.getItem(i11);
            if (item instanceof UGCDownloadResolutionBean) {
                uGCDownloadResolutionBean = (UGCDownloadResolutionBean) item;
            } else {
                uGCDownloadResolutionBean = null;
            }
            if (uGCDownloadResolutionBean != null) {
                function1.invoke(uGCDownloadResolutionBean);
            }
            popupWindow.dismiss();
        }
    }
}
