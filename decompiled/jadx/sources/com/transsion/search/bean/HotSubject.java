package com.transsion.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.blankj.utilcode.util.c0;
import com.blankj.utilcode.util.u;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.LayoutStyle;
import com.transsion.moviedetailapi.bean.PlayUrl;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.SubjectDl;
import com.transsion.moviedetailapi.bean.SubjectGameInfo;
import com.transsion.moviedetailapi.bean.Trailer;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001By\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u00102\u001a\u00020\u0003J\u0006\u00103\u001a\u000204J\u0006\u00105\u001a\u000206J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0001\u0010B\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u0010CJ\u0006\u0010D\u001a\u00020\u0005J\u0013\u0010E\u001a\u0002062\b\u0010F\u001a\u0004\u0018\u00010GHÖ\u0003J\t\u0010H\u001a\u00020\u0005HÖ\u0001J\t\u0010I\u001a\u00020\u0003HÖ\u0001J\u0016\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020\u0005R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0014\"\u0004\b\u001d\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b\u001f\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0014\"\u0004\b!\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0014\"\u0004\b#\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0014\"\u0004\b)\u0010\u0016R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0014\"\u0004\b+\u0010\u0016R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0014\"\u0004\b-\u0010\u0016R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u0006O"}, d2 = {"Lcom/transsion/search/bean/HotSubject;", "Landroid/os/Parcelable;", "subjectId", "", "subjectType", "", "title", "ops", "releaseDate", "genre", "cover", "Lcom/transsion/search/bean/HotCover;", "countryName", "imdbRatingValue", "corner", "vipInfo", "Lcom/transsion/baselib/db/download/VipInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/search/bean/HotCover;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/baselib/db/download/VipInfo;)V", "getSubjectId", "()Ljava/lang/String;", "setSubjectId", "(Ljava/lang/String;)V", "getSubjectType", "()Ljava/lang/Integer;", "setSubjectType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTitle", "setTitle", "getOps", "setOps", "getReleaseDate", "setReleaseDate", "getGenre", "setGenre", "getCover", "()Lcom/transsion/search/bean/HotCover;", "setCover", "(Lcom/transsion/search/bean/HotCover;)V", "getCountryName", "setCountryName", "getImdbRatingValue", "setImdbRatingValue", "getCorner", "setCorner", "getVipInfo", "()Lcom/transsion/baselib/db/download/VipInfo;", "setVipInfo", "(Lcom/transsion/baselib/db/download/VipInfo;)V", "getDisplayFull", "transferSubject", "Lcom/transsion/moviedetailapi/bean/Subject;", "isMusicType", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/search/bean/HotCover;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/baselib/db/download/VipInfo;)Lcom/transsion/search/bean/HotSubject;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
@Keep
/* compiled from: source */
public final class HotSubject implements Parcelable {
    public static final Parcelable.Creator<HotSubject> CREATOR = new a();
    private String corner;
    private String countryName;
    private HotCover cover;
    private String genre;
    private String imdbRatingValue;
    private String ops;
    private String releaseDate;
    private String subjectId;
    private Integer subjectType;
    private String title;
    private VipInfo vipInfo;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final HotSubject createFromParcel(Parcel parcel) {
            Integer num;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            HotCover hotCover = null;
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            if (parcel.readInt() != 0) {
                hotCover = HotCover.CREATOR.createFromParcel(parcel);
            }
            return new HotSubject(readString, num, readString2, readString3, readString4, readString5, hotCover, parcel.readString(), parcel.readString(), parcel.readString(), (VipInfo) parcel.readParcelable(HotSubject.class.getClassLoader()));
        }

