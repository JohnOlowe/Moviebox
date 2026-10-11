package com.transsion.moviedetailapi.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import in.c;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bF\b\u0007\u0018\u0000 `2\u00020\u00012\u00020\u0002:\u0001aBã\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t\u0012\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\f¢\u0006\u0004\b \u0010!R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\"\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&R$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\"\u001a\u0004\b)\u0010$\"\u0004\b*\u0010&R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\"\u001a\u0004\b?\u0010$\"\u0004\b@\u0010&R$\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\"\u001a\u0004\bA\u0010$\"\u0004\bB\u0010&R$\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\"\u001a\u0004\bC\u0010$\"\u0004\bD\u0010&R$\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\"\u001a\u0004\bE\u0010$\"\u0004\bF\u0010&R$\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\"\u001a\u0004\bG\u0010$\"\u0004\bH\u0010&R\"\u0010\u0013\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u00105\u001a\u0004\bI\u00107\"\u0004\bJ\u00109R,\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR$\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\"\u001a\u0004\bP\u0010$\"\u0004\bQ\u0010&R$\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\"\u001a\u0004\bR\u0010$\"\u0004\bS\u0010&R$\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\"\u001a\u0004\bT\u0010$\"\u0004\bU\u0010&R,\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010K\u001a\u0004\bV\u0010M\"\u0004\bW\u0010OR$\u0010\u001b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010:\u001a\u0004\b\u001b\u0010<\"\u0004\bX\u0010>R$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u0014\u0010_\u001a\u00020\t8VX\u0004¢\u0006\u0006\u001a\u0004\b^\u00107¨\u0006b"}, d2 = {"Lcom/transsion/moviedetailapi/bean/CommentBean;", "Ljava/io/Serializable;", "Ln6/a;", "", "avatarUrl", "commentId", "content", "", "createdAt", "", "gender", "likeCnt", "", "likeStatu", "nickName", "replyedCommentId", "replyedNickName", "replyedUid", "rootCommentId", "subCommentCnt", "", "subComments", "topicId", "topicType", "uid", "Lcom/transsion/moviedetailapi/bean/Cover;", "imageList", "isHot", "Lin/c;", "localParam", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;ILjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Lin/c;)V", "isSubComment", "()Z", "Ljava/lang/String;", "getAvatarUrl", "()Ljava/lang/String;", "setAvatarUrl", "(Ljava/lang/String;)V", "getCommentId", "setCommentId", "getContent", "setContent", "Ljava/lang/Long;", "getCreatedAt", "()Ljava/lang/Long;", "setCreatedAt", "(Ljava/lang/Long;)V", "Ljava/lang/Integer;", "getGender", "()Ljava/lang/Integer;", "setGender", "(Ljava/lang/Integer;)V", "I", "getLikeCnt", "()I", "setLikeCnt", "(I)V", "Ljava/lang/Boolean;", "getLikeStatu", "()Ljava/lang/Boolean;", "setLikeStatu", "(Ljava/lang/Boolean;)V", "getNickName", "setNickName", "getReplyedCommentId", "setReplyedCommentId", "getReplyedNickName", "setReplyedNickName", "getReplyedUid", "setReplyedUid", "getRootCommentId", "setRootCommentId", "getSubCommentCnt", "setSubCommentCnt", "Ljava/util/List;", "getSubComments", "()Ljava/util/List;", "setSubComments", "(Ljava/util/List;)V", "getTopicId", "setTopicId", "getTopicType", "setTopicType", "getUid", "setUid", "getImageList", "setImageList", "setHot", "Lin/c;", "getLocalParam", "()Lin/c;", "setLocalParam", "(Lin/c;)V", "getItemType", "itemType", "Companion", "a", "MovieDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class CommentBean implements Serializable, n6.a {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final int VIEW_TYPE_COMMENT = 0;
    public static final int VIEW_TYPE_COMMENT_HOT = 4;
    public static final int VIEW_TYPE_COMMENT_SUB = 1;
    public static final int VIEW_TYPE_COMMENT_SUB_MORE = 2;
    public static final int VIEW_TYPE_UNKNOWN = 3;
    @SerializedName("avatarUrl")
    private String avatarUrl;
    @SerializedName("commentId")
    private String commentId;
    @SerializedName("content")
    private String content;
    @SerializedName("createdAt")
    private Long createdAt;
    @SerializedName("gender")
    private Integer gender;
    @SerializedName("imageList")
    private List<Cover> imageList;
    private Boolean isHot;
    @SerializedName("likeCnt")
    private int likeCnt;
    @SerializedName("likeStatu")
    private Boolean likeStatu;
    private c localParam;
    @SerializedName("nickName")
    private String nickName;
    @SerializedName("replyedCommentId")
    private String replyedCommentId;
    @SerializedName("replyedNickName")
    private String replyedNickName;
    @SerializedName("replyedUid")
    private String replyedUid;
    @SerializedName("rootCommentId")
    private String rootCommentId;
    @SerializedName("subCommentCnt")
    private int subCommentCnt;
    @SerializedName("subComments")
    private List<CommentBean> subComments;
    @SerializedName("topicId")
    private String topicId;
    @SerializedName("topicType")
    private String topicType;
    @SerializedName("uid")
    private String uid;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public CommentBean(String str, String str2, String str3, Long l11, Integer num, int i11, Boolean bool, String str4, String str5, String str6, String str7, String str8, int i12, List<CommentBean> list, String str9, String str10, String str11, List<Cover> list2, Boolean bool2, c cVar) {
        this.avatarUrl = str;
        this.commentId = str2;
        this.content = str3;
        this.createdAt = l11;
        this.gender = num;
        this.likeCnt = i11;
        this.likeStatu = bool;
        this.nickName = str4;
        this.replyedCommentId = str5;
        this.replyedNickName = str6;
        this.replyedUid = str7;
        this.rootCommentId = str8;
        this.subCommentCnt = i12;
        this.subComments = list;
        this.topicId = str9;
        this.topicType = str10;
        this.uid = str11;
        this.imageList = list2;
        this.isHot = bool2;
        this.localParam = cVar;
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final String getContent() {
        return this.content;
    }

    public final Long getCreatedAt() {
        return this.createdAt;
    }

    public final Integer getGender() {
        return this.gender;
    }

    public final List<Cover> getImageList() {
        return this.imageList;
    }

    public int getItemType() {
        if (Intrinsics.c(this.isHot, Boolean.TRUE)) {
            return 4;
        }
        if (isSubComment()) {
            return 1;
        }
        return 0;
    }

    public final int getLikeCnt() {
        return this.likeCnt;
    }

    public final Boolean getLikeStatu() {
        return this.likeStatu;
    }

    public final c getLocalParam() {
        return this.localParam;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final String getReplyedCommentId() {
        return this.replyedCommentId;
    }

    public final String getReplyedNickName() {
        return this.replyedNickName;
    }

    public final String getReplyedUid() {
        return this.replyedUid;
    }

    public final String getRootCommentId() {
        return this.rootCommentId;
    }

    public final int getSubCommentCnt() {
        return this.subCommentCnt;
    }

    public final List<CommentBean> getSubComments() {
        return this.subComments;
    }

    public final String getTopicId() {
        return this.topicId;
    }

    public final String getTopicType() {
        return this.topicType;
    }

    public final String getUid() {
        return this.uid;
    }

    public final Boolean isHot() {
        return this.isHot;
    }

    public final boolean isSubComment() {
        c cVar;
        if (Intrinsics.c(this.rootCommentId, "0") || ((cVar = this.localParam) != null && (cVar == null || cVar.a()))) {
            return false;
        }
        return true;
    }

    public final void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public final void setCommentId(String str) {
        this.commentId = str;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setCreatedAt(Long l11) {
        this.createdAt = l11;
    }

    public final void setGender(Integer num) {
        this.gender = num;
    }

    public final void setHot(Boolean bool) {
        this.isHot = bool;
    }

    public final void setImageList(List<Cover> list) {
        this.imageList = list;
    }

    public final void setLikeCnt(int i11) {
        this.likeCnt = i11;
    }

    public final void setLikeStatu(Boolean bool) {
        this.likeStatu = bool;
    }

    public final void setLocalParam(c cVar) {
        this.localParam = cVar;
    }

    public final void setNickName(String str) {
        this.nickName = str;
    }

    public final void setReplyedCommentId(String str) {
        this.replyedCommentId = str;
    }

    public final void setReplyedNickName(String str) {
        this.replyedNickName = str;
    }

    public final void setReplyedUid(String str) {
        this.replyedUid = str;
    }

    public final void setRootCommentId(String str) {
        this.rootCommentId = str;
    }

    public final void setSubCommentCnt(int i11) {
        this.subCommentCnt = i11;
    }

    public final void setSubComments(List<CommentBean> list) {
        this.subComments = list;
    }

    public final void setTopicId(String str) {
        this.topicId = str;
    }

    public final void setTopicType(String str) {
        this.topicType = str;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ CommentBean(java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.Long r28, java.lang.Integer r29, int r30, java.lang.Boolean r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, java.lang.String r36, int r37, java.util.List r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, java.util.List r42, java.lang.Boolean r43, in.c r44, int r45, kotlin.jvm.internal.DefaultConstructorMarker r46) {
        /*
            r24 = this;
            r0 = r45
            r1 = r0 & 32
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r9 = r2
            goto L_0x000b
        L_0x0009:
            r9 = r30
        L_0x000b:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x0012
            r16 = r2
            goto L_0x0014
        L_0x0012:
            r16 = r37
        L_0x0014:
            r1 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x001e
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r22 = r1
            goto L_0x0020
        L_0x001e:
            r22 = r43
        L_0x0020:
            r1 = 524288(0x80000, float:7.34684E-40)
            r0 = r0 & r1
            if (r0 == 0) goto L_0x0029
            r0 = 0
            r23 = r0
            goto L_0x002b
        L_0x0029:
            r23 = r44
        L_0x002b:
            r3 = r24
            r4 = r25
            r5 = r26
            r6 = r27
            r7 = r28
            r8 = r29
            r10 = r31
            r11 = r32
            r12 = r33
            r13 = r34
            r14 = r35
            r15 = r36
            r17 = r38
            r18 = r39
            r19 = r40
            r20 = r41
            r21 = r42
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetailapi.bean.CommentBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.Long, java.lang.Integer, int, java.lang.Boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.util.List, java.lang.String, java.lang.String, java.lang.String, java.util.List, java.lang.Boolean, in.c, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
