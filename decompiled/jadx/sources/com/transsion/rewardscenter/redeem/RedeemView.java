package com.transsion.rewardscenter.redeem;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.cloud.config.utils.XLogUtil;
import com.transsion.rewardscenter.redeem.d;
import com.transsion.rewardscenter.redeem.e;
import com.transsion.rewardscenterapi.LotteryPrize;
import com.transsion.rewardscenterapi.Redeem;
import com.transsion.rewardscenterapi.SkuPoint;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import wp.a;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\fR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/transsion/rewardscenter/redeem/RedeemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "h", "()V", "Lwp/a;", "config", "setCtxConfig", "(Lwp/a;)V", "Lcom/transsion/rewardscenterapi/Redeem;", "data", "setRedeemData", "(Lcom/transsion/rewardscenterapi/Redeem;)V", "destroy", "Lcom/transsion/rewardscenter/redeem/d;", "a", "Lcom/transsion/rewardscenter/redeem/d;", "redeemAdapter", "Landroidx/recyclerview/widget/RecyclerView;", "b", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "RewardsCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class RedeemView extends ConstraintLayout {
    public static final int $stable = 8;

    /* renamed from: a  reason: collision with root package name */
    private d f59862a;

    /* renamed from: b  reason: collision with root package name */
    private RecyclerView f59863b;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RedeemView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final void h() {
        this.f59863b = new RecyclerView(getContext());
        ConstraintLayout.b bVar = new ConstraintLayout.b(-1, -1);
        int a11 = a0.a(8.0f);
        setPadding(a11, 0, a11, 0);
        RecyclerView recyclerView = this.f59863b;
        if (recyclerView == null) {
            Intrinsics.z("recycler");
            recyclerView = null;
        }
        addView(recyclerView, bVar);
        RecyclerView recyclerView2 = this.f59863b;
        if (recyclerView2 == null) {
            Intrinsics.z("recycler");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext(), 1, false));
        recyclerView2.addItemDecoration(new d.a(0, 0, 3, (DefaultConstructorMarker) null));
    }

    public final void setCtxConfig(a aVar) {
        Intrinsics.h(aVar, XLogUtil.TAG);
        this.f59862a = new d(aVar);
        RecyclerView recyclerView = this.f59863b;
        if (recyclerView == null) {
            Intrinsics.z("recycler");
            recyclerView = null;
        }
        recyclerView.setAdapter(this.f59862a);
    }

    public final void setRedeemData(Redeem redeem) {
        SkuPoint skuPoint;
        Intrinsics.h(redeem, "data");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new e.c("Redeem Rewards"));
        List<SkuPoint> skuPointList = redeem.getSkuPointList();
        if (skuPointList != null) {
            for (SkuPoint bVar : skuPointList) {
                arrayList.add(new e.b(bVar, redeem.getHasPaid()));
            }
        }
        LotteryPrize lotteryPrize = redeem.getLotteryPrize();
        if (lotteryPrize != null) {
            boolean hasPaid = redeem.getHasPaid();
            List<SkuPoint> skuPointList2 = redeem.getSkuPointList();
            if (skuPointList2 != null) {
                skuPoint = (SkuPoint) CollectionsKt.k0(skuPointList2);
            } else {
                skuPoint = null;
            }
            arrayList.add(new e.a(lotteryPrize, hasPaid, skuPoint));
        }
        d dVar = this.f59862a;
        if (dVar != null) {
            dVar.n1(arrayList);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RedeemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RedeemView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RedeemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        h();
    }

    public final void destroy() {
    }
}
