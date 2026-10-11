/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.j;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;

public final class c$b
extends BaseItemProvider {
    private final void y(BaseViewHolder object, UGCVideo object2) {
        int n8;
        int n9 = R$id.iv_cover;
        Object object3 = (ShapeableImageView)((BaseViewHolder)object).getView(n9);
        Object object4 = f.a;
        Object object5 = this.k();
        object4 = ((f$a)object4).m((Context)object5);
        object5 = ((UGCVideo)object2).getCover();
        Object object6 = "";
        if (object5 == null || (object5 = ((Cover)object5).getUrl()) == null) {
            object5 = object6;
        }
        object4 = ((f$b)object4).g((String)object5);
        int n10 = R$color.cl37;
        object4 = ((f$b)object4).i(n10);
        object5 = ((UGCVideo)object2).getCover();
        if (object5 == null || (object5 = ((Cover)object5).getThumbnail()) == null) {
            object5 = object6;
        }
        ((f$b)object4).l((String)object5).d((ImageView)object3);
        n9 = R$id.tv_title;
        object4 = ((UGCVideo)object2).getTitle();
        if (object4 == null) {
            object4 = object6;
        }
        ((BaseViewHolder)object).setText(n9, (CharSequence)object4);
        n9 = R$id.tv_views;
        object4 = ((UGCVideo)object2).getWatchNum();
        object5 = this.k();
        object4 = j.c((String)object4, (Context)object5);
        ((BaseViewHolder)object).setText(n9, (CharSequence)object4);
        object3 = ((UGCVideo)object2).getHashTags();
        int n11 = 0;
        object4 = null;
        n10 = 0;
        object5 = null;
        if (object3 != null && (object3 = (UGCVideoHashTag)CollectionsKt.l0((List)object3, 0)) != null) {
            object3 = ((UGCVideoHashTag)object3).getTitle();
        } else {
            n9 = 0;
            object3 = null;
        }
        boolean bl = true;
        if (object3 != null && (n8 = object3.length()) != 0) {
            n8 = R$id.separator;
            ((BaseViewHolder)object).setVisible(n8, bl);
            n8 = R$id.tv_type;
            ((BaseViewHolder)object).setText(n8, (CharSequence)object3);
        } else {
            n9 = R$id.separator;
            ((BaseViewHolder)object).setVisible(n9, false);
            n9 = R$id.tv_type;
            ((BaseViewHolder)object).setText(n9, (CharSequence)object6);
        }
        n9 = R$id.iv_res_post_type;
        object3 = (ImageView)((BaseViewHolder)object).getView(n9);
        n8 = 4;
        UGCVideoTypeKt.i((ImageView)object3, (UGCVideo)object2, null, n8, null);
        object3 = ((UGCVideo)object2).getDuration();
        long l8 = object3 != null ? (Long)object3 : 0L;
        n8 = R$id.tv_duration;
        object3 = TimeUtilKt.q(l8);
        ((BaseViewHolder)object).setText(n8, (CharSequence)object3);
        object3 = ((UGCVideo)object2).getCorner();
        n11 = R$id.tag_audio;
        object4 = ((BaseViewHolder)object).getView(n11);
        n8 = R$id.tv_audio_tag;
        object = (TextView)((BaseViewHolder)object).getView(n8);
        if (object3 != null && (n9 = (int)(StringsKt.q0((CharSequence)object3) ? 1 : 0)) == 0) {
            bl = false;
        }
        if (bl) {
            n10 = 8;
        }
        ((View)object4).setVisibility(n10);
        object2 = ((UGCVideo)object2).getCorner();
        if (object2 != null) {
            object6 = object2;
        }
        ((TextView)object).setText((CharSequence)object6);
    }

    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.user_profile_item_video;
    }

    public void z(BaseViewHolder baseViewHolder, UGCVideo uGCVideo) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(uGCVideo, "data");
        a$a a$a = lg.a.a;
        int n8 = baseViewHolder.getLayoutPosition();
        String string2 = uGCVideo.getUgcVideoId();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("convert position=");
        charSequence.append(n8);
        charSequence.append(" id=");
        charSequence.append(string2);
        charSequence = charSequence.toString();
        a$a.f(a$a, "UserProfileVideoAdapter", (String)charSequence, false, 4, null);
        this.y(baseViewHolder, uGCVideo);
    }
}

