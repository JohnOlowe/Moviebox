/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.adapter.likes;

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
import com.transsion.room.R$id;
import com.transsion.room.R$layout;
import com.transsion.room.sub.adapter.likes.a;
import com.transsion.room.sub.adapter.likes.d;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import lg.a$a;
import nh.m;
import uh.b;
import uh.b$a;

public final class c$b
extends BaseItemProvider {
    private final sj.b e;
    private final boolean f;
    private a g;

    public c$b(sj.b b9, boolean bl) {
        this.e = b9;
        this.f = bl;
    }

    private static final void A(c$b object, UGCVideo uGCVideo, Ref$IntRef ref$IntRef, View object2) {
        object2 = m.a;
        boolean bl = ((m)object2).e();
        if (!bl) {
            object = b.a;
            int n8 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n8);
            return;
        }
        object2 = ((c$b)object).g;
        if (object2 != null) {
            object2.a(uGCVideo);
        }
        int n9 = ref$IntRef.element;
        super.B("item", uGCVideo, n9);
    }

    private final void B(String string2, UGCVideo uGCVideo, int n8) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("module_name", string2);
        string2 = String.valueOf(uGCVideo.getOps());
        hashMap.put("ops", string2);
        string2 = String.valueOf(uGCVideo.getUgcVideoId());
        hashMap.put("content_id", string2);
        String string3 = String.valueOf(n8);
        hashMap.put("position", string3);
        string2 = String.valueOf(uGCVideo.getSubjectId());
        hashMap.put("refer_subject_id", string2);
        hashMap.put("content_type", "ugc_video");
        com.transsion.baselib.helper.a.a.b("/ugc/likes", hashMap);
    }

    public static /* synthetic */ void y(c$b c$b, UGCVideo uGCVideo, Ref$IntRef ref$IntRef, View view) {
        c$b.A(c$b, uGCVideo, ref$IntRef, view);
    }

    public final void C(a a9) {
        this.g = a9;
    }

    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.fragment_likes_item_waterfall_feed;
    }

    public void z(BaseViewHolder baseViewHolder, UGCVideo object) {
        int n8;
        int n9;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(object, "feedItem");
        Object object2 = lg.a.a;
        int n10 = 4;
        Object object3 = "convert";
        Object object4 = null;
        a$a.f((a$a)object2, "UgcLikesFeedAdapter", (String)object3, false, n10, null);
        Object object5 = new Ref$IntRef();
        ((Ref$IntRef)object5).element = n9 = baseViewHolder.getBindingAdapterPosition();
        n9 = R$id.coverImage;
        object2 = (ShapeableImageView)baseViewHolder.getViewOrNull(n9);
        Integer n11 = null;
        if (object2 != null) {
            object3 = ej.f.a;
            object4 = ((View)object2).getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(object4, string2);
            object3 = ((f$a)object3).m((Context)object4);
            object4 = ((UGCVideo)object).getCover();
            object4 = object4 != null ? ((Cover)object4).getUrl() : null;
            object3 = ((f$b)object3).g((String)object4);
            object4 = ((UGCVideo)object).getCover();
            if (object4 == null || (object4 = ((Cover)object4).getThumbnail()) == null) {
                object4 = "";
            }
            ((f$b)object3).l((String)object4).d((ImageView)object2);
            object3 = new d(this, (UGCVideo)object, (Ref$IntRef)object5);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
        }
        object5 = ((UGCVideo)object).getCorner();
        n9 = 4;
        if (object5 == null) {
            n8 = R$id.languageTag;
            object5 = (CornerTextView)baseViewHolder.getViewOrNull(n8);
            if (object5 != null) {
                ((View)object5).setVisibility(n9);
            }
        } else {
            int n12 = R$id.languageTag;
            baseViewHolder.setText(n12, (CharSequence)object5);
        }
        if ((object5 = (ImageView)baseViewHolder.getViewOrNull(n8 = R$id.trending_grid_type_icon)) != null) {
            UGCVideoTypeKt.i((ImageView)object5, (UGCVideo)object, null, n9, null);
        }
        n8 = R$id.trending_grid_time_text;
        object2 = ((UGCVideo)object).getDuration();
        if (object2 != null) {
            long l8 = (Long)object2;
            n9 = (int)l8;
            n11 = n9;
        }
        object2 = TimeUtilKt.a(n11);
        baseViewHolder.setText(n8, (CharSequence)object2);
        n8 = R$id.videoTitle;
        object2 = ((UGCVideo)object).getTitle();
        baseViewHolder.setText(n8, (CharSequence)object2);
        n8 = ((UGCVideo)object).isVerticalImmStyle() ? 1 : 0;
        if (n8 != 0) {
            object5 = Utils.a();
            n9 = R$string.ugc_video_shorts;
            object5 = ((Context)object5).getString(n9);
            object = ((UGCVideo)object).getWatchNum();
            object2 = this.k();
            object = j.c((String)object, (Context)object2);
            object2 = "special_#shorts_icon";
            object = CollectionsKt.q(object2, object5, object);
        } else {
            object5 = ((UGCVideo)object).getWatchNum();
            object2 = this.k();
            object5 = j.c((String)object5, (Context)object2);
            object = TimeUtilKt.l(String.valueOf(((UGCVideo)object).getPublishTime()));
            object = CollectionsKt.q(object5, object);
        }
        n8 = R$id.videoInfo;
        object2 = this.k();
        object = q.e((List)object, (Context)object2);
        baseViewHolder.setText(n8, (CharSequence)object);
    }
}

