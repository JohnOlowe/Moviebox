/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.MemberProvider;
import com.transsion.member.a;
import com.transsion.memberapi.MemberTaskInfo;
import xm.k;
import zm.c;

public final class MemberProvider$h
extends sg.a {
    final /* synthetic */ MemberProvider d;
    final /* synthetic */ c e;

    MemberProvider$h(MemberProvider memberProvider, c c9) {
        this.d = memberProvider;
        this.e = c9;
    }

    public void a(String object, String object2) {
        a a9 = a.a;
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "MemberProvider --> fetchMemberTaskInfo onFailure:";
        stringBuilder.append(string2);
        stringBuilder.append((String)object);
        stringBuilder.append(", ");
        stringBuilder.append((String)object2);
        object = stringBuilder.toString();
        a9.b((String)object);
        object = k.a;
        object2 = MemberProvider.P(this.d);
        ((k)object).S((MemberTaskInfo)object2);
        object = this.e;
        if (object != null) {
            object2 = MemberProvider.P(this.d);
            boolean bl = true;
            object.b((MemberTaskInfo)object2, bl);
        }
    }

    public void e(MemberTaskInfo memberTaskInfo) {
        super.c(memberTaskInfo);
        Object object = a.a;
        CharSequence charSequence = new StringBuilder();
        String string2 = "MemberProvider --> fetchMemberTaskInfo onSuccess:";
        charSequence.append(string2);
        charSequence.append(memberTaskInfo);
        charSequence = charSequence.toString();
        ((a)object).b((String)charSequence);
        k.a.S(memberTaskInfo);
        object = this.e;
        if (object != null) {
            charSequence = null;
            object.b(memberTaskInfo, false);
        }
    }
}

