/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter;

import ak.o;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.j;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.operateUGC.adapter.f;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCreator;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import ej.f$a;
import ej.f$b;
import hl.b;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;

public final class e$b
extends BaseItemProvider {
    private final b e;
    private final boolean f;
    private boolean g;

    public e$b(b b9, boolean bl, boolean bl2) {
        this.e = b9;
        this.f = bl;
        this.g = bl2;
    }

    private final void A(BaseViewHolder object, UGCVideo object2) {
        boolean bl;
        long l8;
        int n8;
        int n9;
        Object object3;
        Object object4;
        Object object5;
        Object object6;
        int n10;
        block15: {
            boolean bl2;
            block18: {
                block17: {
                    block16: {
                        long l9;
                        block14: {
                            n10 = R$id.iv_cover;
                            object6 = (ShapeableImageView)((BaseViewHolder)object).getView(n10);
                            object5 = ej.f.a;
                            Object object7 = this.k();
                            object7 = ((f$a)object5).m((Context)object7);
                            object4 = ((UGCVideo)object2).getCover();
                            object3 = "";
                            if (object4 == null || (object4 = ((Cover)object4).getUrl()) == null) {
                                object4 = object3;
                            }
                            object7 = ((f$b)object7).g((String)object4);
                            int bl3 = R$color.cl37;
                            object7 = ((f$b)object7).i(bl3);
                            object4 = ((UGCVideo)object2).getCover();
                            if (object4 == null || (object4 = ((Cover)object4).getThumbnail()) == null) {
                                object4 = object3;
                            }
                            ((f$b)object7).l((String)object4).d((ImageView)object6);
                            n10 = R$id.tv_title;
                            object7 = ((UGCVideo)object2).getTitle();
                            if (object7 == null) {
                                object7 = object3;
                            }
                            ((BaseViewHolder)object).setText(n10, (CharSequence)object7);
                            object6 = ((UGCVideo)object2).getWatchNum();
                            object7 = this.k();
                            object6 = j.c((String)object6, (Context)object7);
                            n9 = R$id.tv_views;
                            ((BaseViewHolder)object).setText(n9, (CharSequence)object6);
                            n10 = this.g ? 1 : 0;
                            n9 = 0;
                            object7 = null;
                            bl2 = true;
                            if (n10 == 0 || (n10 = (int)(((o)(object6 = o.a)).i() ? 1 : 0)) != 0) break block14;
                            n10 = R$id.iv_res_post_type;
                            ((BaseViewHolder)object).setGone(n10, bl2);
                            n10 = R$id.iv_upload_user_icon;
                            ((BaseViewHolder)object).setVisible(n10, bl2);
                            object6 = this.k();
                            object6 = ((f$a)object5).m((Context)object6);
                            object5 = ((UGCVideo)object2).getCreator();
                            if (object5 == null || (object5 = ((UGCVideoCreator)object5).getAvatar()) == null) {
                                object5 = object3;
                            }
                            object6 = ((f$b)object6).g((String)object5);
                            n8 = R$drawable.icon_ugc_user_upload;
                            object6 = ((f$b)object6).i(n8);
                            n8 = R$id.iv_upload_user_icon;
                            object5 = (ImageView)((BaseViewHolder)object).getView(n8);
                            ((f$b)object6).d((ImageView)object5);
                            n10 = R$id.tv_type;
                            object5 = ((UGCVideo)object2).getCreator();
                            if (object5 == null || (object5 = ((UGCVideoCreator)object5).getNickname()) == null) {
                                object5 = object3;
                            }
                            ((BaseViewHolder)object).setText(n10, (CharSequence)object5);
                            break block15;
                        }
                        n10 = R$id.iv_res_post_type;
                        ((BaseViewHolder)object).setVisible(n10, bl2);
                        n10 = R$id.iv_upload_user_icon;
                        ((BaseViewHolder)object).setGone(n10, bl2);
                        object6 = ((UGCVideo)object2).getCategory();
                        n8 = R$id.iv_res_post_type;
                        object5 = (ImageView)((BaseViewHolder)object).getView(n8);
                        n10 = UGCVideoTypeKt.e((String)object6);
                        ((ImageView)object5).setImageResource(n10);
                        object6 = o.a;
                        n10 = ((o)object6).i() ? 1 : 0;
                        if (n10 == 0) break block16;
                        object6 = ((UGCVideo)object2).getPublishTime();
                        long l10 = object6 != null ? (Long)object6 : l9;
                        long l11 = l10 - (l9 = 0L);
                        l8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                        if (l8 <= 0) break block17;
                        object6 = TimeUtilKt.i(l10);
                        break block18;
                    }
                    object6 = ((UGCVideo)object2).getHashTags();
                    if (object6 != null && (object6 = (UGCVideoHashTag)CollectionsKt.l0((List)object6, 0)) != null && (object6 = ((UGCVideoHashTag)object6).getTitle()) != null) break block18;
                }
                object6 = object3;
            }
            n8 = object6.length();
            if (n8 == 0) {
                n10 = R$id.separator;
                ((BaseViewHolder)object).setVisible(n10, false);
                n10 = R$id.tv_type;
                ((BaseViewHolder)object).setText(n10, (CharSequence)object3);
            } else {
                n8 = R$id.separator;
                ((BaseViewHolder)object).setVisible(n8, bl2);
                n8 = R$id.tv_type;
                ((BaseViewHolder)object).setText(n8, (CharSequence)object6);
            }
        }
        object6 = o.a;
        n10 = ((o)object6).i() ? 1 : 0;
        if (n10 != 0) {
            this.z((BaseViewHolder)object, (UGCVideo)object2);
        }
        n10 = R$id.tv_duration;
        object5 = this.k();
        object5 = ((UGCVideo)object2).getTimeOrCount((Context)object5);
        ((BaseViewHolder)object).setText(n10, (CharSequence)object5);
        object6 = ((UGCVideo)object2).getCorner();
        n8 = R$id.tag_audio;
        object5 = ((BaseViewHolder)object).getView(n8);
        l8 = R$id.tv_audio_tag;
        object = (TextView)((BaseViewHolder)object).getView((int)l8);
        if (object6 != null && (n10 = (int)(StringsKt.q0((CharSequence)object6) ? 1 : 0)) == 0) {
            bl = false;
            object4 = null;
        }
        if (bl) {
            n9 = 8;
        }
        ((View)object5).setVisibility(n9);
        object2 = ((UGCVideo)object2).getCorner();
        if (object2 != null) {
            object3 = object2;
        }
        ((TextView)object).setText((CharSequence)object3);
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
        int n8 = R$id.recyclerTag;
        if ((object = (RecyclerView)((BaseViewHolder)object).getViewOrNull(n8)) == null) {
            return;
        }
        Object object3 = object2 = ((UGCVideo)object2).getFilteredHashTags();
        object3 = (Collection)object2;
        if (object3 != null && (n8 = (int)(object3.isEmpty() ? 1 : 0)) == 0) {
            n8 = 0;
            object3 = null;
            ((View)object).setVisibility(0);
            RecyclerView$m recyclerView$m = ((RecyclerView)object).getLayoutManager();
            if (recyclerView$m == null) {
                Context context = this.k();
                recyclerView$m = new LinearLayoutManager(context, 0, false);
                ((RecyclerView)object).setLayoutManager(recyclerView$m);
                ((RecyclerView)object).setNestedScrollingEnabled(false);
            }
            Intrinsics.e(object2);
            object3 = new f((List)object2);
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object3);
            return;
        }
        ((RecyclerView)object).setAdapter(null);
        ((View)object).setVisibility(8);
    }

    public void B(BaseViewHolder baseViewHolder, UGCContent object) {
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
                this.A(baseViewHolder, (UGCVideo)object);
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

    public final void C(boolean bl) {
        this.g = bl;
    }

    public int l() {
        return 2;
    }

    public int m() {
        return R$layout.ugc_item_edu_film_list;
    }
}

