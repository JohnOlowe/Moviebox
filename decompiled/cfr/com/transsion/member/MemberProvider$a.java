/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.a;
import com.transsion.memberapi.TaskRewards;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

public final class MemberProvider$a
extends sg.a {
    final /* synthetic */ Function2 d;
    final /* synthetic */ Function1 e;

    MemberProvider$a(Function2 function2, Function1 function1) {
        this.d = function2;
        this.e = function1;
    }

    public void a(String string2, String string3) {
        Object object = a.a;
        CharSequence charSequence = new StringBuilder();
        String string4 = "claimTaskReward error:";
        charSequence.append(string4);
        charSequence.append(string3);
        charSequence = charSequence.toString();
        ((a)object).b((String)charSequence);
        object = this.d;
        if (object != null) {
            object.invoke(string2, string3);
        }
    }

    public void e(TaskRewards taskRewards) {
        Object object = a.a;
        String string2 = "claimTaskReward success";
        ((a)object).a(string2);
        object = this.e;
        if (object != null) {
            object.invoke(taskRewards);
        }
    }
}

