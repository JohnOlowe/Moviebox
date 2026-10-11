/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.adapter.provider;

import android.content.Context;
import android.view.View;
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
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.ugc.adapter.UGCForYouAdapter$ItemType;
import com.transsnet.downloader.ugc.adapter.provider.UGCForYouGridProvider$convert$1$1;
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

public final class UGCForYouGridProvider
extends BaseItemProvider {
    private final int e;

    public UGCForYouGridProvider() {
        int n8;
        this.e = n8 = dk.a.b(164);
    }

    public int l() {
        return UGCForYouAdapter$ItemType.UGC_GRID_ITEM.ordinal();
    }

    public int m() {
        return R$layout.adapter_ugc_foryou_grid_item;
    }

    public void y(BaseViewHolder baseViewHolder, UGCVideo object) {
        int n8;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(object, "item");
        Object object2 = ((UGCVideo)object).getUgcVideoId();
        if (object2 != null && (n8 = object2.length()) != 0) {
            long l8;
            Object object3;
            n8 = R$id.main_op_trending_grid_image;
            object2 = (ShapeableImageView)baseViewHolder.getViewOrNull(n8);
            int n10 = 0;
            Object object4 = null;
            if (object2 != null) {
                boolean n9 = ((UGCVideo)object).getBuiltIn();
                if (n9) {
                    object3 = y0.c();
                    n0 n02 = o0.a((CoroutineContext)object3);
                    UGCForYouGridProvider$convert$1$1 uGCForYouGridProvider$convert$1$1 = new UGCForYouGridProvider$convert$1$1((UGCVideo)object, (ShapeableImageView)object2, null);
                    int n11 = 3;
                    Object var12_15 = null;
                    i.d(n02, null, null, uGCForYouGridProvider$convert$1$1, n11, null);
                } else {
                    boolean bl = false;
                    ((View)object2).measure(0, 0);
                    object3 = f.a;
                    Object object5 = ((View)object2).getContext();
                    Intrinsics.g(object5, "getContext(...)");
                    object3 = ((f$a)object3).m((Context)object5);
                    object5 = ((UGCVideo)object).getCover();
                    Object object6 = "";
                    if (object5 == null || (object5 = ((Cover)object5).getUrl()) == null) {
                        object5 = object6;
                    }
                    object3 = ((f$b)object3).g((String)object5);
                    int n12 = this.e;
                    object3 = ((f$b)object3).m(n12);
                    object5 = ((UGCVideo)object).getCover();
                    if (object5 != null && (object5 = ((Cover)object5).getThumbnail()) != null) {
                        object6 = object5;
                    }
                    object3 = ((f$b)object3).l((String)object6);
                    ((f$b)object3).d((ImageView)object2);
                }
            }
            if ((object2 = (TextView)baseViewHolder.getViewOrNull(n8 = R$id.main_op_trending_grid_title)) != null) {
                object3 = ((UGCVideo)object).getTitle();
                ((TextView)object2).setText((CharSequence)object3);
            }
            n8 = R$id.main_op_trending_grid_corner;
            object3 = ((UGCVideo)object).getCorner();
            baseViewHolder.setText(n8, (CharSequence)object3);
            n8 = R$id.main_op_trending_grid_type_icon;
            object2 = (ImageView)baseViewHolder.getViewOrNull(n8);
            if (object2 != null) {
                int n13 = 4;
                UGCVideoTypeKt.i((ImageView)object2, (UGCVideo)object, null, n13, null);
            }
            n8 = R$id.main_op_trending_grid_time_text;
            object3 = ((UGCVideo)object).getDuration();
            if (object3 != null) {
                l8 = (Long)object3;
                n10 = (int)l8;
                object4 = n10;
            }
            object4 = TimeUtilKt.a(object4);
            baseViewHolder.setText(n8, (CharSequence)object4);
            n8 = R$id.main_op_trending_grid_title;
            object4 = ((UGCVideo)object).getTitle();
            baseViewHolder.setText(n8, (CharSequence)object4);
            n8 = ((UGCVideo)object).isVerticalImmStyle() ? 1 : 0;
            if (n8 != 0) {
                object2 = Utils.a();
                n10 = R$string.ugc_video_shorts;
                object2 = ((Context)object2).getString(n10);
                object = ((UGCVideo)object).getWatchNum();
                object4 = this.k();
                object = j.c((String)object, (Context)object4);
                object4 = "special_#shorts_icon";
                object = CollectionsKt.q(object4, object2, object);
            } else {
                object2 = ((UGCVideo)object).getWatchNum();
                object4 = this.k();
                object2 = j.c((String)object2, (Context)object4);
                l8 = (object = ((UGCVideo)object).getPublishTime()) != null ? (Long)object : 0L;
                object = TimeUtilKt.k(l8);
                object = CollectionsKt.q(object2, object);
            }
            n8 = R$id.main_op_trending_grid_subtitle;
            object4 = this.k();
            object = q.e((List)object, (Context)object4);
            baseViewHolder.setText(n8, (CharSequence)object);
        }
    }
}

