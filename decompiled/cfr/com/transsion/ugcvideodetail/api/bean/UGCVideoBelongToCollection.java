/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import com.transsion.ugcvideodetail.api.bean.UGCVideoDescImage;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCVideoBelongToCollection
implements Serializable {
    private String collectionId;
    private String collectionName;
    private UGCVideoDescImage descImage;
    private Integer position;
    private Integer videoNum;

    public UGCVideoBelongToCollection() {
        this(null, null, null, null, null, 31, null);
    }

    public UGCVideoBelongToCollection(String string2, String string3, Integer n8, Integer n9, UGCVideoDescImage uGCVideoDescImage) {
        this.collectionId = string2;
        this.collectionName = string3;
        this.videoNum = n8;
        this.position = n9;
        this.descImage = uGCVideoDescImage;
    }

    public /* synthetic */ UGCVideoBelongToCollection(String object, String object2, Integer object3, Integer n8, UGCVideoDescImage serializable, int n9, DefaultConstructorMarker object4) {
        UGCVideoDescImage uGCVideoDescImage;
        int n10 = n9 & 1;
        if (n10 != 0) {
            n10 = 0;
            object4 = null;
        } else {
            object4 = object;
        }
        int n11 = n9 & 2;
        Object object5 = n11 != 0 ? null : object2;
        n11 = n9 & 4;
        object2 = null;
        if (n11 != 0) {
            object3 = 0;
        }
        Integer n12 = object3;
        n11 = n9 & 8;
        if (n11 != 0) {
            n8 = 0;
        }
        Integer n13 = n8;
        n11 = n9 & 0x10;
        if (n11 != 0) {
            n9 = 0;
            uGCVideoDescImage = null;
        } else {
            uGCVideoDescImage = serializable;
        }
        object = this;
        object2 = object4;
        object3 = object5;
        n8 = n12;
        serializable = n13;
        this((String)object4, (String)object5, n12, n13, uGCVideoDescImage);
    }

    public static /* synthetic */ UGCVideoBelongToCollection copy$default(UGCVideoBelongToCollection uGCVideoBelongToCollection, String string2, String object, Integer object2, Integer object3, UGCVideoDescImage serializable, int n8, Object object4) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = uGCVideoBelongToCollection.collectionId;
        }
        if ((n9 = n8 & 2) != 0) {
            object = uGCVideoBelongToCollection.collectionName;
        }
        object4 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            object2 = uGCVideoBelongToCollection.videoNum;
        }
        Integer n11 = object2;
        n10 = n8 & 8;
        if (n10 != 0) {
            object3 = uGCVideoBelongToCollection.position;
        }
        Integer n12 = object3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            serializable = uGCVideoBelongToCollection.descImage;
        }
        UGCVideoDescImage uGCVideoDescImage = serializable;
        object = uGCVideoBelongToCollection;
        object2 = string2;
        object3 = object4;
        serializable = n11;
        object4 = uGCVideoDescImage;
        return uGCVideoBelongToCollection.copy(string2, (String)object3, n11, n12, uGCVideoDescImage);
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

    public final UGCVideoBelongToCollection copy(String string2, String string3, Integer n8, Integer n9, UGCVideoDescImage uGCVideoDescImage) {
        UGCVideoBelongToCollection uGCVideoBelongToCollection = new UGCVideoBelongToCollection(string2, string3, n8, n9, uGCVideoDescImage);
        return uGCVideoBelongToCollection;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCVideoBelongToCollection;
        if (!bl2) {
            return false;
        }
        object = (UGCVideoBelongToCollection)object;
        Object object2 = this.collectionId;
        Object object3 = ((UGCVideoBelongToCollection)object).collectionId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.collectionName;
        object3 = ((UGCVideoBelongToCollection)object).collectionName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.videoNum;
        object3 = ((UGCVideoBelongToCollection)object).videoNum;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.position;
        object3 = ((UGCVideoBelongToCollection)object).position;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.descImage;
        object = ((UGCVideoBelongToCollection)object).descImage;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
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
        int n8;
        int n9;
        String string2 = this.collectionId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.collectionName;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.videoNum;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.position;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.descImage;
        if (object != null) {
            n10 = ((UGCVideoDescImage)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setCollectionId(String string2) {
        this.collectionId = string2;
    }

    public final void setCollectionName(String string2) {
        this.collectionName = string2;
    }

    public final void setDescImage(UGCVideoDescImage uGCVideoDescImage) {
        this.descImage = uGCVideoDescImage;
    }

    public final void setPosition(Integer n8) {
        this.position = n8;
    }

    public final void setVideoNum(Integer n8) {
        this.videoNum = n8;
    }

    public String toString() {
        String string2 = this.collectionId;
        String string3 = this.collectionName;
        Integer n8 = this.videoNum;
        Integer n9 = this.position;
        UGCVideoDescImage uGCVideoDescImage = this.descImage;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCVideoBelongToCollection(collectionId=");
        stringBuilder.append(string2);
        stringBuilder.append(", collectionName=");
        stringBuilder.append(string3);
        stringBuilder.append(", videoNum=");
        stringBuilder.append(n8);
        stringBuilder.append(", position=");
        stringBuilder.append(n9);
        stringBuilder.append(", descImage=");
        stringBuilder.append(uGCVideoDescImage);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

