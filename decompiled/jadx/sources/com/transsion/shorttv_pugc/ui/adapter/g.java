package com.transsion.shorttv_pugc.ui.adapter;

import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.ShorttvModel;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment;
import com.transsion.shorttv_pugc.ui.widget.ShortTvVideoItemView;
import com.transsion.shorttv_pugc.ui.widget.a;
import com.transsion.shorttv_pugc.utils.e;
import com.transsion.web.api.WebConstants;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class g extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final ShortTvDetailListFragment f66227e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f66228f;

    /* renamed from: g  reason: collision with root package name */
    private final String f66229g;

    /* renamed from: h  reason: collision with root package name */
    private final String f66230h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f66231i;

    /* renamed from: j  reason: collision with root package name */
    private final int f66232j = 1;

    /* renamed from: k  reason: collision with root package name */
    private final int f66233k = R$layout.pugc_short_tv_item_video;

    public g(ShortTvDetailListFragment shortTvDetailListFragment, boolean z10, String str, String str2, boolean z11) {
        Intrinsics.h(shortTvDetailListFragment, "fragment");
        this.f66227e = shortTvDetailListFragment;
        this.f66228f = z10;
        this.f66229g = str;
        this.f66230h = str2;
        this.f66231i = z11;
    }

    public int l() {
        return this.f66232j;
    }

    public int m() {
        return this.f66233k;
    }

    public BaseViewHolder r(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        e.a aVar = e.f66649c;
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
    public void b(BaseViewHolder baseViewHolder, ShorttvModel.UGCVideo uGCVideo) {
        Integer num;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(uGCVideo, WebConstants.FIELD_ITEM);
        ShortTvVideoItemView shortTvVideoItemView = (ShortTvVideoItemView) baseViewHolder.getView(R$id.view_video_item);
        ShortTvDetailListFragment shortTvDetailListFragment = this.f66227e;
        BaseProviderMultiAdapter g11 = g();
        if (g11 != null) {
            num = Integer.valueOf(g11.g0(uGCVideo));
        } else {
            num = null;
        }
        a.C0756a.a(shortTvVideoItemView, uGCVideo, shortTvDetailListFragment, num, this.f66228f, this.f66229g, this.f66230h, false, this.f66231i, 64, (Object) null);
    }

    /* renamed from: z */
    public void f(BaseViewHolder baseViewHolder, ShorttvModel.UGCVideo uGCVideo, List list) {
        Integer num;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(uGCVideo, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        super.f(baseViewHolder, uGCVideo, list);
        Object k02 = CollectionsKt.k0(list);
        ShortTvVideoItemView shortTvVideoItemView = (ShortTvVideoItemView) baseViewHolder.getView(R$id.view_video_item);
        if (k02 instanceof Integer) {
            ShortTvDetailListFragment shortTvDetailListFragment = this.f66227e;
            BaseProviderMultiAdapter g11 = g();
            if (g11 != null) {
                num = Integer.valueOf(g11.g0(uGCVideo));
            } else {
                num = null;
            }
            shortTvVideoItemView.setData(uGCVideo, shortTvDetailListFragment, num, this.f66228f, this.f66229g, this.f66230h, true, this.f66231i);
        } else if (k02 instanceof Boolean) {
            shortTvVideoItemView.updateLockState(uGCVideo);
        }
    }
}
