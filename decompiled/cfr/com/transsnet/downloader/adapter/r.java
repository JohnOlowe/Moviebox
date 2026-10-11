/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.b;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.moviedetailapi.bean.DownloadResolutionItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.R$drawable;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.util.b0;
import java.util.List;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import r6.i;

public final class r
extends BaseQuickAdapter
implements i {
    private Subject F;

    public r() {
        int n8 = R$layout.item_download_re_resolution;
        super(n8, null, 2, null);
    }

    private final void D1(BaseViewHolder object, boolean bl, DownloadResolutionItem object2) {
        int n8;
        Object object3;
        int n9;
        Object object4;
        int n10 = R$id.iv_resolution;
        Object object5 = (ImageView)((BaseViewHolder)object).getView(n10);
        int n11 = R$id.tv_resolution_selected;
        GradientTextView gradientTextView = (GradientTextView)((BaseViewHolder)object).getView(n11);
        int n12 = 0;
        Object object6 = new Object[]{};
        Class<IPremiumApi> clazz = IPremiumApi.class;
        int n13 = (object6 = (IPremiumApi)TheRouter.d(clazz, (Object[])object6)) != null ? object6.t() : 720;
        clazz = ((DownloadResolutionItem)object4).getVipInfo();
        int n14 = 1;
        float f9 = Float.MIN_VALUE;
        if (clazz != null && (clazz = ((VipInfo)((Object)clazz)).getRequireMemberType()) != null && (n9 = ((Integer)((Object)clazz)).intValue()) == n14 || (n9 = ((b0)((Object)(clazz = b0.a))).a((String)(object3 = String.valueOf(n8 = ((DownloadResolutionItem)object4).getResolution())))) >= n13) {
            n9 = n14;
        } else {
            n9 = 0;
            clazz = null;
        }
        object3 = this.F;
        if (!(object3 != null && (n8 = (int)(((Subject)object3).isEduType() ? 1 : 0)) == n14 || (object3 = this.F) != null && (n8 = (int)(((Subject)object3).isMusicType() ? 1 : 0)) == n14)) {
            n12 = n9;
        }
        clazz = a.a;
        int n15 = ((DownloadResolutionItem)object4).getResolution();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("DownloadResResolutionTabAdapter --> refresh() --> resolution = ");
        charSequence.append(n15);
        charSequence.append(" --> vipResolutionRatio = ");
        charSequence.append(n13);
        object4 = " --> isVipSource = ";
        charSequence.append((String)object4);
        charSequence.append(n12 != 0);
        object3 = charSequence.toString();
        int n16 = 4;
        charSequence = "premium_p";
        a$a.f((a$a)((Object)clazz), (String)charSequence, (String)object3, false, n16, null);
        if (n12 != 0) {
            n15 = R$mipmap.p_v2_premium_2;
            ((ImageView)object5).setImageResource(n15);
            c.k((View)object5);
            object4 = "#FFDFB0";
            n10 = Color.parseColor((String)object4);
            n12 = Color.parseColor((String)object4);
            n15 = Color.parseColor((String)object4);
            gradientTextView.setGradientColors(n10, n12, n15);
            if (bl) {
                object = ((RecyclerView$b0)object).itemView;
                int n17 = R$drawable.p_v2_resolution_ratio_2_bg;
                ((View)object).setBackgroundResource(n17);
            } else {
                object = ((RecyclerView$b0)object).itemView;
                int n18 = R$drawable.p_v2_resolution_ratio_3_bg;
                ((View)object).setBackgroundResource(n18);
            }
        } else {
            c.g((View)object5);
            if (bl) {
                Context context = ((View)object5).getContext();
                n15 = R$color.brand_gradient_start;
                int n19 = b.getColor(context, n15);
                object4 = ((View)object5).getContext();
                n12 = R$color.brand_gradient_center;
                n15 = b.getColor((Context)object4, n12);
                object5 = ((View)object5).getContext();
                n12 = R$color.brand_gradient_end;
                n10 = b.getColor((Context)object5, n12);
                gradientTextView.setGradientColors(n19, n15, n10);
                object = ((RecyclerView$b0)object).itemView;
                int n20 = R$drawable.p_v2_resolution_ratio_1_bg;
                ((View)object).setBackgroundResource(n20);
            } else {
                Context context = ((View)object5).getContext();
                n15 = R$color.white_80;
                int n21 = b.getColor(context, n15);
                object4 = ((View)object5).getContext();
                n12 = R$color.white_80;
                n15 = b.getColor((Context)object4, n12);
                object5 = ((View)object5).getContext();
                n12 = R$color.white_80;
                n10 = b.getColor((Context)object5, n12);
                gradientTextView.setGradientColors(n21, n15, n10);
                object = ((RecyclerView$b0)object).itemView;
                int n22 = R$drawable.p_v2_resolution_ratio_3_bg;
                ((View)object).setBackgroundResource(n22);
            }
        }
    }

    protected void B1(BaseViewHolder baseViewHolder, DownloadResolutionItem object) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(object, "item");
        boolean n8 = ((DownloadResolutionItem)object).isSelected();
        this.D1(baseViewHolder, n8, (DownloadResolutionItem)object);
        int n9 = R$id.tv_resolution_selected;
        int n10 = ((DownloadResolutionItem)object).getResolution();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n10);
        stringBuilder.append("P");
        object = stringBuilder.toString();
        baseViewHolder.setText(n9, (CharSequence)object);
    }

    protected void C1(BaseViewHolder baseViewHolder, DownloadResolutionItem downloadResolutionItem, List object) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(downloadResolutionItem, "item");
        String string2 = "payloads";
        Intrinsics.h(object, string2);
        super.G(baseViewHolder, downloadResolutionItem, (List)object);
        int n8 = object.isEmpty();
        if (n8 != 0) {
            return;
        }
        n8 = object.size() + -1;
        if ((n8 = (object = object.get(n8)) instanceof Boolean) != 0) {
            object = (Boolean)object;
            boolean bl = (Boolean)object;
            this.D1(baseViewHolder, bl, downloadResolutionItem);
        }
    }

    public final void E1(Subject subject) {
        this.F = subject;
    }
}

