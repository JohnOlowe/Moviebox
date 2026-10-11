/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.base.widget.ShortTvGradientTextView;
import com.transsion.shorttv_pugc.bean.Cover;
import com.transsion.shorttv_pugc.utils.ShortTvExtKt;
import et.b$a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import r6.f;
import r6.g;
import r6.i;
import r6.l;

public final class o
extends BaseQuickAdapter
implements i,
l {
    public o() {
        int n8 = R$layout.pugc_short_tv_item_episode;
        super(n8, null, 2, null);
    }

    protected void B1(BaseViewHolder baseViewHolder, ShorttvModel$UGCVideo shorttvModel$UGCVideo) {
        int n8;
        int n9;
        int n10;
        int n11;
        int n12;
        Object object;
        Object object2;
        int n13;
        Object object3;
        Object object4;
        Object object5;
        Object object6;
        block15: {
            block14: {
                Object object7;
                object6 = baseViewHolder;
                Intrinsics.h(baseViewHolder, "holder");
                object5 = shorttvModel$UGCVideo;
                Intrinsics.h(shorttvModel$UGCVideo, "item");
                object4 = et.b.a;
                object3 = this.getContext();
                n13 = R$id.iv_cover;
                object = object2 = baseViewHolder.getView(n13);
                object = (ImageView)object2;
                object2 = shorttvModel$UGCVideo.getCover();
                Object object8 = "";
                if (object2 == null || (object2 = ((Cover)object2).getUrl()) == null) {
                    object2 = object8;
                }
                Object object9 = (object7 = shorttvModel$UGCVideo.getCover()) != null && (object7 = ((Cover)object7).getThumbnail()) != null ? object7 : object8;
                int n14 = 8120;
                n12 = 0;
                object7 = null;
                n11 = 0;
                object8 = object2;
                b$a.m((b$a)object4, (Context)object3, (ImageView)object, (String)object2, 0, 0, false, (String)object9, false, false, false, false, false, 0, n14, null);
                n13 = R$id.tv_title;
                object2 = (TextView)((BaseViewHolder)object6).getView(n13);
                object4 = shorttvModel$UGCVideo.getEpTitle();
                n10 = 0;
                object3 = null;
                if (object4 == null) break block14;
                n9 = StringsKt.q0((CharSequence)object4);
                if (n9 != 0) {
                    n8 = 0;
                    object4 = null;
                }
                if (object4 != null) break block15;
            }
            object4 = shorttvModel$UGCVideo.getTitle();
        }
        ((TextView)object2).setText((CharSequence)object4);
        n13 = R$id.tv_duration;
        object4 = shorttvModel$UGCVideo.getDuration();
        if (object4 != null) {
            long l8 = (Long)object4;
            object4 = ShortTvExtKt.p(l8);
        } else {
            n8 = 0;
            object4 = null;
        }
        ((BaseViewHolder)object6).setText(n13, (CharSequence)object4);
        n13 = R$id.tv_language;
        object4 = shorttvModel$UGCVideo.getCorner();
        ((BaseViewHolder)object6).setText(n13, (CharSequence)object4);
        object2 = new SpannableStringBuilder();
        object4 = shorttvModel$UGCVideo.getWatchNum();
        if (object4 != null) {
            object4 = ShortTvExtKt.t((String)object4);
        } else {
            n8 = 0;
            object4 = null;
        }
        object = new StringBuilder();
        ((StringBuilder)object).append((String)object4);
        ((StringBuilder)object).append(" views");
        object4 = ((StringBuilder)object).toString();
        ((SpannableStringBuilder)object2).append((CharSequence)object4);
        ((SpannableStringBuilder)object2).append("\ufffc");
        object4 = ShortTvExtKt.f(this.getContext());
        n9 = ((SpannableStringBuilder)object2).length();
        int n15 = 1;
        n12 = ((SpannableStringBuilder)object2).length();
        n11 = 33;
        ((SpannableStringBuilder)object2).setSpan(object4, n9 -= n15, n12, n11);
        object4 = shorttvModel$UGCVideo.getReleaseDate();
        if (object4 != null) {
            object3 = ShortTvExtKt.q((String)object4);
        }
        object4 = String.valueOf(object3);
        ((SpannableStringBuilder)object2).append((CharSequence)object4);
        n8 = R$id.tv_info;
        ((BaseViewHolder)object6).setText(n8, (CharSequence)object2);
        n13 = R$id.v_corner;
        object4 = shorttvModel$UGCVideo.getCorner();
        if (object4 != null && (n8 = object4.length()) != 0) {
            n8 = 0;
            object4 = null;
        } else {
            n8 = n15;
        }
        ((BaseViewHolder)object6).setVisible(n13, (n8 ^= n15) != 0);
        n13 = R$id.tv_title;
        object6 = (ShortTvGradientTextView)((BaseViewHolder)object6).getView(n13);
        n13 = shorttvModel$UGCVideo.isSelected() ? 1 : 0;
        if (n13 != 0) {
            object2 = this.getContext();
            int n16 = R$color.short_tv_main_gradient_start;
            n13 = b.getColor((Context)object2, n16);
            object5 = this.getContext();
            n8 = R$color.short_tv_main_gradient_center;
            n16 = b.getColor((Context)object5, n8);
            object4 = this.getContext();
            n10 = R$color.short_tv_main_gradient_end;
            n8 = b.getColor((Context)object4, n10);
            ((ShortTvGradientTextView)object6).setGradientColors(n13, n16, n8);
        } else {
            object2 = this.getContext();
            int n17 = R$color.short_tv_white_80;
            n13 = b.getColor((Context)object2, n17);
            object5 = this.getContext();
            n8 = R$color.short_tv_white_80;
            n17 = b.getColor((Context)object5, n8);
            object4 = this.getContext();
            n10 = R$color.short_tv_white_80;
            n8 = b.getColor((Context)object4, n10);
            ((ShortTvGradientTextView)object6).setGradientColors(n13, n17, n8);
        }
    }

    public f b(BaseQuickAdapter baseQuickAdapter) {
        Intrinsics.h(baseQuickAdapter, "baseQuickAdapter");
        f f9 = new f(baseQuickAdapter);
        return f9;
    }

    public g f(BaseQuickAdapter baseQuickAdapter) {
        Intrinsics.h(baseQuickAdapter, "baseQuickAdapter");
        g g9 = new g(baseQuickAdapter);
        return g9;
    }
}

