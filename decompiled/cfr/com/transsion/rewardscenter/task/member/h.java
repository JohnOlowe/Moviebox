/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.member;

import android.widget.TextView;
import com.transsion.rewardscenter.task.member.BaseTaskCommonProvider;
import com.transsion.rewardscenterapi.MemberTaskItem;
import com.transsion.rewardscenterapi.TaskType;
import kotlin.jvm.internal.Intrinsics;
import wp.a;

public final class h
extends BaseTaskCommonProvider {
    public h(a a9) {
        Intrinsics.h(a9, "config");
        super(a9);
    }

    public void E(TextView textView, MemberTaskItem memberTaskItem) {
        Intrinsics.h(textView, "button");
        Intrinsics.h(memberTaskItem, "item");
        super.E(textView, memberTaskItem);
        textView.setAlpha(0.5f);
    }

    public void K(TextView textView, MemberTaskItem memberTaskItem) {
        Intrinsics.h(textView, "button");
        Intrinsics.h(memberTaskItem, "item");
    }

    public int l() {
        return TaskType.OPEN_APP.getValue();
    }
}

