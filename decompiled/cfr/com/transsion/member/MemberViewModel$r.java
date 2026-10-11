/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import androidx.lifecycle.b0;
import com.transsion.member.MemberViewModel;
import com.transsion.member.a;
import com.transsion.memberapi.MemberTaskRewardInfo;
import zm.d;

public final class MemberViewModel$r
extends sg.a {
    final /* synthetic */ MemberViewModel d;
    final /* synthetic */ int e;
    final /* synthetic */ String f;
    final /* synthetic */ int g;
    final /* synthetic */ int h;

    MemberViewModel$r(MemberViewModel memberViewModel, int n8, String string2, int n9, int n10) {
        this.d = memberViewModel;
        this.e = n8;
        this.f = string2;
        this.g = n9;
        this.h = n10;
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
        object = MemberViewModel.o(this.d);
        int n8 = -this.e;
        String string2 = this.f;
        int n9 = this.g;
        int n10 = this.h;
        object3 = object2;
        object2 = new d(n8, string2, n9, n10, null);
        ((b0)object).q(object2);
    }

    public void e(MemberTaskRewardInfo memberTaskRewardInfo) {
        super.c(memberTaskRewardInfo);
        b0 b02 = MemberViewModel.o(this.d);
        int n8 = this.e;
        String string2 = this.f;
        int n9 = this.g;
        int n10 = this.h;
        d d9 = new d(n8, string2, n9, n10, memberTaskRewardInfo);
        b02.q(d9);
    }
}

