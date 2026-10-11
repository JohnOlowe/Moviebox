/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class CommentBody {
    private String bucket;
    private String content;
    private List imageList;
    private String replyedCommentId;
    private String replyedUid;
    private String rootCommentId;
    private String topicId;
    private String topicType;

    public CommentBody(String string2, String string3, String string4, String string5, String string6, List list2, String string7, String string8) {
        this.content = string2;
        this.rootCommentId = string3;
        this.replyedCommentId = string4;
        this.replyedUid = string5;
        this.topicId = string6;
        this.imageList = list2;
        this.bucket = string7;
        this.topicType = string8;
    }

    public static /* synthetic */ CommentBody copy$default(CommentBody commentBody, String string2, String string3, String string4, String string5, String string6, List list2, String string7, String string8, int n8, Object object) {
        CommentBody commentBody2 = commentBody;
        int n9 = n8;
        int n10 = n8 & 1;
        String string9 = n10 != 0 ? commentBody.content : string2;
        int n11 = n9 & 2;
        String string10 = n11 != 0 ? commentBody2.rootCommentId : string3;
        int n12 = n9 & 4;
        String string11 = n12 != 0 ? commentBody2.replyedCommentId : string4;
        int n13 = n9 & 8;
        String string12 = n13 != 0 ? commentBody2.replyedUid : string5;
        int n14 = n9 & 0x10;
        String string13 = n14 != 0 ? commentBody2.topicId : string6;
        int n15 = n9 & 0x20;
        List list3 = n15 != 0 ? commentBody2.imageList : list2;
        int n16 = n9 & 0x40;
        String string14 = n16 != 0 ? commentBody2.bucket : string7;
        String string15 = (n9 &= 0x80) != 0 ? commentBody2.topicType : string8;
        string2 = string9;
        string3 = string10;
        string4 = string11;
        string5 = string12;
        string6 = string13;
        list2 = list3;
        string7 = string14;
        string8 = string15;
        return commentBody.copy(string9, string10, string11, string12, string13, list3, string14, string15);
    }

    public final String component1() {
        return this.content;
    }

    public final String component2() {
        return this.rootCommentId;
    }

    public final String component3() {
        return this.replyedCommentId;
    }

    public final String component4() {
        return this.replyedUid;
    }

    public final String component5() {
        return this.topicId;
    }

    public final List component6() {
        return this.imageList;
    }

    public final String component7() {
        return this.bucket;
    }

    public final String component8() {
        return this.topicType;
    }

    public final CommentBody copy(String string2, String string3, String string4, String string5, String string6, List list2, String string7, String string8) {
        CommentBody commentBody = new CommentBody(string2, string3, string4, string5, string6, list2, string7, string8);
        return commentBody;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof CommentBody;
        if (!bl2) {
            return false;
        }
        object = (CommentBody)object;
        Object object2 = this.content;
        Object object3 = ((CommentBody)object).content;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.rootCommentId;
        object3 = ((CommentBody)object).rootCommentId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.replyedCommentId;
        object3 = ((CommentBody)object).replyedCommentId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.replyedUid;
        object3 = ((CommentBody)object).replyedUid;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.topicId;
        object3 = ((CommentBody)object).topicId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.imageList;
        object3 = ((CommentBody)object).imageList;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.bucket;
        object3 = ((CommentBody)object).bucket;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.topicType;
        object = ((CommentBody)object).topicType;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getBucket() {
        return this.bucket;
    }

    public final String getContent() {
        return this.content;
    }

    public final List getImageList() {
        return this.imageList;
    }

    public final String getReplyedCommentId() {
        return this.replyedCommentId;
    }

    public final String getReplyedUid() {
        return this.replyedUid;
    }

    public final String getRootCommentId() {
        return this.rootCommentId;
    }

    public final String getTopicId() {
        return this.topicId;
    }

    public final String getTopicType() {
        return this.topicType;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.content;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.rootCommentId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.replyedCommentId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.replyedUid;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.topicId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.imageList;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.bucket;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.topicType;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setBucket(String string2) {
        this.bucket = string2;
    }

    public final void setContent(String string2) {
        this.content = string2;
    }

    public final void setImageList(List list2) {
        this.imageList = list2;
    }

    public final void setReplyedCommentId(String string2) {
        this.replyedCommentId = string2;
    }

    public final void setReplyedUid(String string2) {
        this.replyedUid = string2;
    }

    public final void setRootCommentId(String string2) {
        this.rootCommentId = string2;
    }

    public final void setTopicId(String string2) {
        this.topicId = string2;
    }

    public final void setTopicType(String string2) {
        this.topicType = string2;
    }

    public String toString() {
        String string2 = this.content;
        String string3 = this.rootCommentId;
        String string4 = this.replyedCommentId;
        String string5 = this.replyedUid;
        String string6 = this.topicId;
        List list2 = this.imageList;
        String string7 = this.bucket;
        String string8 = this.topicType;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CommentBody(content=");
        stringBuilder.append(string2);
        stringBuilder.append(", rootCommentId=");
        stringBuilder.append(string3);
        stringBuilder.append(", replyedCommentId=");
        stringBuilder.append(string4);
        stringBuilder.append(", replyedUid=");
        stringBuilder.append(string5);
        stringBuilder.append(", topicId=");
        stringBuilder.append(string6);
        stringBuilder.append(", imageList=");
        stringBuilder.append(list2);
        stringBuilder.append(", bucket=");
        stringBuilder.append(string7);
        stringBuilder.append(", topicType=");
        stringBuilder.append(string8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

