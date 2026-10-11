/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.entity;

import com.transsion.transfer.impl.TaskState;
import com.transsion.transfer.impl.entity.FileData$a$a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class FileData$a {
    private FileData$a() {
    }

    public /* synthetic */ FileData$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final int a(TaskState object) {
        Intrinsics.h(object, "state");
        int[] nArray = FileData$a$a.a;
        int n8 = object.ordinal();
        n8 = nArray[n8];
        int n9 = 3;
        switch (n8) {
            default: {
                object = new NoWhenBranchMatchedException();
                throw object;
            }
            case 8: {
                n9 = 7;
                break;
            }
            case 7: {
                n9 = 6;
                break;
            }
            case 6: {
                n9 = 5;
                break;
            }
            case 4: {
                n9 = 4;
                break;
            }
            case 2: {
                n9 = 2;
                break;
            }
            case 1: {
                n9 = 0;
                nArray = null;
            }
            case 3: 
            case 5: 
        }
        return n9;
    }

    public final TaskState b(int n8) {
        TaskState taskState;
        if (n8 != 0) {
            switch (n8) {
                default: {
                    taskState = TaskState.CANCEL;
                    break;
                }
                case 7: {
                    taskState = TaskState.SPACE_LIMIT;
                    break;
                }
                case 6: {
                    taskState = TaskState.NO_FILE;
                    break;
                }
                case 5: {
                    taskState = TaskState.DISCONNECT;
                    break;
                }
                case 4: {
                    taskState = TaskState.FINISH;
                    break;
                }
                case 3: {
                    taskState = TaskState.ERROR;
                    break;
                }
                case 2: {
                    taskState = TaskState.TRANSFERRING;
                    break;
                }
            }
        } else {
            taskState = TaskState.CONNECTING;
        }
        return taskState;
    }
}

