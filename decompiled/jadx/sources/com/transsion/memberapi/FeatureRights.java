package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\fHÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\fR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/transsion/memberapi/FeatureRights;", "Landroid/os/Parcelable;", "rights", "", "Lcom/transsion/memberapi/MemberFeatureData;", "<init>", "(Ljava/util/List;)V", "getRights", "()Ljava/util/List;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class FeatureRights implements Parcelable {
    public static final Parcelable.Creator<FeatureRights> CREATOR = new a();
    private final List<MemberFeatureData> rights;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final FeatureRights createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.h(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList2.add(MemberFeatureData.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new FeatureRights(arrayList);
        }

        /* renamed from: b */
        public final FeatureRights[] newArray(int i11) {
            return new FeatureRights[i11];
        }
    }

    public FeatureRights(List<MemberFeatureData> list) {
        this.rights = list;
    }

    public static /* synthetic */ FeatureRights copy$default(FeatureRights featureRights, List<MemberFeatureData> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = featureRights.rights;
        }
        return featureRights.copy(list);
    }

    public final List<MemberFeatureData> component1() {
        return this.rights;
    }

    public final FeatureRights copy(List<MemberFeatureData> list) {
        return new FeatureRights(list);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof FeatureRights) && Intrinsics.c(this.rights, ((FeatureRights) obj).rights)) {
            return true;
        }
        return false;
    }

    public final List<MemberFeatureData> getRights() {
        return this.rights;
    }

    public int hashCode() {
        List<MemberFeatureData> list = this.rights;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        List<MemberFeatureData> list = this.rights;
        return "FeatureRights(rights=" + list + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        List<MemberFeatureData> list = this.rights;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (MemberFeatureData writeToParcel : list) {
            writeToParcel.writeToParcel(parcel, i11);
        }
    }
}
