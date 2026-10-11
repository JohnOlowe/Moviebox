/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.member;

import android.content.Context;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.rewardscenter.R$id;
import com.transsion.rewardscenter.task.member.BaseTaskCommonProvider;
import com.transsion.rewardscenterapi.MemberTaskItem;
import com.transsion.rewardscenterapi.TaskType;
import kotlin.jvm.internal.Intrinsics;
import wp.a;
import zj.b;

public final class i
extends BaseTaskCommonProvider {
    public i(a a9) {
        Intrinsics.h(a9, "config");
        super(a9);
    }

    public String D(MemberTaskItem memberTaskItem) {
        Intrinsics.h(memberTaskItem, "item");
        return String.valueOf(memberTaskItem.getTitle());
    }

    public boolean F(MemberTaskItem memberTaskItem) {
        return false;
    }

    public void G() {
    }

    public void K(TextView object, MemberTaskItem serializable) {
        int n8;
        String string2 = "button";
        Intrinsics.h(object, string2);
        Intrinsics.h(serializable, "item");
        object = ((MemberTaskItem)serializable).getJumpUrl();
        if (object != null && (n8 = object.length()) != 0) {
            object = ((MemberTaskItem)serializable).getJumpUrl();
            if (object == null) {
                object = "";
            }
        } else {
            object = "https://h5-aoneroom.com/spa/fissionh5/pp";
        }
        serializable = new StringBuilder();
        ((StringBuilder)serializable).append("oneroom://com.community.oneroom?type=/web/web&url=");
        ((StringBuilder)serializable).append((String)object);
        String string3 = ((StringBuilder)serializable).toString();
        b b9 = b.a;
        Context context = this.k();
        b.d(b9, context, string3, null, 4, null);
    }

    public int l() {
        return TaskType.PALM_PAY.getValue();
    }

    public void z(BaseViewHolder object, MemberTaskItem memberTaskItem) {
        Intrinsics.h(object, "helper");
        Intrinsics.h(memberTaskItem, "item");
        super.z((BaseViewHolder)object, memberTaskItem);
        int n8 = R$id.member_item_task_button;
        object = (TextView)((BaseViewHolder)object).getView(n8);
        Integer n9 = 0;
        memberTaskItem.setStatus(n9);
        this.E((TextView)object, memberTaskItem);
    }
}

