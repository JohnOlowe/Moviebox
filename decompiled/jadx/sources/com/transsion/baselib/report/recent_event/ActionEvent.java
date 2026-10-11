package com.transsion.baselib.report.recent_event;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\b\u0018\u0000 12\u00020\u0001:\u00012BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJV\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0011J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000eJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000e\"\u0004\b!\u0010\"R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b#\u0010\u000e\"\u0004\b$\u0010\"R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010(R\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010%\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010(R\"\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010%\u001a\u0004\b+\u0010\u0011\"\u0004\b,\u0010(R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001f\u001a\u0004\b-\u0010\u000e\"\u0004\b.\u0010\"R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001f\u001a\u0004\b/\u0010\u000e\"\u0004\b0\u0010\"¨\u00063"}, d2 = {"Lcom/transsion/baselib/report/recent_event/ActionEvent;", "Ljava/io/Serializable;", "", "id", "source", "", "postId", "subjectId", "groupId", "playDuration", "playCount", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "component1", "()I", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "component7", "copy", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;II)Lcom/transsion/baselib/report/recent_event/ActionEvent;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getId", "setId", "(I)V", "getSource", "setSource", "Ljava/lang/String;", "getPostId", "setPostId", "(Ljava/lang/String;)V", "getSubjectId", "setSubjectId", "getGroupId", "setGroupId", "getPlayDuration", "setPlayDuration", "getPlayCount", "setPlayCount", "Companion", "a", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ActionEvent implements Serializable {
    public static final a Companion = new a((DefaultConstructorMarker) null);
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

    /* renamed from: id  reason: collision with root package name */
    private int f1683id;
    private int playCount;
    private int playDuration;
    private String postId;
    private int source;
    private String subjectId;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public ActionEvent(int i11, int i12, String str, String str2, String str3, int i13, int i14) {
        Intrinsics.h(str, "postId");
        Intrinsics.h(str2, "subjectId");
        Intrinsics.h(str3, "groupId");
        this.f1683id = i11;
        this.source = i12;
        this.postId = str;
        this.subjectId = str2;
        this.groupId = str3;
        this.playDuration = i13;
        this.playCount = i14;
    }

    public static /* synthetic */ ActionEvent copy$default(ActionEvent actionEvent, int i11, int i12, String str, String str2, String str3, int i13, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i11 = actionEvent.f1683id;
        }
        if ((i15 & 2) != 0) {
            i12 = actionEvent.source;
        }
        int i16 = i12;
        if ((i15 & 4) != 0) {
            str = actionEvent.postId;
        }
        String str4 = str;
        if ((i15 & 8) != 0) {
            str2 = actionEvent.subjectId;
        }
        String str5 = str2;
        if ((i15 & 16) != 0) {
            str3 = actionEvent.groupId;
        }
        String str6 = str3;
        if ((i15 & 32) != 0) {
            i13 = actionEvent.playDuration;
        }
        int i17 = i13;
        if ((i15 & 64) != 0) {
            i14 = actionEvent.playCount;
        }
        return actionEvent.copy(i11, i16, str4, str5, str6, i17, i14);
    }

    public final int component1() {
        return this.f1683id;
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

    public final ActionEvent copy(int i11, int i12, String str, String str2, String str3, int i13, int i14) {
        Intrinsics.h(str, "postId");
        Intrinsics.h(str2, "subjectId");
        Intrinsics.h(str3, "groupId");
        return new ActionEvent(i11, i12, str, str2, str3, i13, i14);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActionEvent)) {
            return false;
        }
        ActionEvent actionEvent = (ActionEvent) obj;
        if (this.f1683id == actionEvent.f1683id && this.source == actionEvent.source && Intrinsics.c(this.postId, actionEvent.postId) && Intrinsics.c(this.subjectId, actionEvent.subjectId) && Intrinsics.c(this.groupId, actionEvent.groupId) && this.playDuration == actionEvent.playDuration && this.playCount == actionEvent.playCount) {
            return true;
        }
        return false;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final int getId() {
        return this.f1683id;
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
        return (((((((((((this.f1683id * 31) + this.source) * 31) + this.postId.hashCode()) * 31) + this.subjectId.hashCode()) * 31) + this.groupId.hashCode()) * 31) + this.playDuration) * 31) + this.playCount;
    }

    public final void setGroupId(String str) {
        Intrinsics.h(str, "<set-?>");
        this.groupId = str;
    }

    public final void setId(int i11) {
        this.f1683id = i11;
    }

    public final void setPlayCount(int i11) {
        this.playCount = i11;
    }

    public final void setPlayDuration(int i11) {
        this.playDuration = i11;
    }

    public final void setPostId(String str) {
        Intrinsics.h(str, "<set-?>");
        this.postId = str;
    }

    public final void setSource(int i11) {
        this.source = i11;
    }

    public final void setSubjectId(String str) {
        Intrinsics.h(str, "<set-?>");
        this.subjectId = str;
    }

    public String toString() {
        int i11 = this.f1683id;
        int i12 = this.source;
        String str = this.postId;
        String str2 = this.subjectId;
        String str3 = this.groupId;
        int i13 = this.playDuration;
        int i14 = this.playCount;
        return "ActionEvent(id=" + i11 + ", source=" + i12 + ", postId=" + str + ", subjectId=" + str2 + ", groupId=" + str3 + ", playDuration=" + i13 + ", playCount=" + i14 + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ActionEvent(int r8, int r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, int r13, int r14, int r15, kotlin.jvm.internal.DefaultConstructorMarker r16) {
        /*
            r7 = this;
            r0 = r15 & 2
            r1 = 0
            if (r0 == 0) goto L_0x0007
            r0 = r1
            goto L_0x0008
        L_0x0007:
            r0 = r9
        L_0x0008:
            r2 = r15 & 4
            java.lang.String r3 = "0"
            if (r2 == 0) goto L_0x0010
            r2 = r3
            goto L_0x0011
        L_0x0010:
            r2 = r10
        L_0x0011:
            r4 = r15 & 8
            if (r4 == 0) goto L_0x0017
            r4 = r3
            goto L_0x0018
        L_0x0017:
            r4 = r11
        L_0x0018:
            r5 = r15 & 16
            if (r5 == 0) goto L_0x001d
            goto L_0x001e
        L_0x001d:
            r3 = r12
        L_0x001e:
            r5 = r15 & 32
            if (r5 == 0) goto L_0x0024
            r5 = r1
            goto L_0x0025
        L_0x0024:
            r5 = r13
        L_0x0025:
            r6 = r15 & 64
            if (r6 == 0) goto L_0x002a
            goto L_0x002b
        L_0x002a:
            r1 = r14
        L_0x002b:
            r9 = r7
            r10 = r8
            r11 = r0
            r12 = r2
            r13 = r4
            r14 = r3
            r15 = r5
            r16 = r1
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.report.recent_event.ActionEvent.<init>(int, int, java.lang.String, java.lang.String, java.lang.String, int, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
