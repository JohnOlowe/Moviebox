package com.transsion.ad.monopoly.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\fHÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\fR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/transsion/ad/monopoly/model/CtxAttributeConfig;", "Landroid/os/Parcelable;", "attrs", "", "", "<init>", "(Ljava/util/List;)V", "getAttrs", "()Ljava/util/List;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class CtxAttributeConfig implements Parcelable {
    public static final Parcelable.Creator<CtxAttributeConfig> CREATOR = new a();
    private final List<String> attrs;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final CtxAttributeConfig createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new CtxAttributeConfig(parcel.createStringArrayList());
        }

        /* renamed from: b */
        public final CtxAttributeConfig[] newArray(int i11) {
            return new CtxAttributeConfig[i11];
        }
    }

    public CtxAttributeConfig() {
        this((List) null, 1, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ CtxAttributeConfig copy$default(CtxAttributeConfig ctxAttributeConfig, List<String> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = ctxAttributeConfig.attrs;
        }
        return ctxAttributeConfig.copy(list);
    }

    public final List<String> component1() {
        return this.attrs;
    }

    public final CtxAttributeConfig copy(List<String> list) {
        return new CtxAttributeConfig(list);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof CtxAttributeConfig) && Intrinsics.c(this.attrs, ((CtxAttributeConfig) obj).attrs)) {
            return true;
        }
        return false;
    }

    public final List<String> getAttrs() {
        return this.attrs;
    }

    public int hashCode() {
        List<String> list = this.attrs;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        List<String> list = this.attrs;
        return "CtxAttributeConfig(attrs=" + list + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeStringList(this.attrs);
    }

    public CtxAttributeConfig(List<String> list) {
        this.attrs = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CtxAttributeConfig(List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list);
    }
}
