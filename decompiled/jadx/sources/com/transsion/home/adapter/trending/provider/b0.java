package com.transsion.home.adapter.trending.provider;

import ak.k;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.baseui.adapter.BaseItemBindingProvider;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.SingleImagePage;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.web.api.WebConstants;
import dk.a;
import ej.f;
import gl.j0;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import rl.c;

/* compiled from: source */
public final class b0 extends BaseItemBindingProvider {

    /* renamed from: h  reason: collision with root package name */
    public static final int f53840h = BaseItemBindingProvider.f52606f;

    /* renamed from: g  reason: collision with root package name */
    private final int f53841g = (y.e() - a.b(24));

    /* access modifiers changed from: private */
    public static final void C(BaseViewHolder baseViewHolder, OperateItem operateItem, View view) {
        String str;
        c.f63044a.f(baseViewHolder.getBindingAdapterPosition(), operateItem);
        SingleImagePage page = operateItem.getPage();
        if (page == null || (str = page.getDeepLink()) == null) {
            str = operateItem.getDeepLink();
        }
        if (str != null) {
            k.h(str, (String) null, 1, (Object) null);
        }
    }

    /* renamed from: B */
    public void y(j0 j0Var, BaseViewHolder baseViewHolder, OperateItem operateItem) {
        int i11;
        int i12;
        String str;
        Image image;
        String url;
        String str2;
        Image image2;
        Image image3;
        Image image4;
        Integer width;
        Image image5;
        Integer height;
        Intrinsics.h(j0Var, "binding");
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        j0Var.f61447c.setText(operateItem.getTitle());
        baseViewHolder.itemView.setOnClickListener(new a0(baseViewHolder, operateItem));
        SingleImagePage page = operateItem.getPage();
        if (page == null || (image5 = page.getImage()) == null || (height = image5.getHeight()) == null) {
            i11 = 0;
        } else {
            i11 = height.intValue();
        }
        SingleImagePage page2 = operateItem.getPage();
        if (page2 == null || (image4 = page2.getImage()) == null || (width = image4.getWidth()) == null) {
            i12 = 1;
        } else {
            i12 = width.intValue();
        }
        int i13 = this.f53841g;
        float f11 = (((float) (i13 * i11)) * 1.0f) / ((float) i12);
        a.C0299a aVar = lg.a.f27369a;
        SingleImagePage page3 = operateItem.getPage();
        if (page3 == null || (image3 = page3.getImage()) == null) {
            str = null;
        } else {
            str = image3.getUrl();
        }
        a.C0299a.f(aVar, "SingleImage", "imgH:" + i11 + ",imgW:" + i12 + " imageViewHeight:" + f11 + ", imageViewWidth:" + i13 + "， url:" + str, false, 4, (Object) null);
        ViewGroup.LayoutParams layoutParams = j0Var.f61446b.getLayoutParams();
        layoutParams.height = (int) f11;
        j0Var.f61446b.setLayoutParams(layoutParams);
        SingleImagePage page4 = operateItem.getPage();
        if (page4 != null && (image = page4.getImage()) != null && (url = image.getUrl()) != null) {
            f.a aVar2 = f.f61182a;
            Context context = j0Var.f61446b.getContext();
            Intrinsics.g(context, "getContext(...)");
            f.b g11 = aVar2.m(context).g(url);
            SingleImagePage page5 = operateItem.getPage();
            if (page5 == null || (image2 = page5.getImage()) == null || (str2 = image2.getThumbnail()) == null) {
                str2 = "";
            }
            f.b m11 = g11.l(str2).m(this.f53841g);
            ShapeableImageView shapeableImageView = j0Var.f61446b;
            Intrinsics.g(shapeableImageView, "ivCover");
            m11.d(shapeableImageView);
        }
    }

    /* renamed from: D */
    public j0 z(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Intrinsics.h(layoutInflater, "inflater");
        Intrinsics.h(viewGroup, "parent");
        j0 c11 = j0.c(LayoutInflater.from(k()), viewGroup, false);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public int l() {
        return PostItemType.SINGLE_IMAGE.ordinal();
    }
}
