/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.member;

import android.content.Context;
import android.widget.TextView;
import com.transsion.rewardscenter.task.member.BaseTaskCommonProvider;
import com.transsion.rewardscenterapi.MemberTaskItem;
import com.transsion.rewardscenterapi.TaskType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import wp.a;
import zj.b;

public final class k
extends BaseTaskCommonProvider {
    public k(a a9) {
        Intrinsics.h(a9, "config");
        super(a9);
    }

    public String D(MemberTaskItem object) {
        int n8;
        Intrinsics.h(object, "item");
        Integer n9 = ((MemberTaskItem)object).getDurationCondition();
        if (n9 != null) {
            n8 = n9;
        } else {
            n8 = 0;
            n9 = null;
        }
        int n10 = RangesKt.i(xm.k.a.I(), n8 /= 60);
        object = ((MemberTaskItem)object).getTitle();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" (");
        stringBuilder.append(n10);
        stringBuilder.append("/");
        stringBuilder.append(n8);
        stringBuilder.append("mins)");
        return stringBuilder.toString();
    }

    public boolean F(MemberTaskItem serializable) {
        int n8;
        int n9;
        int n10;
        Integer n11;
        if (serializable != null && (n11 = ((MemberTaskItem)serializable).getDurationCondition()) != null) {
            n10 = n11;
        } else {
            n10 = 0;
            n11 = null;
        }
        xm.k k8 = xm.k.a;
        int n12 = k8.I();
        return (serializable == null || (serializable = ((MemberTaskItem)serializable).getStatus()) == null || (n9 = ((Integer)serializable).intValue()) != (n8 = 3)) && n12 >= (n10 /= 60);
    }

    public void K(TextView object, MemberTaskItem memberTaskItem) {
        int n8;
        Object object2 = "button";
        Intrinsics.h(object, (String)object2);
        Intrinsics.h(memberTaskItem, "item");
        object = memberTaskItem.getJumpUrl();
        if (object != null && (n8 = object.length()) != 0) {
            object = memberTaskItem.getJumpUrl();
            if (object == null) {
                object = "";
            }
        } else {
            object = "oneroom://com.community.oneroom?type=/main/tab&tabIndex=0";
        }
        object2 = b.a;
        Context context = this.k();
        b.d((b)object2, context, (String)object, null, 4, null);
    }

    public int l() {
        return TaskType.WATCH.getValue();
    }
}

