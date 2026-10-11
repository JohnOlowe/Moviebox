package com.transsnet.downloader.ugc.adapter.provider;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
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
import com.transsnet.downloader.ugc.adapter.UGCForYouAdapter;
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
public final class UGCForYouGridProvider extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final int f71601e = a.b(164);

    public int l() {
        return UGCForYouAdapter.ItemType.UGC_GRID_ITEM.ordinal();
    }

    public int m() {
        return R$layout.adapter_ugc_foryou_grid_item;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, UGCVideo uGCVideo) {
        List list;
        long j11;
        String str;
        String thumbnail;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(uGCVideo, WebConstants.FIELD_ITEM);
        String ugcVideoId = uGCVideo.getUgcVideoId();
        if (ugcVideoId != null && ugcVideoId.length() != 0) {
            ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getViewOrNull(R$id.main_op_trending_grid_image);
            Integer num = null;
            if (shapeableImageView != null) {
                if (uGCVideo.getBuiltIn()) {
                    t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new UGCForYouGridProvider$convert$1$1(uGCVideo, shapeableImageView, (Continuation<? super UGCForYouGridProvider$convert$1$1>) null), 3, (Object) null);
                } else {
                    shapeableImageView.measure(0, 0);
                    f.a aVar = f.f61182a;
                    Context context = shapeableImageView.getContext();
                    Intrinsics.g(context, "getContext(...)");
                    f.b m11 = aVar.m(context);
                    Cover cover = uGCVideo.getCover();
                    String str2 = "";
                    if (cover == null || (str = cover.getUrl()) == null) {
                        str = str2;
                    }
                    f.b m12 = m11.g(str).m(this.f71601e);
                    Cover cover2 = uGCVideo.getCover();
                    if (!(cover2 == null || (thumbnail = cover2.getThumbnail()) == null)) {
                        str2 = thumbnail;
                    }
                    m12.l(str2).d(shapeableImageView);
                }
            }
            TextView textView = (TextView) baseViewHolder.getViewOrNull(R$id.main_op_trending_grid_title);
            if (textView != null) {
                textView.setText(uGCVideo.getTitle());
            }
            baseViewHolder.setText(R$id.main_op_trending_grid_corner, (CharSequence) uGCVideo.getCorner());
            ImageView imageView = (ImageView) baseViewHolder.getViewOrNull(R$id.main_op_trending_grid_type_icon);
            if (imageView != null) {
                UGCVideoTypeKt.i(imageView, uGCVideo, (Integer) null, 4, (Object) null);
            }
            int i11 = R$id.main_op_trending_grid_time_text;
            Long duration = uGCVideo.getDuration();
            if (duration != null) {
                num = Integer.valueOf((int) duration.longValue());
            }
            baseViewHolder.setText(i11, (CharSequence) TimeUtilKt.a(num));
            baseViewHolder.setText(R$id.main_op_trending_grid_title, (CharSequence) uGCVideo.getTitle());
            if (uGCVideo.isVerticalImmStyle()) {
                list = CollectionsKt.q("special_#shorts_icon", Utils.a().getString(R$string.ugc_video_shorts), j.c(uGCVideo.getWatchNum(), k()));
            } else {
                String c11 = j.c(uGCVideo.getWatchNum(), k());
                Long publishTime = uGCVideo.getPublishTime();
                if (publishTime != null) {
                    j11 = publishTime.longValue();
                } else {
                    j11 = 0;
                }
                list = CollectionsKt.q(c11, TimeUtilKt.k(j11));
            }
            baseViewHolder.setText(R$id.main_op_trending_grid_subtitle, (CharSequence) q.e(list, k()));
        }
    }
}
