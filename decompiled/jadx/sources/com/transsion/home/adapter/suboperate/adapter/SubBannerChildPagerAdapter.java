package com.transsion.home.adapter.suboperate.adapter;

import ak.k;
import ak.t;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.Transformation;
import com.hisavana.common.bean.TAdNativeInfo;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$mipmap;
import com.tn.lib.widget.R$string;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.model.MbAdImage;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.trending.BannerADDataHelper;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.g;
import com.transsnet.downloader.DownloadManagerApi;
import ej.f;
import java.util.HashMap;
import java.util.List;
import jg.c;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import nh.m;
import uh.b;

/* compiled from: source */
public final class SubBannerChildPagerAdapter extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    private List f53556a;

    /* renamed from: b  reason: collision with root package name */
    private final int f53557b;

    /* renamed from: c  reason: collision with root package name */
    private final OperateItem f53558c;

    /* renamed from: d  reason: collision with root package name */
    private final int f53559d;

    /* renamed from: e  reason: collision with root package name */
    private final int f53560e = 1;

    /* compiled from: source */
    public static final class SubViewPagerViewHolder extends RecyclerView.b0 {

        /* renamed from: a  reason: collision with root package name */
        private final int f53561a;

        /* renamed from: b  reason: collision with root package name */
        private final OperateItem f53562b;

        /* renamed from: c  reason: collision with root package name */
        private final ImageView f53563c;

        /* renamed from: d  reason: collision with root package name */
        private final ImageView f53564d;

        /* renamed from: e  reason: collision with root package name */
        private final TextView f53565e;

        /* renamed from: f  reason: collision with root package name */
        private final TextView f53566f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public SubViewPagerViewHolder(View view, int i11, OperateItem operateItem) {
            super(view);
            Intrinsics.h(view, "itemView");
            Intrinsics.h(operateItem, "operateItem");
            this.f53561a = i11;
            this.f53562b = operateItem;
            View findViewById = view.findViewById(R$id.contentIV);
            Intrinsics.g(findViewById, "findViewById(...)");
            this.f53563c = (ImageView) findViewById;
            View findViewById2 = view.findViewById(R$id.playIV);
            Intrinsics.g(findViewById2, "findViewById(...)");
            this.f53564d = (ImageView) findViewById2;
            View findViewById3 = view.findViewById(R$id.titleTV);
            Intrinsics.g(findViewById3, "findViewById(...)");
            this.f53565e = (TextView) findViewById3;
            View findViewById4 = view.findViewById(R$id.desTV);
            Intrinsics.g(findViewById4, "findViewById(...)");
            this.f53566f = (TextView) findViewById4;
        }

        /* access modifiers changed from: private */
        public static final Unit h(BannerData bannerData, SubViewPagerViewHolder subViewPagerViewHolder, int i11, View view) {
            String str;
            Intrinsics.h(view, "it");
            String deepLink = bannerData.getDeepLink();
            if (deepLink != null) {
                if (!m.f34545a.e()) {
                    b.f35468a.d(R$string.no_network_toast);
                    return Unit.f74408a;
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
                subViewPagerViewHolder.j(bannerData, i11, str);
            }
            return Unit.f74408a;
        }

        private final SpannableString i(Subject subject) {
            String str;
            int indexOf;
            List R0;
            StringBuilder sb2 = new StringBuilder();
            String releaseDate = subject.getReleaseDate();
            String genre = subject.getGenre();
            if (genre == null || (R0 = StringsKt.R0(genre, new char[]{','}, false, 0, 6, (Object) null)) == null) {
                str = null;
            } else {
                str = (String) CollectionsKt.k0(R0);
            }
            if (!(releaseDate == null || releaseDate.length() == 0)) {
                sb2.append(" | ");
                sb2.append(releaseDate);
            }
            if (str != null) {
                sb2.append(" | ");
                sb2.append(str);
            }
            SpannableString spannableString = new SpannableString(sb2);
            if (!(releaseDate == null || releaseDate.length() == 0)) {
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Utils.a().getResources().getColor(R$color.white_20));
                ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(Utils.a().getResources().getColor(R$color.white_60));
                spannableString.setSpan(foregroundColorSpan, 0, 3, 17);
                spannableString.setSpan(foregroundColorSpan2, 3, releaseDate.length() + 3, 17);
            }
            if (str != null && (indexOf = sb2.indexOf(str)) >= 3) {
                ForegroundColorSpan foregroundColorSpan3 = new ForegroundColorSpan(Utils.a().getResources().getColor(R$color.white_20));
                ForegroundColorSpan foregroundColorSpan4 = new ForegroundColorSpan(Utils.a().getResources().getColor(R$color.white_60));
                spannableString.setSpan(foregroundColorSpan3, indexOf - 3, indexOf, 17);
                spannableString.setSpan(foregroundColorSpan4, indexOf, sb2.length(), 17);
            }
            return spannableString;
        }

        private final void j(BannerData bannerData, int i11, String str) {
            HashMap hashMap = new HashMap();
            hashMap.put("event_type", "click_banner_poster");
            hashMap.put("sequence", String.valueOf(i11));
            hashMap.put("module_name", str);
            hashMap.put("tabId", String.valueOf(this.f53561a));
            if (bannerData != null) {
                il.b.c(bannerData, hashMap);
            }
            il.b.a(this.f53562b, hashMap);
            com.transsion.baselib.helper.a.f52514a.f(SubTabFragment.f54435u.a(this.f53561a), hashMap);
        }

        private final void k(BannerData bannerData, ImageView imageView) {
            boolean z10;
            if (bannerData != null) {
                z10 = Intrinsics.c(bannerData.getHasResource(), Boolean.TRUE);
            } else {
                z10 = false;
            }
            if (!z10) {
                imageView.setImageResource(R$drawable.ic_trending_arrow);
            } else if (!t.f50110a.b() || bannerData.getSubjectType() == SubjectType.SHORT_TV.getValue()) {
                imageView.setImageResource(R$drawable.ic_trending_download);
            } else {
                imageView.setImageResource(R$drawable.ic_trending_play);
            }
        }

        public final void g(BannerData bannerData, int i11) {
            String str;
            String str2;
            boolean z10;
            Cover cover;
            Cover cover2;
            Intrinsics.h(bannerData, "bannerData");
            Subject subject = bannerData.getSubject();
            if (subject == null || (cover2 = subject.getCover()) == null || (str = cover2.getUrl()) == null) {
                Image image = bannerData.getImage();
                if (image != null) {
                    str = image.getUrl();
                } else {
                    str = null;
                }
            }
            Subject subject2 = bannerData.getSubject();
            if (subject2 == null || (cover = subject2.getCover()) == null || (str2 = cover.getThumbnail()) == null) {
                Image image2 = bannerData.getImage();
                if (image2 != null) {
                    str2 = image2.getThumbnail();
                } else {
                    str2 = null;
                }
            }
            String str3 = "";
            if (bannerData.getBuiltIn()) {
                t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new SubBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1(str, this, (Continuation<? super SubBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1>) null), 3, (Object) null);
            } else {
                f.a aVar = f.f61182a;
                Context context = this.f53563c.getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b m11 = aVar.m(context);
                if (str == null) {
                    str = str3;
                }
                f.b g11 = m11.g(str);
                if (str2 == null) {
                    str2 = str3;
                }
                g11.l(str2).i(R$mipmap.ic_img_placeholder).m(dk.a.b(40)).c(dk.a.b(56)).d(this.f53563c);
            }
            int i12 = 0;
            this.itemView.setClickable(false);
            Subject subject3 = bannerData.getSubject();
            if (subject3 != null) {
                TextView textView = this.f53565e;
                String title = subject3.getTitle();
                if (title != null) {
                    str3 = title;
                }
                textView.setText(str3);
                SpannableString i13 = i(subject3);
                if (i13.length() > 0) {
                    this.f53566f.setText(i13);
                    this.f53566f.setCompoundDrawablesWithIntrinsicBounds(g.a(subject3.getSubjectType()), 0, 0, 0);
                }
            }
            if (bannerData.getSubject() == null) {
                this.f53565e.setText(bannerData.getContent());
                this.f53566f.setText((CharSequence) null);
            }
            CharSequence text = this.f53566f.getText();
            if (text == null || text.length() == 0) {
                this.f53566f.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            }
            TextView textView2 = this.f53566f;
            CharSequence text2 = textView2.getText();
            if (text2 == null || text2.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                i12 = 8;
            }
            textView2.setVisibility(i12);
            View view = this.itemView;
            Intrinsics.g(view, "itemView");
            c.c(view, 0, new i(bannerData, this, i11), 1, (Object) null);
            k(bannerData, this.f53564d);
        }

        public final ImageView getImageView() {
            return this.f53563c;
        }
    }

    /* compiled from: source */
    public static final class a extends RecyclerView.b0 {

        /* renamed from: a  reason: collision with root package name */
        private final ImageView f53567a;

        /* renamed from: b  reason: collision with root package name */
        private final ImageView f53568b;

        /* renamed from: c  reason: collision with root package name */
        private final ImageView f53569c;

        /* renamed from: d  reason: collision with root package name */
        private final TextView f53570d;

        /* renamed from: e  reason: collision with root package name */
        private final TextView f53571e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.h(view, "itemView");
            View findViewById = view.findViewById(R$id.iconBg);
            Intrinsics.g(findViewById, "findViewById(...)");
            this.f53567a = (ImageView) findViewById;
            View findViewById2 = view.findViewById(R$id.contentIV);
            Intrinsics.g(findViewById2, "findViewById(...)");
            this.f53568b = (ImageView) findViewById2;
            View findViewById3 = view.findViewById(R$id.playIV);
            Intrinsics.g(findViewById3, "findViewById(...)");
            this.f53569c = (ImageView) findViewById3;
            View findViewById4 = view.findViewById(R$id.titleTV);
            Intrinsics.g(findViewById4, "findViewById(...)");
            this.f53570d = (TextView) findViewById4;
            View findViewById5 = view.findViewById(R$id.desTV);
            Intrinsics.g(findViewById5, "findViewById(...)");
            this.f53571e = (TextView) findViewById5;
        }

        /* access modifiers changed from: private */
        public static final Unit i(View view) {
            Intrinsics.h(view, "it");
            BannerADDataHelper.f53774a.l();
            return Unit.f74408a;
        }

        /* access modifiers changed from: private */
        public static final Unit j(AdMaterialList adMaterialList, AdPlans adPlans, View view) {
            String str;
            Intrinsics.h(view, "it");
            com.transsion.ad.strategy.b bVar = com.transsion.ad.strategy.b.f51585a;
            String str2 = null;
            if (adMaterialList != null) {
                str = adMaterialList.getDeeplink();
            } else {
                str = null;
            }
            if (adMaterialList != null) {
                str2 = adMaterialList.getH5Link();
            }
            bVar.a(str, str2, adPlans);
            return Unit.f74408a;
        }

        public final void h(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            AdPlans plans;
            String str;
            String str2;
            String thumbnail;
            String str3;
            if (biddingIntermediateMaterialBean != null && (plans = biddingIntermediateMaterialBean.getPlans()) != null) {
                TAdNativeInfo nativeInfo = biddingIntermediateMaterialBean.getNativeInfo();
                String str4 = null;
                if (nativeInfo != null) {
                    this.f53570d.setText(nativeInfo.getTitle());
                    this.f53571e.setText(nativeInfo.getDescription());
                    RequestManager with = Glide.with(this.f53567a.getContext());
                    TAdNativeInfo.Image icon = nativeInfo.getIcon();
                    if (icon != null) {
                        str3 = icon.getUrl();
                    } else {
                        str3 = null;
                    }
                    ((RequestBuilder) with.load(str3).transform((Transformation<Bitmap>) new hg.a(50, 8, true))).into(this.f53567a);
                    this.f53568b.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    RequestManager with2 = Glide.with(this.f53568b.getContext());
                    TAdNativeInfo.Image icon2 = nativeInfo.getIcon();
                    if (icon2 != null) {
                        str4 = icon2.getUrl();
                    }
                    ((RequestBuilder) with2.load(str4).placeholder(R$mipmap.ic_img_placeholder)).into(this.f53568b);
                    this.f53569c.setImageResource(R$drawable.ic_trending_arrow);
                    View view = this.itemView;
                    Intrinsics.g(view, "itemView");
                    c.c(view, 0, new g(), 1, (Object) null);
                    return;
                }
                com.transsion.ad.monopoly.plan.b bVar = com.transsion.ad.monopoly.plan.b.f51527a;
                AdMaterialList c11 = bVar.c(plans);
                MbAdImage a11 = bVar.a(plans);
                this.f53568b.setImageResource(R$mipmap.ic_img_placeholder);
                f.a aVar = f.f61182a;
                Context context = this.f53568b.getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b m11 = aVar.m(context);
                String str5 = "";
                if (a11 == null || (str = a11.getUrl()) == null) {
                    str = str5;
                }
                f.b g11 = m11.g(str);
                if (!(a11 == null || (thumbnail = a11.getThumbnail()) == null)) {
                    str5 = thumbnail;
                }
                g11.l(str5).i(R$mipmap.ic_img_placeholder).m(dk.a.b(40)).c(dk.a.b(56)).d(this.f53568b);
                this.f53568b.setScaleType(ImageView.ScaleType.CENTER_CROP);
                TextView textView = this.f53570d;
                if (c11 != null) {
                    str2 = c11.getTitle();
                } else {
                    str2 = null;
                }
                textView.setText(str2);
                TextView textView2 = this.f53571e;
                if (c11 != null) {
                    str4 = c11.getDesc();
                }
                textView2.setText(str4);
                this.f53571e.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                this.f53569c.setImageResource(R$drawable.ic_trending_arrow);
                AdMaterialList c12 = bVar.c(plans);
                View view2 = this.itemView;
                Intrinsics.g(view2, "itemView");
                c.c(view2, 0, new h(c12, plans), 1, (Object) null);
            }
        }
    }

    public SubBannerChildPagerAdapter(List list, int i11, OperateItem operateItem) {
        Intrinsics.h(list, "banners");
        Intrinsics.h(operateItem, "operateItem");
        this.f53556a = list;
        this.f53557b = i11;
        this.f53558c = operateItem;
    }

    private final BannerData g(int i11) {
        int size;
        if (!this.f53556a.isEmpty() && (size = i11 % this.f53556a.size()) >= 0 && size < this.f53556a.size()) {
            return (BannerData) this.f53556a.get(size);
        }
        return null;
    }

    public int getItemCount() {
        return Integer.MAX_VALUE;
    }

    public int getItemViewType(int i11) {
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean;
        BannerData g11 = g(i11);
        if (g11 != null) {
            biddingIntermediateMaterialBean = g11.getBiddingAdData();
        } else {
            biddingIntermediateMaterialBean = null;
        }
        if (biddingIntermediateMaterialBean != null) {
            return this.f53560e;
        }
        return this.f53559d;
    }

    public final void h(List list) {
        Intrinsics.h(list, "<set-?>");
        this.f53556a = list;
    }

    public void onBindViewHolder(RecyclerView.b0 b0Var, int i11) {
        Intrinsics.h(b0Var, "holder");
        if (!this.f53556a.isEmpty()) {
            int size = i11 % this.f53556a.size();
            BannerData bannerData = (BannerData) this.f53556a.get(size);
            if (bannerData != null) {
                if (b0Var instanceof a) {
                    ((a) b0Var).h(bannerData.getBiddingAdData());
                } else if (b0Var instanceof SubViewPagerViewHolder) {
                    ((SubViewPagerViewHolder) b0Var).g(bannerData, size);
                }
            }
        }
    }

    public RecyclerView.b0 onCreateViewHolder(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_sub_top_banner_card, viewGroup, false);
        if (i11 == this.f53560e) {
            Intrinsics.e(inflate);
            return new a(inflate);
        }
        Intrinsics.e(inflate);
        return new SubViewPagerViewHolder(inflate, this.f53557b, this.f53558c);
    }
}
