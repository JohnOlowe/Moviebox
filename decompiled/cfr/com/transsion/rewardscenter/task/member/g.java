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
import xm.k;
import zj.b;

public final class g
extends BaseTaskCommonProvider {
    public g(a a9) {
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
        long l8 = (long)n8 / (long)60;
        long l9 = RangesKt.j(k.a.D(), l8);
        object = ((MemberTaskItem)object).getTitle();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" (");
        stringBuilder.append(l9);
        stringBuilder.append("/");
        stringBuilder.append(l8);
        stringBuilder.append(" mins)");
        return stringBuilder.toString();
    }

    public boolean F(MemberTaskItem serializable) {
        int n8;
        long l8;
        int n9;
        Integer n10;
        boolean bl = false;
        if (serializable != null && (n10 = ((MemberTaskItem)serializable).getDurationCondition()) != null) {
            n9 = n10;
        } else {
            n9 = 0;
            n10 = null;
        }
        long l9 = (long)n9 / (long)60;
        k k8 = k.a;
        long l10 = k8.D();
        if ((serializable == null || (serializable = ((MemberTaskItem)serializable).getStatus()) == null || (l8 = (long)((Integer)serializable).intValue()) != (n8 = 3)) && (l8 = l10 == l9 ? 0 : (l10 < l9 ? -1 : 1)) >= 0) {
            bl = true;
        }
        return bl;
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
            object = "oneroom://com.community.oneroom?type=/main/tab&bottomTab=home&topTab=Game";
        }
        object2 = b.a;
        Context context = this.k();
        b.d((b)object2, context, (String)object, null, 4, null);
    }

    public int l() {
        return TaskType.GAME_RES_BROWSE.getValue();
    }
}

