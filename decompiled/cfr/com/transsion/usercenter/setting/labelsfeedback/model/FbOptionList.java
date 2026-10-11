/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback.model;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class FbOptionList
implements Serializable {
    private List labelList;

    public FbOptionList(List list2) {
        Intrinsics.h(list2, "labelList");
        this.labelList = list2;
    }

    public final List getLabelList() {
        return this.labelList;
    }

    public final void setLabelList(List list2) {
        Intrinsics.h(list2, "<set-?>");
        this.labelList = list2;
    }
}

