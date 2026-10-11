/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.adapter.provider;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager$b;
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
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter$ItemType;
import com.transsnet.downloader.ugc.adapter.c;
import com.transsnet.downloader.ugc.adapter.c$e;
import com.transsnet.downloader.ugc.adapter.provider.UGCForYouStaggeredProvider$convert$1$1;
import dk.a;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class UGCForYouStaggeredProvider
extends BaseItemProvider {
    private final int e;

    public UGCForYouStaggeredProvider() {
        int n8;
        this.e = n8 = dk.a.b(164);
    }

    public int l() {
        return UGCDownloadStaggeredAdapter$ItemType.FOR_YOU.ordinal();
    }

    public int m() {
        return R$layout.adapter_ugc_foryou_staggered_item;
    }

    public void y(BaseViewHolder baseViewHolder, c object) {
        int n8;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(object, "item");
        Object object2 = baseViewHolder.itemView.getLayoutParams();
        int n9 = object2 instanceof StaggeredGridLayoutManager$b;
        int n10 = 0;
        Object object3 = null;
        if (n9 != 0) {
            object2 = (StaggeredGridLayoutManager$b)object2;
            ((StaggeredGridLayoutManager$b)object2).c(false);
        }
        if ((object2 = ((UGCVideo)(object = ((c$e)object).a())).getUgcVideoId()) != null && (n8 = object2.length()) != 0) {
            long l8;
            object2 = baseViewHolder.itemView.getContext();
            n9 = R$id.main_op_trending_grid_image;
            Object object4 = (ShapeableImageView)baseViewHolder.getViewOrNull(n9);
            Integer n11 = null;
            if (object4 != null) {
                boolean n12 = ((UGCVideo)object).getBuiltIn();
                if (n12) {
                    object3 = y0.c();
                    n0 object5 = o0.a((CoroutineContext)object3);
                    UGCForYouStaggeredProvider$convert$1$1 uGCForYouStaggeredProvider$convert$1$1 = new UGCForYouStaggeredProvider$convert$1$1((UGCVideo)object, (Context)object2, (ShapeableImageView)object4, null);
                    int n13 = 3;
                    Object object6 = null;
                    i.d(object5, null, null, uGCForYouStaggeredProvider$convert$1$1, n13, null);
                } else {
                    ((View)object4).measure(0, 0);
                    object3 = f.a;
                    Intrinsics.e(object2);
                    object3 = ((f$a)object3).m((Context)object2);
                    Object object5 = ((UGCVideo)object).getCover();
                    Object object6 = "";
                    if (object5 == null || (object5 = ((Cover)object5).getUrl()) == null) {
                        object5 = object6;
                    }
                    object3 = ((f$b)object3).g((String)object5);
                    int n14 = this.e;
                    object3 = ((f$b)object3).m(n14);
                    object5 = ((UGCVideo)object).getCover();
                    if (object5 != null && (object5 = ((Cover)object5).getThumbnail()) != null) {
                        object6 = object5;
                    }
                    object3 = ((f$b)object3).l((String)object6);
                    ((f$b)object3).d((ImageView)object4);
                }
            }
            if ((object4 = (TextView)baseViewHolder.getViewOrNull(n9 = R$id.main_op_trending_grid_title)) != null) {
                object3 = ((UGCVideo)object).getTitle();
                ((TextView)object4).setText((CharSequence)object3);
            }
            n9 = R$id.main_op_trending_grid_corner;
            object3 = ((UGCVideo)object).getCorner();
            baseViewHolder.setText(n9, (CharSequence)object3);
            n9 = R$id.main_op_trending_grid_type_icon;
            object4 = (ImageView)baseViewHolder.getViewOrNull(n9);
            if (object4 != null) {
                n10 = 4;
                UGCVideoTypeKt.i((ImageView)object4, (UGCVideo)object, null, n10, null);
            }
            n9 = R$id.main_op_trending_grid_time_text;
            object3 = ((UGCVideo)object).getDuration();
            if (object3 != null) {
                l8 = (Long)object3;
                n10 = (int)l8;
                n11 = n10;
            }
            object3 = TimeUtilKt.a(n11);
            baseViewHolder.setText(n9, (CharSequence)object3);
            n9 = ((UGCVideo)object).isVerticalImmStyle() ? 1 : 0;
            if (n9 != 0) {
                object4 = Utils.a();
                n10 = R$string.ugc_video_shorts;
                object4 = ((Context)object4).getString(n10);
                object = ((UGCVideo)object).getWatchNum();
                Intrinsics.e(object2);
                object = j.c((String)object, (Context)object2);
                object3 = "special_#shorts_icon";
                object = CollectionsKt.q(object3, object4, object);
            } else {
                object4 = ((UGCVideo)object).getWatchNum();
                Intrinsics.e(object2);
                object4 = j.c((String)object4, (Context)object2);
                object = ((UGCVideo)object).getPublishTime();
                l8 = object != null ? (Long)object : 0L;
                object = TimeUtilKt.k(l8);
                object = CollectionsKt.q(object4, object);
            }
            n9 = R$id.main_op_trending_grid_subtitle;
            object = q.e((List)object, (Context)object2);
            baseViewHolder.setText(n9, (CharSequence)object);
        }
    }
}

