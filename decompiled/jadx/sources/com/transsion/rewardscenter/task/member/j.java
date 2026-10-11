package com.transsion.rewardscenter.task.member;

import android.widget.TextView;
import com.cloud.config.utils.XLogUtil;
import com.transsion.rewardscenterapi.MemberTaskItem;
import com.transsion.rewardscenterapi.TaskType;
import com.transsion.web.api.WebConstants;
import kotlin.jvm.internal.Intrinsics;
import wp.a;
import xm.k;
import zj.b;
import zj.c;

/* compiled from: source */
public final class j extends BaseTaskCommonProvider {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j(a aVar) {
        super(aVar);
        Intrinsics.h(aVar, XLogUtil.TAG);
    }

    public boolean F(MemberTaskItem memberTaskItem) {
        int i11;
        Integer status;
        Integer durationCondition;
        if (memberTaskItem == null || (durationCondition = memberTaskItem.getDurationCondition()) == null) {
            i11 = 0;
        } else {
            i11 = durationCondition.intValue();
        }
        int H = k.f64320a.H();
        if ((memberTaskItem == null || (status = memberTaskItem.getStatus()) == null || status.intValue() != 3) && H >= i11) {
            return true;
        }
        return false;
    }

    public void G() {
        k.f64320a.w();
    }

    public void K(TextView textView, MemberTaskItem memberTaskItem) {
        String str;
        Intrinsics.h(textView, "button");
        Intrinsics.h(memberTaskItem, WebConstants.FIELD_ITEM);
        String jumpUrl = memberTaskItem.getJumpUrl();
        if (jumpUrl == null || jumpUrl.length() == 0) {
            str = "oneroom://com.community.oneroom?type=/commercial/gamecenter&fromTask=true";
        } else {
            str = memberTaskItem.getJumpUrl();
            if (str == null) {
                str = "";
            }
        }
        b.d(b.f64392a, k(), str, (c) null, 4, (Object) null);
    }

    public int l() {
        return TaskType.PLAY_GAME.getValue();
    }
}
