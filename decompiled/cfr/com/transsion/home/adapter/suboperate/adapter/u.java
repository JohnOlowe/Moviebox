/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.adapter.SubBannerADViewHolder;
import com.transsion.home.adapter.suboperate.adapter.SubBannerViewHolder;
import com.transsion.home.adapter.suboperate.provider.i;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.OperateItem;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class u
extends RecyclerView$Adapter {
    private List a;
    private final int b;
    private final i c;
    private final OperateItem d;
    private final int e;
    private final int f;

    public u(List list2, int n8, i i8, OperateItem operateItem) {
        Intrinsics.h(list2, "banners");
        Intrinsics.h(i8, "bannerProvider");
        Intrinsics.h(operateItem, "operateItem");
        this.a = list2;
        this.b = n8;
        this.c = i8;
        this.d = operateItem;
        this.f = 1;
    }

    private final BannerData h(int n8) {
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

    public final List g() {
        return this.a;
    }

    public int getItemCount() {
        return -1 >>> 1;
    }

    public int getItemViewType(int n8) {
        Parcelable parcelable = this.h(n8);
        if (parcelable != null) {
            parcelable = parcelable.getBiddingAdData();
        } else {
            n8 = 0;
            parcelable = null;
        }
        if (parcelable != null) {
            return this.f;
        }
        return this.e;
    }

    public final void i(List list2) {
        Intrinsics.h(list2, "<set-?>");
        this.a = list2;
    }

    public void onBindViewHolder(RecyclerView$b0 object, int n8) {
        Intrinsics.h(object, "holder");
        List list2 = this.a;
        int n9 = list2.isEmpty();
        if (n9 != 0) {
            return;
        }
        list2 = this.a;
        n9 = list2.size();
        n9 = n8 % n9;
        int n10 = this.getItemViewType(n8);
        int n11 = this.f;
        RecyclerView$b0 recyclerView$b0 = null;
        if (n10 == n11) {
            n9 = object instanceof SubBannerADViewHolder;
            if (n9 != 0) {
                recyclerView$b0 = object;
                recyclerView$b0 = (SubBannerADViewHolder)object;
            }
            if (recyclerView$b0 != null) {
                object = this.h(n8);
                ((SubBannerADViewHolder)recyclerView$b0).i((BannerData)object);
            }
        } else {
            n10 = object instanceof SubBannerViewHolder;
            if (n10 != 0) {
                recyclerView$b0 = object;
                recyclerView$b0 = (SubBannerViewHolder)object;
            }
            if (recyclerView$b0 != null) {
                object = this.h(n8);
                ((SubBannerViewHolder)recyclerView$b0).g((BannerData)object, n9);
            }
        }
    }

    public RecyclerView$b0 onCreateViewHolder(ViewGroup view, int n8) {
        String string2 = "parent";
        Intrinsics.h(view, string2);
        int n9 = this.f;
        i i8 = null;
        if (n8 == n9) {
            Object object = LayoutInflater.from(view.getContext());
            n9 = R$layout.item_sub_banner_ad;
            view = ((LayoutInflater)object).inflate(n9, (ViewGroup)view, false);
            Intrinsics.e(view);
            object = new SubBannerADViewHolder(view);
            return object;
        }
        Object object = LayoutInflater.from(view.getContext());
        n9 = R$layout.item_sub_view_pager;
        view = ((LayoutInflater)object).inflate(n9, (ViewGroup)view, false);
        Intrinsics.e(view);
        n9 = this.b;
        i8 = this.c;
        OperateItem operateItem = this.d;
        object = new SubBannerViewHolder(view, n9, i8, operateItem);
        return object;
    }

    public void onViewRecycled(RecyclerView$b0 recyclerView$b0) {
        RecyclerView$b0 recyclerView$b02;
        String string2 = "holder";
        Intrinsics.h(recyclerView$b0, string2);
        super.onViewRecycled(recyclerView$b0);
        boolean bl = recyclerView$b0 instanceof SubBannerADViewHolder;
        RecyclerView$b0 recyclerView$b03 = null;
        if (bl) {
            recyclerView$b02 = recyclerView$b0;
            recyclerView$b02 = (SubBannerADViewHolder)recyclerView$b0;
        } else {
            recyclerView$b02 = null;
        }
        if (recyclerView$b02 != null) {
            if (bl) {
                recyclerView$b03 = recyclerView$b0;
                recyclerView$b03 = (SubBannerADViewHolder)recyclerView$b0;
            }
            if (recyclerView$b03 != null) {
                ((SubBannerADViewHolder)recyclerView$b03).k();
            }
        }
    }
}

