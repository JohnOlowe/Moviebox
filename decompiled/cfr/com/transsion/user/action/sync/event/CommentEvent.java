/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.user.action.sync.event;

import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class CommentEvent
implements Serializable {
    private final String commentsId;
    private final String commentsNum;
    private final boolean status;
    private final String subjectId;

    public CommentEvent(boolean bl, String string2, String string3, String string4) {
        Intrinsics.h(string2, "commentsId");
        Intrinsics.h(string3, "commentsNum");
        this.status = bl;
        this.commentsId = string2;
        this.commentsNum = string3;
        this.subjectId = string4;
    }

    public /* synthetic */ CommentEvent(boolean bl, String string2, String string3, String string4, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 8) != 0) {
            string4 = null;
        }
        this(bl, string2, string3, string4);
    }

    public static /* synthetic */ CommentEvent copy$default(CommentEvent commentEvent, boolean bl, String string2, String string3, String string4, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = commentEvent.status;
        }
        if ((n9 = n8 & 2) != 0) {
            string2 = commentEvent.commentsId;
        }
        if ((n9 = n8 & 4) != 0) {
            string3 = commentEvent.commentsNum;
        }
        if ((n8 &= 8) != 0) {
            string4 = commentEvent.subjectId;
        }
        return commentEvent.copy(bl, string2, string3, string4);
    }

    public final boolean component1() {
        return this.status;
    }

    public final String component2() {
        return this.commentsId;
    }

    public final String component3() {
        return this.commentsNum;
    }

    public final String component4() {
        return this.subjectId;
    }

    public final CommentEvent copy(boolean bl, String string2, String string3, String string4) {
        Intrinsics.h(string2, "commentsId");
        Intrinsics.h(string3, "commentsNum");
        CommentEvent commentEvent = new CommentEvent(bl, string2, string3, string4);
        return commentEvent;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof CommentEvent;
        if (!bl2) {
            return false;
        }
        object = (CommentEvent)object;
        bl2 = this.status;
        boolean bl3 = ((CommentEvent)object).status;
        if (bl2 != bl3) {
            return false;
        }
        String string2 = this.commentsId;
        String string3 = ((CommentEvent)object).commentsId;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.commentsNum;
        string3 = ((CommentEvent)object).commentsNum;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.subjectId;
        object = ((CommentEvent)object).subjectId;
        boolean bl4 = Intrinsics.c(string2, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final String getCommentsId() {
        return this.commentsId;
    }

    public final String getCommentsNum() {
        return this.commentsNum;
    }

    public final boolean getStatus() {
        return this.status;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public int hashCode() {
        int n8 = e.a(this.status) * 31;
        int n9 = this.commentsId.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.commentsNum.hashCode();
        n8 = (n8 + n9) * 31;
        String string2 = this.subjectId;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        boolean bl = this.status;
        String string2 = this.commentsId;
        String string3 = this.commentsNum;
        String string4 = this.subjectId;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CommentEvent(status=");
        stringBuilder.append(bl);
        stringBuilder.append(", commentsId=");
        stringBuilder.append(string2);
        stringBuilder.append(", commentsNum=");
        stringBuilder.append(string3);
        stringBuilder.append(", subjectId=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

