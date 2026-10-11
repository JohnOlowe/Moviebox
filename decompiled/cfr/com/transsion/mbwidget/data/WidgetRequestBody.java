/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class WidgetRequestBody
implements Serializable {
    private final int hotListCnt;
    private final int userInterestsCnt;

    public WidgetRequestBody() {
        this(0, 0, 3, null);
    }

    public WidgetRequestBody(int n8, int n9) {
        this.hotListCnt = n8;
        this.userInterestsCnt = n9;
    }

    public /* synthetic */ WidgetRequestBody(int n8, int n9, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            n8 = 0;
        }
        if ((n10 &= 2) != 0) {
            n9 = 8;
        }
        this(n8, n9);
    }

    public final int getHotListCnt() {
        return this.hotListCnt;
    }

    public final int getUserInterestsCnt() {
        return this.userInterestsCnt;
    }
}

