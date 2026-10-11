/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import com.transsion.commercialization.task.TaskCenterProvider;
import com.transsion.commercializationapi.ITaskCenterApi;

public abstract class q {
    public static final ITaskCenterApi a() {
        TaskCenterProvider taskCenterProvider = new TaskCenterProvider();
        return taskCenterProvider;
    }
}

