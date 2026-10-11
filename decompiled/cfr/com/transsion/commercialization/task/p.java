/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import com.transsion.commercialization.task.TaskCenterProvider;
import com.transsion.commercialization.task.TaskCenterProvider$a;
import com.transsion.memberapi.MemberSceneType;
import kotlin.jvm.functions.Function1;

public final class p
implements Function1 {
    public final /* synthetic */ TaskCenterProvider a;
    public final /* synthetic */ MemberSceneType b;

    public /* synthetic */ p(TaskCenterProvider taskCenterProvider, MemberSceneType memberSceneType) {
        this.a = taskCenterProvider;
        this.b = memberSceneType;
    }

    public final Object invoke(Object object) {
        TaskCenterProvider taskCenterProvider = this.a;
        MemberSceneType memberSceneType = this.b;
        return TaskCenterProvider$a.g(taskCenterProvider, memberSceneType, object);
    }
}

