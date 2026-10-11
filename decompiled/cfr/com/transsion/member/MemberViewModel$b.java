/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.MemberViewModel;
import com.transsion.member.a;
import com.transsion.memberapi.AllMemberRightsData;

public final class MemberViewModel$b
extends sg.a {
    final /* synthetic */ MemberViewModel d;

    MemberViewModel$b(MemberViewModel memberViewModel) {
        this.d = memberViewModel;
    }

    public void a(String string2, String string3) {
        a a9 = a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("requestInviteUserMore failed ");
        stringBuilder.append(string2);
        stringBuilder.append(", ");
        stringBuilder.append(string3);
        string2 = stringBuilder.toString();
        a9.b(string2);
        MemberViewModel.f(this.d).q(null);
    }

    public void e(AllMemberRightsData allMemberRightsData) {
        super.c(allMemberRightsData);
        a a9 = a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("requestInviteUserMore onSuccess:");
        charSequence.append(allMemberRightsData);
        charSequence = charSequence.toString();
        a9.b((String)charSequence);
        MemberViewModel.f(this.d).q(allMemberRightsData);
    }
}

