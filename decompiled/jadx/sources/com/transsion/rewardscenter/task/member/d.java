package com.transsion.rewardscenter.task.member;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.b;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.cloud.config.utils.XLogUtil;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.rewardscenter.R$color;
import com.transsion.rewardscenterapi.MemberTaskItem;
import com.transsion.rewardscenterapi.TaskType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000b\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u000f2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/transsion/rewardscenter/task/member/d;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/rewardscenterapi/MemberTaskItem;", "Lwp/a;", "config", "<init>", "(Lwp/a;)V", "", "data", "", "position", "N1", "(Ljava/util/List;I)I", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "provider", "", "F1", "(Lcom/chad/library/adapter/base/provider/BaseItemProvider;)V", "", "list", "n1", "(Ljava/util/Collection;)V", "", "G", "Ljava/util/Set;", "supportTaskTypes", "a", "RewardsCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class d extends BaseProviderMultiAdapter<MemberTaskItem> {
    public static final int H = 8;
    private final Set<Integer> G = new LinkedHashSet();

    /* compiled from: source */
    public static final class a extends RecyclerView.l {

        /* renamed from: a  reason: collision with root package name */
        private final int f60053a;

        /* renamed from: b  reason: collision with root package name */
        private final Paint f60054b;

        /* renamed from: c  reason: collision with root package name */
        private final int f60055c;

        /* renamed from: d  reason: collision with root package name */
        private final int f60056d;

        /* renamed from: e  reason: collision with root package name */
        private final int f60057e;

        public a() {
            this(0, 1, (DefaultConstructorMarker) null);
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            Intrinsics.f(adapter, "null cannot be cast to non-null type com.transsion.rewardscenter.task.member.MemberTaskAdapter");
            Integer taskSubType = ((MemberTaskItem) ((d) adapter).getItem(childAdapterPosition)).getTaskSubType();
            TaskType taskType = TaskType.TITLE;
            int value = taskType.getValue();
            if (taskSubType != null && taskSubType.intValue() == value) {
                rect.top = this.f60055c;
            } else if (childAdapterPosition > 0) {
                RecyclerView.Adapter adapter2 = recyclerView.getAdapter();
                Intrinsics.f(adapter2, "null cannot be cast to non-null type com.transsion.rewardscenter.task.member.MemberTaskAdapter");
                Integer taskSubType2 = ((MemberTaskItem) ((d) adapter2).getItem(childAdapterPosition - 1)).getTaskSubType();
                int value2 = taskType.getValue();
                if (taskSubType2 != null && taskSubType2.intValue() == value2) {
                    rect.top = this.f60056d;
                } else {
                    rect.top = this.f60057e;
                }
            }
            if (childAdapterPosition == yVar.b() - 1) {
                rect.bottom = a0.a(12.0f);
            }
        }

        public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.y yVar) {
            Intrinsics.h(canvas, "c");
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            this.f60054b.setColor(b.getColor(recyclerView.getContext(), R$color.prize_list_divider));
            int childCount = recyclerView.getChildCount() - 1;
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = recyclerView.getChildAt(i11);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                int paddingLeft = recyclerView.getPaddingLeft();
                int bottom = childAt.getBottom() + ((RecyclerView.n) layoutParams).bottomMargin;
                canvas.drawRect((float) paddingLeft, (float) bottom, (float) (recyclerView.getWidth() - recyclerView.getPaddingRight()), (float) (this.f60053a + bottom), this.f60054b);
            }
        }

        public a(int i11) {
            this.f60053a = i11;
            this.f60054b = new Paint();
            this.f60055c = a0.a(24.0f);
            this.f60056d = a0.a(8.0f);
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? 1 : i11);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(wp.a aVar) {
        super((List) null, 1, (DefaultConstructorMarker) null);
        Intrinsics.h(aVar, XLogUtil.TAG);
        F1(new k(aVar));
        F1(new h(aVar));
        F1(new j(aVar));
        F1(new e(aVar));
        F1(new i(aVar));
        F1(new f(aVar));
        F1(new g(aVar));
    }

    public void F1(BaseItemProvider baseItemProvider) {
        Intrinsics.h(baseItemProvider, "provider");
        this.G.add(Integer.valueOf(baseItemProvider.l()));
        super.F1(baseItemProvider);
    }

    /* access modifiers changed from: protected */
    public int N1(List<MemberTaskItem> list, int i11) {
        Intrinsics.h(list, "data");
        Integer taskSubType = list.get(i11).getTaskSubType();
        if (taskSubType != null) {
            return taskSubType.intValue();
        }
        return 0;
    }

    public void n1(Collection<MemberTaskItem> collection) {
        ArrayList arrayList = new ArrayList();
        if (collection == null) {
            collection = new ArrayList<>();
        }
        for (MemberTaskItem next : collection) {
            if (CollectionsKt.b0(this.G, next.getTaskSubType())) {
                arrayList.add(next);
            } else {
                a.C0299a aVar = lg.a.f27369a;
                Integer taskSubType = next.getTaskSubType();
                a.C0299a.f(aVar, "MemberTask", "task type " + taskSubType + " not support", false, 4, (Object) null);
            }
        }
        super.n1(arrayList);
    }
}