        /* renamed from: b */
        public final HotSubject[] newArray(int i11) {
            return new HotSubject[i11];
        }
    }

    public HotSubject(String str, Integer num, String str2, String str3, String str4, String str5, HotCover hotCover, String str6, String str7, String str8, VipInfo vipInfo2) {
        this.subjectId = str;
        this.subjectType = num;
        this.title = str2;
        this.ops = str3;
        this.releaseDate = str4;
        this.genre = str5;
        this.cover = hotCover;
        this.countryName = str6;
        this.imdbRatingValue = str7;
        this.corner = str8;
        this.vipInfo = vipInfo2;
    }

    public static /* synthetic */ HotSubject copy$default(HotSubject hotSubject, String str, Integer num, String str2, String str3, String str4, String str5, HotCover hotCover, String str6, String str7, String str8, VipInfo vipInfo2, int i11, Object obj) {
        String str9;
        Integer num2;
        String str10;
        String str11;
        String str12;
        String str13;
        HotCover hotCover2;
        String str14;
        String str15;
        String str16;
        VipInfo vipInfo3;
        HotSubject hotSubject2 = hotSubject;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str9 = hotSubject2.subjectId;
        } else {
            str9 = str;
        }
        if ((i12 & 2) != 0) {
            num2 = hotSubject2.subjectType;
        } else {
            num2 = num;
        }
        if ((i12 & 4) != 0) {
            str10 = hotSubject2.title;
        } else {
            str10 = str2;
        }
        if ((i12 & 8) != 0) {
            str11 = hotSubject2.ops;
        } else {
            str11 = str3;
        }
        if ((i12 & 16) != 0) {
            str12 = hotSubject2.releaseDate;
        } else {
            str12 = str4;
        }
        if ((i12 & 32) != 0) {
            str13 = hotSubject2.genre;
        } else {
            str13 = str5;
        }
        if ((i12 & 64) != 0) {
            hotCover2 = hotSubject2.cover;
        } else {
            hotCover2 = hotCover;
        }
        if ((i12 & 128) != 0) {
            str14 = hotSubject2.countryName;
        } else {
            str14 = str6;
        }
        if ((i12 & 256) != 0) {
            str15 = hotSubject2.imdbRatingValue;
        } else {
            str15 = str7;
        }
        if ((i12 & 512) != 0) {
            str16 = hotSubject2.corner;
        } else {
            str16 = str8;
        }
        if ((i12 & 1024) != 0) {
            vipInfo3 = hotSubject2.vipInfo;
        } else {
            vipInfo3 = vipInfo2;
        }
        return hotSubject.copy(str9, num2, str10, str11, str12, str13, hotCover2, str14, str15, str16, vipInfo3);
    }

    public final String component1() {
        return this.subjectId;
    }

    public final String component10() {
        return this.corner;
    }

    public final VipInfo component11() {
        return this.vipInfo;
    }

    public final Integer component2() {
        return this.subjectType;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.ops;
    }

    public final String component5() {
        return this.releaseDate;
    }

    public final String component6() {
        return this.genre;
    }

    public final HotCover component7() {
        return this.cover;
    }

    public final String component8() {
        return this.countryName;
    }

    public final String component9() {
        return this.imdbRatingValue;
    }

    public final HotSubject copy(String str, Integer num, String str2, String str3, String str4, String str5, HotCover hotCover, String str6, String str7, String str8, VipInfo vipInfo2) {
        return new HotSubject(str, num, str2, str3, str4, str5, hotCover, str6, str7, str8, vipInfo2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HotSubject)) {
            return false;
        }
        HotSubject hotSubject = (HotSubject) obj;
        if (Intrinsics.c(this.subjectId, hotSubject.subjectId) && Intrinsics.c(this.subjectType, hotSubject.subjectType) && Intrinsics.c(this.title, hotSubject.title) && Intrinsics.c(this.ops, hotSubject.ops) && Intrinsics.c(this.releaseDate, hotSubject.releaseDate) && Intrinsics.c(this.genre, hotSubject.genre) && Intrinsics.c(this.cover, hotSubject.cover) && Intrinsics.c(this.countryName, hotSubject.countryName) && Intrinsics.c(this.imdbRatingValue, hotSubject.imdbRatingValue) && Intrinsics.c(this.corner, hotSubject.corner) && Intrinsics.c(this.vipInfo, hotSubject.vipInfo)) {
            return true;
        }
        return false;
    }

    public final String getCorner() {
        return this.corner;
    }

    public final String getCountryName() {
        return this.countryName;
    }

    public final HotCover getCover() {
        return this.cover;
    }

    public final String getDisplayFull() {
        Date l11 = c0.l(this.releaseDate, "yyyy-MM-dd");
        Calendar instance = Calendar.getInstance();
        instance.setTime(l11);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(String.valueOf(instance.get(1)));
        if (!TextUtils.isEmpty(this.countryName)) {
            spannableStringBuilder.append(" · ").append(this.countryName);
        }
        String[] a11 = u.a(this.genre, ",");
        if (a11 != null) {
            for (String append : a11) {
                spannableStringBuilder.append(" · ").append(append);
            }
        }
        String spannableStringBuilder2 = spannableStringBuilder.toString();
        Intrinsics.g(spannableStringBuilder2, "toString(...)");
        return spannableStringBuilder2;
    }

    public final String getGenre() {
        return this.genre;
    }

    public final String getImdbRatingValue() {
        return this.imdbRatingValue;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getReleaseDate() {
        return this.releaseDate;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final Integer getSubjectType() {
        return this.subjectType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final VipInfo getVipInfo() {
        return this.vipInfo;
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
        String str = this.subjectId;
        int i21 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i22 = i11 * 31;
        Integer num = this.subjectType;
        if (num == null) {
            i12 = 0;
        } else {
            i12 = num.hashCode();
        }
        int i23 = (i22 + i12) * 31;
        String str2 = this.title;
        if (str2 == null) {
            i13 = 0;
        } else {
            i13 = str2.hashCode();
        }
        int i24 = (i23 + i13) * 31;
        String str3 = this.ops;
        if (str3 == null) {
            i14 = 0;
        } else {
            i14 = str3.hashCode();
        }
        int i25 = (i24 + i14) * 31;
        String str4 = this.releaseDate;
        if (str4 == null) {
            i15 = 0;
        } else {
            i15 = str4.hashCode();
        }
        int i26 = (i25 + i15) * 31;
        String str5 = this.genre;
        if (str5 == null) {
            i16 = 0;
        } else {
            i16 = str5.hashCode();
        }
        int i27 = (i26 + i16) * 31;
        HotCover hotCover = this.cover;
        if (hotCover == null) {
            i17 = 0;
        } else {
            i17 = hotCover.hashCode();
        }
        int i28 = (i27 + i17) * 31;
        String str6 = this.countryName;
        if (str6 == null) {
            i18 = 0;
        } else {
            i18 = str6.hashCode();
        }
        int i29 = (i28 + i18) * 31;
        String str7 = this.imdbRatingValue;
        if (str7 == null) {
            i19 = 0;
        } else {
            i19 = str7.hashCode();
        }
        int i30 = (i29 + i19) * 31;
        String str8 = this.corner;
        if (str8 == null) {
            i20 = 0;
        } else {
            i20 = str8.hashCode();
        }
        int i31 = (i30 + i20) * 31;
        VipInfo vipInfo2 = this.vipInfo;
        if (vipInfo2 != null) {
            i21 = vipInfo2.hashCode();
        }
        return i31 + i21;
    }

    public final boolean isMusicType() {
        Integer num;
        Integer num2 = this.subjectType;
        SubjectType subjectType2 = SubjectType.MUSIC;
        Integer num3 = null;
        if (subjectType2 != null) {
            num = Integer.valueOf(subjectType2.getValue());
        } else {
            num = null;
        }
        if (!Intrinsics.c(num2, num)) {
            Integer num4 = this.subjectType;
            SubjectType subjectType3 = SubjectType.AUDIO;
            if (subjectType3 != null) {
                num3 = Integer.valueOf(subjectType3.getValue());
            }
            if (Intrinsics.c(num4, num3)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void setCorner(String str) {
        this.corner = str;
    }

    public final void setCountryName(String str) {
        this.countryName = str;
    }

    public final void setCover(HotCover hotCover) {
        this.cover = hotCover;
    }

    public final void setGenre(String str) {
        this.genre = str;
    }

    public final void setImdbRatingValue(String str) {
        this.imdbRatingValue = str;
    }

    public final void setOps(String str) {
        this.ops = str;
    }

    public final void setReleaseDate(String str) {
        this.releaseDate = str;
    }

    public final void setSubjectId(String str) {
        this.subjectId = str;
    }

    public final void setSubjectType(Integer num) {
        this.subjectType = num;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setVipInfo(VipInfo vipInfo2) {
        this.vipInfo = vipInfo2;
    }

    public String toString() {
        String str = this.subjectId;
        Integer num = this.subjectType;
        String str2 = this.title;
        String str3 = this.ops;
        String str4 = this.releaseDate;
        String str5 = this.genre;
        HotCover hotCover = this.cover;
        String str6 = this.countryName;
        String str7 = this.imdbRatingValue;
        String str8 = this.corner;
        VipInfo vipInfo2 = this.vipInfo;
        return "HotSubject(subjectId=" + str + ", subjectType=" + num + ", title=" + str2 + ", ops=" + str3 + ", releaseDate=" + str4 + ", genre=" + str5 + ", cover=" + hotCover + ", countryName=" + str6 + ", imdbRatingValue=" + str7 + ", corner=" + str8 + ", vipInfo=" + vipInfo2 + ")";
    }

    public final Subject transferSubject() {
        String str = this.releaseDate;
        String str2 = this.genre;
        return new Subject(this.subjectId, this.subjectType, this.title, this.countryName, (Cover) null, str, (String) null, (String) null, (Integer) null, str2, (List) null, (String) null, this.imdbRatingValue, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, this.ops, (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (SubjectGameInfo) null, (String) null, (List) null, this.corner, (String) null, 0, (Long) null, (Integer) null, (LayoutStyle) null, (PlayUrl) null, (Boolean) null, (VipInfo) null, -528944, 133955583, (DefaultConstructorMarker) null);
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.subjectId);
        Integer num = this.subjectType;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.title);
        parcel.writeString(this.ops);
        parcel.writeString(this.releaseDate);
        parcel.writeString(this.genre);
        HotCover hotCover = this.cover;
        if (hotCover == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            hotCover.writeToParcel(parcel, i11);
        }
        parcel.writeString(this.countryName);
        parcel.writeString(this.imdbRatingValue);
        parcel.writeString(this.corner);
        parcel.writeParcelable(this.vipInfo, i11);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ HotSubject(java.lang.String r16, java.lang.Integer r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, com.transsion.search.bean.HotCover r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, com.transsion.baselib.db.download.VipInfo r26, int r27, kotlin.jvm.internal.DefaultConstructorMarker r28) {
        /*
            r15 = this;
            r0 = r27
            r1 = r0 & 512(0x200, float:7.17E-43)
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r13 = r2
            goto L_0x000b
        L_0x0009:
            r13 = r25
        L_0x000b:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L_0x0011
            r14 = r2
            goto L_0x0013
        L_0x0011:
            r14 = r26
        L_0x0013:
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            r7 = r19
            r8 = r20
            r9 = r21
            r10 = r22
            r11 = r23
            r12 = r24
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.search.bean.HotSubject.<init>(java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.transsion.search.bean.HotCover, java.lang.String, java.lang.String, java.lang.String, com.transsion.baselib.db.download.VipInfo, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
