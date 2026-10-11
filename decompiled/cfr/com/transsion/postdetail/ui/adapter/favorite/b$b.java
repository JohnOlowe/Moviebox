/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.adapter.favorite;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.view.CornerTextView;
import com.transsion.baseui.R$string;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.j;
import com.transsion.baseui.util.q;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.ui.adapter.favorite.a;
import com.transsion.postdetail.ui.adapter.favorite.c;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import nh.m;
import uh.b;
import uh.b$a;

public final class b$b
extends BaseItemProvider {
    private final sj.b e;
    private final boolean f;
    private a g;
    private final String h;

    public b$b(sj.b b9, boolean bl) {
        this.e = b9;
        this.f = bl;
        this.h = "/ugc/favorite";
    }

    private static final void A(b$b object, UGCVideo uGCVideo, Ref$IntRef ref$IntRef, View object2) {
        object2 = m.a;
        boolean bl = ((m)object2).e();
        if (!bl) {
            object = b.a;
            int n8 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n8);
            return;
        }
        object2 = ((b$b)object).g;
        if (object2 != null) {
            object2.a(uGCVideo);
        }
        int n9 = ref$IntRef.element;
        super.B("item", uGCVideo, n9);
    }

    private final void B(String object, UGCVideo object2, int n8) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        hashMap.put("module_name", object);
        object = String.valueOf(((UGCVideo)object2).getOps());
        hashMap.put("ops", object);
        object = String.valueOf(((UGCVideo)object2).getUgcVideoId());
        String string2 = "content_id";
        hashMap.put(string2, object);
        object = ((UGCVideo)object2).getBelongToCollection();
        object = object != null ? ((UGCVideoBelongToCollection)object).getCollectionId() : null;
        object = String.valueOf(object);
        hashMap.put("belong_to_collection_id", object);
        String string3 = String.valueOf(n8);
        hashMap.put("position", string3);
        object = String.valueOf(((UGCVideo)object2).getSubjectId());
        hashMap.put("refer_subject_id", object);
        hashMap.put("content_type", "ugc_video");
        object = com.transsion.baselib.helper.a.a;
        object2 = this.h;
        ((com.transsion.baselib.helper.a)object).b((String)object2, hashMap);
    }

    public static /* synthetic */ void y(b$b b$b, UGCVideo uGCVideo, Ref$IntRef ref$IntRef, View view) {
        b$b.A(b$b, uGCVideo, ref$IntRef, view);
    }

    public final void C(a a9) {
        this.g = a9;
    }

    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.fragment_favorite_item_waterfall_feed;
    }

    public void z(BaseViewHolder baseViewHolder, UGCVideo object) {
        int n8;
        int n9;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(object, "feedItem");
        Object object2 = new Ref$IntRef();
        ((Ref$IntRef)object2).element = n9 = baseViewHolder.getBindingAdapterPosition();
        n9 = R$id.coverImage;
        Object object3 = (ShapeableImageView)baseViewHolder.getViewOrNull(n9);
        Integer n10 = null;
        if (object3 != null) {
            Object object4 = ej.f.a;
            Object object5 = ((View)object3).getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(object5, string2);
            object4 = ((f$a)object4).m((Context)object5);
            object5 = ((UGCVideo)object).getCover();
            object5 = object5 != null ? ((Cover)object5).getUrl() : null;
            object4 = ((f$b)object4).g((String)object5);
            object5 = ((UGCVideo)object).getCover();
            if (object5 == null || (object5 = ((Cover)object5).getThumbnail()) == null) {
                object5 = "";
            }
            ((f$b)object4).l((String)object5).d((ImageView)object3);
            object4 = new c(this, (UGCVideo)object, (Ref$IntRef)object2);
            ((View)object3).setOnClickListener((View.OnClickListener)object4);
        }
        object2 = ((UGCVideo)object).getCorner();
        n9 = 4;
        if (object2 == null) {
            n8 = R$id.languageTag;
            object2 = (CornerTextView)baseViewHolder.getViewOrNull(n8);
            if (object2 != null) {
                ((View)object2).setVisibility(n9);
            }
        } else {
            int n11 = R$id.languageTag;
            baseViewHolder.setText(n11, (CharSequence)object2);
        }
        if ((object2 = (ImageView)baseViewHolder.getViewOrNull(n8 = R$id.trending_grid_type_icon)) != null) {
            UGCVideoTypeKt.i((ImageView)object2, (UGCVideo)object, null, n9, null);
        }
        n8 = R$id.trending_grid_time_text;
        object3 = ((UGCVideo)object).getDuration();
        if (object3 != null) {
            long l8 = (Long)object3;
            n9 = (int)l8;
            n10 = n9;
        }
        object3 = TimeUtilKt.a(n10);
        baseViewHolder.setText(n8, (CharSequence)object3);
        n8 = R$id.videoTitle;
        object3 = ((UGCVideo)object).getTitle();
        baseViewHolder.setText(n8, (CharSequence)object3);
        n8 = ((UGCVideo)object).isVerticalImmStyle() ? 1 : 0;
        if (n8 != 0) {
            object2 = Utils.a();
            n9 = R$string.ugc_video_shorts;
            object2 = ((Context)object2).getString(n9);
            object = ((UGCVideo)object).getWatchNum();
            object3 = this.k();
            object = j.c((String)object, (Context)object3);
            object3 = "special_#shorts_icon";
            object = CollectionsKt.q(object3, object2, object);
        } else {
            object2 = ((UGCVideo)object).getWatchNum();
            object3 = this.k();
            object2 = j.c((String)object2, (Context)object3);
            object = TimeUtilKt.l(String.valueOf(((UGCVideo)object).getPublishTime()));
            object = CollectionsKt.q(object2, object);
        }
        n8 = R$id.videoInfo;
        object3 = this.k();
        object = q.e((List)object, (Context)object3);
        baseViewHolder.setText(n8, (CharSequence)object);
    }
}

