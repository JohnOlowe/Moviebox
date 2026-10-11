/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.rank;

import ak.k;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.R$mipmap;
import com.transsion.home.fragment.rank.n;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import ej.f;
import ej.f$a;
import ej.f$b;
import il.a;
import il.b;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import r6.i;
import rl.h;

public final class RankListFragment$a
extends BaseQuickAdapter
implements i {
    public static final int F = 8;

    public RankListFragment$a() {
        int n8 = R$layout.item_movie_rank_education_subject;
        super(n8, null, 2, null);
    }

    public static /* synthetic */ void B1(RankListFragment$a rankListFragment$a, Subject subject, int n8, View view) {
        RankListFragment$a.D1(rankListFragment$a, subject, n8, view);
    }

    private static final void D1(RankListFragment$a rankListFragment$a, Subject subject, int n8, View view) {
        rankListFragment$a.I1(subject, n8);
    }

    private final String E1(int n8) {
        int n9 = n8 / 3600;
        int n10 = n8 % 3600 / 60;
        Integer n11 = n9;
        Integer n12 = n10;
        Object object = Integer.valueOf(n8 %= 60);
        int n13 = 3;
        Object[] objectArray = new Object[n13];
        objectArray[0] = n11;
        objectArray[1] = n12;
        objectArray[2] = object;
        object = Arrays.copyOf(objectArray, n13);
        object = String.format("%02d:%02d:%02d", object);
        Intrinsics.g(object, "format(...)");
        return object;
    }

    private final int F1(int n8) {
        int n9;
        n8 = n8 != 0 ? (n8 != (n9 = 1) ? (n8 != (n9 = 2) ? R$mipmap.ic_rank_defalut : R$mipmap.ic_rank_03) : R$mipmap.ic_rank_02) : R$mipmap.ic_rank_01;
        return n8;
    }

    private final void G1(Subject subject, int n8) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        b.e(subject, linkedHashMap);
        linkedHashMap.put("event_type", "rank_item_browse");
        String string2 = String.valueOf(n8);
        linkedHashMap.put("position", string2);
        hj.i.a.D("rank_all_page", linkedHashMap);
    }

    private final void H1(Subject subject, int n8) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        b.e(subject, linkedHashMap);
        String string2 = String.valueOf(n8);
        linkedHashMap.put("position", string2);
        linkedHashMap.put("event_type", "rank_item_click");
        linkedHashMap.put("click_type", "poster_click");
        hj.i.a.p("rank_all_page", linkedHashMap);
    }

    private final void I1(Subject subject, int n8) {
        h.f(subject, "rank_all");
        this.H1(subject, n8);
    }

    protected void C1(BaseViewHolder object, Subject subject) {
        int n8;
        Intrinsics.h(object, "holder");
        Intrinsics.h(subject, "item");
        int n9 = R$id.rank_item_image;
        Object object2 = (ImageView)((BaseViewHolder)object).getView(n9);
        Object object3 = f.a;
        Object object4 = ((View)object2).getContext();
        Intrinsics.g(object4, "getContext(...)");
        object3 = ((f$a)object3).m((Context)object4);
        object4 = subject.getCover();
        CharSequence charSequence = "";
        if (object4 == null || (object4 = ((Cover)object4).getUrl()) == null) {
            object4 = charSequence;
        }
        object3 = ((f$b)object3).g((String)object4);
        object4 = subject.getCover();
        if (object4 == null || (object4 = ((Cover)object4).getThumbnail()) == null) {
            object4 = charSequence;
        }
        ((f$b)object3).l((String)object4).d((ImageView)object2);
        object2 = this.getData();
        n9 = k.e((List)object2, subject);
        int n10 = R$id.rank_item_rank_tag;
        object3 = (AppCompatImageView)((BaseViewHolder)object).getViewOrNull(n10);
        if (object3 != null) {
            n8 = this.F1(n9);
            ((AppCompatImageView)object3).setImageResource(n8);
        }
        if (n9 > (n10 = 2)) {
            n10 = 9;
            if (n9 < n10) {
                n10 = n9 + 1;
                object4 = new StringBuilder();
                charSequence = "0";
                ((StringBuilder)object4).append((String)charSequence);
                ((StringBuilder)object4).append(n10);
                object3 = ((StringBuilder)object4).toString();
            } else {
                n10 = n9 + 1;
                object3 = String.valueOf(n10);
            }
            n8 = R$id.rank_item_tag_rank;
            ((BaseViewHolder)object).setText(n8, (CharSequence)object3);
        } else {
            n10 = R$id.rank_item_tag_rank;
            ((BaseViewHolder)object).setText(n10, charSequence);
        }
        n10 = R$id.rank_item_rank_duration;
        object3 = (TextView)((BaseViewHolder)object).getView(n10);
        object4 = subject.getDurationSeconds();
        if (object4 != null) {
            n8 = (Integer)object4;
        } else {
            n8 = 0;
            object4 = null;
        }
        object4 = this.E1(n8);
        ((TextView)object3).setText((CharSequence)object4);
        n10 = R$id.rank_item_title;
        object3 = (TextView)((BaseViewHolder)object).getView(n10);
        object4 = subject.getTitle();
        ((TextView)object3).setText((CharSequence)object4);
        n8 = a.d();
        ((TextView)object3).setGravity(n8);
        n10 = R$id.rank_item_des;
        object3 = (TextView)((BaseViewHolder)object).getView(n10);
        object4 = subject.getViewers();
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append(object4);
        ((StringBuilder)charSequence).append(" students");
        object4 = ((StringBuilder)charSequence).toString();
        ((TextView)object3).setText((CharSequence)object4);
        object = ((RecyclerView$b0)object).itemView;
        object3 = new n(this, subject, n9);
        ((View)object).setOnClickListener((View.OnClickListener)object3);
        this.G1(subject, n9);
    }
}

