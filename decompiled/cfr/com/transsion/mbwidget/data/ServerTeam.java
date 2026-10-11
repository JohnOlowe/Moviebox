/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ServerTeam
implements Serializable {
    private final String abbreviation;
    private final String avatar;
    private final String id;
    private final String name;
    private final Map nameI18n;
    private final String nameTag;
    private final String regularScore;
    private final String score;
    private final String type;
    private final String voteCount;

    public ServerTeam() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public ServerTeam(String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, Map map2, String string10) {
        this.id = string2;
        this.name = string3;
        this.score = string4;
        this.avatar = string5;
        this.voteCount = string6;
        this.type = string7;
        this.abbreviation = string8;
        this.regularScore = string9;
        this.nameI18n = map2;
        this.nameTag = string10;
    }

    public /* synthetic */ ServerTeam(String object, String string2, String string3, String string4, String string5, String string6, String string7, String string8, Map object2, String object3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        Map map2;
        String string9;
        String string10;
        String string11;
        String string12;
        String string13;
        String string14;
        String string15;
        String string16;
        int n9 = n8;
        int n10 = n8 & 1;
        String string17 = null;
        if (n10 != 0) {
            n10 = 0;
            string16 = null;
        } else {
            string16 = object;
        }
        int n11 = n9 & 2;
        if (n11 != 0) {
            n11 = 0;
            string15 = null;
        } else {
            string15 = string2;
        }
        int n12 = n9 & 4;
        if (n12 != 0) {
            n12 = 0;
            string14 = null;
        } else {
            string14 = string3;
        }
        int n13 = n9 & 8;
        if (n13 != 0) {
            n13 = 0;
            string13 = null;
        } else {
            string13 = string4;
        }
        int n14 = n9 & 0x10;
        if (n14 != 0) {
            n14 = 0;
            string12 = null;
        } else {
            string12 = string5;
        }
        int n15 = n9 & 0x20;
        if (n15 != 0) {
            n15 = 0;
            string11 = null;
        } else {
            string11 = string6;
        }
        int n16 = n9 & 0x40;
        if (n16 != 0) {
            n16 = 0;
            string10 = null;
        } else {
            string10 = string7;
        }
        int n17 = n9 & 0x80;
        if (n17 != 0) {
            n17 = 0;
            string9 = null;
        } else {
            string9 = string8;
        }
        int n18 = n9 & 0x100;
        if (n18 != 0) {
            n18 = 0;
            map2 = null;
        } else {
            map2 = object2;
        }
        if ((n9 &= 0x200) == 0) {
            string17 = object3;
        }
        object = this;
        string2 = string16;
        string3 = string15;
        string4 = string14;
        string5 = string13;
        string6 = string12;
        string7 = string11;
        string8 = string10;
        object2 = string9;
        object3 = map2;
        this(string16, string15, string14, string13, string12, string11, string10, string9, map2, string17);
    }

    public static /* synthetic */ ServerTeam copy$default(ServerTeam serverTeam, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, Map map2, String string10, int n8, Object object) {
        ServerTeam serverTeam2 = serverTeam;
        int n9 = n8;
        int n10 = n8 & 1;
        String string11 = n10 != 0 ? serverTeam.id : string2;
        int n11 = n9 & 2;
        String string12 = n11 != 0 ? serverTeam2.name : string3;
        int n12 = n9 & 4;
        String string13 = n12 != 0 ? serverTeam2.score : string4;
        int n13 = n9 & 8;
        String string14 = n13 != 0 ? serverTeam2.avatar : string5;
        int n14 = n9 & 0x10;
        String string15 = n14 != 0 ? serverTeam2.voteCount : string6;
        int n15 = n9 & 0x20;
        String string16 = n15 != 0 ? serverTeam2.type : string7;
        int n16 = n9 & 0x40;
        String string17 = n16 != 0 ? serverTeam2.abbreviation : string8;
        int n17 = n9 & 0x80;
        String string18 = n17 != 0 ? serverTeam2.regularScore : string9;
        int n18 = n9 & 0x100;
        Map map3 = n18 != 0 ? serverTeam2.nameI18n : map2;
        String string19 = (n9 &= 0x200) != 0 ? serverTeam2.nameTag : string10;
        string2 = string11;
        string3 = string12;
        string4 = string13;
        string5 = string14;
        string6 = string15;
        string7 = string16;
        string8 = string17;
        string9 = string18;
        map2 = map3;
        string10 = string19;
        return serverTeam.copy(string11, string12, string13, string14, string15, string16, string17, string18, map3, string19);
    }

    public final String component1() {
        return this.id;
    }

    public final String component10() {
        return this.nameTag;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.score;
    }

    public final String component4() {
        return this.avatar;
    }

    public final String component5() {
        return this.voteCount;
    }

    public final String component6() {
        return this.type;
    }

    public final String component7() {
        return this.abbreviation;
    }

    public final String component8() {
        return this.regularScore;
    }

    public final Map component9() {
        return this.nameI18n;
    }

    public final ServerTeam copy(String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, Map map2, String string10) {
        ServerTeam serverTeam = new ServerTeam(string2, string3, string4, string5, string6, string7, string8, string9, map2, string10);
        return serverTeam;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ServerTeam;
        if (!bl2) {
            return false;
        }
        object = (ServerTeam)object;
        Object object2 = this.id;
        Object object3 = ((ServerTeam)object).id;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.name;
        object3 = ((ServerTeam)object).name;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.score;
        object3 = ((ServerTeam)object).score;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.avatar;
        object3 = ((ServerTeam)object).avatar;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.voteCount;
        object3 = ((ServerTeam)object).voteCount;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.type;
        object3 = ((ServerTeam)object).type;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.abbreviation;
        object3 = ((ServerTeam)object).abbreviation;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.regularScore;
        object3 = ((ServerTeam)object).regularScore;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.nameI18n;
        object3 = ((ServerTeam)object).nameI18n;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.nameTag;
        object = ((ServerTeam)object).nameTag;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getAbbreviation() {
        return this.abbreviation;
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

    public final String getRegularScore() {
        return this.regularScore;
    }

    public final String getScore() {
        return this.score;
    }

    public final String getType() {
        return this.type;
    }

    public final String getVoteCount() {
        return this.voteCount;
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
        object = this.score;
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
        object = this.voteCount;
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
        object = this.abbreviation;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.regularScore;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.nameI18n;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.nameTag;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.id;
        String string3 = this.name;
        String string4 = this.score;
        String string5 = this.avatar;
        String string6 = this.voteCount;
        String string7 = this.type;
        String string8 = this.abbreviation;
        String string9 = this.regularScore;
        Map map2 = this.nameI18n;
        String string10 = this.nameTag;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ServerTeam(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", name=");
        stringBuilder.append(string3);
        stringBuilder.append(", score=");
        stringBuilder.append(string4);
        stringBuilder.append(", avatar=");
        stringBuilder.append(string5);
        stringBuilder.append(", voteCount=");
        stringBuilder.append(string6);
        stringBuilder.append(", type=");
        stringBuilder.append(string7);
        stringBuilder.append(", abbreviation=");
        stringBuilder.append(string8);
        stringBuilder.append(", regularScore=");
        stringBuilder.append(string9);
        stringBuilder.append(", nameI18n=");
        stringBuilder.append(map2);
        stringBuilder.append(", nameTag=");
        stringBuilder.append(string10);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

