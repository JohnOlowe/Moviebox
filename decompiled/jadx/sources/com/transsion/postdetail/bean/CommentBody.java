package com.transsion.postdetail.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B]\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jo\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R&\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010\u0011R \u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0011¨\u00061"}, d2 = {"Lcom/transsion/postdetail/bean/CommentBody;", "", "content", "", "rootCommentId", "replyedCommentId", "replyedUid", "topicId", "imageList", "", "bucket", "topicType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "getRootCommentId", "setRootCommentId", "getReplyedCommentId", "setReplyedCommentId", "getReplyedUid", "setReplyedUid", "getTopicId", "setTopicId", "getImageList", "()Ljava/util/List;", "setImageList", "(Ljava/util/List;)V", "getBucket", "setBucket", "getTopicType", "setTopicType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class CommentBody {
    @SerializedName("bucket")
    private String bucket;
    @SerializedName("content")
    private String content;
    @SerializedName("imageList")
    private List<String> imageList;
    @SerializedName("replyedCommentId")
    private String replyedCommentId;
    @SerializedName("replyedUid")
    private String replyedUid;
    @SerializedName("rootCommentId")
    private String rootCommentId;
    @SerializedName("topicId")
    private String topicId;
    @SerializedName("topicType")
    private String topicType;

    public CommentBody(String str, String str2, String str3, String str4, String str5, List<String> list, String str6, String str7) {
        this.content = str;
        this.rootCommentId = str2;
        this.replyedCommentId = str3;
        this.replyedUid = str4;
        this.topicId = str5;
        this.imageList = list;
        this.bucket = str6;
        this.topicType = str7;
    }

    public static /* synthetic */ CommentBody copy$default(CommentBody commentBody, String str, String str2, String str3, String str4, String str5, List list, String str6, String str7, int i11, Object obj) {
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        List list2;
        String str13;
        String str14;
        CommentBody commentBody2 = commentBody;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str8 = commentBody2.content;
        } else {
            str8 = str;
        }
        if ((i12 & 2) != 0) {
            str9 = commentBody2.rootCommentId;
        } else {
            str9 = str2;
        }
        if ((i12 & 4) != 0) {
            str10 = commentBody2.replyedCommentId;
        } else {
            str10 = str3;
        }
        if ((i12 & 8) != 0) {
            str11 = commentBody2.replyedUid;
        } else {
            str11 = str4;
        }
        if ((i12 & 16) != 0) {
            str12 = commentBody2.topicId;
        } else {
            str12 = str5;
        }
        if ((i12 & 32) != 0) {
            list2 = commentBody2.imageList;
        } else {
            list2 = list;
        }
        if ((i12 & 64) != 0) {
            str13 = commentBody2.bucket;
        } else {
            str13 = str6;
        }
        if ((i12 & 128) != 0) {
            str14 = commentBody2.topicType;
        } else {
            str14 = str7;
        }
        return commentBody.copy(str8, str9, str10, str11, str12, list2, str13, str14);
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

    public final List<String> component6() {
        return this.imageList;
    }

    public final String component7() {
        return this.bucket;
    }

    public final String component8() {
        return this.topicType;
    }

    public final CommentBody copy(String str, String str2, String str3, String str4, String str5, List<String> list, String str6, String str7) {
        return new CommentBody(str, str2, str3, str4, str5, list, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentBody)) {
            return false;
        }
        CommentBody commentBody = (CommentBody) obj;
        if (Intrinsics.c(this.content, commentBody.content) && Intrinsics.c(this.rootCommentId, commentBody.rootCommentId) && Intrinsics.c(this.replyedCommentId, commentBody.replyedCommentId) && Intrinsics.c(this.replyedUid, commentBody.replyedUid) && Intrinsics.c(this.topicId, commentBody.topicId) && Intrinsics.c(this.imageList, commentBody.imageList) && Intrinsics.c(this.bucket, commentBody.bucket) && Intrinsics.c(this.topicType, commentBody.topicType)) {
            return true;
        }
        return false;
    }

    public final String getBucket() {
        return this.bucket;
    }

    public final String getContent() {
        return this.content;
    }

    public final List<String> getImageList() {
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
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        String str = this.content;
        int i18 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i19 = i11 * 31;
        String str2 = this.rootCommentId;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i20 = (i19 + i12) * 31;
        String str3 = this.replyedCommentId;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i21 = (i20 + i13) * 31;
        String str4 = this.replyedUid;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i22 = (i21 + i14) * 31;
        String str5 = this.topicId;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i23 = (i22 + i15) * 31;
        List<String> list = this.imageList;
        if (list == null) {
            i16 = 0;
        } else {
            i16 = list.hashCode();
        }
        int i24 = (i23 + i16) * 31;
        String str6 = this.bucket;
        if (str6 == null) {
            i17 = 0;
        } else {
            i17 = str6.hashCode();
        }
        int i25 = (i24 + i17) * 31;
        String str7 = this.topicType;
        if (str7 != null) {
            i18 = str7.hashCode();
        }
        return i25 + i18;
    }

    public final void setBucket(String str) {
        this.bucket = str;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setImageList(List<String> list) {
        this.imageList = list;
    }

    public final void setReplyedCommentId(String str) {
        this.replyedCommentId = str;
    }

    public final void setReplyedUid(String str) {
        this.replyedUid = str;
    }

    public final void setRootCommentId(String str) {
        this.rootCommentId = str;
    }

    public final void setTopicId(String str) {
        this.topicId = str;
    }

    public final void setTopicType(String str) {
        this.topicType = str;
    }

    public String toString() {
        String str = this.content;
        String str2 = this.rootCommentId;
        String str3 = this.replyedCommentId;
        String str4 = this.replyedUid;
        String str5 = this.topicId;
        List<String> list = this.imageList;
        String str6 = this.bucket;
        String str7 = this.topicType;
        return "CommentBody(content=" + str + ", rootCommentId=" + str2 + ", replyedCommentId=" + str3 + ", replyedUid=" + str4 + ", topicId=" + str5 + ", imageList=" + list + ", bucket=" + str6 + ", topicType=" + str7 + ")";
    }
}
