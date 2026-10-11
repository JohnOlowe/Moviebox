package com.transsnet.flow.event.sync.event;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/transsnet/flow/event/sync/event/PublishEvent;", "Ljava/io/Serializable;", "postId", "", "groupId", "sourceType", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getPostId", "()Ljava/lang/String;", "setPostId", "(Ljava/lang/String;)V", "getGroupId", "getSourceType", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "FlowEvent_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PublishEvent implements Serializable {
    private final String groupId;
    private String postId;
    private final int sourceType;

    public PublishEvent(String str, String str2, int i11) {
        Intrinsics.h(str, "postId");
        this.postId = str;
        this.groupId = str2;
        this.sourceType = i11;
    }

    public static /* synthetic */ PublishEvent copy$default(PublishEvent publishEvent, String str, String str2, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = publishEvent.postId;
        }
        if ((i12 & 2) != 0) {
            str2 = publishEvent.groupId;
        }
        if ((i12 & 4) != 0) {
            i11 = publishEvent.sourceType;
        }
        return publishEvent.copy(str, str2, i11);
    }

    public final String component1() {
        return this.postId;
    }

    public final String component2() {
        return this.groupId;
    }

    public final int component3() {
        return this.sourceType;
    }

    public final PublishEvent copy(String str, String str2, int i11) {
        Intrinsics.h(str, "postId");
        return new PublishEvent(str, str2, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PublishEvent)) {
            return false;
        }
        PublishEvent publishEvent = (PublishEvent) obj;
        if (Intrinsics.c(this.postId, publishEvent.postId) && Intrinsics.c(this.groupId, publishEvent.groupId) && this.sourceType == publishEvent.sourceType) {
            return true;
        }
        return false;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final int getSourceType() {
        return this.sourceType;
    }

    public int hashCode() {
        int i11;
        int hashCode = this.postId.hashCode() * 31;
        String str = this.groupId;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        return ((hashCode + i11) * 31) + this.sourceType;
    }

    public final void setPostId(String str) {
        Intrinsics.h(str, "<set-?>");
        this.postId = str;
    }

    public String toString() {
        String str = this.postId;
        String str2 = this.groupId;
        int i11 = this.sourceType;
        return "PublishEvent(postId=" + str + ", groupId=" + str2 + ", sourceType=" + i11 + ")";
    }
}
