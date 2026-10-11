/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.bean;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class PreviewMediaConfirmEvent
implements Serializable {
    private int from;
    private int type;

    public PreviewMediaConfirmEvent() {
        this(0, 1, null);
    }

    public PreviewMediaConfirmEvent(int n8) {
        this.type = n8;
    }

    public /* synthetic */ PreviewMediaConfirmEvent(int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 1) != 0) {
            n8 = 0;
        }
        this(n8);
    }

    public final int getFrom() {
        return this.from;
    }

    public final int getType() {
        return this.type;
    }

    public final void setFrom(int n8) {
        this.from = n8;
    }

    public final void setType(int n8) {
        this.type = n8;
    }
}

