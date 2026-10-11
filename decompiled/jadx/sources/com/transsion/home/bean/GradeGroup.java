package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0015R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006!"}, d2 = {"Lcom/transsion/home/bean/GradeGroup;", "Landroid/os/Parcelable;", "title", "", "grades", "", "Lcom/transsion/home/bean/GradeItem;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getGrades", "()Ljava/util/List;", "setGrades", "(Ljava/util/List;)V", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class GradeGroup implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<GradeGroup> CREATOR = new a();
    private List<GradeItem> grades;
    private String title;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final GradeGroup createFromParcel(Parcel parcel) {
            Object obj;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            ArrayList arrayList = null;
            if (parcel.readInt() != 0) {
                int readInt = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    if (parcel.readInt() == 0) {
                        obj = null;
                    } else {
                        obj = GradeItem.CREATOR.createFromParcel(parcel);
                    }
                    arrayList2.add(obj);
                }
                arrayList = arrayList2;
            }
            return new GradeGroup(readString, arrayList);
        }

        /* renamed from: b */
        public final GradeGroup[] newArray(int i11) {
            return new GradeGroup[i11];
        }
    }

    public GradeGroup(String str, List<GradeItem> list) {
        this.title = str;
        this.grades = list;
    }

    public static /* synthetic */ GradeGroup copy$default(GradeGroup gradeGroup, String str, List<GradeItem> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = gradeGroup.title;
        }
        if ((i11 & 2) != 0) {
            list = gradeGroup.grades;
        }
        return gradeGroup.copy(str, list);
    }

    public final String component1() {
        return this.title;
    }

    public final List<GradeItem> component2() {
        return this.grades;
    }

    public final GradeGroup copy(String str, List<GradeItem> list) {
        return new GradeGroup(str, list);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GradeGroup)) {
            return false;
        }
        GradeGroup gradeGroup = (GradeGroup) obj;
        if (Intrinsics.c(this.title, gradeGroup.title) && Intrinsics.c(this.grades, gradeGroup.grades)) {
            return true;
        }
        return false;
    }

    public final List<GradeItem> getGrades() {
        return this.grades;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int i11;
        String str = this.title;
        int i12 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i13 = i11 * 31;
        List<GradeItem> list = this.grades;
        if (list != null) {
            i12 = list.hashCode();
        }
        return i13 + i12;
    }

    public final void setGrades(List<GradeItem> list) {
        this.grades = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        String str = this.title;
        List<GradeItem> list = this.grades;
        return "GradeGroup(title=" + str + ", grades=" + list + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.title);
        List<GradeItem> list = this.grades;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (GradeItem next : list) {
            if (next == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                next.writeToParcel(parcel, i11);
            }
        }
    }
}
