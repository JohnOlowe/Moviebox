/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class InterestBody
implements Serializable {
    private final List ids;

    public InterestBody(List list2) {
        Intrinsics.h(list2, "ids");
        this.ids = list2;
    }

    public final List getIds() {
        return this.ids;
    }
}

