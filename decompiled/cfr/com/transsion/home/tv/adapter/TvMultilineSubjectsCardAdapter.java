/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.adapter;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.base.report.athena.BrowseType;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.CustomData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.tv.adapter.TvMultilineSubjectsCardAdapter$convert$2;
import com.transsion.home.tv.fragment.TVChannelHomeFragment;
import com.transsion.home.tv.fragment.TVChannelHomeFragment$a;
import com.transsion.moviedetailapi.bean.Image;
import dk.a;
import ej.f;
import ej.f$a;
import ej.f$b;
import il.b;
import java.util.HashMap;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class TvMultilineSubjectsCardAdapter
extends BaseQuickAdapter {
    public static final int I = 8;
    private final OperateItem F;
    private final int G;
    private final int H;

    public TvMultilineSubjectsCardAdapter(OperateItem operateItem, int n8) {
        int n9;
        Intrinsics.h(operateItem, "operateItem");
        int n10 = R$layout.item_tv_multiline_subjects_card;
        super(n10, null, 2, null);
        this.F = operateItem;
        this.G = n8;
        this.H = n9 = a.b(73);
    }

    private final void C1(BannerData object, int n8) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        String string2 = "browse_custom_item";
        hashMap.put("event_type", string2);
        Object object2 = "position";
        Object object3 = String.valueOf(n8);
        hashMap.put((String)object2, object3);
        object3 = this.F.getCustomData();
        if (object3 != null) {
            n8 = ((CustomData)object3).getRowCount();
            object3 = n8;
        } else {
            n8 = 0;
            object3 = null;
        }
        object3 = String.valueOf(object3);
        hashMap.put("rowCount", object3);
        n8 = this.G;
        object3 = String.valueOf(n8);
        object2 = "tabId";
        hashMap.put((String)object2, object3);
        if (object == null || (object3 = ((BannerData)object).getDeepLink()) == null) {
            object3 = "";
        }
        object2 = "content_id";
        hashMap.put((String)object2, object3);
        if (object != null) {
            b.g((BannerData)object, hashMap);
        }
        b.b(this.F, hashMap);
        object = hj.i.a;
        object3 = TVChannelHomeFragment.k;
        int n9 = this.G;
        object3 = ((TVChannelHomeFragment$a)object3).b(n9);
        object2 = BrowseType.CONTENT;
        ((hj.i)object).E((String)object3, hashMap, (BrowseType)((Object)object2));
    }

    protected void B1(BaseViewHolder object, BannerData bannerData) {
        int n8;
        Intrinsics.h(object, "holder");
        Intrinsics.h(bannerData, "item");
        int n9 = ((RecyclerView$b0)object).getBindingAdapterPosition();
        n9 = this.getItemViewType(n9);
        this.z((BaseViewHolder)object, n9);
        n9 = R$id.tvMultilineCover;
        ImageView imageView = (ImageView)((BaseViewHolder)object).getView(n9);
        Object object2 = null;
        imageView.setImageDrawable(null);
        Object object3 = imageView.getLayoutParams();
        ((ViewGroup.LayoutParams)object3).width = n8 = this.H;
        ((ViewGroup.LayoutParams)object3).height = n8;
        imageView.setLayoutParams((ViewGroup.LayoutParams)object3);
        boolean bl = bannerData.getBuiltIn();
        if (bl) {
            object3 = y0.b();
            n0 n02 = o0.a((CoroutineContext)object3);
            TvMultilineSubjectsCardAdapter$convert$2 tvMultilineSubjectsCardAdapter$convert$2 = new TvMultilineSubjectsCardAdapter$convert$2(bannerData, imageView, null);
            int n10 = 3;
            Object var12_13 = null;
            i.d(n02, null, null, tvMultilineSubjectsCardAdapter$convert$2, n10, null);
        } else {
            object3 = f.a;
            Object object4 = this.getContext();
            object3 = ((f$a)object3).m((Context)object4);
            object4 = bannerData.getImage();
            if (object4 != null) {
                object4 = ((Image)object4).getUrl();
            } else {
                n8 = 0;
                object4 = null;
            }
            Object object5 = "";
            if (object4 == null) {
                object4 = object5;
            }
            object3 = ((f$b)object3).g((String)object4);
            object4 = bannerData.getImage();
            if (object4 != null) {
                object4 = ((Image)object4).getThumbnail();
            } else {
                n8 = 0;
                object4 = null;
            }
            if (object4 != null) {
                object5 = object4;
            }
            object3 = ((f$b)object3).l((String)object5);
            ((f$b)object3).d(imageView);
        }
        int n11 = ((RecyclerView$b0)object).getBindingAdapterPosition();
        object = n11;
        n9 = ((Number)object).intValue();
        if (n9 >= 0) {
            object2 = object;
        }
        if (object2 != null) {
            n11 = (Integer)object2;
        } else {
            object = this.getData();
            n11 = object.indexOf(bannerData);
        }
        if (n11 >= 0) {
            this.C1(bannerData, n11);
        }
    }
}

