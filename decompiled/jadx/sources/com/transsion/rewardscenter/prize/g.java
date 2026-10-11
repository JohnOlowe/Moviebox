package com.transsion.rewardscenter.prize;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.cloud.config.utils.XLogUtil;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.rewardscenter.R$color;
import com.transsion.rewardscenter.prize.e;
import com.transsion.rewardscenterapi.DrawChance;
import com.transsion.rewardscenterapi.DrawResult;
import com.transsion.rewardscenterapi.UserPrize;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002/0B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012J%\u0010\u0018\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R*\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010&8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u00061"}, d2 = {"Lcom/transsion/rewardscenter/prize/g;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/rewardscenter/prize/e;", "Lwp/a;", "config", "<init>", "(Lwp/a;)V", "", "Y1", "()V", "V1", "Lcom/transsion/rewardscenterapi/UserPrize;", "userPrize", "W1", "(Lcom/transsion/rewardscenterapi/UserPrize;)V", "", "drawResultId", "U1", "(Ljava/lang/String;)V", "T1", "", "data", "", "position", "N1", "(Ljava/util/List;I)I", "Lcom/transsion/rewardscenterapi/DrawResult;", "G", "Ljava/util/List;", "allRows", "Lcom/transsion/rewardscenterapi/DrawChance;", "H", "Lcom/transsion/rewardscenterapi/DrawChance;", "drawChance", "", "I", "Z", "isExpanded", "Lkotlin/Function0;", "J", "Lkotlin/jvm/functions/Function0;", "S1", "()Lkotlin/jvm/functions/Function0;", "X1", "(Lkotlin/jvm/functions/Function0;)V", "onCollapse", "K", "a", "b", "RewardsCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class g extends BaseProviderMultiAdapter<e> {
    public static final a K = new a((DefaultConstructorMarker) null);
    public static final int L = 8;
    public static final int M = 2;
    private List<DrawResult> G = CollectionsKt.l();
    private DrawChance H;
    private boolean I;
    private Function0<Unit> J;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends RecyclerView.l {

        /* renamed from: a  reason: collision with root package name */
        private final int f59850a;

        /* renamed from: b  reason: collision with root package name */
        private final int f59851b;

        /* renamed from: c  reason: collision with root package name */
        private final Paint f59852c;

        public b() {
            this(0, 0, 3, (DefaultConstructorMarker) null);
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            int i11;
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            if (recyclerView.getChildAdapterPosition(view) < yVar.b() - 1) {
                i11 = this.f59850a + this.f59851b;
            } else {
                i11 = this.f59850a;
            }
            rect.set(0, 0, 0, i11);
        }

        public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.y yVar) {
            Intrinsics.h(canvas, "c");
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            this.f59852c.setColor(androidx.core.content.b.getColor(recyclerView.getContext(), R$color.prize_list_divider));
            int childCount = recyclerView.getChildCount() - 1;
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = recyclerView.getChildAt(i11);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                int paddingLeft = recyclerView.getPaddingLeft();
                int bottom = childAt.getBottom() + ((RecyclerView.n) layoutParams).bottomMargin;
                canvas.drawRect((float) paddingLeft, (float) bottom, (float) (recyclerView.getWidth() - recyclerView.getPaddingRight()), (float) (this.f59851b + bottom), this.f59852c);
            }
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ b(int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this((i13 & 1) != 0 ? 0 : i11, (i13 & 2) != 0 ? 1 : i12);
        }

        public b(int i11, int i12) {
            this.f59850a = i11;
            this.f59851b = i12;
            this.f59852c = new Paint();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(wp.a aVar) {
        super((List) null, 1, (DefaultConstructorMarker) null);
        Intrinsics.h(aVar, XLogUtil.TAG);
        F1(new b(aVar));
        F1(new k(aVar));
        F1(new d(new f(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit R1(g gVar) {
        gVar.Y1();
        return Unit.f74408a;
    }

    private final void V1() {
        ArrayList arrayList = new ArrayList();
        DrawChance drawChance = this.H;
        if (drawChance != null) {
            arrayList.add(new e.a(drawChance));
        }
        if (this.I || this.G.size() <= 2) {
            Iterable<DrawResult> iterable = this.G;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.v(iterable, 10));
            for (DrawResult cVar : iterable) {
                arrayList2.add(new e.c(cVar));
            }
            arrayList.addAll(arrayList2);
        } else {
            Iterable<DrawResult> K0 = CollectionsKt.K0(this.G, 2);
            ArrayList arrayList3 = new ArrayList(CollectionsKt.v(K0, 10));
            for (DrawResult cVar2 : K0) {
                arrayList3.add(new e.c(cVar2));
            }
            arrayList.addAll(arrayList3);
        }
        if (this.G.size() > 2) {
            arrayList.add(new e.b(this.I));
        }
        n1(arrayList);
    }

    private final void Y1() {
        Function0<Unit> function0;
        this.I = !this.I;
        V1();
        if (!this.I && (function0 = this.J) != null) {
            function0.invoke();
        }
    }

    /* access modifiers changed from: protected */
    public int N1(List<? extends e> list, int i11) {
        Intrinsics.h(list, "data");
        e eVar = (e) list.get(i11);
        if (eVar instanceof e.a) {
            return PrizeItemType.DRAW_CHANCE.getValue();
        }
        if (eVar instanceof e.c) {
            return PrizeItemType.ROW.getValue();
        }
        if (eVar instanceof e.b) {
            return PrizeItemType.FOOTER.getValue();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final Function0<Unit> S1() {
        return this.J;
    }

    public final void T1(String str) {
        String str2 = str;
        Intrinsics.h(str2, "drawResultId");
        Iterable<DrawResult> iterable = this.G;
        ArrayList arrayList = new ArrayList(CollectionsKt.v(iterable, 10));
        for (DrawResult drawResult : iterable) {
            if (Intrinsics.c(drawResult.getDrawResultId(), str2)) {
                drawResult = DrawResult.copy$default(drawResult, (String) null, (String) null, "CLAIM_STATUS_CLAIMED", (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 507, (Object) null);
            }
            arrayList.add(drawResult);
        }
        this.G = arrayList;
        V1();
    }

    public final void U1(String str) {
        String str2 = str;
        Intrinsics.h(str2, "drawResultId");
        Iterable<DrawResult> iterable = this.G;
        ArrayList arrayList = new ArrayList(CollectionsKt.v(iterable, 10));
        for (DrawResult drawResult : iterable) {
            if (Intrinsics.c(drawResult.getDrawResultId(), str2)) {
                drawResult = DrawResult.copy$default(drawResult, (String) null, (String) null, "CLAIM_STATUS_TOP_UP", (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 507, (Object) null);
            }
            arrayList.add(drawResult);
        }
        this.G = arrayList;
        V1();
    }

    public final void W1(UserPrize userPrize) {
        DrawChance drawChance;
        List<DrawResult> list;
        if (userPrize != null) {
            drawChance = userPrize.getDrawChance();
        } else {
            drawChance = null;
        }
        this.H = drawChance;
        if (userPrize == null || (list = userPrize.getPrizeItems()) == null) {
            list = CollectionsKt.l();
        }
        this.G = list;
        this.I = false;
        V1();
    }

    public final void X1(Function0<Unit> function0) {
        this.J = function0;
    }
}
