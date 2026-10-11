/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import com.transsion.moviedetailapi.bean.CommentBean$a;
import in.c;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n6.a;

public final class CommentBean
implements Serializable,
a {
    public static final CommentBean$a Companion;
    public static final int VIEW_TYPE_COMMENT = 0;
    public static final int VIEW_TYPE_COMMENT_HOT = 4;
    public static final int VIEW_TYPE_COMMENT_SUB = 1;
    public static final int VIEW_TYPE_COMMENT_SUB_MORE = 2;
    public static final int VIEW_TYPE_UNKNOWN = 3;
    private String avatarUrl;
    private String commentId;
    private String content;
    private Long createdAt;
    private Integer gender;
    private List imageList;
    private Boolean isHot;
    private int likeCnt;
    private Boolean likeStatu;
    private c localParam;
    private String nickName;
    private String replyedCommentId;
    private String replyedNickName;
    private String replyedUid;
    private String rootCommentId;
    private int subCommentCnt;
    private List subComments;
    private String topicId;
    private String topicType;
    private String uid;

    static {
        CommentBean$a commentBean$a;
        Companion = commentBean$a = new CommentBean$a(null);
    }

    public CommentBean(String string2, String string3, String string4, Long l8, Integer n8, int n9, Boolean bl, String string5, String string6, String string7, String string8, String string9, int n10, List list2, String string10, String string11, String string12, List list3, Boolean bl2, c c9) {
        this.avatarUrl = string2;
        this.commentId = string3;
        this.content = string4;
        this.createdAt = l8;
        this.gender = n8;
        this.likeCnt = n9;
        this.likeStatu = bl;
        this.nickName = string5;
        this.replyedCommentId = string6;
        this.replyedNickName = string7;
        this.replyedUid = string8;
        this.rootCommentId = string9;
        this.subCommentCnt = n10;
        this.subComments = list2;
        this.topicId = string10;
        this.topicType = string11;
        this.uid = string12;
        this.imageList = list3;
        this.isHot = bl2;
        this.localParam = c9;
    }

    public /* synthetic */ CommentBean(String string2, String string3, String string4, Long l8, Integer n8, int n9, Boolean bl, String string5, String string6, String string7, String string8, String string9, int n10, List list2, String string10, String string11, String string12, List list3, Boolean bl2, c c9, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        c c10;
        Boolean bl3;
        int n12 = n11;
        int n13 = n11 & 0x20;
        int n14 = n13 != 0 ? 0 : n9;
        n13 = n12 & 0x1000;
        int n15 = n13 != 0 ? 0 : n10;
        n13 = 0x40000 & n12;
        Boolean bl4 = n13 != 0 ? (bl3 = Boolean.FALSE) : bl2;
        n13 = 524288;
        if ((n12 &= n13) != 0) {
            n12 = 0;
            c10 = null;
        } else {
            c10 = c9;
        }
        this(string2, string3, string4, l8, n8, n14, bl, string5, string6, string7, string8, string9, n15, list2, string10, string11, string12, list3, bl4, c10);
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

    public final List getImageList() {
        return this.imageList;
    }

    public int getItemType() {
        Boolean bl = this.isHot;
        Boolean bl2 = Boolean.TRUE;
        int n8 = Intrinsics.c(bl, bl2);
        if (n8 != 0) {
            n8 = 4;
        } else {
            n8 = this.isSubComment() ? 1 : 0;
            if (n8 != 0) {
                n8 = 1;
            } else {
                n8 = 0;
                bl = null;
            }
        }
        return n8;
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

    public final List getSubComments() {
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
        Object object = this.rootCommentId;
        String string2 = "0";
        boolean bl = Intrinsics.c(object, string2);
        if (!bl && ((object = this.localParam) == null || object != null && !(bl = ((c)object).a()))) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    public final void setAvatarUrl(String string2) {
        this.avatarUrl = string2;
    }

    public final void setCommentId(String string2) {
        this.commentId = string2;
    }

    public final void setContent(String string2) {
        this.content = string2;
    }

    public final void setCreatedAt(Long l8) {
        this.createdAt = l8;
    }

    public final void setGender(Integer n8) {
        this.gender = n8;
    }

    public final void setHot(Boolean bl) {
        this.isHot = bl;
    }

    public final void setImageList(List list2) {
        this.imageList = list2;
    }

    public final void setLikeCnt(int n8) {
        this.likeCnt = n8;
    }

    public final void setLikeStatu(Boolean bl) {
        this.likeStatu = bl;
    }

    public final void setLocalParam(c c9) {
        this.localParam = c9;
    }

    public final void setNickName(String string2) {
        this.nickName = string2;
    }

    public final void setReplyedCommentId(String string2) {
        this.replyedCommentId = string2;
    }

    public final void setReplyedNickName(String string2) {
        this.replyedNickName = string2;
    }

    public final void setReplyedUid(String string2) {
        this.replyedUid = string2;
    }

    public final void setRootCommentId(String string2) {
        this.rootCommentId = string2;
    }

    public final void setSubCommentCnt(int n8) {
        this.subCommentCnt = n8;
    }

    public final void setSubComments(List list2) {
        this.subComments = list2;
    }

    public final void setTopicId(String string2) {
        this.topicId = string2;
    }

    public final void setTopicType(String string2) {
        this.topicType = string2;
    }

    public final void setUid(String string2) {
        this.uid = string2;
    }
}

