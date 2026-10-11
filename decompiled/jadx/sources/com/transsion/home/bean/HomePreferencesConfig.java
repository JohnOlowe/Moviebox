package com.transsion.home.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0014\b\b\u0018\u00002\u00020\u0001Bs\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u000fHÆ\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003J\u0001\u00106\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0001¢\u0006\u0002\u00107J\u0013\u00108\u001a\u00020(2\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u0003HÖ\u0001J\t\u0010;\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001c\u0010\u0016R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0016\u0010\f\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\u000e\u001a\u00020\u000f8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\b'\u0010)¨\u0006<"}, d2 = {"Lcom/transsion/home/bean/HomePreferencesConfig;", "", "tabId", "", "labelId", "", "title", "subTitle", "pos", "tabCode", "showStyle", "refreshType", "selectType", "maxSelectNum", "intervalTime", "Lcom/transsion/home/bean/HomePreferencesIntervalTime;", "options", "", "Lcom/transsion/home/bean/HomePreferencesContentItem;", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/transsion/home/bean/HomePreferencesIntervalTime;Ljava/util/List;)V", "getTabId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLabelId", "()Ljava/lang/String;", "getTitle", "getSubTitle", "getPos", "getTabCode", "getShowStyle", "getRefreshType", "getSelectType", "getMaxSelectNum", "()I", "getIntervalTime", "()Lcom/transsion/home/bean/HomePreferencesIntervalTime;", "getOptions", "()Ljava/util/List;", "isPopStyle", "", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/transsion/home/bean/HomePreferencesIntervalTime;Ljava/util/List;)Lcom/transsion/home/bean/HomePreferencesConfig;", "equals", "other", "hashCode", "toString", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class HomePreferencesConfig {
    public static final int $stable = 8;
    @SerializedName("intervalTime")
    private final HomePreferencesIntervalTime intervalTime;
    @SerializedName("labelId")
    private final String labelId;
    @SerializedName("multiChoiceNum")
    private final int maxSelectNum;
    @SerializedName("options")
    private final List<HomePreferencesContentItem> options;
    @SerializedName("pos")
    private final Integer pos;
    @SerializedName("refreshType")
    private final String refreshType;
    @SerializedName("selectType")
    private final String selectType;
    @SerializedName("showStyle")
    private final String showStyle;
    @SerializedName("subTitle")
    private final String subTitle;
    @SerializedName("tabCode")
    private final String tabCode;
    @SerializedName("tabId")
    private final Integer tabId;
    @SerializedName("title")
    private final String title;

    public HomePreferencesConfig(Integer num, String str, String str2, String str3, Integer num2, String str4, String str5, String str6, String str7, int i11, HomePreferencesIntervalTime homePreferencesIntervalTime, List<HomePreferencesContentItem> list) {
        Intrinsics.h(str, "labelId");
        Intrinsics.h(str2, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.h(str4, "tabCode");
        Intrinsics.h(str5, "showStyle");
        Intrinsics.h(str6, "refreshType");
        Intrinsics.h(str7, "selectType");
        Intrinsics.h(homePreferencesIntervalTime, "intervalTime");
        Intrinsics.h(list, "options");
        this.tabId = num;
        this.labelId = str;
        this.title = str2;
        this.subTitle = str3;
        this.pos = num2;
        this.tabCode = str4;
        this.showStyle = str5;
        this.refreshType = str6;
        this.selectType = str7;
        this.maxSelectNum = i11;
        this.intervalTime = homePreferencesIntervalTime;
        this.options = list;
    }

    public static /* synthetic */ HomePreferencesConfig copy$default(HomePreferencesConfig homePreferencesConfig, Integer num, String str, String str2, String str3, Integer num2, String str4, String str5, String str6, String str7, int i11, HomePreferencesIntervalTime homePreferencesIntervalTime, List list, int i12, Object obj) {
        Integer num3;
        String str8;
        String str9;
        String str10;
        Integer num4;
        String str11;
        String str12;
        String str13;
        String str14;
        int i13;
        HomePreferencesIntervalTime homePreferencesIntervalTime2;
        List list2;
        HomePreferencesConfig homePreferencesConfig2 = homePreferencesConfig;
        int i14 = i12;
        if ((i14 & 1) != 0) {
            num3 = homePreferencesConfig2.tabId;
        } else {
            num3 = num;
        }
        if ((i14 & 2) != 0) {
            str8 = homePreferencesConfig2.labelId;
        } else {
            str8 = str;
        }
        if ((i14 & 4) != 0) {
            str9 = homePreferencesConfig2.title;
        } else {
            str9 = str2;
        }
        if ((i14 & 8) != 0) {
            str10 = homePreferencesConfig2.subTitle;
        } else {
            str10 = str3;
        }
        if ((i14 & 16) != 0) {
            num4 = homePreferencesConfig2.pos;
        } else {
            num4 = num2;
        }
        if ((i14 & 32) != 0) {
            str11 = homePreferencesConfig2.tabCode;
        } else {
            str11 = str4;
        }
        if ((i14 & 64) != 0) {
            str12 = homePreferencesConfig2.showStyle;
        } else {
            str12 = str5;
        }
        if ((i14 & 128) != 0) {
            str13 = homePreferencesConfig2.refreshType;
        } else {
            str13 = str6;
        }
        if ((i14 & 256) != 0) {
            str14 = homePreferencesConfig2.selectType;
        } else {
            str14 = str7;
        }
        if ((i14 & 512) != 0) {
            i13 = homePreferencesConfig2.maxSelectNum;
        } else {
            i13 = i11;
        }
        if ((i14 & 1024) != 0) {
            homePreferencesIntervalTime2 = homePreferencesConfig2.intervalTime;
        } else {
            homePreferencesIntervalTime2 = homePreferencesIntervalTime;
        }
        if ((i14 & 2048) != 0) {
            list2 = homePreferencesConfig2.options;
        } else {
            list2 = list;
        }
        return homePreferencesConfig.copy(num3, str8, str9, str10, num4, str11, str12, str13, str14, i13, homePreferencesIntervalTime2, list2);
    }

    public final Integer component1() {
        return this.tabId;
    }

    public final int component10() {
        return this.maxSelectNum;
    }

    public final HomePreferencesIntervalTime component11() {
        return this.intervalTime;
    }

    public final List<HomePreferencesContentItem> component12() {
        return this.options;
    }

    public final String component2() {
        return this.labelId;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.subTitle;
    }

    public final Integer component5() {
        return this.pos;
    }

    public final String component6() {
        return this.tabCode;
    }

    public final String component7() {
        return this.showStyle;
    }

    public final String component8() {
        return this.refreshType;
    }

    public final String component9() {
        return this.selectType;
    }

    public final HomePreferencesConfig copy(Integer num, String str, String str2, String str3, Integer num2, String str4, String str5, String str6, String str7, int i11, HomePreferencesIntervalTime homePreferencesIntervalTime, List<HomePreferencesContentItem> list) {
        String str8 = str;
        Intrinsics.h(str8, "labelId");
        String str9 = str2;
        Intrinsics.h(str9, CampaignEx.JSON_KEY_TITLE);
        String str10 = str4;
        Intrinsics.h(str10, "tabCode");
        String str11 = str5;
        Intrinsics.h(str11, "showStyle");
        String str12 = str6;
        Intrinsics.h(str12, "refreshType");
        String str13 = str7;
        Intrinsics.h(str13, "selectType");
        HomePreferencesIntervalTime homePreferencesIntervalTime2 = homePreferencesIntervalTime;
        Intrinsics.h(homePreferencesIntervalTime2, "intervalTime");
        List<HomePreferencesContentItem> list2 = list;
        Intrinsics.h(list2, "options");
        return new HomePreferencesConfig(num, str8, str9, str3, num2, str10, str11, str12, str13, i11, homePreferencesIntervalTime2, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomePreferencesConfig)) {
            return false;
        }
        HomePreferencesConfig homePreferencesConfig = (HomePreferencesConfig) obj;
        if (Intrinsics.c(this.tabId, homePreferencesConfig.tabId) && Intrinsics.c(this.labelId, homePreferencesConfig.labelId) && Intrinsics.c(this.title, homePreferencesConfig.title) && Intrinsics.c(this.subTitle, homePreferencesConfig.subTitle) && Intrinsics.c(this.pos, homePreferencesConfig.pos) && Intrinsics.c(this.tabCode, homePreferencesConfig.tabCode) && Intrinsics.c(this.showStyle, homePreferencesConfig.showStyle) && Intrinsics.c(this.refreshType, homePreferencesConfig.refreshType) && Intrinsics.c(this.selectType, homePreferencesConfig.selectType) && this.maxSelectNum == homePreferencesConfig.maxSelectNum && Intrinsics.c(this.intervalTime, homePreferencesConfig.intervalTime) && Intrinsics.c(this.options, homePreferencesConfig.options)) {
            return true;
        }
        return false;
    }

    public final HomePreferencesIntervalTime getIntervalTime() {
        return this.intervalTime;
    }

    public final String getLabelId() {
        return this.labelId;
    }

    public final int getMaxSelectNum() {
        return this.maxSelectNum;
    }

    public final List<HomePreferencesContentItem> getOptions() {
        return this.options;
    }

    public final Integer getPos() {
        return this.pos;
    }

    public final String getRefreshType() {
        return this.refreshType;
    }

    public final String getSelectType() {
        return this.selectType;
    }

    public final String getShowStyle() {
        return this.showStyle;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTabCode() {
        return this.tabCode;
    }

    public final Integer getTabId() {
        return this.tabId;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int i11;
        int i12;
        Integer num = this.tabId;
        int i13 = 0;
        if (num == null) {
            i11 = 0;
        } else {
            i11 = num.hashCode();
        }
        int hashCode = ((((i11 * 31) + this.labelId.hashCode()) * 31) + this.title.hashCode()) * 31;
        String str = this.subTitle;
        if (str == null) {
            i12 = 0;
        } else {
            i12 = str.hashCode();
        }
        int i14 = (hashCode + i12) * 31;
        Integer num2 = this.pos;
        if (num2 != null) {
            i13 = num2.hashCode();
        }
        return ((((((((((((((i14 + i13) * 31) + this.tabCode.hashCode()) * 31) + this.showStyle.hashCode()) * 31) + this.refreshType.hashCode()) * 31) + this.selectType.hashCode()) * 31) + this.maxSelectNum) * 31) + this.intervalTime.hashCode()) * 31) + this.options.hashCode();
    }

    public final boolean isPopStyle() {
        if (Intrinsics.c(this.showStyle, HomePreferencesShowStyle.POPUP.getValue()) || Intrinsics.c(this.showStyle, HomePreferencesShowStyle.ENTER_POP.getValue())) {
            return true;
        }
        return false;
    }

    public String toString() {
        Integer num = this.tabId;
        String str = this.labelId;
        String str2 = this.title;
        String str3 = this.subTitle;
        Integer num2 = this.pos;
        String str4 = this.tabCode;
        String str5 = this.showStyle;
        String str6 = this.refreshType;
        String str7 = this.selectType;
        int i11 = this.maxSelectNum;
        HomePreferencesIntervalTime homePreferencesIntervalTime = this.intervalTime;
        List<HomePreferencesContentItem> list = this.options;
        return "HomePreferencesConfig(tabId=" + num + ", labelId=" + str + ", title=" + str2 + ", subTitle=" + str3 + ", pos=" + num2 + ", tabCode=" + str4 + ", showStyle=" + str5 + ", refreshType=" + str6 + ", selectType=" + str7 + ", maxSelectNum=" + i11 + ", intervalTime=" + homePreferencesIntervalTime + ", options=" + list + ")";
    }
}
