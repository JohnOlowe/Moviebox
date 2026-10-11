/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.bean.BannerData;
import com.transsion.shorttv_pugc.bean.Image;
import com.transsion.shorttv_pugc.ui.adapter.ShortTVBannerAdapter$onBindViewHolder$1$2;
import com.transsion.shorttv_pugc.ui.adapter.a;
import com.transsion.shorttv_pugc.ui.adapter.b;
import et.b$a;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class ShortTVBannerAdapter
extends RecyclerView$Adapter {
    private final List a;
    private Function3 b;

    public ShortTVBannerAdapter() {
        ArrayList arrayList;
        this.a = arrayList = new ArrayList();
    }

    public static /* synthetic */ void g(BannerData bannerData, ShortTVBannerAdapter shortTVBannerAdapter, int n8, View view) {
        ShortTVBannerAdapter.i(bannerData, shortTVBannerAdapter, n8, view);
    }

    private static final void i(BannerData bannerData, ShortTVBannerAdapter object, int n8, View view) {
        if (bannerData != null && (object = ((ShortTVBannerAdapter)object).b) != null) {
            Intrinsics.e(view);
            Integer n9 = n8;
            object.invoke(view, n9, bannerData);
        }
    }

    public final List getData() {
        return this.a;
    }

    public int getItemCount() {
        return this.a.size();
    }

    public void h(b b9, int n8) {
        boolean bl;
        boolean bl2;
        boolean bl3;
        Object object = b9;
        int n9 = n8;
        Intrinsics.h(b9, "holder");
        Object object2 = (BannerData)this.a.get(n8);
        Object object3 = b9.itemView;
        Object object4 = new a((BannerData)object2, this, n8);
        ((View)object3).setOnClickListener((View.OnClickListener)object4);
        n9 = 0;
        String string2 = null;
        if (object2 != null && (bl3 = ((BannerData)object2).getBuiltIn()) == (bl2 = true)) {
            object3 = y0.c();
            object4 = o0.a((CoroutineContext)object3);
            ShortTVBannerAdapter$onBindViewHolder$1$2 shortTVBannerAdapter$onBindViewHolder$1$2 = new ShortTVBannerAdapter$onBindViewHolder$1$2((BannerData)object2, b9, null);
            int n10 = 3;
            i.d((n0)object4, null, null, shortTVBannerAdapter$onBindViewHolder$1$2, n10, null);
        } else {
            b$a b$a = et.b.a;
            Context context = ((RecyclerView$b0)object).itemView.getContext();
            Intrinsics.g(context, "getContext(...)");
            ShapeableImageView shapeableImageView = b9.f().b;
            Intrinsics.g(shapeableImageView, "ivCover");
            object3 = "";
            Object object5 = object2 != null && (object4 = ((BannerData)object2).getImage()) != null && (object4 = ((Image)object4).getUrl()) != null ? object4 : object3;
            int n11 = R$color.short_tv_module_04;
            Object object6 = object2 != null && (object4 = ((BannerData)object2).getImage()) != null && (object4 = ((Image)object4).getThumbnail()) != null ? object4 : object3;
            int n12 = 8112;
            b$a.m(b$a, context, shapeableImageView, (String)object5, n11, 0, false, (String)object6, false, false, false, false, false, 0, n12, null);
        }
        object3 = b9.f().d;
        if (object2 != null) {
            string2 = ((BannerData)object2).getContent();
        }
        ((TextView)object3).setText(string2);
        object = b9.f().c;
        Intrinsics.g(object, "ivPlay");
        n9 = 0;
        string2 = null;
        if (object2 != null && (object2 = ((BannerData)object2).getHasResource()) != null) {
            bl = (Boolean)object2;
        } else {
            bl = false;
            object2 = null;
        }
        if (!bl) {
            n9 = 8;
        }
        ((View)object).setVisibility(n9);
    }

    public b j(ViewGroup view, int n8) {
        Intrinsics.h(view, "parent");
        Object object = LayoutInflater.from(view.getContext());
        int n9 = R$layout.short_tv_item_banner;
        view = ((LayoutInflater)object).inflate(n9, (ViewGroup)view, false);
        Intrinsics.e(view);
        object = new b(view);
        return object;
    }

    public final void k(Function3 function3) {
        Intrinsics.h(function3, "listener");
        this.b = function3;
    }

    public final void setData(List collection) {
        Intrinsics.h(collection, "list");
        this.a.clear();
        List list2 = this.a;
        collection = collection;
        list2.addAll(collection);
        this.notifyDataSetChanged();
    }
}

