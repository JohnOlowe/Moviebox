/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.aha;

import ak.k;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.tn.lib.view.TitleLayout;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.bean.AhaGameAllGames;
import com.transsion.bean.AhaGameData;
import com.transsion.bean.AhaGameResponse;
import com.transsion.bean.GameLayoutType;
import com.transsion.commercialization.R$string;
import com.transsion.commercialization.aha.AhaGameAllActivity;
import com.transsion.commercialization.aha.AhaGameAllFragment$a;
import com.transsion.commercialization.aha.AhaGameAllFragment$b;
import com.transsion.commercialization.aha.AhaGameAllFragment$c;
import com.transsion.commercialization.aha.GameRecommendViewModel;
import com.transsion.commercialization.aha.a;
import com.transsion.commercialization.aha.b;
import com.transsion.commercialization.aha.c;
import com.transsion.commercialization.aha.d;
import com.transsion.commercialization.aha.e;
import com.transsion.commercialization.aha.f;
import ig.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kk.i;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import nh.m;
import uh.b$a;

public final class AhaGameAllFragment
extends PageStatusFragment {
    public static final AhaGameAllFragment$a e;
    private final Lazy a;
    private com.transsion.commercialization.aha.adapter.a b;
    private sj.b c;
    private final Lazy d;

    static {
        AhaGameAllFragment$a ahaGameAllFragment$a;
        e = ahaGameAllFragment$a = new AhaGameAllFragment$a(null);
    }

    public AhaGameAllFragment() {
        Object object = new c();
        this.a = object = LazyKt.b((Function0)object);
        object = new d();
        this.d = object = LazyKt.b((Function0)object);
    }

    private final void A0() {
        boolean bl;
        boolean bl2;
        Object object = this.b;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null && (bl2 = ((r6.f)object).r()) == (bl = true) && (object = this.b) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((r6.f)object).s();
        }
    }

    private static final jk.a B0() {
        jk.a a9 = new jk.a();
        return a9;
    }

    private static final GameRecommendViewModel C0() {
        GameRecommendViewModel gameRecommendViewModel = new GameRecommendViewModel();
        return gameRecommendViewModel;
    }

    private final void D0(AhaGameResponse ahaGameResponse) {
        int n8;
        Object object;
        AhaGameAllFragment ahaGameAllFragment = this;
        Object object2 = lg.a.a;
        Object object3 = this.getClassTag();
        if (ahaGameResponse != null && (object = ahaGameResponse.getData()) != null && (object = ((AhaGameData)object).getAllGames()) != null) {
            n8 = object.size();
            object = n8;
        } else {
            n8 = 0;
            object = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        Object object4 = "ahaGameResponse = ";
        stringBuilder.append((String)object4);
        stringBuilder.append(object);
        object = stringBuilder.toString();
        int n9 = 1;
        ((a$a)object2).c((String)object3, (String)object, n9 != 0);
        int n10 = 0;
        object2 = null;
        if (ahaGameResponse == null) {
            int n11;
            object3 = ahaGameAllFragment.b;
            if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null && (n11 = object3.size()) == 0) {
                this.A0();
                object3 = m.a;
                n11 = ((m)object3).e() ? 1 : 0;
                if (n11 != 0) {
                    PageStatusFragment.showErrorView$default(ahaGameAllFragment, false, n9, null);
                } else {
                    PageStatusFragment.showNoNetworkView$default(ahaGameAllFragment, false, n9, null);
                }
            } else {
                object2 = ahaGameAllFragment.b;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
                    ((r6.f)object2).v();
                }
            }
        } else {
            boolean bl;
            object3 = this.getLogViewConfig();
            if (object3 != null) {
                ((hj.b)object3).k(n9 != 0);
            }
            this.A0();
            object3 = ahaGameResponse.getData();
            if (object3 != null) {
                object3 = ((AhaGameData)object3).getAllGames();
            } else {
                bl = false;
                object3 = null;
            }
            object3 = (Collection)object3;
            if (object3 != null && !(bl = object3.isEmpty())) {
                object3 = ahaGameResponse.getData();
                if (object3 != null && (object3 = ((AhaGameData)object3).getAllGames()) != null) {
                    int n12;
                    object = ahaGameAllFragment.b;
                    if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (n8 = object.size()) == 0) {
                        Object object5;
                        AhaGameAllGames ahaGameAllGames;
                        int n13;
                        GameLayoutType gameLayoutType;
                        String string2;
                        object = ahaGameAllFragment.b;
                        if (object != null) {
                            n12 = R$string.game_recommend_tip;
                            string2 = ahaGameAllFragment.getString(n12);
                            gameLayoutType = GameLayoutType.ITEM_TITLE;
                            n13 = 2559;
                            object4 = ahaGameAllGames;
                            object2 = ahaGameAllGames;
                            ahaGameAllGames = null;
                            object5 = null;
                            ((AhaGameAllGames)object4)(null, null, null, null, null, null, null, null, null, string2, gameLayoutType, null, n13, null);
                            ((BaseQuickAdapter)object).p(object4);
                        }
                        if ((object2 = ahaGameAllFragment.b) != null) {
                            gameLayoutType = GameLayoutType.PEOPLE_PLAYING;
                            object4 = ahaGameResponse.getData();
                            object5 = object4 != null ? (object4 = ((AhaGameData)object4).getPeoplePlaying()) : null;
                            n13 = 1023;
                            ahaGameAllGames = null;
                            string2 = null;
                            object4 = object;
                            object = new AhaGameAllGames(null, null, null, null, null, null, null, null, null, null, gameLayoutType, (List)object5, n13, null);
                            ((BaseQuickAdapter)object2).p(object);
                        }
                        if ((object2 = ahaGameAllFragment.b) != null) {
                            n12 = R$string.all_game;
                            string2 = ahaGameAllFragment.getString(n12);
                            gameLayoutType = GameLayoutType.ITEM_TITLE;
                            n13 = 2559;
                            ahaGameAllGames = null;
                            object5 = null;
                            object4 = object;
                            object = new AhaGameAllGames(null, null, null, null, null, null, null, null, null, string2, gameLayoutType, null, n13, null);
                            ((BaseQuickAdapter)object2).p(object);
                        }
                    }
                    object3 = (Iterable)object3;
                    object2 = new ArrayList();
                    object3 = object3.iterator();
                    while ((n8 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
                        object4 = object = object3.next();
                        object4 = ((AhaGameAllGames)object).getId();
                        n12 = ahaGameAllFragment.r0((Integer)object4) ? 1 : 0;
                        if (n12 != 0) continue;
                        object2.add(object);
                    }
                    bl = object2.isEmpty();
                    if (bl && (object3 = ahaGameAllFragment.b) != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null) {
                        n8 = 0;
                        object = null;
                        r6.f.u((r6.f)object3, false, n9, null);
                    }
                    if ((object3 = ahaGameAllFragment.b) != null) {
                        ((BaseQuickAdapter)object3).q((Collection)object2);
                    }
                }
            } else {
                object2 = ahaGameAllFragment.b;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (n10 = object2.size()) == 0) {
                    ahaGameAllFragment.showEmptyView(n9 != 0);
                } else {
                    object2 = ahaGameAllFragment.b;
                    if (object2 != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
                        bl = false;
                        object3 = null;
                        r6.f.u((r6.f)object2, false, n9, null);
                    }
                }
            }
        }
    }

    public static /* synthetic */ Unit j0(AhaGameAllFragment ahaGameAllFragment, AhaGameResponse ahaGameResponse) {
        return AhaGameAllFragment.z0(ahaGameAllFragment, ahaGameResponse);
    }

    public static /* synthetic */ void k0(AhaGameAllFragment ahaGameAllFragment, View view) {
        AhaGameAllFragment.s0(ahaGameAllFragment, view);
    }

    public static /* synthetic */ void l0(com.transsion.commercialization.aha.adapter.a a9, AhaGameAllFragment ahaGameAllFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        AhaGameAllFragment.x0(a9, ahaGameAllFragment, baseQuickAdapter, view, n8);
    }

    private final void loadMore() {
        this.u0().i();
    }

    public static /* synthetic */ GameRecommendViewModel m0() {
        return AhaGameAllFragment.C0();
    }

    public static /* synthetic */ void n0(AhaGameAllFragment ahaGameAllFragment) {
        AhaGameAllFragment.y0(ahaGameAllFragment);
    }

    public static /* synthetic */ jk.a o0() {
        return AhaGameAllFragment.B0();
    }

    public static final /* synthetic */ com.transsion.commercialization.aha.adapter.a p0(AhaGameAllFragment ahaGameAllFragment) {
        return ahaGameAllFragment.b;
    }

    public static final /* synthetic */ jk.a q0(AhaGameAllFragment ahaGameAllFragment) {
        return ahaGameAllFragment.t0();
    }

    private final boolean r0(Integer n8) {
        boolean bl = true;
        if (n8 == null) {
            return bl;
        }
        Object object = this.b;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            boolean bl2;
            object = ((Iterable)object).iterator();
            while (bl2 = object.hasNext()) {
                Integer n9 = ((AhaGameAllGames)object.next()).getId();
                bl2 = Intrinsics.c(n8, n9);
                if (!bl2) continue;
                return bl;
            }
        }
        return false;
    }

    private static final void s0(AhaGameAllFragment ahaGameAllFragment, View view) {
        ahaGameAllFragment.requireActivity().finish();
    }

    private final jk.a t0() {
        return (jk.a)this.d.getValue();
    }

    private final void toWeb(String string2) {
        boolean bl;
        FragmentActivity fragmentActivity = this.getActivity();
        boolean bl2 = fragmentActivity instanceof AhaGameAllActivity;
        if (bl2) {
            fragmentActivity = (AhaGameAllActivity)fragmentActivity;
        } else {
            bl = false;
            fragmentActivity = null;
        }
        if (fragmentActivity != null) {
            bl = ((AhaGameAllActivity)fragmentActivity).i;
        } else {
            bl = false;
            fragmentActivity = null;
        }
        k.p(TheRouter.c("/web/web").K("url", string2).K("page_from", "game_center").z("fromTask", bl));
    }

    private final GameRecommendViewModel u0() {
        return (GameRecommendViewModel)this.a.getValue();
    }

    private final void w0() {
        sj.b b9;
        AhaGameAllFragment$b ahaGameAllFragment$b = new AhaGameAllFragment$b(this);
        int n8 = 4;
        float f9 = 0.6f;
        Object object = b9;
        b9 = new sj.b(f9, ahaGameAllFragment$b, false, n8, null);
        int n9 = 2;
        b9.n(n9);
        object = (i)this.getMViewBinding();
        if (object != null && (object = ((i)object).b) != null) {
            ((RecyclerView)object).addOnScrollListener(b9);
        }
        this.c = b9;
    }

    private static final void x0(com.transsion.commercialization.aha.adapter.a object, AhaGameAllFragment object2, BaseQuickAdapter object3, View object4, int n8) {
        String string2 = "adapter";
        Intrinsics.h(object3, string2);
        Intrinsics.h(object4, "view");
        object3 = m.a;
        boolean n9 = ((m)object3).e();
        if (n9) {
            object3 = ((AhaGameAllGames)((BaseQuickAdapter)object).getItem(n8)).getLink();
            if (object3 != null) {
                super.toWeb((String)object3);
            }
            if ((object3 = ((AhaGameAllGames)(object = (AhaGameAllGames)((BaseQuickAdapter)object).getItem(n8))).getGameLayoutType()) == (object4 = GameLayoutType.ITEM_INFO)) {
                object2 = super.t0();
                int n10 = 2;
                if (n8 > n10) {
                    n8 += -2;
                }
                object3 = ((AhaGameAllGames)object).getGameLayoutType();
                ((jk.a)object2).b((AhaGameAllGames)object, n8, (GameLayoutType)((Object)object3));
            }
        } else {
            object = uh.b.a;
            int n11 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n11);
        }
    }

    private static final void y0(AhaGameAllFragment ahaGameAllFragment) {
        ahaGameAllFragment.loadMore();
    }

    private static final Unit z0(AhaGameAllFragment ahaGameAllFragment, AhaGameResponse ahaGameResponse) {
        ahaGameAllFragment.showContentView();
        ahaGameAllFragment.D0(ahaGameResponse);
        return Unit.a;
    }

    public View getLoadingView() {
        Object object = bk.c.c(LayoutInflater.from(this.getContext()));
        AppCompatImageView appCompatImageView = ((bk.c)object).b;
        b b9 = new b(this);
        appCompatImageView.setOnClickListener(b9);
        object = ((bk.c)object).b();
        Intrinsics.g(object, "getRoot(...)");
        return object;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
        Object object = (i)this.getMViewBinding();
        if (object != null) {
            Object object2 = ((i)object).c;
            int n8 = com.tn.lib.widget.R$string.game_center;
            Object object3 = this.getString(n8);
            Intrinsics.g(object3, "getString(...)");
            ((TitleLayout)object2).setTitleText((String)object3);
            object = ((i)object).b;
            object3 = ((View)object).getContext();
            object2 = new LinearLayoutManager((Context)object3);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            float f9 = 12.0f;
            n8 = a0.a(f9);
            int n9 = 1;
            object2 = new h(n8, n9);
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
            this.w0();
            object3 = this.c;
            jk.a a9 = this.t0();
            object2 = new com.transsion.commercialization.aha.adapter.a((sj.b)object3, a9);
            object3 = new e((com.transsion.commercialization.aha.adapter.a)object2, this);
            ((BaseQuickAdapter)object2).w1((p6.d)object3);
            object3 = ((BaseQuickAdapter)object2).h0();
            ((r6.f)object3).z(n9 != 0);
            ((r6.f)object3).y(n9 != 0);
            ((r6.f)object3).E(n9);
            f f10 = new f(this);
            ((r6.f)object3).D(f10);
            this.b = object2;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
            object3 = this.b;
            if (object3 != null) {
                object3 = ((BaseQuickAdapter)object3).h0();
            } else {
                n8 = 0;
                f9 = 0.0f;
                object3 = null;
            }
            object2 = new fk.a((r6.f)object3);
            ((RecyclerView)object).addOnScrollListener((RecyclerView$r)object2);
        }
    }

    public void initViewModel() {
        b0 b02 = this.u0().h();
        a a9 = new a(this);
        AhaGameAllFragment$c ahaGameAllFragment$c = new AhaGameAllFragment$c(a9);
        b02.j(this, ahaGameAllFragment$c);
    }

    public void loadDefaultData() {
        this.u0().i();
        this.showLoadingView();
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("game_center", false, 2, null);
        return b9;
    }

    public void onPause() {
        super.onPause();
        sj.b b9 = this.c;
        if (b9 != null) {
            b9.f();
        }
    }

    public void retryLoadData() {
        int n8;
        Object object = this.b;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (n8 = object.size()) == 0) {
            this.loadDefaultData();
        } else {
            object = this.b;
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((r6.f)object).w();
            }
        }
    }

    public i v0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = i.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

