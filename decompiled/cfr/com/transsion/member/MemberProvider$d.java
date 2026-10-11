/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.a;
import com.transsion.memberapi.MemberAdTaskInfo;
import zm.c;

public final class MemberProvider$d
extends sg.a {
    final /* synthetic */ c d;

    MemberProvider$d(c c9) {
        this.d = c9;
    }

    public void a(String string2, String string3) {
        a a9 = a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("fetchMemberAdTaskInfo onFailure:");
        stringBuilder.append(string2);
        stringBuilder.append(", ");
        stringBuilder.append(string3);
        string2 = stringBuilder.toString();
        a9.b(string2);
    }

    public void e(MemberAdTaskInfo memberAdTaskInfo) {
        super.c(memberAdTaskInfo);
        Object object = a.a;
        CharSequence charSequence = new StringBuilder();
        String string2 = "fetchMemberAdTaskInfo onSuccess:";
        charSequence.append(string2);
        charSequence.append(memberAdTaskInfo);
        charSequence = charSequence.toString();
        ((a)object).b((String)charSequence);
        object = this.d;
        if (object != null) {
            charSequence = null;
            object.a(memberAdTaskInfo, false);
        }
    }
}

