/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.hot.adapter;

import ak.h;
import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.search.R$drawable;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.R$string;
import com.transsion.search_pugc.constant.a;
import com.transsion.search_pugc.fragment.hot.adapter.f;
import com.transsion.search_pugc.g$b;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import ej.f$a;
import ej.f$b;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class g
extends BaseQuickAdapter
implements i {
    private final String F;
    private final int G;
    private final boolean H;
    private final boolean I;

    public g(String string2, int n8, boolean bl) {
        boolean bl2;
        Intrinsics.h(string2, "parentName");
        int n9 = R$layout.item_search_rank_item;
        super(n9, null, 2, null);
        this.F = string2;
        this.G = n8;
        this.H = bl;
        this.I = bl2 = h.a.a();
    }

    public static /* synthetic */ void B1(g g9, UGCVideo uGCVideo, int n8, View view) {
        g.D1(g9, uGCVideo, n8, view);
    }

    private static final void D1(g g9, UGCVideo uGCVideo, int n8, View view) {
        g9.F1(uGCVideo, n8);
    }

    private final int E1() {
        int n8;
        Locale locale = Locale.getDefault();
        int n9 = TextUtils.getLayoutDirectionFromLocale(locale);
        n9 = n9 == (n8 = 1) ? 0x800005 : 0x800003;
        return n9;
    }

    private final void F1(UGCVideo uGCVideo, int n8) {
        Object object = com.transsion.search_pugc.g.h;
        Object object2 = this.getContext();
        object = ((g$b)object).a((Context)object2);
        object2 = this.F;
        int n9 = this.G;
        ((com.transsion.search_pugc.g)object).t(uGCVideo, n8, (String)object2, n9);
        Context context = this.getContext();
        n8 = context instanceof Activity;
        if (n8 != 0) {
            context = this.getContext();
            object = "null cannot be cast to non-null type android.app.Activity";
            Intrinsics.f(context, (String)object);
            context = (Activity)context;
            n8 = KeyboardUtils.g((Activity)context) ? 1 : 0;
            if (n8 != 0) {
                context = this.getContext();
                Intrinsics.f(context, (String)object);
                context = (Activity)context;
                KeyboardUtils.d((Activity)context);
            }
        }
        a.h(uGCVideo, false, 1, null);
    }

    protected void C1(BaseViewHolder baseViewHolder, UGCVideo object) {
        Object object2;
        Object object3;
        Object object4;
        int n8;
        int n9;
        Intrinsics.h(baseViewHolder, "holder");
        CharSequence charSequence = "item";
        Intrinsics.h(object, (String)charSequence);
        int n10 = this.g0(object);
        int n11 = this.H;
        int n12 = 1;
        if (n11 == 0) {
            n11 = R$drawable.bg_hot_subject_no4;
            if (n10 != 0) {
                if (n10 != n12) {
                    n9 = 2;
                    if (n10 == n9) {
                        n11 = R$drawable.bg_hot_subject_no3;
                    }
                } else {
                    n11 = R$drawable.bg_hot_subject_no2;
                }
            } else {
                n11 = R$drawable.bg_hot_subject_no1;
            }
            n9 = R$id.search_hot_rank_item_index_text;
            n8 = n10 + 1;
            object4 = String.valueOf(n8);
            baseViewHolder.setText(n9, (CharSequence)object4);
            n9 = R$id.search_hot_rank_item_index_text;
            baseViewHolder.setBackgroundResource(n9, n11);
        } else {
            n11 = R$id.search_hot_rank_item_index_text;
            baseViewHolder.setVisible(n11, false);
        }
        n11 = this.I ? 1 : 0;
        Object object5 = "";
        if (n11 != 0) {
            n11 = R$id.search_hot_rank_item_image_linear;
            baseViewHolder.setGone(n11, n12 != 0);
        } else {
            object3 = ej.f.a;
            object4 = this.getContext();
            object3 = ((f$a)object3).m((Context)object4);
            object4 = ((UGCVideo)object).getCover();
            if (object4 == null || (object4 = ((Cover)object4).getUrl()) == null) {
                object4 = object5;
            }
            object3 = ((f$b)object3).g((String)object4);
            object4 = ((UGCVideo)object).getCover();
            if (object4 == null || (object4 = ((Cover)object4).getThumbnail()) == null) {
                object4 = object5;
            }
            object3 = ((f$b)object3).l((String)object4);
            float f9 = 50.0f;
            n8 = a0.a(f9);
            object3 = ((f$b)object3).m(n8);
            n8 = R$id.search_hot_rank_item_image;
            object4 = (ImageView)baseViewHolder.getView(n8);
            ((f$b)object3).d((ImageView)object4);
        }
        n11 = R$id.search_hot_rank_item_title_text;
        object4 = ((UGCVideo)object).getTitle();
        if (object4 == null) {
            object4 = object5;
        }
        baseViewHolder.setText(n11, (CharSequence)object4);
        n11 = R$id.search_hot_rank_item_title_text;
        object3 = (TextView)baseViewHolder.getView(n11);
        n8 = this.E1();
        ((TextView)object3).setGravity(n8);
        n11 = R$id.search_hot_rank_item_subtitle_text;
        object3 = (TextView)baseViewHolder.getView(n11);
        n8 = this.E1();
        ((TextView)object3).setGravity(n8);
        object3 = baseViewHolder.itemView;
        object4 = new f(this, (UGCVideo)object, n10);
        ((View)object3).setOnClickListener((View.OnClickListener)object4);
        n10 = R$id.search_hot_rank_item_corner;
        object3 = ((UGCVideo)object).getCorner();
        if (object3 != null && (n11 = object3.length()) != 0) {
            n12 = 0;
            object2 = null;
        }
        baseViewHolder.setGone(n10, n12 != 0);
        n10 = R$id.search_hot_rank_item_corner;
        object3 = ((UGCVideo)object).getCorner();
        if (object3 != null) {
            object5 = object3;
        }
        baseViewHolder.setText(n10, (CharSequence)object5);
        charSequence = new SpannableStringBuilder();
        object3 = ((UGCVideo)object).getWatchNum();
        if (object3 != null) {
            object3 = a.l((String)object3);
        } else {
            n11 = 0;
            object3 = null;
        }
        object2 = this.getContext();
        n9 = R$string.views;
        object2 = ((Context)object2).getString(n9);
        object5 = new StringBuilder();
        ((StringBuilder)object5).append((String)object3);
        ((StringBuilder)object5).append(" ");
        ((StringBuilder)object5).append((String)object2);
        object3 = ((StringBuilder)object5).toString();
        ((SpannableStringBuilder)charSequence).append((CharSequence)object3);
        object = ((UGCVideo)object).getHashTags();
        if (object != null && (object = (UGCVideoHashTag)CollectionsKt.l0((List)object, 0)) != null) {
            object3 = "\ufffc";
            ((SpannableStringBuilder)charSequence).append((CharSequence)object3);
            object = ((UGCVideoHashTag)object).getTitle();
            ((SpannableStringBuilder)charSequence).append((CharSequence)object);
        }
        int n13 = R$id.search_hot_rank_item_subtitle_text;
        ((TextView)baseViewHolder.getView(n13)).setText(charSequence);
    }
}

