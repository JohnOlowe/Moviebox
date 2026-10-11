/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.a;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class MemberProvider$f
extends sg.a {
    final /* synthetic */ Function1 d;

    MemberProvider$f(Function1 function1) {
        this.d = function1;
    }

    public void a(String string2, String string3) {
        a a9 = a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Fetch member remind failed ");
        stringBuilder.append(string2);
        stringBuilder.append(", ");
        stringBuilder.append(string3);
        string2 = stringBuilder.toString();
        a9.b(string2);
        this.d.invoke(null);
    }

    public void e(List object) {
        boolean bl;
        super.c(object);
        Object object2 = object;
        object2 = (Collection)object;
        if (object2 != null && !(bl = object2.isEmpty())) {
            object2 = this.d;
            object = object.get(0);
            object2.invoke(object);
        } else {
            object = this.d;
            bl = false;
            object.invoke(null);
            object = a.a;
            object2 = "Fetch member remind failed";
            ((a)object).b((String)object2);
        }
    }
}

