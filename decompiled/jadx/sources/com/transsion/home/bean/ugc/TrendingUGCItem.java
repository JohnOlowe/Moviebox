package com.transsion.home.bean.ugc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.OperateItem;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u001bHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006'"}, d2 = {"Lcom/transsion/home/bean/ugc/TrendingUGCItem;", "Landroid/os/Parcelable;", "style", "", "ugcVideo", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "operateItem", "Lcom/transsion/home/bean/OperateItem;", "<init>", "(Ljava/lang/String;Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;Lcom/transsion/home/bean/OperateItem;)V", "getStyle", "()Ljava/lang/String;", "setStyle", "(Ljava/lang/String;)V", "getUgcVideo", "()Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "setUgcVideo", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;)V", "getOperateItem", "()Lcom/transsion/home/bean/OperateItem;", "setOperateItem", "(Lcom/transsion/home/bean/OperateItem;)V", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TrendingUGCItem implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<TrendingUGCItem> CREATOR = new a();
    private OperateItem operateItem;
    private String style;
    private UGCVideo ugcVideo;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final TrendingUGCItem createFromParcel(Parcel parcel) {
            OperateItem operateItem;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            UGCVideo uGCVideo = (UGCVideo) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                operateItem = null;
            } else {
                operateItem = OperateItem.CREATOR.createFromParcel(parcel);
            }
            return new TrendingUGCItem(readString, uGCVideo, operateItem);
        }

        /* renamed from: b */
        public final TrendingUGCItem[] newArray(int i11) {
            return new TrendingUGCItem[i11];
        }
    }

    public TrendingUGCItem(String str, UGCVideo uGCVideo, OperateItem operateItem2) {
        this.style = str;
        this.ugcVideo = uGCVideo;
        this.operateItem = operateItem2;
    }

    public static /* synthetic */ TrendingUGCItem copy$default(TrendingUGCItem trendingUGCItem, String str, UGCVideo uGCVideo, OperateItem operateItem2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = trendingUGCItem.style;
        }
        if ((i11 & 2) != 0) {
            uGCVideo = trendingUGCItem.ugcVideo;
        }
        if ((i11 & 4) != 0) {
            operateItem2 = trendingUGCItem.operateItem;
        }
        return trendingUGCItem.copy(str, uGCVideo, operateItem2);
    }

    public final String component1() {
        return this.style;
    }

    public final UGCVideo component2() {
        return this.ugcVideo;
    }

    public final OperateItem component3() {
        return this.operateItem;
    }

    public final TrendingUGCItem copy(String str, UGCVideo uGCVideo, OperateItem operateItem2) {
        return new TrendingUGCItem(str, uGCVideo, operateItem2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrendingUGCItem)) {
            return false;
        }
        TrendingUGCItem trendingUGCItem = (TrendingUGCItem) obj;
        if (Intrinsics.c(this.style, trendingUGCItem.style) && Intrinsics.c(this.ugcVideo, trendingUGCItem.ugcVideo) && Intrinsics.c(this.operateItem, trendingUGCItem.operateItem)) {
            return true;
        }
        return false;
    }

    public final OperateItem getOperateItem() {
        return this.operateItem;
    }

    public final String getStyle() {
        return this.style;
    }

    public final UGCVideo getUgcVideo() {
        return this.ugcVideo;
    }

    public int hashCode() {
        int i11;
        int i12;
        String str = this.style;
        int i13 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i14 = i11 * 31;
        UGCVideo uGCVideo = this.ugcVideo;
        if (uGCVideo == null) {
            i12 = 0;
        } else {
            i12 = uGCVideo.hashCode();
        }
        int i15 = (i14 + i12) * 31;
        OperateItem operateItem2 = this.operateItem;
        if (operateItem2 != null) {
            i13 = operateItem2.hashCode();
        }
        return i15 + i13;
    }

    public final void setOperateItem(OperateItem operateItem2) {
        this.operateItem = operateItem2;
    }

    public final void setStyle(String str) {
        this.style = str;
    }

    public final void setUgcVideo(UGCVideo uGCVideo) {
        this.ugcVideo = uGCVideo;
    }

    public String toString() {
        String str = this.style;
        UGCVideo uGCVideo = this.ugcVideo;
        OperateItem operateItem2 = this.operateItem;
        return "TrendingUGCItem(style=" + str + ", ugcVideo=" + uGCVideo + ", operateItem=" + operateItem2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.style);
        parcel.writeSerializable(this.ugcVideo);
        OperateItem operateItem2 = this.operateItem;
        if (operateItem2 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        operateItem2.writeToParcel(parcel, i11);
    }
}
