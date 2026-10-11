/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.history;

import com.transsion.member.bean.PointsHistoryData;
import com.transsion.member.history.PointsHistoryViewModel;
import sg.a;

public final class PointsHistoryViewModel$fetchHistory$1$b
extends a {
    final /* synthetic */ PointsHistoryViewModel d;

    PointsHistoryViewModel$fetchHistory$1$b(PointsHistoryViewModel pointsHistoryViewModel) {
        this.d = pointsHistoryViewModel;
    }

    public void a(String string2, String string3) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("error: ");
        stringBuilder.append(string2);
        stringBuilder.append(", msg:");
        stringBuilder.append(string3);
        this.d.e().q(null);
    }

    public void e(PointsHistoryData pointsHistoryData) {
        Object object;
        super.c(pointsHistoryData);
        if (pointsHistoryData != null && (object = pointsHistoryData.getList()) != null) {
            boolean bl = object.isEmpty();
            object = bl;
        } else {
            boolean bl = false;
            object = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("list is empty: ");
        stringBuilder.append(object);
        this.d.e().q(pointsHistoryData);
    }
}

