/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.fission;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.fission.FissionInvitationCodeActivity;
import kotlin.jvm.functions.Function1;

public final class d
implements Function1 {
    public final /* synthetic */ FissionInvitationCodeActivity a;

    public /* synthetic */ d(FissionInvitationCodeActivity fissionInvitationCodeActivity) {
        this.a = fissionInvitationCodeActivity;
    }

    public final Object invoke(Object object) {
        FissionInvitationCodeActivity fissionInvitationCodeActivity = this.a;
        object = (BaseDto)object;
        return FissionInvitationCodeActivity.g0(fissionInvitationCodeActivity, (BaseDto)object);
    }
}

