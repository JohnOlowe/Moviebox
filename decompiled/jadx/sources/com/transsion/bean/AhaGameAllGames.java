package com.transsion.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tools.zip.UnixStat;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b2\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010>\u001a\u00020\u000fHÆ\u0003J\u0011\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0011HÆ\u0003J¢\u0001\u0010@\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u0010AJ\u0006\u0010B\u001a\u00020\u0003J\u0013\u0010C\u001a\u00020D2\b\u0010E\u001a\u0004\u0018\u00010FHÖ\u0003J\t\u0010G\u001a\u00020\u0003HÖ\u0001J\t\u0010H\u001a\u00020\u0005HÖ\u0001J\u0016\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020\u0003R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001a\"\u0004\b!\u0010\u001cR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001a\"\u0004\b#\u0010\u001cR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001a\"\u0004\b%\u0010\u001cR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001a\"\u0004\b'\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001a\"\u0004\b)\u0010\u001cR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001a\"\u0004\b+\u0010\u001cR\u001a\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u0006N"}, d2 = {"Lcom/transsion/bean/AhaGameAllGames;", "Landroid/os/Parcelable;", "id", "", "name", "", "rate", "iconPictureLink", "themePictureLink", "link", "category", "description", "algo_info", "title", "gameLayoutType", "Lcom/transsion/bean/GameLayoutType;", "peoplePlaying", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/bean/GameLayoutType;Ljava/util/List;)V", "getId", "()Ljava/lang/Integer;", "setId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getRate", "getIconPictureLink", "setIconPictureLink", "getThemePictureLink", "setThemePictureLink", "getLink", "setLink", "getCategory", "setCategory", "getDescription", "setDescription", "getAlgo_info", "setAlgo_info", "getTitle", "setTitle", "getGameLayoutType", "()Lcom/transsion/bean/GameLayoutType;", "setGameLayoutType", "(Lcom/transsion/bean/GameLayoutType;)V", "getPeoplePlaying", "()Ljava/util/List;", "setPeoplePlaying", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/bean/GameLayoutType;Ljava/util/List;)Lcom/transsion/bean/AhaGameAllGames;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "CommercializationApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class AhaGameAllGames implements Parcelable {
    public static final Parcelable.Creator<AhaGameAllGames> CREATOR = new a();
    private String algo_info;
    private String category;
    private String description;
    private transient GameLayoutType gameLayoutType;
    private String iconPictureLink;

    /* renamed from: id  reason: collision with root package name */
    private Integer f1701id;
    private String link;
    private String name;
    private transient List<AhaGameAllGames> peoplePlaying;
    private final String rate;
    private String themePictureLink;
    private transient String title;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final AhaGameAllGames createFromParcel(Parcel parcel) {
            Integer num;
            Parcel parcel2 = parcel;
            Intrinsics.h(parcel2, "parcel");
            ArrayList arrayList = null;
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            String readString7 = parcel.readString();
            String readString8 = parcel.readString();
            String readString9 = parcel.readString();
            GameLayoutType valueOf = GameLayoutType.valueOf(parcel.readString());
            if (parcel.readInt() != 0) {
                int readInt = parcel.readInt();
                arrayList = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList.add(AhaGameAllGames.CREATOR.createFromParcel(parcel2));
                }
            }
            return new AhaGameAllGames(num, readString, readString2, readString3, readString4, readString5, readString6, readString7, readString8, readString9, valueOf, arrayList);
        }

        /* renamed from: b */
        public final AhaGameAllGames[] newArray(int i11) {
            return new AhaGameAllGames[i11];
        }
    }

    public AhaGameAllGames() {
        this((Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (GameLayoutType) null, (List) null, UnixStat.PERM_MASK, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ AhaGameAllGames copy$default(AhaGameAllGames ahaGameAllGames, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, GameLayoutType gameLayoutType2, List list, int i11, Object obj) {
        AhaGameAllGames ahaGameAllGames2 = ahaGameAllGames;
        int i12 = i11;
        return ahaGameAllGames.copy((i12 & 1) != 0 ? ahaGameAllGames2.f1701id : num, (i12 & 2) != 0 ? ahaGameAllGames2.name : str, (i12 & 4) != 0 ? ahaGameAllGames2.rate : str2, (i12 & 8) != 0 ? ahaGameAllGames2.iconPictureLink : str3, (i12 & 16) != 0 ? ahaGameAllGames2.themePictureLink : str4, (i12 & 32) != 0 ? ahaGameAllGames2.link : str5, (i12 & 64) != 0 ? ahaGameAllGames2.category : str6, (i12 & 128) != 0 ? ahaGameAllGames2.description : str7, (i12 & 256) != 0 ? ahaGameAllGames2.algo_info : str8, (i12 & 512) != 0 ? ahaGameAllGames2.title : str9, (i12 & 1024) != 0 ? ahaGameAllGames2.gameLayoutType : gameLayoutType2, (i12 & 2048) != 0 ? ahaGameAllGames2.peoplePlaying : list);
    }

    public final Integer component1() {
        return this.f1701id;
    }

    public final String component10() {
        return this.title;
    }

    public final GameLayoutType component11() {
        return this.gameLayoutType;
    }

    public final List<AhaGameAllGames> component12() {
        return this.peoplePlaying;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.rate;
    }

    public final String component4() {
        return this.iconPictureLink;
    }

    public final String component5() {
        return this.themePictureLink;
    }

    public final String component6() {
        return this.link;
    }

    public final String component7() {
        return this.category;
    }

    public final String component8() {
        return this.description;
    }

    public final String component9() {
        return this.algo_info;
    }

    public final AhaGameAllGames copy(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, GameLayoutType gameLayoutType2, List<AhaGameAllGames> list) {
        GameLayoutType gameLayoutType3 = gameLayoutType2;
        Intrinsics.h(gameLayoutType3, "gameLayoutType");
        return new AhaGameAllGames(num, str, str2, str3, str4, str5, str6, str7, str8, str9, gameLayoutType3, list);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AhaGameAllGames)) {
            return false;
        }
        AhaGameAllGames ahaGameAllGames = (AhaGameAllGames) obj;
        if (Intrinsics.c(this.f1701id, ahaGameAllGames.f1701id) && Intrinsics.c(this.name, ahaGameAllGames.name) && Intrinsics.c(this.rate, ahaGameAllGames.rate) && Intrinsics.c(this.iconPictureLink, ahaGameAllGames.iconPictureLink) && Intrinsics.c(this.themePictureLink, ahaGameAllGames.themePictureLink) && Intrinsics.c(this.link, ahaGameAllGames.link) && Intrinsics.c(this.category, ahaGameAllGames.category) && Intrinsics.c(this.description, ahaGameAllGames.description) && Intrinsics.c(this.algo_info, ahaGameAllGames.algo_info) && Intrinsics.c(this.title, ahaGameAllGames.title) && this.gameLayoutType == ahaGameAllGames.gameLayoutType && Intrinsics.c(this.peoplePlaying, ahaGameAllGames.peoplePlaying)) {
            return true;
        }
        return false;
    }

    public final String getAlgo_info() {
        return this.algo_info;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getDescription() {
        return this.description;
    }

    public final GameLayoutType getGameLayoutType() {
        return this.gameLayoutType;
    }

    public final String getIconPictureLink() {
        return this.iconPictureLink;
    }

    public final Integer getId() {
        return this.f1701id;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getName() {
        return this.name;
    }

    public final List<AhaGameAllGames> getPeoplePlaying() {
        return this.peoplePlaying;
    }

    public final String getRate() {
        return this.rate;
    }

    public final String getThemePictureLink() {
        return this.themePictureLink;
    }

    public final String getTitle() {
        return this.title;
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
        Integer num = this.f1701id;
        int i21 = 0;
        if (num == null) {
            i11 = 0;
        } else {
            i11 = num.hashCode();
        }
        int i22 = i11 * 31;
        String str = this.name;
        if (str == null) {
            i12 = 0;
        } else {
            i12 = str.hashCode();
        }
        int i23 = (i22 + i12) * 31;
        String str2 = this.rate;
        if (str2 == null) {
            i13 = 0;
        } else {
            i13 = str2.hashCode();
        }
        int i24 = (i23 + i13) * 31;
        String str3 = this.iconPictureLink;
        if (str3 == null) {
            i14 = 0;
        } else {
            i14 = str3.hashCode();
        }
        int i25 = (i24 + i14) * 31;
        String str4 = this.themePictureLink;
        if (str4 == null) {
            i15 = 0;
        } else {
            i15 = str4.hashCode();
        }
        int i26 = (i25 + i15) * 31;
        String str5 = this.link;
        if (str5 == null) {
            i16 = 0;
        } else {
            i16 = str5.hashCode();
        }
        int i27 = (i26 + i16) * 31;
        String str6 = this.category;
        if (str6 == null) {
            i17 = 0;
        } else {
            i17 = str6.hashCode();
        }
        int i28 = (i27 + i17) * 31;
        String str7 = this.description;
        if (str7 == null) {
            i18 = 0;
        } else {
            i18 = str7.hashCode();
        }
        int i29 = (i28 + i18) * 31;
        String str8 = this.algo_info;
        if (str8 == null) {
            i19 = 0;
        } else {
            i19 = str8.hashCode();
        }
        int i30 = (i29 + i19) * 31;
        String str9 = this.title;
        if (str9 == null) {
            i20 = 0;
        } else {
            i20 = str9.hashCode();
        }
        int hashCode = (((i30 + i20) * 31) + this.gameLayoutType.hashCode()) * 31;
        List<AhaGameAllGames> list = this.peoplePlaying;
        if (list != null) {
            i21 = list.hashCode();
        }
        return hashCode + i21;
    }

    public final void setAlgo_info(String str) {
        this.algo_info = str;
    }

    public final void setCategory(String str) {
        this.category = str;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setGameLayoutType(GameLayoutType gameLayoutType2) {
        Intrinsics.h(gameLayoutType2, "<set-?>");
        this.gameLayoutType = gameLayoutType2;
    }

    public final void setIconPictureLink(String str) {
        this.iconPictureLink = str;
    }

    public final void setId(Integer num) {
        this.f1701id = num;
    }

    public final void setLink(String str) {
        this.link = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPeoplePlaying(List<AhaGameAllGames> list) {
        this.peoplePlaying = list;
    }

    public final void setThemePictureLink(String str) {
        this.themePictureLink = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        Integer num = this.f1701id;
        String str = this.name;
        String str2 = this.rate;
        String str3 = this.iconPictureLink;
        String str4 = this.themePictureLink;
        String str5 = this.link;
        String str6 = this.category;
        String str7 = this.description;
        String str8 = this.algo_info;
        String str9 = this.title;
        GameLayoutType gameLayoutType2 = this.gameLayoutType;
        List<AhaGameAllGames> list = this.peoplePlaying;
        return "AhaGameAllGames(id=" + num + ", name=" + str + ", rate=" + str2 + ", iconPictureLink=" + str3 + ", themePictureLink=" + str4 + ", link=" + str5 + ", category=" + str6 + ", description=" + str7 + ", algo_info=" + str8 + ", title=" + str9 + ", gameLayoutType=" + gameLayoutType2 + ", peoplePlaying=" + list + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        Integer num = this.f1701id;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.name);
        parcel.writeString(this.rate);
        parcel.writeString(this.iconPictureLink);
        parcel.writeString(this.themePictureLink);
        parcel.writeString(this.link);
        parcel.writeString(this.category);
        parcel.writeString(this.description);
        parcel.writeString(this.algo_info);
        parcel.writeString(this.title);
        parcel.writeString(this.gameLayoutType.name());
        List<AhaGameAllGames> list = this.peoplePlaying;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (AhaGameAllGames writeToParcel : list) {
            writeToParcel.writeToParcel(parcel, i11);
        }
    }

    public AhaGameAllGames(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, GameLayoutType gameLayoutType2, List<AhaGameAllGames> list) {
        Intrinsics.h(gameLayoutType2, "gameLayoutType");
        this.f1701id = num;
        this.name = str;
        this.rate = str2;
        this.iconPictureLink = str3;
        this.themePictureLink = str4;
        this.link = str5;
        this.category = str6;
        this.description = str7;
        this.algo_info = str8;
        this.title = str9;
        this.gameLayoutType = gameLayoutType2;
        this.peoplePlaying = list;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ AhaGameAllGames(java.lang.Integer r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, com.transsion.bean.GameLayoutType r24, java.util.List r25, int r26, kotlin.jvm.internal.DefaultConstructorMarker r27) {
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
            if (r5 == 0) goto L_0x001f
            r5 = r2
            goto L_0x0021
        L_0x001f:
            r5 = r17
        L_0x0021:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0027
            r6 = r2
            goto L_0x0029
        L_0x0027:
            r6 = r18
        L_0x0029:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002f
            r7 = r2
            goto L_0x0031
        L_0x002f:
            r7 = r19
        L_0x0031:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0037
            r8 = r2
            goto L_0x0039
        L_0x0037:
            r8 = r20
        L_0x0039:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x003f
            r9 = r2
            goto L_0x0041
        L_0x003f:
            r9 = r21
        L_0x0041:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0047
            r10 = r2
            goto L_0x0049
        L_0x0047:
            r10 = r22
        L_0x0049:
            r11 = r0 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L_0x004f
            r11 = r2
            goto L_0x0051
        L_0x004f:
            r11 = r23
        L_0x0051:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0058
            com.transsion.bean.GameLayoutType r12 = com.transsion.bean.GameLayoutType.ITEM_INFO
            goto L_0x005a
        L_0x0058:
            r12 = r24
        L_0x005a:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L_0x005f
            goto L_0x0061
        L_0x005f:
            r2 = r25
        L_0x0061:
            r14 = r13
            r15 = r1
            r16 = r3
            r17 = r4
            r18 = r5
            r19 = r6
            r20 = r7
            r21 = r8
            r22 = r9
            r23 = r10
            r24 = r11
            r25 = r12
            r26 = r2
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.bean.AhaGameAllGames.<init>(java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.transsion.bean.GameLayoutType, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
