/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.blankj.utilcode.util.c0;
import com.blankj.utilcode.util.u;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.search.bean.HotCover;
import com.transsion.search.bean.HotSubject$a;
import java.util.Calendar;
import java.util.Date;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class HotSubject
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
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

    static {
        HotSubject$a hotSubject$a = new HotSubject$a();
        CREATOR = hotSubject$a;
    }

    public HotSubject(String string2, Integer n8, String string3, String string4, String string5, String string6, HotCover hotCover, String string7, String string8, String string9, VipInfo vipInfo) {
        this.subjectId = string2;
        this.subjectType = n8;
        this.title = string3;
        this.ops = string4;
        this.releaseDate = string5;
        this.genre = string6;
        this.cover = hotCover;
        this.countryName = string7;
        this.imdbRatingValue = string8;
        this.corner = string9;
        this.vipInfo = vipInfo;
    }

    public /* synthetic */ HotSubject(String string2, Integer n8, String string3, String string4, String string5, String string6, HotCover hotCover, String string7, String string8, String string9, VipInfo vipInfo, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9;
        int n11 = n9 & 0x200;
        String string10 = n11 != 0 ? null : string9;
        VipInfo vipInfo2 = (n10 &= 0x400) != 0 ? null : vipInfo;
        this(string2, n8, string3, string4, string5, string6, hotCover, string7, string8, string10, vipInfo2);
    }

    public static /* synthetic */ HotSubject copy$default(HotSubject hotSubject, String string2, Integer n8, String string3, String string4, String string5, String string6, HotCover hotCover, String string7, String string8, String string9, VipInfo vipInfo, int n9, Object object) {
        HotSubject hotSubject2 = hotSubject;
        int n10 = n9;
        int n11 = n9 & 1;
        String string10 = n11 != 0 ? hotSubject.subjectId : string2;
        int n12 = n10 & 2;
        Integer n13 = n12 != 0 ? hotSubject2.subjectType : n8;
        int n14 = n10 & 4;
        String string11 = n14 != 0 ? hotSubject2.title : string3;
        int n15 = n10 & 8;
        String string12 = n15 != 0 ? hotSubject2.ops : string4;
        int n16 = n10 & 0x10;
        String string13 = n16 != 0 ? hotSubject2.releaseDate : string5;
        int n17 = n10 & 0x20;
        String string14 = n17 != 0 ? hotSubject2.genre : string6;
        int n18 = n10 & 0x40;
        HotCover hotCover2 = n18 != 0 ? hotSubject2.cover : hotCover;
        int n19 = n10 & 0x80;
        String string15 = n19 != 0 ? hotSubject2.countryName : string7;
        int n20 = n10 & 0x100;
        String string16 = n20 != 0 ? hotSubject2.imdbRatingValue : string8;
        int n21 = n10 & 0x200;
        String string17 = n21 != 0 ? hotSubject2.corner : string9;
        VipInfo vipInfo2 = (n10 &= 0x400) != 0 ? hotSubject2.vipInfo : vipInfo;
        string2 = string10;
        n8 = n13;
        string3 = string11;
        string4 = string12;
        string5 = string13;
        string6 = string14;
        hotCover = hotCover2;
        string7 = string15;
        string8 = string16;
        string9 = string17;
        vipInfo = vipInfo2;
        return hotSubject.copy(string10, n13, string11, string12, string13, string14, hotCover2, string15, string16, string17, vipInfo2);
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

    public final HotSubject copy(String string2, Integer n8, String string3, String string4, String string5, String string6, HotCover hotCover, String string7, String string8, String string9, VipInfo vipInfo) {
        HotSubject hotSubject = new HotSubject(string2, n8, string3, string4, string5, string6, hotCover, string7, string8, string9, vipInfo);
        return hotSubject;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof HotSubject;
        if (!bl2) {
            return false;
        }
        object = (HotSubject)object;
        Object object2 = this.subjectId;
        Object object3 = ((HotSubject)object).subjectId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subjectType;
        object3 = ((HotSubject)object).subjectType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object3 = ((HotSubject)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ops;
        object3 = ((HotSubject)object).ops;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.releaseDate;
        object3 = ((HotSubject)object).releaseDate;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.genre;
        object3 = ((HotSubject)object).genre;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.cover;
        object3 = ((HotSubject)object).cover;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.countryName;
        object3 = ((HotSubject)object).countryName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.imdbRatingValue;
        object3 = ((HotSubject)object).imdbRatingValue;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.corner;
        object3 = ((HotSubject)object).corner;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.vipInfo;
        object = ((HotSubject)object).vipInfo;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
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
        String string2;
        Object object = c0.l(this.releaseDate, "yyyy-MM-dd");
        String[] stringArray = Calendar.getInstance();
        stringArray.setTime((Date)object);
        object = new SpannableStringBuilder();
        int n8 = 1;
        stringArray = String.valueOf(stringArray.get(n8));
        ((SpannableStringBuilder)object).append((CharSequence)stringArray);
        stringArray = this.countryName;
        boolean bl = TextUtils.isEmpty((CharSequence)stringArray);
        String string3 = " \u00b7 ";
        if (!bl) {
            stringArray = ((SpannableStringBuilder)object).append(string3);
            string2 = this.countryName;
            stringArray.append(string2);
        }
        stringArray = this.genre;
        string2 = ",";
        if ((stringArray = u.a((String)stringArray, string2)) != null) {
            for (String string4 : stringArray) {
                SpannableStringBuilder spannableStringBuilder = ((SpannableStringBuilder)object).append(string3);
                spannableStringBuilder.append(string4);
            }
        }
        object = ((SpannableStringBuilder)object).toString();
        Intrinsics.g(object, "toString(...)");
        return object;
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
        int n8;
        int n9;
        String string2 = this.subjectId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.subjectType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.title;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ops;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.releaseDate;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.genre;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.cover;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((HotCover)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.countryName;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.imdbRatingValue;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.corner;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.vipInfo;
        if (object != null) {
            n10 = ((VipInfo)object).hashCode();
        }
        return n9 + n10;
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean isMusicType() {
        void var2_5;
        int n8;
        Integer n9 = this.subjectType;
        SubjectType subjectType = SubjectType.MUSIC;
        Integer n10 = null;
        if (subjectType != null) {
            n8 = subjectType.getValue();
            Integer n11 = n8;
        } else {
            n8 = 0;
            Object var2_4 = null;
        }
        boolean bl = Intrinsics.c(n9, var2_5);
        if (bl) return true;
        n9 = this.subjectType;
        SubjectType subjectType2 = SubjectType.AUDIO;
        if (subjectType2 != null) {
            n8 = subjectType2.getValue();
            n10 = n8;
        }
        if (!(bl = Intrinsics.c(n9, n10))) return false;
        return true;
    }

    public final void setCorner(String string2) {
        this.corner = string2;
    }

    public final void setCountryName(String string2) {
        this.countryName = string2;
    }

    public final void setCover(HotCover hotCover) {
        this.cover = hotCover;
    }

    public final void setGenre(String string2) {
        this.genre = string2;
    }

    public final void setImdbRatingValue(String string2) {
        this.imdbRatingValue = string2;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setReleaseDate(String string2) {
        this.releaseDate = string2;
    }

    public final void setSubjectId(String string2) {
        this.subjectId = string2;
    }

    public final void setSubjectType(Integer n8) {
        this.subjectType = n8;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public final void setVipInfo(VipInfo vipInfo) {
        this.vipInfo = vipInfo;
    }

    public String toString() {
        String string2 = this.subjectId;
        Integer n8 = this.subjectType;
        String string3 = this.title;
        String string4 = this.ops;
        String string5 = this.releaseDate;
        String string6 = this.genre;
        HotCover hotCover = this.cover;
        String string7 = this.countryName;
        String string8 = this.imdbRatingValue;
        String string9 = this.corner;
        VipInfo vipInfo = this.vipInfo;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HotSubject(subjectId=");
        stringBuilder.append(string2);
        stringBuilder.append(", subjectType=");
        stringBuilder.append(n8);
        stringBuilder.append(", title=");
        stringBuilder.append(string3);
        stringBuilder.append(", ops=");
        stringBuilder.append(string4);
        stringBuilder.append(", releaseDate=");
        stringBuilder.append(string5);
        stringBuilder.append(", genre=");
        stringBuilder.append(string6);
        stringBuilder.append(", cover=");
        stringBuilder.append(hotCover);
        stringBuilder.append(", countryName=");
        stringBuilder.append(string7);
        stringBuilder.append(", imdbRatingValue=");
        stringBuilder.append(string8);
        stringBuilder.append(", corner=");
        stringBuilder.append(string9);
        stringBuilder.append(", vipInfo=");
        stringBuilder.append(vipInfo);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final Subject transferSubject() {
        String string2 = this.subjectId;
        Integer n8 = this.subjectType;
        String string3 = this.title;
        String string4 = this.ops;
        String string5 = this.releaseDate;
        String string6 = this.genre;
        String string7 = this.countryName;
        String string8 = this.imdbRatingValue;
        String string9 = this.corner;
        Subject subject = new Subject(string2, n8, string3, string7, null, string5, null, null, null, string6, null, null, string8, null, null, null, null, null, null, string4, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, 0L, null, null, 0L, null, 0, false, null, 0, null, null, null, string9, null, 0, null, null, null, null, null, null, -528944, 0x7FBFFFF, null);
        return subject;
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.subjectId;
        parcel.writeString((String)object);
        object = this.subjectType;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = (Integer)object;
            parcel.writeInt(n10);
        }
        object = this.title;
        parcel.writeString((String)object);
        object = this.ops;
        parcel.writeString((String)object);
        object = this.releaseDate;
        parcel.writeString((String)object);
        object = this.genre;
        parcel.writeString((String)object);
        object = this.cover;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((HotCover)object).writeToParcel(parcel, n8);
        }
        object = this.countryName;
        parcel.writeString((String)object);
        object = this.imdbRatingValue;
        parcel.writeString((String)object);
        object = this.corner;
        parcel.writeString((String)object);
        object = this.vipInfo;
        parcel.writeParcelable((Parcelable)object, n8);
    }
}

