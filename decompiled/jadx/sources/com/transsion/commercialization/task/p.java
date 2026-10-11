package com.transsion.commercialization.task;

import com.transsion.commercialization.task.TaskCenterProvider;
import com.transsion.memberapi.MemberSceneType;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class p implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TaskCenterProvider f53093a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MemberSceneType f53094b;

    public /* synthetic */ p(TaskCenterProvider taskCenterProvider, MemberSceneType memberSceneType) {
        this.f53093a = taskCenterProvider;
        this.f53094b = memberSceneType;
    }

    public final Object invoke(Object obj) {
        return TaskCenterProvider.a.h(this.f53093a, this.f53094b, obj);
    }
}
