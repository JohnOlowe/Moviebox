/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upgradesdk.bean;

import androidx.collection.s;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import vv.a;

public final class RequestBean
implements Serializable {
    private final String androidVer;
    private final String appKey;
    private final String br;
    private final String channel;
    private final String cy;
    private final String defaultLocale;
    private final String deviceNum;
    private final String gaid;
    private final String lan;
    private final String mod;
    private final String myCPU;
    private final String netType;
    private final String pkg;
    private final long psVersionCode;
    private final String psVersionName;
    private final String sign;
    private final String signMd5;
    private final int systemVersionCode;
    private final long timestamp;
    private final String ua;
    private final long ver;
    private final String vn;

    public RequestBean(String string2, String string3, long l8, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, String string14, String string15, long l9, String string16, String string17, int n8, String string18, String string19, long l10) {
        Intrinsics.h(string3, "pkg");
        Intrinsics.h(string4, "vn");
        Intrinsics.h(string5, "cy");
        Intrinsics.h(string6, "br");
        Intrinsics.h(string7, "mod");
        Intrinsics.h(string8, "androidVer");
        Intrinsics.h(string9, "appKey");
        Intrinsics.h(string10, "signMd5");
        Intrinsics.h(string11, "lan");
        Intrinsics.h(string12, "defaultLocale");
        Intrinsics.h(string13, "netType");
        Intrinsics.h(string14, "ua");
        Intrinsics.h(string15, "channel");
        Intrinsics.h(string16, "sign");
        Intrinsics.h(string18, "myCPU");
        Intrinsics.h(string19, "psVersionName");
        this.gaid = string2;
        this.pkg = string3;
        this.ver = l8;
        this.vn = string4;
        this.cy = string5;
        this.br = string6;
        this.mod = string7;
        this.androidVer = string8;
        this.appKey = string9;
        this.signMd5 = string10;
        this.lan = string11;
        this.defaultLocale = string12;
        this.netType = string13;
        this.ua = string14;
        this.channel = string15;
        this.timestamp = l9;
        this.sign = string16;
        this.deviceNum = string17;
        this.systemVersionCode = n8;
        this.myCPU = string18;
        this.psVersionName = string19;
        this.psVersionCode = l10;
    }

    public /* synthetic */ RequestBean(String string2, String string3, long l8, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, String string14, String string15, long l9, String string16, String string17, int n8, String string18, String string19, long l10, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        String string20;
        int n10 = n9 & 0x20000;
        String string21 = n10 != 0 ? (string20 = "") : string17;
        this(string2, string3, l8, string4, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14, string15, l9, string16, string21, n8, string18, string19, l10);
    }

    public static /* synthetic */ RequestBean copy$default(RequestBean requestBean, String string2, String string3, long l8, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, String string14, String string15, long l9, String string16, String string17, int n8, String string18, String string19, long l10, int n9, Object object) {
        RequestBean requestBean2 = requestBean;
        int n10 = n9;
        int n11 = n9 & 1;
        String string20 = n11 != 0 ? requestBean.gaid : string2;
        int n12 = n10 & 2;
        String string21 = n12 != 0 ? requestBean2.pkg : string3;
        int n13 = n10 & 4;
        long l11 = n13 != 0 ? requestBean2.ver : l8;
        int n14 = n10 & 8;
        String string22 = n14 != 0 ? requestBean2.vn : string4;
        int n15 = n10 & 0x10;
        String string23 = n15 != 0 ? requestBean2.cy : string5;
        int n16 = n10 & 0x20;
        String string24 = n16 != 0 ? requestBean2.br : string6;
        int n17 = n10 & 0x40;
        String string25 = n17 != 0 ? requestBean2.mod : string7;
        int n18 = n10 & 0x80;
        String string26 = n18 != 0 ? requestBean2.androidVer : string8;
        int n19 = n10 & 0x100;
        String string27 = n19 != 0 ? requestBean2.appKey : string9;
        int n20 = n10 & 0x200;
        String string28 = n20 != 0 ? requestBean2.signMd5 : string10;
        int n21 = n10 & 0x400;
        String string29 = n21 != 0 ? requestBean2.lan : string11;
        int n22 = n10 & 0x800;
        String string30 = n22 != 0 ? requestBean2.defaultLocale : string12;
        int n23 = n10 & 0x1000;
        String string31 = n23 != 0 ? requestBean2.netType : string13;
        string13 = string31;
        n23 = n10 & 0x2000;
        string31 = n23 != 0 ? requestBean2.ua : string14;
        string14 = string31;
        n23 = n10 & 0x4000;
        string31 = n23 != 0 ? requestBean2.channel : string15;
        int n24 = n10 & 0x8000;
        string12 = string30;
        string15 = string31;
        long l12 = n24 != 0 ? requestBean2.timestamp : l9;
        n24 = n10 & 0x10000;
        l9 = l12;
        string30 = n24 != 0 ? requestBean2.sign : string16;
        n23 = 0x20000 & n10;
        string31 = n23 != 0 ? requestBean2.deviceNum : string17;
        n24 = n10 & 0x40000;
        string17 = string31;
        n23 = n24 != 0 ? requestBean2.systemVersionCode : n8;
        n24 = n10 & 0x80000;
        n8 = n23;
        string31 = n24 != 0 ? requestBean2.myCPU : string18;
        n24 = n10 & 0x100000;
        string18 = string31;
        string31 = n24 != 0 ? requestBean2.psVersionName : string19;
        n24 = 0x200000;
        string16 = string30;
        string19 = string31;
        l12 = (n10 &= n24) != 0 ? requestBean2.psVersionCode : l10;
        string2 = string20;
        string3 = string21;
        l8 = l11;
        string4 = string22;
        string5 = string23;
        string6 = string24;
        string7 = string25;
        string8 = string26;
        string9 = string27;
        string10 = string28;
        string11 = string29;
        l10 = l12;
        return requestBean.copy(string20, string21, l11, string22, string23, string24, string25, string26, string27, string28, string29, string12, string13, string14, string15, l9, string16, string17, n8, string18, string19, l12);
    }

    public final String component1() {
        return this.gaid;
    }

    public final String component10() {
        return this.signMd5;
    }

    public final String component11() {
        return this.lan;
    }

    public final String component12() {
        return this.defaultLocale;
    }

    public final String component13() {
        return this.netType;
    }

    public final String component14() {
        return this.ua;
    }

    public final String component15() {
        return this.channel;
    }

    public final long component16() {
        return this.timestamp;
    }

    public final String component17() {
        return this.sign;
    }

    public final String component18() {
        return this.deviceNum;
    }

    public final int component19() {
        return this.systemVersionCode;
    }

    public final String component2() {
        return this.pkg;
    }

    public final String component20() {
        return this.myCPU;
    }

    public final String component21() {
        return this.psVersionName;
    }

    public final long component22() {
        return this.psVersionCode;
    }

    public final long component3() {
        return this.ver;
    }

    public final String component4() {
        return this.vn;
    }

    public final String component5() {
        return this.cy;
    }

    public final String component6() {
        return this.br;
    }

    public final String component7() {
        return this.mod;
    }

    public final String component8() {
        return this.androidVer;
    }

    public final String component9() {
        return this.appKey;
    }

    public final RequestBean copy(String string2, String string3, long l8, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, String string14, String string15, long l9, String string16, String string17, int n8, String string18, String string19, long l10) {
        Intrinsics.h(string3, "pkg");
        Intrinsics.h(string4, "vn");
        Intrinsics.h(string5, "cy");
        Intrinsics.h(string6, "br");
        Intrinsics.h(string7, "mod");
        Intrinsics.h(string8, "androidVer");
        Intrinsics.h(string9, "appKey");
        Intrinsics.h(string10, "signMd5");
        Intrinsics.h(string11, "lan");
        Intrinsics.h(string12, "defaultLocale");
        Intrinsics.h(string13, "netType");
        Intrinsics.h(string14, "ua");
        Intrinsics.h(string15, "channel");
        Intrinsics.h(string16, "sign");
        Intrinsics.h(string18, "myCPU");
        Intrinsics.h(string19, "psVersionName");
        RequestBean requestBean = new RequestBean(string2, string3, l8, string4, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14, string15, l9, string16, string17, n8, string18, string19, l10);
        return requestBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof RequestBean;
        if (n8 == 0) {
            return false;
        }
        object = (RequestBean)object;
        String string2 = this.gaid;
        String string3 = ((RequestBean)object).gaid;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.pkg;
        string3 = ((RequestBean)object).pkg;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        long l8 = this.ver;
        long l9 = ((RequestBean)object).ver;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        string2 = this.vn;
        string3 = ((RequestBean)object).vn;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.cy;
        string3 = ((RequestBean)object).cy;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.br;
        string3 = ((RequestBean)object).br;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.mod;
        string3 = ((RequestBean)object).mod;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.androidVer;
        string3 = ((RequestBean)object).androidVer;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.appKey;
        string3 = ((RequestBean)object).appKey;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.signMd5;
        string3 = ((RequestBean)object).signMd5;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.lan;
        string3 = ((RequestBean)object).lan;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.defaultLocale;
        string3 = ((RequestBean)object).defaultLocale;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.netType;
        string3 = ((RequestBean)object).netType;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.ua;
        string3 = ((RequestBean)object).ua;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.channel;
        string3 = ((RequestBean)object).channel;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        l8 = this.timestamp;
        l9 = ((RequestBean)object).timestamp;
        long l11 = l8 - l9;
        n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        string2 = this.sign;
        string3 = ((RequestBean)object).sign;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.deviceNum;
        string3 = ((RequestBean)object).deviceNum;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.systemVersionCode;
        int n9 = ((RequestBean)object).systemVersionCode;
        if (n8 != n9) {
            return false;
        }
        string2 = this.myCPU;
        string3 = ((RequestBean)object).myCPU;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.psVersionName;
        string3 = ((RequestBean)object).psVersionName;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        l8 = this.psVersionCode;
        l9 = ((RequestBean)object).psVersionCode;
        long l12 = l8 - l9;
        long l13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (l13 != false) {
            return false;
        }
        return bl;
    }

    public final String getAndroidVer() {
        return this.androidVer;
    }

    public final String getAppKey() {
        return this.appKey;
    }

    public final String getBr() {
        return this.br;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final String getCy() {
        return this.cy;
    }

    public final String getDefaultLocale() {
        return this.defaultLocale;
    }

    public final String getDeviceNum() {
        return this.deviceNum;
    }

    public final String getGaid() {
        return this.gaid;
    }

    public final String getLan() {
        return this.lan;
    }

    public final String getMod() {
        return this.mod;
    }

    public final String getMyCPU() {
        return this.myCPU;
    }

    public final String getNetType() {
        return this.netType;
    }

    public final String getPkg() {
        return this.pkg;
    }

    public final long getPsVersionCode() {
        return this.psVersionCode;
    }

    public final String getPsVersionName() {
        return this.psVersionName;
    }

    public final String getSign() {
        return this.sign;
    }

    public final String getSignMd5() {
        return this.signMd5;
    }

    public final int getSystemVersionCode() {
        return this.systemVersionCode;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getUa() {
        return this.ua;
    }

    public final long getVer() {
        return this.ver;
    }

    public final String getVn() {
        return this.vn;
    }

    public int hashCode() {
        int n8;
        String string2 = this.gaid;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        int n10 = 31;
        n8 *= n10;
        n8 = a.a(this.pkg, n8, n10);
        int n11 = (s.a(this.ver) + n8) * n10;
        n8 = a.a(this.vn, n11, n10);
        n8 = a.a(this.cy, n8, n10);
        n8 = a.a(this.br, n8, n10);
        n8 = a.a(this.mod, n8, n10);
        n8 = a.a(this.androidVer, n8, n10);
        n8 = a.a(this.appKey, n8, n10);
        n8 = a.a(this.signMd5, n8, n10);
        n8 = a.a(this.lan, n8, n10);
        n8 = a.a(this.defaultLocale, n8, n10);
        n8 = a.a(this.netType, n8, n10);
        n8 = a.a(this.ua, n8, n10);
        n8 = a.a(this.channel, n8, n10);
        long l8 = this.timestamp;
        n11 = (s.a(l8) + n8) * n10;
        string2 = this.sign;
        n8 = a.a(string2, n11, n10);
        String string3 = this.deviceNum;
        if (string3 != null) {
            n9 = string3.hashCode();
        }
        n8 = (n8 + n9) * n10;
        n9 = (this.systemVersionCode + n8) * n10;
        n8 = a.a(this.myCPU, n9, n10);
        n8 = a.a(this.psVersionName, n8, n10);
        return s.a(this.psVersionCode) + n8;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("RequestBean(gaid=");
        String string2 = this.gaid;
        stringBuilder.append(string2);
        stringBuilder.append(", pkg=");
        string2 = this.pkg;
        stringBuilder.append(string2);
        stringBuilder.append(", ver=");
        long l8 = this.ver;
        stringBuilder.append(l8);
        stringBuilder.append(", vn=");
        string2 = this.vn;
        stringBuilder.append(string2);
        stringBuilder.append(", cy=");
        string2 = this.cy;
        stringBuilder.append(string2);
        stringBuilder.append(", br=");
        string2 = this.br;
        stringBuilder.append(string2);
        stringBuilder.append(", mod=");
        string2 = this.mod;
        stringBuilder.append(string2);
        stringBuilder.append(", androidVer=");
        string2 = this.androidVer;
        stringBuilder.append(string2);
        stringBuilder.append(", appKey=");
        string2 = this.appKey;
        stringBuilder.append(string2);
        stringBuilder.append(", signMd5=");
        string2 = this.signMd5;
        stringBuilder.append(string2);
        stringBuilder.append(", lan=");
        string2 = this.lan;
        stringBuilder.append(string2);
        stringBuilder.append(", defaultLocale=");
        string2 = this.defaultLocale;
        stringBuilder.append(string2);
        stringBuilder.append(", netType=");
        string2 = this.netType;
        stringBuilder.append(string2);
        stringBuilder.append(", ua=");
        string2 = this.ua;
        stringBuilder.append(string2);
        stringBuilder.append(", channel=");
        string2 = this.channel;
        stringBuilder.append(string2);
        stringBuilder.append(", timestamp=");
        l8 = this.timestamp;
        stringBuilder.append(l8);
        stringBuilder.append(", sign=");
        string2 = this.sign;
        stringBuilder.append(string2);
        stringBuilder.append(", deviceNum=");
        string2 = this.deviceNum;
        stringBuilder.append(string2);
        stringBuilder.append(", systemVersionCode=");
        int n8 = this.systemVersionCode;
        stringBuilder.append(n8);
        stringBuilder.append(", myCPU=");
        string2 = this.myCPU;
        stringBuilder.append(string2);
        stringBuilder.append(", psVersionName=");
        string2 = this.psVersionName;
        stringBuilder.append(string2);
        stringBuilder.append(", psVersionCode=");
        l8 = this.psVersionCode;
        stringBuilder.append(l8);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}

