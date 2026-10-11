package com.transsion.baselib.db.notification;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J[\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010'\u001a\u00020\u0003J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\t\u0010-\u001a\u00020\u0005HÖ\u0001J\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u0003R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R \u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R \u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014¨\u00063"}, d2 = {"Lcom/transsion/baselib/db/notification/PermanentMsgBean;", "Landroid/os/Parcelable;", "id", "", "deeplinkList", "", "desc", "imageList", "messageId", "style", "title", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()I", "setId", "(I)V", "getDeeplinkList", "()Ljava/lang/String;", "setDeeplinkList", "(Ljava/lang/String;)V", "getDesc", "setDesc", "getImageList", "setImageList", "getMessageId", "setMessageId", "getStyle", "setStyle", "getTitle", "setTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PermanentMsgBean implements Parcelable {
    public static final Parcelable.Creator<PermanentMsgBean> CREATOR = new a();
    private String deeplinkList;
    private String desc;

    /* renamed from: id  reason: collision with root package name */
    private int f52353id;
    private String imageList;
    private String messageId;
    private String style;
    private String title;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final PermanentMsgBean createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new PermanentMsgBean(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final PermanentMsgBean[] newArray(int i11) {
            return new PermanentMsgBean[i11];
        }
    }

    public PermanentMsgBean(int i11, String str, String str2, String str3, String str4, String str5, String str6) {
        this.f52353id = i11;
        this.deeplinkList = str;
        this.desc = str2;
        this.imageList = str3;
        this.messageId = str4;
        this.style = str5;
        this.title = str6;
    }

    public static /* synthetic */ PermanentMsgBean copy$default(PermanentMsgBean permanentMsgBean, int i11, String str, String str2, String str3, String str4, String str5, String str6, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = permanentMsgBean.f52353id;
        }
        if ((i12 & 2) != 0) {
            str = permanentMsgBean.deeplinkList;
        }
        String str7 = str;
        if ((i12 & 4) != 0) {
            str2 = permanentMsgBean.desc;
        }
        String str8 = str2;
        if ((i12 & 8) != 0) {
            str3 = permanentMsgBean.imageList;
        }
        String str9 = str3;
        if ((i12 & 16) != 0) {
            str4 = permanentMsgBean.messageId;
        }
        String str10 = str4;
        if ((i12 & 32) != 0) {
            str5 = permanentMsgBean.style;
        }
        String str11 = str5;
        if ((i12 & 64) != 0) {
            str6 = permanentMsgBean.title;
        }
        return permanentMsgBean.copy(i11, str7, str8, str9, str10, str11, str6);
    }

    public final int component1() {
        return this.f52353id;
    }

    public final String component2() {
        return this.deeplinkList;
    }

    public final String component3() {
        return this.desc;
    }

    public final String component4() {
        return this.imageList;
    }

    public final String component5() {
        return this.messageId;
    }

    public final String component6() {
        return this.style;
    }

    public final String component7() {
        return this.title;
    }

    public final PermanentMsgBean copy(int i11, String str, String str2, String str3, String str4, String str5, String str6) {
        return new PermanentMsgBean(i11, str, str2, str3, str4, str5, str6);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PermanentMsgBean)) {
            return false;
        }
        PermanentMsgBean permanentMsgBean = (PermanentMsgBean) obj;
        if (this.f52353id == permanentMsgBean.f52353id && Intrinsics.c(this.deeplinkList, permanentMsgBean.deeplinkList) && Intrinsics.c(this.desc, permanentMsgBean.desc) && Intrinsics.c(this.imageList, permanentMsgBean.imageList) && Intrinsics.c(this.messageId, permanentMsgBean.messageId) && Intrinsics.c(this.style, permanentMsgBean.style) && Intrinsics.c(this.title, permanentMsgBean.title)) {
            return true;
        }
        return false;
    }

    public final String getDeeplinkList() {
        return this.deeplinkList;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getId() {
        return this.f52353id;
    }

    public final String getImageList() {
        return this.imageList;
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final String getStyle() {
        return this.style;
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
        int i16 = this.f52353id * 31;
        String str = this.deeplinkList;
        int i17 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i18 = (i16 + i11) * 31;
        String str2 = this.desc;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i19 = (i18 + i12) * 31;
        String str3 = this.imageList;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i20 = (i19 + i13) * 31;
        String str4 = this.messageId;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i21 = (i20 + i14) * 31;
        String str5 = this.style;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i22 = (i21 + i15) * 31;
        String str6 = this.title;
        if (str6 != null) {
            i17 = str6.hashCode();
        }
        return i22 + i17;
    }

    public final void setDeeplinkList(String str) {
        this.deeplinkList = str;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setId(int i11) {
        this.f52353id = i11;
    }

    public final void setImageList(String str) {
        this.imageList = str;
    }

    public final void setMessageId(String str) {
        this.messageId = str;
    }

    public final void setStyle(String str) {
        this.style = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        int i11 = this.f52353id;
        String str = this.deeplinkList;
        String str2 = this.desc;
        String str3 = this.imageList;
        String str4 = this.messageId;
        String str5 = this.style;
        String str6 = this.title;
        return "PermanentMsgBean(id=" + i11 + ", deeplinkList=" + str + ", desc=" + str2 + ", imageList=" + str3 + ", messageId=" + str4 + ", style=" + str5 + ", title=" + str6 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeInt(this.f52353id);
        parcel.writeString(this.deeplinkList);
        parcel.writeString(this.desc);
        parcel.writeString(this.imageList);
        parcel.writeString(this.messageId);
        parcel.writeString(this.style);
        parcel.writeString(this.title);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PermanentMsgBean(int i11, String str, String str2, String str3, String str4, String str5, String str6, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i11, str, str2, str3, str4, str5, str6);
    }
}
