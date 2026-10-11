package com.transsion.rewardscenter.redeem;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.b;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.cloud.config.utils.XLogUtil;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.rewardscenter.R$color;
import com.transsion.rewardscenter.redeem.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000b\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/transsion/rewardscenter/redeem/d;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/rewardscenter/redeem/e;", "Lwp/a;", "config", "<init>", "(Lwp/a;)V", "", "data", "", "position", "N1", "(Ljava/util/List;I)I", "a", "RewardsCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class d extends BaseProviderMultiAdapter<e> {
    public static final int G = 8;

    /* compiled from: source */
    public static final class a extends RecyclerView.l {

        /* renamed from: a  reason: collision with root package name */
        private final int f59871a;

        /* renamed from: b  reason: collision with root package name */
        private final int f59872b;

        /* renamed from: c  reason: collision with root package name */
        private final Paint f59873c;

        public a() {
            this(0, 0, 3, (DefaultConstructorMarker) null);
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            int i11;
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            if (recyclerView.getChildAdapterPosition(view) < yVar.b() - 1) {
                i11 = this.f59871a + this.f59872b;
            } else {
                i11 = this.f59871a;
            }
            rect.set(0, 0, 0, i11);
        }

        public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.y yVar) {
            Intrinsics.h(canvas, "c");
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            this.f59873c.setColor(b.getColor(recyclerView.getContext(), R$color.prize_list_divider));
            int childCount = recyclerView.getChildCount() - 1;
            for (int i11 = 1; i11 < childCount; i11++) {
                View childAt = recyclerView.getChildAt(i11);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                int paddingLeft = recyclerView.getPaddingLeft();
                int bottom = childAt.getBottom() + ((RecyclerView.n) layoutParams).bottomMargin;
                canvas.drawRect((float) paddingLeft, (float) bottom, (float) (recyclerView.getWidth() - recyclerView.getPaddingRight()), (float) (this.f59872b + bottom), this.f59873c);
            }
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this((i13 & 1) != 0 ? 0 : i11, (i13 & 2) != 0 ? 1 : i12);
        }

        public a(int i11, int i12) {
            this.f59871a = i11;
            this.f59872b = i12;
            this.f59873c = new Paint();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(wp.a aVar) {
        super((List) null, 1, (DefaultConstructorMarker) null);
        Intrinsics.h(aVar, XLogUtil.TAG);
        F1(new i());
        F1(new SkuItemProvider(aVar));
        F1(new LotteryItemProvider(aVar));
    }

    /* access modifiers changed from: protected */
    public int N1(List<? extends e> list, int i11) {
        Intrinsics.h(list, "data");
        e eVar = (e) list.get(i11);
        if (eVar instanceof e.c) {
            return RedeemType.TITLE.getValue();
        }
        if (eVar instanceof e.b) {
            return RedeemType.SKU.getValue();
        }
        if (eVar instanceof e.a) {
            return RedeemType.LOTTERY.getValue();
        }
        throw new NoWhenBranchMatchedException();
    }
}
