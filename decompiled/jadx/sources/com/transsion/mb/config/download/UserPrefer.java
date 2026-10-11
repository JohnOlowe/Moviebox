package com.transsion.mb.config.download;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0003J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/transsion/mb/config/download/UserPrefer;", "Landroid/os/Parcelable;", "days", "", "options", "", "Lcom/transsion/mb/config/download/UserPreferOption;", "<init>", "(ILjava/util/List;)V", "getDays", "()I", "getOptions", "()Ljava/util/List;", "component1", "component2", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "config_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UserPrefer implements Parcelable {
    public static final Parcelable.Creator<UserPrefer> CREATOR = new a();
    private final int days;
    private final List<UserPreferOption> options;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final UserPrefer createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.h(parcel, "parcel");
            int readInt = parcel.readInt();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt2);
                for (int i11 = 0; i11 != readInt2; i11++) {
                    arrayList2.add(UserPreferOption.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new UserPrefer(readInt, arrayList);
        }

        /* renamed from: b */
        public final UserPrefer[] newArray(int i11) {
            return new UserPrefer[i11];
        }
    }

    public UserPrefer(int i11, List<UserPreferOption> list) {
        this.days = i11;
        this.options = list;
    }

    public static /* synthetic */ UserPrefer copy$default(UserPrefer userPrefer, int i11, List<UserPreferOption> list, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = userPrefer.days;
        }
        if ((i12 & 2) != 0) {
            list = userPrefer.options;
        }
        return userPrefer.copy(i11, list);
    }

    public final int component1() {
        return this.days;
    }

    public final List<UserPreferOption> component2() {
        return this.options;
    }

    public final UserPrefer copy(int i11, List<UserPreferOption> list) {
        return new UserPrefer(i11, list);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserPrefer)) {
            return false;
        }
        UserPrefer userPrefer = (UserPrefer) obj;
        if (this.days == userPrefer.days && Intrinsics.c(this.options, userPrefer.options)) {
            return true;
        }
        return false;
    }

    public final int getDays() {
        return this.days;
    }

    public final List<UserPreferOption> getOptions() {
        return this.options;
    }

    public int hashCode() {
        int i11;
        int i12 = this.days * 31;
        List<UserPreferOption> list = this.options;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        return i12 + i11;
    }

    public String toString() {
        return "UserPrefer(days=" + this.days + ", options=" + this.options + ')';
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeInt(this.days);
        List<UserPreferOption> list = this.options;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (UserPreferOption writeToParcel : list) {
            writeToParcel.writeToParcel(parcel, i11);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UserPrefer(int i11, List list, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i11, list);
    }
}
