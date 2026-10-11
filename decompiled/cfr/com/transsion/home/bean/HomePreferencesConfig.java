/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import com.transsion.home.bean.HomePreferencesIntervalTime;
import com.transsion.home.bean.HomePreferencesShowStyle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class HomePreferencesConfig {
    public static final int $stable = 8;
    private final HomePreferencesIntervalTime intervalTime;
    private final String labelId;
    private final int maxSelectNum;
    private final List options;
    private final Integer pos;
    private final String refreshType;
    private final String selectType;
    private final String showStyle;
    private final String subTitle;
    private final String tabCode;
    private final Integer tabId;
    private final String title;

    public HomePreferencesConfig(Integer n8, String string2, String string3, String string4, Integer n9, String string5, String string6, String string7, String string8, int n10, HomePreferencesIntervalTime homePreferencesIntervalTime, List list2) {
        Intrinsics.h(string2, "labelId");
        Intrinsics.h(string3, "title");
        Intrinsics.h(string5, "tabCode");
        Intrinsics.h(string6, "showStyle");
        Intrinsics.h(string7, "refreshType");
        Intrinsics.h(string8, "selectType");
        Intrinsics.h(homePreferencesIntervalTime, "intervalTime");
        Intrinsics.h(list2, "options");
        this.tabId = n8;
        this.labelId = string2;
        this.title = string3;
        this.subTitle = string4;
        this.pos = n9;
        this.tabCode = string5;
        this.showStyle = string6;
        this.refreshType = string7;
        this.selectType = string8;
        this.maxSelectNum = n10;
        this.intervalTime = homePreferencesIntervalTime;
        this.options = list2;
    }

    public static /* synthetic */ HomePreferencesConfig copy$default(HomePreferencesConfig homePreferencesConfig, Integer n8, String string2, String string3, String string4, Integer n9, String string5, String string6, String string7, String string8, int n10, HomePreferencesIntervalTime homePreferencesIntervalTime, List list2, int n11, Object object) {
        HomePreferencesConfig homePreferencesConfig2 = homePreferencesConfig;
        int n12 = n11;
        int n13 = n11 & 1;
        Integer n14 = n13 != 0 ? homePreferencesConfig.tabId : n8;
        int n15 = n12 & 2;
        String string9 = n15 != 0 ? homePreferencesConfig2.labelId : string2;
        int n16 = n12 & 4;
        String string10 = n16 != 0 ? homePreferencesConfig2.title : string3;
        int n17 = n12 & 8;
        String string11 = n17 != 0 ? homePreferencesConfig2.subTitle : string4;
        int n18 = n12 & 0x10;
        Integer n19 = n18 != 0 ? homePreferencesConfig2.pos : n9;
        int n20 = n12 & 0x20;
        String string12 = n20 != 0 ? homePreferencesConfig2.tabCode : string5;
        int n21 = n12 & 0x40;
        String string13 = n21 != 0 ? homePreferencesConfig2.showStyle : string6;
        int n22 = n12 & 0x80;
        String string14 = n22 != 0 ? homePreferencesConfig2.refreshType : string7;
        int n23 = n12 & 0x100;
        String string15 = n23 != 0 ? homePreferencesConfig2.selectType : string8;
        int n24 = n12 & 0x200;
        n24 = n24 != 0 ? homePreferencesConfig2.maxSelectNum : n10;
        int n25 = n12 & 0x400;
        HomePreferencesIntervalTime homePreferencesIntervalTime2 = n25 != 0 ? homePreferencesConfig2.intervalTime : homePreferencesIntervalTime;
        List list3 = (n12 &= 0x800) != 0 ? homePreferencesConfig2.options : list2;
        n8 = n14;
        string2 = string9;
        string3 = string10;
        string4 = string11;
        n9 = n19;
        string5 = string12;
        string6 = string13;
        string7 = string14;
        string8 = string15;
        n10 = n24;
        homePreferencesIntervalTime = homePreferencesIntervalTime2;
        list2 = list3;
        return homePreferencesConfig.copy(n14, string9, string10, string11, n19, string12, string13, string14, string15, n24, homePreferencesIntervalTime2, list3);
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

    public final List component12() {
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

    public final HomePreferencesConfig copy(Integer n8, String string2, String string3, String string4, Integer n9, String string5, String string6, String string7, String string8, int n10, HomePreferencesIntervalTime homePreferencesIntervalTime, List list2) {
        Intrinsics.h(string2, "labelId");
        Intrinsics.h(string3, "title");
        Intrinsics.h(string5, "tabCode");
        Intrinsics.h(string6, "showStyle");
        Intrinsics.h(string7, "refreshType");
        Intrinsics.h(string8, "selectType");
        Intrinsics.h(homePreferencesIntervalTime, "intervalTime");
        Intrinsics.h(list2, "options");
        HomePreferencesConfig homePreferencesConfig = new HomePreferencesConfig(n8, string2, string3, string4, n9, string5, string6, string7, string8, n10, homePreferencesIntervalTime, list2);
        return homePreferencesConfig;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof HomePreferencesConfig;
        if (n8 == 0) {
            return false;
        }
        object = (HomePreferencesConfig)object;
        Object object2 = this.tabId;
        Object object3 = ((HomePreferencesConfig)object).tabId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.labelId;
        object3 = ((HomePreferencesConfig)object).labelId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.title;
        object3 = ((HomePreferencesConfig)object).title;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.subTitle;
        object3 = ((HomePreferencesConfig)object).subTitle;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.pos;
        object3 = ((HomePreferencesConfig)object).pos;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.tabCode;
        object3 = ((HomePreferencesConfig)object).tabCode;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.showStyle;
        object3 = ((HomePreferencesConfig)object).showStyle;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.refreshType;
        object3 = ((HomePreferencesConfig)object).refreshType;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.selectType;
        object3 = ((HomePreferencesConfig)object).selectType;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.maxSelectNum;
        int n9 = ((HomePreferencesConfig)object).maxSelectNum;
        if (n8 != n9) {
            return false;
        }
        object2 = this.intervalTime;
        object3 = ((HomePreferencesConfig)object).intervalTime;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.options;
        object = ((HomePreferencesConfig)object).options;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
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

    public final List getOptions() {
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
        int n8;
        Integer n9 = this.tabId;
        int n10 = 0;
        if (n9 == null) {
            n8 = 0;
            n9 = null;
        } else {
            n8 = ((Object)n9).hashCode();
        }
        n8 *= 31;
        int n11 = this.labelId.hashCode();
        n8 = (n8 + n11) * 31;
        n11 = this.title.hashCode();
        n8 = (n8 + n11) * 31;
        Object object = this.subTitle;
        if (object == null) {
            n11 = 0;
            object = null;
        } else {
            n11 = ((String)object).hashCode();
        }
        n8 = (n8 + n11) * 31;
        object = this.pos;
        if (object != null) {
            n10 = object.hashCode();
        }
        n8 = (n8 + n10) * 31;
        n10 = this.tabCode.hashCode();
        n8 = (n8 + n10) * 31;
        n10 = this.showStyle.hashCode();
        n8 = (n8 + n10) * 31;
        n10 = this.refreshType.hashCode();
        n8 = (n8 + n10) * 31;
        n10 = this.selectType.hashCode();
        n8 = (n8 + n10) * 31;
        n10 = this.maxSelectNum;
        n8 = (n8 + n10) * 31;
        n10 = this.intervalTime.hashCode();
        n8 = (n8 + n10) * 31;
        n10 = ((Object)this.options).hashCode();
        return n8 + n10;
    }

    public final boolean isPopStyle() {
        String string2 = this.showStyle;
        String string3 = HomePreferencesShowStyle.POPUP.getValue();
        boolean bl = Intrinsics.c(string2, string3);
        if (!bl && !(bl = Intrinsics.c(string2 = this.showStyle, string3 = HomePreferencesShowStyle.ENTER_POP.getValue()))) {
            bl = false;
            string2 = null;
        } else {
            bl = true;
        }
        return bl;
    }

    public String toString() {
        Integer n8 = this.tabId;
        String string2 = this.labelId;
        String string3 = this.title;
        String string4 = this.subTitle;
        Integer n9 = this.pos;
        String string5 = this.tabCode;
        String string6 = this.showStyle;
        String string7 = this.refreshType;
        String string8 = this.selectType;
        int n10 = this.maxSelectNum;
        HomePreferencesIntervalTime homePreferencesIntervalTime = this.intervalTime;
        List list2 = this.options;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HomePreferencesConfig(tabId=");
        stringBuilder.append(n8);
        stringBuilder.append(", labelId=");
        stringBuilder.append(string2);
        stringBuilder.append(", title=");
        stringBuilder.append(string3);
        stringBuilder.append(", subTitle=");
        stringBuilder.append(string4);
        stringBuilder.append(", pos=");
        stringBuilder.append(n9);
        stringBuilder.append(", tabCode=");
        stringBuilder.append(string5);
        stringBuilder.append(", showStyle=");
        stringBuilder.append(string6);
        stringBuilder.append(", refreshType=");
        stringBuilder.append(string7);
        stringBuilder.append(", selectType=");
        stringBuilder.append(string8);
        stringBuilder.append(", maxSelectNum=");
        stringBuilder.append(n10);
        stringBuilder.append(", intervalTime=");
        stringBuilder.append(homePreferencesIntervalTime);
        stringBuilder.append(", options=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

