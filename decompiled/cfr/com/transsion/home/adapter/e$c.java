/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.util.j;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCreator;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import ej.f;
import ej.f$a;
import ej.f$b;
import hl.b;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;

public final class e$c
extends BaseItemProvider {
    private final b e;
    private final boolean f;
    private boolean g;

    public e$c(b b9, boolean bl, boolean bl2) {
        this.e = b9;
        this.f = bl;
        this.g = bl2;
    }

    private final void y(BaseViewHolder object) {
        int n8 = ((RecyclerView$b0)object).getLayoutPosition();
        int n9 = R$id.tag_ranking;
        View view = ((BaseViewHolder)object).getView(n9);
        int n10 = R$id.tv_ranking;
        object = (TextView)((BaseViewHolder)object).getView(n10);
        n10 = this.f ? 1 : 0;
        if (n10 != 0) {
            int n11;
            view.setVisibility(0);
            n10 = 1;
            String string2 = String.valueOf(n8 += n10);
            ((TextView)object).setText(string2);
            n11 = n8 != n10 ? (n8 != (n11 = 2) ? (n8 != (n11 = 3) ? R$drawable.bg_ranking_normal : R$drawable.bg_ranking_no3) : R$drawable.bg_ranking_no2) : R$drawable.bg_ranking_no1;
            view.setBackgroundResource(n11);
        } else {
            int n12 = 8;
            view.setVisibility(n12);
        }
    }

    private final void z(BaseViewHolder object, UGCVideo object2) {
        boolean bl;
        int n8;
        int n9;
        int n10 = R$id.iv_cover;
        Object object3 = (ShapeableImageView)((BaseViewHolder)object).getView(n10);
        Object object4 = ej.f.a;
        Object object5 = this.k();
        object5 = ((f$a)object4).m((Context)object5);
        Object object6 = ((UGCVideo)object2).getCover();
        Object object7 = "";
        if (object6 == null || (object6 = ((Cover)object6).getUrl()) == null) {
            object6 = object7;
        }
        object5 = ((f$b)object5).g((String)object6);
        int bl2 = R$color.cl37;
        object5 = ((f$b)object5).i(bl2);
        object6 = ((UGCVideo)object2).getCover();
        if (object6 == null || (object6 = ((Cover)object6).getThumbnail()) == null) {
            object6 = object7;
        }
        ((f$b)object5).l((String)object6).d((ImageView)object3);
        n10 = R$id.tv_title;
        object5 = ((UGCVideo)object2).getTitle();
        if (object5 == null) {
            object5 = object7;
        }
        ((BaseViewHolder)object).setText(n10, (CharSequence)object5);
        object3 = ((UGCVideo)object2).getWatchNum();
        object5 = this.k();
        object3 = j.c((String)object3, (Context)object5);
        int n11 = R$id.tv_views;
        ((BaseViewHolder)object).setText(n11, (CharSequence)object3);
        n10 = this.g ? 1 : 0;
        n11 = 0;
        object5 = null;
        boolean bl3 = true;
        if (n10 != 0) {
            n10 = R$id.iv_res_post_type;
            ((BaseViewHolder)object).setGone(n10, bl3);
            n10 = R$id.iv_upload_user_icon;
            ((BaseViewHolder)object).setVisible(n10, bl3);
            object3 = this.k();
            object3 = ((f$a)object4).m((Context)object3);
            object4 = ((UGCVideo)object2).getCreator();
            if (object4 == null || (object4 = ((UGCVideoCreator)object4).getAvatar()) == null) {
                object4 = object7;
            }
            object3 = ((f$b)object3).g((String)object4);
            n9 = R$drawable.icon_ugc_user_upload;
            object3 = ((f$b)object3).i(n9);
            n9 = R$id.iv_upload_user_icon;
            object4 = (ImageView)((BaseViewHolder)object).getView(n9);
            ((f$b)object3).d((ImageView)object4);
            n10 = R$id.tv_type;
            object4 = ((UGCVideo)object2).getCreator();
            if (object4 == null || (object4 = ((UGCVideoCreator)object4).getNickname()) == null) {
                object4 = object7;
            }
            ((BaseViewHolder)object).setText(n10, (CharSequence)object4);
        } else {
            n10 = R$id.iv_res_post_type;
            ((BaseViewHolder)object).setVisible(n10, bl3);
            n10 = R$id.iv_upload_user_icon;
            ((BaseViewHolder)object).setGone(n10, bl3);
            n10 = R$id.iv_res_post_type;
            object3 = (ImageView)((BaseViewHolder)object).getView(n10);
            n9 = 4;
            n8 = 0;
            UGCVideoTypeKt.i((ImageView)object3, (UGCVideo)object2, null, n9, null);
            object3 = ((UGCVideo)object2).getHashTags();
            if (object3 == null || (object3 = (UGCVideoHashTag)CollectionsKt.l0((List)object3, 0)) == null || (object3 = ((UGCVideoHashTag)object3).getTitle()) == null) {
                object3 = object7;
            }
            if ((n9 = object3.length()) == 0) {
                n10 = R$id.separator;
                ((BaseViewHolder)object).setVisible(n10, false);
                n10 = R$id.tv_type;
                ((BaseViewHolder)object).setText(n10, (CharSequence)object7);
            } else {
                n9 = R$id.separator;
                ((BaseViewHolder)object).setVisible(n9, bl3);
                n9 = R$id.tv_type;
                ((BaseViewHolder)object).setText(n9, (CharSequence)object3);
            }
        }
        n10 = R$id.tv_duration;
        object4 = this.k();
        object4 = ((UGCVideo)object2).getTimeOrCount((Context)object4);
        ((BaseViewHolder)object).setText(n10, (CharSequence)object4);
        object3 = ((UGCVideo)object2).getCorner();
        n9 = R$id.tag_audio;
        object4 = ((BaseViewHolder)object).getView(n9);
        n8 = R$id.tv_audio_tag;
        object = (TextView)((BaseViewHolder)object).getView(n8);
        if (object3 != null && (n10 = (int)(StringsKt.q0((CharSequence)object3) ? 1 : 0)) == 0) {
            bl = false;
            object6 = null;
        }
        if (bl) {
            n11 = 8;
        }
        ((View)object4).setVisibility(n11);
        object2 = ((UGCVideo)object2).getCorner();
        if (object2 != null) {
            object7 = object2;
        }
        ((TextView)object).setText((CharSequence)object7);
    }

    public void A(BaseViewHolder baseViewHolder, UGCContent object) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(object, "data");
        CharSequence charSequence = ((UGCContent)object).getTopicType();
        a$a a$a = lg.a.a;
        int n8 = baseViewHolder.getLayoutPosition();
        CharSequence charSequence2 = new StringBuilder();
        charSequence2.append("convert: position=");
        charSequence2.append(n8);
        charSequence2.append(", topicType=");
        charSequence2.append((String)charSequence);
        String string2 = charSequence2.toString();
        int n9 = 4;
        charSequence2 = "FilmListAdapter";
        Object object2 = a$a;
        a$a.f(a$a, (String)charSequence2, string2, false, n9, null);
        object2 = "UGC_VIDEO";
        n8 = Intrinsics.c(charSequence, object2) ? 1 : 0;
        if (n8 != 0) {
            if ((object = ((UGCContent)object).getVideo()) != null) {
                this.z(baseViewHolder, (UGCVideo)object);
            } else {
                int n10 = baseViewHolder.getLayoutPosition();
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append("convert: UGC_VIDEO but video is null at position=");
                ((StringBuilder)charSequence).append(n10);
                string2 = ((StringBuilder)charSequence).toString();
                n9 = 4;
                charSequence2 = "FilmListAdapter";
                object2 = a$a;
                a$a.z(a$a, (String)charSequence2, string2, false, n9, null);
            }
        } else {
            int n11 = baseViewHolder.getLayoutPosition();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("convert: unsupported topicType=");
            ((StringBuilder)object2).append((String)charSequence);
            charSequence = " at position=";
            ((StringBuilder)object2).append((String)charSequence);
            ((StringBuilder)object2).append(n11);
            string2 = ((StringBuilder)object2).toString();
            n9 = 4;
            charSequence2 = "FilmListAdapter";
            object2 = a$a;
            a$a.z(a$a, (String)charSequence2, string2, false, n9, null);
        }
        this.y(baseViewHolder);
    }

    public final void B(boolean bl) {
        this.g = bl;
    }

    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.ugc_item_film_list;
    }
}

