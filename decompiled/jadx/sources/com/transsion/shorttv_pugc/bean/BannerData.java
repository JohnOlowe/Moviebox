package com.transsion.shorttv_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import com.transsion.ad.monopoly.model.AdPlans;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tools.zip.UnixStat;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010I\u001a\u00020\bHÆ\u0003J\t\u0010J\u001a\u00020\nHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010L\u001a\u00020\bHÆ\u0003J\u0010\u0010M\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010-J\u0010\u0010N\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u00102J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u0001\u0010R\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0002\u0010SJ\u0006\u0010T\u001a\u00020\bJ\u0013\u0010U\u001a\u00020\n2\b\u0010V\u001a\u0004\u0018\u00010WHÖ\u0003J\t\u0010X\u001a\u00020\bHÖ\u0001J\t\u0010Y\u001a\u00020\u0003HÖ\u0001J\u0016\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020\bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0017\"\u0004\b)\u0010\u0019R\u001a\u0010\f\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010!\"\u0004\b+\u0010#R\u001e\u0010\r\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0010\n\u0002\u00100\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0010\n\u0002\u00105\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0017\"\u0004\b7\u0010\u0019R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001c\u0010@\u001a\u0004\u0018\u00010AX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010E¨\u0006_"}, d2 = {"Lcom/transsion/shorttv_pugc/bean/BannerData;", "Landroid/os/Parcelable;", "content", "", "deepLink", "image", "Lcom/transsion/shorttv_pugc/bean/Image;", "type", "", "builtIn", "", "subjectId", "subjectType", "hasResource", "seenStatus", "ops", "subject", "Lcom/transsion/shorttv_pugc/bean/Subject;", "adData", "Lcom/transsion/ad/monopoly/model/AdPlans;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/transsion/shorttv_pugc/bean/Image;IZLjava/lang/String;ILjava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Lcom/transsion/shorttv_pugc/bean/Subject;Lcom/transsion/ad/monopoly/model/AdPlans;)V", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "getDeepLink", "setDeepLink", "getImage", "()Lcom/transsion/shorttv_pugc/bean/Image;", "setImage", "(Lcom/transsion/shorttv_pugc/bean/Image;)V", "getType", "()I", "setType", "(I)V", "getBuiltIn", "()Z", "setBuiltIn", "(Z)V", "getSubjectId", "setSubjectId", "getSubjectType", "setSubjectType", "getHasResource", "()Ljava/lang/Boolean;", "setHasResource", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getSeenStatus", "()Ljava/lang/Integer;", "setSeenStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getOps", "setOps", "getSubject", "()Lcom/transsion/shorttv_pugc/bean/Subject;", "setSubject", "(Lcom/transsion/shorttv_pugc/bean/Subject;)V", "getAdData", "()Lcom/transsion/ad/monopoly/model/AdPlans;", "setAdData", "(Lcom/transsion/ad/monopoly/model/AdPlans;)V", "adview", "Landroid/view/View;", "getAdview", "()Landroid/view/View;", "setAdview", "(Landroid/view/View;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/transsion/shorttv_pugc/bean/Image;IZLjava/lang/String;ILjava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Lcom/transsion/shorttv_pugc/bean/Subject;Lcom/transsion/ad/monopoly/model/AdPlans;)Lcom/transsion/shorttv_pugc/bean/BannerData;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class BannerData implements Parcelable {
    public static final Parcelable.Creator<BannerData> CREATOR = new a();
    private AdPlans adData;
    private transient View adview;
    private boolean builtIn;
    private String content;
    private String deepLink;
    private Boolean hasResource;
    private Image image;
    private String ops;
    private Integer seenStatus;
    private Subject subject;
    private String subjectId;
    private int subjectType;
    private int type;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final BannerData createFromParcel(Parcel parcel) {
            boolean z10;
            Boolean bool;
            Parcel parcel2 = parcel;
            Intrinsics.h(parcel2, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            Image image = (Image) parcel.readSerializable();
            int readInt = parcel.readInt();
            boolean z11 = false;
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            String readString3 = parcel.readString();
            int readInt2 = parcel.readInt();
            Integer num = null;
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                if (parcel.readInt() != 0) {
                    z11 = true;
                }
                bool = Boolean.valueOf(z11);
            }
            if (parcel.readInt() != 0) {
                num = Integer.valueOf(parcel.readInt());
            }
            return new BannerData(readString, readString2, image, readInt, z10, readString3, readInt2, bool, num, parcel.readString(), (Subject) parcel.readSerializable(), (AdPlans) parcel2.readParcelable(BannerData.class.getClassLoader()));
        }

        /* renamed from: b */
        public final BannerData[] newArray(int i11) {
            return new BannerData[i11];
        }
    }

    public BannerData() {
        this((String) null, (String) null, (Image) null, 0, false, (String) null, 0, (Boolean) null, (Integer) null, (String) null, (Subject) null, (AdPlans) null, UnixStat.PERM_MASK, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ BannerData copy$default(BannerData bannerData, String str, String str2, Image image2, int i11, boolean z10, String str3, int i12, Boolean bool, Integer num, String str4, Subject subject2, AdPlans adPlans, int i13, Object obj) {
        String str5;
        String str6;
        Image image3;
        int i14;
        boolean z11;
        String str7;
        int i15;
        Boolean bool2;
        Integer num2;
        String str8;
        Subject subject3;
        AdPlans adPlans2;
        BannerData bannerData2 = bannerData;
        int i16 = i13;
        if ((i16 & 1) != 0) {
            str5 = bannerData2.content;
        } else {
            str5 = str;
        }
        if ((i16 & 2) != 0) {
            str6 = bannerData2.deepLink;
        } else {
            str6 = str2;
        }
        if ((i16 & 4) != 0) {
            image3 = bannerData2.image;
        } else {
            image3 = image2;
        }
        if ((i16 & 8) != 0) {
            i14 = bannerData2.type;
        } else {
            i14 = i11;
        }
        if ((i16 & 16) != 0) {
            z11 = bannerData2.builtIn;
        } else {
            z11 = z10;
        }
        if ((i16 & 32) != 0) {
            str7 = bannerData2.subjectId;
        } else {
            str7 = str3;
        }
        if ((i16 & 64) != 0) {
            i15 = bannerData2.subjectType;
        } else {
            i15 = i12;
        }
        if ((i16 & 128) != 0) {
            bool2 = bannerData2.hasResource;
        } else {
            bool2 = bool;
        }
        if ((i16 & 256) != 0) {
            num2 = bannerData2.seenStatus;
        } else {
            num2 = num;
        }
        if ((i16 & 512) != 0) {
            str8 = bannerData2.ops;
        } else {
            str8 = str4;
        }
        if ((i16 & 1024) != 0) {
            subject3 = bannerData2.subject;
        } else {
            subject3 = subject2;
        }
        if ((i16 & 2048) != 0) {
            adPlans2 = bannerData2.adData;
        } else {
            adPlans2 = adPlans;
        }
        return bannerData.copy(str5, str6, image3, i14, z11, str7, i15, bool2, num2, str8, subject3, adPlans2);
    }

    public final String component1() {
        return this.content;
    }

    public final String component10() {
        return this.ops;
    }

    public final Subject component11() {
        return this.subject;
    }

    public final AdPlans component12() {
        return this.adData;
    }

    public final String component2() {
        return this.deepLink;
    }

    public final Image component3() {
        return this.image;
    }

    public final int component4() {
        return this.type;
    }

    public final boolean component5() {
        return this.builtIn;
    }

    public final String component6() {
        return this.subjectId;
    }

    public final int component7() {
        return this.subjectType;
    }

    public final Boolean component8() {
        return this.hasResource;
    }

    public final Integer component9() {
        return this.seenStatus;
    }

    public final BannerData copy(String str, String str2, Image image2, int i11, boolean z10, String str3, int i12, Boolean bool, Integer num, String str4, Subject subject2, AdPlans adPlans) {
        return new BannerData(str, str2, image2, i11, z10, str3, i12, bool, num, str4, subject2, adPlans);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BannerData)) {
            return false;
        }
        BannerData bannerData = (BannerData) obj;
        if (Intrinsics.c(this.content, bannerData.content) && Intrinsics.c(this.deepLink, bannerData.deepLink) && Intrinsics.c(this.image, bannerData.image) && this.type == bannerData.type && this.builtIn == bannerData.builtIn && Intrinsics.c(this.subjectId, bannerData.subjectId) && this.subjectType == bannerData.subjectType && Intrinsics.c(this.hasResource, bannerData.hasResource) && Intrinsics.c(this.seenStatus, bannerData.seenStatus) && Intrinsics.c(this.ops, bannerData.ops) && Intrinsics.c(this.subject, bannerData.subject) && Intrinsics.c(this.adData, bannerData.adData)) {
            return true;
        }
        return false;
    }

    public final AdPlans getAdData() {
        return this.adData;
    }

    public final View getAdview() {
        return this.adview;
    }

    public final boolean getBuiltIn() {
        return this.builtIn;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final Boolean getHasResource() {
        return this.hasResource;
    }

    public final Image getImage() {
        return this.image;
    }

    public final String getOps() {
        return this.ops;
    }

    public final Integer getSeenStatus() {
        return this.seenStatus;
    }

    public final Subject getSubject() {
        return this.subject;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final int getSubjectType() {
        return this.subjectType;
    }

    public final int getType() {
        return this.type;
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
        String str = this.content;
        int i19 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i20 = i11 * 31;
        String str2 = this.deepLink;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i21 = (i20 + i12) * 31;
        Image image2 = this.image;
        if (image2 == null) {
            i13 = 0;
        } else {
            i13 = image2.hashCode();
        }
        int a11 = (((((i21 + i13) * 31) + this.type) * 31) + e.a(this.builtIn)) * 31;
        String str3 = this.subjectId;
        if (str3 == null) {
            i14 = 0;
        } else {
            i14 = str3.hashCode();
        }
        int i22 = (((a11 + i14) * 31) + this.subjectType) * 31;
        Boolean bool = this.hasResource;
        if (bool == null) {
            i15 = 0;
        } else {
            i15 = bool.hashCode();
        }
        int i23 = (i22 + i15) * 31;
        Integer num = this.seenStatus;
        if (num == null) {
            i16 = 0;
        } else {
            i16 = num.hashCode();
        }
        int i24 = (i23 + i16) * 31;
        String str4 = this.ops;
        if (str4 == null) {
            i17 = 0;
        } else {
            i17 = str4.hashCode();
        }
        int i25 = (i24 + i17) * 31;
        Subject subject2 = this.subject;
        if (subject2 == null) {
            i18 = 0;
        } else {
            i18 = subject2.hashCode();
        }
        int i26 = (i25 + i18) * 31;
        AdPlans adPlans = this.adData;
        if (adPlans != null) {
            i19 = adPlans.hashCode();
        }
        return i26 + i19;
    }

    public final void setAdData(AdPlans adPlans) {
        this.adData = adPlans;
    }

    public final void setAdview(View view) {
        this.adview = view;
    }

    public final void setBuiltIn(boolean z10) {
        this.builtIn = z10;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setDeepLink(String str) {
        this.deepLink = str;
    }

    public final void setHasResource(Boolean bool) {
        this.hasResource = bool;
    }

    public final void setImage(Image image2) {
        this.image = image2;
    }

    public final void setOps(String str) {
        this.ops = str;
    }

    public final void setSeenStatus(Integer num) {
        this.seenStatus = num;
    }

    public final void setSubject(Subject subject2) {
        this.subject = subject2;
    }

    public final void setSubjectId(String str) {
        this.subjectId = str;
    }

    public final void setSubjectType(int i11) {
        this.subjectType = i11;
    }

    public final void setType(int i11) {
        this.type = i11;
    }

    public String toString() {
        String str = this.content;
        String str2 = this.deepLink;
        Image image2 = this.image;
        int i11 = this.type;
        boolean z10 = this.builtIn;
        String str3 = this.subjectId;
        int i12 = this.subjectType;
        Boolean bool = this.hasResource;
        Integer num = this.seenStatus;
        String str4 = this.ops;
        Subject subject2 = this.subject;
        AdPlans adPlans = this.adData;
        return "BannerData(content=" + str + ", deepLink=" + str2 + ", image=" + image2 + ", type=" + i11 + ", builtIn=" + z10 + ", subjectId=" + str3 + ", subjectType=" + i12 + ", hasResource=" + bool + ", seenStatus=" + num + ", ops=" + str4 + ", subject=" + subject2 + ", adData=" + adPlans + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.content);
        parcel.writeString(this.deepLink);
        parcel.writeSerializable(this.image);
        parcel.writeInt(this.type);
        parcel.writeInt(this.builtIn ? 1 : 0);
        parcel.writeString(this.subjectId);
        parcel.writeInt(this.subjectType);
        Boolean bool = this.hasResource;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Integer num = this.seenStatus;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.ops);
        parcel.writeSerializable(this.subject);
        parcel.writeParcelable(this.adData, i11);
    }

    public BannerData(String str, String str2, Image image2, int i11, boolean z10, String str3, int i12, Boolean bool, Integer num, String str4, Subject subject2, AdPlans adPlans) {
        this.content = str;
        this.deepLink = str2;
        this.image = image2;
        this.type = i11;
        this.builtIn = z10;
        this.subjectId = str3;
        this.subjectType = i12;
        this.hasResource = bool;
        this.seenStatus = num;
        this.ops = str4;
        this.subject = subject2;
        this.adData = adPlans;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ BannerData(java.lang.String r14, java.lang.String r15, com.transsion.shorttv_pugc.bean.Image r16, int r17, boolean r18, java.lang.String r19, int r20, java.lang.Boolean r21, java.lang.Integer r22, java.lang.String r23, com.transsion.shorttv_pugc.bean.Subject r24, com.transsion.ad.monopoly.model.AdPlans r25, int r26, kotlin.jvm.internal.DefaultConstructorMarker r27) {
        /*
            r13 = this;
            r0 = r26
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r14
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r15
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0019
        L_0x0017:
            r4 = r16
        L_0x0019:
            r5 = r0 & 8
            r6 = 0
            if (r5 == 0) goto L_0x0020
            r5 = r6
            goto L_0x0022
        L_0x0020:
            r5 = r17
        L_0x0022:
            r7 = r0 & 16
            if (r7 == 0) goto L_0x0028
            r7 = r6
            goto L_0x002a
        L_0x0028:
            r7 = r18
        L_0x002a:
            r8 = r0 & 32
            if (r8 == 0) goto L_0x0030
            r8 = r2
            goto L_0x0032
        L_0x0030:
            r8 = r19
        L_0x0032:
            r9 = r0 & 64
            if (r9 == 0) goto L_0x0038
            r9 = r6
            goto L_0x003a
        L_0x0038:
            r9 = r20
        L_0x003a:
            r10 = r0 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L_0x0040
            r10 = r2
            goto L_0x0042
        L_0x0040:
            r10 = r21
        L_0x0042:
            r11 = r0 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L_0x004b
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            goto L_0x004d
        L_0x004b:
            r6 = r22
        L_0x004d:
            r11 = r0 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L_0x0053
            r11 = r2
            goto L_0x0055
        L_0x0053:
            r11 = r23
        L_0x0055:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x005b
            r12 = r2
            goto L_0x005d
        L_0x005b:
            r12 = r24
        L_0x005d:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L_0x0062
            goto L_0x0064
        L_0x0062:
            r2 = r25
        L_0x0064:
            r14 = r13
            r15 = r1
            r16 = r3
            r17 = r4
            r18 = r5
            r19 = r7
            r20 = r8
            r21 = r9
            r22 = r10
            r23 = r6
            r24 = r11
            r25 = r12
            r26 = r2
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.bean.BannerData.<init>(java.lang.String, java.lang.String, com.transsion.shorttv_pugc.bean.Image, int, boolean, java.lang.String, int, java.lang.Boolean, java.lang.Integer, java.lang.String, com.transsion.shorttv_pugc.bean.Subject, com.transsion.ad.monopoly.model.AdPlans, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
