package com.transsion.member;

import com.transsion.memberapi.MemberCheckResult;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class r0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MemberProvider f1971a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function0 f1972b;

    public /* synthetic */ r0(MemberProvider memberProvider, Function0 function0) {
        this.f1971a = memberProvider;
        this.f1972b = function0;
    }

    public final Object invoke(Object obj) {
        return MemberProvider$checkShowAdState$1.d(this.f1971a, this.f1972b, (MemberCheckResult) obj);
    }
}
