/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.view.HRecyclerView;
import com.transsion.home.view.OpRankingView$setDatas$2$1$1;
import com.transsion.home.view.RankingAdapter;
import com.transsion.home.view.e;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.DownloadManagerApi;
import ig.b;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import p6.d;
import rl.c;

public final class OpRankingView
extends LinearLayoutCompat {
    public static final int $stable = 8;
    private RankingAdapter a;
    private int b;
    private final TreeSet c;

    public OpRankingView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public OpRankingView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public OpRankingView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        object = LayoutInflater.from((Context)object);
        int n9 = R$layout.post_list_item_ranking_view;
        n8 = 1;
        ((LayoutInflater)object).inflate(n9, (ViewGroup)this, n8 != 0);
        this.setOrientation(n8);
        this.c = object = SetsKt.e(new Integer[0]);
    }

    public static /* synthetic */ void d(List list2, OpRankingView opRankingView, OperateItem operateItem, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        OpRankingView.f(list2, opRankingView, operateItem, baseQuickAdapter, view, n8);
    }

    private final void e(Subject object) {
        int n8;
        Object object2 = ((Subject)object).getSubjectType();
        Object object3 = SubjectType.SHORT_TV;
        int n9 = ((SubjectType)((Object)object3)).getValue();
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == n9) {
            object3 = DownloadManagerApi.j.a();
            object2 = this.getContext();
            Intrinsics.f(object2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            Object object4 = object2;
            object4 = (FragmentActivity)object2;
            String string2 = ((Subject)object).getOps();
            int n10 = 384;
            String string3 = "Trending";
            String string4 = "";
            String string5 = "download_subject";
            DownloadManagerApi.e0((DownloadManagerApi)object3, (FragmentActivity)object4, string3, string4, string2, string5, false, (Subject)object, null, null, n10, null);
        } else {
            object2 = TheRouter.c("/movie/detail");
            object3 = ((Subject)object).getSubjectType();
            if (object3 != null) {
                n9 = (Integer)object3;
            } else {
                object3 = SubjectType.MOVIE;
                n9 = ((SubjectType)((Object)object3)).getValue();
            }
            object2 = ((Navigator)object2).F("subject_type", n9);
            String string6 = ((Subject)object).getSubjectId();
            object2 = ((Navigator)object2).K("id", string6).K("module_name", "opt_ranking");
            object3 = "ops";
            object = ((Subject)object).getOps();
            object = ((Navigator)object2).K((String)object3, (String)object);
            object2 = this.getContext();
            n9 = 2;
            string6 = null;
            Navigator.x((Navigator)object, (Context)object2, null, n9, null);
        }
    }

    private static final void f(List list2, OpRankingView opRankingView, OperateItem operateItem, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        Object object = list2;
        Object object2 = baseQuickAdapter;
        Intrinsics.h(baseQuickAdapter, "adapter");
        object2 = view;
        Intrinsics.h(view, "view");
        Subject subject = (Subject)list2.get(n8);
        object = (Subject)list2.get(n8);
        object2 = opRankingView;
        opRankingView.e((Subject)object);
        object2 = rl.c.a;
        String string2 = PostItemType.OP_RANKING.getValue();
        String string3 = subject.getSubjectId();
        String string4 = subject.getOps();
        Boolean bl = subject.getHasResource();
        Integer n9 = n8;
        Boolean bl2 = subject.getBuiltIn();
        String string5 = subject.getTag();
        String string6 = operateItem.getTitle();
        String string7 = operateItem.getOpId();
        rl.c.d((c)object2, "Trending", "opt", string2, string3, null, string4, bl, null, null, n9, null, bl2, string5, string6, string7, 1424, null);
    }

    public final SortedSet calcExposureLines(GridLayoutManager object) {
        block6: {
            int n8;
            block5: {
                Object object2 = "gridLayoutManager";
                Intrinsics.h(object, (String)object2);
                n8 = ((RecyclerView$m)object).getChildCount();
                int n9 = 0;
                Integer n10 = null;
                if (n8 != 0) break block5;
                object = this.a;
                if (object == null || (object = ((BaseQuickAdapter)object).getData()) == null) break block6;
                object = ((Iterable)object).iterator();
                while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                    object2 = object.next();
                    int n11 = n9 + 1;
                    if (n9 < 0) {
                        CollectionsKt.u();
                    }
                    object2 = (Subject)object2;
                    object2 = this.c;
                    n10 = n9;
                    ((TreeSet)object2).add(n10);
                    n9 = n11;
                }
                break block6;
            }
            n8 = this.b;
            for (int i8 = 0; i8 < n8; ++i8) {
                Object object3;
                int n12 = i8 * 3;
                Object object4 = ((LinearLayoutManager)object).findViewByPosition(n12);
                if (object4 != null) {
                    object3 = new Rect();
                    n12 = ((View)object4).getGlobalVisibleRect((Rect)object3) ? 1 : 0;
                } else {
                    n12 = 0;
                    object4 = null;
                }
                if (n12 == 0) continue;
                object4 = this.c;
                object3 = i8;
                ((TreeSet)object4).add(object3);
            }
        }
        return this.c;
    }

    public final void setDatas(OperateItem operateItem) {
        List list2;
        if (operateItem == null) {
            return;
        }
        int n8 = R$id.tv_title;
        View view = (AppCompatTextView)this.findViewById(n8);
        if (view != null) {
            list2 = operateItem.getTitle();
            ((TextView)view).setText((CharSequence)((Object)list2));
        }
        if ((view = (HRecyclerView)this.findViewById(n8 = R$id.recycler_view)) != null && (list2 = operateItem.getRankings()) != null) {
            Object object = view.getContext();
            Object object2 = new OpRankingView$setDatas$2$1$1((Context)object);
            ((RecyclerView)view).setLayoutManager((RecyclerView$m)object2);
            int n9 = ((RecyclerView)view).getItemDecorationCount();
            int n10 = 1;
            float f9 = Float.MIN_VALUE;
            if (n9 < n10) {
                f9 = 4.0f;
                int n11 = a0.a(f9);
                n10 = a0.a(f9);
                float f10 = 16.0f;
                int n12 = a0.a(f10);
                int n13 = a0.a(f10);
                object = new b(n11, n10, n12, n13);
                ((RecyclerView)view).addItemDecoration((RecyclerView$l)object);
            }
            this.b = n9 = list2.size() / 3;
            n10 = 0;
            f9 = 0.0f;
            list2 = list2.subList(0, n9 *= 3);
            object2 = list2;
            object2 = CollectionsKt.U0(list2);
            object = new RankingAdapter((List)object2);
            object2 = new e(list2, this, operateItem);
            ((BaseQuickAdapter)object).w1((d)object2);
            ((RecyclerView)view).setAdapter((RecyclerView$Adapter)object);
            this.a = object;
        }
    }
}

