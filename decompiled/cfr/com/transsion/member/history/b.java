/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.history;

import com.transsion.member.bean.PointsHistoryData;
import com.transsion.member.history.PointsHistoryActivity;
import kotlin.jvm.functions.Function1;

public final class b
implements Function1 {
    public final /* synthetic */ PointsHistoryActivity a;

    public /* synthetic */ b(PointsHistoryActivity pointsHistoryActivity) {
        this.a = pointsHistoryActivity;
    }

    public final Object invoke(Object object) {
        PointsHistoryActivity pointsHistoryActivity = this.a;
        object = (PointsHistoryData)object;
        return PointsHistoryActivity.F0(pointsHistoryActivity, (PointsHistoryData)object);
    }
}

