package com.transsion.rewardscenter.task.member;

import android.widget.TextView;
import com.cloud.config.utils.XLogUtil;
import com.tn.lib.widget.R$string;
import com.transsion.member.c0;
import com.transsion.rewardscenterapi.MemberTaskItem;
import com.transsion.rewardscenterapi.TaskType;
import com.transsion.web.api.WebConstants;
import kotlin.jvm.internal.Intrinsics;
import uh.b;
import wp.a;
import xm.k;
import zj.c;

/* compiled from: source */
public final class f extends BaseTaskCommonProvider {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(a aVar) {
        super(aVar);
        Intrinsics.h(aVar, XLogUtil.TAG);
    }

    public boolean F(MemberTaskItem memberTaskItem) {
        Integer status;
        if ((memberTaskItem == null || (status = memberTaskItem.getStatus()) == null || status.intValue() != 3) && k.f64320a.C() > 0) {
            return true;
        }
        return false;
    }

    public void G() {
        k.f64320a.v();
        c0.f1968a.b().putLong("kv_game_download_app_claim_item", System.currentTimeMillis());
    }

    public void K(TextView textView, MemberTaskItem memberTaskItem) {
        int i11;
        String str;
        Intrinsics.h(textView, "button");
        Intrinsics.h(memberTaskItem, WebConstants.FIELD_ITEM);
        long currentTimeMillis = System.currentTimeMillis() - c0.f1968a.b().getLong("kv_game_download_app_claim_item", 0);
        Integer timeInterval = memberTaskItem.getTimeInterval();
        if (timeInterval != null) {
            i11 = timeInterval.intValue();
        } else {
            i11 = 0;
        }
        if (currentTimeMillis <= ((long) (i11 * 1000))) {
            b.f35468a.e(k().getString(R$string.try_again));
            return;
        }
        String jumpUrl = memberTaskItem.getJumpUrl();
        if (jumpUrl == null || jumpUrl.length() == 0) {
            str = "oneroom://com.community.oneroom?type=/main/tab&bottomTab=home&topTab=Game";
        } else {
            str = memberTaskItem.getJumpUrl();
            if (str == null) {
                str = "";
            }
        }
        zj.b.d(zj.b.f64392a, k(), str, (c) null, 4, (Object) null);
    }

    public int l() {
        return TaskType.GAME_RES_APP_DOWNLOAD.getValue();
    }
}
