/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.member;

import android.content.Context;
import android.widget.TextView;
import com.tencent.mmkv.MMKV;
import com.tn.lib.widget.R$string;
import com.transsion.member.c0;
import com.transsion.rewardscenter.task.member.BaseTaskCommonProvider;
import com.transsion.rewardscenterapi.MemberTaskItem;
import com.transsion.rewardscenterapi.TaskType;
import kotlin.jvm.internal.Intrinsics;
import uh.b;
import uh.b$a;
import wp.a;
import xm.k;

public final class f
extends BaseTaskCommonProvider {
    public f(a a9) {
        Intrinsics.h(a9, "config");
        super(a9);
    }

    public boolean F(MemberTaskItem object) {
        int n8;
        int n9;
        if ((object == null || (object = ((MemberTaskItem)object).getStatus()) == null || (n9 = ((Integer)object).intValue()) != (n8 = 3)) && (n9 = ((k)(object = k.a)).C()) > 0) {
            n9 = 1;
        } else {
            n9 = 0;
            object = null;
        }
        return n9 != 0;
    }

    public void G() {
        k.a.v();
        MMKV mMKV = c0.a.b();
        long l8 = System.currentTimeMillis();
        mMKV.putLong("kv_game_download_app_claim_item", l8);
    }

    public void K(TextView object, MemberTaskItem object2) {
        int n8;
        Intrinsics.h(object, "button");
        Intrinsics.h(object2, "item");
        object = c0.a.b();
        Object object3 = "kv_game_download_app_claim_item";
        long l8 = 0L;
        long l9 = ((MMKV)object).getLong((String)object3, l8);
        long l10 = System.currentTimeMillis() - l9;
        object = ((MemberTaskItem)object2).getTimeInterval();
        if (object != null) {
            n8 = (Integer)object;
        } else {
            n8 = 0;
            object = null;
        }
        l9 = n8 * 1000;
        n8 = l10 == l9 ? 0 : (l10 < l9 ? -1 : 1);
        if (n8 <= 0) {
            object = b.a;
            object2 = this.k();
            int n9 = R$string.try_again;
            object2 = ((Context)object2).getString(n9);
            ((b$a)object).e((CharSequence)object2);
            return;
        }
        object = ((MemberTaskItem)object2).getJumpUrl();
        if (object != null && (n8 = object.length()) != 0) {
            object = ((MemberTaskItem)object2).getJumpUrl();
            if (object == null) {
                object = "";
            }
        } else {
            object = "oneroom://com.community.oneroom?type=/main/tab&bottomTab=home&topTab=Game";
        }
        object3 = zj.b.a;
        Context context = this.k();
        zj.b.d((zj.b)object3, context, (String)object, null, 4, null);
    }

    public int l() {
        return TaskType.GAME_RES_APP_DOWNLOAD.getValue();
    }
}

