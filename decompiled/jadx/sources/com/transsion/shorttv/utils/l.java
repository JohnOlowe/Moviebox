package com.transsion.shorttv.utils;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.base.widget.NpaLinearLayoutManager;
import ds.d;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.l0;
import yr.a;

/* compiled from: source */
public abstract class l {

    /* renamed from: a  reason: collision with root package name */
    private static final List f65869a = CollectionsKt.q(new ShortTvVideoCtrBean(0.5f, "0.5x"), new ShortTvVideoCtrBean(0.75f, "0.75x"), new ShortTvVideoCtrBean(1.0f, "1x"), new ShortTvVideoCtrBean(1.25f, "1.25x"), new ShortTvVideoCtrBean(1.5f, "1.5x"), new ShortTvVideoCtrBean(1.75f, "1.75x"), new ShortTvVideoCtrBean(2.0f, "2x"));

    public static final List b() {
        return f65869a;
    }

    public static final void c(View view, List list, Function1 function1) {
        Intrinsics.h(view, "<this>");
        Intrinsics.h(list, "dataList");
        Intrinsics.h(function1, "itemClickCallback");
        Context context = view.getContext();
        View inflate = LayoutInflater.from(context).inflate(R$layout.short_tv_layout_video_pop, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(inflate, -2, -2, true);
        l0 a11 = l0.a(inflate);
        Intrinsics.g(a11, "bind(...)");
        a11.f75867b.setLayoutManager(new NpaLinearLayoutManager(context, 1, false));
        RecyclerView recyclerView = a11.f75867b;
        j jVar = new j(list);
        jVar.w1(new k(popupWindow, function1));
        recyclerView.setAdapter(jVar);
        popupWindow.setOutsideTouchable(true);
        int a12 = (a.a(38) * list.size()) + a.a(4);
        popupWindow.showAsDropDown(view, (view.getWidth() - a.a(80)) / 2, (-view.getHeight()) - a12, 1);
    }

    /* access modifiers changed from: private */
    public static final void d(PopupWindow popupWindow, Function1 function1, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        ShortTvVideoCtrBean shortTvVideoCtrBean;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!d.f72915a.a(view.getId(), 1000)) {
            Object item = baseQuickAdapter.getItem(i11);
            if (item instanceof ShortTvVideoCtrBean) {
                shortTvVideoCtrBean = (ShortTvVideoCtrBean) item;
            } else {
                shortTvVideoCtrBean = null;
            }
            if (shortTvVideoCtrBean != null) {
                function1.invoke(shortTvVideoCtrBean);
            }
            popupWindow.dismiss();
        }
    }
}
