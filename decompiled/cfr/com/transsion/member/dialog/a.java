/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import com.transsion.member.dialog.CheckMemberRightsLoadingDialog;
import com.transsion.member.dialog.CheckMemberRightsLoadingDialog$checkMember$1;
import com.transsion.memberapi.MemberCheckResult;
import kotlin.jvm.functions.Function1;

public final class a
implements Function1 {
    public final /* synthetic */ CheckMemberRightsLoadingDialog a;

    public /* synthetic */ a(CheckMemberRightsLoadingDialog checkMemberRightsLoadingDialog) {
        this.a = checkMemberRightsLoadingDialog;
    }

    public final Object invoke(Object object) {
        CheckMemberRightsLoadingDialog checkMemberRightsLoadingDialog = this.a;
        object = (MemberCheckResult)object;
        return CheckMemberRightsLoadingDialog$checkMember$1.a(checkMemberRightsLoadingDialog, (MemberCheckResult)object);
    }
}

