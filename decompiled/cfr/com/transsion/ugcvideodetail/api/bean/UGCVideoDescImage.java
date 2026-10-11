/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import com.transsion.moviedetailapi.bean.Cover;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCVideoDescImage
implements Serializable {
    private Cover originalImage;
    private Cover previewImage;

    public UGCVideoDescImage() {
        this(null, null, 3, null);
    }

    public UGCVideoDescImage(Cover cover, Cover cover2) {
        this.previewImage = cover;
        this.originalImage = cover2;
    }

    public /* synthetic */ UGCVideoDescImage(Cover cover, Cover cover2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            cover = null;
        }
        if ((n8 &= 2) != 0) {
            cover2 = null;
        }
        this(cover, cover2);
    }

    public static /* synthetic */ UGCVideoDescImage copy$default(UGCVideoDescImage uGCVideoDescImage, Cover cover, Cover cover2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            cover = uGCVideoDescImage.previewImage;
        }
        if ((n8 &= 2) != 0) {
            cover2 = uGCVideoDescImage.originalImage;
        }
        return uGCVideoDescImage.copy(cover, cover2);
    }

    public final Cover component1() {
        return this.previewImage;
    }

    public final Cover component2() {
        return this.originalImage;
    }

    public final UGCVideoDescImage copy(Cover cover, Cover cover2) {
        UGCVideoDescImage uGCVideoDescImage = new UGCVideoDescImage(cover, cover2);
        return uGCVideoDescImage;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCVideoDescImage;
        if (!bl2) {
            return false;
        }
        object = (UGCVideoDescImage)object;
        Cover cover = this.previewImage;
        Cover cover2 = ((UGCVideoDescImage)object).previewImage;
        bl2 = Intrinsics.c(cover, cover2);
        if (!bl2) {
            return false;
        }
        cover = this.originalImage;
        object = ((UGCVideoDescImage)object).originalImage;
        boolean bl3 = Intrinsics.c(cover, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Cover getOriginalImage() {
        return this.originalImage;
    }

    public final Cover getPreviewImage() {
        return this.previewImage;
    }

    public int hashCode() {
        int n8;
        Cover cover = this.previewImage;
        int n9 = 0;
        if (cover == null) {
            n8 = 0;
            cover = null;
        } else {
            n8 = cover.hashCode();
        }
        n8 *= 31;
        Cover cover2 = this.originalImage;
        if (cover2 != null) {
            n9 = cover2.hashCode();
        }
        return n8 + n9;
    }

    public final void setOriginalImage(Cover cover) {
        this.originalImage = cover;
    }

    public final void setPreviewImage(Cover cover) {
        this.previewImage = cover;
    }

    public String toString() {
        Cover cover = this.previewImage;
        Cover cover2 = this.originalImage;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCVideoDescImage(previewImage=");
        stringBuilder.append(cover);
        stringBuilder.append(", originalImage=");
        stringBuilder.append(cover2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

