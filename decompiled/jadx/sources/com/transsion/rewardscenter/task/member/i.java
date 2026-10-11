package com.transsion.rewardscenter.task.member;

import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cloud.config.utils.XLogUtil;
import com.transsion.rewardscenter.R$id;
import com.transsion.rewardscenterapi.MemberTaskItem;
import com.transsion.rewardscenterapi.TaskType;
import com.transsion.web.api.WebConstants;
import kotlin.jvm.internal.Intrinsics;
import wp.a;
import zj.b;
import zj.c;

/* compiled from: source */
public final class i extends BaseTaskCommonProvider {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(a aVar) {
        super(aVar);
        Intrinsics.h(aVar, XLogUtil.TAG);
    }

    public String D(MemberTaskItem memberTaskItem) {
        Intrinsics.h(memberTaskItem, WebConstants.FIELD_ITEM);
        return String.valueOf(memberTaskItem.getTitle());
    }

    public boolean F(MemberTaskItem memberTaskItem) {
        return false;
    }

    public void K(TextView textView, MemberTaskItem memberTaskItem) {
        String str;
        Intrinsics.h(textView, "button");
        Intrinsics.h(memberTaskItem, WebConstants.FIELD_ITEM);
        String jumpUrl = memberTaskItem.getJumpUrl();
        if (jumpUrl == null || jumpUrl.length() == 0) {
            str = "https://h5-aoneroom.com/spa/fissionh5/pp";
        } else {
            str = memberTaskItem.getJumpUrl();
            if (str == null) {
                str = "";
            }
        }
        b.d(b.f64392a, k(), "oneroom://com.community.oneroom?type=/web/web&url=" + str, (c) null, 4, (Object) null);
    }

    public int l() {
        return TaskType.PALM_PAY.getValue();
    }

    /* renamed from: z */
    public void b(BaseViewHolder baseViewHolder, MemberTaskItem memberTaskItem) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(memberTaskItem, WebConstants.FIELD_ITEM);
        super.b(baseViewHolder, memberTaskItem);
        memberTaskItem.setStatus(0);
        E((TextView) baseViewHolder.getView(R$id.member_item_task_button), memberTaskItem);
    }

    public void G() {
    }
}
