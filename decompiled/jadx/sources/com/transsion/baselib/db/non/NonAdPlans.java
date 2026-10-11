package com.transsion.baselib.db.non;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.mvel2.ast.ASTNode;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\bk\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B»\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010_\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010/J\u0010\u0010`\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010/J\u000b\u0010a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010m\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010/J\u000b\u0010n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÄ\u0002\u0010s\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010tJ\u0013\u0010u\u001a\u00020v2\b\u0010w\u001a\u0004\u0018\u00010xHÖ\u0003J\t\u0010y\u001a\u00020\nHÖ\u0001J\t\u0010z\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010!\"\u0004\b+\u0010#R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010!\"\u0004\b-\u0010#R\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\b3\u0010/\"\u0004\b4\u00101R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010!\"\u0004\b6\u0010#R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010!\"\u0004\b8\u0010#R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010!\"\u0004\b:\u0010#R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010!\"\u0004\b<\u0010#R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010!\"\u0004\b>\u0010#R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010!\"\u0004\b@\u0010#R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010!\"\u0004\bB\u0010#R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010!\"\u0004\bD\u0010#R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010!\"\u0004\bF\u0010#R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010!\"\u0004\bH\u0010#R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010!\"\u0004\bJ\u0010#R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010!\"\u0004\bL\u0010#R\u001e\u0010\u0018\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\bM\u0010/\"\u0004\bN\u00101R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010!\"\u0004\bP\u0010#R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010!\"\u0004\bR\u0010#R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010!\"\u0004\bT\u0010#R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010!\"\u0004\bV\u0010#R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010!\"\u0004\bX\u0010#¨\u0006{"}, d2 = {"Lcom/transsion/baselib/db/non/NonAdPlans;", "Ljava/io/Serializable;", "id", "", "version", "name", "startTime", "endTime", "extraConfig", "displayTimes", "", "showedTimes", "showDate", "advertiserName", "advertiserAvatar", "advertiserAvatarPath", "brand", "denyBrand", "model", "denyModel", "country", "scenes", "adMaterialList", "adPlanUpdateTime", "sort", "adShowLevel", "filterClientVersion", "adPlanCreateTime", "appStarDesc", "appSizeDesc", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getVersion", "setVersion", "getName", "setName", "getStartTime", "setStartTime", "getEndTime", "setEndTime", "getExtraConfig", "setExtraConfig", "getDisplayTimes", "()Ljava/lang/Integer;", "setDisplayTimes", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getShowedTimes", "setShowedTimes", "getShowDate", "setShowDate", "getAdvertiserName", "setAdvertiserName", "getAdvertiserAvatar", "setAdvertiserAvatar", "getAdvertiserAvatarPath", "setAdvertiserAvatarPath", "getBrand", "setBrand", "getDenyBrand", "setDenyBrand", "getModel", "setModel", "getDenyModel", "setDenyModel", "getCountry", "setCountry", "getScenes", "setScenes", "getAdMaterialList", "setAdMaterialList", "getAdPlanUpdateTime", "setAdPlanUpdateTime", "getSort", "setSort", "getAdShowLevel", "setAdShowLevel", "getFilterClientVersion", "setFilterClientVersion", "getAdPlanCreateTime", "setAdPlanCreateTime", "getAppStarDesc", "setAppStarDesc", "getAppSizeDesc", "setAppSizeDesc", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/transsion/baselib/db/non/NonAdPlans;", "equals", "", "other", "", "hashCode", "toString", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated
@Keep
/* compiled from: source */
public final class NonAdPlans implements Serializable {
    private String adMaterialList;
    private String adPlanCreateTime;
    private String adPlanUpdateTime;
    private String adShowLevel;
    private String advertiserAvatar;
    private String advertiserAvatarPath;
    private String advertiserName;
    private String appSizeDesc;
    private String appStarDesc;
    private String brand;
    private String country;
    private String denyBrand;
    private String denyModel;
    private Integer displayTimes;
    private String endTime;
    private String extraConfig;
    private String filterClientVersion;

    /* renamed from: id  reason: collision with root package name */
    private String f1641id;
    private String model;
    private String name;
    private String scenes;
    private String showDate;
    private Integer showedTimes;
    private Integer sort;
    private String startTime;
    private String version;

    public NonAdPlans(String str, String str2, String str3, String str4, String str5, String str6, Integer num, Integer num2, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, Integer num3, String str19, String str20, String str21, String str22, String str23) {
        Intrinsics.h(str, "id");
        this.f1641id = str;
        this.version = str2;
        this.name = str3;
        this.startTime = str4;
        this.endTime = str5;
        this.extraConfig = str6;
        this.displayTimes = num;
        this.showedTimes = num2;
        this.showDate = str7;
        this.advertiserName = str8;
        this.advertiserAvatar = str9;
        this.advertiserAvatarPath = str10;
        this.brand = str11;
        this.denyBrand = str12;
        this.model = str13;
        this.denyModel = str14;
        this.country = str15;
        this.scenes = str16;
        this.adMaterialList = str17;
        this.adPlanUpdateTime = str18;
        this.sort = num3;
        this.adShowLevel = str19;
        this.filterClientVersion = str20;
        this.adPlanCreateTime = str21;
        this.appStarDesc = str22;
        this.appSizeDesc = str23;
    }

    public static /* synthetic */ NonAdPlans copy$default(NonAdPlans nonAdPlans, String str, String str2, String str3, String str4, String str5, String str6, Integer num, Integer num2, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, Integer num3, String str19, String str20, String str21, String str22, String str23, int i11, Object obj) {
        NonAdPlans nonAdPlans2 = nonAdPlans;
        int i12 = i11;
        return nonAdPlans.copy((i12 & 1) != 0 ? nonAdPlans2.f1641id : str, (i12 & 2) != 0 ? nonAdPlans2.version : str2, (i12 & 4) != 0 ? nonAdPlans2.name : str3, (i12 & 8) != 0 ? nonAdPlans2.startTime : str4, (i12 & 16) != 0 ? nonAdPlans2.endTime : str5, (i12 & 32) != 0 ? nonAdPlans2.extraConfig : str6, (i12 & 64) != 0 ? nonAdPlans2.displayTimes : num, (i12 & 128) != 0 ? nonAdPlans2.showedTimes : num2, (i12 & 256) != 0 ? nonAdPlans2.showDate : str7, (i12 & 512) != 0 ? nonAdPlans2.advertiserName : str8, (i12 & 1024) != 0 ? nonAdPlans2.advertiserAvatar : str9, (i12 & 2048) != 0 ? nonAdPlans2.advertiserAvatarPath : str10, (i12 & 4096) != 0 ? nonAdPlans2.brand : str11, (i12 & 8192) != 0 ? nonAdPlans2.denyBrand : str12, (i12 & 16384) != 0 ? nonAdPlans2.model : str13, (i12 & 32768) != 0 ? nonAdPlans2.denyModel : str14, (i12 & 65536) != 0 ? nonAdPlans2.country : str15, (i12 & 131072) != 0 ? nonAdPlans2.scenes : str16, (i12 & 262144) != 0 ? nonAdPlans2.adMaterialList : str17, (i12 & 524288) != 0 ? nonAdPlans2.adPlanUpdateTime : str18, (i12 & 1048576) != 0 ? nonAdPlans2.sort : num3, (i12 & 2097152) != 0 ? nonAdPlans2.adShowLevel : str19, (i12 & 4194304) != 0 ? nonAdPlans2.filterClientVersion : str20, (i12 & 8388608) != 0 ? nonAdPlans2.adPlanCreateTime : str21, (i12 & 16777216) != 0 ? nonAdPlans2.appStarDesc : str22, (i12 & ASTNode.PCTX_STORED) != 0 ? nonAdPlans2.appSizeDesc : str23);
    }

    public final String component1() {
        return this.f1641id;
    }

    public final String component10() {
        return this.advertiserName;
    }

    public final String component11() {
        return this.advertiserAvatar;
    }

    public final String component12() {
        return this.advertiserAvatarPath;
    }

    public final String component13() {
        return this.brand;
    }

    public final String component14() {
        return this.denyBrand;
    }

    public final String component15() {
        return this.model;
    }

    public final String component16() {
        return this.denyModel;
    }

    public final String component17() {
        return this.country;
    }

    public final String component18() {
        return this.scenes;
    }

    public final String component19() {
        return this.adMaterialList;
    }

    public final String component2() {
        return this.version;
    }

    public final String component20() {
        return this.adPlanUpdateTime;
    }

    public final Integer component21() {
        return this.sort;
    }

    public final String component22() {
        return this.adShowLevel;
    }

    public final String component23() {
        return this.filterClientVersion;
    }

    public final String component24() {
        return this.adPlanCreateTime;
    }

    public final String component25() {
        return this.appStarDesc;
    }

    public final String component26() {
        return this.appSizeDesc;
    }

    public final String component3() {
        return this.name;
    }

    public final String component4() {
        return this.startTime;
    }

    public final String component5() {
        return this.endTime;
    }

    public final String component6() {
        return this.extraConfig;
    }

    public final Integer component7() {
        return this.displayTimes;
    }

    public final Integer component8() {
        return this.showedTimes;
    }

    public final String component9() {
        return this.showDate;
    }

    public final NonAdPlans copy(String str, String str2, String str3, String str4, String str5, String str6, Integer num, Integer num2, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, Integer num3, String str19, String str20, String str21, String str22, String str23) {
        String str24 = str;
        String str25 = str24;
        Intrinsics.h(str24, "id");
        return new NonAdPlans(str24, str2, str3, str4, str5, str6, num, num2, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, num3, str19, str20, str21, str22, str23);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NonAdPlans)) {
            return false;
        }
        NonAdPlans nonAdPlans = (NonAdPlans) obj;
        if (Intrinsics.c(this.f1641id, nonAdPlans.f1641id) && Intrinsics.c(this.version, nonAdPlans.version) && Intrinsics.c(this.name, nonAdPlans.name) && Intrinsics.c(this.startTime, nonAdPlans.startTime) && Intrinsics.c(this.endTime, nonAdPlans.endTime) && Intrinsics.c(this.extraConfig, nonAdPlans.extraConfig) && Intrinsics.c(this.displayTimes, nonAdPlans.displayTimes) && Intrinsics.c(this.showedTimes, nonAdPlans.showedTimes) && Intrinsics.c(this.showDate, nonAdPlans.showDate) && Intrinsics.c(this.advertiserName, nonAdPlans.advertiserName) && Intrinsics.c(this.advertiserAvatar, nonAdPlans.advertiserAvatar) && Intrinsics.c(this.advertiserAvatarPath, nonAdPlans.advertiserAvatarPath) && Intrinsics.c(this.brand, nonAdPlans.brand) && Intrinsics.c(this.denyBrand, nonAdPlans.denyBrand) && Intrinsics.c(this.model, nonAdPlans.model) && Intrinsics.c(this.denyModel, nonAdPlans.denyModel) && Intrinsics.c(this.country, nonAdPlans.country) && Intrinsics.c(this.scenes, nonAdPlans.scenes) && Intrinsics.c(this.adMaterialList, nonAdPlans.adMaterialList) && Intrinsics.c(this.adPlanUpdateTime, nonAdPlans.adPlanUpdateTime) && Intrinsics.c(this.sort, nonAdPlans.sort) && Intrinsics.c(this.adShowLevel, nonAdPlans.adShowLevel) && Intrinsics.c(this.filterClientVersion, nonAdPlans.filterClientVersion) && Intrinsics.c(this.adPlanCreateTime, nonAdPlans.adPlanCreateTime) && Intrinsics.c(this.appStarDesc, nonAdPlans.appStarDesc) && Intrinsics.c(this.appSizeDesc, nonAdPlans.appSizeDesc)) {
            return true;
        }
        return false;
    }

    public final String getAdMaterialList() {
        return this.adMaterialList;
    }

    public final String getAdPlanCreateTime() {
        return this.adPlanCreateTime;
    }

    public final String getAdPlanUpdateTime() {
        return this.adPlanUpdateTime;
    }

    public final String getAdShowLevel() {
        return this.adShowLevel;
    }

    public final String getAdvertiserAvatar() {
        return this.advertiserAvatar;
    }

    public final String getAdvertiserAvatarPath() {
        return this.advertiserAvatarPath;
    }

    public final String getAdvertiserName() {
        return this.advertiserName;
    }

    public final String getAppSizeDesc() {
        return this.appSizeDesc;
    }

    public final String getAppStarDesc() {
        return this.appStarDesc;
    }

    public final String getBrand() {
        return this.brand;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getDenyBrand() {
        return this.denyBrand;
    }

    public final String getDenyModel() {
        return this.denyModel;
    }

    public final Integer getDisplayTimes() {
        return this.displayTimes;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final String getExtraConfig() {
        return this.extraConfig;
    }

    public final String getFilterClientVersion() {
        return this.filterClientVersion;
    }

    public final String getId() {
        return this.f1641id;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getName() {
        return this.name;
    }

    public final String getScenes() {
        return this.scenes;
    }

    public final String getShowDate() {
        return this.showDate;
    }

    public final Integer getShowedTimes() {
        return this.showedTimes;
    }

    public final Integer getSort() {
        return this.sort;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public final String getVersion() {
        return this.version;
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
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int hashCode = this.f1641id.hashCode() * 31;
        String str = this.version;
        int i35 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i36 = (hashCode + i11) * 31;
        String str2 = this.name;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i37 = (i36 + i12) * 31;
        String str3 = this.startTime;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i38 = (i37 + i13) * 31;
        String str4 = this.endTime;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i39 = (i38 + i14) * 31;
        String str5 = this.extraConfig;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i40 = (i39 + i15) * 31;
        Integer num = this.displayTimes;
        if (num == null) {
            i16 = 0;
        } else {
            i16 = num.hashCode();
        }
        int i41 = (i40 + i16) * 31;
        Integer num2 = this.showedTimes;
        if (num2 == null) {
            i17 = 0;
        } else {
            i17 = num2.hashCode();
        }
        int i42 = (i41 + i17) * 31;
        String str6 = this.showDate;
        if (str6 == null) {
            i18 = 0;
        } else {
            i18 = str6.hashCode();
        }
        int i43 = (i42 + i18) * 31;
        String str7 = this.advertiserName;
        if (str7 == null) {
            i19 = 0;
        } else {
            i19 = str7.hashCode();
        }
        int i44 = (i43 + i19) * 31;
        String str8 = this.advertiserAvatar;
        if (str8 == null) {
            i20 = 0;
        } else {
            i20 = str8.hashCode();
        }
        int i45 = (i44 + i20) * 31;
        String str9 = this.advertiserAvatarPath;
        if (str9 == null) {
            i21 = 0;
        } else {
            i21 = str9.hashCode();
        }
        int i46 = (i45 + i21) * 31;
        String str10 = this.brand;
        if (str10 == null) {
            i22 = 0;
        } else {
            i22 = str10.hashCode();
        }
        int i47 = (i46 + i22) * 31;
        String str11 = this.denyBrand;
        if (str11 == null) {
            i23 = 0;
        } else {
            i23 = str11.hashCode();
        }
        int i48 = (i47 + i23) * 31;
        String str12 = this.model;
        if (str12 == null) {
            i24 = 0;
        } else {
            i24 = str12.hashCode();
        }
        int i49 = (i48 + i24) * 31;
        String str13 = this.denyModel;
        if (str13 == null) {
            i25 = 0;
        } else {
            i25 = str13.hashCode();
        }
        int i50 = (i49 + i25) * 31;
        String str14 = this.country;
        if (str14 == null) {
            i26 = 0;
        } else {
            i26 = str14.hashCode();
        }
        int i51 = (i50 + i26) * 31;
        String str15 = this.scenes;
        if (str15 == null) {
            i27 = 0;
        } else {
            i27 = str15.hashCode();
        }
        int i52 = (i51 + i27) * 31;
        String str16 = this.adMaterialList;
        if (str16 == null) {
            i28 = 0;
        } else {
            i28 = str16.hashCode();
        }
        int i53 = (i52 + i28) * 31;
        String str17 = this.adPlanUpdateTime;
        if (str17 == null) {
            i29 = 0;
        } else {
            i29 = str17.hashCode();
        }
        int i54 = (i53 + i29) * 31;
        Integer num3 = this.sort;
        if (num3 == null) {
            i30 = 0;
        } else {
            i30 = num3.hashCode();
        }
        int i55 = (i54 + i30) * 31;
        String str18 = this.adShowLevel;
        if (str18 == null) {
            i31 = 0;
        } else {
            i31 = str18.hashCode();
        }
        int i56 = (i55 + i31) * 31;
        String str19 = this.filterClientVersion;
        if (str19 == null) {
            i32 = 0;
        } else {
            i32 = str19.hashCode();
        }
        int i57 = (i56 + i32) * 31;
        String str20 = this.adPlanCreateTime;
        if (str20 == null) {
            i33 = 0;
        } else {
            i33 = str20.hashCode();
        }
        int i58 = (i57 + i33) * 31;
        String str21 = this.appStarDesc;
        if (str21 == null) {
            i34 = 0;
        } else {
            i34 = str21.hashCode();
        }
        int i59 = (i58 + i34) * 31;
        String str22 = this.appSizeDesc;
        if (str22 != null) {
            i35 = str22.hashCode();
        }
        return i59 + i35;
    }

    public final void setAdMaterialList(String str) {
        this.adMaterialList = str;
    }

    public final void setAdPlanCreateTime(String str) {
        this.adPlanCreateTime = str;
    }

    public final void setAdPlanUpdateTime(String str) {
        this.adPlanUpdateTime = str;
    }

    public final void setAdShowLevel(String str) {
        this.adShowLevel = str;
    }

    public final void setAdvertiserAvatar(String str) {
        this.advertiserAvatar = str;
    }

    public final void setAdvertiserAvatarPath(String str) {
        this.advertiserAvatarPath = str;
    }

    public final void setAdvertiserName(String str) {
        this.advertiserName = str;
    }

    public final void setAppSizeDesc(String str) {
        this.appSizeDesc = str;
    }

    public final void setAppStarDesc(String str) {
        this.appStarDesc = str;
    }

    public final void setBrand(String str) {
        this.brand = str;
    }

    public final void setCountry(String str) {
        this.country = str;
    }

    public final void setDenyBrand(String str) {
        this.denyBrand = str;
    }

    public final void setDenyModel(String str) {
        this.denyModel = str;
    }

    public final void setDisplayTimes(Integer num) {
        this.displayTimes = num;
    }

    public final void setEndTime(String str) {
        this.endTime = str;
    }

    public final void setExtraConfig(String str) {
        this.extraConfig = str;
    }

    public final void setFilterClientVersion(String str) {
        this.filterClientVersion = str;
    }

    public final void setId(String str) {
        Intrinsics.h(str, "<set-?>");
        this.f1641id = str;
    }

    public final void setModel(String str) {
        this.model = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setScenes(String str) {
        this.scenes = str;
    }

    public final void setShowDate(String str) {
        this.showDate = str;
    }

    public final void setShowedTimes(Integer num) {
        this.showedTimes = num;
    }

    public final void setSort(Integer num) {
        this.sort = num;
    }

    public final void setStartTime(String str) {
        this.startTime = str;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public String toString() {
        String str = this.f1641id;
        String str2 = this.version;
        String str3 = this.name;
        String str4 = this.startTime;
        String str5 = this.endTime;
        String str6 = this.extraConfig;
        Integer num = this.displayTimes;
        Integer num2 = this.showedTimes;
        String str7 = this.showDate;
        String str8 = this.advertiserName;
        String str9 = this.advertiserAvatar;
        String str10 = this.advertiserAvatarPath;
        String str11 = this.brand;
        String str12 = this.denyBrand;
        String str13 = this.model;
        String str14 = this.denyModel;
        String str15 = this.country;
        String str16 = this.scenes;
        String str17 = this.adMaterialList;
        String str18 = this.adPlanUpdateTime;
        Integer num3 = this.sort;
        String str19 = this.adShowLevel;
        String str20 = this.filterClientVersion;
        String str21 = this.adPlanCreateTime;
        String str22 = this.appStarDesc;
        String str23 = this.appSizeDesc;
        return "NonAdPlans(id=" + str + ", version=" + str2 + ", name=" + str3 + ", startTime=" + str4 + ", endTime=" + str5 + ", extraConfig=" + str6 + ", displayTimes=" + num + ", showedTimes=" + num2 + ", showDate=" + str7 + ", advertiserName=" + str8 + ", advertiserAvatar=" + str9 + ", advertiserAvatarPath=" + str10 + ", brand=" + str11 + ", denyBrand=" + str12 + ", model=" + str13 + ", denyModel=" + str14 + ", country=" + str15 + ", scenes=" + str16 + ", adMaterialList=" + str17 + ", adPlanUpdateTime=" + str18 + ", sort=" + num3 + ", adShowLevel=" + str19 + ", filterClientVersion=" + str20 + ", adPlanCreateTime=" + str21 + ", appStarDesc=" + str22 + ", appSizeDesc=" + str23 + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ NonAdPlans(java.lang.String r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.Integer r34, java.lang.Integer r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, java.lang.String r42, java.lang.String r43, java.lang.String r44, java.lang.String r45, java.lang.String r46, java.lang.String r47, java.lang.Integer r48, java.lang.String r49, java.lang.String r50, java.lang.String r51, java.lang.String r52, java.lang.String r53, int r54, kotlin.jvm.internal.DefaultConstructorMarker r55) {
        /*
            r27 = this;
            r0 = r54
            r1 = r0 & 2
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000b
        L_0x0009:
            r1 = r29
        L_0x000b:
            r3 = r0 & 4
            if (r3 == 0) goto L_0x0011
            r3 = r2
            goto L_0x0013
        L_0x0011:
            r3 = r30
        L_0x0013:
            r4 = r0 & 8
            if (r4 == 0) goto L_0x0019
            r4 = r2
            goto L_0x001b
        L_0x0019:
            r4 = r31
        L_0x001b:
            r5 = r0 & 16
            if (r5 == 0) goto L_0x0021
            r5 = r2
            goto L_0x0023
        L_0x0021:
            r5 = r32
        L_0x0023:
            r6 = r0 & 32
            if (r6 == 0) goto L_0x0029
            r6 = r2
            goto L_0x002b
        L_0x0029:
            r6 = r33
        L_0x002b:
            r7 = r0 & 64
            if (r7 == 0) goto L_0x0031
            r7 = r2
            goto L_0x0033
        L_0x0031:
            r7 = r34
        L_0x0033:
            r8 = r0 & 128(0x80, float:1.8E-43)
            if (r8 == 0) goto L_0x0039
            r8 = r2
            goto L_0x003b
        L_0x0039:
            r8 = r35
        L_0x003b:
            r9 = r0 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L_0x0041
            r9 = r2
            goto L_0x0043
        L_0x0041:
            r9 = r36
        L_0x0043:
            r10 = r0 & 512(0x200, float:7.17E-43)
            if (r10 == 0) goto L_0x0049
            r10 = r2
            goto L_0x004b
        L_0x0049:
            r10 = r37
        L_0x004b:
            r11 = r0 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L_0x0051
            r11 = r2
            goto L_0x0053
        L_0x0051:
            r11 = r38
        L_0x0053:
            r12 = r0 & 2048(0x800, float:2.87E-42)
            if (r12 == 0) goto L_0x0059
            r12 = r2
            goto L_0x005b
        L_0x0059:
            r12 = r39
        L_0x005b:
            r13 = r0 & 4096(0x1000, float:5.74E-42)
            if (r13 == 0) goto L_0x0061
            r13 = r2
            goto L_0x0063
        L_0x0061:
            r13 = r40
        L_0x0063:
            r14 = r0 & 8192(0x2000, float:1.148E-41)
            if (r14 == 0) goto L_0x0069
            r14 = r2
            goto L_0x006b
        L_0x0069:
            r14 = r41
        L_0x006b:
            r15 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r15 == 0) goto L_0x0071
            r15 = r2
            goto L_0x0073
        L_0x0071:
            r15 = r42
        L_0x0073:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L_0x007d
            r16 = r2
            goto L_0x007f
        L_0x007d:
            r16 = r43
        L_0x007f:
            r17 = 65536(0x10000, float:9.1835E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L_0x0088
            r17 = r2
            goto L_0x008a
        L_0x0088:
            r17 = r44
        L_0x008a:
            r18 = 131072(0x20000, float:1.83671E-40)
            r18 = r0 & r18
            if (r18 == 0) goto L_0x0093
            r18 = r2
            goto L_0x0095
        L_0x0093:
            r18 = r45
        L_0x0095:
            r19 = 262144(0x40000, float:3.67342E-40)
            r19 = r0 & r19
            if (r19 == 0) goto L_0x009e
            r19 = r2
            goto L_0x00a0
        L_0x009e:
            r19 = r46
        L_0x00a0:
            r20 = 524288(0x80000, float:7.34684E-40)
            r20 = r0 & r20
            if (r20 == 0) goto L_0x00a9
            r20 = r2
            goto L_0x00ab
        L_0x00a9:
            r20 = r47
        L_0x00ab:
            r21 = 1048576(0x100000, float:1.469368E-39)
            r21 = r0 & r21
            if (r21 == 0) goto L_0x00b9
            r21 = 2147483647(0x7fffffff, float:NaN)
            java.lang.Integer r21 = java.lang.Integer.valueOf(r21)
            goto L_0x00bb
        L_0x00b9:
            r21 = r48
        L_0x00bb:
            r22 = 2097152(0x200000, float:2.938736E-39)
            r22 = r0 & r22
            if (r22 == 0) goto L_0x00c4
            r22 = r2
            goto L_0x00c6
        L_0x00c4:
            r22 = r49
        L_0x00c6:
            r23 = 4194304(0x400000, float:5.877472E-39)
            r23 = r0 & r23
            if (r23 == 0) goto L_0x00cf
            r23 = r2
            goto L_0x00d1
        L_0x00cf:
            r23 = r50
        L_0x00d1:
            r24 = 8388608(0x800000, float:1.1754944E-38)
            r24 = r0 & r24
            if (r24 == 0) goto L_0x00da
            r24 = r2
            goto L_0x00dc
        L_0x00da:
            r24 = r51
        L_0x00dc:
            r25 = 16777216(0x1000000, float:2.3509887E-38)
            r25 = r0 & r25
            if (r25 == 0) goto L_0x00e5
            r25 = r2
            goto L_0x00e7
        L_0x00e5:
            r25 = r52
        L_0x00e7:
            r26 = 33554432(0x2000000, float:9.403955E-38)
            r0 = r0 & r26
            if (r0 == 0) goto L_0x00ee
            goto L_0x00f0
        L_0x00ee:
            r2 = r53
        L_0x00f0:
            r29 = r27
            r30 = r28
            r31 = r1
            r32 = r3
            r33 = r4
            r34 = r5
            r35 = r6
            r36 = r7
            r37 = r8
            r38 = r9
            r39 = r10
            r40 = r11
            r41 = r12
            r42 = r13
            r43 = r14
            r44 = r15
            r45 = r16
            r46 = r17
            r47 = r18
            r48 = r19
            r49 = r20
            r50 = r21
            r51 = r22
            r52 = r23
            r53 = r24
            r54 = r25
            r55 = r2
            r29.<init>(r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.non.NonAdPlans.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
