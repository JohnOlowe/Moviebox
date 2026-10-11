/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback.sender;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.work.WorkInfo;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.setting.labelsfeedback.sender.FBSender;
import com.transsion.usercenter.setting.labelsfeedback.sender.FBSender$a$a;
import uh.b;
import uh.b$a;

public final class FBSender$a
implements c0 {
    final /* synthetic */ LiveData a;
    final /* synthetic */ FBSender b;
    final /* synthetic */ String c;

    FBSender$a(LiveData liveData, FBSender fBSender, String string2) {
        this.a = liveData;
        this.b = fBSender;
        this.c = string2;
    }

    public void a(WorkInfo object) {
        int n8;
        int n9 = 0;
        String string2 = null;
        if (object != null) {
            object = ((WorkInfo)object).a();
        } else {
            n8 = 0;
            object = null;
        }
        if (object == null) {
            n8 = -1;
        } else {
            int[] nArray = FBSender$a$a.a;
            n8 = ((Enum)object).ordinal();
            n8 = nArray[n8];
        }
        int n10 = 1;
        if (n8 != n10) {
            n9 = 2;
            if (n8 == n9 || n8 == (n9 = 3)) {
                object = uh.b.a;
                n9 = R$string.feedback_tips_failed;
                ((b$a)object).d(n9);
                this.a.o(this);
                object = this.b;
                string2 = this.c;
                FBSender.d((FBSender)object, string2);
            }
        } else {
            object = uh.b.a;
            n10 = R$string.feedback_tips_suceess;
            ((b$a)object).d(n10);
            this.a.o(this);
            object = this.b;
            FBSender.d((FBSender)object, null);
        }
    }
}

