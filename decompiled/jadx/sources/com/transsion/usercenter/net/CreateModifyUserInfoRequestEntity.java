package com.transsion.usercenter.net;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b%\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003JY\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0006\u0010+\u001a\u00020\u0007J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u00020\u0007HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001J\u0016\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011R\u001a\u0010\t\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\u001a\u0010\n\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010\u0011R\u001a\u0010\u000b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0011¨\u00067"}, d2 = {"Lcom/transsion/usercenter/net/CreateModifyUserInfoRequestEntity;", "Landroid/os/Parcelable;", "nickname", "", "avatar", "newAvatarPath", "gender", "", "birthday", "country", "province", "city", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getNickname", "()Ljava/lang/String;", "setNickname", "(Ljava/lang/String;)V", "getAvatar", "setAvatar", "getNewAvatarPath", "setNewAvatarPath", "getGender", "()I", "setGender", "(I)V", "getBirthday", "setBirthday", "getCountry", "setCountry", "getProvince", "setProvince", "getCity", "setCity", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class CreateModifyUserInfoRequestEntity implements Parcelable {
    public static final Parcelable.Creator<CreateModifyUserInfoRequestEntity> CREATOR = new a();
    private String avatar;
    private String birthday;
    private String city;
    private String country;
    private int gender;
    private String newAvatarPath;
    private String nickname;
    private String province;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final CreateModifyUserInfoRequestEntity createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new CreateModifyUserInfoRequestEntity(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final CreateModifyUserInfoRequestEntity[] newArray(int i11) {
            return new CreateModifyUserInfoRequestEntity[i11];
        }
    }

    public CreateModifyUserInfoRequestEntity(String str, String str2, String str3, int i11, String str4, String str5, String str6, String str7) {
        Intrinsics.h(str, "nickname");
        Intrinsics.h(str2, "avatar");
        Intrinsics.h(str3, "newAvatarPath");
        Intrinsics.h(str4, "birthday");
        Intrinsics.h(str5, PlaceTypes.COUNTRY);
        Intrinsics.h(str6, "province");
        Intrinsics.h(str7, "city");
        this.nickname = str;
        this.avatar = str2;
        this.newAvatarPath = str3;
        this.gender = i11;
        this.birthday = str4;
        this.country = str5;
        this.province = str6;
        this.city = str7;
    }

    public static /* synthetic */ CreateModifyUserInfoRequestEntity copy$default(CreateModifyUserInfoRequestEntity createModifyUserInfoRequestEntity, String str, String str2, String str3, int i11, String str4, String str5, String str6, String str7, int i12, Object obj) {
        String str8;
        String str9;
        String str10;
        int i13;
        String str11;
        String str12;
        String str13;
        String str14;
        CreateModifyUserInfoRequestEntity createModifyUserInfoRequestEntity2 = createModifyUserInfoRequestEntity;
        int i14 = i12;
        if ((i14 & 1) != 0) {
            str8 = createModifyUserInfoRequestEntity2.nickname;
        } else {
            str8 = str;
        }
        if ((i14 & 2) != 0) {
            str9 = createModifyUserInfoRequestEntity2.avatar;
        } else {
            str9 = str2;
        }
        if ((i14 & 4) != 0) {
            str10 = createModifyUserInfoRequestEntity2.newAvatarPath;
        } else {
            str10 = str3;
        }
        if ((i14 & 8) != 0) {
            i13 = createModifyUserInfoRequestEntity2.gender;
        } else {
            i13 = i11;
        }
        if ((i14 & 16) != 0) {
            str11 = createModifyUserInfoRequestEntity2.birthday;
        } else {
            str11 = str4;
        }
        if ((i14 & 32) != 0) {
            str12 = createModifyUserInfoRequestEntity2.country;
        } else {
            str12 = str5;
        }
        if ((i14 & 64) != 0) {
            str13 = createModifyUserInfoRequestEntity2.province;
        } else {
            str13 = str6;
        }
        if ((i14 & 128) != 0) {
            str14 = createModifyUserInfoRequestEntity2.city;
        } else {
            str14 = str7;
        }
        return createModifyUserInfoRequestEntity.copy(str8, str9, str10, i13, str11, str12, str13, str14);
    }

    public final String component1() {
        return this.nickname;
    }

    public final String component2() {
        return this.avatar;
    }

    public final String component3() {
        return this.newAvatarPath;
    }

    public final int component4() {
        return this.gender;
    }

    public final String component5() {
        return this.birthday;
    }

    public final String component6() {
        return this.country;
    }

    public final String component7() {
        return this.province;
    }

    public final String component8() {
        return this.city;
    }

    public final CreateModifyUserInfoRequestEntity copy(String str, String str2, String str3, int i11, String str4, String str5, String str6, String str7) {
        Intrinsics.h(str, "nickname");
        Intrinsics.h(str2, "avatar");
        Intrinsics.h(str3, "newAvatarPath");
        Intrinsics.h(str4, "birthday");
        String str8 = str5;
        Intrinsics.h(str8, PlaceTypes.COUNTRY);
        String str9 = str6;
        Intrinsics.h(str9, "province");
        String str10 = str7;
        Intrinsics.h(str10, "city");
        return new CreateModifyUserInfoRequestEntity(str, str2, str3, i11, str4, str8, str9, str10);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreateModifyUserInfoRequestEntity)) {
            return false;
        }
        CreateModifyUserInfoRequestEntity createModifyUserInfoRequestEntity = (CreateModifyUserInfoRequestEntity) obj;
        if (Intrinsics.c(this.nickname, createModifyUserInfoRequestEntity.nickname) && Intrinsics.c(this.avatar, createModifyUserInfoRequestEntity.avatar) && Intrinsics.c(this.newAvatarPath, createModifyUserInfoRequestEntity.newAvatarPath) && this.gender == createModifyUserInfoRequestEntity.gender && Intrinsics.c(this.birthday, createModifyUserInfoRequestEntity.birthday) && Intrinsics.c(this.country, createModifyUserInfoRequestEntity.country) && Intrinsics.c(this.province, createModifyUserInfoRequestEntity.province) && Intrinsics.c(this.city, createModifyUserInfoRequestEntity.city)) {
            return true;
        }
        return false;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getBirthday() {
        return this.birthday;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getCountry() {
        return this.country;
    }

    public final int getGender() {
        return this.gender;
    }

    public final String getNewAvatarPath() {
        return this.newAvatarPath;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getProvince() {
        return this.province;
    }

    public int hashCode() {
        return (((((((((((((this.nickname.hashCode() * 31) + this.avatar.hashCode()) * 31) + this.newAvatarPath.hashCode()) * 31) + this.gender) * 31) + this.birthday.hashCode()) * 31) + this.country.hashCode()) * 31) + this.province.hashCode()) * 31) + this.city.hashCode();
    }

    public final void setAvatar(String str) {
        Intrinsics.h(str, "<set-?>");
        this.avatar = str;
    }

    public final void setBirthday(String str) {
        Intrinsics.h(str, "<set-?>");
        this.birthday = str;
    }

    public final void setCity(String str) {
        Intrinsics.h(str, "<set-?>");
        this.city = str;
    }

    public final void setCountry(String str) {
        Intrinsics.h(str, "<set-?>");
        this.country = str;
    }

    public final void setGender(int i11) {
        this.gender = i11;
    }

    public final void setNewAvatarPath(String str) {
        Intrinsics.h(str, "<set-?>");
        this.newAvatarPath = str;
    }

    public final void setNickname(String str) {
        Intrinsics.h(str, "<set-?>");
        this.nickname = str;
    }

    public final void setProvince(String str) {
        Intrinsics.h(str, "<set-?>");
        this.province = str;
    }

    public String toString() {
        String str = this.nickname;
        String str2 = this.avatar;
        String str3 = this.newAvatarPath;
        int i11 = this.gender;
        String str4 = this.birthday;
        String str5 = this.country;
        String str6 = this.province;
        String str7 = this.city;
        return "CreateModifyUserInfoRequestEntity(nickname=" + str + ", avatar=" + str2 + ", newAvatarPath=" + str3 + ", gender=" + i11 + ", birthday=" + str4 + ", country=" + str5 + ", province=" + str6 + ", city=" + str7 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.nickname);
        parcel.writeString(this.avatar);
        parcel.writeString(this.newAvatarPath);
        parcel.writeInt(this.gender);
        parcel.writeString(this.birthday);
        parcel.writeString(this.country);
        parcel.writeString(this.province);
        parcel.writeString(this.city);
    }
}
