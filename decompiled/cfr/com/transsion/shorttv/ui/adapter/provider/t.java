/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter.provider;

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
import com.transsion.shorttv.bean.OperateItem;
import com.transsion.shorttv.bean.ShortTvItemType;
import com.transsion.shorttv.ui.adapter.provider.q;
import com.transsion.shorttv.ui.adapter.provider.r;
import com.transsion.shorttv.ui.adapter.provider.s;
import com.transsion.shorttv.ui.adapter.provider.t$a;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class t
extends BaseItemProvider {
    public static final t$a e;

    static {
        t$a t$a;
        e = t$a = new t$a(null);
    }

    public static /* synthetic */ void A(BaseViewHolder baseViewHolder, View view) {
        t.E(baseViewHolder, view);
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
        t.C(baseViewHolder, view);
    }

    public static /* synthetic */ void z(BaseViewHolder baseViewHolder, View view) {
        t.D(baseViewHolder, view);
    }

    public void B(BaseViewHolder baseViewHolder, OperateItem object) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(object, "item");
        int n8 = R$id.iv_latest;
        object = (TextView)baseViewHolder.getView(n8);
        View.OnClickListener onClickListener = new q(baseViewHolder);
        ((View)object).setOnClickListener(onClickListener);
        n8 = R$id.iv_hottest;
        object = (TextView)baseViewHolder.getView(n8);
        onClickListener = new r(baseViewHolder);
        ((View)object).setOnClickListener(onClickListener);
        n8 = R$id.iv_all;
        object = (TextView)baseViewHolder.getView(n8);
        onClickListener = new s(baseViewHolder);
        ((View)object).setOnClickListener(onClickListener);
    }

    public int l() {
        return ShortTvItemType.FILTER.ordinal();
    }

    public int m() {
        return R$layout.short_tv_layout_category;
    }
}

