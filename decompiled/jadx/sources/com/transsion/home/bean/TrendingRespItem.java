package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003J>\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\"J\u0006\u0010#\u001a\u00020\u0003J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0003R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u00060"}, d2 = {"Lcom/transsion/home/bean/TrendingRespItem;", "Landroid/os/Parcelable;", "type", "", "subject", "Lcom/transsion/moviedetailapi/bean/Subject;", "displayMeta", "Lcom/transsion/home/bean/DisplayMeta;", "content", "Lcom/transsion/ugcvideodetail/api/bean/UGCContent;", "<init>", "(Ljava/lang/Integer;Lcom/transsion/moviedetailapi/bean/Subject;Lcom/transsion/home/bean/DisplayMeta;Lcom/transsion/ugcvideodetail/api/bean/UGCContent;)V", "getType", "()Ljava/lang/Integer;", "setType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getSubject", "()Lcom/transsion/moviedetailapi/bean/Subject;", "setSubject", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "getDisplayMeta", "()Lcom/transsion/home/bean/DisplayMeta;", "setDisplayMeta", "(Lcom/transsion/home/bean/DisplayMeta;)V", "getContent", "()Lcom/transsion/ugcvideodetail/api/bean/UGCContent;", "setContent", "(Lcom/transsion/ugcvideodetail/api/bean/UGCContent;)V", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Lcom/transsion/moviedetailapi/bean/Subject;Lcom/transsion/home/bean/DisplayMeta;Lcom/transsion/ugcvideodetail/api/bean/UGCContent;)Lcom/transsion/home/bean/TrendingRespItem;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class TrendingRespItem implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<TrendingRespItem> CREATOR = new a();
    private UGCContent content;
    private DisplayMeta displayMeta;
    private Subject subject;
    private Integer type;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final TrendingRespItem createFromParcel(Parcel parcel) {
            Integer num;
            Intrinsics.h(parcel, "parcel");
            DisplayMeta displayMeta = null;
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            Subject subject = (Subject) parcel.readSerializable();
            if (parcel.readInt() != 0) {
                displayMeta = DisplayMeta.CREATOR.createFromParcel(parcel);
            }
            return new TrendingRespItem(num, subject, displayMeta, (UGCContent) parcel.readParcelable(TrendingRespItem.class.getClassLoader()));
        }

        /* renamed from: b */
        public final TrendingRespItem[] newArray(int i11) {
            return new TrendingRespItem[i11];
        }
    }

    public TrendingRespItem(Integer num, Subject subject2, DisplayMeta displayMeta2, UGCContent uGCContent) {
        this.type = num;
        this.subject = subject2;
        this.displayMeta = displayMeta2;
        this.content = uGCContent;
    }

    public static /* synthetic */ TrendingRespItem copy$default(TrendingRespItem trendingRespItem, Integer num, Subject subject2, DisplayMeta displayMeta2, UGCContent uGCContent, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = trendingRespItem.type;
        }
        if ((i11 & 2) != 0) {
            subject2 = trendingRespItem.subject;
        }
        if ((i11 & 4) != 0) {
            displayMeta2 = trendingRespItem.displayMeta;
        }
        if ((i11 & 8) != 0) {
            uGCContent = trendingRespItem.content;
        }
        return trendingRespItem.copy(num, subject2, displayMeta2, uGCContent);
    }

    public final Integer component1() {
        return this.type;
    }

    public final Subject component2() {
        return this.subject;
    }

    public final DisplayMeta component3() {
        return this.displayMeta;
    }

    public final UGCContent component4() {
        return this.content;
    }

    public final TrendingRespItem copy(Integer num, Subject subject2, DisplayMeta displayMeta2, UGCContent uGCContent) {
        return new TrendingRespItem(num, subject2, displayMeta2, uGCContent);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrendingRespItem)) {
            return false;
        }
        TrendingRespItem trendingRespItem = (TrendingRespItem) obj;
        if (Intrinsics.c(this.type, trendingRespItem.type) && Intrinsics.c(this.subject, trendingRespItem.subject) && Intrinsics.c(this.displayMeta, trendingRespItem.displayMeta) && Intrinsics.c(this.content, trendingRespItem.content)) {
            return true;
        }
        return false;
    }

    public final UGCContent getContent() {
        return this.content;
    }

    public final DisplayMeta getDisplayMeta() {
        return this.displayMeta;
    }

    public final Subject getSubject() {
        return this.subject;
    }

    public final Integer getType() {
        return this.type;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        Integer num = this.type;
        int i14 = 0;
        if (num == null) {
            i11 = 0;
        } else {
            i11 = num.hashCode();
        }
        int i15 = i11 * 31;
        Subject subject2 = this.subject;
        if (subject2 == null) {
            i12 = 0;
        } else {
            i12 = subject2.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        DisplayMeta displayMeta2 = this.displayMeta;
        if (displayMeta2 == null) {
            i13 = 0;
        } else {
            i13 = displayMeta2.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        UGCContent uGCContent = this.content;
        if (uGCContent != null) {
            i14 = uGCContent.hashCode();
        }
        return i17 + i14;
    }

    public final void setContent(UGCContent uGCContent) {
        this.content = uGCContent;
    }

    public final void setDisplayMeta(DisplayMeta displayMeta2) {
        this.displayMeta = displayMeta2;
    }

    public final void setSubject(Subject subject2) {
        this.subject = subject2;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public String toString() {
        Integer num = this.type;
        Subject subject2 = this.subject;
        DisplayMeta displayMeta2 = this.displayMeta;
        UGCContent uGCContent = this.content;
        return "TrendingRespItem(type=" + num + ", subject=" + subject2 + ", displayMeta=" + displayMeta2 + ", content=" + uGCContent + ")";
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
        parcel.writeSerializable(this.subject);
        DisplayMeta displayMeta2 = this.displayMeta;
        if (displayMeta2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            displayMeta2.writeToParcel(parcel, i11);
        }
        parcel.writeParcelable(this.content, i11);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TrendingRespItem(Integer num, Subject subject2, DisplayMeta displayMeta2, UGCContent uGCContent, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, subject2, displayMeta2, (i11 & 8) != 0 ? null : uGCContent);
    }
}
