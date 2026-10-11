package com.transsion.moviedetailapi.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/transsion/moviedetailapi/bean/StaffType;", "Ljava/io/Serializable;", "id", "", "name", "", "<init>", "(ILjava/lang/String;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "MovieDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class StaffType implements Serializable {
    @SerializedName("id")

    /* renamed from: id  reason: collision with root package name */
    private final int f1990id;
    @SerializedName("name")
    private final String name;

    public StaffType(int i11, String str) {
        this.f1990id = i11;
        this.name = str;
    }

    public static /* synthetic */ StaffType copy$default(StaffType staffType, int i11, String str, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = staffType.f1990id;
        }
        if ((i12 & 2) != 0) {
            str = staffType.name;
        }
        return staffType.copy(i11, str);
    }

    public final int component1() {
        return this.f1990id;
    }

    public final String component2() {
        return this.name;
    }

    public final StaffType copy(int i11, String str) {
        return new StaffType(i11, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StaffType)) {
            return false;
        }
        StaffType staffType = (StaffType) obj;
        if (this.f1990id == staffType.f1990id && Intrinsics.c(this.name, staffType.name)) {
            return true;
        }
        return false;
    }

    public final int getId() {
        return this.f1990id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int i11;
        int i12 = this.f1990id * 31;
        String str = this.name;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        return i12 + i11;
    }

    public String toString() {
        int i11 = this.f1990id;
        String str = this.name;
        return "StaffType(id=" + i11 + ", name=" + str + ")";
    }
}
