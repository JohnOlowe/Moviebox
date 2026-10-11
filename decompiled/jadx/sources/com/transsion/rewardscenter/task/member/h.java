package com.transsion.rewardscenter.task.member;

import android.widget.TextView;
import com.cloud.config.utils.XLogUtil;
import com.transsion.rewardscenterapi.MemberTaskItem;
import com.transsion.rewardscenterapi.TaskType;
import com.transsion.web.api.WebConstants;
import kotlin.jvm.internal.Intrinsics;
import wp.a;

/* compiled from: source */
public final class h extends BaseTaskCommonProvider {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(a aVar) {
        super(aVar);
        Intrinsics.h(aVar, XLogUtil.TAG);
    }

    public void E(TextView textView, MemberTaskItem memberTaskItem) {
        Intrinsics.h(textView, "button");
        Intrinsics.h(memberTaskItem, WebConstants.FIELD_ITEM);
        super.E(textView, memberTaskItem);
        textView.setAlpha(0.5f);
    }

    public void K(TextView textView, MemberTaskItem memberTaskItem) {
        Intrinsics.h(textView, "button");
        Intrinsics.h(memberTaskItem, WebConstants.FIELD_ITEM);
    }

    public int l() {
        return TaskType.OPEN_APP.getValue();
    }
}
