package com.transsion.commercialization.aha.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import bg.c;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.bean.AhaGameAllGames;
import com.transsion.bean.GameLayoutType;
import com.transsion.commercialization.R$id;
import com.transsion.commercialization.R$layout;
import com.transsion.web.api.WebConstants;
import com.transsion.web.api.WebPageIdentity;
import ig.b;
import java.util.List;
import jk.a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class f extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final a f52947e;

    /* renamed from: f  reason: collision with root package name */
    private final int f52948f = GameLayoutType.PEOPLE_PLAYING.ordinal();

    public f(a aVar) {
        Intrinsics.h(aVar, "gameDotHelper");
        this.f52947e = aVar;
    }

    /* access modifiers changed from: private */
    public static final void A(d dVar, f fVar, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        String link = ((AhaGameAllGames) dVar.getItem(i11)).getLink();
        if (link != null) {
            Navigator.x(TheRouter.c(WebPageIdentity.WEB_VIEW).K("url", link).K(WebConstants.PAGE_FROM, "game_center"), view.getContext(), (c) null, 2, (Object) null);
        }
        fVar.f52947e.b((AhaGameAllGames) dVar.getItem(i11), i11, GameLayoutType.PEOPLE_PLAYING);
    }

    public int l() {
        return this.f52948f;
    }

    public int m() {
        return R$layout.item_people_playing;
    }

    /* renamed from: z */
    public void b(BaseViewHolder baseViewHolder, AhaGameAllGames ahaGameAllGames) {
        RecyclerView recyclerView;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(ahaGameAllGames, WebConstants.FIELD_ITEM);
        List<AhaGameAllGames> peoplePlaying = ahaGameAllGames.getPeoplePlaying();
        if (peoplePlaying != null && (recyclerView = (RecyclerView) baseViewHolder.getViewOrNull(R$id.people_playing_recycler_view)) != null) {
            recyclerView.setLayoutManager(new NpaGridLayoutManager(recyclerView.getContext(), 4));
            if (recyclerView.getItemDecorationCount() <= 0) {
                recyclerView.addItemDecoration(new b(a0.a(4.0f), a0.a(4.0f), 0, 0));
            }
            if (peoplePlaying.size() >= 4) {
                peoplePlaying = peoplePlaying.subList(0, 4);
            }
            d dVar = new d(peoplePlaying);
            dVar.w1(new e(dVar, this));
            recyclerView.setAdapter(dVar);
        }
    }
}
