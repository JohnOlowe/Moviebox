package com.transsion.shorttv.ui.adapter;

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
import com.transsion.shorttv.bean.Subject;
import com.transsion.web.api.WebConstants;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import r6.i;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u00020\r*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u00020\r*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00152\u000e\u0010\u0014\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/transsion/shorttv/ui/adapter/ShortTVTrendingAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/shorttv/bean/Subject;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "", "pageName", "", "isDownloadBtn", "<init>", "(Ljava/lang/String;Z)V", "Landroidx/appcompat/widget/AppCompatImageView;", "item", "", "E1", "(Landroidx/appcompat/widget/AppCompatImageView;Lcom/transsion/shorttv/bean/Subject;)V", "F1", "holder", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/shorttv/bean/Subject;)V", "baseQuickAdapter", "Lr6/f;", "b", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;)Lr6/f;", "F", "Ljava/lang/String;", "G", "Z", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ShortTVTrendingAdapter extends BaseQuickAdapter implements i {
    private final String F;
    private final boolean G;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTVTrendingAdapter(String str, boolean z10) {
        super(R$layout.short_tv_item_trending, (List) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(str, "pageName");
        this.F = str;
        this.G = z10;
    }

    /* access modifiers changed from: private */
    public static final void D1(BaseViewHolder baseViewHolder, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        baseViewHolder.itemView.performClick();
    }

    private final void E1(AppCompatImageView appCompatImageView, Subject subject) {
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new ShortTVTrendingAdapter$loadBuiltInCover$1(subject, appCompatImageView, (Continuation<? super ShortTVTrendingAdapter$loadBuiltInCover$1>) null), 3, (Object) null);
    }

    private final void F1(AppCompatImageView appCompatImageView, Subject subject) {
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

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void F(BaseViewHolder baseViewHolder, Subject subject) {
        int i11;
        boolean z10;
        String str;
        int i12;
        String str2;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(subject, WebConstants.FIELD_ITEM);
        View view = baseViewHolder.getView(R$id.tv_title_trending);
        if (subject.getShowTitle()) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        view.setVisibility(i11);
        if (subject.getNonAdDelegate() != null) {
            ((FrameLayout) baseViewHolder.getView(R$id.flAdContainer)).setVisibility(0);
            ((Group) baseViewHolder.getView(R$id.group)).setVisibility(8);
            ur.b bVar = ur.b.f77325a;
            Context context = getContext();
            BiddingNativeManager nonAdDelegate = subject.getNonAdDelegate();
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = null;
            if (nonAdDelegate != null) {
                str2 = nonAdDelegate.getSceneId();
            } else {
                str2 = null;
            }
            r a11 = bVar.a(context, str2);
            NativeWrapperAdView nativeWrapperAdView = (NativeWrapperAdView) baseViewHolder.getViewOrNull(R$id.flAdContainer);
            if (nativeWrapperAdView != null) {
                BiddingNativeManager nonAdDelegate2 = subject.getNonAdDelegate();
                BiddingNativeManager nonAdDelegate3 = subject.getNonAdDelegate();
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
        if (subject.getBuiltIn()) {
            E1(appCompatImageView, subject);
        } else {
            F1(appCompatImageView, subject);
        }
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_title);
        textView.setText(subject.getTitle());
        int i13 = 1;
        if (new StaticLayout(subject.getTitle(), textView.getPaint(), y.e() - a0.a(139.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getLineCount() > 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        TextView textView2 = (TextView) baseViewHolder.getView(R$id.tv_type);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String releaseDate = subject.getReleaseDate();
        if (!(releaseDate == null || releaseDate.length() == 0)) {
            Date l11 = c0.l(subject.getReleaseDate(), "yyyy-MM-dd");
            Calendar instance = Calendar.getInstance();
            instance.setTime(l11);
            spannableStringBuilder.append(String.valueOf(instance.get(1)));
        }
        String[] a12 = u.a(subject.getGenre(), ",");
        if (a12 != null) {
            for (String append : a12) {
                spannableStringBuilder.append(" · ").append(append);
            }
        }
        String countryName = subject.getCountryName();
        if (!(countryName == null || countryName.length() == 0)) {
            spannableStringBuilder.append(" · ").append(subject.getCountryName());
        }
        textView2.setText(spannableStringBuilder);
        List tags = subject.getTags();
        if (tags == null) {
            tags = new ArrayList();
        }
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.rv_list);
        if (tags.isEmpty()) {
            yr.b.b(recyclerView);
        } else {
            s sVar = new s(CollectionsKt.U0(tags));
            sVar.w1(new e(baseViewHolder));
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
            i13 = 2;
        }
        textView3.setMaxLines(i13);
        String str3 = this.F;
        if (Intrinsics.c(str3, "minitv_explore")) {
            textView3.setText(subject.getDescription());
        } else if (Intrinsics.c(str3, "minitv_favorite")) {
            textView3.setText(subject.getTotalEpisode() + " EPs");
        }
        TextView textView4 = (TextView) baseViewHolder.getView(R$id.btn_download);
        if (this.G) {
            str = Utils.a().getString(R$string.short_tv_download);
        } else {
            str = Utils.a().getString(R$string.short_tv_play);
        }
        textView4.setText(str);
        if (this.G) {
            i12 = R$mipmap.short_tv_ic_download_white;
        } else {
            i12 = R$mipmap.short_tv_ic_play_white_trending;
        }
        textView4.setCompoundDrawablesWithIntrinsicBounds(i12, 0, 0, 0);
    }

    public r6.f b(BaseQuickAdapter baseQuickAdapter) {
        Intrinsics.h(baseQuickAdapter, "baseQuickAdapter");
        return new r6.f(baseQuickAdapter);
    }
}
