/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.a;
import kotlin.jvm.functions.Function1;

public final class MemberProvider$i
extends sg.a {
    final /* synthetic */ Function1 d;

    MemberProvider$i(Function1 function1) {
        this.d = function1;
    }

    public void a(String object, String string2) {
        a a9 = a.a;
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "Upload operation stat failed ";
        stringBuilder.append(string3);
        stringBuilder.append((String)object);
        stringBuilder.append(", ");
        stringBuilder.append(string2);
        object = stringBuilder.toString();
        a9.b((String)object);
        object = this.d;
        if (object != null) {
            string2 = null;
            object.invoke(null);
        }
    }

    public void c(Object object) {
        super.c(object);
        Object object2 = a.a;
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "Upload operation stat succeed ";
        stringBuilder.append(string2);
        stringBuilder.append(object);
        object = stringBuilder.toString();
        ((a)object2).b((String)object);
        object = this.d;
        if (object != null) {
            object2 = "ok";
            object.invoke(object2);
        }
    }
}

