package com.transsion.rewardscenter.task.member;

import android.widget.TextView;
import com.cloud.config.utils.XLogUtil;
import com.transsion.rewardscenterapi.MemberTaskItem;
import com.transsion.rewardscenterapi.TaskType;
import com.transsion.web.api.WebConstants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import wp.a;
import xm.k;
import zj.b;
import zj.c;

/* compiled from: source */
public final class g extends BaseTaskCommonProvider {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(a aVar) {
        super(aVar);
        Intrinsics.h(aVar, XLogUtil.TAG);
    }

    public String D(MemberTaskItem memberTaskItem) {
        int i11;
        Intrinsics.h(memberTaskItem, WebConstants.FIELD_ITEM);
        Integer durationCondition = memberTaskItem.getDurationCondition();
        if (durationCondition != null) {
            i11 = durationCondition.intValue();
        } else {
            i11 = 0;
        }
        long j11 = ((long) i11) / 60;
        long j12 = RangesKt.j(k.f64320a.D(), j11);
        String title = memberTaskItem.getTitle();
        return title + " (" + j12 + "/" + j11 + " mins)";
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
        long j11 = ((long) i11) / 60;
        long D = k.f64320a.D();
        if ((memberTaskItem == null || (status = memberTaskItem.getStatus()) == null || status.intValue() != 3) && D >= j11) {
            return true;
        }
        return false;
    }

    public void K(TextView textView, MemberTaskItem memberTaskItem) {
        String str;
        Intrinsics.h(textView, "button");
        Intrinsics.h(memberTaskItem, WebConstants.FIELD_ITEM);
        String jumpUrl = memberTaskItem.getJumpUrl();
        if (jumpUrl == null || jumpUrl.length() == 0) {
            str = "oneroom://com.community.oneroom?type=/main/tab&bottomTab=home&topTab=Game";
        } else {
            str = memberTaskItem.getJumpUrl();
            if (str == null) {
                str = "";
            }
        }
        b.d(b.f64392a, k(), str, (c) null, 4, (Object) null);
    }

    public int l() {
        return TaskType.GAME_RES_BROWSE.getValue();
    }
}
