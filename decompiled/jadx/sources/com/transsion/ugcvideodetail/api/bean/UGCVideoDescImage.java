package com.transsion.ugcvideodetail.api.bean;

import androidx.annotation.Keep;
import com.transsion.moviedetailapi.bean.Cover;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDescImage;", "Ljava/io/Serializable;", "previewImage", "Lcom/transsion/moviedetailapi/bean/Cover;", "originalImage", "<init>", "(Lcom/transsion/moviedetailapi/bean/Cover;Lcom/transsion/moviedetailapi/bean/Cover;)V", "getPreviewImage", "()Lcom/transsion/moviedetailapi/bean/Cover;", "setPreviewImage", "(Lcom/transsion/moviedetailapi/bean/Cover;)V", "getOriginalImage", "setOriginalImage", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "UGCVideoDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class UGCVideoDescImage implements Serializable {
    private Cover originalImage;
    private Cover previewImage;

    public UGCVideoDescImage() {
        this((Cover) null, (Cover) null, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ UGCVideoDescImage copy$default(UGCVideoDescImage uGCVideoDescImage, Cover cover, Cover cover2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            cover = uGCVideoDescImage.previewImage;
        }
        if ((i11 & 2) != 0) {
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
        return new UGCVideoDescImage(cover, cover2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UGCVideoDescImage)) {
            return false;
        }
        UGCVideoDescImage uGCVideoDescImage = (UGCVideoDescImage) obj;
        if (Intrinsics.c(this.previewImage, uGCVideoDescImage.previewImage) && Intrinsics.c(this.originalImage, uGCVideoDescImage.originalImage)) {
            return true;
        }
        return false;
    }

    public final Cover getOriginalImage() {
        return this.originalImage;
    }

    public final Cover getPreviewImage() {
        return this.previewImage;
    }

    public int hashCode() {
        int i11;
        Cover cover = this.previewImage;
        int i12 = 0;
        if (cover == null) {
            i11 = 0;
        } else {
            i11 = cover.hashCode();
        }
        int i13 = i11 * 31;
        Cover cover2 = this.originalImage;
        if (cover2 != null) {
            i12 = cover2.hashCode();
        }
        return i13 + i12;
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
        return "UGCVideoDescImage(previewImage=" + cover + ", originalImage=" + cover2 + ")";
    }

    public UGCVideoDescImage(Cover cover, Cover cover2) {
        this.previewImage = cover;
        this.originalImage = cover2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UGCVideoDescImage(Cover cover, Cover cover2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : cover, (i11 & 2) != 0 ? null : cover2);
    }
}
