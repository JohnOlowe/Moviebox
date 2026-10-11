/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.MemberViewModel;
import com.transsion.memberapi.SkuData;
import io.reactivex.rxjava3.disposables.c;
import kotlin.jvm.internal.Intrinsics;
import sg.a;

public final class MemberViewModel$l
extends a {
    final /* synthetic */ MemberViewModel d;

    MemberViewModel$l(MemberViewModel memberViewModel) {
        this.d = memberViewModel;
    }

    public void a(String string2, String string3) {
        MemberViewModel.m(this.d).q(null);
    }

    public void e(SkuData skuData) {
        super.c(skuData);
        MemberViewModel.m(this.d).q(skuData);
    }

    public void onSubscribe(c c9) {
        Intrinsics.h(c9, "d");
        super.onSubscribe(c9);
        MemberViewModel.t(this.d, c9);
    }
}

