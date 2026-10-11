package com.transsion.home.tv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\f¢\u0006\u0004\b\u0014\u0010\u0015J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010F\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0003J\u0010\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010L\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\fHÆ\u0003J¶\u0001\u0010M\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010NJ\u0006\u0010O\u001a\u00020\u0005J\u0013\u0010P\u001a\u00020:2\b\u0010Q\u001a\u0004\u0018\u00010RHÖ\u0003J\t\u0010S\u001a\u00020\u0005HÖ\u0001J\t\u0010T\u001a\u00020\u0003HÖ\u0001J\u0016\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020\u0005R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0017\"\u0004\b \u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010\u0019R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0017\"\u0004\b$\u0010\u0019R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001e\u0010\r\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b-\u0010\u001b\"\u0004\b.\u0010\u001dR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0017\"\u0004\b0\u0010\u0019R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0017\"\u0004\b2\u0010\u0019R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0017\"\u0004\b4\u0010\u0019R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0017\"\u0004\b6\u0010\u0019R\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010*\"\u0004\b8\u0010,R \u00109\u001a\u00020:X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b;\u0010<\u001a\u0004\b9\u0010=\"\u0004\b>\u0010?¨\u0006Z"}, d2 = {"Lcom/transsion/home/tv/bean/TvChannelItem;", "Landroid/os/Parcelable;", "channelId", "", "status", "", "title", "countryCode", "countryFlag", "countryFlagImage", "Lcom/transsion/home/tv/bean/ImageInfo;", "languageCodes", "", "sort", "nanoId", "createTimeUnix", "updateTimeUnix", "countryName", "streams", "Lcom/transsion/home/tv/bean/StreamItem;", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/home/tv/bean/ImageInfo;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getChannelId", "()Ljava/lang/String;", "setChannelId", "(Ljava/lang/String;)V", "getStatus", "()Ljava/lang/Integer;", "setStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTitle", "setTitle", "getCountryCode", "setCountryCode", "getCountryFlag", "setCountryFlag", "getCountryFlagImage", "()Lcom/transsion/home/tv/bean/ImageInfo;", "setCountryFlagImage", "(Lcom/transsion/home/tv/bean/ImageInfo;)V", "getLanguageCodes", "()Ljava/util/List;", "setLanguageCodes", "(Ljava/util/List;)V", "getSort", "setSort", "getNanoId", "setNanoId", "getCreateTimeUnix", "setCreateTimeUnix", "getUpdateTimeUnix", "setUpdateTimeUnix", "getCountryName", "setCountryName", "getStreams", "setStreams", "isSelected", "", "isSelected$annotations", "()V", "()Z", "setSelected", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/home/tv/bean/ImageInfo;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/transsion/home/tv/bean/TvChannelItem;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TvChannelItem implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<TvChannelItem> CREATOR = new a();
    private String channelId;
    private String countryCode;
    private String countryFlag;
    private ImageInfo countryFlagImage;
    private String countryName;
    private String createTimeUnix;
    private transient boolean isSelected;
    private List<String> languageCodes;
    private String nanoId;
    private Integer sort;
    private Integer status;
    private List<StreamItem> streams;
    private String title;
    private String updateTimeUnix;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final TvChannelItem createFromParcel(Parcel parcel) {
            Integer num;
            ImageInfo imageInfo;
            Integer num2;
            Parcel parcel2 = parcel;
            Intrinsics.h(parcel2, "parcel");
            String readString = parcel.readString();
            ArrayList arrayList = null;
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            if (parcel.readInt() == 0) {
                imageInfo = null;
            } else {
                imageInfo = ImageInfo.CREATOR.createFromParcel(parcel2);
            }
            ImageInfo imageInfo2 = imageInfo;
            ArrayList<String> createStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                num2 = null;
            } else {
                num2 = Integer.valueOf(parcel.readInt());
            }
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            String readString7 = parcel.readString();
            String readString8 = parcel.readString();
            if (parcel.readInt() != 0) {
                int readInt = parcel.readInt();
                arrayList = new ArrayList(readInt);
                int i11 = 0;
                while (i11 != readInt) {
                    arrayList.add(StreamItem.CREATOR.createFromParcel(parcel2));
                    i11++;
                    readInt = readInt;
                }
            }
            return new TvChannelItem(readString, num, readString2, readString3, readString4, imageInfo2, createStringArrayList, num2, readString5, readString6, readString7, readString8, arrayList);
        }

        /* renamed from: b */
        public final TvChannelItem[] newArray(int i11) {
            return new TvChannelItem[i11];
        }
    }

    public TvChannelItem() {
        this((String) null, (Integer) null, (String) null, (String) null, (String) null, (ImageInfo) null, (List) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (List) null, 8191, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ TvChannelItem copy$default(TvChannelItem tvChannelItem, String str, Integer num, String str2, String str3, String str4, ImageInfo imageInfo, List list, Integer num2, String str5, String str6, String str7, String str8, List list2, int i11, Object obj) {
        String str9;
        Integer num3;
        String str10;
        String str11;
        String str12;
        ImageInfo imageInfo2;
        List list3;
        Integer num4;
        String str13;
        String str14;
        String str15;
        String str16;
        List list4;
        TvChannelItem tvChannelItem2 = tvChannelItem;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str9 = tvChannelItem2.channelId;
        } else {
            str9 = str;
        }
        if ((i12 & 2) != 0) {
            num3 = tvChannelItem2.status;
        } else {
            num3 = num;
        }
        if ((i12 & 4) != 0) {
            str10 = tvChannelItem2.title;
        } else {
            str10 = str2;
        }
        if ((i12 & 8) != 0) {
            str11 = tvChannelItem2.countryCode;
        } else {
            str11 = str3;
        }
        if ((i12 & 16) != 0) {
            str12 = tvChannelItem2.countryFlag;
        } else {
            str12 = str4;
        }
        if ((i12 & 32) != 0) {
            imageInfo2 = tvChannelItem2.countryFlagImage;
        } else {
            imageInfo2 = imageInfo;
        }
        if ((i12 & 64) != 0) {
            list3 = tvChannelItem2.languageCodes;
        } else {
            list3 = list;
        }
        if ((i12 & 128) != 0) {
            num4 = tvChannelItem2.sort;
        } else {
            num4 = num2;
        }
        if ((i12 & 256) != 0) {
            str13 = tvChannelItem2.nanoId;
        } else {
            str13 = str5;
        }
        if ((i12 & 512) != 0) {
            str14 = tvChannelItem2.createTimeUnix;
        } else {
            str14 = str6;
        }
        if ((i12 & 1024) != 0) {
            str15 = tvChannelItem2.updateTimeUnix;
        } else {
            str15 = str7;
        }
        if ((i12 & 2048) != 0) {
            str16 = tvChannelItem2.countryName;
        } else {
            str16 = str8;
        }
        if ((i12 & 4096) != 0) {
            list4 = tvChannelItem2.streams;
        } else {
            list4 = list2;
        }
        return tvChannelItem.copy(str9, num3, str10, str11, str12, imageInfo2, list3, num4, str13, str14, str15, str16, list4);
    }

    public final String component1() {
        return this.channelId;
    }

    public final String component10() {
        return this.createTimeUnix;
    }

    public final String component11() {
        return this.updateTimeUnix;
    }

    public final String component12() {
        return this.countryName;
    }

    public final List<StreamItem> component13() {
        return this.streams;
    }

    public final Integer component2() {
        return this.status;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.countryCode;
    }

    public final String component5() {
        return this.countryFlag;
    }

    public final ImageInfo component6() {
        return this.countryFlagImage;
    }

    public final List<String> component7() {
        return this.languageCodes;
    }

    public final Integer component8() {
        return this.sort;
    }

    public final String component9() {
        return this.nanoId;
    }

    public final TvChannelItem copy(String str, Integer num, String str2, String str3, String str4, ImageInfo imageInfo, List<String> list, Integer num2, String str5, String str6, String str7, String str8, List<StreamItem> list2) {
        return new TvChannelItem(str, num, str2, str3, str4, imageInfo, list, num2, str5, str6, str7, str8, list2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TvChannelItem)) {
            return false;
        }
        TvChannelItem tvChannelItem = (TvChannelItem) obj;
        if (Intrinsics.c(this.channelId, tvChannelItem.channelId) && Intrinsics.c(this.status, tvChannelItem.status) && Intrinsics.c(this.title, tvChannelItem.title) && Intrinsics.c(this.countryCode, tvChannelItem.countryCode) && Intrinsics.c(this.countryFlag, tvChannelItem.countryFlag) && Intrinsics.c(this.countryFlagImage, tvChannelItem.countryFlagImage) && Intrinsics.c(this.languageCodes, tvChannelItem.languageCodes) && Intrinsics.c(this.sort, tvChannelItem.sort) && Intrinsics.c(this.nanoId, tvChannelItem.nanoId) && Intrinsics.c(this.createTimeUnix, tvChannelItem.createTimeUnix) && Intrinsics.c(this.updateTimeUnix, tvChannelItem.updateTimeUnix) && Intrinsics.c(this.countryName, tvChannelItem.countryName) && Intrinsics.c(this.streams, tvChannelItem.streams)) {
            return true;
        }
        return false;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getCountryFlag() {
        return this.countryFlag;
    }

    public final ImageInfo getCountryFlagImage() {
        return this.countryFlagImage;
    }

    public final String getCountryName() {
        return this.countryName;
    }

    public final String getCreateTimeUnix() {
        return this.createTimeUnix;
    }

    public final List<String> getLanguageCodes() {
        return this.languageCodes;
    }

    public final String getNanoId() {
        return this.nanoId;
    }

    public final Integer getSort() {
        return this.sort;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final List<StreamItem> getStreams() {
        return this.streams;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUpdateTimeUnix() {
        return this.updateTimeUnix;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        String str = this.channelId;
        int i23 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i24 = i11 * 31;
        Integer num = this.status;
        if (num == null) {
            i12 = 0;
        } else {
            i12 = num.hashCode();
        }
        int i25 = (i24 + i12) * 31;
        String str2 = this.title;
        if (str2 == null) {
            i13 = 0;
        } else {
            i13 = str2.hashCode();
        }
        int i26 = (i25 + i13) * 31;
        String str3 = this.countryCode;
        if (str3 == null) {
            i14 = 0;
        } else {
            i14 = str3.hashCode();
        }
        int i27 = (i26 + i14) * 31;
        String str4 = this.countryFlag;
        if (str4 == null) {
            i15 = 0;
        } else {
            i15 = str4.hashCode();
        }
        int i28 = (i27 + i15) * 31;
        ImageInfo imageInfo = this.countryFlagImage;
        if (imageInfo == null) {
            i16 = 0;
        } else {
            i16 = imageInfo.hashCode();
        }
        int i29 = (i28 + i16) * 31;
        List<String> list = this.languageCodes;
        if (list == null) {
            i17 = 0;
        } else {
            i17 = list.hashCode();
        }
        int i30 = (i29 + i17) * 31;
        Integer num2 = this.sort;
        if (num2 == null) {
            i18 = 0;
        } else {
            i18 = num2.hashCode();
        }
        int i31 = (i30 + i18) * 31;
        String str5 = this.nanoId;
        if (str5 == null) {
            i19 = 0;
        } else {
            i19 = str5.hashCode();
        }
        int i32 = (i31 + i19) * 31;
        String str6 = this.createTimeUnix;
        if (str6 == null) {
            i20 = 0;
        } else {
            i20 = str6.hashCode();
        }
        int i33 = (i32 + i20) * 31;
        String str7 = this.updateTimeUnix;
        if (str7 == null) {
            i21 = 0;
        } else {
            i21 = str7.hashCode();
        }
        int i34 = (i33 + i21) * 31;
        String str8 = this.countryName;
        if (str8 == null) {
            i22 = 0;
        } else {
            i22 = str8.hashCode();
        }
        int i35 = (i34 + i22) * 31;
        List<StreamItem> list2 = this.streams;
        if (list2 != null) {
            i23 = list2.hashCode();
        }
        return i35 + i23;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setChannelId(String str) {
        this.channelId = str;
    }

    public final void setCountryCode(String str) {
        this.countryCode = str;
    }

    public final void setCountryFlag(String str) {
        this.countryFlag = str;
    }

    public final void setCountryFlagImage(ImageInfo imageInfo) {
        this.countryFlagImage = imageInfo;
    }

    public final void setCountryName(String str) {
        this.countryName = str;
    }

    public final void setCreateTimeUnix(String str) {
        this.createTimeUnix = str;
    }

    public final void setLanguageCodes(List<String> list) {
        this.languageCodes = list;
    }

    public final void setNanoId(String str) {
        this.nanoId = str;
    }

    public final void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    public final void setSort(Integer num) {
        this.sort = num;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }

    public final void setStreams(List<StreamItem> list) {
        this.streams = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUpdateTimeUnix(String str) {
        this.updateTimeUnix = str;
    }

    public String toString() {
        String str = this.channelId;
        Integer num = this.status;
        String str2 = this.title;
        String str3 = this.countryCode;
        String str4 = this.countryFlag;
        ImageInfo imageInfo = this.countryFlagImage;
        List<String> list = this.languageCodes;
        Integer num2 = this.sort;
        String str5 = this.nanoId;
        String str6 = this.createTimeUnix;
        String str7 = this.updateTimeUnix;
        String str8 = this.countryName;
        List<StreamItem> list2 = this.streams;
        return "TvChannelItem(channelId=" + str + ", status=" + num + ", title=" + str2 + ", countryCode=" + str3 + ", countryFlag=" + str4 + ", countryFlagImage=" + imageInfo + ", languageCodes=" + list + ", sort=" + num2 + ", nanoId=" + str5 + ", createTimeUnix=" + str6 + ", updateTimeUnix=" + str7 + ", countryName=" + str8 + ", streams=" + list2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.channelId);
        Integer num = this.status;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.title);
        parcel.writeString(this.countryCode);
        parcel.writeString(this.countryFlag);
        ImageInfo imageInfo = this.countryFlagImage;
        if (imageInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            imageInfo.writeToParcel(parcel, i11);
        }
        parcel.writeStringList(this.languageCodes);
        Integer num2 = this.sort;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        parcel.writeString(this.nanoId);
        parcel.writeString(this.createTimeUnix);
        parcel.writeString(this.updateTimeUnix);
        parcel.writeString(this.countryName);
        List<StreamItem> list = this.streams;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (StreamItem writeToParcel : list) {
            writeToParcel.writeToParcel(parcel, i11);
        }
    }

    public TvChannelItem(String str, Integer num, String str2, String str3, String str4, ImageInfo imageInfo, List<String> list, Integer num2, String str5, String str6, String str7, String str8, List<StreamItem> list2) {
        this.channelId = str;
        this.status = num;
        this.title = str2;
        this.countryCode = str3;
        this.countryFlag = str4;
        this.countryFlagImage = imageInfo;
        this.languageCodes = list;
        this.sort = num2;
        this.nanoId = str5;
        this.createTimeUnix = str6;
        this.updateTimeUnix = str7;
        this.countryName = str8;
        this.streams = list2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ TvChannelItem(java.lang.String r15, java.lang.Integer r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, com.transsion.home.tv.bean.ImageInfo r20, java.util.List r21, java.lang.Integer r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.util.List r27, int r28, kotlin.jvm.internal.DefaultConstructorMarker r29) {
        /*
            r14 = this;
            r0 = r28
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r15
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0012
        L_0x0010:
            r3 = r16
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0018
            r4 = r2
            goto L_0x001a
        L_0x0018:
            r4 = r17
        L_0x001a:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0020
            r5 = r2
            goto L_0x0022
        L_0x0020:
            r5 = r18
        L_0x0022:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0028
            r6 = r2
            goto L_0x002a
        L_0x0028:
            r6 = r19
        L_0x002a:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0030
            r7 = r2
            goto L_0x0032
        L_0x0030:
            r7 = r20
        L_0x0032:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0038
            r8 = r2
            goto L_0x003a
        L_0x0038:
            r8 = r21
        L_0x003a:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x0040
            r9 = r2
            goto L_0x0042
        L_0x0040:
            r9 = r22
        L_0x0042:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0048
            r10 = r2
            goto L_0x004a
        L_0x0048:
            r10 = r23
        L_0x004a:
            r11 = r0 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L_0x0050
            r11 = r2
            goto L_0x0052
        L_0x0050:
            r11 = r24
        L_0x0052:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0058
            r12 = r2
            goto L_0x005a
        L_0x0058:
            r12 = r25
        L_0x005a:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0060
            r13 = r2
            goto L_0x0062
        L_0x0060:
            r13 = r26
        L_0x0062:
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L_0x0067
            goto L_0x0069
        L_0x0067:
            r2 = r27
        L_0x0069:
            r15 = r14
            r16 = r1
            r17 = r3
            r18 = r4
            r19 = r5
            r20 = r6
            r21 = r7
            r22 = r8
            r23 = r9
            r24 = r10
            r25 = r11
            r26 = r12
            r27 = r13
            r28 = r2
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.tv.bean.TvChannelItem.<init>(java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, com.transsion.home.tv.bean.ImageInfo, java.util.List, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public static /* synthetic */ void isSelected$annotations() {
    }
}
