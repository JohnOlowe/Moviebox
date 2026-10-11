/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.adapter.SubBannerChildPagerAdapter$SubViewPagerViewHolder;
import com.transsion.home.adapter.suboperate.adapter.SubBannerChildPagerAdapter$a;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.OperateItem;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class SubBannerChildPagerAdapter
extends RecyclerView$Adapter {
    private List a;
    private final int b;
    private final OperateItem c;
    private final int d;
    private final int e;

    public SubBannerChildPagerAdapter(List list2, int n8, OperateItem operateItem) {
        Intrinsics.h(list2, "banners");
        Intrinsics.h(operateItem, "operateItem");
        this.a = list2;
        this.b = n8;
        this.c = operateItem;
        this.e = 1;
    }

    private final BannerData g(int n8) {
        Collection collection = this.a;
        int n9 = collection.isEmpty();
        if (n9 != 0) {
            return null;
        }
        collection = this.a;
        n9 = collection.size();
        if ((n8 %= n9) >= 0 && n8 < (n9 = (collection = (Collection)this.a).size())) {
            return (BannerData)this.a.get(n8);
        }
        return null;
    }

    public int getItemCount() {
        return -1 >>> 1;
    }

    public int getItemViewType(int n8) {
        Parcelable parcelable = this.g(n8);
        if (parcelable != null) {
            parcelable = parcelable.getBiddingAdData();
        } else {
            n8 = 0;
            parcelable = null;
        }
        if (parcelable != null) {
            return this.e;
        }
        return this.d;
    }

    public final void h(List list2) {
        Intrinsics.h(list2, "<set-?>");
        this.a = list2;
    }

    public void onBindViewHolder(RecyclerView$b0 recyclerView$b0, int n8) {
        Intrinsics.h(recyclerView$b0, "holder");
        Object object = this.a;
        int n9 = object.isEmpty();
        if (n9 != 0) {
            return;
        }
        n9 = this.a.size();
        object = (BannerData)this.a.get(n8 %= n9);
        if (object == null) {
            return;
        }
        boolean bl = recyclerView$b0 instanceof SubBannerChildPagerAdapter$a;
        if (bl) {
            recyclerView$b0 = (SubBannerChildPagerAdapter$a)recyclerView$b0;
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = ((BannerData)object).getBiddingAdData();
            ((SubBannerChildPagerAdapter$a)recyclerView$b0).h(biddingIntermediateMaterialBean);
            return;
        }
        bl = recyclerView$b0 instanceof SubBannerChildPagerAdapter$SubViewPagerViewHolder;
        if (bl) {
            recyclerView$b0 = (SubBannerChildPagerAdapter$SubViewPagerViewHolder)recyclerView$b0;
            ((SubBannerChildPagerAdapter$SubViewPagerViewHolder)recyclerView$b0).g((BannerData)object, n8);
        }
    }

    public RecyclerView$b0 onCreateViewHolder(ViewGroup view, int n8) {
        RecyclerView$b0 recyclerView$b0;
        Intrinsics.h(view, "parent");
        LayoutInflater layoutInflater = LayoutInflater.from(view.getContext());
        int n9 = R$layout.item_sub_top_banner_card;
        view = layoutInflater.inflate(n9, (ViewGroup)view, false);
        int n10 = this.e;
        if (n8 == n10) {
            Intrinsics.e(view);
            recyclerView$b0 = new SubBannerChildPagerAdapter$a(view);
        } else {
            Intrinsics.e(view);
            n10 = this.b;
            OperateItem operateItem = this.c;
            recyclerView$b0 = new SubBannerChildPagerAdapter$SubViewPagerViewHolder(view, n10, operateItem);
        }
        return recyclerView$b0;
    }
}

