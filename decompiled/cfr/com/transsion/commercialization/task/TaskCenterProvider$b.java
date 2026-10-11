/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import com.transsion.commercialization.task.TaskCenterProvider;
import ok.b;
import ok.c;

public final class TaskCenterProvider$b
implements zm.b {
    final /* synthetic */ TaskCenterProvider a;
    final /* synthetic */ b b;

    TaskCenterProvider$b(TaskCenterProvider taskCenterProvider, b b9) {
        this.a = taskCenterProvider;
        this.b = b9;
    }

    public void a() {
        Object object = c.a;
        String string2 = this.a.j();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> showMemberPage() --> checkMember() --> onFailed() --> \u5f00\u901a\u4f1a\u5458\u5931\u8d25");
        string2 = stringBuilder.toString();
        ((c)object).a(string2);
        object = this.b;
        if (object != null) {
            object.onFail();
        }
    }

    public void onSuccess() {
        Object object = c.a;
        String string2 = this.a.j();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> showMemberPage() --> checkMember() --> onSuccess() --> \u5f00\u901a\u4f1a\u5458\u6210\u529f\uff0c\u76f4\u63a5\u4e0b\u8f7d\u4e0d\u9700\u8981\u505a\u4efb\u52a1\u4e86");
        string2 = stringBuilder.toString();
        ((c)object).a(string2);
        object = this.b;
        if (object != null) {
            object.onSuccess();
        }
    }
}

