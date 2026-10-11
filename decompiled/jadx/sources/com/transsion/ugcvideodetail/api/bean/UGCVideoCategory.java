package com.transsion.ugcvideodetail.api.bean;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0014"}, d2 = {"Lcom/transsion/ugcvideodetail/api/bean/UGCVideoCategory;", "Ljava/io/Serializable;", "id", "", "<init>", "(Ljava/lang/Integer;)V", "getId", "()Ljava/lang/Integer;", "setId", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lcom/transsion/ugcvideodetail/api/bean/UGCVideoCategory;", "equals", "", "other", "", "hashCode", "toString", "", "UGCVideoDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class UGCVideoCategory implements Serializable {

    /* renamed from: id  reason: collision with root package name */
    private Integer f68145id;

    public UGCVideoCategory() {
        this((Integer) null, 1, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ UGCVideoCategory copy$default(UGCVideoCategory uGCVideoCategory, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = uGCVideoCategory.f68145id;
        }
        return uGCVideoCategory.copy(num);
    }

    public final Integer component1() {
        return this.f68145id;
    }

    public final UGCVideoCategory copy(Integer num) {
        return new UGCVideoCategory(num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof UGCVideoCategory) && Intrinsics.c(this.f68145id, ((UGCVideoCategory) obj).f68145id)) {
            return true;
        }
        return false;
    }

    public final Integer getId() {
        return this.f68145id;
    }

    public int hashCode() {
        Integer num = this.f68145id;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final void setId(Integer num) {
        this.f68145id = num;
    }

    public String toString() {
        Integer num = this.f68145id;
        return "UGCVideoCategory(id=" + num + ")";
    }

    public UGCVideoCategory(Integer num) {
        this.f68145id = num;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UGCVideoCategory(Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num);
    }
}
