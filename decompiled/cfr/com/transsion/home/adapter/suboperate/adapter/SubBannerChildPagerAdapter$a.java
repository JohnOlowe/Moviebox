/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.request.BaseRequestOptions;
import com.hisavana.common.bean.TAdNativeInfo;
import com.hisavana.common.bean.TAdNativeInfo$Image;
import com.tn.lib.widget.R$mipmap;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.model.MbAdImage;
import com.transsion.ad.monopoly.plan.b;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.adapter.suboperate.adapter.g;
import com.transsion.home.adapter.suboperate.adapter.h;
import com.transsion.home.adapter.trending.BannerADDataHelper;
import ej.f;
import ej.f$a;
import ej.f$b;
import hg.a;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class SubBannerChildPagerAdapter$a
extends RecyclerView$b0 {
    private final ImageView a;
    private final ImageView b;
    private final ImageView c;
    private final TextView d;
    private final TextView e;

    public SubBannerChildPagerAdapter$a(View view) {
        Intrinsics.h(view, "itemView");
        super(view);
        int n8 = R$id.iconBg;
        Object object = view.findViewById(n8);
        String string2 = "findViewById(...)";
        Intrinsics.g(object, string2);
        object = (ImageView)object;
        this.a = object;
        n8 = R$id.contentIV;
        object = view.findViewById(n8);
        Intrinsics.g(object, string2);
        object = (ImageView)object;
        this.b = object;
        n8 = R$id.playIV;
        object = view.findViewById(n8);
        Intrinsics.g(object, string2);
        object = (ImageView)object;
        this.c = object;
        n8 = R$id.titleTV;
        object = view.findViewById(n8);
        Intrinsics.g(object, string2);
        object = (TextView)object;
        this.d = object;
        n8 = R$id.desTV;
        view = view.findViewById(n8);
        Intrinsics.g(view, string2);
        view = (TextView)view;
        this.e = view;
    }

    public static /* synthetic */ Unit f(View view) {
        return SubBannerChildPagerAdapter$a.i(view);
    }

    public static /* synthetic */ Unit g(AdMaterialList adMaterialList2, AdPlans adPlans2, View view) {
        return SubBannerChildPagerAdapter$a.j(adMaterialList2, adPlans2, view);
    }

    private static final Unit i(View view) {
        Intrinsics.h(view, "it");
        BannerADDataHelper.a.l();
        return Unit.a;
    }

    private static final Unit j(AdMaterialList adMaterialList2, AdPlans adPlans2, View object) {
        Intrinsics.h(object, "it");
        object = com.transsion.ad.strategy.b.a;
        String string2 = null;
        String string3 = adMaterialList2 != null ? adMaterialList2.getDeeplink() : null;
        if (adMaterialList2 != null) {
            string2 = adMaterialList2.getH5Link();
        }
        ((com.transsion.ad.strategy.b)object).a(string3, string2, adPlans2);
        return Unit.a;
    }

    public final void h(BiddingIntermediateMaterialBean object) {
        if (object != null) {
            Object object2 = ((BiddingIntermediateMaterialBean)object).getPlans();
            if (object2 == null) {
                return;
            }
            object = ((BiddingIntermediateMaterialBean)object).getNativeInfo();
            String string2 = "itemView";
            Object object3 = null;
            if (object != null) {
                object2 = this.d;
                Object object4 = ((TAdNativeInfo)object).getTitle();
                ((TextView)object2).setText((CharSequence)object4);
                object2 = this.e;
                object4 = ((TAdNativeInfo)object).getDescription();
                ((TextView)object2).setText((CharSequence)object4);
                object2 = Glide.with(this.a.getContext());
                object4 = ((TAdNativeInfo)object).getIcon();
                if (object4 != null) {
                    object4 = ((TAdNativeInfo$Image)object4).getUrl();
                } else {
                    boolean bl = false;
                    object4 = null;
                }
                object2 = ((RequestManager)object2).load((String)object4);
                int n8 = 8;
                boolean bl = true;
                int n9 = 50;
                object4 = new a(n9, n8, bl);
                object2 = (RequestBuilder)((BaseRequestOptions)object2).transform((Transformation)object4);
                object4 = this.a;
                ((RequestBuilder)object2).into((ImageView)object4);
                object2 = this.b;
                object4 = ImageView.ScaleType.CENTER_INSIDE;
                ((ImageView)object2).setScaleType((ImageView.ScaleType)((Object)object4));
                object2 = Glide.with(this.b.getContext());
                object = ((TAdNativeInfo)object).getIcon();
                if (object != null) {
                    object3 = ((TAdNativeInfo$Image)object).getUrl();
                }
                object = ((RequestManager)object2).load((String)object3);
                int n10 = R$mipmap.ic_img_placeholder;
                object = (RequestBuilder)((BaseRequestOptions)object).placeholder(n10);
                object2 = this.b;
                ((RequestBuilder)object).into((ImageView)object2);
                object = this.c;
                n10 = R$drawable.ic_trending_arrow;
                ((ImageView)object).setImageResource(n10);
                object3 = this.itemView;
                Intrinsics.g(object3, string2);
                g g9 = new g();
                n9 = 1;
                Object var12_17 = null;
                long l8 = 0L;
                jg.c.c((View)object3, l8, g9, n9, null);
            } else {
                object = com.transsion.ad.monopoly.plan.b.a;
                AdMaterialList adMaterialList2 = ((b)object).c((AdPlans)object2);
                Object object5 = ((b)object).a((AdPlans)object2);
                Object object6 = this.b;
                int n11 = R$mipmap.ic_img_placeholder;
                ((ImageView)object6).setImageResource(n11);
                object6 = f.a;
                Object object7 = this.b.getContext();
                Object object8 = "getContext(...)";
                Intrinsics.g(object7, (String)object8);
                object6 = ((f$a)object6).m((Context)object7);
                object7 = "";
                if (object5 == null || (object8 = ((MbAdImage)object5).getUrl()) == null) {
                    object8 = object7;
                }
                object6 = ((f$b)object6).g((String)object8);
                if (object5 != null && (object5 = ((MbAdImage)object5).getThumbnail()) != null) {
                    object7 = object5;
                }
                object5 = ((f$b)object6).l((String)object7);
                int n12 = R$mipmap.ic_img_placeholder;
                object5 = ((f$b)object5).i(n12);
                n12 = dk.a.b(40);
                object5 = ((f$b)object5).m(n12);
                n12 = dk.a.b(56);
                object5 = ((f$b)object5).c(n12);
                object6 = this.b;
                ((f$b)object5).d((ImageView)object6);
                object5 = this.b;
                object6 = ImageView.ScaleType.CENTER_CROP;
                ((ImageView)object5).setScaleType((ImageView.ScaleType)((Object)object6));
                object5 = this.d;
                if (adMaterialList2 != null) {
                    object6 = adMaterialList2.getTitle();
                } else {
                    n12 = 0;
                    object6 = null;
                }
                ((TextView)object5).setText((CharSequence)object6);
                object5 = this.e;
                if (adMaterialList2 != null) {
                    object3 = adMaterialList2.getDesc();
                }
                ((TextView)object5).setText((CharSequence)object3);
                object3 = this.e;
                adMaterialList2 = null;
                ((TextView)object3).setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                object3 = this.c;
                int n13 = R$drawable.ic_trending_arrow;
                ((ImageView)object3).setImageResource(n13);
                object = ((b)object).c((AdPlans)object2);
                object3 = this.itemView;
                Intrinsics.g(object3, string2);
                object6 = new h((AdMaterialList)object, (AdPlans)object2);
                n11 = 1;
                object8 = null;
                long l9 = 0L;
                jg.c.c((View)object3, l9, (Function1)object6, n11, null);
            }
        }
    }
}

