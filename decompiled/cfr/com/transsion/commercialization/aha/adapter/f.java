/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.aha.adapter;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.bean.AhaGameAllGames;
import com.transsion.bean.GameLayoutType;
import com.transsion.commercialization.R$id;
import com.transsion.commercialization.R$layout;
import com.transsion.commercialization.aha.adapter.d;
import com.transsion.commercialization.aha.adapter.e;
import ig.b;
import java.util.List;
import jk.a;
import kotlin.jvm.internal.Intrinsics;

public final class f
extends BaseItemProvider {
    private final a e;
    private final int f;

    public f(a a9) {
        int n8;
        Intrinsics.h(a9, "gameDotHelper");
        this.e = a9;
        this.f = n8 = GameLayoutType.PEOPLE_PLAYING.ordinal();
    }

    private static final void A(d object, f object2, BaseQuickAdapter object3, View object4, int n8) {
        String string2 = "adapter";
        Intrinsics.h(object3, string2);
        Intrinsics.h(object4, "view");
        object3 = ((AhaGameAllGames)((BaseQuickAdapter)object).getItem(n8)).getLink();
        if (object3 != null) {
            object3 = TheRouter.c("/web/web").K("url", (String)object3);
            string2 = "page_from";
            object3 = ((Navigator)object3).K(string2, "game_center");
            object4 = ((View)object4).getContext();
            int n9 = 2;
            Navigator.x((Navigator)object3, (Context)object4, null, n9, null);
        }
        object = (AhaGameAllGames)((BaseQuickAdapter)object).getItem(n8);
        object2 = ((f)object2).e;
        object3 = GameLayoutType.PEOPLE_PLAYING;
        ((a)object2).b((AhaGameAllGames)object, n8, (GameLayoutType)((Object)object3));
    }

    public static /* synthetic */ void y(d d9, f f9, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        com.transsion.commercialization.aha.adapter.f.A(d9, f9, baseQuickAdapter, view, n8);
    }

    public int l() {
        return this.f;
    }

    public int m() {
        return R$layout.item_people_playing;
    }

    public void z(BaseViewHolder object, AhaGameAllGames object2) {
        int n8;
        Intrinsics.h(object, "helper");
        Object object3 = "item";
        Intrinsics.h(object2, (String)object3);
        object2 = ((AhaGameAllGames)object2).getPeoplePlaying();
        if (object2 != null && (object = (RecyclerView)((BaseViewHolder)object).getViewOrNull(n8 = R$id.people_playing_recycler_view)) != null) {
            Context context = ((View)object).getContext();
            int n9 = 4;
            object3 = new NpaGridLayoutManager(context, n9);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
            n8 = ((RecyclerView)object).getItemDecorationCount();
            context = null;
            if (n8 <= 0) {
                float f9 = 4.0f;
                int n10 = a0.a(f9);
                int n11 = a0.a(f9);
                object3 = new b(n10, n11, 0, 0);
                ((RecyclerView)object).addItemDecoration((RecyclerView$l)object3);
            }
            if ((n8 = object2.size()) >= n9) {
                object2 = object2.subList(0, n9);
            }
            object3 = new d((List)object2);
            object2 = new e((d)object3, this);
            ((BaseQuickAdapter)object3).w1((p6.d)object2);
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object3);
        }
    }
}

