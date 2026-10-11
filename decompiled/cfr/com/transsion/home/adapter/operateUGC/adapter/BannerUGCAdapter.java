/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.adapter;

import ak.k;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.tn.lib.widget.R$string;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.operateUGC.adapter.BannerUGCAdapter$a;
import com.transsion.home.adapter.operateUGC.adapter.BannerUGCAdapter$onBindViewHolder$1;
import com.transsion.home.adapter.operateUGC.adapter.a;
import com.transsion.home.adapter.operateUGC.provider.c;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.Image;
import ej.f;
import ej.f$a;
import ej.f$b;
import hl.d;
import hl.d$a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import nh.m;
import uh.b;
import uh.b$a;

public final class BannerUGCAdapter
extends RecyclerView$Adapter {
    private final List a;
    private final int b;
    private final c c;
    private final OperateItem d;
    private final int e;
    private final int f;

    public BannerUGCAdapter(List list2, int n8, c object, OperateItem operateItem) {
        Intrinsics.h(list2, "banners");
        Intrinsics.h(object, "bannerProvider");
        String string2 = "operateItem";
        Intrinsics.h(operateItem, string2);
        this.a = list2;
        this.b = n8;
        this.c = object;
        this.d = operateItem;
        int n9 = y.e();
        float f9 = 12.0f;
        n8 = a0.a(f9) * 2;
        this.e = n9 -= n8;
        String string3 = operateItem.getStyleTemplate();
        object = "BANNER_NARROW";
        n8 = Intrinsics.c(string3, object) ? 1 : 0;
        n9 = n8 != 0 ? n9 * 5 / 14 : n9 * 9 / 16;
        this.f = n9;
    }

    public static /* synthetic */ void g(BannerData bannerData, BannerUGCAdapter bannerUGCAdapter, int n8, View view) {
        BannerUGCAdapter.i(bannerData, bannerUGCAdapter, n8, view);
    }

    private static final void i(BannerData object, BannerUGCAdapter object2, int n8, View object3) {
        if (object != null && (object3 = ((BannerData)object).getDeepLink()) != null) {
            Object object4 = m.a;
            boolean n9 = ((m)object4).e();
            if (!n9) {
                object = uh.b.a;
                int n10 = R$string.no_network_toast;
                ((b$a)object).d(n10);
                return;
            }
            object4 = ((BannerUGCAdapter)object2).d.getOpId();
            String string2 = ((BannerData)object).getOps();
            int n11 = ((BannerUGCAdapter)object2).b;
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "&module_name=opt_banner_free&from_opt_id=";
            stringBuilder.append(string3);
            stringBuilder.append((String)object4);
            stringBuilder.append("&ops=");
            stringBuilder.append(string2);
            stringBuilder.append("&tab_id=");
            stringBuilder.append(n11);
            object4 = stringBuilder.toString();
            k.g((String)object3, (String)object4);
            object3 = hl.d.c;
            int n12 = ((BannerUGCAdapter)object2).b;
            object2 = ((BannerUGCAdapter)object2).d;
            ((d$a)object3).b(n12, n8, (OperateItem)object2, (BannerData)object);
        }
    }

    private final void k(BannerData bannerData, int n8) {
        int n9;
        String string2;
        Object object = this.c;
        if (bannerData != null) {
            string2 = bannerData.getDeepLink();
        } else {
            n9 = 0;
            string2 = null;
        }
        boolean bl = ((c)object).I(string2);
        if (!bl) {
            return;
        }
        object = hl.d.c;
        n9 = this.b;
        OperateItem operateItem = this.d;
        ((d$a)object).a(n9, n8, operateItem, bannerData);
    }

    public int getItemCount() {
        return -1 >>> 1;
    }

    public void h(BannerUGCAdapter$a object, int n8) {
        Object object2;
        Object object3;
        int n9;
        int n10;
        Intrinsics.h(object, "holder");
        Object object4 = this.a;
        int n11 = object4.isEmpty();
        if (n11 != 0) {
            return;
        }
        n11 = this.a.size();
        object4 = (BannerData)this.a.get(n8 %= n11);
        Object object5 = "";
        if (object4 != null && (n10 = ((BannerData)object4).getBuiltIn()) == (n9 = 1)) {
            object3 = o0.a(y0.b());
            n10 = 0;
            object2 = null;
            BannerUGCAdapter$onBindViewHolder$1 bannerUGCAdapter$onBindViewHolder$1 = new BannerUGCAdapter$onBindViewHolder$1((BannerData)object4, (BannerUGCAdapter$a)object, null);
            int n12 = 3;
            Object var12_12 = null;
            i.d((n0)object3, null, null, bannerUGCAdapter$onBindViewHolder$1, n12, null);
        } else {
            object2 = ej.f.a;
            object3 = ((BannerUGCAdapter$a)object).getImageView().getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(object3, string2);
            object2 = ((f$a)object2).m((Context)object3);
            if (object4 == null || (object3 = ((BannerData)object4).getImage()) == null || (object3 = ((Image)object3).getUrl()) == null) {
                object3 = object5;
            }
            object2 = ((f$b)object2).g((String)object3);
            n9 = this.e;
            object2 = ((f$b)object2).m(n9);
            if (object4 == null || (object3 = ((BannerData)object4).getImage()) == null || (object3 = ((Image)object3).getThumbnail()) == null) {
                object3 = object5;
            }
            object2 = ((f$b)object2).l((String)object3);
            object3 = ((BannerUGCAdapter$a)object).getImageView();
            ((f$b)object2).d((ImageView)object3);
        }
        object2 = ((BannerUGCAdapter$a)object).f();
        if (object4 != null && (object3 = ((BannerData)object4).getContent()) != null) {
            object5 = object3;
        }
        ((TextView)object2).setText((CharSequence)object5);
        this.k((BannerData)object4, n8);
        object = ((BannerUGCAdapter$a)object).getImageView();
        object5 = new a((BannerData)object4, this, n8);
        ((View)object).setOnClickListener((View.OnClickListener)object5);
    }

    public BannerUGCAdapter$a j(ViewGroup object, int n8) {
        Intrinsics.h(object, "parent");
        Object object2 = LayoutInflater.from(((View)object).getContext());
        int n9 = R$layout.item_ugc_banner;
        object = ((LayoutInflater)object2).inflate(n9, (ViewGroup)object, false);
        Intrinsics.e(object);
        object2 = new BannerUGCAdapter$a((View)object);
        object = ((BannerUGCAdapter$a)object2).getImageView().getLayoutParams();
        ((ViewGroup.LayoutParams)object).height = n9 = this.f;
        return object2;
    }
}

