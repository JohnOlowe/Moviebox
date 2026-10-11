package com.transsnet.flow.event.sync.event;

import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J5\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/transsnet/flow/event/sync/event/DownloadRefreshEvent;", "Ljava/io/Serializable;", "subjectId", "", "resourceId", "add", "", "isSeries", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "getSubjectId", "()Ljava/lang/String;", "getResourceId", "getAdd", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "FlowEvent_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownloadRefreshEvent implements Serializable {
    private final boolean add;
    private final boolean isSeries;
    private final String resourceId;
    private final String subjectId;

    public DownloadRefreshEvent(String str, String str2, boolean z10, boolean z11) {
        this.subjectId = str;
        this.resourceId = str2;
        this.add = z10;
        this.isSeries = z11;
    }

    public static /* synthetic */ DownloadRefreshEvent copy$default(DownloadRefreshEvent downloadRefreshEvent, String str, String str2, boolean z10, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = downloadRefreshEvent.subjectId;
        }
        if ((i11 & 2) != 0) {
            str2 = downloadRefreshEvent.resourceId;
        }
        if ((i11 & 4) != 0) {
            z10 = downloadRefreshEvent.add;
        }
        if ((i11 & 8) != 0) {
            z11 = downloadRefreshEvent.isSeries;
        }
        return downloadRefreshEvent.copy(str, str2, z10, z11);
    }

    public final String component1() {
        return this.subjectId;
    }

    public final String component2() {
        return this.resourceId;
    }

    public final boolean component3() {
        return this.add;
    }

    public final boolean component4() {
        return this.isSeries;
    }

    public final DownloadRefreshEvent copy(String str, String str2, boolean z10, boolean z11) {
        return new DownloadRefreshEvent(str, str2, z10, z11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadRefreshEvent)) {
            return false;
        }
        DownloadRefreshEvent downloadRefreshEvent = (DownloadRefreshEvent) obj;
        if (Intrinsics.c(this.subjectId, downloadRefreshEvent.subjectId) && Intrinsics.c(this.resourceId, downloadRefreshEvent.resourceId) && this.add == downloadRefreshEvent.add && this.isSeries == downloadRefreshEvent.isSeries) {
            return true;
        }
        return false;
    }

    public final boolean getAdd() {
        return this.add;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public int hashCode() {
        int i11;
        String str = this.subjectId;
        int i12 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i13 = i11 * 31;
        String str2 = this.resourceId;
        if (str2 != null) {
            i12 = str2.hashCode();
        }
        return ((((i13 + i12) * 31) + e.a(this.add)) * 31) + e.a(this.isSeries);
    }

    public final boolean isSeries() {
        return this.isSeries;
    }

    public String toString() {
        String str = this.subjectId;
        String str2 = this.resourceId;
        boolean z10 = this.add;
        boolean z11 = this.isSeries;
        return "DownloadRefreshEvent(subjectId=" + str + ", resourceId=" + str2 + ", add=" + z10 + ", isSeries=" + z11 + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DownloadRefreshEvent(String str, String str2, boolean z10, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i11 & 4) != 0 ? false : z10, (i11 & 8) != 0 ? false : z11);
    }
}
