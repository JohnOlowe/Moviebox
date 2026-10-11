package com.transsion.member.dialog;

import com.transsion.memberapi.MemberCheckResult;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class a implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CheckMemberRightsLoadingDialog f55437a;

    public /* synthetic */ a(CheckMemberRightsLoadingDialog checkMemberRightsLoadingDialog) {
        this.f55437a = checkMemberRightsLoadingDialog;
    }

    public final Object invoke(Object obj) {
        return CheckMemberRightsLoadingDialog$checkMember$1.d(this.f55437a, (MemberCheckResult) obj);
    }
}
