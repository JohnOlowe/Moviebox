/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import androidx.lifecycle.b0;
import com.transsion.member.MemberViewModel;
import com.transsion.member.a;
import com.transsion.memberapi.MemberTaskSubmitCheckInRes;
import kotlin.Pair;

public final class MemberViewModel$q
extends sg.a {
    final /* synthetic */ MemberViewModel d;
    final /* synthetic */ int e;

    MemberViewModel$q(MemberViewModel memberViewModel, int n8) {
        this.d = memberViewModel;
        this.e = n8;
    }

    public void a(String object, String object2) {
        Object object3 = a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("taskCheckInSubmit failed ");
        stringBuilder.append((String)object);
        stringBuilder.append(", ");
        stringBuilder.append((String)object2);
        object = stringBuilder.toString();
        ((a)object3).b((String)object);
        object = MemberViewModel.n(this.d);
        object3 = this.e;
        object2 = new Pair(object3, null);
        ((b0)object).q(object2);
    }

    public void e(MemberTaskSubmitCheckInRes memberTaskSubmitCheckInRes) {
        super.c(memberTaskSubmitCheckInRes);
        b0 b02 = MemberViewModel.n(this.d);
        Integer n8 = this.e;
        Pair pair = new Pair(n8, memberTaskSubmitCheckInRes);
        b02.q(pair);
    }
}

