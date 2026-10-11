/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import ak.g;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baseui.R$drawable;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.me.adapter.HistoryMineItemProvider$convert$2$1;
import com.transsion.usercenter.me.adapter.HistoryMineItemProvider$convert$2$2;
import com.transsion.usercenter.me.adapter.c;
import com.transsion.usercenter.me.adapter.d;
import com.transsion.usercenter.me.adapter.e;
import com.transsion.usercenter.me.adapter.o;
import com.transsion.usercenter.me.adapter.p;
import com.transsion.usercenter.me.u;
import com.transsion.usercenter.profile.bean.MeHistoryInfo;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import dk.a;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class HistoryMineItemProvider
extends BaseItemProvider {
    private final o e;
    private final Lazy f;

    public HistoryMineItemProvider() {
        this(null, 1, null);
    }

    public HistoryMineItemProvider(o object) {
        this.e = object;
        object = new e();
        this.f = object = LazyKt.b((Function0)object);
    }

    public /* synthetic */ HistoryMineItemProvider(o o8, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            o8 = null;
        }
        this(o8);
    }

    public static /* synthetic */ p A() {
        return HistoryMineItemProvider.G();
    }

    private static final Unit C(BaseViewHolder object, HistoryMineItemProvider historyMineItemProvider, MeItemInfo meItemInfo, View object2) {
        Intrinsics.h(object2, "it");
        u.a.b("history");
        object2 = TheRouter.c("/download/play_history");
        object = ((RecyclerView$b0)object).itemView.getContext();
        int n8 = 2;
        Navigator.x((Navigator)object2, (Context)object, null, n8, null);
        object = historyMineItemProvider.e;
        if (object != null && (object = ((o)object).Q1()) != null) {
            object.invoke(meItemInfo);
        }
        return Unit.a;
    }

    private static final void D(HistoryMineItemProvider object, BaseQuickAdapter object2, View view, int n8) {
        Intrinsics.h(object2, "adapter");
        Intrinsics.h(view, "view");
        object2 = ((HistoryMineItemProvider)object).E().getItem(n8);
        n8 = object2 instanceof VideoDetailPlayBean;
        String string2 = null;
        if (n8 != 0) {
            Object object3 = g.a;
            n8 = ((g)object3).b() ? 1 : 0;
            if (n8 != 0) {
                object = y0.c();
                n0 n02 = o0.a((CoroutineContext)object);
                HistoryMineItemProvider$convert$2$1 historyMineItemProvider$convert$2$1 = new HistoryMineItemProvider$convert$2$1(object2, null);
                int n9 = 3;
                i.d(n02, null, null, historyMineItemProvider$convert$2$1, n9, null);
            } else {
                object2 = (VideoDetailPlayBean)object2;
                object3 = ((VideoDetailPlayBean)object2).getSubjectType();
                string2 = ((VideoDetailPlayBean)object2).getSubjectId();
                object2 = ((VideoDetailPlayBean)object2).getOps();
                super.F(view, (Integer)object3, string2, (String)object2);
            }
        } else {
            boolean bl = object2 instanceof UGCVideoDetailPlayBean;
            if (bl) {
                object = y0.c();
                n0 n03 = o0.a((CoroutineContext)object);
                HistoryMineItemProvider$convert$2$2 historyMineItemProvider$convert$2$2 = new HistoryMineItemProvider$convert$2$2(object2, null);
                int n10 = 3;
                i.d(n03, null, null, historyMineItemProvider$convert$2$2, n10, null);
            }
        }
    }

    private final p E() {
        return (p)this.f.getValue();
    }

    private final void F(View object, Integer object2, String string2, String string3) {
        int n8;
        Navigator navigator = TheRouter.c("/movie/detail");
        if (object2 != null) {
            n8 = (Integer)object2;
        } else {
            object2 = SubjectType.MOVIE;
            n8 = ((SubjectType)((Object)object2)).getValue();
        }
        object2 = navigator.F("subject_type", n8).K("id", string2).K("ops", string3).K("module_name", "profiledetail");
        object = ((View)object).getContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }

    private static final p G() {
        p p8 = new p();
        return p8;
    }

    public static /* synthetic */ Unit y(BaseViewHolder baseViewHolder, HistoryMineItemProvider historyMineItemProvider, MeItemInfo meItemInfo, View view) {
        return HistoryMineItemProvider.C(baseViewHolder, historyMineItemProvider, meItemInfo, view);
    }

    public static /* synthetic */ void z(HistoryMineItemProvider historyMineItemProvider, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        HistoryMineItemProvider.D(historyMineItemProvider, baseQuickAdapter, view, n8);
    }

    public void B(BaseViewHolder object, MeItemInfo object2) {
        int n8;
        Intrinsics.h(object, "helper");
        Intrinsics.h(object2, "item");
        Object object3 = ((MeItemInfo)object2).getData();
        int n9 = object3 instanceof MeHistoryInfo;
        Object object4 = null;
        if (n9 != 0) {
            object3 = (MeHistoryInfo)object3;
        } else {
            n8 = 0;
            object3 = null;
        }
        if (object3 == null) {
            return;
        }
        Object object5 = ((RecyclerView$b0)object).itemView;
        Intrinsics.g(object5, "itemView");
        c c9 = new c((BaseViewHolder)object, this, (MeItemInfo)object2);
        int n10 = 1;
        long l8 = 0L;
        jg.c.c((View)object5, l8, c9, n10, null);
        int n11 = R$id.historyRv;
        object2 = (RecyclerView)((BaseViewHolder)object).getView(n11);
        object5 = this.k();
        Object object6 = new LinearLayoutManager((Context)object5, 0, false);
        ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object6);
        object6 = this.E();
        ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object6);
        object6 = this.E();
        object5 = new d(this);
        ((BaseQuickAdapter)object6).w1((p6.d)object5);
        object6 = this.E();
        object5 = ((MeHistoryInfo)object3).getList();
        ((BaseQuickAdapter)object6).n1((Collection)object5);
        object3 = ((MeHistoryInfo)object3).getList();
        if (object3 != null && (n8 = object3.isEmpty()) == 0) {
            n8 = 0;
            object3 = null;
        } else {
            n8 = 1;
        }
        n9 = 8;
        if (n8 == 0) {
            n8 = 0;
            object3 = null;
        } else {
            n8 = n9;
        }
        ((View)object2).setVisibility(n8);
        n11 = R$id.divider;
        ((BaseViewHolder)object).getView(n11).setVisibility(0);
        n11 = R$id.bgView;
        object2 = ((BaseViewHolder)object).getView(n11);
        n8 = R$drawable.bg_radius_top_6_color_white_6p;
        ((View)object2).setBackgroundResource(n8);
        object = ((RecyclerView$b0)object).itemView.getLayoutParams();
        n11 = object instanceof ViewGroup.MarginLayoutParams;
        if (n11 != 0) {
            object4 = object;
            object4 = (ViewGroup.MarginLayoutParams)object;
        }
        if (object4 != null) {
            int n12;
            ((ViewGroup.MarginLayoutParams)object4).topMargin = n12 = dk.a.b(n9);
        }
    }

    public int l() {
        return 4;
    }

    public int m() {
        return R$layout.mine_item_history_layout;
    }
}

