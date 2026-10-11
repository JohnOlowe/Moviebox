/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter.provider;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.bean.ShortTvItemType;
import com.transsion.shorttv_pugc.ui.adapter.provider.n;
import com.transsion.shorttv_pugc.ui.adapter.provider.o;
import com.transsion.shorttv_pugc.ui.adapter.provider.p;
import com.transsion.shorttv_pugc.ui.adapter.provider.q$a;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class q
extends BaseItemProvider {
    public static final q$a e;

    static {
        q$a q$a;
        e = q$a = new q$a(null);
    }

    public static /* synthetic */ void A(BaseViewHolder baseViewHolder, View view) {
        q.D(baseViewHolder, view);
    }

    private static final void C(BaseViewHolder object, View object2) {
        a$a.f(lg.a.a, "ShortTVFilter", "click Latest", false, 4, null);
        object2 = TheRouter.c("/home/playlist").K("label", "fresh-releases-list").K("category", "TVSHOW").K("recType", "OPT").K("topIds", null);
        object = ((RecyclerView$b0)object).itemView.getContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }

    private static final void D(BaseViewHolder object, View object2) {
        a$a.f(lg.a.a, "ShortTVFilter", "click Hottest", false, 4, null);
        object2 = TheRouter.c("/home/playlist").K("label", "must-watch-list").K("category", "TVSHOW").K("recType", "OPT").K("topIds", null);
        object = ((RecyclerView$b0)object).itemView.getContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }

    private static final void E(BaseViewHolder object, View object2) {
        object2 = TheRouter.c("/home/movieFilter").F("tabId", 7).K("tabCode", "ShortTV").z("showViewPager", false);
        object = ((RecyclerView$b0)object).itemView.getContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }

    public static /* synthetic */ void y(BaseViewHolder baseViewHolder, View view) {
        q.C(baseViewHolder, view);
    }

    public static /* synthetic */ void z(BaseViewHolder baseViewHolder, View view) {
        q.E(baseViewHolder, view);
    }

    public void B(BaseViewHolder baseViewHolder, OperateItem object) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(object, "item");
        int n8 = R$id.iv_latest;
        object = (TextView)baseViewHolder.getView(n8);
        View.OnClickListener onClickListener = new n(baseViewHolder);
        ((View)object).setOnClickListener(onClickListener);
        n8 = R$id.iv_hottest;
        object = (TextView)baseViewHolder.getView(n8);
        onClickListener = new o(baseViewHolder);
        ((View)object).setOnClickListener(onClickListener);
        n8 = R$id.iv_all;
        object = (TextView)baseViewHolder.getView(n8);
        onClickListener = new p(baseViewHolder);
        ((View)object).setOnClickListener(onClickListener);
    }

    public int l() {
        return ShortTvItemType.FILTER.ordinal();
    }

    public int m() {
        return R$layout.pugc_short_tv_layout_category;
    }
}

