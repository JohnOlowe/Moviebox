package com.transsion.upgradesdk.bean;

import androidx.collection.s;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.meituan.android.walle.ChannelReader;
import com.transsion.push.PushConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import vv.a;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b5\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B»\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0002\u0010\u001bJ\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0006HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0017HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0006HÆ\u0003J\t\u0010D\u001a\u00020\u0006HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003Jé\u0001\u0010K\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u0006HÆ\u0001J\u0013\u0010L\u001a\u00020M2\b\u0010N\u001a\u0004\u0018\u00010OHÖ\u0003J\t\u0010P\u001a\u00020\u0017HÖ\u0001J\t\u0010Q\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0011\u0010\u001a\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001dR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001dR\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0013\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b1\u0010+R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001dR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b3\u0010+R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001d¨\u0006R"}, d2 = {"Lcom/transsion/upgradesdk/bean/RequestBean;", "Ljava/io/Serializable;", "gaid", "", "pkg", "ver", "", "vn", "cy", "br", "mod", "androidVer", "appKey", "signMd5", "lan", "defaultLocale", "netType", "ua", "channel", "timestamp", "sign", "deviceNum", "systemVersionCode", "", "myCPU", "psVersionName", "psVersionCode", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;J)V", "getAndroidVer", "()Ljava/lang/String;", "getAppKey", "getBr", "getChannel", "getCy", "getDefaultLocale", "getDeviceNum", "getGaid", "getLan", "getMod", "getMyCPU", "getNetType", "getPkg", "getPsVersionCode", "()J", "getPsVersionName", "getSign", "getSignMd5", "getSystemVersionCode", "()I", "getTimestamp", "getUa", "getVer", "getVn", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", "upgradesdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* compiled from: source */
public final class RequestBean implements Serializable {
    private final String androidVer;
    private final String appKey;

    /* renamed from: br  reason: collision with root package name */
    private final String f68720br;
    private final String channel;

    /* renamed from: cy  reason: collision with root package name */
    private final String f68721cy;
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

    /* renamed from: ua  reason: collision with root package name */
    private final String f68722ua;
    private final long ver;

    /* renamed from: vn  reason: collision with root package name */
    private final String f68723vn;

    public RequestBean(String str, String str2, long j11, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, long j12, String str15, String str16, int i11, String str17, String str18, long j13) {
        String str19 = str2;
        String str20 = str3;
        String str21 = str4;
        String str22 = str5;
        String str23 = str6;
        String str24 = str7;
        String str25 = str8;
        String str26 = str9;
        String str27 = str10;
        String str28 = str11;
        String str29 = str12;
        String str30 = str13;
        String str31 = str14;
        String str32 = str18;
        Intrinsics.h(str19, PushConstants.PROVIDER_FIELD_PKG);
        Intrinsics.h(str20, "vn");
        Intrinsics.h(str21, "cy");
        Intrinsics.h(str22, TtmlNode.TAG_BR);
        Intrinsics.h(str23, "mod");
        Intrinsics.h(str24, "androidVer");
        Intrinsics.h(str25, PushConstants.PROVIDER_FIELD_APP_KEY);
        Intrinsics.h(str26, "signMd5");
        Intrinsics.h(str27, "lan");
        Intrinsics.h(str28, "defaultLocale");
        Intrinsics.h(str29, "netType");
        Intrinsics.h(str30, "ua");
        Intrinsics.h(str31, ChannelReader.CHANNEL_KEY);
        Intrinsics.h(str15, TmcConstants.EXTRA_APP_DEV_TOKEN);
        Intrinsics.h(str17, "myCPU");
        Intrinsics.h(str18, "psVersionName");
        this.gaid = str;
        this.pkg = str19;
        this.ver = j11;
        this.f68723vn = str20;
        this.f68721cy = str21;
        this.f68720br = str22;
        this.mod = str23;
        this.androidVer = str24;
        this.appKey = str25;
        this.signMd5 = str26;
        this.lan = str27;
        this.defaultLocale = str28;
        this.netType = str29;
        this.f68722ua = str30;
        this.channel = str31;
        this.timestamp = j12;
        this.sign = str15;
        this.deviceNum = str16;
        this.systemVersionCode = i11;
        this.myCPU = str17;
        this.psVersionName = str18;
        this.psVersionCode = j13;
    }

