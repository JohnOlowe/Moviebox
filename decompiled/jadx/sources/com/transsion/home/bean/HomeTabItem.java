package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.transsion.home.p000enum.BottomTabType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b-\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bg\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010(Jx\u00107\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u00108J\u0006\u00109\u001a\u00020\u0005J\u0013\u0010:\u001a\u00020\u000e2\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u00020\u0005HÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001J\u0016\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u0005R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0012\"\u0004\b\u001b\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0012\"\u0004\b\u001f\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0012\"\u0004\b'\u0010\u0014R\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0010\n\u0002\u0010+\u001a\u0004\b\r\u0010(\"\u0004\b)\u0010*R\u0011\u0010,\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006D"}, d2 = {"Lcom/transsion/home/bean/HomeTabItem;", "Landroid/os/Parcelable;", "name", "", "tabId", "", "type", "url", "tabCode", "nameImage", "Lcom/transsion/home/bean/NameImage;", "selectNameImage", "displayType", "isEducationTab", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/home/bean/NameImage;Lcom/transsion/home/bean/NameImage;Ljava/lang/String;Ljava/lang/Boolean;)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getTabId", "()Ljava/lang/Integer;", "setTabId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getType", "setType", "getUrl", "setUrl", "getTabCode", "setTabCode", "getNameImage", "()Lcom/transsion/home/bean/NameImage;", "setNameImage", "(Lcom/transsion/home/bean/NameImage;)V", "getSelectNameImage", "setSelectNameImage", "getDisplayType", "setDisplayType", "()Ljava/lang/Boolean;", "setEducationTab", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "isOpenLandPage", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/home/bean/NameImage;Lcom/transsion/home/bean/NameImage;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/transsion/home/bean/HomeTabItem;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class HomeTabItem implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<HomeTabItem> CREATOR = new a();
    private String displayType;
    private Boolean isEducationTab;
    private String name;
    private NameImage nameImage;
    private NameImage selectNameImage;
    private String tabCode;
    private Integer tabId;
    private String type;
    private String url;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final HomeTabItem createFromParcel(Parcel parcel) {
            Integer num;
            NameImage nameImage;
            NameImage nameImage2;
            Boolean bool;
            boolean z10;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            if (parcel.readInt() == 0) {
                nameImage = null;
            } else {
                nameImage = NameImage.CREATOR.createFromParcel(parcel);
            }
            NameImage nameImage3 = nameImage;
            if (parcel.readInt() == 0) {
                nameImage2 = null;
            } else {
                nameImage2 = NameImage.CREATOR.createFromParcel(parcel);
            }
            NameImage nameImage4 = nameImage2;
            String readString5 = parcel.readString();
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
            return new HomeTabItem(readString, num, readString2, readString3, readString4, nameImage3, nameImage4, readString5, bool);
        }

        /* renamed from: b */
        public final HomeTabItem[] newArray(int i11) {
            return new HomeTabItem[i11];
        }
    }

    public HomeTabItem(String str, Integer num, String str2, String str3, String str4, NameImage nameImage2, NameImage nameImage3, String str5, Boolean bool) {
        Intrinsics.h(str3, "url");
        this.name = str;
        this.tabId = num;
        this.type = str2;
        this.url = str3;
        this.tabCode = str4;
        this.nameImage = nameImage2;
        this.selectNameImage = nameImage3;
        this.displayType = str5;
        this.isEducationTab = bool;
    }

    public static /* synthetic */ HomeTabItem copy$default(HomeTabItem homeTabItem, String str, Integer num, String str2, String str3, String str4, NameImage nameImage2, NameImage nameImage3, String str5, Boolean bool, int i11, Object obj) {
        String str6;
        Integer num2;
        String str7;
        String str8;
        String str9;
        NameImage nameImage4;
        NameImage nameImage5;
        String str10;
        Boolean bool2;
        HomeTabItem homeTabItem2 = homeTabItem;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str6 = homeTabItem2.name;
        } else {
            str6 = str;
        }
        if ((i12 & 2) != 0) {
            num2 = homeTabItem2.tabId;
        } else {
            num2 = num;
        }
        if ((i12 & 4) != 0) {
            str7 = homeTabItem2.type;
        } else {
            str7 = str2;
        }
        if ((i12 & 8) != 0) {
            str8 = homeTabItem2.url;
        } else {
            str8 = str3;
        }
        if ((i12 & 16) != 0) {
            str9 = homeTabItem2.tabCode;
        } else {
            str9 = str4;
        }
        if ((i12 & 32) != 0) {
            nameImage4 = homeTabItem2.nameImage;
        } else {
            nameImage4 = nameImage2;
        }
        if ((i12 & 64) != 0) {
            nameImage5 = homeTabItem2.selectNameImage;
        } else {
            nameImage5 = nameImage3;
        }
        if ((i12 & 128) != 0) {
            str10 = homeTabItem2.displayType;
        } else {
            str10 = str5;
        }
        if ((i12 & 256) != 0) {
            bool2 = homeTabItem2.isEducationTab;
        } else {
            bool2 = bool;
        }
        return homeTabItem.copy(str6, num2, str7, str8, str9, nameImage4, nameImage5, str10, bool2);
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

    public final NameImage component6() {
        return this.nameImage;
    }

    public final NameImage component7() {
        return this.selectNameImage;
    }

    public final String component8() {
        return this.displayType;
    }

    public final Boolean component9() {
        return this.isEducationTab;
    }

    public final HomeTabItem copy(String str, Integer num, String str2, String str3, String str4, NameImage nameImage2, NameImage nameImage3, String str5, Boolean bool) {
        Intrinsics.h(str3, "url");
        return new HomeTabItem(str, num, str2, str3, str4, nameImage2, nameImage3, str5, bool);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeTabItem)) {
            return false;
        }
        HomeTabItem homeTabItem = (HomeTabItem) obj;
        if (Intrinsics.c(this.name, homeTabItem.name) && Intrinsics.c(this.tabId, homeTabItem.tabId) && Intrinsics.c(this.type, homeTabItem.type) && Intrinsics.c(this.url, homeTabItem.url) && Intrinsics.c(this.tabCode, homeTabItem.tabCode) && Intrinsics.c(this.nameImage, homeTabItem.nameImage) && Intrinsics.c(this.selectNameImage, homeTabItem.selectNameImage) && Intrinsics.c(this.displayType, homeTabItem.displayType) && Intrinsics.c(this.isEducationTab, homeTabItem.isEducationTab)) {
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

    public final NameImage getNameImage() {
        return this.nameImage;
    }

    public final NameImage getSelectNameImage() {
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
        int i17;
        String str = this.name;
        int i18 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i19 = i11 * 31;
        Integer num = this.tabId;
        if (num == null) {
            i12 = 0;
        } else {
            i12 = num.hashCode();
        }
        int i20 = (i19 + i12) * 31;
        String str2 = this.type;
        if (str2 == null) {
            i13 = 0;
        } else {
            i13 = str2.hashCode();
        }
        int hashCode = (((i20 + i13) * 31) + this.url.hashCode()) * 31;
        String str3 = this.tabCode;
        if (str3 == null) {
            i14 = 0;
        } else {
            i14 = str3.hashCode();
        }
        int i21 = (hashCode + i14) * 31;
        NameImage nameImage2 = this.nameImage;
        if (nameImage2 == null) {
            i15 = 0;
        } else {
            i15 = nameImage2.hashCode();
        }
        int i22 = (i21 + i15) * 31;
        NameImage nameImage3 = this.selectNameImage;
        if (nameImage3 == null) {
            i16 = 0;
        } else {
            i16 = nameImage3.hashCode();
        }
        int i23 = (i22 + i16) * 31;
        String str4 = this.displayType;
        if (str4 == null) {
            i17 = 0;
        } else {
            i17 = str4.hashCode();
        }
        int i24 = (i23 + i17) * 31;
        Boolean bool = this.isEducationTab;
        if (bool != null) {
            i18 = bool.hashCode();
        }
        return i24 + i18;
    }

    public final Boolean isEducationTab() {
        return this.isEducationTab;
    }

    public final boolean isOpenLandPage() {
        if (!Intrinsics.c(this.displayType, BottomTabType.TAB_OPEN_TYPE_LAND_PAGE) || this.url.length() <= 0) {
            return false;
        }
        return true;
    }

    public final void setDisplayType(String str) {
        this.displayType = str;
    }

    public final void setEducationTab(Boolean bool) {
        this.isEducationTab = bool;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNameImage(NameImage nameImage2) {
        this.nameImage = nameImage2;
    }

    public final void setSelectNameImage(NameImage nameImage2) {
        this.selectNameImage = nameImage2;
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
        NameImage nameImage2 = this.nameImage;
        NameImage nameImage3 = this.selectNameImage;
        String str5 = this.displayType;
        Boolean bool = this.isEducationTab;
        return "HomeTabItem(name=" + str + ", tabId=" + num + ", type=" + str2 + ", url=" + str3 + ", tabCode=" + str4 + ", nameImage=" + nameImage2 + ", selectNameImage=" + nameImage3 + ", displayType=" + str5 + ", isEducationTab=" + bool + ")";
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
        NameImage nameImage2 = this.nameImage;
        if (nameImage2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            nameImage2.writeToParcel(parcel, i11);
        }
        NameImage nameImage3 = this.selectNameImage;
        if (nameImage3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            nameImage3.writeToParcel(parcel, i11);
        }
        parcel.writeString(this.displayType);
        Boolean bool = this.isEducationTab;
        if (bool == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(bool.booleanValue() ? 1 : 0);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ HomeTabItem(java.lang.String r14, java.lang.Integer r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, com.transsion.home.bean.NameImage r19, com.transsion.home.bean.NameImage r20, java.lang.String r21, java.lang.Boolean r22, int r23, kotlin.jvm.internal.DefaultConstructorMarker r24) {
        /*
            r13 = this;
            r0 = r23
            r1 = r0 & 32
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r9 = r2
            goto L_0x000b
        L_0x0009:
            r9 = r19
        L_0x000b:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0011
            r10 = r2
            goto L_0x0013
        L_0x0011:
            r10 = r20
        L_0x0013:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L_0x001b
            java.lang.String r1 = "REDIRECT"
            r11 = r1
            goto L_0x001d
        L_0x001b:
            r11 = r21
        L_0x001d:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0025
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r12 = r0
            goto L_0x0027
        L_0x0025:
            r12 = r22
        L_0x0027:
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.bean.HomeTabItem.<init>(java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, com.transsion.home.bean.NameImage, com.transsion.home.bean.NameImage, java.lang.String, java.lang.Boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
