package com.transsion.shorttv_pugc.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.bean.BannerData;
import com.transsion.shorttv_pugc.bean.Image;
import et.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class ShortTVBannerAdapter extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    private final List f66210a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private Function3 f66211b;

    /* access modifiers changed from: private */
    public static final void i(BannerData bannerData, ShortTVBannerAdapter shortTVBannerAdapter, int i11, View view) {
        Function3 function3;
        if (bannerData != null && (function3 = shortTVBannerAdapter.f66211b) != null) {
            Intrinsics.e(view);
            function3.invoke(view, Integer.valueOf(i11), bannerData);
        }
    }

    public final List getData() {
        return this.f66210a;
    }

    public int getItemCount() {
        return this.f66210a.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(b bVar, int i11) {
        boolean z10;
        Boolean hasResource;
        String str;
        String str2;
        Image image;
        String thumbnail;
        Image image2;
        String url;
        b bVar2 = bVar;
        int i12 = i11;
        Intrinsics.h(bVar2, "holder");
        BannerData bannerData = (BannerData) this.f66210a.get(i12);
        bVar2.itemView.setOnClickListener(new a(bannerData, this, i12));
        String str3 = null;
        if (bannerData == null || !bannerData.getBuiltIn()) {
            b.a aVar = b.f72960a;
            Context context = bVar2.itemView.getContext();
            Intrinsics.g(context, "getContext(...)");
            ShapeableImageView shapeableImageView = bVar.f().f75766b;
            Intrinsics.g(shapeableImageView, "ivCover");
            if (bannerData == null || (image2 = bannerData.getImage()) == null || (url = image2.getUrl()) == null) {
                str = "";
            } else {
                str = url;
            }
            int i13 = R$color.short_tv_module_04;
            if (bannerData == null || (image = bannerData.getImage()) == null || (thumbnail = image.getThumbnail()) == null) {
                str2 = "";
            } else {
                str2 = thumbnail;
            }
            b.a.m(aVar, context, shapeableImageView, str, i13, 0, false, str2, false, false, false, false, false, 0, 8112, (Object) null);
        } else {
            t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new ShortTVBannerAdapter$onBindViewHolder$1$2(bannerData, bVar2, (Continuation<? super ShortTVBannerAdapter$onBindViewHolder$1$2>) null), 3, (Object) null);
        }
        AppCompatTextView appCompatTextView = bVar.f().f75768d;
        if (bannerData != null) {
            str3 = bannerData.getContent();
        }
        appCompatTextView.setText(str3);
        AppCompatImageView appCompatImageView = bVar.f().f75767c;
        Intrinsics.g(appCompatImageView, "ivPlay");
        int i14 = 0;
        if (bannerData == null || (hasResource = bannerData.getHasResource()) == null) {
            z10 = false;
        } else {
            z10 = hasResource.booleanValue();
        }
        if (!z10) {
            i14 = 8;
        }
        appCompatImageView.setVisibility(i14);
    }

    /* renamed from: j */
    public b onCreateViewHolder(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.short_tv_item_banner, viewGroup, false);
        Intrinsics.e(inflate);
        return new b(inflate);
    }

    public final void k(Function3 function3) {
        Intrinsics.h(function3, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f66211b = function3;
    }

    public final void setData(List list) {
        Intrinsics.h(list, "list");
        this.f66210a.clear();
        this.f66210a.addAll(list);
        notifyDataSetChanged();
    }
}