    public static /* synthetic */ RequestBean copy$default(RequestBean requestBean, String str, String str2, long j11, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, long j12, String str15, String str16, int i11, String str17, String str18, long j13, int i12, Object obj) {
        RequestBean requestBean2 = requestBean;
        int i13 = i12;
        String str19 = (i13 & 1) != 0 ? requestBean2.gaid : str;
        String str20 = (i13 & 2) != 0 ? requestBean2.pkg : str2;
        long j14 = (i13 & 4) != 0 ? requestBean2.ver : j11;
        String str21 = (i13 & 8) != 0 ? requestBean2.f68723vn : str3;
        String str22 = (i13 & 16) != 0 ? requestBean2.f68721cy : str4;
        String str23 = (i13 & 32) != 0 ? requestBean2.f68720br : str5;
        String str24 = (i13 & 64) != 0 ? requestBean2.mod : str6;
        String str25 = (i13 & 128) != 0 ? requestBean2.androidVer : str7;
        String str26 = (i13 & 256) != 0 ? requestBean2.appKey : str8;
        String str27 = (i13 & 512) != 0 ? requestBean2.signMd5 : str9;
        String str28 = (i13 & 1024) != 0 ? requestBean2.lan : str10;
        String str29 = (i13 & 2048) != 0 ? requestBean2.defaultLocale : str11;
        return requestBean.copy(str19, str20, j14, str21, str22, str23, str24, str25, str26, str27, str28, str29, (i13 & 4096) != 0 ? requestBean2.netType : str12, (i13 & 8192) != 0 ? requestBean2.f68722ua : str13, (i13 & 16384) != 0 ? requestBean2.channel : str14, (i13 & 32768) != 0 ? requestBean2.timestamp : j12, (i13 & 65536) != 0 ? requestBean2.sign : str15, (131072 & i13) != 0 ? requestBean2.deviceNum : str16, (i13 & 262144) != 0 ? requestBean2.systemVersionCode : i11, (i13 & 524288) != 0 ? requestBean2.myCPU : str17, (i13 & 1048576) != 0 ? requestBean2.psVersionName : str18, (i13 & 2097152) != 0 ? requestBean2.psVersionCode : j13);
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
        return this.f68722ua;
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
        return this.f68723vn;
    }

    public final String component5() {
        return this.f68721cy;
    }

