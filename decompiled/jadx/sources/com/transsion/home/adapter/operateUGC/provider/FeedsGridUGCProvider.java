package com.transsion.home.adapter.operateUGC.provider;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.baseui.R$string;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.j;
import com.transsion.baseui.util.q;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.trending.provider.b;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCreator;
import com.transsion.web.api.WebConstants;
import com.transsion.wrapperad.R$color;
import dk.a;
import ej.f;
import hl.d;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import ov.c;

/* compiled from: source */
public final class FeedsGridUGCProvider extends b {

    /* renamed from: e  reason: collision with root package name */
    private final int f53429e;

    /* renamed from: f  reason: collision with root package name */
    private final int f53430f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f53431g = LazyKt.b(new f(this));

    public FeedsGridUGCProvider(int i11, int i12) {
        this.f53429e = i12;
        this.f53430f = (y.e() - a.a(((float) ((i11 - 1) * 8)) + 24.0f)) / i11;
    }

    /* access modifiers changed from: private */
    public static final void G(OperateItem operateItem, FeedsGridUGCProvider feedsGridUGCProvider, BaseViewHolder baseViewHolder, View view) {
        UGCVideo feedsUGCVideo = operateItem.getFeedsUGCVideo();
        if (feedsUGCVideo != null) {
            Integer valueOf = Integer.valueOf(feedsGridUGCProvider.f53429e);
            String opId = operateItem.getOpId();
            if (opId == null) {
                OperateItem originalOperateItem = operateItem.getOriginalOperateItem();
                if (originalOperateItem != null) {
                    opId = originalOperateItem.getOpId();
                } else {
                    opId = null;
                }
            }
            c.h(feedsUGCVideo, valueOf, opId);
        }
        d.f61692c.c(baseViewHolder.getLayoutPosition(), operateItem, feedsGridUGCProvider.f53429e);
    }

    private final d H() {
        return (d) this.f53431g.getValue();
    }

    /* access modifiers changed from: private */
    public static final d I(FeedsGridUGCProvider feedsGridUGCProvider) {
        return new d(SubTabFragment.f54435u.a(feedsGridUGCProvider.f53429e));
    }

    /* renamed from: F */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        String ugcVideoId;
        List list;
        String str;
        long j11;
        long j12;
        String nickname;
        String str2;
        String str3;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        UGCVideo feedsUGCVideo = operateItem.getFeedsUGCVideo();
        if (feedsUGCVideo != null && (ugcVideoId = feedsUGCVideo.getUgcVideoId()) != null && ugcVideoId.length() != 0) {
            ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getViewOrNull(R$id.main_op_trending_grid_image);
            String str4 = "";
            String str5 = null;
            if (shapeableImageView != null) {
                if (feedsUGCVideo.getBuiltIn()) {
                    t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new FeedsGridUGCProvider$convert$1$1(feedsUGCVideo, shapeableImageView, (Continuation<? super FeedsGridUGCProvider$convert$1$1>) null), 3, (Object) null);
                } else {
                    f.a aVar = f.f61182a;
                    Context context = shapeableImageView.getContext();
                    Intrinsics.g(context, "getContext(...)");
                    f.b m11 = aVar.m(context);
                    Cover cover = feedsUGCVideo.getCover();
                    if (cover == null || (str2 = cover.getUrl()) == null) {
                        str2 = str4;
                    }
                    f.b m12 = m11.g(str2).m(this.f53430f);
                    Cover cover2 = feedsUGCVideo.getCover();
                    if (cover2 == null || (str3 = cover2.getThumbnail()) == null) {
                        str3 = str4;
                    }
                    m12.l(str3).i(R$color.module_01).d(shapeableImageView);
                }
            }
            TextView textView = (TextView) baseViewHolder.getViewOrNull(R$id.main_op_trending_grid_title);
            if (textView != null) {
                textView.setText(feedsUGCVideo.getTitle());
            }
            baseViewHolder.setText(R$id.main_op_trending_grid_corner, (CharSequence) feedsUGCVideo.getCorner());
            int i11 = this.f53429e;
            HomeTabId.a aVar2 = HomeTabId.Companion;
            if (i11 == aVar2.g()) {
                ImageView imageView = (ImageView) baseViewHolder.getViewOrNull(R$id.main_op_trending_grid_type_icon);
                if (imageView != null) {
                    UGCVideoTypeKt.i(imageView, feedsUGCVideo, (Integer) null, 4, (Object) null);
                }
            } else {
                baseViewHolder.setGone(R$id.main_op_trending_grid_type_icon, true);
            }
            baseViewHolder.setText(R$id.main_op_trending_grid_time_text, (CharSequence) feedsUGCVideo.getTimeOrCount(k()));
            baseViewHolder.setText(R$id.main_op_trending_grid_title, (CharSequence) feedsUGCVideo.getTitle());
            if (feedsUGCVideo.isVerticalImmStyle()) {
                list = CollectionsKt.q("special_#shorts_icon", Utils.a().getString(R$string.ugc_video_shorts), j.c(feedsUGCVideo.getWatchNum(), k()));
            } else {
                if (aVar2.h(Integer.valueOf(this.f53429e), false)) {
                    UGCVideoCreator creator = feedsUGCVideo.getCreator();
                    if (creator != null) {
                        str5 = creator.getNickname();
                    }
                    if (!(str5 == null || str5.length() == 0)) {
                        String c11 = j.c(feedsUGCVideo.getWatchNum(), k());
                        UGCVideoCreator creator2 = feedsUGCVideo.getCreator();
                        if (!(creator2 == null || (nickname = creator2.getNickname()) == null)) {
                            str4 = nickname;
                        }
                        list = CollectionsKt.q(c11, "special_#user_icon", str4);
                    }
                }
                String c12 = j.c(feedsUGCVideo.getWatchNum(), k());
                if (this.f53429e == HomeTabId.UGC_Trending.getValue()) {
                    Long publishTime = feedsUGCVideo.getPublishTime();
                    if (publishTime != null) {
                        j12 = publishTime.longValue();
                    } else {
                        j12 = 0;
                    }
                    str = TimeUtilKt.j(j12);
                } else {
                    Long publishTime2 = feedsUGCVideo.getPublishTime();
                    if (publishTime2 != null) {
                        j11 = publishTime2.longValue();
                    } else {
                        j11 = 0;
                    }
                    str = TimeUtilKt.i(j11);
                }
                list = CollectionsKt.q(c12, str);
            }
            baseViewHolder.setText(R$id.main_op_trending_grid_subtitle, (CharSequence) q.e(list, k()));
            baseViewHolder.itemView.setOnClickListener(new g(operateItem, this, baseViewHolder));
            if (this.f53429e != HomeTabId.UGC_Trending.getValue()) {
                H().a(operateItem, baseViewHolder.getLayoutPosition(), 0);
            }
        }
    }

    public int l() {
        return PostItemType.TRENDING_FEES_GRID.ordinal();
    }

    public int m() {
        return R$layout.provider_ugc_item_grid;
    }
}
