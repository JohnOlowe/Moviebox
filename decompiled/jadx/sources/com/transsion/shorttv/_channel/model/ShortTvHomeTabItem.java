package com.transsion.shorttv._channel.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B[\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jl\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00102J\u0006\u00103\u001a\u00020\u0005J\u0013\u00104\u001a\u00020'2\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u00020\u0005HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001J\u0016\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u0005R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0010\"\u0004\b\u0019\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0010\"\u0004\b\u001d\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010!R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0010\"\u0004\b%\u0010\u0012R\u0011\u0010&\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b&\u0010(¨\u0006>"}, d2 = {"Lcom/transsion/shorttv/_channel/model/ShortTvHomeTabItem;", "Landroid/os/Parcelable;", "name", "", "tabId", "", "type", "url", "tabCode", "nameImage", "Lcom/transsion/shorttv/_channel/model/ShortTvNameImage;", "selectNameImage", "displayType", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/shorttv/_channel/model/ShortTvNameImage;Lcom/transsion/shorttv/_channel/model/ShortTvNameImage;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getTabId", "()Ljava/lang/Integer;", "setTabId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getType", "setType", "getUrl", "setUrl", "getTabCode", "setTabCode", "getNameImage", "()Lcom/transsion/shorttv/_channel/model/ShortTvNameImage;", "setNameImage", "(Lcom/transsion/shorttv/_channel/model/ShortTvNameImage;)V", "getSelectNameImage", "setSelectNameImage", "getDisplayType", "setDisplayType", "isOpenLandPage", "", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/shorttv/_channel/model/ShortTvNameImage;Lcom/transsion/shorttv/_channel/model/ShortTvNameImage;Ljava/lang/String;)Lcom/transsion/shorttv/_channel/model/ShortTvHomeTabItem;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ShortTvHomeTabItem implements Parcelable {
    public static final Parcelable.Creator<ShortTvHomeTabItem> CREATOR = new a();
    private String displayType;
    private String name;
    private ShortTvNameImage nameImage;
    private ShortTvNameImage selectNameImage;
    private String tabCode;
    private Integer tabId;
    private String type;
    private String url;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final ShortTvHomeTabItem createFromParcel(Parcel parcel) {
            Integer num;
            ShortTvNameImage shortTvNameImage;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            ShortTvNameImage shortTvNameImage2 = null;
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            if (parcel.readInt() == 0) {
                shortTvNameImage = null;
            } else {
                shortTvNameImage = ShortTvNameImage.CREATOR.createFromParcel(parcel);
            }
            ShortTvNameImage shortTvNameImage3 = shortTvNameImage;
            if (parcel.readInt() != 0) {
                shortTvNameImage2 = ShortTvNameImage.CREATOR.createFromParcel(parcel);
            }
            return new ShortTvHomeTabItem(readString, num, readString2, readString3, readString4, shortTvNameImage3, shortTvNameImage2, parcel.readString());
        }

        /* renamed from: b */
        public final ShortTvHomeTabItem[] newArray(int i11) {
            return new ShortTvHomeTabItem[i11];
        }
    }

    public ShortTvHomeTabItem(String str, Integer num, String str2, String str3, String str4, ShortTvNameImage shortTvNameImage, ShortTvNameImage shortTvNameImage2, String str5) {
        Intrinsics.h(str3, "url");
        this.name = str;
        this.tabId = num;
        this.type = str2;
        this.url = str3;
        this.tabCode = str4;
        this.nameImage = shortTvNameImage;
        this.selectNameImage = shortTvNameImage2;
        this.displayType = str5;
    }

    public static /* synthetic */ ShortTvHomeTabItem copy$default(ShortTvHomeTabItem shortTvHomeTabItem, String str, Integer num, String str2, String str3, String str4, ShortTvNameImage shortTvNameImage, ShortTvNameImage shortTvNameImage2, String str5, int i11, Object obj) {
        String str6;
        Integer num2;
        String str7;
        String str8;
        String str9;
        ShortTvNameImage shortTvNameImage3;
        ShortTvNameImage shortTvNameImage4;
        String str10;
        ShortTvHomeTabItem shortTvHomeTabItem2 = shortTvHomeTabItem;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str6 = shortTvHomeTabItem2.name;
        } else {
            str6 = str;
        }
        if ((i12 & 2) != 0) {
            num2 = shortTvHomeTabItem2.tabId;
        } else {
            num2 = num;
        }
        if ((i12 & 4) != 0) {
            str7 = shortTvHomeTabItem2.type;
        } else {
            str7 = str2;
        }
        if ((i12 & 8) != 0) {
            str8 = shortTvHomeTabItem2.url;
        } else {
            str8 = str3;
        }
        if ((i12 & 16) != 0) {
            str9 = shortTvHomeTabItem2.tabCode;
        } else {
            str9 = str4;
        }
        if ((i12 & 32) != 0) {
            shortTvNameImage3 = shortTvHomeTabItem2.nameImage;
        } else {
            shortTvNameImage3 = shortTvNameImage;
        }
        if ((i12 & 64) != 0) {
            shortTvNameImage4 = shortTvHomeTabItem2.selectNameImage;
        } else {
            shortTvNameImage4 = shortTvNameImage2;
        }
        if ((i12 & 128) != 0) {
            str10 = shortTvHomeTabItem2.displayType;
        } else {
            str10 = str5;
        }
        return shortTvHomeTabItem.copy(str6, num2, str7, str8, str9, shortTvNameImage3, shortTvNameImage4, str10);
    }

    public final String component1() {
        return this.name;
    }

    public final Integer component2() {
        return this.tabId;
    }

    public final String component3() {
        return this.type;
    }

    public final String component4() {
        return this.url;
    }

    public final String component5() {
        return this.tabCode;
    }

    public final ShortTvNameImage component6() {
        return this.nameImage;
    }

    public final ShortTvNameImage component7() {
        return this.selectNameImage;
    }

    public final String component8() {
        return this.displayType;
    }

    public final ShortTvHomeTabItem copy(String str, Integer num, String str2, String str3, String str4, ShortTvNameImage shortTvNameImage, ShortTvNameImage shortTvNameImage2, String str5) {
        Intrinsics.h(str3, "url");
        return new ShortTvHomeTabItem(str, num, str2, str3, str4, shortTvNameImage, shortTvNameImage2, str5);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortTvHomeTabItem)) {
            return false;
        }
        ShortTvHomeTabItem shortTvHomeTabItem = (ShortTvHomeTabItem) obj;
        if (Intrinsics.c(this.name, shortTvHomeTabItem.name) && Intrinsics.c(this.tabId, shortTvHomeTabItem.tabId) && Intrinsics.c(this.type, shortTvHomeTabItem.type) && Intrinsics.c(this.url, shortTvHomeTabItem.url) && Intrinsics.c(this.tabCode, shortTvHomeTabItem.tabCode) && Intrinsics.c(this.nameImage, shortTvHomeTabItem.nameImage) && Intrinsics.c(this.selectNameImage, shortTvHomeTabItem.selectNameImage) && Intrinsics.c(this.displayType, shortTvHomeTabItem.displayType)) {
            return true;
        }
        return false;
    }

    public final String getDisplayType() {
        return this.displayType;
    }

    public final String getName() {
        return this.name;
    }

    public final ShortTvNameImage getNameImage() {
        return this.nameImage;
    }

    public final ShortTvNameImage getSelectNameImage() {
        return this.selectNameImage;
    }

    public final String getTabCode() {
        return this.tabCode;
    }

    public final Integer getTabId() {
        return this.tabId;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        String str = this.name;
        int i17 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i18 = i11 * 31;
        Integer num = this.tabId;
        if (num == null) {
            i12 = 0;
        } else {
            i12 = num.hashCode();
        }
        int i19 = (i18 + i12) * 31;
        String str2 = this.type;
        if (str2 == null) {
            i13 = 0;
        } else {
            i13 = str2.hashCode();
        }
        int hashCode = (((i19 + i13) * 31) + this.url.hashCode()) * 31;
        String str3 = this.tabCode;
        if (str3 == null) {
            i14 = 0;
        } else {
            i14 = str3.hashCode();
        }
        int i20 = (hashCode + i14) * 31;
        ShortTvNameImage shortTvNameImage = this.nameImage;
        if (shortTvNameImage == null) {
            i15 = 0;
        } else {
            i15 = shortTvNameImage.hashCode();
        }
        int i21 = (i20 + i15) * 31;
        ShortTvNameImage shortTvNameImage2 = this.selectNameImage;
        if (shortTvNameImage2 == null) {
            i16 = 0;
        } else {
            i16 = shortTvNameImage2.hashCode();
        }
        int i22 = (i21 + i16) * 31;
        String str4 = this.displayType;
        if (str4 != null) {
            i17 = str4.hashCode();
        }
        return i22 + i17;
    }

    public final boolean isOpenLandPage() {
        return false;
    }

    public final void setDisplayType(String str) {
        this.displayType = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNameImage(ShortTvNameImage shortTvNameImage) {
        this.nameImage = shortTvNameImage;
    }

    public final void setSelectNameImage(ShortTvNameImage shortTvNameImage) {
        this.selectNameImage = shortTvNameImage;
    }

    public final void setTabCode(String str) {
        this.tabCode = str;
    }

    public final void setTabId(Integer num) {
        this.tabId = num;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setUrl(String str) {
        Intrinsics.h(str, "<set-?>");
        this.url = str;
    }

    public String toString() {
        String str = this.name;
        Integer num = this.tabId;
        String str2 = this.type;
        String str3 = this.url;
        String str4 = this.tabCode;
        ShortTvNameImage shortTvNameImage = this.nameImage;
        ShortTvNameImage shortTvNameImage2 = this.selectNameImage;
        String str5 = this.displayType;
        return "ShortTvHomeTabItem(name=" + str + ", tabId=" + num + ", type=" + str2 + ", url=" + str3 + ", tabCode=" + str4 + ", nameImage=" + shortTvNameImage + ", selectNameImage=" + shortTvNameImage2 + ", displayType=" + str5 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.name);
        Integer num = this.tabId;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.type);
        parcel.writeString(this.url);
        parcel.writeString(this.tabCode);
        ShortTvNameImage shortTvNameImage = this.nameImage;
        if (shortTvNameImage == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            shortTvNameImage.writeToParcel(parcel, i11);
        }
        ShortTvNameImage shortTvNameImage2 = this.selectNameImage;
        if (shortTvNameImage2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            shortTvNameImage2.writeToParcel(parcel, i11);
        }
        parcel.writeString(this.displayType);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ShortTvHomeTabItem(java.lang.String r13, java.lang.Integer r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, com.transsion.shorttv._channel.model.ShortTvNameImage r18, com.transsion.shorttv._channel.model.ShortTvNameImage r19, java.lang.String r20, int r21, kotlin.jvm.internal.DefaultConstructorMarker r22) {
        /*
            r12 = this;
            r0 = r21
            r1 = r0 & 32
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r9 = r2
            goto L_0x000b
        L_0x0009:
            r9 = r18
        L_0x000b:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0011
            r10 = r2
            goto L_0x0013
        L_0x0011:
            r10 = r19
        L_0x0013:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L_0x001b
            java.lang.String r0 = "SHORTTV"
            r11 = r0
            goto L_0x001d
        L_0x001b:
            r11 = r20
        L_0x001d:
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv._channel.model.ShortTvHomeTabItem.<init>(java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, com.transsion.shorttv._channel.model.ShortTvNameImage, com.transsion.shorttv._channel.model.ShortTvNameImage, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
