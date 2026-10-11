package com.transsion.home.adapter.operateUGC.adapter;

import ak.k;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.tn.lib.widget.R$string;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.operateUGC.provider.c;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.Image;
import ej.f;
import hl.d;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import nh.m;
import uh.b;

/* compiled from: source */
public final class BannerUGCAdapter extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    private final List f53396a;

    /* renamed from: b  reason: collision with root package name */
    private final int f53397b;

    /* renamed from: c  reason: collision with root package name */
    private final c f53398c;

    /* renamed from: d  reason: collision with root package name */
    private final OperateItem f53399d;

    /* renamed from: e  reason: collision with root package name */
    private final int f53400e;

    /* renamed from: f  reason: collision with root package name */
    private final int f53401f;

    /* compiled from: source */
    public static final class a extends RecyclerView.b0 {

        /* renamed from: a  reason: collision with root package name */
        private final ImageView f53402a;

        /* renamed from: b  reason: collision with root package name */
        private final TextView f53403b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.h(view, "itemView");
            View findViewById = view.findViewById(R$id.home_ugc_banner_item_image);
            Intrinsics.g(findViewById, "findViewById(...)");
            this.f53402a = (ImageView) findViewById;
            View findViewById2 = view.findViewById(R$id.home_ugc_banner_title);
            Intrinsics.g(findViewById2, "findViewById(...)");
            this.f53403b = (TextView) findViewById2;
        }

        public final TextView f() {
            return this.f53403b;
        }

        public final ImageView getImageView() {
            return this.f53402a;
        }
    }

    public BannerUGCAdapter(List list, int i11, c cVar, OperateItem operateItem) {
        int i12;
        Intrinsics.h(list, "banners");
        Intrinsics.h(cVar, "bannerProvider");
        Intrinsics.h(operateItem, "operateItem");
        this.f53396a = list;
        this.f53397b = i11;
        this.f53398c = cVar;
        this.f53399d = operateItem;
        int e11 = y.e() - (a0.a(12.0f) * 2);
        this.f53400e = e11;
        if (Intrinsics.c(operateItem.getStyleTemplate(), "BANNER_NARROW")) {
            i12 = (e11 * 5) / 14;
        } else {
            i12 = (e11 * 9) / 16;
        }
        this.f53401f = i12;
    }

    /* access modifiers changed from: private */
    public static final void i(BannerData bannerData, BannerUGCAdapter bannerUGCAdapter, int i11, View view) {
        String deepLink;
        if (bannerData != null && (deepLink = bannerData.getDeepLink()) != null) {
            if (!m.f34545a.e()) {
                b.f35468a.d(R$string.no_network_toast);
                return;
            }
            String opId = bannerUGCAdapter.f53399d.getOpId();
            String ops = bannerData.getOps();
            int i12 = bannerUGCAdapter.f53397b;
            k.g(deepLink, "&module_name=opt_banner_free&from_opt_id=" + opId + "&ops=" + ops + "&tab_id=" + i12);
            d.f61692c.b(bannerUGCAdapter.f53397b, i11, bannerUGCAdapter.f53399d, bannerData);
        }
    }

    private final void k(BannerData bannerData, int i11) {
        String str;
        c cVar = this.f53398c;
        if (bannerData != null) {
            str = bannerData.getDeepLink();
        } else {
            str = null;
        }
        if (cVar.I(str)) {
            d.f61692c.a(this.f53397b, i11, this.f53399d, bannerData);
        }
    }

    public int getItemCount() {
        return Integer.MAX_VALUE;
    }

    /* renamed from: h */
    public void onBindViewHolder(a aVar, int i11) {
        String content;
        String str;
        String str2;
        Image image;
        Image image2;
        Intrinsics.h(aVar, "holder");
        if (!this.f53396a.isEmpty()) {
            int size = i11 % this.f53396a.size();
            BannerData bannerData = (BannerData) this.f53396a.get(size);
            String str3 = "";
            if (bannerData == null || !bannerData.getBuiltIn()) {
                f.a aVar2 = f.f61182a;
                Context context = aVar.getImageView().getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b m11 = aVar2.m(context);
                if (bannerData == null || (image2 = bannerData.getImage()) == null || (str = image2.getUrl()) == null) {
                    str = str3;
                }
                f.b m12 = m11.g(str).m(this.f53400e);
                if (bannerData == null || (image = bannerData.getImage()) == null || (str2 = image.getThumbnail()) == null) {
                    str2 = str3;
                }
                m12.l(str2).d(aVar.getImageView());
            } else {
                t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new BannerUGCAdapter$onBindViewHolder$1(bannerData, aVar, (Continuation<? super BannerUGCAdapter$onBindViewHolder$1>) null), 3, (Object) null);
            }
            TextView f11 = aVar.f();
            if (!(bannerData == null || (content = bannerData.getContent()) == null)) {
                str3 = content;
            }
            f11.setText(str3);
            k(bannerData, size);
            aVar.getImageView().setOnClickListener(new a(bannerData, this, size));
        }
    }

    /* renamed from: j */
    public a onCreateViewHolder(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_ugc_banner, viewGroup, false);
        Intrinsics.e(inflate);
        a aVar = new a(inflate);
        aVar.getImageView().getLayoutParams().height = this.f53401f;
        return aVar;
    }
}
