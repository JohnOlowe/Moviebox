package com.transsion.rewardscenter.task.ad;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.b;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.rewardscenter.R$color;
import com.transsion.rewardscenter.task.ad.v;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000b\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/transsion/rewardscenter/task/ad/d;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/rewardscenter/task/ad/v;", "Lcom/transsion/rewardscenter/task/ad/MemberTaskAdHelper;", "adHelper", "<init>", "(Lcom/transsion/rewardscenter/task/ad/MemberTaskAdHelper;)V", "", "data", "", "position", "N1", "(Ljava/util/List;I)I", "a", "RewardsCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class d extends BaseProviderMultiAdapter<v> {
    public static final int G = 8;

    public d(MemberTaskAdHelper memberTaskAdHelper) {
        super((List) null, 1, (DefaultConstructorMarker) null);
        F1(new r(memberTaskAdHelper));
        F1(new s());
        F1(new m(memberTaskAdHelper));
        F1(new p(memberTaskAdHelper));
    }

    /* access modifiers changed from: protected */
    public int N1(List<? extends v> list, int i11) {
        Intrinsics.h(list, "data");
        v vVar = (v) list.get(i11);
        if (vVar instanceof v.c) {
            return AdTaskType.STAGE_AD.getValue();
        }
        if (vVar instanceof v.a) {
            return AdTaskType.REGULAR_AD.getValue();
        }
        if (vVar instanceof v.b) {
            return AdTaskType.REWARD_AD.getValue();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* compiled from: source */
    public static final class a extends RecyclerView.l {

        /* renamed from: a  reason: collision with root package name */
        private final int f59938a;

        /* renamed from: b  reason: collision with root package name */
        private final int f59939b;

        /* renamed from: c  reason: collision with root package name */
        private final Paint f59940c;

        public a(int i11, int i12) {
            this.f59938a = i11;
            this.f59939b = i12;
            this.f59940c = new Paint();
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            int i11;
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            if (recyclerView.getChildAdapterPosition(view) < yVar.b() - 1) {
                i11 = this.f59938a + this.f59939b;
            } else {
                i11 = this.f59938a;
            }
            rect.set(0, 0, 0, i11);
        }

        public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.y yVar) {
            Intrinsics.h(canvas, "c");
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            this.f59940c.setColor(b.getColor(recyclerView.getContext(), R$color.prize_list_divider));
            int childCount = recyclerView.getChildCount() - 1;
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = recyclerView.getChildAt(i11);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                int paddingLeft = recyclerView.getPaddingLeft();
                int bottom = childAt.getBottom() + ((RecyclerView.n) layoutParams).bottomMargin;
                canvas.drawRect((float) paddingLeft, (float) bottom, (float) (recyclerView.getWidth() - recyclerView.getPaddingRight()), (float) (this.f59939b + bottom), this.f59940c);
            }
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(i11, (i13 & 2) != 0 ? 1 : i12);
        }
    }
}
