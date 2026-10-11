package com.transsnet.flow.event.sync.event;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/transsnet/flow/event/sync/event/HomeEvent;", "Ljava/io/Serializable;", "index", "", "<init>", "(I)V", "getIndex", "()I", "setIndex", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "FlowEvent_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class HomeEvent implements Serializable {
    private int index;

    public HomeEvent(int i11) {
        this.index = i11;
    }

    public static /* synthetic */ HomeEvent copy$default(HomeEvent homeEvent, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = homeEvent.index;
        }
        return homeEvent.copy(i11);
    }

    public final int component1() {
        return this.index;
    }

    public final HomeEvent copy(int i11) {
        return new HomeEvent(i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof HomeEvent) && this.index == ((HomeEvent) obj).index) {
            return true;
        }
        return false;
    }

    public final int getIndex() {
        return this.index;
    }

    public int hashCode() {
        return this.index;
    }

    public final void setIndex(int i11) {
        this.index = i11;
    }

    public String toString() {
        int i11 = this.index;
        return "HomeEvent(index=" + i11 + ")";
    }
}
