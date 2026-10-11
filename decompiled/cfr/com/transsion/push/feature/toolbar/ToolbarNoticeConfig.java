/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.toolbar;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ToolbarNoticeConfig
implements Serializable {
    private final int days;
    private final List list;

    public ToolbarNoticeConfig() {
        this(0, null, 3, null);
    }

    public ToolbarNoticeConfig(int n8, List list2) {
        this.days = n8;
        this.list = list2;
    }

    public /* synthetic */ ToolbarNoticeConfig(int n8, List list2, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = 3;
        }
        if ((n9 &= 2) != 0) {
            list2 = null;
        }
        this(n8, list2);
    }

    public static /* synthetic */ ToolbarNoticeConfig copy$default(ToolbarNoticeConfig toolbarNoticeConfig, int n8, List list2, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = toolbarNoticeConfig.days;
        }
        if ((n9 &= 2) != 0) {
            list2 = toolbarNoticeConfig.list;
        }
        return toolbarNoticeConfig.copy(n8, list2);
    }

    public final int component1() {
        return this.days;
    }

    public final List component2() {
        return this.list;
    }

    public final ToolbarNoticeConfig copy(int n8, List list2) {
        ToolbarNoticeConfig toolbarNoticeConfig = new ToolbarNoticeConfig(n8, list2);
        return toolbarNoticeConfig;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof ToolbarNoticeConfig;
        if (n8 == 0) {
            return false;
        }
        object = (ToolbarNoticeConfig)object;
        n8 = this.days;
        int n9 = ((ToolbarNoticeConfig)object).days;
        if (n8 != n9) {
            return false;
        }
        List list2 = this.list;
        object = ((ToolbarNoticeConfig)object).list;
        boolean bl2 = Intrinsics.c(list2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final int getDays() {
        return this.days;
    }

    public final List getList() {
        return this.list;
    }

    public int hashCode() {
        int n8;
        int n9 = this.days * 31;
        List list2 = this.list;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        return n9 + n8;
    }

    public String toString() {
        int n8 = this.days;
        List list2 = this.list;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ToolbarNoticeConfig(days=");
        stringBuilder.append(n8);
        stringBuilder.append(", list=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

