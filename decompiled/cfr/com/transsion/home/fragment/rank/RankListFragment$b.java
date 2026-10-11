/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.rank;

import ak.k;
import ak.t;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baseui.R$string;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.R$mipmap;
import com.transsion.home.fragment.rank.o;
import com.transsion.home.fragment.rank.p;
import com.transsion.home.fragment.rank.q;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.widget.DownloadView;
import ej.f;
import ej.f$a;
import ej.f$b;
import il.a;
import il.b;
import java.util.LinkedHashMap;
import java.util.List;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import r6.i;
import rl.h;

public final class RankListFragment$b
extends BaseQuickAdapter
implements i {
    public static final int F = 8;

    public RankListFragment$b() {
        int n8 = R$layout.item_movie_rank_subject;
        super(n8, null, 2, null);
    }

    public static /* synthetic */ void B1(RankListFragment$b rankListFragment$b, Subject subject, int n8, View view) {
        RankListFragment$b.G1(rankListFragment$b, subject, n8, view);
    }

    public static /* synthetic */ void C1(TextView textView, TextView textView2, Subject subject) {
        RankListFragment$b.F1(textView, textView2, subject);
    }

    public static /* synthetic */ void D1(RankListFragment$b rankListFragment$b, Subject subject, int n8, View view) {
        RankListFragment$b.H1(rankListFragment$b, subject, n8, view);
    }

    private static final void F1(TextView textView, TextView object, Subject subject) {
        int n8;
        int n9 = ((TextView)object).getLineCount();
        n9 = n9 > (n8 = 1) ? 2 : 3;
        textView.setMaxLines(n9);
        object = subject.getDescription();
        textView.setText((CharSequence)object);
    }

    private static final void G1(RankListFragment$b rankListFragment$b, Subject subject, int n8, View view) {
        rankListFragment$b.N1(subject, n8);
    }

    private static final void H1(RankListFragment$b rankListFragment$b, Subject subject, int n8, View view) {
        rankListFragment$b.M1(subject, n8);
    }

    private final int I1(int n8) {
        int n9;
        n8 = n8 != 0 ? (n8 != (n9 = 1) ? (n8 != (n9 = 2) ? R$mipmap.ic_rank_defalut : R$mipmap.ic_rank_03) : R$mipmap.ic_rank_02) : R$mipmap.ic_rank_01;
        return n8;
    }

    private final void J1(Subject subject, int n8) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        b.e(subject, linkedHashMap);
        linkedHashMap.put("event_type", "rank_item_browse");
        String string2 = String.valueOf(n8);
        linkedHashMap.put("position", string2);
        hj.i.a.D("rank_all_page", linkedHashMap);
    }

    private final void K1(Subject subject, int n8, String string2) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        b.e(subject, linkedHashMap);
        String string3 = String.valueOf(n8);
        linkedHashMap.put("position", string3);
        linkedHashMap.put("event_type", "rank_item_click");
        linkedHashMap.put("click_type", string2);
        hj.i.a.p("rank_all_page", linkedHashMap);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void L1(Subject subject, DownloadView downloadView) {
        int n8;
        Object object;
        Object object2;
        if (subject != null) {
            object2 = subject.getHasResource();
            object = Boolean.TRUE;
            n8 = Intrinsics.c(object2, object);
        } else {
            n8 = 0;
            object2 = null;
        }
        if (n8 == 0) {
            c.h(downloadView);
            return;
        }
        c.k(downloadView);
        object2 = t.a;
        n8 = ((t)object2).b();
        if (n8 != 0) {
            object2 = subject.getSubjectType();
            object = SubjectType.SHORT_TV;
            int n9 = ((SubjectType)((Object)object)).getValue();
            if (object2 == null || (n8 = ((Integer)object2).intValue()) != n9) {
                downloadView.setShowPlayType();
                return;
            }
        }
        String string2 = subject.getSubjectId();
        int n10 = R$string.download_movie;
        int n11 = 14;
        DownloadView.setShowType$default(downloadView, string2, null, null, false, n10, n11, null);
    }

    private final void M1(Subject subject, int n8) {
        Object object = this.getContext();
        object = h.g(subject, "rank_all_page", (Context)object, "rank_all");
        this.K1(subject, n8, (String)object);
    }

    private final void N1(Subject subject, int n8) {
        h.f(subject, "rank_all");
        this.K1(subject, n8, "poster_click");
    }

    protected void E1(BaseViewHolder object, Subject subject) {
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
        Object object5 = "";
        if (object4 == null || (object4 = ((Cover)object4).getUrl()) == null) {
            object4 = object5;
        }
        object3 = ((f$b)object3).g((String)object4);
        object4 = subject.getCover();
        if (object4 == null || (object4 = ((Cover)object4).getThumbnail()) == null) {
            object4 = object5;
        }
        ((f$b)object3).l((String)object4).d((ImageView)object2);
        object2 = this.getData();
        n9 = k.e((List)object2, subject);
        int n10 = R$id.rank_item_rank_tag;
        object3 = (AppCompatImageView)((BaseViewHolder)object).getViewOrNull(n10);
        if (object3 != null) {
            n8 = this.I1(n9);
            ((AppCompatImageView)object3).setImageResource(n8);
        }
        n10 = R$id.rank_item_corner;
        object4 = subject.getCorner();
        ((BaseViewHolder)object).setText(n10, (CharSequence)object4);
        n10 = 2;
        if (n9 > n10) {
            n10 = 9;
            if (n9 < n10) {
                n10 = n9 + 1;
                object4 = new StringBuilder();
                object5 = "0";
                ((StringBuilder)object4).append((String)object5);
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
            ((BaseViewHolder)object).setText(n10, (CharSequence)object5);
        }
        n10 = R$id.rank_item_title;
        object3 = (TextView)((BaseViewHolder)object).getView(n10);
        n8 = R$id.rank_item_des;
        object4 = (TextView)((BaseViewHolder)object).getView(n8);
        object5 = subject.getTitle();
        ((TextView)object3).setText((CharSequence)object5);
        int n11 = a.d();
        ((TextView)object3).setGravity(n11);
        object5 = new o((TextView)object4, (TextView)object3, subject);
        ((View)object3).post((Runnable)object5);
        n10 = R$id.rank_item_download;
        object3 = (DownloadView)((BaseViewHolder)object).getView(n10);
        this.L1(subject, (DownloadView)object3);
        n10 = R$id.rank_item_imdb;
        object4 = subject.getImdbRate();
        ((BaseViewHolder)object).setText(n10, (CharSequence)object4);
        object3 = ((RecyclerView$b0)object).itemView;
        object4 = new p(this, subject, n9);
        ((View)object3).setOnClickListener((View.OnClickListener)object4);
        n10 = R$id.rank_item_download;
        object = ((BaseViewHolder)object).getView(n10);
        object3 = new q(this, subject, n9);
        ((View)object).setOnClickListener((View.OnClickListener)object3);
        this.J1(subject, n9);
    }
}

