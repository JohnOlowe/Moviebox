/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class CourseBody
implements Serializable {
    private final int action;
    private final String subjectId;

    public CourseBody(String string2, int n8) {
        Intrinsics.h(string2, "subjectId");
        this.subjectId = string2;
        this.action = n8;
    }

    public final int getAction() {
        return this.action;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }
}

