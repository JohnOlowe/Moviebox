package com.transsnet.downloader.ugc.adapter.provider;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.baseui.R$string;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.j;
import com.transsion.baseui.util.q;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter;
import com.transsnet.downloader.ugc.adapter.c;
import dk.a;
import ej.f;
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
public final class UGCForYouStaggeredProvider extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final int f71603e = a.b(164);

    public int l() {
        return UGCDownloadStaggeredAdapter.ItemType.FOR_YOU.ordinal();
    }

    public int m() {
        return R$layout.adapter_ugc_foryou_staggered_item;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, c cVar) {
        List list;
        long j11;
        String str;
        String thumbnail;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(cVar, WebConstants.FIELD_ITEM);
        ViewGroup.LayoutParams layoutParams = baseViewHolder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.b) {
            ((StaggeredGridLayoutManager.b) layoutParams).c(false);
        }
        UGCVideo a11 = ((c.e) cVar).a();
        String ugcVideoId = a11.getUgcVideoId();
        if (ugcVideoId != null && ugcVideoId.length() != 0) {
            Context context = baseViewHolder.itemView.getContext();
            ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getViewOrNull(R$id.main_op_trending_grid_image);
            Integer num = null;
            if (shapeableImageView != null) {
                if (a11.getBuiltIn()) {
                    t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new UGCForYouStaggeredProvider$convert$1$1(a11, context, shapeableImageView, (Continuation<? super UGCForYouStaggeredProvider$convert$1$1>) null), 3, (Object) null);
                } else {
                    shapeableImageView.measure(0, 0);
                    f.a aVar = f.f61182a;
                    Intrinsics.e(context);
                    f.b m11 = aVar.m(context);
                    Cover cover = a11.getCover();
                    String str2 = "";
                    if (cover == null || (str = cover.getUrl()) == null) {
                        str = str2;
                    }
                    f.b m12 = m11.g(str).m(this.f71603e);
                    Cover cover2 = a11.getCover();
                    if (!(cover2 == null || (thumbnail = cover2.getThumbnail()) == null)) {
                        str2 = thumbnail;
                    }
                    m12.l(str2).d(shapeableImageView);
                }
            }
            TextView textView = (TextView) baseViewHolder.getViewOrNull(R$id.main_op_trending_grid_title);
            if (textView != null) {
                textView.setText(a11.getTitle());
            }
            baseViewHolder.setText(R$id.main_op_trending_grid_corner, (CharSequence) a11.getCorner());
            ImageView imageView = (ImageView) baseViewHolder.getViewOrNull(R$id.main_op_trending_grid_type_icon);
            if (imageView != null) {
                UGCVideoTypeKt.i(imageView, a11, (Integer) null, 4, (Object) null);
            }
            int i11 = R$id.main_op_trending_grid_time_text;
            Long duration = a11.getDuration();
            if (duration != null) {
                num = Integer.valueOf((int) duration.longValue());
            }
            baseViewHolder.setText(i11, (CharSequence) TimeUtilKt.a(num));
            if (a11.isVerticalImmStyle()) {
                String string = Utils.a().getString(R$string.ugc_video_shorts);
                String watchNum = a11.getWatchNum();
                Intrinsics.e(context);
                list = CollectionsKt.q("special_#shorts_icon", string, j.c(watchNum, context));
            } else {
                String watchNum2 = a11.getWatchNum();
                Intrinsics.e(context);
                String c11 = j.c(watchNum2, context);
                Long publishTime = a11.getPublishTime();
                if (publishTime != null) {
                    j11 = publishTime.longValue();
                } else {
                    j11 = 0;
                }
                list = CollectionsKt.q(c11, TimeUtilKt.k(j11));
            }
            baseViewHolder.setText(R$id.main_op_trending_grid_subtitle, (CharSequence) q.e(list, context));
        }
    }
}
