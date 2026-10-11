package com.transsion.member.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.member.R$id;
import com.transsion.member.R$layout;
import com.transsion.member.bean.PointsHistoryItem;
import com.transsion.web.api.WebConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0011\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/transsion/member/adapter/f;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/member/bean/PointsHistoryItem;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "", "layoutResId", "<init>", "(I)V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/member/bean/PointsHistoryItem;)V", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class f extends BaseQuickAdapter implements i {
    public static final int F = 8;

    public f() {
        this(0, 1, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, PointsHistoryItem pointsHistoryItem) {
        long j11;
        int i11;
        Integer v11;
        Long x10;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(pointsHistoryItem, WebConstants.FIELD_ITEM);
        int i12 = R$id.tvTime;
        String createTime = pointsHistoryItem.getCreateTime();
        if (createTime == null || (x10 = StringsKt.x(createTime)) == null) {
            j11 = 0;
        } else {
            j11 = x10.longValue();
        }
        baseViewHolder.setText(i12, (CharSequence) TimeUtilKt.e(j11));
        baseViewHolder.setText(R$id.tvDes, (CharSequence) pointsHistoryItem.getRemarks());
        String coin = pointsHistoryItem.getCoin();
        if (coin == null || (v11 = StringsKt.v(coin)) == null) {
            i11 = 0;
        } else {
            i11 = v11.intValue();
        }
        int i13 = R$id.tvCoin;
        String coin2 = pointsHistoryItem.getCoin();
        if (i11 > 0) {
            coin2 = "+" + coin2;
        }
        baseViewHolder.setText(i13, (CharSequence) coin2);
    }

    public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? R$layout.item_points_history_layout : i11);
    }

    public f(int i11) {
        super(i11, (List) null, 2, (DefaultConstructorMarker) null);
    }
}
