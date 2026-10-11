/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.edcation.CourseManager;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.R$mipmap;
import com.transsion.home.adapter.suboperate.adapter.o;
import com.transsion.home.adapter.suboperate.adapter.p;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingListItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import ej.f;
import ej.f$b;
import il.b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rl.h;

public final class q
extends BaseQuickAdapter {
    public static final int I = 8;
    private final OperateItem F;
    private final int G;
    private final int H;

    public q(int n8, OperateItem operateItem, int n9) {
        Intrinsics.h(operateItem, "operateItem");
        super(n8, null, 2, null);
        this.F = operateItem;
        this.G = n9;
        n8 = y.e();
        int n10 = y.c();
        n8 = Math.min(n8, n10);
        n10 = a0.a(54.0f);
        this.H = n8 -= n10;
    }

    public /* synthetic */ q(int n8, OperateItem operateItem, int n9, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n10 &= 1) != 0) {
            n8 = R$layout.item_provider_ranklist;
        }
        this(n8, operateItem, n9);
    }

    public static /* synthetic */ void B1(Subject subject, q q8, RankingListItem rankingListItem, int n8, View view) {
        q.F1(subject, q8, rankingListItem, n8, view);
    }

    public static /* synthetic */ void C1(Subject subject, q q8, View view) {
        q.I1(subject, q8, view);
    }

    private static final void F1(Subject subject, q q8, RankingListItem rankingListItem, int n8, View view) {
        h.f(subject, "opt_ranking_list");
        q8.K1(rankingListItem, n8);
    }

    private final int G1(int n8) {
        int n9;
        n8 = n8 != 0 ? (n8 != (n9 = 1) ? (n8 != (n9 = 2) ? R$mipmap.ic_rank_defalut : R$mipmap.ic_rank_03) : R$mipmap.ic_rank_02) : R$mipmap.ic_rank_01;
        return n8;
    }

    private final View H1(Context object, Subject object2, ViewGroup view, int n8) {
        int n9;
        Object object3 = LayoutInflater.from((Context)object);
        int n10 = R$layout.item_provider_ranklist_items;
        int n11 = 0;
        view = ((LayoutInflater)object3).inflate(n10, (ViewGroup)view, false);
        int n12 = R$id.sub_operation_rankinglist_cover;
        object3 = view.findViewById(n12);
        Intrinsics.g(object3, "findViewById(...)");
        object3 = (ShapeableImageView)object3;
        Object object4 = f.a.m((Context)object);
        Object object5 = ((Subject)object2).getCover();
        String string2 = "";
        if (object5 == null || (object5 = ((Cover)object5).getUrl()) == null) {
            object5 = string2;
        }
        ((f$b)object4).g((String)object5).d((ImageView)object3);
        n12 = R$id.sub_operation_rankinglist_title;
        object3 = (TextView)view.findViewById(n12);
        object4 = ((Subject)object2).getTitle();
        ((TextView)object3).setText((CharSequence)object4);
        n12 = R$id.sub_operation_rankinglist_tag;
        object3 = (TextView)view.findViewById(n12);
        object = a.b((Context)object, (Subject)object2);
        ((TextView)object3).setText((CharSequence)object);
        int n13 = R$id.sub_operation_rankinglist_add_icon;
        object = (ImageView)view.findViewById(n13);
        if (object != null) {
            object3 = new p((Subject)object2, this);
            ((View)object).setOnClickListener((View.OnClickListener)object3);
        }
        Intrinsics.e(object);
        object2 = ((Subject)object2).getSeenStatus();
        if (object2 != null) {
            n11 = (Integer)object2;
        }
        this.L1((ImageView)object, n11);
        n13 = R$id.sub_operation_rankinglist_rank;
        object = (AppCompatImageView)view.findViewById(n13);
        if (object != null) {
            n9 = this.G1(n8);
            ((AppCompatImageView)object).setImageResource(n9);
        }
        n13 = R$id.sub_operation_rankinglist_text;
        object = (TextView)view.findViewById(n13);
        n9 = 2;
        if (n8 > n9) {
            n9 = 9;
            if (n8 < n9) {
                object2 = new StringBuilder();
                object3 = "0";
                ((StringBuilder)object2).append((String)object3);
                ((StringBuilder)object2).append(++n8);
                object2 = ((StringBuilder)object2).toString();
            } else {
                object2 = String.valueOf(++n8);
            }
            ((TextView)object).setText((CharSequence)object2);
        } else {
            ((TextView)object).setText(string2);
        }
        Intrinsics.e(view);
        return view;
    }

    private static final void I1(Subject subject, q object, View object2) {
        CourseManager.v(CourseManager.a, subject, null, 2, null);
        object2 = SubTabFragment.u;
        int n8 = ((q)object).G;
        object = ((SubTabFragment$a)object2).a(n8);
        wk.a.b(subject, (String)object, "opt_banner");
    }

    private final void J1(RankingListItem object, int n8) {
        int n9;
        Object object2 = ((RankingListItem)object).getSubjects();
        Object object3 = null;
        if (object2 != null) {
            object2 = (Subject)object2.get(n8);
        } else {
            n9 = 0;
            object2 = null;
        }
        HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
        String string2 = "browse_rank_list_item";
        hashMap.put("event_type", string2);
        String string3 = "sequence";
        Object object4 = String.valueOf(n8);
        hashMap.put(string3, object4);
        if (object2 != null) {
            object3 = ((Subject)object2).getSubjectType();
        }
        object4 = String.valueOf(object3);
        hashMap.put("subject_type", object4);
        n8 = this.G;
        object4 = String.valueOf(n8);
        object3 = "tabId";
        hashMap.put(object3, object4);
        object = ((RankingListItem)object).getTitle();
        if (object == null) {
            object = "";
        }
        object4 = "groupTitle";
        hashMap.put(object4, object);
        object = this.F;
        b.a((OperateItem)object, hashMap);
        if (object2 != null) {
            b.e((Subject)object2, hashMap);
        }
        object = com.transsion.baselib.helper.a.a;
        object4 = SubTabFragment.u;
        n9 = this.G;
        object4 = ((SubTabFragment$a)object4).a(n9);
        ((com.transsion.baselib.helper.a)object).e((String)object4, hashMap);
    }

    private final void K1(RankingListItem object, int n8) {
        int n9;
        Object object2 = ((RankingListItem)object).getSubjects();
        Object object3 = null;
        if (object2 != null) {
            object2 = (Subject)object2.get(n8);
        } else {
            n9 = 0;
            object2 = null;
        }
        HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
        String string2 = "click_rank_list_item";
        hashMap.put("event_type", string2);
        String string3 = "sequence";
        Object object4 = String.valueOf(n8);
        hashMap.put(string3, object4);
        if (object2 != null) {
            object3 = ((Subject)object2).getSubjectType();
        }
        object4 = String.valueOf(object3);
        hashMap.put("subject_type", object4);
        n8 = this.G;
        object4 = String.valueOf(n8);
        object3 = "tabId";
        hashMap.put(object3, object4);
        object = ((RankingListItem)object).getTitle();
        if (object == null) {
            object = "";
        }
        object4 = "groupTitle";
        hashMap.put(object4, object);
        object = this.F;
        b.a((OperateItem)object, hashMap);
        if (object2 != null) {
            b.e((Subject)object2, hashMap);
        }
        object = com.transsion.baselib.helper.a.a;
        object4 = SubTabFragment.u;
        n9 = this.G;
        object4 = ((SubTabFragment$a)object4).a(n9);
        ((com.transsion.baselib.helper.a)object).b((String)object4, hashMap);
    }

    private final void L1(ImageView imageView, int n8) {
        int n9 = 1;
        n8 = n8 == n9 ? com.transsion.baseui.R$mipmap.ic_added : com.transsion.baseui.R$mipmap.ic_add;
        imageView.setImageResource(n8);
    }

    protected void D1(BaseViewHolder object, RankingListItem rankingListItem) {
        int n8;
        Intrinsics.h(object, "holder");
        Intrinsics.h(rankingListItem, "item");
        int n9 = R$id.sub_operation_rankinglist_root;
        object = (LinearLayout)((BaseViewHolder)object).getView(n9);
        ((ViewGroup)object).removeAllViews();
        Iterator iterator = ((View)object).getLayoutParams();
        ((ViewGroup.LayoutParams)((Object)iterator)).width = n8 = this.H;
        ((View)object).setLayoutParams((ViewGroup.LayoutParams)((Object)iterator));
        iterator = rankingListItem.getSubjects();
        if (iterator != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            n8 = 0;
            while (bl = iterator.hasNext()) {
                Object object2 = iterator.next();
                int n10 = n8 + 1;
                if (n8 < 0) {
                    CollectionsKt.u();
                }
                object2 = (Subject)object2;
                Object object3 = this.getContext();
                object3 = this.H1((Context)object3, (Subject)object2, (ViewGroup)object, n8);
                ((ViewGroup)object).addView((View)object3);
                o o8 = new o((Subject)object2, this, rankingListItem, n8);
                ((View)object3).setOnClickListener(o8);
                this.J1(rankingListItem, n8);
                n8 = n10;
            }
        }
    }

    protected void E1(BaseViewHolder object, RankingListItem object2, List object3) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        Intrinsics.h(object3, "payloads");
        super.G((BaseViewHolder)object, object2, (List)object3);
        int n8 = 0;
        object3 = (Subject)object3.get(0);
        object2 = ((RankingListItem)object2).getSubjects();
        int n9 = object2 != null ? CollectionsKt.n0((List)object2, object3) : -1;
        int n10 = R$id.sub_operation_rankinglist_root;
        object = (LinearLayout)((BaseViewHolder)object).getView(n10);
        if (n9 >= 0 && n9 < (n10 = ((ViewGroup)object).getChildCount())) {
            object = ((ViewGroup)object).getChildAt(n9);
            n9 = R$id.sub_operation_rankinglist_add_icon;
            object = (ImageView)((View)object).findViewById(n9);
            Intrinsics.e(object);
            if (object3 != null && (object2 = ((Subject)object3).getSeenStatus()) != null) {
                n8 = (Integer)object2;
            }
            this.L1((ImageView)object, n8);
        }
    }
}

