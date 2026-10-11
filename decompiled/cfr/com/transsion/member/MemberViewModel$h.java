/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.MemberViewModel;
import com.transsion.memberapi.MemberPriceData;
import io.reactivex.rxjava3.disposables.c;
import kotlin.jvm.internal.Intrinsics;
import sg.a;

public final class MemberViewModel$h
extends a {
    final /* synthetic */ MemberViewModel d;

    MemberViewModel$h(MemberViewModel memberViewModel) {
        this.d = memberViewModel;
    }

    public void a(String string2, String string3) {
        MemberViewModel.i(this.d).q(null);
    }

    public void e(MemberPriceData memberPriceData) {
        super.c(memberPriceData);
        MemberViewModel.i(this.d).q(memberPriceData);
    }

    public void onSubscribe(c c9) {
        Intrinsics.h(c9, "d");
        super.onSubscribe(c9);
        MemberViewModel.s(this.d, c9);
    }
}

