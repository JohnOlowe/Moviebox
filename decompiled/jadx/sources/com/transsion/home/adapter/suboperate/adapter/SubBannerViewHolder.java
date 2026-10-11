package com.transsion.home.adapter.suboperate.adapter;

import ak.k;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import com.tn.lib.widget.R$string;
import com.transsion.baselib.helper.a;
import com.transsion.gslb.Utils;
import com.transsion.home.R$id;
import com.transsion.home.adapter.suboperate.provider.i;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.moviedetailapi.bean.Image;
import com.transsnet.downloader.DownloadManagerApi;
import ej.f;
import java.util.HashMap;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import nh.m;
import oh.h;
import uh.b;

/* compiled from: source */
public final class SubBannerViewHolder extends RecyclerView.b0 {

    /* renamed from: a  reason: collision with root package name */
    private final int f53572a;

    /* renamed from: b  reason: collision with root package name */
    private final i f53573b;

    /* renamed from: c  reason: collision with root package name */
    private final OperateItem f53574c;

    /* renamed from: d  reason: collision with root package name */
    private final View f53575d;

    /* renamed from: e  reason: collision with root package name */
    private final View f53576e;

    /* renamed from: f  reason: collision with root package name */
    private final ImageView f53577f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SubBannerViewHolder(View view, int i11, i iVar, OperateItem operateItem) {
        super(view);
        Intrinsics.h(view, "itemView");
        Intrinsics.h(iVar, "bannerProvider");
        Intrinsics.h(operateItem, "operateItem");
        this.f53572a = i11;
        this.f53573b = iVar;
        this.f53574c = operateItem;
        View findViewById = view.findViewById(R$id.home_sub_pager_items_status);
        Intrinsics.g(findViewById, "findViewById(...)");
        this.f53575d = findViewById;
        View findViewById2 = view.findViewById(R$id.home_sub_pager_items_top_mask);
        Intrinsics.g(findViewById2, "findViewById(...)");
        this.f53576e = findViewById2;
        View findViewById3 = view.findViewById(R$id.home_sub_pager_item_image);
        Intrinsics.g(findViewById3, "findViewById(...)");
        this.f53577f = (ImageView) findViewById3;
    }

    /* access modifiers changed from: private */
    public static final void h(BannerData bannerData, SubBannerViewHolder subBannerViewHolder, int i11, View view) {
        String str;
        String deepLink = bannerData.getDeepLink();
        if (deepLink == null) {
            return;
        }
        if (!m.f34545a.e()) {
            b.f35468a.d(R$string.no_network_toast);
            return;
        }
        com.transsion.baselib.helper.b bVar = com.transsion.baselib.helper.b.f52516a;
        String ops = bannerData.getOps();
        Uri g11 = bVar.g(Uri.parse(deepLink + "&module_name=opt_banner_free&autoPlay=true&ops=" + ops));
        if (g11 != null) {
            k.o(g11);
        }
        if (DownloadManagerApi.x0(DownloadManagerApi.f2153j.a(), bannerData.getSubjectId(), (String) null, false, false, 12, (Object) null)) {
            str = "play_subject";
        } else {
            str = "download_subject";
        }
        subBannerViewHolder.k(bannerData, i11, str);
    }

    private final GradientDrawable i(String str) {
        int parseColor = Color.parseColor(str);
        int red = Color.red(parseColor);
        int green = Color.green(parseColor);
        int blue = Color.blue(parseColor);
        int argb = Color.argb(255, red, green, blue);
        int argb2 = Color.argb(153, red, green, blue);
        int argb3 = Color.argb(0, red, green, blue);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setGradientType(0);
        gradientDrawable.setColors(new int[]{argb, argb2, argb3});
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        return gradientDrawable;
    }

    private final void j(BannerData bannerData, int i11) {
        String str;
        i iVar = this.f53573b;
        if (bannerData != null) {
            str = bannerData.getSubjectId();
        } else {
            str = null;
        }
        if (iVar.T(str)) {
            HashMap hashMap = new HashMap();
            hashMap.put("event_type", "browse_banner");
            hashMap.put("sequence", String.valueOf(i11));
            hashMap.put("tabId", String.valueOf(this.f53572a));
            if (bannerData != null) {
                il.b.c(bannerData, hashMap);
            }
            il.b.a(this.f53574c, hashMap);
            a.f52514a.e(SubTabFragment.f54435u.a(this.f53572a), hashMap);
        }
    }

    private final void k(BannerData bannerData, int i11, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "click_banner_poster");
        hashMap.put("sequence", String.valueOf(i11));
        hashMap.put("module_name", str);
        hashMap.put("tabId", String.valueOf(this.f53572a));
        if (bannerData != null) {
            il.b.c(bannerData, hashMap);
        }
        il.b.a(this.f53574c, hashMap);
        a.f52514a.f(SubTabFragment.f54435u.a(this.f53572a), hashMap);
    }

    public final void g(BannerData bannerData, int i11) {
        String str;
        String str2;
        String thumbnail;
        if (bannerData != null) {
            h hVar = h.f34729a;
            Context context = this.f53577f.getContext();
            Intrinsics.g(context, "getContext(...)");
            int e11 = hVar.e(context);
            if (bannerData.getBuiltIn()) {
                t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new SubBannerViewHolder$bindData$1(bannerData, this, (Continuation<? super SubBannerViewHolder$bindData$1>) null), 3, (Object) null);
            } else {
                f.a aVar = f.f61182a;
                Context context2 = this.f53577f.getContext();
                Intrinsics.g(context2, "getContext(...)");
                f.b m11 = aVar.m(context2);
                Image image = bannerData.getImage();
                String str3 = "";
                if (image == null || (str2 = image.getUrl()) == null) {
                    str2 = str3;
                }
                f.b m12 = m11.g(str2).m(e11);
                Image image2 = bannerData.getImage();
                if (!(image2 == null || (thumbnail = image2.getThumbnail()) == null)) {
                    str3 = thumbnail;
                }
                m12.l(str3).d(this.f53577f);
            }
            this.f53575d.getLayoutParams().height = d.c() + a0.a(44.0f);
            Image image3 = bannerData.getImage();
            if (image3 != null) {
                str = image3.getAverageHueDark();
            } else {
                str = null;
            }
            if (str != null && StringsKt.c0(str, Utils.SEPARATOR, false, 2, (Object) null)) {
                this.f53575d.setBackgroundColor(Color.parseColor(str));
                this.f53576e.setBackground(i(str));
            }
            j(bannerData, i11);
            this.f53577f.setOnClickListener(new j(bannerData, this, i11));
        }
    }

    public final ImageView getImageView() {
        return this.f53577f;
    }
}
