/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.member.R$id;
import com.transsion.member.R$layout;
import com.transsion.member.bean.PointsHistoryItem;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import r6.i;

public final class f
extends BaseQuickAdapter
implements i {
    public static final int F = 8;

    public f() {
        this(0, 1, null);
    }

    public f(int n8) {
        super(n8, null, 2, null);
    }

    public /* synthetic */ f(int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 1) != 0) {
            n8 = R$layout.item_points_history_layout;
        }
        this(n8);
    }

    protected void B1(BaseViewHolder baseViewHolder, PointsHistoryItem object) {
        Intrinsics.h(baseViewHolder, "holder");
        Object object2 = "item";
        Intrinsics.h(object, (String)object2);
        int n8 = R$id.tvTime;
        Object object3 = ((PointsHistoryItem)object).getCreateTime();
        long l8 = object3 != null && (object3 = StringsKt.x((String)object3)) != null ? (Long)object3 : 0L;
        object3 = TimeUtilKt.e(l8);
        baseViewHolder.setText(n8, (CharSequence)object3);
        n8 = R$id.tvDes;
        object3 = ((PointsHistoryItem)object).getRemarks();
        baseViewHolder.setText(n8, (CharSequence)object3);
        object2 = ((PointsHistoryItem)object).getCoin();
        if (object2 != null && (object2 = StringsKt.v((String)object2)) != null) {
            n8 = (Integer)object2;
        } else {
            n8 = 0;
            object2 = null;
        }
        int n9 = R$id.tvCoin;
        object = ((PointsHistoryItem)object).getCoin();
        if (n8 > 0) {
            object2 = new StringBuilder();
            String string2 = "+";
            ((StringBuilder)object2).append(string2);
            ((StringBuilder)object2).append((String)object);
            object = ((StringBuilder)object2).toString();
        }
        baseViewHolder.setText(n9, (CharSequence)object);
    }
}

