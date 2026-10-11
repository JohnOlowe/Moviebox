package com.transsion.search_pugc.fragment.result.provider;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.R$plurals;
import com.transsion.baseui.util.j;
import com.transsion.baseui.util.k;
import com.transsion.baseui.util.q;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.R$string;
import com.transsion.search_pugc.bean.SearchResultItem;
import com.transsion.search_pugc.constant.SearchType;
import com.transsion.search_pugc.constant.a;
import com.transsion.search_pugc.g;
import com.transsion.ugcvideodetail.api.UGCVideoType;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class c extends BaseItemProvider implements t {

    /* renamed from: e  reason: collision with root package name */
    private final /* synthetic */ t f64653e;

    public c(t tVar) {
        Intrinsics.h(tVar, "reportable");
        this.f64653e = tVar;
    }

    /* renamed from: A */
    public void b(BaseViewHolder baseViewHolder, SearchResultItem searchResultItem) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(searchResultItem, WebConstants.FIELD_ITEM);
        if (Intrinsics.c(searchResultItem.getTopicType(), "UGC_COLLECTION")) {
            y(baseViewHolder, searchResultItem);
        } else {
            z(baseViewHolder, searchResultItem);
        }
    }

    public void a(UGCVideo uGCVideo, int i11) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.f64653e.a(uGCVideo, i11);
    }

    public void c(UGCVideo uGCVideo, int i11) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.f64653e.c(uGCVideo, i11);
    }

    public void d(SearchResultItem searchResultItem, int i11) {
        Intrinsics.h(searchResultItem, WebConstants.FIELD_ITEM);
        this.f64653e.d(searchResultItem, i11);
    }

    public void e(UGCVideo uGCVideo, int i11) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.f64653e.e(uGCVideo, i11);
    }

    public int l() {
        return SearchType.UGC_VIDEO.ordinal();
    }

    public int m() {
        return R$layout.provider_result_common;
    }

    public final void y(BaseViewHolder baseViewHolder, SearchResultItem searchResultItem) {
        List<UGCVideo> videos;
        UGCVideo uGCVideo;
        String str;
        SpannableString spannableString;
        String str2;
        int i11;
        String thumbnail;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(searchResultItem, WebConstants.FIELD_ITEM);
        UGCCollection collection = searchResultItem.getCollection();
        if (collection != null && (videos = collection.getVideos()) != null && (uGCVideo = (UGCVideo) CollectionsKt.k0(videos)) != null) {
            boolean c11 = Intrinsics.c(uGCVideo.getCategory(), UGCVideoType.EDUCATION.getValue());
            boolean c12 = Intrinsics.c(uGCVideo.getCategory(), UGCVideoType.SHORT_TV.getValue());
            f.b m11 = f.f61182a.m(k());
            Cover cover = uGCVideo.getCover();
            String str3 = "";
            if (cover == null || (str = cover.getUrl()) == null) {
                str = str3;
            }
            f.b g11 = m11.g(str);
            Cover cover2 = uGCVideo.getCover();
            if (!(cover2 == null || (thumbnail = cover2.getThumbnail()) == null)) {
                str3 = thumbnail;
            }
            g11.l(str3).d((ImageView) baseViewHolder.getView(R$id.iv_cover));
            int i12 = R$id.tv_title;
            String title = collection.getTitle();
            if (title != null) {
                spannableString = a.d(title, k(), g.f61110h.a(k()).e());
            } else {
                spannableString = null;
            }
            baseViewHolder.setText(i12, (CharSequence) spannableString);
            Integer videoNum = collection.getVideoNum();
            if (videoNum != null) {
                int intValue = videoNum.intValue();
                int i13 = R$id.tv_view_resource_tag;
                Resources resources = k().getResources();
                if (c12) {
                    i11 = R$plurals.episodes_count_text;
                } else {
                    i11 = R$plurals.videos_count_text;
                }
                baseViewHolder.setText(i13, (CharSequence) resources.getQuantityString(i11, intValue, new Object[]{Integer.valueOf(intValue)}));
            }
            if (c11) {
                baseViewHolder.setGone(R$id.iv_view_resource_tag, false);
            } else {
                UGCVideoTypeKt.i((ImageView) baseViewHolder.getView(R$id.iv_view_resource_tag), uGCVideo, (Integer) null, 4, (Object) null);
            }
            baseViewHolder.setVisible(R$id.v_corner, false);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String watchNum = collection.getWatchNum();
            if (watchNum != null) {
                str2 = a.l(watchNum);
            } else {
                str2 = null;
            }
            spannableStringBuilder.append(str2 + " " + k().getString(R$string.views));
            String string = k().getString(UGCVideoTypeKt.g(uGCVideo.getCategory()));
            Intrinsics.g(string, "getString(...)");
            baseViewHolder.setText(R$id.tv_info, (CharSequence) q.g(CollectionsKt.q(new k.b(string, Integer.valueOf(R$color.white_80)), new k.b(j.c(uGCVideo.getWatchNum(), k()), Integer.valueOf(R$color.white_60))), k(), false, 4, (Object) null));
            UGCVideoTypeKt.i((ImageView) baseViewHolder.getView(R$id.ivInfoIcon), uGCVideo, (Integer) null, 4, (Object) null);
        }
    }

    public final void z(BaseViewHolder baseViewHolder, SearchResultItem searchResultItem) {
        String str;
        SpannableString spannableString;
        String str2;
        boolean z10;
        int i11;
        String str3;
        boolean z11;
        String str4;
        String str5;
        String str6;
        String str7;
        String watchNum;
        Long duration;
        String title;
        Cover cover;
        String thumbnail;
        Cover cover2;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(searchResultItem, WebConstants.FIELD_ITEM);
        AppCompatImageView appCompatImageView = (AppCompatImageView) baseViewHolder.getView(R$id.ivInfoIcon);
        UGCVideo video = searchResultItem.getVideo();
        if (video != null) {
            jg.c.k(appCompatImageView);
            UGCVideoTypeKt.i(appCompatImageView, video, (Integer) null, 4, (Object) null);
        } else {
            jg.c.g(appCompatImageView);
        }
        f.b m11 = f.f61182a.m(k());
        UGCVideo video2 = searchResultItem.getVideo();
        String str8 = "";
        if (video2 == null || (cover2 = video2.getCover()) == null || (str = cover2.getUrl()) == null) {
            str = str8;
        }
        f.b g11 = m11.g(str);
        UGCVideo video3 = searchResultItem.getVideo();
        if (!(video3 == null || (cover = video3.getCover()) == null || (thumbnail = cover.getThumbnail()) == null)) {
            str8 = thumbnail;
        }
        g11.l(str8).d((ImageView) baseViewHolder.getView(R$id.iv_cover));
        int i12 = R$id.tv_title;
        UGCVideo video4 = searchResultItem.getVideo();
        if (video4 == null || (title = video4.getTitle()) == null) {
            spannableString = null;
        } else {
            spannableString = a.d(title, k(), g.f61110h.a(k()).e());
        }
        baseViewHolder.setText(i12, (CharSequence) spannableString);
        int i13 = R$id.tv_view_resource_tag;
        UGCVideo video5 = searchResultItem.getVideo();
        if (video5 == null || (duration = video5.getDuration()) == null) {
            str2 = null;
        } else {
            str2 = a.j(duration.longValue());
        }
        baseViewHolder.setText(i13, (CharSequence) str2);
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) baseViewHolder.getView(R$id.iv_view_resource_tag);
        UGCVideo video6 = searchResultItem.getVideo();
        if (video6 != null) {
            z10 = video6.isVerticalImmStyle();
        } else {
            z10 = false;
        }
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        appCompatImageView2.setVisibility(i11);
        appCompatImageView2.setImageResource(R$drawable.ic_tag_ugc_shorts_search);
        int i14 = R$id.v_corner;
        UGCVideo video7 = searchResultItem.getVideo();
        if (video7 != null) {
            str3 = video7.getCorner();
        } else {
            str3 = null;
        }
        if (str3 == null || str3.length() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        baseViewHolder.setVisible(i14, !z11);
        int i15 = R$id.tv_view_resource_corner;
        UGCVideo video8 = searchResultItem.getVideo();
        if (video8 != null) {
            str4 = video8.getCorner();
        } else {
            str4 = null;
        }
        baseViewHolder.setText(i15, (CharSequence) str4);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        UGCVideo video9 = searchResultItem.getVideo();
        if (video9 == null || (watchNum = video9.getWatchNum()) == null) {
            str5 = null;
        } else {
            str5 = a.l(watchNum);
        }
        spannableStringBuilder.append(str5 + " " + k().getString(R$string.views));
        Context k11 = k();
        UGCVideo video10 = searchResultItem.getVideo();
        if (video10 != null) {
            str6 = video10.getCategory();
        } else {
            str6 = null;
        }
        String string = k11.getString(UGCVideoTypeKt.g(str6));
        Intrinsics.g(string, "getString(...)");
        k.b bVar = new k.b(string, Integer.valueOf(R$color.white_80));
        UGCVideo video11 = searchResultItem.getVideo();
        if (video11 != null) {
            str7 = video11.getWatchNum();
        } else {
            str7 = null;
        }
        baseViewHolder.setText(R$id.tv_info, (CharSequence) q.g(CollectionsKt.q(bVar, new k.b(j.c(str7, k()), Integer.valueOf(R$color.white_60))), k(), false, 4, (Object) null));
    }
}
