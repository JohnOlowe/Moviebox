package com.transsion.ad.monopoly.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.ad.db.pslink.PsLinkAdPlan;
import com.transsion.ad.ps.model.RecommendInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b'\b\b\u0018\u0000 \\2\u00020\u0001:\u0001]B¡\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0019¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010!J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010!J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010!J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010!J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010!J\u0012\u0010(\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010!Jª\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b5\u0010!J\u0010\u00106\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b6\u0010\u001fJ\u001a\u00109\u001a\u00020\u000e2\b\u00108\u001a\u0004\u0018\u000107HÖ\u0003¢\u0006\u0004\b9\u0010:R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010;\u001a\u0004\b<\u0010!R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010;\u001a\u0004\b=\u0010!\"\u0004\b>\u0010?R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010;\u001a\u0004\b@\u0010!\"\u0004\bA\u0010?R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010;\u001a\u0004\bB\u0010!\"\u0004\bC\u0010?R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010;\u001a\u0004\bD\u0010!\"\u0004\bE\u0010?R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010;\u001a\u0004\bF\u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010;\u001a\u0004\bG\u0010!R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010H\u001a\u0004\bI\u0010)\"\u0004\bJ\u0010KR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010L\u001a\u0004\bM\u0010+R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010N\u001a\u0004\bO\u0010-\"\u0004\bP\u0010QR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010R\u001a\u0004\bS\u0010/\"\u0004\bT\u0010UR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010V\u001a\u0004\bW\u00101\"\u0004\bX\u0010YR$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010;\u001a\u0004\bZ\u0010!\"\u0004\b[\u0010?¨\u0006^"}, d2 = {"Lcom/transsion/ad/monopoly/model/AdMaterialList;", "Landroid/os/Parcelable;", "", "id", "type", "title", "desc", "buttonText", "h5Link", "deeplink", "Lcom/transsion/ad/monopoly/model/MbAdImage;", "image", "Lcom/transsion/ad/monopoly/model/MbAdVideo;", "video", "", "downloadMaterialSuccess", "Lcom/transsion/ad/ps/model/RecommendInfo;", "psRecommendInfo", "Lcom/transsion/ad/db/pslink/PsLinkAdPlan;", "psLinkAdPlan", "psLink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/ad/monopoly/model/MbAdImage;Lcom/transsion/ad/monopoly/model/MbAdVideo;ZLcom/transsion/ad/ps/model/RecommendInfo;Lcom/transsion/ad/db/pslink/PsLinkAdPlan;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()Lcom/transsion/ad/monopoly/model/MbAdImage;", "component9", "()Lcom/transsion/ad/monopoly/model/MbAdVideo;", "component10", "()Z", "component11", "()Lcom/transsion/ad/ps/model/RecommendInfo;", "component12", "()Lcom/transsion/ad/db/pslink/PsLinkAdPlan;", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/ad/monopoly/model/MbAdImage;Lcom/transsion/ad/monopoly/model/MbAdVideo;ZLcom/transsion/ad/ps/model/RecommendInfo;Lcom/transsion/ad/db/pslink/PsLinkAdPlan;Ljava/lang/String;)Lcom/transsion/ad/monopoly/model/AdMaterialList;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getType", "setType", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getDesc", "setDesc", "getButtonText", "setButtonText", "getH5Link", "getDeeplink", "Lcom/transsion/ad/monopoly/model/MbAdImage;", "getImage", "setImage", "(Lcom/transsion/ad/monopoly/model/MbAdImage;)V", "Lcom/transsion/ad/monopoly/model/MbAdVideo;", "getVideo", "Z", "getDownloadMaterialSuccess", "setDownloadMaterialSuccess", "(Z)V", "Lcom/transsion/ad/ps/model/RecommendInfo;", "getPsRecommendInfo", "setPsRecommendInfo", "(Lcom/transsion/ad/ps/model/RecommendInfo;)V", "Lcom/transsion/ad/db/pslink/PsLinkAdPlan;", "getPsLinkAdPlan", "setPsLinkAdPlan", "(Lcom/transsion/ad/db/pslink/PsLinkAdPlan;)V", "getPsLink", "setPsLink", "Companion", "a", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class AdMaterialList implements Parcelable {
    public static final Parcelable.Creator<AdMaterialList> CREATOR = new b();
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final String NON_AD_TYPE_TEXT = "TextAdMaterial";
    public static final String NON_AD_TYPE_VIDEO = "VideoAdMaterial";
    private String buttonText;
    private final String deeplink;
    private String desc;
    private boolean downloadMaterialSuccess;
    private final String h5Link;

    /* renamed from: id  reason: collision with root package name */
    private final String f51518id;
    private MbAdImage image;
    private String psLink;
    private PsLinkAdPlan psLinkAdPlan;
    private RecommendInfo psRecommendInfo;
    private String title;
    private String type;
    private final MbAdVideo video;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements Parcelable.Creator {
        /* renamed from: a */
        public final AdMaterialList createFromParcel(Parcel parcel) {
            MbAdImage mbAdImage;
            MbAdVideo mbAdVideo;
            boolean z10;
            RecommendInfo recommendInfo;
            Parcel parcel2 = parcel;
            Intrinsics.h(parcel2, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            String readString7 = parcel.readString();
            PsLinkAdPlan psLinkAdPlan = null;
            if (parcel.readInt() == 0) {
                mbAdImage = null;
            } else {
                mbAdImage = MbAdImage.CREATOR.createFromParcel(parcel2);
            }
            MbAdImage mbAdImage2 = mbAdImage;
            if (parcel.readInt() == 0) {
                mbAdVideo = null;
            } else {
                mbAdVideo = MbAdVideo.CREATOR.createFromParcel(parcel2);
            }
            MbAdVideo mbAdVideo2 = mbAdVideo;
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z11 = z10;
            if (parcel.readInt() == 0) {
                recommendInfo = null;
            } else {
                recommendInfo = RecommendInfo.CREATOR.createFromParcel(parcel2);
            }
            RecommendInfo recommendInfo2 = recommendInfo;
            if (parcel.readInt() != 0) {
                psLinkAdPlan = PsLinkAdPlan.CREATOR.createFromParcel(parcel2);
            }
            return new AdMaterialList(readString, readString2, readString3, readString4, readString5, readString6, readString7, mbAdImage2, mbAdVideo2, z11, recommendInfo2, psLinkAdPlan, parcel.readString());
        }

        /* renamed from: b */
        public final AdMaterialList[] newArray(int i11) {
            return new AdMaterialList[i11];
        }
    }

    public AdMaterialList() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (MbAdImage) null, (MbAdVideo) null, false, (RecommendInfo) null, (PsLinkAdPlan) null, (String) null, 8191, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ AdMaterialList copy$default(AdMaterialList adMaterialList, String str, String str2, String str3, String str4, String str5, String str6, String str7, MbAdImage mbAdImage, MbAdVideo mbAdVideo, boolean z10, RecommendInfo recommendInfo, PsLinkAdPlan psLinkAdPlan2, String str8, int i11, Object obj) {
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        MbAdImage mbAdImage2;
        MbAdVideo mbAdVideo2;
        boolean z11;
        RecommendInfo recommendInfo2;
        PsLinkAdPlan psLinkAdPlan3;
        String str16;
        AdMaterialList adMaterialList2 = adMaterialList;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str9 = adMaterialList2.f51518id;
        } else {
            str9 = str;
        }
        if ((i12 & 2) != 0) {
            str10 = adMaterialList2.type;
        } else {
            str10 = str2;
        }
        if ((i12 & 4) != 0) {
            str11 = adMaterialList2.title;
        } else {
            str11 = str3;
        }
        if ((i12 & 8) != 0) {
            str12 = adMaterialList2.desc;
        } else {
            str12 = str4;
        }
        if ((i12 & 16) != 0) {
            str13 = adMaterialList2.buttonText;
        } else {
            str13 = str5;
        }
        if ((i12 & 32) != 0) {
            str14 = adMaterialList2.h5Link;
        } else {
            str14 = str6;
        }
        if ((i12 & 64) != 0) {
            str15 = adMaterialList2.deeplink;
        } else {
            str15 = str7;
        }
        if ((i12 & 128) != 0) {
            mbAdImage2 = adMaterialList2.image;
        } else {
            mbAdImage2 = mbAdImage;
        }
        if ((i12 & 256) != 0) {
            mbAdVideo2 = adMaterialList2.video;
        } else {
            mbAdVideo2 = mbAdVideo;
        }
        if ((i12 & 512) != 0) {
            z11 = adMaterialList2.downloadMaterialSuccess;
        } else {
            z11 = z10;
        }
        if ((i12 & 1024) != 0) {
            recommendInfo2 = adMaterialList2.psRecommendInfo;
        } else {
            recommendInfo2 = recommendInfo;
        }
        if ((i12 & 2048) != 0) {
            psLinkAdPlan3 = adMaterialList2.psLinkAdPlan;
        } else {
            psLinkAdPlan3 = psLinkAdPlan2;
        }
        if ((i12 & 4096) != 0) {
            str16 = adMaterialList2.psLink;
        } else {
            str16 = str8;
        }
        return adMaterialList.copy(str9, str10, str11, str12, str13, str14, str15, mbAdImage2, mbAdVideo2, z11, recommendInfo2, psLinkAdPlan3, str16);
    }

    public final String component1() {
        return this.f51518id;
    }

    public final boolean component10() {
        return this.downloadMaterialSuccess;
    }

    public final RecommendInfo component11() {
        return this.psRecommendInfo;
    }

    public final PsLinkAdPlan component12() {
        return this.psLinkAdPlan;
    }

    public final String component13() {
        return this.psLink;
    }

    public final String component2() {
        return this.type;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.desc;
    }

    public final String component5() {
        return this.buttonText;
    }

    public final String component6() {
        return this.h5Link;
    }

    public final String component7() {
        return this.deeplink;
    }

    public final MbAdImage component8() {
        return this.image;
    }

    public final MbAdVideo component9() {
        return this.video;
    }

    public final AdMaterialList copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, MbAdImage mbAdImage, MbAdVideo mbAdVideo, boolean z10, RecommendInfo recommendInfo, PsLinkAdPlan psLinkAdPlan2, String str8) {
        return new AdMaterialList(str, str2, str3, str4, str5, str6, str7, mbAdImage, mbAdVideo, z10, recommendInfo, psLinkAdPlan2, str8);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdMaterialList)) {
            return false;
        }
        AdMaterialList adMaterialList = (AdMaterialList) obj;
        if (Intrinsics.c(this.f51518id, adMaterialList.f51518id) && Intrinsics.c(this.type, adMaterialList.type) && Intrinsics.c(this.title, adMaterialList.title) && Intrinsics.c(this.desc, adMaterialList.desc) && Intrinsics.c(this.buttonText, adMaterialList.buttonText) && Intrinsics.c(this.h5Link, adMaterialList.h5Link) && Intrinsics.c(this.deeplink, adMaterialList.deeplink) && Intrinsics.c(this.image, adMaterialList.image) && Intrinsics.c(this.video, adMaterialList.video) && this.downloadMaterialSuccess == adMaterialList.downloadMaterialSuccess && Intrinsics.c(this.psRecommendInfo, adMaterialList.psRecommendInfo) && Intrinsics.c(this.psLinkAdPlan, adMaterialList.psLinkAdPlan) && Intrinsics.c(this.psLink, adMaterialList.psLink)) {
            return true;
        }
        return false;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final boolean getDownloadMaterialSuccess() {
        return this.downloadMaterialSuccess;
    }

    public final String getH5Link() {
        return this.h5Link;
    }

    public final String getId() {
        return this.f51518id;
    }

    public final MbAdImage getImage() {
        return this.image;
    }

    public final String getPsLink() {
        return this.psLink;
    }

    public final PsLinkAdPlan getPsLinkAdPlan() {
        return this.psLinkAdPlan;
    }

    public final RecommendInfo getPsRecommendInfo() {
        return this.psRecommendInfo;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public final MbAdVideo getVideo() {
        return this.video;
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
        String str = this.f51518id;
        int i22 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i23 = i11 * 31;
        String str2 = this.type;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i24 = (i23 + i12) * 31;
        String str3 = this.title;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i25 = (i24 + i13) * 31;
        String str4 = this.desc;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i26 = (i25 + i14) * 31;
        String str5 = this.buttonText;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i27 = (i26 + i15) * 31;
        String str6 = this.h5Link;
        if (str6 == null) {
            i16 = 0;
        } else {
            i16 = str6.hashCode();
        }
        int i28 = (i27 + i16) * 31;
        String str7 = this.deeplink;
        if (str7 == null) {
            i17 = 0;
        } else {
            i17 = str7.hashCode();
        }
        int i29 = (i28 + i17) * 31;
        MbAdImage mbAdImage = this.image;
        if (mbAdImage == null) {
            i18 = 0;
        } else {
            i18 = mbAdImage.hashCode();
        }
        int i30 = (i29 + i18) * 31;
        MbAdVideo mbAdVideo = this.video;
        if (mbAdVideo == null) {
            i19 = 0;
        } else {
            i19 = mbAdVideo.hashCode();
        }
        int a11 = (((i30 + i19) * 31) + e.a(this.downloadMaterialSuccess)) * 31;
        RecommendInfo recommendInfo = this.psRecommendInfo;
        if (recommendInfo == null) {
            i20 = 0;
        } else {
            i20 = recommendInfo.hashCode();
        }
        int i31 = (a11 + i20) * 31;
        PsLinkAdPlan psLinkAdPlan2 = this.psLinkAdPlan;
        if (psLinkAdPlan2 == null) {
            i21 = 0;
        } else {
            i21 = psLinkAdPlan2.hashCode();
        }
        int i32 = (i31 + i21) * 31;
        String str8 = this.psLink;
        if (str8 != null) {
            i22 = str8.hashCode();
        }
        return i32 + i22;
    }

    public final void setButtonText(String str) {
        this.buttonText = str;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setDownloadMaterialSuccess(boolean z10) {
        this.downloadMaterialSuccess = z10;
    }

    public final void setImage(MbAdImage mbAdImage) {
        this.image = mbAdImage;
    }

    public final void setPsLink(String str) {
        this.psLink = str;
    }

    public final void setPsLinkAdPlan(PsLinkAdPlan psLinkAdPlan2) {
        this.psLinkAdPlan = psLinkAdPlan2;
    }

    public final void setPsRecommendInfo(RecommendInfo recommendInfo) {
        this.psRecommendInfo = recommendInfo;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public String toString() {
        String str = this.f51518id;
        String str2 = this.type;
        String str3 = this.title;
        String str4 = this.desc;
        String str5 = this.buttonText;
        String str6 = this.h5Link;
        String str7 = this.deeplink;
        MbAdImage mbAdImage = this.image;
        MbAdVideo mbAdVideo = this.video;
        boolean z10 = this.downloadMaterialSuccess;
        RecommendInfo recommendInfo = this.psRecommendInfo;
        PsLinkAdPlan psLinkAdPlan2 = this.psLinkAdPlan;
        String str8 = this.psLink;
        return "AdMaterialList(id=" + str + ", type=" + str2 + ", title=" + str3 + ", desc=" + str4 + ", buttonText=" + str5 + ", h5Link=" + str6 + ", deeplink=" + str7 + ", image=" + mbAdImage + ", video=" + mbAdVideo + ", downloadMaterialSuccess=" + z10 + ", psRecommendInfo=" + recommendInfo + ", psLinkAdPlan=" + psLinkAdPlan2 + ", psLink=" + str8 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.f51518id);
        parcel.writeString(this.type);
        parcel.writeString(this.title);
        parcel.writeString(this.desc);
        parcel.writeString(this.buttonText);
        parcel.writeString(this.h5Link);
        parcel.writeString(this.deeplink);
        MbAdImage mbAdImage = this.image;
        if (mbAdImage == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mbAdImage.writeToParcel(parcel, i11);
        }
        MbAdVideo mbAdVideo = this.video;
        if (mbAdVideo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mbAdVideo.writeToParcel(parcel, i11);
        }
        parcel.writeInt(this.downloadMaterialSuccess ? 1 : 0);
        RecommendInfo recommendInfo = this.psRecommendInfo;
        if (recommendInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            recommendInfo.writeToParcel(parcel, i11);
        }
        PsLinkAdPlan psLinkAdPlan2 = this.psLinkAdPlan;
        if (psLinkAdPlan2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            psLinkAdPlan2.writeToParcel(parcel, i11);
        }
        parcel.writeString(this.psLink);
    }

    public AdMaterialList(String str, String str2, String str3, String str4, String str5, String str6, String str7, MbAdImage mbAdImage, MbAdVideo mbAdVideo, boolean z10, RecommendInfo recommendInfo, PsLinkAdPlan psLinkAdPlan2, String str8) {
        this.f51518id = str;
        this.type = str2;
        this.title = str3;
        this.desc = str4;
        this.buttonText = str5;
        this.h5Link = str6;
        this.deeplink = str7;
        this.image = mbAdImage;
        this.video = mbAdVideo;
        this.downloadMaterialSuccess = z10;
        this.psRecommendInfo = recommendInfo;
        this.psLinkAdPlan = psLinkAdPlan2;
        this.psLink = str8;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ AdMaterialList(java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, com.transsion.ad.monopoly.model.MbAdImage r22, com.transsion.ad.monopoly.model.MbAdVideo r23, boolean r24, com.transsion.ad.ps.model.RecommendInfo r25, com.transsion.ad.db.pslink.PsLinkAdPlan r26, java.lang.String r27, int r28, kotlin.jvm.internal.DefaultConstructorMarker r29) {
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
            r11 = 0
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
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.model.AdMaterialList.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.transsion.ad.monopoly.model.MbAdImage, com.transsion.ad.monopoly.model.MbAdVideo, boolean, com.transsion.ad.ps.model.RecommendInfo, com.transsion.ad.db.pslink.PsLinkAdPlan, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
