package com.transsion.ad.ps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011JV\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010#J\u0006\u0010$\u001a\u00020\u0005J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020\u0005HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0005R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0006\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001e\u0010\b\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001e\u0010\t\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013¨\u00060"}, d2 = {"Lcom/transsion/ad/ps/model/SafeTag;", "Landroid/os/Parcelable;", "icon", "", "id", "", "isDeleted", "name", "priority", "type", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getIcon", "()Ljava/lang/String;", "setIcon", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/Integer;", "setId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "setDeleted", "getName", "setName", "getPriority", "setPriority", "getType", "setType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/transsion/ad/ps/model/SafeTag;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class SafeTag implements Parcelable {
    public static final Parcelable.Creator<SafeTag> CREATOR = new a();
    private String icon;

    /* renamed from: id  reason: collision with root package name */
    private Integer f51556id;
    private Integer isDeleted;
    private String name;
    private Integer priority;
    private Integer type;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final SafeTag createFromParcel(Parcel parcel) {
            Integer num;
            Integer num2;
            Integer num3;
            Integer num4;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                num2 = null;
            } else {
                num2 = Integer.valueOf(parcel.readInt());
            }
            String readString2 = parcel.readString();
            if (parcel.readInt() == 0) {
                num3 = null;
            } else {
                num3 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                num4 = null;
            } else {
                num4 = Integer.valueOf(parcel.readInt());
            }
            return new SafeTag(readString, num, num2, readString2, num3, num4);
        }

        /* renamed from: b */
        public final SafeTag[] newArray(int i11) {
            return new SafeTag[i11];
        }
    }

    public SafeTag(String str, Integer num, Integer num2, String str2, Integer num3, Integer num4) {
        this.icon = str;
        this.f51556id = num;
        this.isDeleted = num2;
        this.name = str2;
        this.priority = num3;
        this.type = num4;
    }

    public static /* synthetic */ SafeTag copy$default(SafeTag safeTag, String str, Integer num, Integer num2, String str2, Integer num3, Integer num4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = safeTag.icon;
        }
        if ((i11 & 2) != 0) {
            num = safeTag.f51556id;
        }
        Integer num5 = num;
        if ((i11 & 4) != 0) {
            num2 = safeTag.isDeleted;
        }
        Integer num6 = num2;
        if ((i11 & 8) != 0) {
            str2 = safeTag.name;
        }
        String str3 = str2;
        if ((i11 & 16) != 0) {
            num3 = safeTag.priority;
        }
        Integer num7 = num3;
        if ((i11 & 32) != 0) {
            num4 = safeTag.type;
        }
        return safeTag.copy(str, num5, num6, str3, num7, num4);
    }

    public final String component1() {
        return this.icon;
    }

    public final Integer component2() {
        return this.f51556id;
    }

    public final Integer component3() {
        return this.isDeleted;
    }

    public final String component4() {
        return this.name;
    }

    public final Integer component5() {
        return this.priority;
    }

    public final Integer component6() {
        return this.type;
    }

    public final SafeTag copy(String str, Integer num, Integer num2, String str2, Integer num3, Integer num4) {
        return new SafeTag(str, num, num2, str2, num3, num4);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SafeTag)) {
            return false;
        }
        SafeTag safeTag = (SafeTag) obj;
        if (Intrinsics.c(this.icon, safeTag.icon) && Intrinsics.c(this.f51556id, safeTag.f51556id) && Intrinsics.c(this.isDeleted, safeTag.isDeleted) && Intrinsics.c(this.name, safeTag.name) && Intrinsics.c(this.priority, safeTag.priority) && Intrinsics.c(this.type, safeTag.type)) {
            return true;
        }
        return false;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final Integer getId() {
        return this.f51556id;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getPriority() {
        return this.priority;
    }

    public final Integer getType() {
        return this.type;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        String str = this.icon;
        int i16 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i17 = i11 * 31;
        Integer num = this.f51556id;
        if (num == null) {
            i12 = 0;
        } else {
            i12 = num.hashCode();
        }
        int i18 = (i17 + i12) * 31;
        Integer num2 = this.isDeleted;
        if (num2 == null) {
            i13 = 0;
        } else {
            i13 = num2.hashCode();
        }
        int i19 = (i18 + i13) * 31;
        String str2 = this.name;
        if (str2 == null) {
            i14 = 0;
        } else {
            i14 = str2.hashCode();
        }
        int i20 = (i19 + i14) * 31;
        Integer num3 = this.priority;
        if (num3 == null) {
            i15 = 0;
        } else {
            i15 = num3.hashCode();
        }
        int i21 = (i20 + i15) * 31;
        Integer num4 = this.type;
        if (num4 != null) {
            i16 = num4.hashCode();
        }
        return i21 + i16;
    }

    public final Integer isDeleted() {
        return this.isDeleted;
    }

    public final void setDeleted(Integer num) {
        this.isDeleted = num;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setId(Integer num) {
        this.f51556id = num;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPriority(Integer num) {
        this.priority = num;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public String toString() {
        String str = this.icon;
        Integer num = this.f51556id;
        Integer num2 = this.isDeleted;
        String str2 = this.name;
        Integer num3 = this.priority;
        Integer num4 = this.type;
        return "SafeTag(icon=" + str + ", id=" + num + ", isDeleted=" + num2 + ", name=" + str2 + ", priority=" + num3 + ", type=" + num4 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.icon);
        Integer num = this.f51556id;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        Integer num2 = this.isDeleted;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        parcel.writeString(this.name);
        Integer num3 = this.priority;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num3.intValue());
        }
        Integer num4 = this.type;
        if (num4 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(num4.intValue());
    }
}
