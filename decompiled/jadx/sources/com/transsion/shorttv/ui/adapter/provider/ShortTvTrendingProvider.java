package com.transsion.shorttv.ui.adapter.provider;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import as.b;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.c0;
import com.blankj.utilcode.util.u;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$mipmap;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.base.widget.f;
import com.transsion.shorttv.bean.Cover;
import com.transsion.shorttv.bean.OperateItem;
import com.transsion.shorttv.bean.ShortTvItemType;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.adapter.s;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class ShortTvTrendingProvider extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final String f65377e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f65378f;

    public ShortTvTrendingProvider(String str, boolean z10) {
        Intrinsics.h(str, "pageName");
        this.f65377e = str;
        this.f65378f = z10;
    }

    /* access modifiers changed from: private */
    public static final void A(BaseViewHolder baseViewHolder, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        baseViewHolder.itemView.performClick();
    }

    private final void B(AppCompatImageView appCompatImageView, Subject subject) {
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new ShortTvTrendingProvider$loadBuiltInCover$1(subject, appCompatImageView, (Continuation<? super ShortTvTrendingProvider$loadBuiltInCover$1>) null), 3, (Object) null);
    }

    private final void C(AppCompatImageView appCompatImageView, Subject subject) {
        String str;
        String str2;
        String thumbnail;
        String url;
        b.a aVar = b.f64415a;
        Context context = appCompatImageView.getContext();
        Intrinsics.g(context, "getContext(...)");
        Cover cover = subject.getCover();
        if (cover == null || (url = cover.getUrl()) == null) {
            str = "";
        } else {
            str = url;
        }
        int i11 = R$color.short_tv_module_04;
        Cover cover2 = subject.getCover();
        if (cover2 == null || (thumbnail = cover2.getThumbnail()) == null) {
            str2 = "";
        } else {
            str2 = thumbnail;
        }
        b.a.m(aVar, context, appCompatImageView, str, i11, 0, false, str2, false, false, false, false, false, 0, 8112, (Object) null);
    }

    public int l() {
        return ShortTvItemType.TRENDING.ordinal();
    }

    public int m() {
        return R$layout.short_tv_item_trending;
    }

    /* renamed from: z */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        boolean z10;
        String str;
        int i11;
        String str2;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(operateItem, "data");
        Subject feedsSubject = operateItem.getFeedsSubject();
        if (feedsSubject != null) {
            if (feedsSubject.getNonAdDelegate() != null) {
                ((FrameLayout) baseViewHolder.getView(R$id.flAdContainer)).setVisibility(0);
                ((Group) baseViewHolder.getView(R$id.group)).setVisibility(8);
                ur.b bVar = ur.b.f77325a;
                Context k11 = k();
                BiddingNativeManager nonAdDelegate = feedsSubject.getNonAdDelegate();
                BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = null;
                if (nonAdDelegate != null) {
                    str2 = nonAdDelegate.getSceneId();
                } else {
                    str2 = null;
                }
                r a11 = bVar.a(k11, str2);
                NativeWrapperAdView nativeWrapperAdView = (NativeWrapperAdView) baseViewHolder.getViewOrNull(R$id.flAdContainer);
                if (nativeWrapperAdView != null) {
                    BiddingNativeManager nonAdDelegate2 = feedsSubject.getNonAdDelegate();
                    BiddingNativeManager nonAdDelegate3 = feedsSubject.getNonAdDelegate();
                    if (nonAdDelegate3 != null) {
                        biddingIntermediateMaterialBean = nonAdDelegate3.n0();
                    }
                    nativeWrapperAdView.bindNativeView(nonAdDelegate2, a11, biddingIntermediateMaterialBean);
                    return;
                }
                return;
            }
            ((FrameLayout) baseViewHolder.getView(R$id.flAdContainer)).setVisibility(8);
            ((Group) baseViewHolder.getView(R$id.group)).setVisibility(0);
            AppCompatImageView appCompatImageView = (AppCompatImageView) baseViewHolder.getView(R$id.iv_cover);
            if (feedsSubject.getBuiltIn()) {
                B(appCompatImageView, feedsSubject);
            } else {
                C(appCompatImageView, feedsSubject);
            }
            TextView textView = (TextView) baseViewHolder.getView(R$id.tv_title);
            textView.setText(feedsSubject.getTitle());
            int i12 = 1;
            if (new StaticLayout(feedsSubject.getTitle(), textView.getPaint(), y.e() - a0.a(139.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getLineCount() > 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            TextView textView2 = (TextView) baseViewHolder.getView(R$id.tv_type);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String releaseDate = feedsSubject.getReleaseDate();
            if (!(releaseDate == null || releaseDate.length() == 0)) {
                Date l11 = c0.l(feedsSubject.getReleaseDate(), "yyyy-MM-dd");
                Calendar instance = Calendar.getInstance();
                instance.setTime(l11);
                spannableStringBuilder.append(String.valueOf(instance.get(1)));
            }
            String[] a12 = u.a(feedsSubject.getGenre(), ",");
            if (a12 != null) {
                for (String append : a12) {
                    spannableStringBuilder.append(" · ").append(append);
                }
            }
            String countryName = feedsSubject.getCountryName();
            if (!(countryName == null || countryName.length() == 0)) {
                spannableStringBuilder.append(" · ").append(feedsSubject.getCountryName());
            }
            textView2.setText(spannableStringBuilder);
            List tags = feedsSubject.getTags();
            if (tags == null) {
                tags = new ArrayList();
            }
            RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.rv_list);
            if (tags.isEmpty()) {
                yr.b.b(recyclerView);
            } else {
                s sVar = new s(CollectionsKt.U0(tags));
                sVar.w1(new u(baseViewHolder));
                FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(recyclerView.getContext());
                flexboxLayoutManager.c0(0);
                flexboxLayoutManager.d0(1);
                flexboxLayoutManager.e0(0);
                recyclerView.setLayoutManager(flexboxLayoutManager);
                if (recyclerView.getItemDecorationCount() <= 0) {
                    recyclerView.addItemDecoration(new f(a0.a(4.0f)));
                }
                recyclerView.setAdapter(sVar);
                yr.b.e(recyclerView);
            }
            TextView textView3 = (TextView) baseViewHolder.getView(R$id.tv_desc);
            if (!z10) {
                i12 = 2;
            }
            textView3.setMaxLines(i12);
            String str3 = this.f65377e;
            if (Intrinsics.c(str3, "minitv_explore")) {
                textView3.setText(feedsSubject.getDescription());
            } else if (Intrinsics.c(str3, "minitv_favorite")) {
                textView3.setText(feedsSubject.getTotalEpisode() + " EPs");
            }
            TextView textView4 = (TextView) baseViewHolder.getView(R$id.btn_download);
            if (this.f65378f) {
                str = Utils.a().getString(R$string.short_tv_download);
            } else {
                str = Utils.a().getString(R$string.short_tv_play);
            }
            textView4.setText(str);
            if (this.f65378f) {
                i11 = R$mipmap.short_tv_ic_download_white;
            } else {
                i11 = R$mipmap.short_tv_ic_play_white_trending;
            }
            textView4.setCompoundDrawablesWithIntrinsicBounds(i11, 0, 0, 0);
        }
    }
}
