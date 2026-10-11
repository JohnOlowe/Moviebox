package com.transsion.home.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import bg.c;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.DownloadManagerApi;
import ig.b;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/transsion/home/view/OpRankingView;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "Lcom/transsion/moviedetailapi/bean/Subject;", "item", "", "e", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "Lcom/transsion/home/bean/OperateItem;", "operateItem", "setDatas", "(Lcom/transsion/home/bean/OperateItem;)V", "Landroidx/recyclerview/widget/GridLayoutManager;", "gridLayoutManager", "Ljava/util/SortedSet;", "calcExposureLines", "(Landroidx/recyclerview/widget/GridLayoutManager;)Ljava/util/SortedSet;", "Lcom/transsion/home/view/RankingAdapter;", "a", "Lcom/transsion/home/view/RankingAdapter;", "mAdapter", "b", "I", "mRow", "Ljava/util/TreeSet;", "c", "Ljava/util/TreeSet;", "set", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class OpRankingView extends LinearLayoutCompat {
    public static final int $stable = 8;

    /* renamed from: a  reason: collision with root package name */
    private RankingAdapter f54785a;

    /* renamed from: b  reason: collision with root package name */
    private int f54786b;

    /* renamed from: c  reason: collision with root package name */
    private final TreeSet f54787c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OpRankingView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        LayoutInflater.from(context).inflate(R$layout.post_list_item_ranking_view, this, true);
        setOrientation(1);
        this.f54787c = SetsKt.e(new Integer[0]);
    }

    private final void e(Subject subject) {
        int i11;
        Integer subjectType = subject.getSubjectType();
        int value = SubjectType.SHORT_TV.getValue();
        if (subjectType != null && subjectType.intValue() == value) {
            DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
            Context context = getContext();
            Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            DownloadManagerApi.e0(a11, (FragmentActivity) context, "Trending", "", subject.getOps(), "download_subject", false, subject, (String) null, (Boolean) null, 384, (Object) null);
            return;
        }
        Navigator c11 = TheRouter.c("/movie/detail");
        Integer subjectType2 = subject.getSubjectType();
        if (subjectType2 != null) {
            i11 = subjectType2.intValue();
        } else {
            i11 = SubjectType.MOVIE.getValue();
        }
        Navigator.x(c11.F("subject_type", i11).K("id", subject.getSubjectId()).K("module_name", "opt_ranking").K("ops", subject.getOps()), getContext(), (c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void f(List list, OpRankingView opRankingView, OperateItem operateItem, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        List list2 = list;
        int i12 = i11;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Subject subject = (Subject) list2.get(i12);
        opRankingView.e((Subject) list2.get(i12));
        rl.c.d(rl.c.f63044a, "Trending", "opt", PostItemType.OP_RANKING.getValue(), subject.getSubjectId(), (String) null, subject.getOps(), subject.getHasResource(), (Boolean) null, (String) null, Integer.valueOf(i11), (String) null, Boolean.valueOf(subject.getBuiltIn()), subject.getTag(), operateItem.getTitle(), operateItem.getOpId(), 1424, (Object) null);
    }

    public final SortedSet<Integer> calcExposureLines(GridLayoutManager gridLayoutManager) {
        boolean z10;
        List<Object> data;
        Intrinsics.h(gridLayoutManager, "gridLayoutManager");
        int i11 = 0;
        if (gridLayoutManager.getChildCount() == 0) {
            RankingAdapter rankingAdapter = this.f54785a;
            if (!(rankingAdapter == null || (data = rankingAdapter.getData()) == null)) {
                for (Object next : data) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        CollectionsKt.u();
                    }
                    Subject subject = (Subject) next;
                    this.f54787c.add(Integer.valueOf(i11));
                    i11 = i12;
                }
            }
        } else {
            int i13 = this.f54786b;
            for (int i14 = 0; i14 < i13; i14++) {
                View findViewByPosition = gridLayoutManager.findViewByPosition(i14 * 3);
                if (findViewByPosition != null) {
                    z10 = findViewByPosition.getGlobalVisibleRect(new Rect());
                } else {
                    z10 = false;
                }
                if (z10) {
                    this.f54787c.add(Integer.valueOf(i14));
                }
            }
        }
        return this.f54787c;
    }

    public final void setDatas(OperateItem operateItem) {
        List<Subject> rankings;
        if (operateItem != null) {
            AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(R$id.tv_title);
            if (appCompatTextView != null) {
                appCompatTextView.setText(operateItem.getTitle());
            }
            HRecyclerView hRecyclerView = (HRecyclerView) findViewById(R$id.recycler_view);
            if (hRecyclerView != null && (rankings = operateItem.getRankings()) != null) {
                hRecyclerView.setLayoutManager(new OpRankingView$setDatas$2$1$1(hRecyclerView.getContext()));
                if (hRecyclerView.getItemDecorationCount() < 1) {
                    hRecyclerView.addItemDecoration(new b(a0.a(4.0f), a0.a(4.0f), a0.a(16.0f), a0.a(16.0f)));
                }
                int size = rankings.size() / 3;
                this.f54786b = size;
                List<Subject> subList = rankings.subList(0, size * 3);
                RankingAdapter rankingAdapter = new RankingAdapter(CollectionsKt.U0(subList));
                rankingAdapter.w1(new e(subList, this, operateItem));
                hRecyclerView.setAdapter(rankingAdapter);
                this.f54785a = rankingAdapter;
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public OpRankingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public OpRankingView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }
}
