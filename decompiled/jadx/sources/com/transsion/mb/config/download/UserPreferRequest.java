package com.transsion.mb.config.download;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\fHÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/transsion/mb/config/download/UserPreferRequest;", "Landroid/os/Parcelable;", "ids", "", "", "<init>", "(Ljava/util/List;)V", "getIds", "()Ljava/util/List;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "config_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UserPreferRequest implements Parcelable {
    public static final Parcelable.Creator<UserPreferRequest> CREATOR = new a();
    private final List<String> ids;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final UserPreferRequest createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new UserPreferRequest(parcel.createStringArrayList());
        }

        /* renamed from: b */
        public final UserPreferRequest[] newArray(int i11) {
            return new UserPreferRequest[i11];
        }
    }

    public UserPreferRequest(List<String> list) {
        Intrinsics.h(list, "ids");
        this.ids = list;
    }

    public static /* synthetic */ UserPreferRequest copy$default(UserPreferRequest userPreferRequest, List<String> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = userPreferRequest.ids;
        }
        return userPreferRequest.copy(list);
    }

    public final List<String> component1() {
        return this.ids;
    }

    public final UserPreferRequest copy(List<String> list) {
        Intrinsics.h(list, "ids");
        return new UserPreferRequest(list);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof UserPreferRequest) && Intrinsics.c(this.ids, ((UserPreferRequest) obj).ids)) {
            return true;
        }
        return false;
    }

    public final List<String> getIds() {
        return this.ids;
    }

    public int hashCode() {
        return this.ids.hashCode();
    }

    public String toString() {
        return "UserPreferRequest(ids=" + this.ids + ')';
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeStringList(this.ids);
    }
}
