/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class LeagueItem
implements Serializable {
    private final String avatar;
    private final String id;
    private final String name;
    private final Map nameI18n;
    private final String nameTag;
    private final String type;

    public LeagueItem() {
        this(null, null, null, null, null, null, 63, null);
    }

    public LeagueItem(String string2, String string3, String string4, String string5, String string6, Map map2) {
        this.id = string2;
        this.name = string3;
        this.nameTag = string4;
        this.type = string5;
        this.avatar = string6;
        this.nameI18n = map2;
    }

    public /* synthetic */ LeagueItem(String object, String object2, String string2, String string3, String string4, Map object3, int n8, DefaultConstructorMarker object4) {
        Map map2;
        int n9 = n8 & 1;
        if (n9 != 0) {
            n9 = 0;
            object4 = null;
        } else {
            object4 = object;
        }
        int n10 = n8 & 2;
        Object object5 = n10 != 0 ? null : object2;
        n10 = n8 & 4;
        String string5 = n10 != 0 ? null : string2;
        n10 = n8 & 8;
        String string6 = n10 != 0 ? null : string3;
        n10 = n8 & 0x10;
        String string7 = n10 != 0 ? null : string4;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            n8 = 0;
            map2 = null;
        } else {
            map2 = object3;
        }
        object = this;
        object2 = object4;
        string2 = object5;
        string3 = string5;
        string4 = string6;
        object3 = string7;
        this((String)object4, (String)object5, string5, string6, string7, map2);
    }

    public static /* synthetic */ LeagueItem copy$default(LeagueItem leagueItem, String string2, String object, String string3, String object2, String string4, Map object3, int n8, Object object4) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = leagueItem.id;
        }
        if ((n9 = n8 & 2) != 0) {
            object = leagueItem.name;
        }
        object4 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = leagueItem.nameTag;
        }
        String string5 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = leagueItem.type;
        }
        String string6 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            string4 = leagueItem.avatar;
        }
        String string7 = string4;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            object3 = leagueItem.nameI18n;
        }
        Map map2 = object3;
        object = leagueItem;
        string3 = string2;
        object2 = object4;
        string4 = string5;
        object3 = string6;
        object4 = map2;
        return leagueItem.copy(string2, (String)object2, string5, string6, string7, map2);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.nameTag;
    }

    public final String component4() {
        return this.type;
    }

    public final String component5() {
        return this.avatar;
    }

    public final Map component6() {
        return this.nameI18n;
    }

    public final LeagueItem copy(String string2, String string3, String string4, String string5, String string6, Map map2) {
        LeagueItem leagueItem = new LeagueItem(string2, string3, string4, string5, string6, map2);
        return leagueItem;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof LeagueItem;
        if (!bl2) {
            return false;
        }
        object = (LeagueItem)object;
        Object object2 = this.id;
        String string2 = ((LeagueItem)object).id;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.name;
        string2 = ((LeagueItem)object).name;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.nameTag;
        string2 = ((LeagueItem)object).nameTag;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.type;
        string2 = ((LeagueItem)object).type;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.avatar;
        string2 = ((LeagueItem)object).avatar;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.nameI18n;
        object = ((LeagueItem)object).nameI18n;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final Map getNameI18n() {
        return this.nameI18n;
    }

    public final String getNameTag() {
        return this.nameTag;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.id;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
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
        object = this.nameTag;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.type;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.avatar;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.nameI18n;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.id;
        String string3 = this.name;
        String string4 = this.nameTag;
        String string5 = this.type;
        String string6 = this.avatar;
        Map map2 = this.nameI18n;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LeagueItem(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", name=");
        stringBuilder.append(string3);
        stringBuilder.append(", nameTag=");
        stringBuilder.append(string4);
        stringBuilder.append(", type=");
        stringBuilder.append(string5);
        stringBuilder.append(", avatar=");
        stringBuilder.append(string6);
        stringBuilder.append(", nameI18n=");
        stringBuilder.append(map2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

