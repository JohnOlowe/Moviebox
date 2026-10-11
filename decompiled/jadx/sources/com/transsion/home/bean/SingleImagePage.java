package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.transsion.moviedetailapi.bean.Image;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J9\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u001cHÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001cR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011¨\u0006("}, d2 = {"Lcom/transsion/home/bean/SingleImagePage;", "Landroid/os/Parcelable;", "image", "Lcom/transsion/moviedetailapi/bean/Image;", "content", "", "opItemId", "deepLink", "<init>", "(Lcom/transsion/moviedetailapi/bean/Image;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getImage", "()Lcom/transsion/moviedetailapi/bean/Image;", "setImage", "(Lcom/transsion/moviedetailapi/bean/Image;)V", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "getOpItemId", "setOpItemId", "getDeepLink", "setDeepLink", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class SingleImagePage implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<SingleImagePage> CREATOR = new a();
    private String content;
    private String deepLink;
    private Image image;
    private String opItemId;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final SingleImagePage createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new SingleImagePage((Image) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final SingleImagePage[] newArray(int i11) {
            return new SingleImagePage[i11];
        }
    }

    public SingleImagePage() {
        this((Image) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ SingleImagePage copy$default(SingleImagePage singleImagePage, Image image2, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            image2 = singleImagePage.image;
        }
        if ((i11 & 2) != 0) {
            str = singleImagePage.content;
        }
        if ((i11 & 4) != 0) {
            str2 = singleImagePage.opItemId;
        }
        if ((i11 & 8) != 0) {
            str3 = singleImagePage.deepLink;
        }
        return singleImagePage.copy(image2, str, str2, str3);
    }

    public final Image component1() {
        return this.image;
    }

    public final String component2() {
        return this.content;
    }

    public final String component3() {
        return this.opItemId;
    }

    public final String component4() {
        return this.deepLink;
    }

    public final SingleImagePage copy(Image image2, String str, String str2, String str3) {
        return new SingleImagePage(image2, str, str2, str3);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SingleImagePage)) {
            return false;
        }
        SingleImagePage singleImagePage = (SingleImagePage) obj;
        if (Intrinsics.c(this.image, singleImagePage.image) && Intrinsics.c(this.content, singleImagePage.content) && Intrinsics.c(this.opItemId, singleImagePage.opItemId) && Intrinsics.c(this.deepLink, singleImagePage.deepLink)) {
            return true;
        }
        return false;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final Image getImage() {
        return this.image;
    }

    public final String getOpItemId() {
        return this.opItemId;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        Image image2 = this.image;
        int i14 = 0;
        if (image2 == null) {
            i11 = 0;
        } else {
            i11 = image2.hashCode();
        }
        int i15 = i11 * 31;
        String str = this.content;
        if (str == null) {
            i12 = 0;
        } else {
            i12 = str.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        String str2 = this.opItemId;
        if (str2 == null) {
            i13 = 0;
        } else {
            i13 = str2.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        String str3 = this.deepLink;
        if (str3 != null) {
            i14 = str3.hashCode();
        }
        return i17 + i14;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setDeepLink(String str) {
        this.deepLink = str;
    }

    public final void setImage(Image image2) {
        this.image = image2;
    }

    public final void setOpItemId(String str) {
        this.opItemId = str;
    }

    public String toString() {
        Image image2 = this.image;
        String str = this.content;
        String str2 = this.opItemId;
        String str3 = this.deepLink;
        return "SingleImagePage(image=" + image2 + ", content=" + str + ", opItemId=" + str2 + ", deepLink=" + str3 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeSerializable(this.image);
        parcel.writeString(this.content);
        parcel.writeString(this.opItemId);
        parcel.writeString(this.deepLink);
    }

    public SingleImagePage(Image image2, String str, String str2, String str3) {
        this.image = image2;
        this.content = str;
        this.opItemId = str2;
        this.deepLink = str3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SingleImagePage(Image image2, String str, String str2, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : image2, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3);
    }
}
