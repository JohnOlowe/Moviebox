/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.history;

import com.transsion.member.bean.PointsHistoryData;
import com.transsion.member.history.PointsHistoryFragment;
import kotlin.jvm.functions.Function1;

public final class d
implements Function1 {
    public final /* synthetic */ PointsHistoryFragment a;

    public /* synthetic */ d(PointsHistoryFragment pointsHistoryFragment) {
        this.a = pointsHistoryFragment;
    }

    public final Object invoke(Object object) {
        PointsHistoryFragment pointsHistoryFragment = this.a;
        object = (PointsHistoryData)object;
        return PointsHistoryFragment.O0(pointsHistoryFragment, (PointsHistoryData)object);
    }
}

