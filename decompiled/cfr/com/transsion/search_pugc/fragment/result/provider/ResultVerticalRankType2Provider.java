/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result.provider;

import android.content.Context;
import android.widget.ImageView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.util.j;
import com.transsion.baseui.util.k;
import com.transsion.baseui.util.k$a;
import com.transsion.baseui.util.k$b;
import com.transsion.baseui.util.q;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.search.R$drawable;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.R$string;
import com.transsion.search_pugc.bean.SearchResultItem;
import com.transsion.search_pugc.constant.SearchType;
import com.transsion.search_pugc.constant.a;
import com.transsion.search_pugc.fragment.result.provider.ResultVerticalRankType2Provider$convert$2;
import com.transsion.search_pugc.fragment.result.provider.ResultVerticalRankType2Provider$convert$4;
import com.transsion.search_pugc.fragment.result.provider.t;
import com.transsion.search_pugc.g;
import com.transsion.ugcvideodetail.api.bean.UGCVerticalRank;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import jg.c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;

public final class ResultVerticalRankType2Provider
extends BaseItemProvider
implements t {
    private final /* synthetic */ t e;

    public ResultVerticalRankType2Provider(t t8) {
        Intrinsics.h(t8, "reportable");
        this.e = t8;
    }

    public void a(UGCVideo uGCVideo, int n8) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.e.a(uGCVideo, n8);
    }

    public void c(UGCVideo uGCVideo, int n8) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.e.c(uGCVideo, n8);
    }

    public void d(SearchResultItem searchResultItem, int n8) {
        Intrinsics.h(searchResultItem, "item");
        this.e.d(searchResultItem, n8);
    }

    public void e(UGCVideo uGCVideo, int n8) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.e.e(uGCVideo, n8);
    }

    public int l() {
        return SearchType.VERTICAL_RANK_TYPE2.ordinal();
    }

    public int m() {
        return R$layout.provider_result_vertical_rank_type2;
    }

    public void y(BaseViewHolder baseViewHolder, SearchResultItem object) {
        int n8 = 2;
        int n9 = 1;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(object, "item");
        Object object2 = object.getVerticalRank();
        if (object2 == null) {
            return;
        }
        if ((object = object.getVerticalRank().getVideos()) != null && (object = (UGCVideo)CollectionsKt.k0((List)object)) != null) {
            int n10;
            int n11;
            int n12;
            Object object3;
            int n13;
            Object object4 = f.a;
            Object object5 = this.k();
            object5 = ((f$a)object4).m((Context)object5);
            Object object6 = object.getCover();
            Object object7 = "";
            if (object6 == null || (object6 = ((Cover)object6).getUrl()) == null) {
                object6 = object7;
            }
            object5 = ((f$b)object5).g((String)object6);
            object6 = object.getCover();
            if (object6 == null || (object6 = ((Cover)object6).getThumbnail()) == null) {
                object6 = object7;
            }
            object5 = ((f$b)object5).l((String)object6);
            int n14 = R$id.iv_cover;
            object6 = (ImageView)baseViewHolder.getView(n14);
            ((f$b)object5).d((ImageView)object6);
            object5 = ((UGCVerticalRank)object2).getVideos();
            n14 = 0;
            object6 = null;
            if (object5 != null && (object5 = (UGCVideo)CollectionsKt.l0((List)object5, n9)) != null) {
                n13 = R$id.iv_cover1;
                baseViewHolder.setVisible(n13, n9 != 0);
                object3 = this.k();
                object3 = ((f$a)object4).m((Context)object3);
                object5 = ((UGCVideo)object5).getCover();
                if (object5 == null || (object5 = ((Cover)object5).getUrl()) == null) {
                    object5 = object7;
                }
                object5 = object3.g((String)object5);
                object3 = object.getCover();
                if (object3 == null || (object3 = object3.getThumbnail()) == null) {
                    object3 = object7;
                }
                object5 = ((f$b)object5).l((String)object3);
                n13 = R$id.iv_cover1;
                object3 = (ImageView)baseViewHolder.getView(n13);
                ((f$b)object5).d((ImageView)object3);
            } else {
                object5 = new ResultVerticalRankType2Provider$convert$2(baseViewHolder, null);
                i.f(null, (Function2)object5, n9, null);
            }
            object5 = ((UGCVerticalRank)object2).getVideos();
            if (object5 != null && (object5 = (UGCVideo)CollectionsKt.l0((List)object5, n8)) != null) {
                n13 = R$id.iv_cover2;
                baseViewHolder.setVisible(n13, n9 != 0);
                object3 = this.k();
                object4 = ((f$a)object4).m((Context)object3);
                object5 = ((UGCVideo)object5).getCover();
                if (object5 == null || (object5 = ((Cover)object5).getUrl()) == null) {
                    object5 = object7;
                }
                object4 = ((f$b)object4).g((String)object5);
                object5 = object.getCover();
                if (object5 != null && (object5 = ((Cover)object5).getThumbnail()) != null) {
                    object7 = object5;
                }
                object4 = ((f$b)object4).l((String)object7);
                n12 = R$id.iv_cover2;
                object5 = (ImageView)baseViewHolder.getView(n12);
                ((f$b)object4).d((ImageView)object5);
            } else {
                object4 = new ResultVerticalRankType2Provider$convert$4(baseViewHolder, null);
                i.f(null, (Function2)object4, n9, null);
            }
            int n15 = R$id.tv_title;
            object5 = ((UGCVerticalRank)object2).getTitle();
            if (object5 != null) {
                object7 = this.k();
                object3 = g.h;
                Context context = this.k();
                object3 = object3.a(context).e();
                object5 = com.transsion.search_pugc.constant.a.d((String)object5, (Context)object7, (String)object3);
            } else {
                n12 = 0;
                object5 = null;
            }
            baseViewHolder.setText(n15, (CharSequence)object5);
            object2 = ((UGCVerticalRank)object2).getCount();
            if (object2 != null) {
                n11 = ((Number)object2).intValue();
                if (n11 > n9) {
                    n15 = R$id.tv_view_resource_tag;
                    object5 = this.k();
                    n10 = R$string.videos;
                    object2 = n11;
                    object3 = new Object[n9];
                    object3[0] = object2;
                    object2 = ((Context)object5).getString(n10, object3);
                    baseViewHolder.setText(n15, (CharSequence)object2);
                } else {
                    n15 = R$id.tv_view_resource_tag;
                    object5 = this.k();
                    n10 = R$string.video;
                    object2 = n11;
                    object3 = new Object[n9];
                    object3[0] = object2;
                    object2 = ((Context)object5).getString(n10, object3);
                    baseViewHolder.setText(n15, (CharSequence)object2);
                }
            }
            n11 = R$id.iv_view_resource_tag;
            c.g(baseViewHolder.getView(n11));
            n15 = R$drawable.ic_tag_collection;
            object2 = new k$a(n15);
            object5 = this.k();
            n10 = com.transsion.baseui.R$string.ugc_video_tv_collection;
            object5 = ((Context)object5).getString(n10);
            Intrinsics.g(object5, "getString(...)");
            object7 = R$color.white_80;
            object4 = new k$b((String)object5, (Integer)object7);
            object = object.getWatchNum();
            object7 = this.k();
            object = j.c((String)object, (Context)object7);
            n10 = R$color.white_60;
            object7 = n10;
            object5 = new k$b((String)object, (Integer)object7);
            int n16 = 3;
            object = new k[n16];
            object[0] = object2;
            object[n9] = object4;
            object[n8] = object5;
            object = CollectionsKt.q(object);
            n8 = R$id.tv_info;
            Context context = this.k();
            n11 = 4;
            object = q.g((List)object, context, false, n11, null);
            baseViewHolder.setText(n8, (CharSequence)object);
        }
    }
}

