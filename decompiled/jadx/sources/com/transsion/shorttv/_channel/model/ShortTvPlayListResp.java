package com.transsion.shorttv._channel.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.transsion.shorttv.bean.Pager;
import com.transsion.shorttv.bean.Staff;
import com.transsion.shorttv.bean.Subject;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BO\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\fHÆ\u0003Jb\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010,J\u0006\u0010-\u001a\u00020.J\u0013\u0010/\u001a\u00020\u00052\b\u00100\u001a\u0004\u0018\u000101HÖ\u0003J\t\u00102\u001a\u00020.HÖ\u0001J\t\u00103\u001a\u00020\fHÖ\u0001J\u0016\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020.R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\r\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"¨\u00069"}, d2 = {"Lcom/transsion/shorttv/_channel/model/ShortTvPlayListResp;", "Landroid/os/Parcelable;", "pager", "Lcom/transsion/shorttv/bean/Pager;", "showRank", "", "staffs", "", "Lcom/transsion/shorttv/bean/Staff;", "subjects", "Lcom/transsion/shorttv/bean/Subject;", "title", "", "ops", "<init>", "(Lcom/transsion/shorttv/bean/Pager;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getPager", "()Lcom/transsion/shorttv/bean/Pager;", "setPager", "(Lcom/transsion/shorttv/bean/Pager;)V", "getShowRank", "()Ljava/lang/Boolean;", "setShowRank", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getStaffs", "()Ljava/util/List;", "setStaffs", "(Ljava/util/List;)V", "getSubjects", "setSubjects", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getOps", "setOps", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lcom/transsion/shorttv/bean/Pager;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lcom/transsion/shorttv/_channel/model/ShortTvPlayListResp;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ShortTvPlayListResp implements Parcelable {
    public static final Parcelable.Creator<ShortTvPlayListResp> CREATOR = new a();
    private String ops;
    private Pager pager;
    private Boolean showRank;
    private List<? extends Staff> staffs;
    private List<? extends Subject> subjects;
    private String title;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final ShortTvPlayListResp createFromParcel(Parcel parcel) {
            Boolean bool;
            ArrayList arrayList;
            ArrayList arrayList2;
            boolean z10;
            Intrinsics.h(parcel, "parcel");
            Pager pager = (Pager) parcel.readSerializable();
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
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList3.add(parcel.readSerializable());
                }
                arrayList = arrayList3;
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int readInt2 = parcel.readInt();
                arrayList2 = new ArrayList(readInt2);
                for (int i12 = 0; i12 != readInt2; i12++) {
                    arrayList2.add(parcel.readSerializable());
                }
            }
            return new ShortTvPlayListResp(pager, bool, arrayList, arrayList2, parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final ShortTvPlayListResp[] newArray(int i11) {
            return new ShortTvPlayListResp[i11];
        }
    }

    public ShortTvPlayListResp(Pager pager2, Boolean bool, List<? extends Staff> list, List<? extends Subject> list2, String str, String str2) {
        this.pager = pager2;
        this.showRank = bool;
        this.staffs = list;
        this.subjects = list2;
        this.title = str;
        this.ops = str2;
    }

    public static /* synthetic */ ShortTvPlayListResp copy$default(ShortTvPlayListResp shortTvPlayListResp, Pager pager2, Boolean bool, List<? extends Staff> list, List<? extends Subject> list2, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            pager2 = shortTvPlayListResp.pager;
        }
        if ((i11 & 2) != 0) {
            bool = shortTvPlayListResp.showRank;
        }
        Boolean bool2 = bool;
        if ((i11 & 4) != 0) {
            list = shortTvPlayListResp.staffs;
        }
        List<? extends Staff> list3 = list;
        if ((i11 & 8) != 0) {
            list2 = shortTvPlayListResp.subjects;
        }
        List<? extends Subject> list4 = list2;
        if ((i11 & 16) != 0) {
            str = shortTvPlayListResp.title;
        }
        String str3 = str;
        if ((i11 & 32) != 0) {
            str2 = shortTvPlayListResp.ops;
        }
        return shortTvPlayListResp.copy(pager2, bool2, list3, list4, str3, str2);
    }

    public final Pager component1() {
        return this.pager;
    }

    public final Boolean component2() {
        return this.showRank;
    }

    public final List<Staff> component3() {
        return this.staffs;
    }

    public final List<Subject> component4() {
        return this.subjects;
    }

    public final String component5() {
        return this.title;
    }

    public final String component6() {
        return this.ops;
    }

    public final ShortTvPlayListResp copy(Pager pager2, Boolean bool, List<? extends Staff> list, List<? extends Subject> list2, String str, String str2) {
        return new ShortTvPlayListResp(pager2, bool, list, list2, str, str2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortTvPlayListResp)) {
            return false;
        }
        ShortTvPlayListResp shortTvPlayListResp = (ShortTvPlayListResp) obj;
        if (Intrinsics.c(this.pager, shortTvPlayListResp.pager) && Intrinsics.c(this.showRank, shortTvPlayListResp.showRank) && Intrinsics.c(this.staffs, shortTvPlayListResp.staffs) && Intrinsics.c(this.subjects, shortTvPlayListResp.subjects) && Intrinsics.c(this.title, shortTvPlayListResp.title) && Intrinsics.c(this.ops, shortTvPlayListResp.ops)) {
            return true;
        }
        return false;
    }

    public final String getOps() {
        return this.ops;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public final Boolean getShowRank() {
        return this.showRank;
    }

    public final List<Staff> getStaffs() {
        return this.staffs;
    }

    public final List<Subject> getSubjects() {
        return this.subjects;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        Pager pager2 = this.pager;
        int i16 = 0;
        if (pager2 == null) {
            i11 = 0;
        } else {
            i11 = pager2.hashCode();
        }
        int i17 = i11 * 31;
        Boolean bool = this.showRank;
        if (bool == null) {
            i12 = 0;
        } else {
            i12 = bool.hashCode();
        }
        int i18 = (i17 + i12) * 31;
        List<? extends Staff> list = this.staffs;
        if (list == null) {
            i13 = 0;
        } else {
            i13 = list.hashCode();
        }
        int i19 = (i18 + i13) * 31;
        List<? extends Subject> list2 = this.subjects;
        if (list2 == null) {
            i14 = 0;
        } else {
            i14 = list2.hashCode();
        }
        int i20 = (i19 + i14) * 31;
        String str = this.title;
        if (str == null) {
            i15 = 0;
        } else {
            i15 = str.hashCode();
        }
        int i21 = (i20 + i15) * 31;
        String str2 = this.ops;
        if (str2 != null) {
            i16 = str2.hashCode();
        }
        return i21 + i16;
    }

    public final void setOps(String str) {
        this.ops = str;
    }

    public final void setPager(Pager pager2) {
        this.pager = pager2;
    }

    public final void setShowRank(Boolean bool) {
        this.showRank = bool;
    }

    public final void setStaffs(List<? extends Staff> list) {
        this.staffs = list;
    }

    public final void setSubjects(List<? extends Subject> list) {
        this.subjects = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        Pager pager2 = this.pager;
        Boolean bool = this.showRank;
        List<? extends Staff> list = this.staffs;
        List<? extends Subject> list2 = this.subjects;
        String str = this.title;
        String str2 = this.ops;
        return "ShortTvPlayListResp(pager=" + pager2 + ", showRank=" + bool + ", staffs=" + list + ", subjects=" + list2 + ", title=" + str + ", ops=" + str2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeSerializable(this.pager);
        Boolean bool = this.showRank;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        List<? extends Staff> list = this.staffs;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (Serializable writeSerializable : list) {
                parcel.writeSerializable(writeSerializable);
            }
        }
        List<? extends Subject> list2 = this.subjects;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list2.size());
            for (Serializable writeSerializable2 : list2) {
                parcel.writeSerializable(writeSerializable2);
            }
        }
        parcel.writeString(this.title);
        parcel.writeString(this.ops);
    }
}
