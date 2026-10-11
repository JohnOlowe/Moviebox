/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.premium;

import com.transsion.memberapi.MemberDetail;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PremiumContentController$a {
    private final Function1 a;
    private final Function0 b;
    private final Function0 c;

    public PremiumContentController$a() {
        this(null, null, null, 7, null);
    }

    public PremiumContentController$a(Function1 function1, Function0 function0, Function0 function02) {
        Intrinsics.h(function1, "onMemberDetailChanged");
        Intrinsics.h(function0, "onMemberDetailLoadFailed");
        Intrinsics.h(function02, "onDismissLoading");
        this.a = function1;
        this.b = function0;
        this.c = function02;
    }

    public /* synthetic */ PremiumContentController$a(Function1 function1, Function0 function0, Function0 function02, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
        }
        if ((n9 = n8 & 2) != 0) {
        }
        if ((n8 &= 4) != 0) {
            super();
        }
        this(function1, function0, function02);
    }

    public static /* synthetic */ Unit a(MemberDetail memberDetail) {
        return PremiumContentController$a.d(memberDetail);
    }

    public static /* synthetic */ Unit b() {
        return PremiumContentController$a.f();
    }

    public static /* synthetic */ Unit c() {
        return PremiumContentController$a.e();
    }

    private static final Unit d(MemberDetail memberDetail) {
        Intrinsics.h(memberDetail, "it");
        return Unit.a;
    }

    private static final Unit e() {
        return Unit.a;
    }

    private static final Unit f() {
        return Unit.a;
    }

    public final Function0 g() {
        return this.c;
    }

    public final Function1 h() {
        return this.a;
    }

    public final Function0 i() {
        return this.b;
    }
}

