package com.transsion.shorttv_pugc.ui.adapter.provider;

import android.view.View;
import android.widget.TextView;
import bg.c;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.bean.ShortTvItemType;
import com.transsion.web.api.WebConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

/* compiled from: source */
public final class q extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    public static final a f66299e = new a((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final void C(BaseViewHolder baseViewHolder, View view) {
        a.C0299a.f(lg.a.f27369a, "ShortTVFilter", "click Latest", false, 4, (Object) null);
        Navigator.x(TheRouter.c("/home/playlist").K("label", "fresh-releases-list").K("category", "TVSHOW").K("recType", "OPT").K("topIds", (String) null), baseViewHolder.itemView.getContext(), (c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void D(BaseViewHolder baseViewHolder, View view) {
        a.C0299a.f(lg.a.f27369a, "ShortTVFilter", "click Hottest", false, 4, (Object) null);
        Navigator.x(TheRouter.c("/home/playlist").K("label", "must-watch-list").K("category", "TVSHOW").K("recType", "OPT").K("topIds", (String) null), baseViewHolder.itemView.getContext(), (c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void E(BaseViewHolder baseViewHolder, View view) {
        Navigator.x(TheRouter.c("/home/movieFilter").F("tabId", 7).K("tabCode", "ShortTV").z("showViewPager", false), baseViewHolder.itemView.getContext(), (c) null, 2, (Object) null);
    }

    /* renamed from: B */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        ((TextView) baseViewHolder.getView(R$id.iv_latest)).setOnClickListener(new n(baseViewHolder));
        ((TextView) baseViewHolder.getView(R$id.iv_hottest)).setOnClickListener(new o(baseViewHolder));
        ((TextView) baseViewHolder.getView(R$id.iv_all)).setOnClickListener(new p(baseViewHolder));
    }

    public int l() {
        return ShortTvItemType.FILTER.ordinal();
    }

    public int m() {
        return R$layout.pugc_short_tv_layout_category;
    }
}
