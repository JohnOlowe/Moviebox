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
import wp.a;
import xm.k;
import zj.b;

public final class j
extends BaseTaskCommonProvider {
    public j(a a9) {
        Intrinsics.h(a9, "config");
        super(a9);
    }

    public boolean F(MemberTaskItem serializable) {
        int n8;
        int n9;
        int n10;
        Integer n11;
        boolean bl = false;
        if (serializable != null && (n11 = ((MemberTaskItem)serializable).getDurationCondition()) != null) {
            n10 = n11;
        } else {
            n10 = 0;
            n11 = null;
        }
        k k8 = k.a;
        int n12 = k8.H();
        if ((serializable == null || (serializable = ((MemberTaskItem)serializable).getStatus()) == null || (n9 = ((Integer)serializable).intValue()) != (n8 = 3)) && n12 >= n10) {
            bl = true;
        }
        return bl;
    }

    public void G() {
        k.a.w();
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
            object = "oneroom://com.community.oneroom?type=/commercial/gamecenter&fromTask=true";
        }
        object2 = b.a;
        Context context = this.k();
        b.d((b)object2, context, (String)object, null, 4, null);
    }

    public int l() {
        return TaskType.PLAY_GAME.getValue();
    }
}

