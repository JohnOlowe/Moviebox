package com.transsion.shorttv_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b5\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010@\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010B\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u00100J\t\u0010C\u001a\u00020\u0011HÆ\u0003J¢\u0001\u0010D\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0011HÆ\u0001¢\u0006\u0002\u0010EJ\u0006\u0010F\u001a\u00020GJ\u0013\u0010H\u001a\u00020\u00112\b\u0010I\u001a\u0004\u0018\u00010JHÖ\u0003J\t\u0010K\u001a\u00020GHÖ\u0001J\t\u0010L\u001a\u00020\u0003HÖ\u0001J\u0016\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020GR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0016\"\u0004\b&\u0010\u0018R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0016\"\u0004\b(\u0010\u0018R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0016\"\u0004\b.\u0010\u0018R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u0010\n\u0002\u00103\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u0010\u0012\u001a\u00020\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006R"}, d2 = {"Lcom/transsion/shorttv_pugc/bean/PlayListItem;", "Landroid/os/Parcelable;", "id", "", "genreTopId", "category", "deepLink", "icon", "Lcom/transsion/shorttv_pugc/bean/PlayListIcon;", "label", "ops", "recType", "staffs", "", "Lcom/transsion/shorttv_pugc/bean/Staff;", "title", "showRank", "", "builtIn", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/shorttv_pugc/bean/PlayListIcon;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Z)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getGenreTopId", "setGenreTopId", "getCategory", "setCategory", "getDeepLink", "setDeepLink", "getIcon", "()Lcom/transsion/shorttv_pugc/bean/PlayListIcon;", "setIcon", "(Lcom/transsion/shorttv_pugc/bean/PlayListIcon;)V", "getLabel", "setLabel", "getOps", "setOps", "getRecType", "setRecType", "getStaffs", "()Ljava/util/List;", "setStaffs", "(Ljava/util/List;)V", "getTitle", "setTitle", "getShowRank", "()Ljava/lang/Boolean;", "setShowRank", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getBuiltIn", "()Z", "setBuiltIn", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/shorttv_pugc/bean/PlayListIcon;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Z)Lcom/transsion/shorttv_pugc/bean/PlayListItem;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PlayListItem implements Parcelable {
    public static final Parcelable.Creator<PlayListItem> CREATOR = new a();
    private boolean builtIn;
    private String category;
    private String deepLink;
    private String genreTopId;
    private PlayListIcon icon;

    /* renamed from: id  reason: collision with root package name */
    private String f66185id;
    private String label;
    private String ops;
    private String recType;
    private Boolean showRank;
    private List<? extends Staff> staffs;
    private String title;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final PlayListItem createFromParcel(Parcel parcel) {
            PlayListIcon playListIcon;
            ArrayList arrayList;
            boolean z10;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            Boolean bool = null;
            if (parcel.readInt() == 0) {
                playListIcon = null;
            } else {
                playListIcon = PlayListIcon.CREATOR.createFromParcel(parcel);
            }
            PlayListIcon playListIcon2 = playListIcon;
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            String readString7 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                arrayList = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList.add(parcel.readSerializable());
                }
            }
            String readString8 = parcel.readString();
            boolean z11 = true;
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                bool = Boolean.valueOf(z10);
            }
            Boolean bool2 = bool;
            if (parcel.readInt() == 0) {
                z11 = false;
            }
            return new PlayListItem(readString, readString2, readString3, readString4, playListIcon2, readString5, readString6, readString7, arrayList, readString8, bool2, z11);
        }

        /* renamed from: b */
        public final PlayListItem[] newArray(int i11) {
            return new PlayListItem[i11];
        }
    }

    public PlayListItem(String str, String str2, String str3, String str4, PlayListIcon playListIcon, String str5, String str6, String str7, List<? extends Staff> list, String str8, Boolean bool, boolean z10) {
        this.f66185id = str;
        this.genreTopId = str2;
        this.category = str3;
        this.deepLink = str4;
        this.icon = playListIcon;
        this.label = str5;
        this.ops = str6;
        this.recType = str7;
        this.staffs = list;
        this.title = str8;
        this.showRank = bool;
        this.builtIn = z10;
    }

    public static /* synthetic */ PlayListItem copy$default(PlayListItem playListItem, String str, String str2, String str3, String str4, PlayListIcon playListIcon, String str5, String str6, String str7, List list, String str8, Boolean bool, boolean z10, int i11, Object obj) {
        String str9;
        String str10;
        String str11;
        String str12;
        PlayListIcon playListIcon2;
        String str13;
        String str14;
        String str15;
        List list2;
        String str16;
        Boolean bool2;
        boolean z11;
        PlayListItem playListItem2 = playListItem;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str9 = playListItem2.f66185id;
        } else {
            str9 = str;
        }
        if ((i12 & 2) != 0) {
            str10 = playListItem2.genreTopId;
        } else {
            str10 = str2;
        }
        if ((i12 & 4) != 0) {
            str11 = playListItem2.category;
        } else {
            str11 = str3;
        }
        if ((i12 & 8) != 0) {
            str12 = playListItem2.deepLink;
        } else {
            str12 = str4;
        }
        if ((i12 & 16) != 0) {
            playListIcon2 = playListItem2.icon;
        } else {
            playListIcon2 = playListIcon;
        }
        if ((i12 & 32) != 0) {
            str13 = playListItem2.label;
        } else {
            str13 = str5;
        }
        if ((i12 & 64) != 0) {
            str14 = playListItem2.ops;
        } else {
            str14 = str6;
        }
        if ((i12 & 128) != 0) {
            str15 = playListItem2.recType;
        } else {
            str15 = str7;
        }
        if ((i12 & 256) != 0) {
            list2 = playListItem2.staffs;
        } else {
            list2 = list;
        }
        if ((i12 & 512) != 0) {
            str16 = playListItem2.title;
        } else {
            str16 = str8;
        }
        if ((i12 & 1024) != 0) {
            bool2 = playListItem2.showRank;
        } else {
            bool2 = bool;
        }
        if ((i12 & 2048) != 0) {
            z11 = playListItem2.builtIn;
        } else {
            z11 = z10;
        }
        return playListItem.copy(str9, str10, str11, str12, playListIcon2, str13, str14, str15, list2, str16, bool2, z11);
    }

    public final String component1() {
        return this.f66185id;
    }

    public final String component10() {
        return this.title;
    }

    public final Boolean component11() {
        return this.showRank;
    }

    public final boolean component12() {
        return this.builtIn;
    }

    public final String component2() {
        return this.genreTopId;
    }

    public final String component3() {
        return this.category;
    }

    public final String component4() {
        return this.deepLink;
    }

    public final PlayListIcon component5() {
        return this.icon;
    }

    public final String component6() {
        return this.label;
    }

    public final String component7() {
        return this.ops;
    }

    public final String component8() {
        return this.recType;
    }

    public final List<Staff> component9() {
        return this.staffs;
    }

    public final PlayListItem copy(String str, String str2, String str3, String str4, PlayListIcon playListIcon, String str5, String str6, String str7, List<? extends Staff> list, String str8, Boolean bool, boolean z10) {
        return new PlayListItem(str, str2, str3, str4, playListIcon, str5, str6, str7, list, str8, bool, z10);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayListItem)) {
            return false;
        }
        PlayListItem playListItem = (PlayListItem) obj;
        if (Intrinsics.c(this.f66185id, playListItem.f66185id) && Intrinsics.c(this.genreTopId, playListItem.genreTopId) && Intrinsics.c(this.category, playListItem.category) && Intrinsics.c(this.deepLink, playListItem.deepLink) && Intrinsics.c(this.icon, playListItem.icon) && Intrinsics.c(this.label, playListItem.label) && Intrinsics.c(this.ops, playListItem.ops) && Intrinsics.c(this.recType, playListItem.recType) && Intrinsics.c(this.staffs, playListItem.staffs) && Intrinsics.c(this.title, playListItem.title) && Intrinsics.c(this.showRank, playListItem.showRank) && this.builtIn == playListItem.builtIn) {
            return true;
        }
        return false;
    }

    public final boolean getBuiltIn() {
        return this.builtIn;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final String getGenreTopId() {
        return this.genreTopId;
    }

    public final PlayListIcon getIcon() {
        return this.icon;
    }

    public final String getId() {
        return this.f66185id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getRecType() {
        return this.recType;
    }

    public final Boolean getShowRank() {
        return this.showRank;
    }

    public final List<Staff> getStaffs() {
        return this.staffs;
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
        String str = this.f66185id;
        int i21 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i22 = i11 * 31;
        String str2 = this.genreTopId;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i23 = (i22 + i12) * 31;
        String str3 = this.category;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i24 = (i23 + i13) * 31;
        String str4 = this.deepLink;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i25 = (i24 + i14) * 31;
        PlayListIcon playListIcon = this.icon;
        if (playListIcon == null) {
            i15 = 0;
        } else {
            i15 = playListIcon.hashCode();
        }
        int i26 = (i25 + i15) * 31;
        String str5 = this.label;
        if (str5 == null) {
            i16 = 0;
        } else {
            i16 = str5.hashCode();
        }
        int i27 = (i26 + i16) * 31;
        String str6 = this.ops;
        if (str6 == null) {
            i17 = 0;
        } else {
            i17 = str6.hashCode();
        }
        int i28 = (i27 + i17) * 31;
        String str7 = this.recType;
        if (str7 == null) {
            i18 = 0;
        } else {
            i18 = str7.hashCode();
        }
        int i29 = (i28 + i18) * 31;
        List<? extends Staff> list = this.staffs;
        if (list == null) {
            i19 = 0;
        } else {
            i19 = list.hashCode();
        }
        int i30 = (i29 + i19) * 31;
        String str8 = this.title;
        if (str8 == null) {
            i20 = 0;
        } else {
            i20 = str8.hashCode();
        }
        int i31 = (i30 + i20) * 31;
        Boolean bool = this.showRank;
        if (bool != null) {
            i21 = bool.hashCode();
        }
        return ((i31 + i21) * 31) + e.a(this.builtIn);
    }

    public final void setBuiltIn(boolean z10) {
        this.builtIn = z10;
    }

    public final void setCategory(String str) {
        this.category = str;
    }

    public final void setDeepLink(String str) {
        this.deepLink = str;
    }

    public final void setGenreTopId(String str) {
        this.genreTopId = str;
    }

    public final void setIcon(PlayListIcon playListIcon) {
        this.icon = playListIcon;
    }

    public final void setId(String str) {
        this.f66185id = str;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setOps(String str) {
        this.ops = str;
    }

    public final void setRecType(String str) {
        this.recType = str;
    }

    public final void setShowRank(Boolean bool) {
        this.showRank = bool;
    }

    public final void setStaffs(List<? extends Staff> list) {
        this.staffs = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        String str = this.f66185id;
        String str2 = this.genreTopId;
        String str3 = this.category;
        String str4 = this.deepLink;
        PlayListIcon playListIcon = this.icon;
        String str5 = this.label;
        String str6 = this.ops;
        String str7 = this.recType;
        List<? extends Staff> list = this.staffs;
        String str8 = this.title;
        Boolean bool = this.showRank;
        boolean z10 = this.builtIn;
        return "PlayListItem(id=" + str + ", genreTopId=" + str2 + ", category=" + str3 + ", deepLink=" + str4 + ", icon=" + playListIcon + ", label=" + str5 + ", ops=" + str6 + ", recType=" + str7 + ", staffs=" + list + ", title=" + str8 + ", showRank=" + bool + ", builtIn=" + z10 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.f66185id);
        parcel.writeString(this.genreTopId);
        parcel.writeString(this.category);
        parcel.writeString(this.deepLink);
        PlayListIcon playListIcon = this.icon;
        if (playListIcon == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            playListIcon.writeToParcel(parcel, i11);
        }
        parcel.writeString(this.label);
        parcel.writeString(this.ops);
        parcel.writeString(this.recType);
        List<? extends Staff> list = this.staffs;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (Serializable writeSerializable : list) {
                parcel.writeSerializable(writeSerializable);
            }
        }
        parcel.writeString(this.title);
        Boolean bool = this.showRank;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        parcel.writeInt(this.builtIn ? 1 : 0);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PlayListItem(String str, String str2, String str3, String str4, PlayListIcon playListIcon, String str5, String str6, String str7, List list, String str8, Boolean bool, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, playListIcon, str5, str6, str7, list, str8, bool, (i11 & 2048) != 0 ? false : z10);
    }
}
