package com.transsion.shorttv_pugc.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003JJ\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\f\"\u0004\b\u0019\u0010\u000e¨\u0006("}, d2 = {"Lcom/transsion/shorttv_pugc/bean/SubjectDl;", "Ljava/io/Serializable;", "resourceId", "", "url", "size", "", "sourceUrl", "postId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "getResourceId", "()Ljava/lang/String;", "setResourceId", "(Ljava/lang/String;)V", "getUrl", "setUrl", "getSize", "()Ljava/lang/Long;", "setSize", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getSourceUrl", "setSourceUrl", "getPostId", "setPostId", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/transsion/shorttv_pugc/bean/SubjectDl;", "equals", "", "other", "", "hashCode", "", "toString", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SubjectDl implements Serializable {
    @SerializedName("postId")
    private String postId;
    @SerializedName("id")
    private String resourceId;
    @SerializedName("size")
    private Long size;
    @SerializedName("sourceUrl")
    private String sourceUrl;
    @SerializedName("url")
    private String url;

    public SubjectDl(String str, String str2, Long l11, String str3, String str4) {
        this.resourceId = str;
        this.url = str2;
        this.size = l11;
        this.sourceUrl = str3;
        this.postId = str4;
    }

    public static /* synthetic */ SubjectDl copy$default(SubjectDl subjectDl, String str, String str2, Long l11, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = subjectDl.resourceId;
        }
        if ((i11 & 2) != 0) {
            str2 = subjectDl.url;
        }
        String str5 = str2;
        if ((i11 & 4) != 0) {
            l11 = subjectDl.size;
        }
        Long l12 = l11;
        if ((i11 & 8) != 0) {
            str3 = subjectDl.sourceUrl;
        }
        String str6 = str3;
        if ((i11 & 16) != 0) {
            str4 = subjectDl.postId;
        }
        return subjectDl.copy(str, str5, l12, str6, str4);
    }

    public final String component1() {
        return this.resourceId;
    }

    public final String component2() {
        return this.url;
    }

    public final Long component3() {
        return this.size;
    }

    public final String component4() {
        return this.sourceUrl;
    }

    public final String component5() {
        return this.postId;
    }

    public final SubjectDl copy(String str, String str2, Long l11, String str3, String str4) {
        return new SubjectDl(str, str2, l11, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubjectDl)) {
            return false;
        }
        SubjectDl subjectDl = (SubjectDl) obj;
        if (Intrinsics.c(this.resourceId, subjectDl.resourceId) && Intrinsics.c(this.url, subjectDl.url) && Intrinsics.c(this.size, subjectDl.size) && Intrinsics.c(this.sourceUrl, subjectDl.sourceUrl) && Intrinsics.c(this.postId, subjectDl.postId)) {
            return true;
        }
        return false;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final Long getSize() {
        return this.size;
    }

    public final String getSourceUrl() {
        return this.sourceUrl;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        String str = this.resourceId;
        int i15 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i16 = i11 * 31;
        String str2 = this.url;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i17 = (i16 + i12) * 31;
        Long l11 = this.size;
        if (l11 == null) {
            i13 = 0;
        } else {
            i13 = l11.hashCode();
        }
        int i18 = (i17 + i13) * 31;
        String str3 = this.sourceUrl;
        if (str3 == null) {
            i14 = 0;
        } else {
            i14 = str3.hashCode();
        }
        int i19 = (i18 + i14) * 31;
        String str4 = this.postId;
        if (str4 != null) {
            i15 = str4.hashCode();
        }
        return i19 + i15;
    }

    public final void setPostId(String str) {
        this.postId = str;
    }

    public final void setResourceId(String str) {
        this.resourceId = str;
    }

    public final void setSize(Long l11) {
        this.size = l11;
    }

    public final void setSourceUrl(String str) {
        this.sourceUrl = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        String str = this.resourceId;
        String str2 = this.url;
        Long l11 = this.size;
        String str3 = this.sourceUrl;
        String str4 = this.postId;
        return "SubjectDl(resourceId=" + str + ", url=" + str2 + ", size=" + l11 + ", sourceUrl=" + str3 + ", postId=" + str4 + ")";
    }
}
