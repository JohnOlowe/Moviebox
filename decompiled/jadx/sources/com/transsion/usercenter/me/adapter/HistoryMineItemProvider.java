package com.transsion.usercenter.me.adapter;

import ak.g;
import android.view.View;
import bg.c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.postdetail.shorttv.widget.ShortTVHistoryView;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.me.u;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class HistoryMineItemProvider extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final o f69047e;

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f69048f;

    public HistoryMineItemProvider() {
        this((o) null, 1, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public static final Unit C(BaseViewHolder baseViewHolder, HistoryMineItemProvider historyMineItemProvider, MeItemInfo meItemInfo, View view) {
        Function1<MeItemInfo, Unit> Q1;
        Intrinsics.h(view, "it");
        u.f69151a.b(ShortTVHistoryView.TYPE_HISTORY);
        Navigator.x(TheRouter.c("/download/play_history"), baseViewHolder.itemView.getContext(), (c) null, 2, (Object) null);
        o oVar = historyMineItemProvider.f69047e;
        if (!(oVar == null || (Q1 = oVar.Q1()) == null)) {
            Q1.invoke(meItemInfo);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void D(HistoryMineItemProvider historyMineItemProvider, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Object item = historyMineItemProvider.E().getItem(i11);
        if (item instanceof VideoDetailPlayBean) {
            if (g.f50097a.b()) {
                t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new HistoryMineItemProvider$convert$2$1(item, (Continuation<? super HistoryMineItemProvider$convert$2$1>) null), 3, (Object) null);
                return;
            }
            VideoDetailPlayBean videoDetailPlayBean = (VideoDetailPlayBean) item;
            historyMineItemProvider.F(view, videoDetailPlayBean.getSubjectType(), videoDetailPlayBean.getSubjectId(), videoDetailPlayBean.getOps());
        } else if (item instanceof UGCVideoDetailPlayBean) {
            t1 unused2 = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new HistoryMineItemProvider$convert$2$2(item, (Continuation<? super HistoryMineItemProvider$convert$2$2>) null), 3, (Object) null);
        }
    }

    private final p E() {
        return (p) this.f69048f.getValue();
    }

    private final void F(View view, Integer num, String str, String str2) {
        int i11;
        Navigator c11 = TheRouter.c("/movie/detail");
        if (num != null) {
            i11 = num.intValue();
        } else {
            i11 = SubjectType.MOVIE.getValue();
        }
        Navigator.x(c11.F("subject_type", i11).K("id", str).K("ops", str2).K("module_name", "profiledetail"), view.getContext(), (c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final p G() {
        return new p();
    }

    /* JADX WARNING: type inference failed for: r10v2, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* renamed from: B */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(com.chad.library.adapter.base.viewholder.BaseViewHolder r10, com.transsion.usercenter.profile.bean.MeItemInfo r11) {
        /*
            r9 = this;
            java.lang.String r0 = "helper"
            kotlin.jvm.internal.Intrinsics.h(r10, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.h(r11, r0)
            java.lang.Object r0 = r11.getData()
            boolean r1 = r0 instanceof com.transsion.usercenter.profile.bean.MeHistoryInfo
            r2 = 0
            if (r1 == 0) goto L_0x0016
            com.transsion.usercenter.profile.bean.MeHistoryInfo r0 = (com.transsion.usercenter.profile.bean.MeHistoryInfo) r0
            goto L_0x0017
        L_0x0016:
            r0 = r2
        L_0x0017:
            if (r0 != 0) goto L_0x001a
            return
        L_0x001a:
            android.view.View r3 = r10.itemView
            java.lang.String r1 = "itemView"
            kotlin.jvm.internal.Intrinsics.g(r3, r1)
            com.transsion.usercenter.me.adapter.c r6 = new com.transsion.usercenter.me.adapter.c
            r6.<init>(r10, r9, r11)
            r7 = 1
            r8 = 0
            r4 = 0
            jg.c.c(r3, r4, r6, r7, r8)
            int r11 = com.transsion.usercenter.R$id.historyRv
            android.view.View r11 = r10.getView(r11)
            androidx.recyclerview.widget.RecyclerView r11 = (androidx.recyclerview.widget.RecyclerView) r11
            androidx.recyclerview.widget.LinearLayoutManager r1 = new androidx.recyclerview.widget.LinearLayoutManager
            android.content.Context r3 = r9.k()
            r4 = 0
            r1.<init>(r3, r4, r4)
            r11.setLayoutManager(r1)
            com.transsion.usercenter.me.adapter.p r1 = r9.E()
            r11.setAdapter(r1)
            com.transsion.usercenter.me.adapter.p r1 = r9.E()
            com.transsion.usercenter.me.adapter.d r3 = new com.transsion.usercenter.me.adapter.d
            r3.<init>(r9)
            r1.w1(r3)
            com.transsion.usercenter.me.adapter.p r1 = r9.E()
            java.util.List r3 = r0.getList()
            java.util.Collection r3 = (java.util.Collection) r3
            r1.n1(r3)
            java.util.List r0 = r0.getList()
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L_0x0073
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0071
            goto L_0x0073
        L_0x0071:
            r0 = r4
            goto L_0x0074
        L_0x0073:
            r0 = 1
        L_0x0074:
            r1 = 8
            if (r0 != 0) goto L_0x007a
            r0 = r4
            goto L_0x007b
        L_0x007a:
            r0 = r1
        L_0x007b:
            r11.setVisibility(r0)
            int r11 = com.transsion.usercenter.R$id.divider
            android.view.View r11 = r10.getView(r11)
            r11.setVisibility(r4)
            int r11 = com.transsion.usercenter.R$id.bgView
            android.view.View r11 = r10.getView(r11)
            int r0 = com.transsion.baseui.R$drawable.bg_radius_top_6_color_white_6p
            r11.setBackgroundResource(r0)
            android.view.View r10 = r10.itemView
            android.view.ViewGroup$LayoutParams r10 = r10.getLayoutParams()
            boolean r11 = r10 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r11 == 0) goto L_0x009f
            r2 = r10
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
        L_0x009f:
            if (r2 == 0) goto L_0x00a7
            int r10 = dk.a.b(r1)
            r2.topMargin = r10
        L_0x00a7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.me.adapter.HistoryMineItemProvider.b(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.transsion.usercenter.profile.bean.MeItemInfo):void");
    }

    public int l() {
        return 4;
    }

    public int m() {
        return R$layout.mine_item_history_layout;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ HistoryMineItemProvider(o oVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : oVar);
    }

    public HistoryMineItemProvider(o oVar) {
        this.f69047e = oVar;
        this.f69048f = LazyKt.b(new e());
    }
}
