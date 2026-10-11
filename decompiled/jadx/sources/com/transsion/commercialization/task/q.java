package com.transsion.commercialization.task;

import com.transsion.commercializationapi.ITaskCenterApi;

/* compiled from: source */
public abstract class q {
    public static final ITaskCenterApi a() {
        return new TaskCenterProvider();
    }
}
