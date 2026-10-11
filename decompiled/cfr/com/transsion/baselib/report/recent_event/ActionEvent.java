/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.report.recent_event;

import com.transsion.baselib.report.recent_event.ActionEvent$a;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ActionEvent
implements Serializable {
    public static final ActionEvent$a Companion;
    public static final int GroupList = 2;
    public static final int PostDetail = 4;
    public static final int SubjectList = 3;
    public static final int TrendingList = 1;
    public static final int UnknownSource = 0;
    public static final int checkin = 10;
    public static final int checkout = 11;
    public static final int comment = 13;
    public static final int coverclick = 1;
    public static final int create_post = 9;
    public static final int delete_comment = 14;
    public static final int dislike = 4;
    public static final int download = 12;
    public static final int download_subject = 21;
    public static final int i_have_seen = 6;
    public static final int like = 3;
    public static final int pageview = 15;
    public static final int rankscore = 7;
    public static final int search_cover_click = 20;
    public static final int search_cover_expose = 19;
    public static final int share = 8;
    public static final int unknow = 0;
    public static final int view = 2;
    public static final int want_to_see = 5;
    public static final int want_to_see_cancel = 17;
    private String groupId;
    private int id;
    private int playCount;
    private int playDuration;
    private String postId;
    private int source;
    private String subjectId;

    static {
        ActionEvent$a actionEvent$a;
        Companion = actionEvent$a = new ActionEvent$a(null);
    }

    public ActionEvent(int n8, int n9, String string2, String string3, String string4, int n10, int n11) {
        Intrinsics.h(string2, "postId");
        Intrinsics.h(string3, "subjectId");
        Intrinsics.h(string4, "groupId");
        this.id = n8;
        this.source = n9;
        this.postId = string2;
        this.subjectId = string3;
        this.groupId = string4;
        this.playDuration = n10;
        this.playCount = n11;
    }

    public /* synthetic */ ActionEvent(int n8, int n9, String string2, String string3, String string4, int n10, int n11, int n12, DefaultConstructorMarker defaultConstructorMarker) {
        int n13 = n12 & 2;
        int n14 = 0;
        n13 = n13 != 0 ? 0 : n9;
        int n15 = n12 & 4;
        String string5 = "0";
        String string6 = n15 != 0 ? string5 : string2;
        int n16 = n12 & 8;
        String string7 = n16 != 0 ? string5 : string3;
        int n17 = n12 & 0x10;
        if (n17 == 0) {
            string5 = string4;
        }
        n17 = n12 & 0x20;
        n17 = n17 != 0 ? 0 : n10;
        int n18 = n12 & 0x40;
        if (n18 == 0) {
            n14 = n11;
        }
        string4 = string6;
        n12 = n17;
        this(n8, n13, string6, string7, string5, n17, n14);
    }

    public static /* synthetic */ ActionEvent copy$default(ActionEvent actionEvent, int n8, int n9, String string2, String string3, String string4, int n10, int n11, int n12, Object object) {
        int n13 = n12 & 1;
        if (n13 != 0) {
            n8 = actionEvent.id;
        }
        if ((n13 = n12 & 2) != 0) {
            n9 = actionEvent.source;
        }
        n13 = n9;
        n9 = n12 & 4;
        if (n9 != 0) {
            string2 = actionEvent.postId;
        }
        String string5 = string2;
        n9 = n12 & 8;
        if (n9 != 0) {
            string3 = actionEvent.subjectId;
        }
        String string6 = string3;
        n9 = n12 & 0x10;
        if (n9 != 0) {
            string4 = actionEvent.groupId;
        }
        String string7 = string4;
        n9 = n12 & 0x20;
        if (n9 != 0) {
            n10 = actionEvent.playDuration;
        }
        int n14 = n10;
        n9 = n12 & 0x40;
        if (n9 != 0) {
            n11 = actionEvent.playCount;
        }
        int n15 = n13;
        string4 = string5;
        n12 = n14;
        n13 = n11;
        return actionEvent.copy(n8, n15, string5, string6, string7, n14, n11);
    }

    public final int component1() {
        return this.id;
    }

    public final int component2() {
        return this.source;
    }

    public final String component3() {
        return this.postId;
    }

    public final String component4() {
        return this.subjectId;
    }

    public final String component5() {
        return this.groupId;
    }

    public final int component6() {
        return this.playDuration;
    }

    public final int component7() {
        return this.playCount;
    }

    public final ActionEvent copy(int n8, int n9, String string2, String string3, String string4, int n10, int n11) {
        Intrinsics.h(string2, "postId");
        Intrinsics.h(string3, "subjectId");
        Intrinsics.h(string4, "groupId");
        ActionEvent actionEvent = new ActionEvent(n8, n9, string2, string3, string4, n10, n11);
        return actionEvent;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof ActionEvent;
        if (n8 == 0) {
            return false;
        }
        object = (ActionEvent)object;
        n8 = this.id;
        int n9 = ((ActionEvent)object).id;
        if (n8 != n9) {
            return false;
        }
        n8 = this.source;
        n9 = ((ActionEvent)object).source;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.postId;
        String string3 = ((ActionEvent)object).postId;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.subjectId;
        string3 = ((ActionEvent)object).subjectId;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.groupId;
        string3 = ((ActionEvent)object).groupId;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.playDuration;
        n9 = ((ActionEvent)object).playDuration;
        if (n8 != n9) {
            return false;
        }
        n8 = this.playCount;
        int n10 = ((ActionEvent)object).playCount;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final int getId() {
        return this.id;
    }

    public final int getPlayCount() {
        return this.playCount;
    }

    public final int getPlayDuration() {
        return this.playDuration;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final int getSource() {
        return this.source;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public int hashCode() {
        int n8 = this.id * 31;
        int n9 = this.source;
        n8 = (n8 + n9) * 31;
        n9 = this.postId.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.subjectId.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.groupId.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.playDuration;
        n8 = (n8 + n9) * 31;
        n9 = this.playCount;
        return n8 + n9;
    }

    public final void setGroupId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.groupId = string2;
    }

    public final void setId(int n8) {
        this.id = n8;
    }

    public final void setPlayCount(int n8) {
        this.playCount = n8;
    }

    public final void setPlayDuration(int n8) {
        this.playDuration = n8;
    }

    public final void setPostId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.postId = string2;
    }

    public final void setSource(int n8) {
        this.source = n8;
    }

    public final void setSubjectId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.subjectId = string2;
    }

    public String toString() {
        int n8 = this.id;
        int n9 = this.source;
        String string2 = this.postId;
        String string3 = this.subjectId;
        String string4 = this.groupId;
        int n10 = this.playDuration;
        int n11 = this.playCount;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ActionEvent(id=");
        stringBuilder.append(n8);
        stringBuilder.append(", source=");
        stringBuilder.append(n9);
        stringBuilder.append(", postId=");
        stringBuilder.append(string2);
        stringBuilder.append(", subjectId=");
        stringBuilder.append(string3);
        stringBuilder.append(", groupId=");
        stringBuilder.append(string4);
        stringBuilder.append(", playDuration=");
        stringBuilder.append(n10);
        stringBuilder.append(", playCount=");
        stringBuilder.append(n11);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

