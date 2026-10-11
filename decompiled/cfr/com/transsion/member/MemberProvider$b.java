/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.MemberProvider;
import com.transsion.member.a;
import com.transsion.memberapi.GlobalTaskInfo;
import java.util.List;
import xm.k;

public final class MemberProvider$b
extends sg.a {
    final /* synthetic */ MemberProvider d;

    MemberProvider$b(MemberProvider memberProvider) {
        this.d = memberProvider;
    }

    public void a(String string2, String string3) {
        a a9 = a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("fetchGlobalTasks failed, code: ");
        stringBuilder.append(string2);
        stringBuilder.append(", message: ");
        stringBuilder.append(string3);
        string2 = stringBuilder.toString();
        a9.b(string2);
    }

    public void e(GlobalTaskInfo object) {
        super.c(object);
        if (object != null) {
            boolean bl;
            Object object2 = a.a;
            Object object3 = ((GlobalTaskInfo)object).getTaskInfo();
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "fetchGlobalTasks succeed ";
            stringBuilder.append(string2);
            stringBuilder.append(object3);
            object3 = stringBuilder.toString();
            ((a)object2).a((String)object3);
            object2 = MemberProvider.O(this.d);
            object3 = ((GlobalTaskInfo)object).getTaskInfo();
            object2.setValue(object3);
            object2 = MemberProvider.M(this.d);
            object3 = ((GlobalTaskInfo)object).getTaskInfo();
            if (object3 != null) {
                bl = true;
            } else {
                bl = false;
                object3 = null;
            }
            object3 = bl;
            object2.setValue(object3);
            object2 = k.a;
            object = ((GlobalTaskInfo)object).getGlobalTaskConf();
            ((k)object2).T((List)object);
        } else {
            object = a.a;
            String string3 = "fetchGlobalTasks data error";
            ((a)object).b(string3);
        }
    }
}

