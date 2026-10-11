/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import ak.k;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import com.tn.lib.widget.R$string;
import com.transsion.baselib.helper.a;
import com.transsion.home.R$id;
import com.transsion.home.adapter.suboperate.adapter.SubBannerViewHolder$bindData$1;
import com.transsion.home.adapter.suboperate.adapter.j;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.Image;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import ej.f;
import ej.f$a;
import ej.f$b;
import il.b;
import java.util.HashMap;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import nh.m;
import oh.h;
import uh.b$a;

public final class SubBannerViewHolder
extends RecyclerView$b0 {
    private final int a;
    private final com.transsion.home.adapter.suboperate.provider.i b;
    private final OperateItem c;
    private final View d;
    private final View e;
    private final ImageView f;

    public SubBannerViewHolder(View view, int n8, com.transsion.home.adapter.suboperate.provider.i object, OperateItem operateItem) {
        Intrinsics.h(view, "itemView");
        Intrinsics.h(object, "bannerProvider");
        Intrinsics.h(operateItem, "operateItem");
        super(view);
        this.a = n8;
        this.b = object;
        this.c = operateItem;
        n8 = R$id.home_sub_pager_items_status;
        Object t8 = view.findViewById(n8);
        object = "findViewById(...)";
        Intrinsics.g(t8, (String)object);
        this.d = t8;
        n8 = R$id.home_sub_pager_items_top_mask;
        t8 = view.findViewById(n8);
        Intrinsics.g(t8, (String)object);
        this.e = t8;
        n8 = R$id.home_sub_pager_item_image;
        view = view.findViewById(n8);
        Intrinsics.g(view, (String)object);
        view = (ImageView)view;
        this.f = view;
    }

    public static /* synthetic */ void f(BannerData bannerData, SubBannerViewHolder subBannerViewHolder, int n8, View view) {
        SubBannerViewHolder.h(bannerData, subBannerViewHolder, n8, view);
    }

    private static final void h(BannerData object, SubBannerViewHolder subBannerViewHolder, int n8, View object2) {
        object2 = ((BannerData)object).getDeepLink();
        if (object2 != null) {
            Object object3 = m.a;
            boolean bl = ((m)object3).e();
            if (!bl) {
                object = uh.b.a;
                int n9 = R$string.no_network_toast;
                ((b$a)object).d(n9);
                return;
            }
            object3 = com.transsion.baselib.helper.b.a;
            String string2 = ((BannerData)object).getOps();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            stringBuilder.append("&module_name=opt_banner_free&autoPlay=true&ops=");
            stringBuilder.append(string2);
            object2 = Uri.parse(stringBuilder.toString());
            object2 = ((com.transsion.baselib.helper.b)object3).g((Uri)object2);
            if (object2 != null) {
                k.o((Uri)object2);
            }
            object2 = DownloadManagerApi.j;
            object3 = ((DownloadManagerApi$a)object2).a();
            string2 = ((BannerData)object).getSubjectId();
            int n10 = 12;
            stringBuilder = null;
            boolean bl2 = DownloadManagerApi.x0((DownloadManagerApi)object3, string2, null, false, false, n10, null);
            object2 = bl2 ? "play_subject" : "download_subject";
            subBannerViewHolder.k((BannerData)object, n8, (String)object2);
        }
    }

    private final GradientDrawable i(String object) {
        int n8 = Color.parseColor((String)object);
        int n9 = Color.red(n8);
        int n10 = Color.green(n8);
        n8 = Color.blue(n8);
        int n11 = Color.argb(255, n9, n10, n8);
        int n12 = Color.argb(153, n9, n10, n8);
        n8 = Color.argb(0, n9, n10, n8);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setGradientType(0);
        object = new int[]{n11, n12, n8};
        gradientDrawable.setColors((int[])object);
        object = GradientDrawable.Orientation.TOP_BOTTOM;
        gradientDrawable.setOrientation((GradientDrawable.Orientation)((Object)object));
        return gradientDrawable;
    }

    private final void j(BannerData object, int n8) {
        int n9;
        String string2;
        HashMap<String, String> hashMap = this.b;
        if (object != null) {
            string2 = ((BannerData)object).getSubjectId();
        } else {
            n9 = 0;
            string2 = null;
        }
        boolean bl = ((com.transsion.home.adapter.suboperate.provider.i)((Object)hashMap)).T(string2);
        if (!bl) {
            return;
        }
        hashMap = new HashMap<String, String>();
        String string3 = "browse_banner";
        hashMap.put("event_type", string3);
        Object object2 = String.valueOf(n8);
        hashMap.put("sequence", (String)object2);
        n8 = this.a;
        object2 = String.valueOf(n8);
        string2 = "tabId";
        hashMap.put(string2, (String)object2);
        if (object != null) {
            il.b.c((BannerData)object, hashMap);
        }
        il.b.a(this.c, hashMap);
        object = com.transsion.baselib.helper.a.a;
        object2 = SubTabFragment.u;
        n9 = this.a;
        object2 = ((SubTabFragment$a)object2).a(n9);
        ((a)object).e((String)object2, hashMap);
    }

    private final void k(BannerData object, int n8, String string2) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string3 = "click_banner_poster";
        hashMap.put("event_type", string3);
        String string4 = "sequence";
        Object object2 = String.valueOf(n8);
        hashMap.put(string4, (String)object2);
        hashMap.put("module_name", string2);
        n8 = this.a;
        object2 = String.valueOf(n8);
        string2 = "tabId";
        hashMap.put(string2, (String)object2);
        if (object != null) {
            il.b.c((BannerData)object, hashMap);
        }
        il.b.a(this.c, hashMap);
        object = com.transsion.baselib.helper.a.a;
        object2 = SubTabFragment.u;
        int n9 = this.a;
        object2 = ((SubTabFragment$a)object2).a(n9);
        ((a)object).f((String)object2, hashMap);
    }

    public final void g(BannerData bannerData, int n8) {
        Object object;
        if (bannerData == null) {
            return;
        }
        Object object2 = h.a;
        Object object3 = this.f.getContext();
        Object object4 = "getContext(...)";
        Intrinsics.g(object3, (String)object4);
        int n9 = ((h)object2).e((Context)object3);
        int n10 = bannerData.getBuiltIn();
        if (n10 != 0) {
            object2 = y0.b();
            object = o0.a((CoroutineContext)object2);
            SubBannerViewHolder$bindData$1 subBannerViewHolder$bindData$1 = new SubBannerViewHolder$bindData$1(bannerData, this, null);
            int n11 = 3;
            i.d((n0)object, null, null, subBannerViewHolder$bindData$1, n11, null);
        } else {
            object3 = ej.f.a;
            object = this.f.getContext();
            Intrinsics.g(object, (String)object4);
            object3 = ((f$a)object3).m((Context)object);
            object4 = bannerData.getImage();
            object = "";
            if (object4 == null || (object4 = ((Image)object4).getUrl()) == null) {
                object4 = object;
            }
            object2 = ((f$b)object3).g((String)object4).m(n9);
            object3 = bannerData.getImage();
            if (object3 != null && (object3 = ((Image)object3).getThumbnail()) != null) {
                object = object3;
            }
            object2 = ((f$b)object2).l((String)object);
            object3 = this.f;
            ((f$b)object2).d((ImageView)object3);
        }
        object2 = this.d.getLayoutParams();
        n10 = com.blankj.utilcode.util.d.c();
        float f9 = 44.0f;
        int n12 = a0.a(f9);
        ((ViewGroup.LayoutParams)object2).height = n10 += n12;
        object2 = bannerData.getImage();
        if (object2 != null) {
            object2 = ((Image)object2).getAverageHueDark();
        } else {
            n9 = 0;
            object2 = null;
        }
        if (object2 != null) {
            object3 = null;
            object = "#";
            n10 = StringsKt.c0((CharSequence)object2, (CharSequence)object, false, 2, null) ? 1 : 0;
            n12 = 1;
            f9 = Float.MIN_VALUE;
            if (n10 == n12) {
                object3 = this.d;
                n12 = Color.parseColor((String)object2);
                ((View)object3).setBackgroundColor(n12);
                object3 = this.e;
                object2 = this.i((String)object2);
                ((View)object3).setBackground((Drawable)object2);
            }
        }
        this.j(bannerData, n8);
        object2 = this.f;
        object3 = new j(bannerData, this, n8);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
    }

    public final ImageView getImageView() {
        return this.f;
    }
}

