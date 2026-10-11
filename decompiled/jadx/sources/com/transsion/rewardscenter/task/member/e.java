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
public final class e extends BaseTaskCommonProvider {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(a aVar) {
        super(aVar);
        Intrinsics.h(aVar, XLogUtil.TAG);
    }

    public String D(MemberTaskItem memberTaskItem) {
        int i11;
        Intrinsics.h(memberTaskItem, WebConstants.FIELD_ITEM);
        Integer timesCondition = memberTaskItem.getTimesCondition();
        if (timesCondition != null) {
            i11 = timesCondition.intValue();
        } else {
            i11 = 0;
        }
        int i12 = RangesKt.i(k.f64320a.G(), i11);
        String title = memberTaskItem.getTitle();
        return title + " (" + i12 + "/" + i11 + ")";
    }

    public boolean F(MemberTaskItem memberTaskItem) {
        int i11;
        Integer timesCondition;
        if (memberTaskItem == null || (timesCondition = memberTaskItem.getTimesCondition()) == null) {
            i11 = 0;
        } else {
            i11 = timesCondition.intValue();
        }
        if (k.f64320a.G() >= i11) {
            return true;
        }
        return false;
    }

    public void G() {
        k.f64320a.u();
    }

    public void K(TextView textView, MemberTaskItem memberTaskItem) {
        String str;
        Intrinsics.h(textView, "button");
        Intrinsics.h(memberTaskItem, WebConstants.FIELD_ITEM);
        String jumpUrl = memberTaskItem.getJumpUrl();
        if (jumpUrl == null || jumpUrl.length() == 0) {
            str = "oneroom://com.community.oneroom?type=/main/tab&tabIndex=0";
        } else {
            str = memberTaskItem.getJumpUrl();
            if (str == null) {
                str = "";
            }
        }
        b.d(b.f64392a, k(), str, (c) null, 4, (Object) null);
    }

    public int l() {
        return TaskType.DOWNLOAD_MOVIE.getValue();
    }
}
