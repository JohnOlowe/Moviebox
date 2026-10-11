package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J>\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0006\u0010\u001c\u001a\u00020\u001dJ\u0013\u0010\u001e\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u001dHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001dR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u0005\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006("}, d2 = {"Lcom/transsion/moviedetailapi/bean/PlayListIcon;", "Landroid/os/Parcelable;", "color", "", "iconUrl", "isPic", "", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "getColor", "()Ljava/lang/String;", "setColor", "(Ljava/lang/String;)V", "getIconUrl", "setIconUrl", "()Ljava/lang/Boolean;", "setPic", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getName", "setName", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/transsion/moviedetailapi/bean/PlayListIcon;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "MovieDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PlayListIcon implements Parcelable {
    public static final Parcelable.Creator<PlayListIcon> CREATOR = new a();
    private String color;
    private String iconUrl;
    private Boolean isPic;
    private String name;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final PlayListIcon createFromParcel(Parcel parcel) {
            Boolean bool;
            boolean z10;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                if (parcel.readInt() != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                bool = Boolean.valueOf(z10);
            }
            return new PlayListIcon(readString, readString2, bool, parcel.readString());
        }

        /* renamed from: b */
        public final PlayListIcon[] newArray(int i11) {
            return new PlayListIcon[i11];
        }
    }

    public PlayListIcon(String str, String str2, Boolean bool, String str3) {
        this.color = str;
        this.iconUrl = str2;
        this.isPic = bool;
        this.name = str3;
    }

    public static /* synthetic */ PlayListIcon copy$default(PlayListIcon playListIcon, String str, String str2, Boolean bool, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = playListIcon.color;
        }
        if ((i11 & 2) != 0) {
            str2 = playListIcon.iconUrl;
        }
        if ((i11 & 4) != 0) {
            bool = playListIcon.isPic;
        }
        if ((i11 & 8) != 0) {
            str3 = playListIcon.name;
        }
        return playListIcon.copy(str, str2, bool, str3);
    }

    public final String component1() {
        return this.color;
    }

    public final String component2() {
        return this.iconUrl;
    }

    public final Boolean component3() {
        return this.isPic;
    }

    public final String component4() {
        return this.name;
    }

    public final PlayListIcon copy(String str, String str2, Boolean bool, String str3) {
        return new PlayListIcon(str, str2, bool, str3);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayListIcon)) {
            return false;
        }
        PlayListIcon playListIcon = (PlayListIcon) obj;
        if (Intrinsics.c(this.color, playListIcon.color) && Intrinsics.c(this.iconUrl, playListIcon.iconUrl) && Intrinsics.c(this.isPic, playListIcon.isPic) && Intrinsics.c(this.name, playListIcon.name)) {
            return true;
        }
        return false;
    }

    public final String getColor() {
        return this.color;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        String str = this.color;
        int i14 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i15 = i11 * 31;
        String str2 = this.iconUrl;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        Boolean bool = this.isPic;
        if (bool == null) {
            i13 = 0;
        } else {
            i13 = bool.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        String str3 = this.name;
        if (str3 != null) {
            i14 = str3.hashCode();
        }
        return i17 + i14;
    }

    public final Boolean isPic() {
        return this.isPic;
    }

    public final void setColor(String str) {
        this.color = str;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPic(Boolean bool) {
        this.isPic = bool;
    }

    public String toString() {
        String str = this.color;
        String str2 = this.iconUrl;
        Boolean bool = this.isPic;
        String str3 = this.name;
        return "PlayListIcon(color=" + str + ", iconUrl=" + str2 + ", isPic=" + bool + ", name=" + str3 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        boolean booleanValue;
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.color);
        parcel.writeString(this.iconUrl);
        Boolean bool = this.isPic;
        if (bool == null) {
            booleanValue = false;
        } else {
            parcel.writeInt(1);
            booleanValue = bool.booleanValue();
        }
        parcel.writeInt(booleanValue ? 1 : 0);
        parcel.writeString(this.name);
    }
}
