/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.transsion.member.MemberProvider;
import com.transsion.member.a;
import com.transsion.member.c0;
import com.transsion.memberapi.MemberDetail;

public final class MemberProvider$e
extends sg.a {
    final /* synthetic */ MemberProvider d;

    MemberProvider$e(MemberProvider memberProvider) {
        this.d = memberProvider;
    }

    public void a(String string2, String string3) {
        a a9 = a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Fetch member detail failed ");
        stringBuilder.append(string2);
        stringBuilder.append(", ");
        stringBuilder.append(string3);
        string2 = stringBuilder.toString();
        a9.b(string2);
    }

    public void e(MemberDetail object) {
        super.c(object);
        if (object != null) {
            Object object2 = a.a;
            CharSequence charSequence = new StringBuilder();
            String string2 = "Fetch member detail succeed ";
            charSequence.append(string2);
            charSequence.append(object);
            charSequence = charSequence.toString();
            ((a)object2).a((String)charSequence);
            MemberProvider.R(this.d, (MemberDetail)object);
            object = c0.a.b();
            object2 = o.j(MemberProvider.N(this.d));
            charSequence = "MEMBER_JSON";
            ((MMKV)object).putString((String)charSequence, (String)object2);
        } else {
            object = a.a;
            String string3 = "Fetch member detail failed";
            ((a)object).b(string3);
        }
    }
}

