package com.transsion.shorttv.ui.adapter;

import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView;
import com.transsion.shorttv.ui.widget.d;
import com.transsion.shorttv.utils.e;
import com.transsion.web.api.WebConstants;
import java.util.List;
import js.k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class j extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final ShortTvDetailListFragment f65334e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f65335f;

    /* renamed from: g  reason: collision with root package name */
    private final String f65336g;

    /* renamed from: h  reason: collision with root package name */
    private final String f65337h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f65338i;

    /* renamed from: j  reason: collision with root package name */
    private final int f65339j = 1;

    /* renamed from: k  reason: collision with root package name */
    private final int f65340k = R$layout.short_tv_item_video;

    public j(ShortTvDetailListFragment shortTvDetailListFragment, boolean z10, String str, String str2, boolean z11) {
        Intrinsics.h(shortTvDetailListFragment, "fragment");
        this.f65334e = shortTvDetailListFragment;
        this.f65335f = z10;
        this.f65336g = str;
        this.f65337h = str2;
        this.f65338i = z11;
    }

    public int l() {
        return this.f65339j;
    }

    public int m() {
        return this.f65340k;
    }

    public BaseViewHolder r(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        e.a aVar = e.f65856c;
        if (!aVar.a().d().isEmpty()) {
            View view = (View) aVar.a().d().remove(0);
            if (view.getParent() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                return new BaseViewHolder(view);
            }
        }
        return super.r(viewGroup, i11);
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, k kVar) {
        Integer num;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(kVar, WebConstants.FIELD_ITEM);
        if (kVar instanceof js.e) {
            ShortTvVideoItemView shortTvVideoItemView = (ShortTvVideoItemView) baseViewHolder.getView(R$id.view_video_item);
            js.e eVar = (js.e) kVar;
            ShortTvDetailListFragment shortTvDetailListFragment = this.f65334e;
            BaseProviderMultiAdapter g11 = g();
            if (g11 != null) {
                num = Integer.valueOf(g11.g0(kVar));
            } else {
                num = null;
            }
            d.a.a(shortTvVideoItemView, eVar, shortTvDetailListFragment, num, this.f65335f, this.f65336g, this.f65337h, false, this.f65338i, 64, (Object) null);
        }
    }

    /* renamed from: z */
    public void f(BaseViewHolder baseViewHolder, k kVar, List list) {
        Integer num;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(kVar, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        super.f(baseViewHolder, kVar, list);
        if (kVar instanceof js.e) {
            Object k02 = CollectionsKt.k0(list);
            ShortTvVideoItemView shortTvVideoItemView = (ShortTvVideoItemView) baseViewHolder.getView(R$id.view_video_item);
            if (k02 instanceof Integer) {
                js.e eVar = (js.e) kVar;
                ShortTvDetailListFragment shortTvDetailListFragment = this.f65334e;
                BaseProviderMultiAdapter g11 = g();
                if (g11 != null) {
                    num = Integer.valueOf(g11.g0(kVar));
                } else {
                    num = null;
                }
                shortTvVideoItemView.setData(eVar, shortTvDetailListFragment, num, this.f65335f, this.f65336g, this.f65337h, true, this.f65338i);
            } else if (k02 instanceof Boolean) {
                shortTvVideoItemView.updateLockState((js.e) kVar);
            }
        }
    }
}
