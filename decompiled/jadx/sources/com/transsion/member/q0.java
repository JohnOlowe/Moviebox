package com.transsion.member;

import com.transsion.memberapi.TaskRewards;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class q0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MemberProvider f55629a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function0 f55630b;

    public /* synthetic */ q0(MemberProvider memberProvider, Function0 function0) {
        this.f55629a = memberProvider;
        this.f55630b = function0;
    }

    public final Object invoke(Object obj) {
        return MemberProvider.U(this.f55629a, this.f55630b, (TaskRewards) obj);
    }
}
