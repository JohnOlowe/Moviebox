/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.flow.event.sync.event;

import java.io.Serializable;

public final class HomeEvent
implements Serializable {
    private int index;

    public HomeEvent(int n8) {
        this.index = n8;
    }

    public static /* synthetic */ HomeEvent copy$default(HomeEvent homeEvent, int n8, int n9, Object object) {
        if ((n9 &= 1) != 0) {
            n8 = homeEvent.index;
        }
        return homeEvent.copy(n8);
    }

    public final int component1() {
        return this.index;
    }

    public final HomeEvent copy(int n8) {
        HomeEvent homeEvent = new HomeEvent(n8);
        return homeEvent;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof HomeEvent;
        if (n8 == 0) {
            return false;
        }
        object = (HomeEvent)object;
        n8 = this.index;
        int n9 = ((HomeEvent)object).index;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public final int getIndex() {
        return this.index;
    }

    public int hashCode() {
        return this.index;
    }

    public final void setIndex(int n8) {
        this.index = n8;
    }

    public String toString() {
        int n8 = this.index;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HomeEvent(index=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

