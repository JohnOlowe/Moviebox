package com.transsion.commercialization.aha;

import ak.k;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.tn.lib.view.TitleLayout;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.bean.AhaGameAllGames;
import com.transsion.bean.AhaGameData;
import com.transsion.bean.AhaGameResponse;
import com.transsion.bean.GameLayoutType;
import com.transsion.commercialization.R$string;
import com.transsion.web.api.WebConstants;
import com.transsion.web.api.WebPageIdentity;
import ig.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kk.i;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import nh.m;
import r6.f;

@SourceDebugExtension
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0019\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020(8BX\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u001b\u0010:\u001a\u0002068BX\u0002¢\u0006\f\n\u0004\b7\u0010*\u001a\u0004\b8\u00109¨\u0006<"}, d2 = {"Lcom/transsion/commercialization/aha/AhaGameAllFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lkk/i;", "<init>", "()V", "", "w0", "", "url", "toWeb", "(Ljava/lang/String;)V", "loadMore", "Lcom/transsion/bean/AhaGameResponse;", "ahaGameResponse", "D0", "(Lcom/transsion/bean/AhaGameResponse;)V", "", "gameId", "", "r0", "(Ljava/lang/Integer;)Z", "A0", "Landroid/view/LayoutInflater;", "inflater", "v0", "(Landroid/view/LayoutInflater;)Lkk/i;", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewData", "initViewModel", "loadDefaultData", "initListener", "retryLoadData", "onPause", "Landroid/view/View;", "getLoadingView", "()Landroid/view/View;", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Lcom/transsion/commercialization/aha/GameRecommendViewModel;", "a", "Lkotlin/Lazy;", "u0", "()Lcom/transsion/commercialization/aha/GameRecommendViewModel;", "mViewModel", "Lcom/transsion/commercialization/aha/adapter/a;", "b", "Lcom/transsion/commercialization/aha/adapter/a;", "mAdapter", "Lsj/b;", "c", "Lsj/b;", "mExposureHelper", "Ljk/a;", "d", "t0", "()Ljk/a;", "mGameDotHelper", "e", "Commercialization_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class AhaGameAllFragment extends PageStatusFragment<i> {

    /* renamed from: e  reason: collision with root package name */
    public static final a f52931e = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f52932a = LazyKt.b(new c());
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public com.transsion.commercialization.aha.adapter.a f52933b;

    /* renamed from: c  reason: collision with root package name */
    private sj.b f52934c;

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f52935d = LazyKt.b(new d());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements sj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AhaGameAllFragment f52936a;

        /* compiled from: source */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f52937a;

            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            static {
                /*
                    com.transsion.bean.GameLayoutType[] r0 = com.transsion.bean.GameLayoutType.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.transsion.bean.GameLayoutType r1 = com.transsion.bean.GameLayoutType.ITEM_INFO     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.transsion.bean.GameLayoutType r1 = com.transsion.bean.GameLayoutType.PEOPLE_PLAYING     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    f52937a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.transsion.commercialization.aha.AhaGameAllFragment.b.a.<clinit>():void");
            }
        }

        b(AhaGameAllFragment ahaGameAllFragment) {
            this.f52936a = ahaGameAllFragment;
        }

        public void a(int i11, long j11, View view) {
            int i12;
            AhaGameAllGames ahaGameAllGames;
            int i13;
            List<Object> data;
            com.transsion.commercialization.aha.adapter.a p02 = this.f52936a.f52933b;
            if (p02 == null || (data = p02.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data.size();
            }
            if (i11 < i12) {
                com.transsion.commercialization.aha.adapter.a p03 = this.f52936a.f52933b;
                GameLayoutType gameLayoutType = null;
                if (p03 != null) {
                    ahaGameAllGames = (AhaGameAllGames) p03.getItem(i11);
                } else {
                    ahaGameAllGames = null;
                }
                if (ahaGameAllGames != null) {
                    gameLayoutType = ahaGameAllGames.getGameLayoutType();
                }
                if (gameLayoutType == null) {
                    i13 = -1;
                } else {
                    i13 = a.f52937a[gameLayoutType.ordinal()];
                }
                if (i13 == 1) {
                    this.f52936a.t0().a(ahaGameAllGames, i11, j11, ahaGameAllGames.getGameLayoutType());
                } else if (i13 == 2) {
                    this.f52936a.t0().c(ahaGameAllGames, j11);
                }
            }
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f52938a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f52938a = function1;
        }

        public final Function a() {
            return this.f52938a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f52938a.invoke(obj);
        }
    }

    private final void A0() {
        f h02;
        com.transsion.commercialization.aha.adapter.a aVar;
        f h03;
        com.transsion.commercialization.aha.adapter.a aVar2 = this.f52933b;
        if (aVar2 != null && (h02 = aVar2.h0()) != null && h02.r() && (aVar = this.f52933b) != null && (h03 = aVar.h0()) != null) {
            h03.s();
        }
    }

    /* access modifiers changed from: private */
    public static final jk.a B0() {
        return new jk.a();
    }

    /* access modifiers changed from: private */
    public static final GameRecommendViewModel C0() {
        return new GameRecommendViewModel();
    }

    private final void D0(AhaGameResponse ahaGameResponse) {
        Integer num;
        List<AhaGameAllGames> list;
        f h02;
        List<Object> data;
        List<AhaGameAllGames> allGames;
        com.transsion.commercialization.aha.adapter.a aVar;
        f h03;
        List<Object> data2;
        List<AhaGameAllGames> list2;
        f h04;
        List<Object> data3;
        AhaGameData data4;
        List<AhaGameAllGames> allGames2;
        a.C0299a aVar2 = lg.a.f27369a;
        String classTag = getClassTag();
        if (ahaGameResponse == null || (data4 = ahaGameResponse.getData()) == null || (allGames2 = data4.getAllGames()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(allGames2.size());
        }
        aVar2.c(classTag, "ahaGameResponse = " + num, true);
        if (ahaGameResponse == null) {
            com.transsion.commercialization.aha.adapter.a aVar3 = this.f52933b;
            if (aVar3 == null || (data3 = aVar3.getData()) == null || data3.size() != 0) {
                com.transsion.commercialization.aha.adapter.a aVar4 = this.f52933b;
                if (aVar4 != null && (h04 = aVar4.h0()) != null) {
                    h04.v();
                    return;
                }
                return;
            }
            A0();
            if (m.f34545a.e()) {
                PageStatusFragment.showErrorView$default(this, false, 1, (Object) null);
            } else {
                PageStatusFragment.showNoNetworkView$default(this, false, 1, (Object) null);
            }
        } else {
            hj.b logViewConfig = getLogViewConfig();
            if (logViewConfig != null) {
                logViewConfig.k(true);
            }
            A0();
            AhaGameData data5 = ahaGameResponse.getData();
            if (data5 != null) {
                list = data5.getAllGames();
            } else {
                list = null;
            }
            Collection collection = list;
            if (collection == null || collection.isEmpty()) {
                com.transsion.commercialization.aha.adapter.a aVar5 = this.f52933b;
                if (aVar5 == null || (data = aVar5.getData()) == null || data.size() != 0) {
                    com.transsion.commercialization.aha.adapter.a aVar6 = this.f52933b;
                    if (aVar6 != null && (h02 = aVar6.h0()) != null) {
                        f.u(h02, false, 1, (Object) null);
                        return;
                    }
                    return;
                }
                showEmptyView(true);
                return;
            }
            AhaGameData data6 = ahaGameResponse.getData();
            if (data6 != null && (allGames = data6.getAllGames()) != null) {
                com.transsion.commercialization.aha.adapter.a aVar7 = this.f52933b;
                if (!(aVar7 == null || (data2 = aVar7.getData()) == null || data2.size() != 0)) {
                    com.transsion.commercialization.aha.adapter.a aVar8 = this.f52933b;
                    if (aVar8 != null) {
                        AhaGameAllGames ahaGameAllGames = r6;
                        AhaGameAllGames ahaGameAllGames2 = new AhaGameAllGames((Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, getString(R$string.game_recommend_tip), GameLayoutType.ITEM_TITLE, (List) null, 2559, (DefaultConstructorMarker) null);
                        aVar8.p(ahaGameAllGames);
                    }
                    com.transsion.commercialization.aha.adapter.a aVar9 = this.f52933b;
                    if (aVar9 != null) {
                        GameLayoutType gameLayoutType = GameLayoutType.PEOPLE_PLAYING;
                        AhaGameData data7 = ahaGameResponse.getData();
                        if (data7 != null) {
                            list2 = data7.getPeoplePlaying();
                        } else {
                            list2 = null;
                        }
                        aVar9.p(new AhaGameAllGames((Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, gameLayoutType, list2, 1023, (DefaultConstructorMarker) null));
                    }
                    com.transsion.commercialization.aha.adapter.a aVar10 = this.f52933b;
                    if (aVar10 != null) {
                        aVar10.p(new AhaGameAllGames((Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, getString(R$string.all_game), GameLayoutType.ITEM_TITLE, (List) null, 2559, (DefaultConstructorMarker) null));
                    }
                }
                ArrayList arrayList = new ArrayList();
                for (Object next : allGames) {
                    if (!r0(((AhaGameAllGames) next).getId())) {
                        arrayList.add(next);
                    }
                }
                if (!(!arrayList.isEmpty() || (aVar = this.f52933b) == null || (h03 = aVar.h0()) == null)) {
                    f.u(h03, false, 1, (Object) null);
                }
                com.transsion.commercialization.aha.adapter.a aVar11 = this.f52933b;
                if (aVar11 != null) {
                    aVar11.q(arrayList);
                }
            }
        }
    }

    private final void loadMore() {
        u0().i();
    }

    private final boolean r0(Integer num) {
        List<Object> data;
        if (num == null) {
            return true;
        }
        com.transsion.commercialization.aha.adapter.a aVar = this.f52933b;
        if (aVar == null || (data = aVar.getData()) == null) {
            return false;
        }
        Iterator it = data.iterator();
        while (it.hasNext()) {
            if (Intrinsics.c(num, ((AhaGameAllGames) it.next()).getId())) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final void s0(AhaGameAllFragment ahaGameAllFragment, View view) {
        ahaGameAllFragment.requireActivity().finish();
    }

    /* access modifiers changed from: private */
    public final jk.a t0() {
        return (jk.a) this.f52935d.getValue();
    }

    private final void toWeb(String str) {
        AhaGameAllActivity ahaGameAllActivity;
        boolean z10;
        FragmentActivity activity = getActivity();
        if (activity instanceof AhaGameAllActivity) {
            ahaGameAllActivity = (AhaGameAllActivity) activity;
        } else {
            ahaGameAllActivity = null;
        }
        if (ahaGameAllActivity != null) {
            z10 = ahaGameAllActivity.f52930i;
        } else {
            z10 = false;
        }
        k.p(TheRouter.c(WebPageIdentity.WEB_VIEW).K("url", str).K(WebConstants.PAGE_FROM, "game_center").z("fromTask", z10));
    }

    private final GameRecommendViewModel u0() {
        return (GameRecommendViewModel) this.f52932a.getValue();
    }

    private final void w0() {
        RecyclerView recyclerView;
        sj.b bVar = new sj.b(0.6f, new b(this), false, 4, (DefaultConstructorMarker) null);
        bVar.n(2);
        i iVar = (i) getMViewBinding();
        if (!(iVar == null || (recyclerView = iVar.f62373b) == null)) {
            recyclerView.addOnScrollListener(bVar);
        }
        this.f52934c = bVar;
    }

    /* access modifiers changed from: private */
    public static final void x0(com.transsion.commercialization.aha.adapter.a aVar, AhaGameAllFragment ahaGameAllFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (m.f34545a.e()) {
            String link = ((AhaGameAllGames) aVar.getItem(i11)).getLink();
            if (link != null) {
                ahaGameAllFragment.toWeb(link);
            }
            AhaGameAllGames ahaGameAllGames = (AhaGameAllGames) aVar.getItem(i11);
            if (ahaGameAllGames.getGameLayoutType() == GameLayoutType.ITEM_INFO) {
                jk.a t02 = ahaGameAllFragment.t0();
                if (i11 > 2) {
                    i11 -= 2;
                }
                t02.b(ahaGameAllGames, i11, ahaGameAllGames.getGameLayoutType());
                return;
            }
            return;
        }
        uh.b.f35468a.d(com.tn.lib.widget.R$string.no_network_toast);
    }

    /* access modifiers changed from: private */
    public static final void y0(AhaGameAllFragment ahaGameAllFragment) {
        ahaGameAllFragment.loadMore();
    }

    /* access modifiers changed from: private */
    public static final Unit z0(AhaGameAllFragment ahaGameAllFragment, AhaGameResponse ahaGameResponse) {
        ahaGameAllFragment.showContentView();
        ahaGameAllFragment.D0(ahaGameResponse);
        return Unit.f74408a;
    }

    public View getLoadingView() {
        bk.c c11 = bk.c.c(LayoutInflater.from(getContext()));
        c11.f50320b.setOnClickListener(new b(this));
        ConstraintLayout b11 = c11.getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        return b11;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        f fVar;
        i iVar = (i) getMViewBinding();
        if (iVar != null) {
            TitleLayout titleLayout = iVar.f62374c;
            String string = getString(com.tn.lib.widget.R$string.game_center);
            Intrinsics.g(string, "getString(...)");
            titleLayout.setTitleText(string);
            RecyclerView recyclerView = iVar.f62373b;
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.addItemDecoration(new h(a0.a(12.0f), 1));
            w0();
            com.transsion.commercialization.aha.adapter.a aVar = new com.transsion.commercialization.aha.adapter.a(this.f52934c, t0());
            aVar.w1(new e(aVar, this));
            f h02 = aVar.h0();
            h02.z(true);
            h02.y(true);
            h02.E(1);
            h02.D(new f(this));
            this.f52933b = aVar;
            recyclerView.setAdapter(aVar);
            com.transsion.commercialization.aha.adapter.a aVar2 = this.f52933b;
            if (aVar2 != null) {
                fVar = aVar2.h0();
            } else {
                fVar = null;
            }
            recyclerView.addOnScrollListener(new fk.a(fVar));
        }
    }

    public void initViewModel() {
        u0().h().j(this, new c(new a(this)));
    }

    public void loadDefaultData() {
        u0().i();
        showLoadingView();
    }

    public hj.b newLogViewConfig() {
        return new hj.b("game_center", false, 2, (DefaultConstructorMarker) null);
    }

    public void onPause() {
        super.onPause();
        sj.b bVar = this.f52934c;
        if (bVar != null) {
            bVar.f();
        }
    }

    public void retryLoadData() {
        f h02;
        List<Object> data;
        com.transsion.commercialization.aha.adapter.a aVar = this.f52933b;
        if (aVar == null || (data = aVar.getData()) == null || data.size() != 0) {
            com.transsion.commercialization.aha.adapter.a aVar2 = this.f52933b;
            if (aVar2 != null && (h02 = aVar2.h0()) != null) {
                h02.w();
                return;
            }
            return;
        }
        loadDefaultData();
    }

    /* renamed from: v0 */
    public i getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        i c11 = i.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initListener() {
    }
}