    public final String component6() {
        return this.f68720br;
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

    public final RequestBean copy(String str, String str2, long j11, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, long j12, String str15, String str16, int i11, String str17, String str18, long j13) {
        String str19 = str;
        Intrinsics.h(str2, PushConstants.PROVIDER_FIELD_PKG);
        Intrinsics.h(str3, "vn");
        Intrinsics.h(str4, "cy");
        Intrinsics.h(str5, TtmlNode.TAG_BR);
        Intrinsics.h(str6, "mod");
        Intrinsics.h(str7, "androidVer");
        Intrinsics.h(str8, PushConstants.PROVIDER_FIELD_APP_KEY);
        Intrinsics.h(str9, "signMd5");
        Intrinsics.h(str10, "lan");
        Intrinsics.h(str11, "defaultLocale");
        Intrinsics.h(str12, "netType");
        Intrinsics.h(str13, "ua");
        Intrinsics.h(str14, ChannelReader.CHANNEL_KEY);
        Intrinsics.h(str15, TmcConstants.EXTRA_APP_DEV_TOKEN);
        Intrinsics.h(str17, "myCPU");
        Intrinsics.h(str18, "psVersionName");
        return new RequestBean(str, str2, j11, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, j12, str15, str16, i11, str17, str18, j13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RequestBean)) {
            return false;
        }
        RequestBean requestBean = (RequestBean) obj;
        if (Intrinsics.c(this.gaid, requestBean.gaid) && Intrinsics.c(this.pkg, requestBean.pkg) && this.ver == requestBean.ver && Intrinsics.c(this.f68723vn, requestBean.f68723vn) && Intrinsics.c(this.f68721cy, requestBean.f68721cy) && Intrinsics.c(this.f68720br, requestBean.f68720br) && Intrinsics.c(this.mod, requestBean.mod) && Intrinsics.c(this.androidVer, requestBean.androidVer) && Intrinsics.c(this.appKey, requestBean.appKey) && Intrinsics.c(this.signMd5, requestBean.signMd5) && Intrinsics.c(this.lan, requestBean.lan) && Intrinsics.c(this.defaultLocale, requestBean.defaultLocale) && Intrinsics.c(this.netType, requestBean.netType) && Intrinsics.c(this.f68722ua, requestBean.f68722ua) && Intrinsics.c(this.channel, requestBean.channel) && this.timestamp == requestBean.timestamp && Intrinsics.c(this.sign, requestBean.sign) && Intrinsics.c(this.deviceNum, requestBean.deviceNum) && this.systemVersionCode == requestBean.systemVersionCode && Intrinsics.c(this.myCPU, requestBean.myCPU) && Intrinsics.c(this.psVersionName, requestBean.psVersionName) && this.psVersionCode == requestBean.psVersionCode) {
            return true;
        }
        return false;
    }

    public final String getAndroidVer() {
        return this.androidVer;
    }

    public final String getAppKey() {
        return this.appKey;
    }

    public final String getBr() {
        return this.f68720br;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final String getCy() {
        return this.f68721cy;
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
        return this.f68722ua;
    }

    public final long getVer() {
        return this.ver;
    }

    public final String getVn() {
        return this.f68723vn;
    }

    public int hashCode() {
        int i11;
        String str = this.gaid;
        int i12 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int a11 = a.a(this.sign, (s.a(this.timestamp) + a.a(this.channel, a.a(this.f68722ua, a.a(this.netType, a.a(this.defaultLocale, a.a(this.lan, a.a(this.signMd5, a.a(this.appKey, a.a(this.androidVer, a.a(this.mod, a.a(this.f68720br, a.a(this.f68721cy, a.a(this.f68723vn, (s.a(this.ver) + a.a(this.pkg, i11 * 31, 31)) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31)) * 31, 31);
        String str2 = this.deviceNum;
        if (str2 != null) {
            i12 = str2.hashCode();
        }
        return s.a(this.psVersionCode) + a.a(this.psVersionName, a.a(this.myCPU, (this.systemVersionCode + ((a11 + i12) * 31)) * 31, 31), 31);
    }

    public String toString() {
        return "RequestBean(gaid=" + this.gaid + ", pkg=" + this.pkg + ", ver=" + this.ver + ", vn=" + this.f68723vn + ", cy=" + this.f68721cy + ", br=" + this.f68720br + ", mod=" + this.mod + ", androidVer=" + this.androidVer + ", appKey=" + this.appKey + ", signMd5=" + this.signMd5 + ", lan=" + this.lan + ", defaultLocale=" + this.defaultLocale + ", netType=" + this.netType + ", ua=" + this.f68722ua + ", channel=" + this.channel + ", timestamp=" + this.timestamp + ", sign=" + this.sign + ", deviceNum=" + this.deviceNum + ", systemVersionCode=" + this.systemVersionCode + ", myCPU=" + this.myCPU + ", psVersionName=" + this.psVersionName + ", psVersionCode=" + this.psVersionCode + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RequestBean(String str, String str2, long j11, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, long j12, String str15, String str16, int i11, String str17, String str18, long j13, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j11, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, j12, str15, (i12 & 131072) != 0 ? "" : str16, i11, str17, str18, j13);
    }
}
