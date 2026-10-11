/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.AhaGameAllGames$a;
import com.transsion.bean.GameLayoutType;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class AhaGameAllGames
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String algo_info;
    private String category;
    private String description;
    private transient GameLayoutType gameLayoutType;
    private String iconPictureLink;
    private Integer id;
    private String link;
    private String name;
    private transient List peoplePlaying;
    private final String rate;
    private String themePictureLink;
    private transient String title;

    static {
        AhaGameAllGames$a ahaGameAllGames$a = new AhaGameAllGames$a();
        CREATOR = ahaGameAllGames$a;
    }

    public AhaGameAllGames() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public AhaGameAllGames(Integer n8, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, GameLayoutType gameLayoutType, List list2) {
        Intrinsics.h((Object)gameLayoutType, "gameLayoutType");
        this.id = n8;
        this.name = string2;
        this.rate = string3;
        this.iconPictureLink = string4;
        this.themePictureLink = string5;
        this.link = string6;
        this.category = string7;
        this.description = string8;
        this.algo_info = string9;
        this.title = string10;
        this.gameLayoutType = gameLayoutType;
        this.peoplePlaying = list2;
    }

    public /* synthetic */ AhaGameAllGames(Integer object, String object2, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, GameLayoutType object3, List object4, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        String string10;
        String string11;
        String string12;
        String string13;
        String string14;
        String string15;
        String string16;
        String string17;
        String string18;
        Integer n9;
        int n10 = n8;
        int n11 = n8 & 1;
        List list2 = null;
        if (n11 != 0) {
            n11 = 0;
            n9 = null;
        } else {
            n9 = object;
        }
        int n12 = n10 & 2;
        if (n12 != 0) {
            n12 = 0;
            string18 = null;
        } else {
            string18 = object2;
        }
        int n13 = n10 & 4;
        if (n13 != 0) {
            n13 = 0;
            string17 = null;
        } else {
            string17 = string2;
        }
        int n14 = n10 & 8;
        if (n14 != 0) {
            n14 = 0;
            string16 = null;
        } else {
            string16 = string3;
        }
        int n15 = n10 & 0x10;
        if (n15 != 0) {
            n15 = 0;
            string15 = null;
        } else {
            string15 = string4;
        }
        int n16 = n10 & 0x20;
        if (n16 != 0) {
            n16 = 0;
            string14 = null;
        } else {
            string14 = string5;
        }
        int n17 = n10 & 0x40;
        if (n17 != 0) {
            n17 = 0;
            string13 = null;
        } else {
            string13 = string6;
        }
        int n18 = n10 & 0x80;
        if (n18 != 0) {
            n18 = 0;
            string12 = null;
        } else {
            string12 = string7;
        }
        int n19 = n10 & 0x100;
        if (n19 != 0) {
            n19 = 0;
            string11 = null;
        } else {
            string11 = string8;
        }
        int n20 = n10 & 0x200;
        if (n20 != 0) {
            n20 = 0;
            string10 = null;
        } else {
            string10 = string9;
        }
        int n21 = n10 & 0x400;
        GameLayoutType gameLayoutType = n21 != 0 ? GameLayoutType.ITEM_INFO : object3;
        if ((n10 &= 0x800) == 0) {
            list2 = object4;
        }
        object = this;
        object2 = n9;
        string2 = string18;
        string3 = string17;
        string4 = string16;
        string5 = string15;
        string6 = string14;
        string7 = string13;
        string8 = string12;
        string9 = string11;
        object3 = string10;
        object4 = gameLayoutType;
        this(n9, string18, string17, string16, string15, string14, string13, string12, string11, string10, gameLayoutType, list2);
    }

    public static /* synthetic */ AhaGameAllGames copy$default(AhaGameAllGames ahaGameAllGames, Integer n8, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, GameLayoutType gameLayoutType, List list2, int n9, Object object) {
        AhaGameAllGames ahaGameAllGames2 = ahaGameAllGames;
        int n10 = n9;
        int n11 = n9 & 1;
        Integer n12 = n11 != 0 ? ahaGameAllGames.id : n8;
        int n13 = n10 & 2;
        String string11 = n13 != 0 ? ahaGameAllGames2.name : string2;
        int n14 = n10 & 4;
        String string12 = n14 != 0 ? ahaGameAllGames2.rate : string3;
        int n15 = n10 & 8;
        String string13 = n15 != 0 ? ahaGameAllGames2.iconPictureLink : string4;
        int n16 = n10 & 0x10;
        String string14 = n16 != 0 ? ahaGameAllGames2.themePictureLink : string5;
        int n17 = n10 & 0x20;
        String string15 = n17 != 0 ? ahaGameAllGames2.link : string6;
        int n18 = n10 & 0x40;
        String string16 = n18 != 0 ? ahaGameAllGames2.category : string7;
        int n19 = n10 & 0x80;
        String string17 = n19 != 0 ? ahaGameAllGames2.description : string8;
        int n20 = n10 & 0x100;
        String string18 = n20 != 0 ? ahaGameAllGames2.algo_info : string9;
        int n21 = n10 & 0x200;
        String string19 = n21 != 0 ? ahaGameAllGames2.title : string10;
        int n22 = n10 & 0x400;
        GameLayoutType gameLayoutType2 = n22 != 0 ? ahaGameAllGames2.gameLayoutType : gameLayoutType;
        List list3 = (n10 &= 0x800) != 0 ? ahaGameAllGames2.peoplePlaying : list2;
        n8 = n12;
        string2 = string11;
        string3 = string12;
        string4 = string13;
        string5 = string14;
        string6 = string15;
        string7 = string16;
        string8 = string17;
        string9 = string18;
        string10 = string19;
        gameLayoutType = gameLayoutType2;
        list2 = list3;
        return ahaGameAllGames.copy(n12, string11, string12, string13, string14, string15, string16, string17, string18, string19, gameLayoutType2, list3);
    }

    public final Integer component1() {
        return this.id;
    }

    public final String component10() {
        return this.title;
    }

    public final GameLayoutType component11() {
        return this.gameLayoutType;
    }

    public final List component12() {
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

    public final AhaGameAllGames copy(Integer n8, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, GameLayoutType gameLayoutType, List list2) {
        Intrinsics.h((Object)gameLayoutType, "gameLayoutType");
        AhaGameAllGames ahaGameAllGames = new AhaGameAllGames(n8, string2, string3, string4, string5, string6, string7, string8, string9, string10, gameLayoutType, list2);
        return ahaGameAllGames;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof AhaGameAllGames;
        if (!bl2) {
            return false;
        }
        object = (AhaGameAllGames)object;
        Object object2 = this.id;
        Object object3 = ((AhaGameAllGames)object).id;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.name;
        object3 = ((AhaGameAllGames)object).name;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.rate;
        object3 = ((AhaGameAllGames)object).rate;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.iconPictureLink;
        object3 = ((AhaGameAllGames)object).iconPictureLink;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.themePictureLink;
        object3 = ((AhaGameAllGames)object).themePictureLink;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.link;
        object3 = ((AhaGameAllGames)object).link;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.category;
        object3 = ((AhaGameAllGames)object).category;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.description;
        object3 = ((AhaGameAllGames)object).description;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.algo_info;
        object3 = ((AhaGameAllGames)object).algo_info;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object3 = ((AhaGameAllGames)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.gameLayoutType;
        object3 = ((AhaGameAllGames)object).gameLayoutType;
        if (object2 != object3) {
            return false;
        }
        object2 = this.peoplePlaying;
        object = ((AhaGameAllGames)object).peoplePlaying;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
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
        return this.id;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getName() {
        return this.name;
    }

    public final List getPeoplePlaying() {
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
        int n8;
        int n9;
        Integer n10 = this.id;
        int n11 = 0;
        if (n10 == null) {
            n9 = 0;
            n10 = null;
        } else {
            n9 = ((Object)n10).hashCode();
        }
        n9 *= 31;
        Object object = this.name;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.rate;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.iconPictureLink;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.themePictureLink;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.link;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.category;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.description;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.algo_info;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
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
        n8 = ((Object)((Object)this.gameLayoutType)).hashCode();
        n9 = (n9 + n8) * 31;
        object = this.peoplePlaying;
        if (object != null) {
            n11 = object.hashCode();
        }
        return n9 + n11;
    }

    public final void setAlgo_info(String string2) {
        this.algo_info = string2;
    }

    public final void setCategory(String string2) {
        this.category = string2;
    }

    public final void setDescription(String string2) {
        this.description = string2;
    }

    public final void setGameLayoutType(GameLayoutType gameLayoutType) {
        Intrinsics.h((Object)gameLayoutType, "<set-?>");
        this.gameLayoutType = gameLayoutType;
    }

    public final void setIconPictureLink(String string2) {
        this.iconPictureLink = string2;
    }

    public final void setId(Integer n8) {
        this.id = n8;
    }

    public final void setLink(String string2) {
        this.link = string2;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setPeoplePlaying(List list2) {
        this.peoplePlaying = list2;
    }

    public final void setThemePictureLink(String string2) {
        this.themePictureLink = string2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        Integer n8 = this.id;
        String string2 = this.name;
        String string3 = this.rate;
        String string4 = this.iconPictureLink;
        String string5 = this.themePictureLink;
        String string6 = this.link;
        String string7 = this.category;
        String string8 = this.description;
        String string9 = this.algo_info;
        String string10 = this.title;
        GameLayoutType gameLayoutType = this.gameLayoutType;
        List list2 = this.peoplePlaying;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AhaGameAllGames(id=");
        stringBuilder.append(n8);
        stringBuilder.append(", name=");
        stringBuilder.append(string2);
        stringBuilder.append(", rate=");
        stringBuilder.append(string3);
        stringBuilder.append(", iconPictureLink=");
        stringBuilder.append(string4);
        stringBuilder.append(", themePictureLink=");
        stringBuilder.append(string5);
        stringBuilder.append(", link=");
        stringBuilder.append(string6);
        stringBuilder.append(", category=");
        stringBuilder.append(string7);
        stringBuilder.append(", description=");
        stringBuilder.append(string8);
        stringBuilder.append(", algo_info=");
        stringBuilder.append(string9);
        stringBuilder.append(", title=");
        stringBuilder.append(string10);
        stringBuilder.append(", gameLayoutType=");
        stringBuilder.append((Object)gameLayoutType);
        stringBuilder.append(", peoplePlaying=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.id;
        int n9 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = (Integer)((Object)iterator);
            parcel.writeInt(n10);
        }
        iterator = this.name;
        parcel.writeString((String)((Object)iterator));
        iterator = this.rate;
        parcel.writeString((String)((Object)iterator));
        iterator = this.iconPictureLink;
        parcel.writeString((String)((Object)iterator));
        iterator = this.themePictureLink;
        parcel.writeString((String)((Object)iterator));
        iterator = this.link;
        parcel.writeString((String)((Object)iterator));
        iterator = this.category;
        parcel.writeString((String)((Object)iterator));
        iterator = this.description;
        parcel.writeString((String)((Object)iterator));
        iterator = this.algo_info;
        parcel.writeString((String)((Object)iterator));
        iterator = this.title;
        parcel.writeString((String)((Object)iterator));
        iterator = this.gameLayoutType.name();
        parcel.writeString((String)((Object)iterator));
        iterator = this.peoplePlaying;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                AhaGameAllGames ahaGameAllGames = (AhaGameAllGames)iterator.next();
                ahaGameAllGames.writeToParcel(parcel, n8);
            }
        }
    }
}

