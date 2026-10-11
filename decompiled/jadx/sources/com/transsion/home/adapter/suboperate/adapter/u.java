package com.transsion.home.adapter.suboperate.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.provider.i;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.OperateItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class u extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    private List f53626a;

    /* renamed from: b  reason: collision with root package name */
    private final int f53627b;

    /* renamed from: c  reason: collision with root package name */
    private final i f53628c;

    /* renamed from: d  reason: collision with root package name */
    private final OperateItem f53629d;

    /* renamed from: e  reason: collision with root package name */
    private final int f53630e;

    /* renamed from: f  reason: collision with root package name */
    private final int f53631f = 1;

    public u(List list, int i11, i iVar, OperateItem operateItem) {
        Intrinsics.h(list, "banners");
        Intrinsics.h(iVar, "bannerProvider");
        Intrinsics.h(operateItem, "operateItem");
        this.f53626a = list;
        this.f53627b = i11;
        this.f53628c = iVar;
        this.f53629d = operateItem;
    }

    private final BannerData h(int i11) {
        int size;
        if (!this.f53626a.isEmpty() && (size = i11 % this.f53626a.size()) >= 0 && size < this.f53626a.size()) {
            return (BannerData) this.f53626a.get(size);
        }
        return null;
    }

    public final List g() {
        return this.f53626a;
    }

    public int getItemCount() {
        return Integer.MAX_VALUE;
    }

    public int getItemViewType(int i11) {
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean;
        BannerData h11 = h(i11);
        if (h11 != null) {
            biddingIntermediateMaterialBean = h11.getBiddingAdData();
        } else {
            biddingIntermediateMaterialBean = null;
        }
        if (biddingIntermediateMaterialBean != null) {
            return this.f53631f;
        }
        return this.f53630e;
    }

    public final void i(List list) {
        Intrinsics.h(list, "<set-?>");
        this.f53626a = list;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: com.transsion.home.adapter.suboperate.adapter.SubBannerViewHolder} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: com.transsion.home.adapter.suboperate.adapter.SubBannerADViewHolder} */
    /* JADX WARNING: type inference failed for: r3v0 */
    /* JADX WARNING: type inference failed for: r3v7 */
    /* JADX WARNING: type inference failed for: r3v8 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.b0 r5, int r6) {
        /*
            r4 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.h(r5, r0)
            java.util.List r0 = r4.f53626a
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x000e
            return
        L_0x000e:
            java.util.List r0 = r4.f53626a
            int r0 = r0.size()
            int r0 = r6 % r0
            int r1 = r4.getItemViewType(r6)
            int r2 = r4.f53631f
            r3 = 0
            if (r1 != r2) goto L_0x0030
            boolean r0 = r5 instanceof com.transsion.home.adapter.suboperate.adapter.SubBannerADViewHolder
            if (r0 == 0) goto L_0x0026
            r3 = r5
            com.transsion.home.adapter.suboperate.adapter.SubBannerADViewHolder r3 = (com.transsion.home.adapter.suboperate.adapter.SubBannerADViewHolder) r3
        L_0x0026:
            if (r3 == 0) goto L_0x0040
            com.transsion.home.bean.BannerData r5 = r4.h(r6)
            r3.i(r5)
            goto L_0x0040
        L_0x0030:
            boolean r1 = r5 instanceof com.transsion.home.adapter.suboperate.adapter.SubBannerViewHolder
            if (r1 == 0) goto L_0x0037
            r3 = r5
            com.transsion.home.adapter.suboperate.adapter.SubBannerViewHolder r3 = (com.transsion.home.adapter.suboperate.adapter.SubBannerViewHolder) r3
        L_0x0037:
            if (r3 == 0) goto L_0x0040
            com.transsion.home.bean.BannerData r5 = r4.h(r6)
            r3.g(r5, r0)
        L_0x0040:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.adapter.suboperate.adapter.u.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$b0, int):void");
    }

    public RecyclerView.b0 onCreateViewHolder(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        if (i11 == this.f53631f) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_sub_banner_ad, viewGroup, false);
            Intrinsics.e(inflate);
            return new SubBannerADViewHolder(inflate);
        }
        View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_sub_view_pager, viewGroup, false);
        Intrinsics.e(inflate2);
        return new SubBannerViewHolder(inflate2, this.f53627b, this.f53628c, this.f53629d);
    }

    public void onViewRecycled(RecyclerView.b0 b0Var) {
        SubBannerADViewHolder subBannerADViewHolder;
        Intrinsics.h(b0Var, "holder");
        super.onViewRecycled(b0Var);
        boolean z10 = b0Var instanceof SubBannerADViewHolder;
        SubBannerADViewHolder subBannerADViewHolder2 = null;
        if (z10) {
            subBannerADViewHolder = (SubBannerADViewHolder) b0Var;
        } else {
            subBannerADViewHolder = null;
        }
        if (subBannerADViewHolder != null) {
            if (z10) {
                subBannerADViewHolder2 = (SubBannerADViewHolder) b0Var;
            }
            if (subBannerADViewHolder2 != null) {
                subBannerADViewHolder2.k();
            }
        }
    }
}
