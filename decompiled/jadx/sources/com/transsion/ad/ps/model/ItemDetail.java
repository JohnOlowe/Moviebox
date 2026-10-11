package com.transsion.ad.ps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bR\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bñ\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0011\u0012\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0011\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0011\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010U\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010.J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010Z\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0011HÆ\u0003J\u0013\u0010[\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0011HÆ\u0003J\u0010\u0010\\\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010.J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010^\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0011HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¢\u0002\u0010c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u00112\u0012\b\u0002\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u00112\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u00112\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010dJ\u0006\u0010e\u001a\u00020\u000bJ\u0013\u0010f\u001a\u00020g2\b\u0010h\u001a\u0004\u0018\u00010iHÖ\u0003J\t\u0010j\u001a\u00020\u000bHÖ\u0001J\t\u0010k\u001a\u00020\u0003HÖ\u0001J\u0016\u0010l\u001a\u00020m2\u0006\u0010n\u001a\u00020o2\u0006\u0010p\u001a\u00020\u000bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010!R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010!R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001f\"\u0004\b)\u0010!R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001f\"\u0004\b+\u0010!R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001f\"\u0004\b-\u0010!R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0010\n\u0002\u00101\u001a\u0004\b\n\u0010.\"\u0004\b/\u00100R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001f\"\u0004\b3\u0010!R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001f\"\u0004\b5\u0010!R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001f\"\u0004\b7\u0010!R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u001f\"\u0004\b9\u0010!R$\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010;\"\u0004\b?\u0010=R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0010\n\u0002\u00101\u001a\u0004\b@\u0010.\"\u0004\bA\u00100R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u001f\"\u0004\bC\u0010!R$\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010;\"\u0004\bE\u0010=R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u001f\"\u0004\bG\u0010!R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u001f\"\u0004\bI\u0010!R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u001f\"\u0004\bK\u0010!R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010\u001f\"\u0004\bM\u0010!¨\u0006q"}, d2 = {"Lcom/transsion/ad/ps/model/ItemDetail;", "Landroid/os/Parcelable;", "downloadCount", "", "iconUrl", "img0", "img1", "img2", "img3", "img4", "isOffer", "", "itemID", "lan", "name", "packageName", "safeTagList", "", "Lcom/transsion/ad/ps/model/SafeTag;", "tagList", "Lcom/transsion/ad/ps/model/Tag;", "safetyStyle", "score", "screenshotMode", "simpleDescription", "sourceSize", "star", "versionCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDownloadCount", "()Ljava/lang/String;", "setDownloadCount", "(Ljava/lang/String;)V", "getIconUrl", "setIconUrl", "getImg0", "setImg0", "getImg1", "setImg1", "getImg2", "setImg2", "getImg3", "setImg3", "getImg4", "setImg4", "()Ljava/lang/Integer;", "setOffer", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getItemID", "setItemID", "getLan", "setLan", "getName", "setName", "getPackageName", "setPackageName", "getSafeTagList", "()Ljava/util/List;", "setSafeTagList", "(Ljava/util/List;)V", "getTagList", "setTagList", "getSafetyStyle", "setSafetyStyle", "getScore", "setScore", "getScreenshotMode", "setScreenshotMode", "getSimpleDescription", "setSimpleDescription", "getSourceSize", "setSourceSize", "getStar", "setStar", "getVersionCode", "setVersionCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/transsion/ad/ps/model/ItemDetail;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ItemDetail implements Parcelable {
    public static final Parcelable.Creator<ItemDetail> CREATOR = new a();
    private String downloadCount;
    private String iconUrl;
    private String img0;
    private String img1;
    private String img2;
    private String img3;
    private String img4;
    private Integer isOffer;
    private String itemID;
    private String lan;
    private String name;
    private String packageName;
    private List<SafeTag> safeTagList;
    private Integer safetyStyle;
    private String score;
    private List<Integer> screenshotMode;
    private String simpleDescription;
    private String sourceSize;
    private String star;
    private List<Tag> tagList;
    private String versionCode;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final ItemDetail createFromParcel(Parcel parcel) {
            Integer num;
            ArrayList arrayList;
            ArrayList arrayList2;
            ArrayList arrayList3;
            Integer num2;
            ArrayList arrayList4;
            int i11;
            Integer num3;
            int i12;
            Tag tag;
            int i13;
            SafeTag safeTag;
            Parcel parcel2 = parcel;
            Intrinsics.h(parcel2, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            String readString7 = parcel.readString();
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            String readString8 = parcel.readString();
            String readString9 = parcel.readString();
            String readString10 = parcel.readString();
            String readString11 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                ArrayList arrayList5 = new ArrayList(readInt);
                int i14 = 0;
                while (i14 != readInt) {
                    if (parcel.readInt() == 0) {
                        i13 = readInt;
                        safeTag = null;
                    } else {
                        i13 = readInt;
                        safeTag = SafeTag.CREATOR.createFromParcel(parcel2);
                    }
                    arrayList5.add(safeTag);
                    i14++;
                    readInt = i13;
                }
                arrayList = arrayList5;
            }
            if (parcel.readInt() == 0) {
                arrayList2 = arrayList;
                arrayList3 = null;
            } else {
                int readInt2 = parcel.readInt();
                ArrayList arrayList6 = new ArrayList(readInt2);
                arrayList2 = arrayList;
                int i15 = 0;
                while (i15 != readInt2) {
                    if (parcel.readInt() == 0) {
                        i12 = readInt2;
                        tag = null;
                    } else {
                        i12 = readInt2;
                        tag = Tag.CREATOR.createFromParcel(parcel2);
                    }
                    arrayList6.add(tag);
                    i15++;
                    readInt2 = i12;
                }
                arrayList3 = arrayList6;
            }
            if (parcel.readInt() == 0) {
                num2 = null;
            } else {
                num2 = Integer.valueOf(parcel.readInt());
            }
            String readString12 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList4 = null;
            } else {
                int readInt3 = parcel.readInt();
                ArrayList arrayList7 = new ArrayList(readInt3);
                int i16 = 0;
                while (i16 != readInt3) {
                    if (parcel.readInt() == 0) {
                        i11 = readInt3;
                        num3 = null;
                    } else {
                        i11 = readInt3;
                        num3 = Integer.valueOf(parcel.readInt());
                    }
                    arrayList7.add(num3);
                    i16++;
                    readInt3 = i11;
                }
                arrayList4 = arrayList7;
            }
            return new ItemDetail(readString, readString2, readString3, readString4, readString5, readString6, readString7, num, readString8, readString9, readString10, readString11, arrayList2, arrayList3, num2, readString12, arrayList4, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final ItemDetail[] newArray(int i11) {
            return new ItemDetail[i11];
        }
    }

    public ItemDetail(String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, String str8, String str9, String str10, String str11, List<SafeTag> list, List<Tag> list2, Integer num2, String str12, List<Integer> list3, String str13, String str14, String str15, String str16) {
        this.downloadCount = str;
        this.iconUrl = str2;
        this.img0 = str3;
        this.img1 = str4;
        this.img2 = str5;
        this.img3 = str6;
        this.img4 = str7;
        this.isOffer = num;
        this.itemID = str8;
        this.lan = str9;
        this.name = str10;
        this.packageName = str11;
        this.safeTagList = list;
        this.tagList = list2;
        this.safetyStyle = num2;
        this.score = str12;
        this.screenshotMode = list3;
        this.simpleDescription = str13;
        this.sourceSize = str14;
        this.star = str15;
        this.versionCode = str16;
    }

    public static /* synthetic */ ItemDetail copy$default(ItemDetail itemDetail, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, String str8, String str9, String str10, String str11, List list, List list2, Integer num2, String str12, List list3, String str13, String str14, String str15, String str16, int i11, Object obj) {
        ItemDetail itemDetail2 = itemDetail;
        int i12 = i11;
        return itemDetail.copy((i12 & 1) != 0 ? itemDetail2.downloadCount : str, (i12 & 2) != 0 ? itemDetail2.iconUrl : str2, (i12 & 4) != 0 ? itemDetail2.img0 : str3, (i12 & 8) != 0 ? itemDetail2.img1 : str4, (i12 & 16) != 0 ? itemDetail2.img2 : str5, (i12 & 32) != 0 ? itemDetail2.img3 : str6, (i12 & 64) != 0 ? itemDetail2.img4 : str7, (i12 & 128) != 0 ? itemDetail2.isOffer : num, (i12 & 256) != 0 ? itemDetail2.itemID : str8, (i12 & 512) != 0 ? itemDetail2.lan : str9, (i12 & 1024) != 0 ? itemDetail2.name : str10, (i12 & 2048) != 0 ? itemDetail2.packageName : str11, (i12 & 4096) != 0 ? itemDetail2.safeTagList : list, (i12 & 8192) != 0 ? itemDetail2.tagList : list2, (i12 & 16384) != 0 ? itemDetail2.safetyStyle : num2, (i12 & 32768) != 0 ? itemDetail2.score : str12, (i12 & 65536) != 0 ? itemDetail2.screenshotMode : list3, (i12 & 131072) != 0 ? itemDetail2.simpleDescription : str13, (i12 & 262144) != 0 ? itemDetail2.sourceSize : str14, (i12 & 524288) != 0 ? itemDetail2.star : str15, (i12 & 1048576) != 0 ? itemDetail2.versionCode : str16);
    }

    public final String component1() {
        return this.downloadCount;
    }

    public final String component10() {
        return this.lan;
    }

    public final String component11() {
        return this.name;
    }

    public final String component12() {
        return this.packageName;
    }

    public final List<SafeTag> component13() {
        return this.safeTagList;
    }

    public final List<Tag> component14() {
        return this.tagList;
    }

    public final Integer component15() {
        return this.safetyStyle;
    }

    public final String component16() {
        return this.score;
    }

    public final List<Integer> component17() {
        return this.screenshotMode;
    }

    public final String component18() {
        return this.simpleDescription;
    }

    public final String component19() {
        return this.sourceSize;
    }

    public final String component2() {
        return this.iconUrl;
    }

    public final String component20() {
        return this.star;
    }

    public final String component21() {
        return this.versionCode;
    }

    public final String component3() {
        return this.img0;
    }

    public final String component4() {
        return this.img1;
    }

    public final String component5() {
        return this.img2;
    }

    public final String component6() {
        return this.img3;
    }

    public final String component7() {
        return this.img4;
    }

    public final Integer component8() {
        return this.isOffer;
    }

    public final String component9() {
        return this.itemID;
    }

    public final ItemDetail copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, String str8, String str9, String str10, String str11, List<SafeTag> list, List<Tag> list2, Integer num2, String str12, List<Integer> list3, String str13, String str14, String str15, String str16) {
        return new ItemDetail(str, str2, str3, str4, str5, str6, str7, num, str8, str9, str10, str11, list, list2, num2, str12, list3, str13, str14, str15, str16);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ItemDetail)) {
            return false;
        }
        ItemDetail itemDetail = (ItemDetail) obj;
        if (Intrinsics.c(this.downloadCount, itemDetail.downloadCount) && Intrinsics.c(this.iconUrl, itemDetail.iconUrl) && Intrinsics.c(this.img0, itemDetail.img0) && Intrinsics.c(this.img1, itemDetail.img1) && Intrinsics.c(this.img2, itemDetail.img2) && Intrinsics.c(this.img3, itemDetail.img3) && Intrinsics.c(this.img4, itemDetail.img4) && Intrinsics.c(this.isOffer, itemDetail.isOffer) && Intrinsics.c(this.itemID, itemDetail.itemID) && Intrinsics.c(this.lan, itemDetail.lan) && Intrinsics.c(this.name, itemDetail.name) && Intrinsics.c(this.packageName, itemDetail.packageName) && Intrinsics.c(this.safeTagList, itemDetail.safeTagList) && Intrinsics.c(this.tagList, itemDetail.tagList) && Intrinsics.c(this.safetyStyle, itemDetail.safetyStyle) && Intrinsics.c(this.score, itemDetail.score) && Intrinsics.c(this.screenshotMode, itemDetail.screenshotMode) && Intrinsics.c(this.simpleDescription, itemDetail.simpleDescription) && Intrinsics.c(this.sourceSize, itemDetail.sourceSize) && Intrinsics.c(this.star, itemDetail.star) && Intrinsics.c(this.versionCode, itemDetail.versionCode)) {
            return true;
        }
        return false;
    }

    public final String getDownloadCount() {
        return this.downloadCount;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getImg0() {
        return this.img0;
    }

    public final String getImg1() {
        return this.img1;
    }

    public final String getImg2() {
        return this.img2;
    }

    public final String getImg3() {
        return this.img3;
    }

    public final String getImg4() {
        return this.img4;
    }

    public final String getItemID() {
        return this.itemID;
    }

    public final String getLan() {
        return this.lan;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final List<SafeTag> getSafeTagList() {
        return this.safeTagList;
    }

    public final Integer getSafetyStyle() {
        return this.safetyStyle;
    }

    public final String getScore() {
        return this.score;
    }

    public final List<Integer> getScreenshotMode() {
        return this.screenshotMode;
    }

    public final String getSimpleDescription() {
        return this.simpleDescription;
    }

    public final String getSourceSize() {
        return this.sourceSize;
    }

    public final String getStar() {
        return this.star;
    }

    public final List<Tag> getTagList() {
        return this.tagList;
    }

    public final String getVersionCode() {
        return this.versionCode;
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
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        String str = this.downloadCount;
        int i31 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i32 = i11 * 31;
        String str2 = this.iconUrl;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i33 = (i32 + i12) * 31;
        String str3 = this.img0;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i34 = (i33 + i13) * 31;
        String str4 = this.img1;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i35 = (i34 + i14) * 31;
        String str5 = this.img2;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i36 = (i35 + i15) * 31;
        String str6 = this.img3;
        if (str6 == null) {
            i16 = 0;
        } else {
            i16 = str6.hashCode();
        }
        int i37 = (i36 + i16) * 31;
        String str7 = this.img4;
        if (str7 == null) {
            i17 = 0;
        } else {
            i17 = str7.hashCode();
        }
        int i38 = (i37 + i17) * 31;
        Integer num = this.isOffer;
        if (num == null) {
            i18 = 0;
        } else {
            i18 = num.hashCode();
        }
        int i39 = (i38 + i18) * 31;
        String str8 = this.itemID;
        if (str8 == null) {
            i19 = 0;
        } else {
            i19 = str8.hashCode();
        }
        int i40 = (i39 + i19) * 31;
        String str9 = this.lan;
        if (str9 == null) {
            i20 = 0;
        } else {
            i20 = str9.hashCode();
        }
        int i41 = (i40 + i20) * 31;
        String str10 = this.name;
        if (str10 == null) {
            i21 = 0;
        } else {
            i21 = str10.hashCode();
        }
        int i42 = (i41 + i21) * 31;
        String str11 = this.packageName;
        if (str11 == null) {
            i22 = 0;
        } else {
            i22 = str11.hashCode();
        }
        int i43 = (i42 + i22) * 31;
        List<SafeTag> list = this.safeTagList;
        if (list == null) {
            i23 = 0;
        } else {
            i23 = list.hashCode();
        }
        int i44 = (i43 + i23) * 31;
        List<Tag> list2 = this.tagList;
        if (list2 == null) {
            i24 = 0;
        } else {
            i24 = list2.hashCode();
        }
        int i45 = (i44 + i24) * 31;
        Integer num2 = this.safetyStyle;
        if (num2 == null) {
            i25 = 0;
        } else {
            i25 = num2.hashCode();
        }
        int i46 = (i45 + i25) * 31;
        String str12 = this.score;
        if (str12 == null) {
            i26 = 0;
        } else {
            i26 = str12.hashCode();
        }
        int i47 = (i46 + i26) * 31;
        List<Integer> list3 = this.screenshotMode;
        if (list3 == null) {
            i27 = 0;
        } else {
            i27 = list3.hashCode();
        }
        int i48 = (i47 + i27) * 31;
        String str13 = this.simpleDescription;
        if (str13 == null) {
            i28 = 0;
        } else {
            i28 = str13.hashCode();
        }
        int i49 = (i48 + i28) * 31;
        String str14 = this.sourceSize;
        if (str14 == null) {
            i29 = 0;
        } else {
            i29 = str14.hashCode();
        }
        int i50 = (i49 + i29) * 31;
        String str15 = this.star;
        if (str15 == null) {
            i30 = 0;
        } else {
            i30 = str15.hashCode();
        }
        int i51 = (i50 + i30) * 31;
        String str16 = this.versionCode;
        if (str16 != null) {
            i31 = str16.hashCode();
        }
        return i51 + i31;
    }

    public final Integer isOffer() {
        return this.isOffer;
    }

    public final void setDownloadCount(String str) {
        this.downloadCount = str;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setImg0(String str) {
        this.img0 = str;
    }

    public final void setImg1(String str) {
        this.img1 = str;
    }

    public final void setImg2(String str) {
        this.img2 = str;
    }

    public final void setImg3(String str) {
        this.img3 = str;
    }

    public final void setImg4(String str) {
        this.img4 = str;
    }

    public final void setItemID(String str) {
        this.itemID = str;
    }

    public final void setLan(String str) {
        this.lan = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setOffer(Integer num) {
        this.isOffer = num;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setSafeTagList(List<SafeTag> list) {
        this.safeTagList = list;
    }

    public final void setSafetyStyle(Integer num) {
        this.safetyStyle = num;
    }

    public final void setScore(String str) {
        this.score = str;
    }

    public final void setScreenshotMode(List<Integer> list) {
        this.screenshotMode = list;
    }

    public final void setSimpleDescription(String str) {
        this.simpleDescription = str;
    }

    public final void setSourceSize(String str) {
        this.sourceSize = str;
    }

    public final void setStar(String str) {
        this.star = str;
    }

    public final void setTagList(List<Tag> list) {
        this.tagList = list;
    }

    public final void setVersionCode(String str) {
        this.versionCode = str;
    }

    public String toString() {
        String str = this.downloadCount;
        String str2 = this.iconUrl;
        String str3 = this.img0;
        String str4 = this.img1;
        String str5 = this.img2;
        String str6 = this.img3;
        String str7 = this.img4;
        Integer num = this.isOffer;
        String str8 = this.itemID;
        String str9 = this.lan;
        String str10 = this.name;
        String str11 = this.packageName;
        List<SafeTag> list = this.safeTagList;
        List<Tag> list2 = this.tagList;
        Integer num2 = this.safetyStyle;
        String str12 = this.score;
        List<Integer> list3 = this.screenshotMode;
        String str13 = this.simpleDescription;
        String str14 = this.sourceSize;
        String str15 = this.star;
        String str16 = this.versionCode;
        return "ItemDetail(downloadCount=" + str + ", iconUrl=" + str2 + ", img0=" + str3 + ", img1=" + str4 + ", img2=" + str5 + ", img3=" + str6 + ", img4=" + str7 + ", isOffer=" + num + ", itemID=" + str8 + ", lan=" + str9 + ", name=" + str10 + ", packageName=" + str11 + ", safeTagList=" + list + ", tagList=" + list2 + ", safetyStyle=" + num2 + ", score=" + str12 + ", screenshotMode=" + list3 + ", simpleDescription=" + str13 + ", sourceSize=" + str14 + ", star=" + str15 + ", versionCode=" + str16 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.downloadCount);
        parcel.writeString(this.iconUrl);
        parcel.writeString(this.img0);
        parcel.writeString(this.img1);
        parcel.writeString(this.img2);
        parcel.writeString(this.img3);
        parcel.writeString(this.img4);
        Integer num = this.isOffer;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.itemID);
        parcel.writeString(this.lan);
        parcel.writeString(this.name);
        parcel.writeString(this.packageName);
        List<SafeTag> list = this.safeTagList;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (SafeTag next : list) {
                if (next == null) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(1);
                    next.writeToParcel(parcel, i11);
                }
            }
        }
        List<Tag> list2 = this.tagList;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list2.size());
            for (Tag next2 : list2) {
                if (next2 == null) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(1);
                    next2.writeToParcel(parcel, i11);
                }
            }
        }
        Integer num2 = this.safetyStyle;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        parcel.writeString(this.score);
        List<Integer> list3 = this.screenshotMode;
        if (list3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list3.size());
            for (Integer next3 : list3) {
                if (next3 == null) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(1);
                    parcel.writeInt(next3.intValue());
                }
            }
        }
        parcel.writeString(this.simpleDescription);
        parcel.writeString(this.sourceSize);
        parcel.writeString(this.star);
        parcel.writeString(this.versionCode);
    }
}
