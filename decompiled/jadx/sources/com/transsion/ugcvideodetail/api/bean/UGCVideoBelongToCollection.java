package com.transsion.ugcvideodetail.api.bean;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003JJ\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020\u0006HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006*"}, d2 = {"Lcom/transsion/ugcvideodetail/api/bean/UGCVideoBelongToCollection;", "Ljava/io/Serializable;", "collectionId", "", "collectionName", "videoNum", "", "position", "descImage", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDescImage;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDescImage;)V", "getCollectionId", "()Ljava/lang/String;", "setCollectionId", "(Ljava/lang/String;)V", "getCollectionName", "setCollectionName", "getVideoNum", "()Ljava/lang/Integer;", "setVideoNum", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getPosition", "setPosition", "getDescImage", "()Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDescImage;", "setDescImage", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDescImage;)V", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDescImage;)Lcom/transsion/ugcvideodetail/api/bean/UGCVideoBelongToCollection;", "equals", "", "other", "", "hashCode", "toString", "UGCVideoDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class UGCVideoBelongToCollection implements Serializable {
    private String collectionId;
    private String collectionName;
    private UGCVideoDescImage descImage;
    private Integer position;
    private Integer videoNum;

    public UGCVideoBelongToCollection() {
        this((String) null, (String) null, (Integer) null, (Integer) null, (UGCVideoDescImage) null, 31, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ UGCVideoBelongToCollection copy$default(UGCVideoBelongToCollection uGCVideoBelongToCollection, String str, String str2, Integer num, Integer num2, UGCVideoDescImage uGCVideoDescImage, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = uGCVideoBelongToCollection.collectionId;
        }
        if ((i11 & 2) != 0) {
            str2 = uGCVideoBelongToCollection.collectionName;
        }
        String str3 = str2;
        if ((i11 & 4) != 0) {
            num = uGCVideoBelongToCollection.videoNum;
        }
        Integer num3 = num;
        if ((i11 & 8) != 0) {
            num2 = uGCVideoBelongToCollection.position;
        }
        Integer num4 = num2;
        if ((i11 & 16) != 0) {
            uGCVideoDescImage = uGCVideoBelongToCollection.descImage;
        }
        return uGCVideoBelongToCollection.copy(str, str3, num3, num4, uGCVideoDescImage);
    }

    public final String component1() {
        return this.collectionId;
    }

    public final String component2() {
        return this.collectionName;
    }

    public final Integer component3() {
        return this.videoNum;
    }

    public final Integer component4() {
        return this.position;
    }

    public final UGCVideoDescImage component5() {
        return this.descImage;
    }

    public final UGCVideoBelongToCollection copy(String str, String str2, Integer num, Integer num2, UGCVideoDescImage uGCVideoDescImage) {
        return new UGCVideoBelongToCollection(str, str2, num, num2, uGCVideoDescImage);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UGCVideoBelongToCollection)) {
            return false;
        }
        UGCVideoBelongToCollection uGCVideoBelongToCollection = (UGCVideoBelongToCollection) obj;
        if (Intrinsics.c(this.collectionId, uGCVideoBelongToCollection.collectionId) && Intrinsics.c(this.collectionName, uGCVideoBelongToCollection.collectionName) && Intrinsics.c(this.videoNum, uGCVideoBelongToCollection.videoNum) && Intrinsics.c(this.position, uGCVideoBelongToCollection.position) && Intrinsics.c(this.descImage, uGCVideoBelongToCollection.descImage)) {
            return true;
        }
        return false;
    }

    public final String getCollectionId() {
        return this.collectionId;
    }

    public final String getCollectionName() {
        return this.collectionName;
    }

    public final UGCVideoDescImage getDescImage() {
        return this.descImage;
    }

    public final Integer getPosition() {
        return this.position;
    }

    public final Integer getVideoNum() {
        return this.videoNum;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        String str = this.collectionId;
        int i15 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i16 = i11 * 31;
        String str2 = this.collectionName;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i17 = (i16 + i12) * 31;
        Integer num = this.videoNum;
        if (num == null) {
            i13 = 0;
        } else {
            i13 = num.hashCode();
        }
        int i18 = (i17 + i13) * 31;
        Integer num2 = this.position;
        if (num2 == null) {
            i14 = 0;
        } else {
            i14 = num2.hashCode();
        }
        int i19 = (i18 + i14) * 31;
        UGCVideoDescImage uGCVideoDescImage = this.descImage;
        if (uGCVideoDescImage != null) {
            i15 = uGCVideoDescImage.hashCode();
        }
        return i19 + i15;
    }

    public final void setCollectionId(String str) {
        this.collectionId = str;
    }

    public final void setCollectionName(String str) {
        this.collectionName = str;
    }

    public final void setDescImage(UGCVideoDescImage uGCVideoDescImage) {
        this.descImage = uGCVideoDescImage;
    }

    public final void setPosition(Integer num) {
        this.position = num;
    }

    public final void setVideoNum(Integer num) {
        this.videoNum = num;
    }

    public String toString() {
        String str = this.collectionId;
        String str2 = this.collectionName;
        Integer num = this.videoNum;
        Integer num2 = this.position;
        UGCVideoDescImage uGCVideoDescImage = this.descImage;
        return "UGCVideoBelongToCollection(collectionId=" + str + ", collectionName=" + str2 + ", videoNum=" + num + ", position=" + num2 + ", descImage=" + uGCVideoDescImage + ")";
    }

    public UGCVideoBelongToCollection(String str, String str2, Integer num, Integer num2, UGCVideoDescImage uGCVideoDescImage) {
        this.collectionId = str;
        this.collectionName = str2;
        this.videoNum = num;
        this.position = num2;
        this.descImage = uGCVideoDescImage;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ UGCVideoBelongToCollection(java.lang.String r5, java.lang.String r6, java.lang.Integer r7, java.lang.Integer r8, com.transsion.ugcvideodetail.api.bean.UGCVideoDescImage r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
        /*
            r4 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L_0x0007
            r11 = r0
            goto L_0x0008
        L_0x0007:
            r11 = r5
        L_0x0008:
            r5 = r10 & 2
            if (r5 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r6
        L_0x000f:
            r5 = r10 & 4
            r6 = 0
            if (r5 == 0) goto L_0x0018
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
        L_0x0018:
            r2 = r7
            r5 = r10 & 8
            if (r5 == 0) goto L_0x0021
            java.lang.Integer r8 = java.lang.Integer.valueOf(r6)
        L_0x0021:
            r3 = r8
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0028
            r10 = r0
            goto L_0x0029
        L_0x0028:
            r10 = r9
        L_0x0029:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection.<init>(java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, com.transsion.ugcvideodetail.api.bean.UGCVideoDescImage, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
