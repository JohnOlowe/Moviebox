package com.transsion.home.adapter.operateUGC.adapter;

import ak.k;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.baseui.R$string;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.j;
import com.transsion.baseui.util.q;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCreator;
import com.transsion.web.api.WebConstants;
import ej.f;
import hl.d;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import ov.c;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B+\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0014\u0010\"\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001f¨\u0006#"}, d2 = {"Lcom/transsion/home/adapter/operateUGC/adapter/MovieRankUGCAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/ugcvideodetail/api/bean/UGCContent;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "layoutResId", "Lcom/transsion/home/bean/OperateItem;", "operateItem", "tabId", "", "isTablet", "<init>", "(ILcom/transsion/home/bean/OperateItem;IZ)V", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "item", "pos", "", "F1", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;I)V", "E1", "Landroid/view/ViewGroup;", "parent", "viewType", "y0", "(Landroid/view/ViewGroup;I)Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/ugcvideodetail/api/bean/UGCContent;)V", "F", "Lcom/transsion/home/bean/OperateItem;", "G", "I", "H", "itemWidth", "itemHeight", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MovieRankUGCAdapter extends BaseQuickAdapter {
    public static final int J = 8;
    private final OperateItem F;
    private final int G;
    private final int H;
    private final int I;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MovieRankUGCAdapter(int i11, OperateItem operateItem, int i12, boolean z10, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? R$layout.item_ugc_movie_rank : i11, operateItem, i12, z10);
    }

    /* access modifiers changed from: private */
    public static final void D1(UGCVideo uGCVideo, MovieRankUGCAdapter movieRankUGCAdapter, int i11, View view) {
        String str;
        Integer valueOf = Integer.valueOf(movieRankUGCAdapter.G);
        OperateItem operateItem = movieRankUGCAdapter.F;
        if (operateItem != null) {
            str = operateItem.getOpId();
        } else {
            str = null;
        }
        c.h(uGCVideo, valueOf, str);
        movieRankUGCAdapter.E1(uGCVideo, i11);
    }

    private final void E1(UGCVideo uGCVideo, int i11) {
        d.a.g(d.f61692c, this.G, i11, this.F, uGCVideo, (Map) null, 16, (Object) null);
    }

    private final void F1(UGCVideo uGCVideo, int i11) {
        d.a.e(d.f61692c, this.G, i11, this.F, uGCVideo, (Map) null, 16, (Object) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void F(BaseViewHolder baseViewHolder, UGCContent uGCContent) {
        List list;
        String str;
        String nickname;
        String str2;
        String str3;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(uGCContent, WebConstants.FIELD_ITEM);
        int e11 = k.e(getData(), uGCContent);
        z(baseViewHolder, getItemViewType(e11));
        UGCVideo video = uGCContent.getVideo();
        if (video != null) {
            ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getViewOrNull(R$id.home_ugc_movie_rank_image);
            String str4 = "";
            String str5 = null;
            if (shapeableImageView != null) {
                if (video.getBuiltIn()) {
                    t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new MovieRankUGCAdapter$convert$1$1(video, shapeableImageView, (Continuation<? super MovieRankUGCAdapter$convert$1$1>) null), 3, (Object) null);
                } else {
                    f.a aVar = f.f61182a;
                    Context context = shapeableImageView.getContext();
                    Intrinsics.g(context, "getContext(...)");
                    f.b m11 = aVar.m(context);
                    Cover cover = video.getCover();
                    if (cover == null || (str2 = cover.getUrl()) == null) {
                        str2 = str4;
                    }
                    f.b g11 = m11.g(str2);
                    Cover cover2 = video.getCover();
                    if (cover2 == null || (str3 = cover2.getThumbnail()) == null) {
                        str3 = str4;
                    }
                    g11.l(str3).m(this.H).d(shapeableImageView);
                }
            }
            TextView textView = (TextView) baseViewHolder.getViewOrNull(R$id.home_ugc_movie_rank_title);
            if (textView != null) {
                textView.setText(video.getTitle());
            }
            baseViewHolder.setText(R$id.home_ugc_movie_rank_corner, (CharSequence) video.getCorner());
            ImageView imageView = (ImageView) baseViewHolder.getViewOrNull(R$id.home_ugc_movie_rank_type_icon);
            if (imageView != null) {
                UGCVideoTypeKt.i(imageView, video, (Integer) null, 4, (Object) null);
            }
            baseViewHolder.setText(R$id.home_ugc_movie_rank_time_text, (CharSequence) video.getTimeOrCount(getContext()));
            baseViewHolder.setText(R$id.home_ugc_movie_rank_title, (CharSequence) video.getTitle());
            if (video.isVerticalImmStyle()) {
                list = CollectionsKt.q("special_#shorts_icon", Utils.a().getString(R$string.ugc_video_shorts), j.c(video.getWatchNum(), getContext()));
            } else {
                if (HomeTabId.Companion.h(Integer.valueOf(this.G), false)) {
                    UGCVideoCreator creator = video.getCreator();
                    if (creator != null) {
                        str5 = creator.getNickname();
                    }
                    if (!(str5 == null || str5.length() == 0)) {
                        String c11 = j.c(video.getWatchNum(), getContext());
                        UGCVideoCreator creator2 = video.getCreator();
                        if (!(creator2 == null || (nickname = creator2.getNickname()) == null)) {
                            str4 = nickname;
                        }
                        list = CollectionsKt.q(c11, "special_#user_icon", str4);
                    }
                }
                String c12 = j.c(video.getWatchNum(), getContext());
                long j11 = 0;
                if (this.G == HomeTabId.UGC_Trending.getValue()) {
                    Long publishTime = video.getPublishTime();
                    if (publishTime != null) {
                        j11 = publishTime.longValue();
                    }
                    str = TimeUtilKt.j(j11);
                } else {
                    Long publishTime2 = video.getPublishTime();
                    if (publishTime2 != null) {
                        j11 = publishTime2.longValue();
                    }
                    str = TimeUtilKt.i(j11);
                }
                list = CollectionsKt.q(c12, str);
            }
            baseViewHolder.setText(R$id.home_ugc_movie_rank_subtitle, (CharSequence) q.e(list, getContext()));
            F1(video, e11);
            baseViewHolder.itemView.setOnClickListener(new b(video, this, e11));
        }
    }

    /* access modifiers changed from: protected */
    public BaseViewHolder y0(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        BaseViewHolder y02 = super.y0(viewGroup, i11);
        ShapeableImageView shapeableImageView = (ShapeableImageView) y02.getViewOrNull(R$id.home_ugc_movie_rank_image);
        if (shapeableImageView != null) {
            shapeableImageView.getLayoutParams().width = this.H;
            shapeableImageView.getLayoutParams().height = this.I;
        }
        return y02;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MovieRankUGCAdapter(int i11, OperateItem operateItem, int i12, boolean z10) {
        super(i11, (List) null, 2, (DefaultConstructorMarker) null);
        int i13 = 2;
        this.F = operateItem;
        this.G = i12;
        i13 = z10 ? 3 : i13;
        int a11 = a0.a((((float) (((a0.b((float) RangesKt.i(y.e(), y.c())) - 12) - (i13 * 8)) - 12)) * 1.0f) / ((float) i13));
        this.H = a11;
        this.I = (int) (((float) a11) * 0.56f);
    }
}
