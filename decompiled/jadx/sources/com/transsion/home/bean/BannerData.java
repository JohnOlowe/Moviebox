package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.Subject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tools.zip.UnixStat;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b=\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010C\u001a\u00020\bHÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010E\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010*J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u000bHÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u0001\u0010L\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0002\u0010MJ\u0006\u0010N\u001a\u00020\u000bJ\u0013\u0010O\u001a\u00020\b2\b\u0010P\u001a\u0004\u0018\u00010QHÖ\u0003J\t\u0010R\u001a\u00020\u000bHÖ\u0001J\t\u0010S\u001a\u00020\u0003HÖ\u0001J\u0016\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020\u000bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010\t\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0010\n\u0002\u0010-\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0017\"\u0004\b/\u0010\u0019R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0017\"\u0004\b1\u0010\u0019R\u001a\u0010\u000e\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0017\"\u0004\b;\u0010\u0019R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006Y"}, d2 = {"Lcom/transsion/home/bean/BannerData;", "Landroid/os/Parcelable;", "content", "", "deepLink", "image", "Lcom/transsion/moviedetailapi/bean/Image;", "builtIn", "", "hasResource", "seenStatus", "", "ops", "subjectId", "subjectType", "subject", "Lcom/transsion/moviedetailapi/bean/Subject;", "objId", "biddingAdData", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/transsion/moviedetailapi/bean/Image;ZLjava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ILcom/transsion/moviedetailapi/bean/Subject;Ljava/lang/String;Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;)V", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "getDeepLink", "setDeepLink", "getImage", "()Lcom/transsion/moviedetailapi/bean/Image;", "setImage", "(Lcom/transsion/moviedetailapi/bean/Image;)V", "getBuiltIn", "()Z", "setBuiltIn", "(Z)V", "getHasResource", "()Ljava/lang/Boolean;", "setHasResource", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getSeenStatus", "()Ljava/lang/Integer;", "setSeenStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getOps", "setOps", "getSubjectId", "setSubjectId", "getSubjectType", "()I", "setSubjectType", "(I)V", "getSubject", "()Lcom/transsion/moviedetailapi/bean/Subject;", "setSubject", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "getObjId", "setObjId", "getBiddingAdData", "()Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "setBiddingAdData", "(Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/transsion/moviedetailapi/bean/Image;ZLjava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ILcom/transsion/moviedetailapi/bean/Subject;Ljava/lang/String;Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;)Lcom/transsion/home/bean/BannerData;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class BannerData implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<BannerData> CREATOR = new a();
    private transient BiddingIntermediateMaterialBean biddingAdData;
    private boolean builtIn;
    private String content;
    private String deepLink;
    private Boolean hasResource;
    private Image image;
    private String objId;
    private String ops;
    private Integer seenStatus;
    private Subject subject;
    private String subjectId;
    private int subjectType;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final BannerData createFromParcel(Parcel parcel) {
            boolean z10;
            Boolean bool;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            Image image = (Image) parcel.readSerializable();
            boolean z11 = false;
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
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
            return new BannerData(readString, readString2, image, z10, bool, num, parcel.readString(), parcel.readString(), parcel.readInt(), (Subject) parcel.readSerializable(), parcel.readString(), (BiddingIntermediateMaterialBean) parcel.readParcelable(BannerData.class.getClassLoader()));
        }

        /* renamed from: b */
        public final BannerData[] newArray(int i11) {
            return new BannerData[i11];
        }
    }

    public BannerData() {
        this((String) null, (String) null, (Image) null, false, (Boolean) null, (Integer) null, (String) null, (String) null, 0, (Subject) null, (String) null, (BiddingIntermediateMaterialBean) null, UnixStat.PERM_MASK, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ BannerData copy$default(BannerData bannerData, String str, String str2, Image image2, boolean z10, Boolean bool, Integer num, String str3, String str4, int i11, Subject subject2, String str5, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, int i12, Object obj) {
        String str6;
        String str7;
        Image image3;
        boolean z11;
        Boolean bool2;
        Integer num2;
        String str8;
        String str9;
        int i13;
        Subject subject3;
        String str10;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean2;
        BannerData bannerData2 = bannerData;
        int i14 = i12;
        if ((i14 & 1) != 0) {
            str6 = bannerData2.content;
        } else {
            str6 = str;
        }
        if ((i14 & 2) != 0) {
            str7 = bannerData2.deepLink;
        } else {
            str7 = str2;
        }
        if ((i14 & 4) != 0) {
            image3 = bannerData2.image;
        } else {
            image3 = image2;
        }
        if ((i14 & 8) != 0) {
            z11 = bannerData2.builtIn;
        } else {
            z11 = z10;
        }
        if ((i14 & 16) != 0) {
            bool2 = bannerData2.hasResource;
        } else {
            bool2 = bool;
        }
        if ((i14 & 32) != 0) {
            num2 = bannerData2.seenStatus;
        } else {
            num2 = num;
        }
        if ((i14 & 64) != 0) {
            str8 = bannerData2.ops;
        } else {
            str8 = str3;
        }
        if ((i14 & 128) != 0) {
            str9 = bannerData2.subjectId;
        } else {
            str9 = str4;
        }
        if ((i14 & 256) != 0) {
            i13 = bannerData2.subjectType;
        } else {
            i13 = i11;
        }
        if ((i14 & 512) != 0) {
            subject3 = bannerData2.subject;
        } else {
            subject3 = subject2;
        }
        if ((i14 & 1024) != 0) {
            str10 = bannerData2.objId;
        } else {
            str10 = str5;
        }
        if ((i14 & 2048) != 0) {
            biddingIntermediateMaterialBean2 = bannerData2.biddingAdData;
        } else {
            biddingIntermediateMaterialBean2 = biddingIntermediateMaterialBean;
        }
        return bannerData.copy(str6, str7, image3, z11, bool2, num2, str8, str9, i13, subject3, str10, biddingIntermediateMaterialBean2);
    }

    public final String component1() {
        return this.content;
    }

    public final Subject component10() {
        return this.subject;
    }

    public final String component11() {
        return this.objId;
    }

    public final BiddingIntermediateMaterialBean component12() {
        return this.biddingAdData;
    }

    public final String component2() {
        return this.deepLink;
    }

    public final Image component3() {
        return this.image;
    }

    public final boolean component4() {
        return this.builtIn;
    }

    public final Boolean component5() {
        return this.hasResource;
    }

    public final Integer component6() {
        return this.seenStatus;
    }

    public final String component7() {
        return this.ops;
    }

    public final String component8() {
        return this.subjectId;
    }

    public final int component9() {
        return this.subjectType;
    }

    public final BannerData copy(String str, String str2, Image image2, boolean z10, Boolean bool, Integer num, String str3, String str4, int i11, Subject subject2, String str5, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        return new BannerData(str, str2, image2, z10, bool, num, str3, str4, i11, subject2, str5, biddingIntermediateMaterialBean);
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
        if (Intrinsics.c(this.content, bannerData.content) && Intrinsics.c(this.deepLink, bannerData.deepLink) && Intrinsics.c(this.image, bannerData.image) && this.builtIn == bannerData.builtIn && Intrinsics.c(this.hasResource, bannerData.hasResource) && Intrinsics.c(this.seenStatus, bannerData.seenStatus) && Intrinsics.c(this.ops, bannerData.ops) && Intrinsics.c(this.subjectId, bannerData.subjectId) && this.subjectType == bannerData.subjectType && Intrinsics.c(this.subject, bannerData.subject) && Intrinsics.c(this.objId, bannerData.objId) && Intrinsics.c(this.biddingAdData, bannerData.biddingAdData)) {
            return true;
        }
        return false;
    }

    public final BiddingIntermediateMaterialBean getBiddingAdData() {
        return this.biddingAdData;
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

    public final String getObjId() {
        return this.objId;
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
        String str = this.content;
        int i20 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i21 = i11 * 31;
        String str2 = this.deepLink;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i22 = (i21 + i12) * 31;
        Image image2 = this.image;
        if (image2 == null) {
            i13 = 0;
        } else {
            i13 = image2.hashCode();
        }
        int a11 = (((i22 + i13) * 31) + e.a(this.builtIn)) * 31;
        Boolean bool = this.hasResource;
        if (bool == null) {
            i14 = 0;
        } else {
            i14 = bool.hashCode();
        }
        int i23 = (a11 + i14) * 31;
        Integer num = this.seenStatus;
        if (num == null) {
            i15 = 0;
        } else {
            i15 = num.hashCode();
        }
        int i24 = (i23 + i15) * 31;
        String str3 = this.ops;
        if (str3 == null) {
            i16 = 0;
        } else {
            i16 = str3.hashCode();
        }
        int i25 = (i24 + i16) * 31;
        String str4 = this.subjectId;
        if (str4 == null) {
            i17 = 0;
        } else {
            i17 = str4.hashCode();
        }
        int i26 = (((i25 + i17) * 31) + this.subjectType) * 31;
        Subject subject2 = this.subject;
        if (subject2 == null) {
            i18 = 0;
        } else {
            i18 = subject2.hashCode();
        }
        int i27 = (i26 + i18) * 31;
        String str5 = this.objId;
        if (str5 == null) {
            i19 = 0;
        } else {
            i19 = str5.hashCode();
        }
        int i28 = (i27 + i19) * 31;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.biddingAdData;
        if (biddingIntermediateMaterialBean != null) {
            i20 = biddingIntermediateMaterialBean.hashCode();
        }
        return i28 + i20;
    }

    public final void setBiddingAdData(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        this.biddingAdData = biddingIntermediateMaterialBean;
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

    public final void setObjId(String str) {
        this.objId = str;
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

    public String toString() {
        String str = this.content;
        String str2 = this.deepLink;
        Image image2 = this.image;
        boolean z10 = this.builtIn;
        Boolean bool = this.hasResource;
        Integer num = this.seenStatus;
        String str3 = this.ops;
        String str4 = this.subjectId;
        int i11 = this.subjectType;
        Subject subject2 = this.subject;
        String str5 = this.objId;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.biddingAdData;
        return "BannerData(content=" + str + ", deepLink=" + str2 + ", image=" + image2 + ", builtIn=" + z10 + ", hasResource=" + bool + ", seenStatus=" + num + ", ops=" + str3 + ", subjectId=" + str4 + ", subjectType=" + i11 + ", subject=" + subject2 + ", objId=" + str5 + ", biddingAdData=" + biddingIntermediateMaterialBean + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.content);
        parcel.writeString(this.deepLink);
        parcel.writeSerializable(this.image);
        parcel.writeInt(this.builtIn ? 1 : 0);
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
        parcel.writeString(this.subjectId);
        parcel.writeInt(this.subjectType);
        parcel.writeSerializable(this.subject);
        parcel.writeString(this.objId);
        parcel.writeParcelable(this.biddingAdData, i11);
    }

    public BannerData(String str, String str2, Image image2, boolean z10, Boolean bool, Integer num, String str3, String str4, int i11, Subject subject2, String str5, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        this.content = str;
        this.deepLink = str2;
        this.image = image2;
        this.builtIn = z10;
        this.hasResource = bool;
        this.seenStatus = num;
        this.ops = str3;
        this.subjectId = str4;
        this.subjectType = i11;
        this.subject = subject2;
        this.objId = str5;
        this.biddingAdData = biddingIntermediateMaterialBean;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ BannerData(java.lang.String r14, java.lang.String r15, com.transsion.moviedetailapi.bean.Image r16, boolean r17, java.lang.Boolean r18, java.lang.Integer r19, java.lang.String r20, java.lang.String r21, int r22, com.transsion.moviedetailapi.bean.Subject r23, java.lang.String r24, com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r25, int r26, kotlin.jvm.internal.DefaultConstructorMarker r27) {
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
            r7 = r2
            goto L_0x002a
        L_0x0028:
            r7 = r18
        L_0x002a:
            r8 = r0 & 32
            if (r8 == 0) goto L_0x0033
            java.lang.Integer r8 = java.lang.Integer.valueOf(r6)
            goto L_0x0035
        L_0x0033:
            r8 = r19
        L_0x0035:
            r9 = r0 & 64
            if (r9 == 0) goto L_0x003b
            r9 = r2
            goto L_0x003d
        L_0x003b:
            r9 = r20
        L_0x003d:
            r10 = r0 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L_0x0043
            r10 = r2
            goto L_0x0045
        L_0x0043:
            r10 = r21
        L_0x0045:
            r11 = r0 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L_0x004a
            goto L_0x004c
        L_0x004a:
            r6 = r22
        L_0x004c:
            r11 = r0 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L_0x0052
            r11 = r2
            goto L_0x0054
        L_0x0052:
            r11 = r23
        L_0x0054:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x005a
            r12 = r2
            goto L_0x005c
        L_0x005a:
            r12 = r24
        L_0x005c:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L_0x0061
            goto L_0x0063
        L_0x0061:
            r2 = r25
        L_0x0063:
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
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.bean.BannerData.<init>(java.lang.String, java.lang.String, com.transsion.moviedetailapi.bean.Image, boolean, java.lang.Boolean, java.lang.Integer, java.lang.String, java.lang.String, int, com.transsion.moviedetailapi.bean.Subject, java.lang.String, com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
