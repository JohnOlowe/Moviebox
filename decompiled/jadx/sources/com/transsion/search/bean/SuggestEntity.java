package com.transsion.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003JJ\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010)J\u0006\u0010*\u001a\u00020\u0003J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0003J\t\u0010/\u001a\u00020\u0003HÖ\u0001J\t\u00100\u001a\u00020\u0005HÖ\u0001J\u0016\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u0003R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u00066"}, d2 = {"Lcom/transsion/search/bean/SuggestEntity;", "Landroid/os/Parcelable;", "type", "", "word", "", "verticalRank", "Lcom/transsion/search/bean/VerticalRank;", "subject", "Lcom/transsion/moviedetailapi/bean/Subject;", "staff", "Lcom/transsion/moviedetailapi/bean/Staff;", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/transsion/search/bean/VerticalRank;Lcom/transsion/moviedetailapi/bean/Subject;Lcom/transsion/moviedetailapi/bean/Staff;)V", "getType", "()Ljava/lang/Integer;", "setType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getWord", "()Ljava/lang/String;", "setWord", "(Ljava/lang/String;)V", "getVerticalRank", "()Lcom/transsion/search/bean/VerticalRank;", "setVerticalRank", "(Lcom/transsion/search/bean/VerticalRank;)V", "getSubject", "()Lcom/transsion/moviedetailapi/bean/Subject;", "setSubject", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "getStaff", "()Lcom/transsion/moviedetailapi/bean/Staff;", "setStaff", "(Lcom/transsion/moviedetailapi/bean/Staff;)V", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/transsion/search/bean/VerticalRank;Lcom/transsion/moviedetailapi/bean/Subject;Lcom/transsion/moviedetailapi/bean/Staff;)Lcom/transsion/search/bean/SuggestEntity;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class SuggestEntity implements Parcelable {
    public static final Parcelable.Creator<SuggestEntity> CREATOR = new a();
    private Staff staff;
    private Subject subject;
    private Integer type;
    private VerticalRank verticalRank;
    private String word;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final SuggestEntity createFromParcel(Parcel parcel) {
            Integer num;
            Intrinsics.h(parcel, "parcel");
            VerticalRank verticalRank = null;
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            String readString = parcel.readString();
            if (parcel.readInt() != 0) {
                verticalRank = VerticalRank.CREATOR.createFromParcel(parcel);
            }
            return new SuggestEntity(num, readString, verticalRank, (Subject) parcel.readSerializable(), (Staff) parcel.readSerializable());
        }

        /* renamed from: b */
        public final SuggestEntity[] newArray(int i11) {
            return new SuggestEntity[i11];
        }
    }

    public SuggestEntity(Integer num, String str, VerticalRank verticalRank2, Subject subject2, Staff staff2) {
        this.type = num;
        this.word = str;
        this.verticalRank = verticalRank2;
        this.subject = subject2;
        this.staff = staff2;
    }

    public static /* synthetic */ SuggestEntity copy$default(SuggestEntity suggestEntity, Integer num, String str, VerticalRank verticalRank2, Subject subject2, Staff staff2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = suggestEntity.type;
        }
        if ((i11 & 2) != 0) {
            str = suggestEntity.word;
        }
        String str2 = str;
        if ((i11 & 4) != 0) {
            verticalRank2 = suggestEntity.verticalRank;
        }
        VerticalRank verticalRank3 = verticalRank2;
        if ((i11 & 8) != 0) {
            subject2 = suggestEntity.subject;
        }
        Subject subject3 = subject2;
        if ((i11 & 16) != 0) {
            staff2 = suggestEntity.staff;
        }
        return suggestEntity.copy(num, str2, verticalRank3, subject3, staff2);
    }

    public final Integer component1() {
        return this.type;
    }

    public final String component2() {
        return this.word;
    }

    public final VerticalRank component3() {
        return this.verticalRank;
    }

    public final Subject component4() {
        return this.subject;
    }

    public final Staff component5() {
        return this.staff;
    }

    public final SuggestEntity copy(Integer num, String str, VerticalRank verticalRank2, Subject subject2, Staff staff2) {
        return new SuggestEntity(num, str, verticalRank2, subject2, staff2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuggestEntity)) {
            return false;
        }
        SuggestEntity suggestEntity = (SuggestEntity) obj;
        if (Intrinsics.c(this.type, suggestEntity.type) && Intrinsics.c(this.word, suggestEntity.word) && Intrinsics.c(this.verticalRank, suggestEntity.verticalRank) && Intrinsics.c(this.subject, suggestEntity.subject) && Intrinsics.c(this.staff, suggestEntity.staff)) {
            return true;
        }
        return false;
    }

    public final Staff getStaff() {
        return this.staff;
    }

    public final Subject getSubject() {
        return this.subject;
    }

    public final Integer getType() {
        return this.type;
    }

    public final VerticalRank getVerticalRank() {
        return this.verticalRank;
    }

    public final String getWord() {
        return this.word;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        Integer num = this.type;
        int i15 = 0;
        if (num == null) {
            i11 = 0;
        } else {
            i11 = num.hashCode();
        }
        int i16 = i11 * 31;
        String str = this.word;
        if (str == null) {
            i12 = 0;
        } else {
            i12 = str.hashCode();
        }
        int i17 = (i16 + i12) * 31;
        VerticalRank verticalRank2 = this.verticalRank;
        if (verticalRank2 == null) {
            i13 = 0;
        } else {
            i13 = verticalRank2.hashCode();
        }
        int i18 = (i17 + i13) * 31;
        Subject subject2 = this.subject;
        if (subject2 == null) {
            i14 = 0;
        } else {
            i14 = subject2.hashCode();
        }
        int i19 = (i18 + i14) * 31;
        Staff staff2 = this.staff;
        if (staff2 != null) {
            i15 = staff2.hashCode();
        }
        return i19 + i15;
    }

    public final void setStaff(Staff staff2) {
        this.staff = staff2;
    }

    public final void setSubject(Subject subject2) {
        this.subject = subject2;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setVerticalRank(VerticalRank verticalRank2) {
        this.verticalRank = verticalRank2;
    }

    public final void setWord(String str) {
        this.word = str;
    }

    public String toString() {
        Integer num = this.type;
        String str = this.word;
        VerticalRank verticalRank2 = this.verticalRank;
        Subject subject2 = this.subject;
        Staff staff2 = this.staff;
        return "SuggestEntity(type=" + num + ", word=" + str + ", verticalRank=" + verticalRank2 + ", subject=" + subject2 + ", staff=" + staff2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        Integer num = this.type;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.word);
        VerticalRank verticalRank2 = this.verticalRank;
        if (verticalRank2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            verticalRank2.writeToParcel(parcel, i11);
        }
        parcel.writeSerializable(this.subject);
        parcel.writeSerializable(this.staff);
    }
}
