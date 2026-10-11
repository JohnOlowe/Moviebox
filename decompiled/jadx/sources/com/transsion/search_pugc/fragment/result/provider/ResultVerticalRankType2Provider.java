package com.transsion.search_pugc.fragment.result.provider;

import android.text.SpannableString;
import android.widget.ImageView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.util.j;
import com.transsion.baseui.util.k;
import com.transsion.baseui.util.q;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.search.R$drawable;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.R$string;
import com.transsion.search_pugc.bean.SearchResultItem;
import com.transsion.search_pugc.constant.SearchType;
import com.transsion.search_pugc.constant.a;
import com.transsion.search_pugc.g;
import com.transsion.ugcvideodetail.api.bean.UGCVerticalRank;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.List;
import jg.c;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class ResultVerticalRankType2Provider extends BaseItemProvider implements t {

    /* renamed from: e  reason: collision with root package name */
    private final /* synthetic */ t f64649e;

    public ResultVerticalRankType2Provider(t tVar) {
        Intrinsics.h(tVar, "reportable");
        this.f64649e = tVar;
    }

    public void a(UGCVideo uGCVideo, int i11) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.f64649e.a(uGCVideo, i11);
    }

    public void c(UGCVideo uGCVideo, int i11) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.f64649e.c(uGCVideo, i11);
    }

    public void d(SearchResultItem searchResultItem, int i11) {
        Intrinsics.h(searchResultItem, WebConstants.FIELD_ITEM);
        this.f64649e.d(searchResultItem, i11);
    }

    public void e(UGCVideo uGCVideo, int i11) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.f64649e.e(uGCVideo, i11);
    }

    public int l() {
        return SearchType.VERTICAL_RANK_TYPE2.ordinal();
    }

    public int m() {
        return R$layout.provider_result_vertical_rank_type2;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, SearchResultItem searchResultItem) {
        List<UGCVideo> videos;
        UGCVideo uGCVideo;
        String str;
        String str2;
        SpannableString spannableString;
        UGCVideo uGCVideo2;
        String str3;
        String thumbnail;
        UGCVideo uGCVideo3;
        String str4;
        String str5;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(searchResultItem, WebConstants.FIELD_ITEM);
        UGCVerticalRank verticalRank = searchResultItem.getVerticalRank();
        if (verticalRank != null && (videos = searchResultItem.getVerticalRank().getVideos()) != null && (uGCVideo = (UGCVideo) CollectionsKt.k0(videos)) != null) {
            f.a aVar = f.f61182a;
            f.b m11 = aVar.m(k());
            Cover cover = uGCVideo.getCover();
            String str6 = "";
            if (cover == null || (str = cover.getUrl()) == null) {
                str = str6;
            }
            f.b g11 = m11.g(str);
            Cover cover2 = uGCVideo.getCover();
            if (cover2 == null || (str2 = cover2.getThumbnail()) == null) {
                str2 = str6;
            }
            g11.l(str2).d((ImageView) baseViewHolder.getView(R$id.iv_cover));
            List<UGCVideo> videos2 = verticalRank.getVideos();
            if (videos2 == null || (uGCVideo3 = (UGCVideo) CollectionsKt.l0(videos2, 1)) == null) {
                Object unused = j.b((CoroutineContext) null, new ResultVerticalRankType2Provider$convert$2(baseViewHolder, (Continuation<? super ResultVerticalRankType2Provider$convert$2>) null), 1, (Object) null);
            } else {
                baseViewHolder.setVisible(R$id.iv_cover1, true);
                f.b m12 = aVar.m(k());
                Cover cover3 = uGCVideo3.getCover();
                if (cover3 == null || (str4 = cover3.getUrl()) == null) {
                    str4 = str6;
                }
                f.b g12 = m12.g(str4);
                Cover cover4 = uGCVideo.getCover();
                if (cover4 == null || (str5 = cover4.getThumbnail()) == null) {
                    str5 = str6;
                }
                g12.l(str5).d((ImageView) baseViewHolder.getView(R$id.iv_cover1));
            }
            List<UGCVideo> videos3 = verticalRank.getVideos();
            if (videos3 == null || (uGCVideo2 = (UGCVideo) CollectionsKt.l0(videos3, 2)) == null) {
                Object unused2 = j.b((CoroutineContext) null, new ResultVerticalRankType2Provider$convert$4(baseViewHolder, (Continuation<? super ResultVerticalRankType2Provider$convert$4>) null), 1, (Object) null);
            } else {
                baseViewHolder.setVisible(R$id.iv_cover2, true);
                f.b m13 = aVar.m(k());
                Cover cover5 = uGCVideo2.getCover();
                if (cover5 == null || (str3 = cover5.getUrl()) == null) {
                    str3 = str6;
                }
                f.b g13 = m13.g(str3);
                Cover cover6 = uGCVideo.getCover();
                if (!(cover6 == null || (thumbnail = cover6.getThumbnail()) == null)) {
                    str6 = thumbnail;
                }
                g13.l(str6).d((ImageView) baseViewHolder.getView(R$id.iv_cover2));
            }
            int i11 = R$id.tv_title;
            String title = verticalRank.getTitle();
            if (title != null) {
                spannableString = a.d(title, k(), g.f61110h.a(k()).e());
            } else {
                spannableString = null;
            }
            baseViewHolder.setText(i11, (CharSequence) spannableString);
            Integer count = verticalRank.getCount();
            if (count != null) {
                int intValue = count.intValue();
                if (intValue > 1) {
                    baseViewHolder.setText(R$id.tv_view_resource_tag, (CharSequence) k().getString(R$string.videos, new Object[]{Integer.valueOf(intValue)}));
                } else {
                    baseViewHolder.setText(R$id.tv_view_resource_tag, (CharSequence) k().getString(R$string.video, new Object[]{Integer.valueOf(intValue)}));
                }
            }
            c.g(baseViewHolder.getView(R$id.iv_view_resource_tag));
            k.a aVar2 = new k.a(R$drawable.ic_tag_collection);
            String string = k().getString(com.transsion.baseui.R$string.ugc_video_tv_collection);
            Intrinsics.g(string, "getString(...)");
            baseViewHolder.setText(R$id.tv_info, (CharSequence) q.g(CollectionsKt.q(aVar2, new k.b(string, Integer.valueOf(R$color.white_80)), new k.b(j.c(uGCVideo.getWatchNum(), k()), Integer.valueOf(R$color.white_60))), k(), false, 4, (Object) null));
        }
    }
}
