package com.transsion.mbwidget.data;

import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0001\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u001f\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006."}, d2 = {"Lcom/transsion/mbwidget/data/ServerTeam;", "Ljava/io/Serializable;", "id", "", "name", "score", "avatar", "voteCount", "type", "abbreviation", "regularScore", "nameI18n", "", "nameTag", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getScore", "getAvatar", "getVoteCount", "getType", "getAbbreviation", "getRegularScore", "getNameI18n", "()Ljava/util/Map;", "getNameTag", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "", "hashCode", "", "toString", "DeskWidget_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ServerTeam implements Serializable {
    private final String abbreviation;
    private final String avatar;

    /* renamed from: id  reason: collision with root package name */
    private final String f55202id;
    private final String name;
    private final Map<String, String> nameI18n;
    private final String nameTag;
    private final String regularScore;
    private final String score;
    private final String type;
    private final String voteCount;

    public ServerTeam() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Map) null, (String) null, 1023, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ServerTeam copy$default(ServerTeam serverTeam, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map map, String str9, int i11, Object obj) {
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        Map map2;
        String str18;
        ServerTeam serverTeam2 = serverTeam;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str10 = serverTeam2.f55202id;
        } else {
            str10 = str;
        }
        if ((i12 & 2) != 0) {
            str11 = serverTeam2.name;
        } else {
            str11 = str2;
        }
        if ((i12 & 4) != 0) {
            str12 = serverTeam2.score;
        } else {
            str12 = str3;
        }
        if ((i12 & 8) != 0) {
            str13 = serverTeam2.avatar;
        } else {
            str13 = str4;
        }
        if ((i12 & 16) != 0) {
            str14 = serverTeam2.voteCount;
        } else {
            str14 = str5;
        }
        if ((i12 & 32) != 0) {
            str15 = serverTeam2.type;
        } else {
            str15 = str6;
        }
        if ((i12 & 64) != 0) {
            str16 = serverTeam2.abbreviation;
        } else {
            str16 = str7;
        }
        if ((i12 & 128) != 0) {
            str17 = serverTeam2.regularScore;
        } else {
            str17 = str8;
        }
        if ((i12 & 256) != 0) {
            map2 = serverTeam2.nameI18n;
        } else {
            map2 = map;
        }
        if ((i12 & 512) != 0) {
            str18 = serverTeam2.nameTag;
        } else {
            str18 = str9;
        }
        return serverTeam.copy(str10, str11, str12, str13, str14, str15, str16, str17, map2, str18);
    }

    public final String component1() {
        return this.f55202id;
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

    public final Map<String, String> component9() {
        return this.nameI18n;
    }

    public final ServerTeam copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map<String, String> map, String str9) {
        return new ServerTeam(str, str2, str3, str4, str5, str6, str7, str8, map, str9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServerTeam)) {
            return false;
        }
        ServerTeam serverTeam = (ServerTeam) obj;
        if (Intrinsics.c(this.f55202id, serverTeam.f55202id) && Intrinsics.c(this.name, serverTeam.name) && Intrinsics.c(this.score, serverTeam.score) && Intrinsics.c(this.avatar, serverTeam.avatar) && Intrinsics.c(this.voteCount, serverTeam.voteCount) && Intrinsics.c(this.type, serverTeam.type) && Intrinsics.c(this.abbreviation, serverTeam.abbreviation) && Intrinsics.c(this.regularScore, serverTeam.regularScore) && Intrinsics.c(this.nameI18n, serverTeam.nameI18n) && Intrinsics.c(this.nameTag, serverTeam.nameTag)) {
            return true;
        }
        return false;
    }

    public final String getAbbreviation() {
        return this.abbreviation;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getId() {
        return this.f55202id;
    }

    public final String getName() {
        return this.name;
    }

    public final Map<String, String> getNameI18n() {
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
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        String str = this.f55202id;
        int i20 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i21 = i11 * 31;
        String str2 = this.name;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i22 = (i21 + i12) * 31;
        String str3 = this.score;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i23 = (i22 + i13) * 31;
        String str4 = this.avatar;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i24 = (i23 + i14) * 31;
        String str5 = this.voteCount;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i25 = (i24 + i15) * 31;
        String str6 = this.type;
        if (str6 == null) {
            i16 = 0;
        } else {
            i16 = str6.hashCode();
        }
        int i26 = (i25 + i16) * 31;
        String str7 = this.abbreviation;
        if (str7 == null) {
            i17 = 0;
        } else {
            i17 = str7.hashCode();
        }
        int i27 = (i26 + i17) * 31;
        String str8 = this.regularScore;
        if (str8 == null) {
            i18 = 0;
        } else {
            i18 = str8.hashCode();
        }
        int i28 = (i27 + i18) * 31;
        Map<String, String> map = this.nameI18n;
        if (map == null) {
            i19 = 0;
        } else {
            i19 = map.hashCode();
        }
        int i29 = (i28 + i19) * 31;
        String str9 = this.nameTag;
        if (str9 != null) {
            i20 = str9.hashCode();
        }
        return i29 + i20;
    }

    public String toString() {
        String str = this.f55202id;
        String str2 = this.name;
        String str3 = this.score;
        String str4 = this.avatar;
        String str5 = this.voteCount;
        String str6 = this.type;
        String str7 = this.abbreviation;
        String str8 = this.regularScore;
        Map<String, String> map = this.nameI18n;
        String str9 = this.nameTag;
        return "ServerTeam(id=" + str + ", name=" + str2 + ", score=" + str3 + ", avatar=" + str4 + ", voteCount=" + str5 + ", type=" + str6 + ", abbreviation=" + str7 + ", regularScore=" + str8 + ", nameI18n=" + map + ", nameTag=" + str9 + ")";
    }

    public ServerTeam(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map<String, String> map, String str9) {
        this.f55202id = str;
        this.name = str2;
        this.score = str3;
        this.avatar = str4;
        this.voteCount = str5;
        this.type = str6;
        this.abbreviation = str7;
        this.regularScore = str8;
        this.nameI18n = map;
        this.nameTag = str9;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ServerTeam(java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.util.Map r20, java.lang.String r21, int r22, kotlin.jvm.internal.DefaultConstructorMarker r23) {
        /*
            r11 = this;
            r0 = r22
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r12
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r13
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r14
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r15
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0027
        L_0x0025:
            r6 = r16
        L_0x0027:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002d
            r7 = r2
            goto L_0x002f
        L_0x002d:
            r7 = r17
        L_0x002f:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0035
            r8 = r2
            goto L_0x0037
        L_0x0035:
            r8 = r18
        L_0x0037:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x003d
            r9 = r2
            goto L_0x003f
        L_0x003d:
            r9 = r19
        L_0x003f:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0045
            r10 = r2
            goto L_0x0047
        L_0x0045:
            r10 = r20
        L_0x0047:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L_0x004c
            goto L_0x004e
        L_0x004c:
            r2 = r21
        L_0x004e:
            r12 = r11
            r13 = r1
            r14 = r3
            r15 = r4
            r16 = r5
            r17 = r6
            r18 = r7
            r19 = r8
            r20 = r9
            r21 = r10
            r22 = r2
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mbwidget.data.ServerTeam.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Map, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
