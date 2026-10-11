/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.home.bean.Badge;
import com.transsion.home.bean.BottomTabItem$a;
import com.transsion.home.bean.GradeBean;
import com.transsion.home.bean.HomeTabItem;
import com.transsion.home.bean.Icon;
import com.transsion.home.bean.Text;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class BottomTabItem
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private Badge badge;
    private String btTabCode;
    private String btTabType;
    private String defaultSubTabCode;
    private String displayType;
    private GradeBean gradeFilter;
    private Icon icon;
    private String name;
    private Integer operateTabId;
    private boolean statusWhite;
    private List subTabs;
    private Text text;
    private String url;

    static {
        BottomTabItem$a bottomTabItem$a = new BottomTabItem$a();
        CREATOR = bottomTabItem$a;
        $stable = 8;
    }

    public BottomTabItem(String string2, String string3, String string4, List list2, boolean bl, Icon icon, Text text, Integer n8, String string5, Badge badge, String string6, GradeBean gradeBean, String string7) {
        this.btTabType = string2;
        this.name = string3;
        this.btTabCode = string4;
        this.subTabs = list2;
        this.statusWhite = bl;
        this.icon = icon;
        this.text = text;
        this.operateTabId = n8;
        this.url = string5;
        this.badge = badge;
        this.displayType = string6;
        this.gradeFilter = gradeBean;
        this.defaultSubTabCode = string7;
    }

    public /* synthetic */ BottomTabItem(String string2, String string3, String string4, List list2, boolean bl, Icon icon, Text text, Integer n8, String string5, Badge badge, String string6, GradeBean gradeBean, String string7, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        boolean bl2;
        String string8;
        int n10 = n9;
        int n11 = n9 & 0x10;
        if (n11 != 0) {
            n11 = 0;
            string8 = null;
            bl2 = false;
        } else {
            bl2 = bl;
        }
        n11 = n10 & 0x40;
        Text text2 = n11 != 0 ? null : text;
        n11 = n10 & 0x200;
        Badge badge2 = n11 != 0 ? null : badge;
        n11 = n10 & 0x400;
        String string9 = n11 != 0 ? (string8 = "REDIRECT") : string6;
        n11 = n10 & 0x800;
        GradeBean gradeBean2 = n11 != 0 ? null : gradeBean;
        String string10 = (n10 &= 0x1000) != 0 ? null : string7;
        this(string2, string3, string4, list2, bl2, icon, text2, n8, string5, badge2, string9, gradeBean2, string10);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ BottomTabItem copy$default(BottomTabItem bottomTabItem, String string2, String string3, String string4, List list2, boolean bl, Icon icon, Text text, Integer n8, String string5, Badge badge, String string6, GradeBean gradeBean, String string7, int n9, Object object) {
        void var26_29;
        BottomTabItem bottomTabItem2 = bottomTabItem;
        int n10 = n9;
        int n11 = n9 & 1;
        String string8 = n11 != 0 ? bottomTabItem.btTabType : string2;
        int n12 = n10 & 2;
        String string9 = n12 != 0 ? bottomTabItem2.name : string3;
        int n13 = n10 & 4;
        String string10 = n13 != 0 ? bottomTabItem2.btTabCode : string4;
        int n14 = n10 & 8;
        List list3 = n14 != 0 ? bottomTabItem2.subTabs : list2;
        int bl2 = n10 & 0x10;
        if (bl2 != 0) {
            boolean bl3 = bottomTabItem2.statusWhite;
        } else {
            boolean bl4 = bl;
        }
        int n15 = n10 & 0x20;
        Icon icon2 = n15 != 0 ? bottomTabItem2.icon : icon;
        int n16 = n10 & 0x40;
        Text text2 = n16 != 0 ? bottomTabItem2.text : text;
        int n17 = n10 & 0x80;
        Integer n18 = n17 != 0 ? bottomTabItem2.operateTabId : n8;
        int n19 = n10 & 0x100;
        String string11 = n19 != 0 ? bottomTabItem2.url : string5;
        int n20 = n10 & 0x200;
        Badge badge2 = n20 != 0 ? bottomTabItem2.badge : badge;
        int n21 = n10 & 0x400;
        String string12 = n21 != 0 ? bottomTabItem2.displayType : string6;
        int n22 = n10 & 0x800;
        GradeBean gradeBean2 = n22 != 0 ? bottomTabItem2.gradeFilter : gradeBean;
        String string13 = (n10 &= 0x1000) != 0 ? bottomTabItem2.defaultSubTabCode : string7;
        string2 = string8;
        string3 = string9;
        string4 = string10;
        list2 = list3;
        bl = var26_29;
        icon = icon2;
        text = text2;
        n8 = n18;
        string5 = string11;
        badge = badge2;
        string6 = string12;
        gradeBean = gradeBean2;
        string7 = string13;
        return bottomTabItem.copy(string8, string9, string10, list3, (boolean)var26_29, icon2, text2, n18, string11, badge2, string12, gradeBean2, string13);
    }

    public final String component1() {
        return this.btTabType;
    }

    public final Badge component10() {
        return this.badge;
    }

    public final String component11() {
        return this.displayType;
    }

    public final GradeBean component12() {
        return this.gradeFilter;
    }

    public final String component13() {
        return this.defaultSubTabCode;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.btTabCode;
    }

    public final List component4() {
        return this.subTabs;
    }

    public final boolean component5() {
        return this.statusWhite;
    }

    public final Icon component6() {
        return this.icon;
    }

    public final Text component7() {
        return this.text;
    }

    public final Integer component8() {
        return this.operateTabId;
    }

    public final String component9() {
        return this.url;
    }

    public final BottomTabItem copy(String string2, String string3, String string4, List list2, boolean bl, Icon icon, Text text, Integer n8, String string5, Badge badge, String string6, GradeBean gradeBean, String string7) {
        BottomTabItem bottomTabItem = new BottomTabItem(string2, string3, string4, list2, bl, icon, text, n8, string5, badge, string6, gradeBean, string7);
        return bottomTabItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof BottomTabItem;
        if (!bl2) {
            return false;
        }
        object = (BottomTabItem)object;
        Object object2 = this.btTabType;
        Object object3 = ((BottomTabItem)object).btTabType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.name;
        object3 = ((BottomTabItem)object).name;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.btTabCode;
        object3 = ((BottomTabItem)object).btTabCode;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subTabs;
        object3 = ((BottomTabItem)object).subTabs;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        bl2 = this.statusWhite;
        boolean bl3 = ((BottomTabItem)object).statusWhite;
        if (bl2 != bl3) {
            return false;
        }
        object2 = this.icon;
        object3 = ((BottomTabItem)object).icon;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.text;
        object3 = ((BottomTabItem)object).text;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.operateTabId;
        object3 = ((BottomTabItem)object).operateTabId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.url;
        object3 = ((BottomTabItem)object).url;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.badge;
        object3 = ((BottomTabItem)object).badge;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.displayType;
        object3 = ((BottomTabItem)object).displayType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.gradeFilter;
        object3 = ((BottomTabItem)object).gradeFilter;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.defaultSubTabCode;
        object = ((BottomTabItem)object).defaultSubTabCode;
        boolean bl4 = Intrinsics.c(object2, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final Badge getBadge() {
        return this.badge;
    }

    public final String getBtTabCode() {
        return this.btTabCode;
    }

    public final String getBtTabType() {
        return this.btTabType;
    }

    public final String getDefaultIcon() {
        boolean bl = this.isLargeUiType();
        String string2 = null;
        if (bl) {
            Icon icon = this.icon;
            if (icon != null) {
                string2 = icon.getDefaultBigIcon();
            }
        } else {
            Icon icon = this.icon;
            if (icon != null) {
                string2 = icon.getDefaultIcon();
            }
        }
        return string2;
    }

    public final String getDefaultSubTabCode() {
        return this.defaultSubTabCode;
    }

    public final String getDisplayType() {
        return this.displayType;
    }

    public final GradeBean getGradeFilter() {
        return this.gradeFilter;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getOperateTabId() {
        return this.operateTabId;
    }

    public final String getSelectIcon() {
        boolean bl = this.isLargeUiType();
        String string2 = null;
        if (bl) {
            Icon icon = this.icon;
            if (icon != null) {
                string2 = icon.getSelectBigIcon();
            }
        } else {
            Icon icon = this.icon;
            if (icon != null) {
                string2 = icon.getSelectIcon();
            }
        }
        return string2;
    }

    public final boolean getStatusWhite() {
        return this.statusWhite;
    }

    public final List getSubTabs() {
        return this.subTabs;
    }

    public final Text getText() {
        return this.text;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.btTabType;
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
        object = this.btTabCode;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.subTabs;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.statusWhite);
        n9 = (n9 + n8) * 31;
        object = this.icon;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((Icon)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.text;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((Text)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.operateTabId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.url;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.badge;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((Badge)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.displayType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.gradeFilter;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((GradeBean)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.defaultSubTabCode;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final boolean isLargeUiType() {
        int n8;
        Object object = this.icon;
        if (object != null) {
            object = ((Icon)object).getDefaultBigIcon();
        } else {
            n8 = 0;
            object = null;
        }
        int n9 = 1;
        if (object != null && (n8 = object.length()) != 0) {
            n8 = 0;
            object = null;
        } else {
            n8 = n9;
        }
        return (n8 ^ n9) != 0;
    }

    public final boolean isOpenLandPage() {
        String string2 = this.displayType;
        String string3 = "NEW_PAGE";
        int n8 = Intrinsics.c(string2, string3);
        if (n8 != 0 && (string2 = this.url) != null && (n8 = string2.length()) != 0) {
            n8 = 1;
        } else {
            n8 = 0;
            string2 = null;
        }
        return n8 != 0;
    }

    public final void setBadge(Badge badge) {
        this.badge = badge;
    }

    public final void setBtTabCode(String string2) {
        this.btTabCode = string2;
    }

    public final void setBtTabType(String string2) {
        this.btTabType = string2;
    }

    public final void setDefaultSubTabCode(String string2) {
        this.defaultSubTabCode = string2;
    }

    public final void setDisplayType(String string2) {
        this.displayType = string2;
    }

    public final void setGradeFilter(GradeBean gradeBean) {
        this.gradeFilter = gradeBean;
    }

    public final void setIcon(Icon icon) {
        this.icon = icon;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setOperateTabId(Integer n8) {
        this.operateTabId = n8;
    }

    public final void setStatusWhite(boolean bl) {
        this.statusWhite = bl;
    }

    public final void setSubTabs(List list2) {
        this.subTabs = list2;
    }

    public final void setText(Text text) {
        this.text = text;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }

    public String toString() {
        String string2 = this.btTabType;
        String string3 = this.name;
        String string4 = this.btTabCode;
        List list2 = this.subTabs;
        boolean bl = this.statusWhite;
        Icon icon = this.icon;
        Text text = this.text;
        Integer n8 = this.operateTabId;
        String string5 = this.url;
        Badge badge = this.badge;
        String string6 = this.displayType;
        GradeBean gradeBean = this.gradeFilter;
        String string7 = this.defaultSubTabCode;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BottomTabItem(btTabType=");
        stringBuilder.append(string2);
        stringBuilder.append(", name=");
        stringBuilder.append(string3);
        stringBuilder.append(", btTabCode=");
        stringBuilder.append(string4);
        stringBuilder.append(", subTabs=");
        stringBuilder.append(list2);
        stringBuilder.append(", statusWhite=");
        stringBuilder.append(bl);
        stringBuilder.append(", icon=");
        stringBuilder.append(icon);
        stringBuilder.append(", text=");
        stringBuilder.append(text);
        stringBuilder.append(", operateTabId=");
        stringBuilder.append(n8);
        stringBuilder.append(", url=");
        stringBuilder.append(string5);
        stringBuilder.append(", badge=");
        stringBuilder.append(badge);
        stringBuilder.append(", displayType=");
        stringBuilder.append(string6);
        stringBuilder.append(", gradeFilter=");
        stringBuilder.append(gradeBean);
        stringBuilder.append(", defaultSubTabCode=");
        stringBuilder.append(string7);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.btTabType;
        parcel.writeString((String)object);
        object = this.name;
        parcel.writeString((String)object);
        object = this.btTabCode;
        parcel.writeString((String)object);
        object = this.subTabs;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = object.size();
            parcel.writeInt(n10);
            object = object.iterator();
            while ((n10 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                HomeTabItem homeTabItem = (HomeTabItem)object.next();
                if (homeTabItem == null) {
                    parcel.writeInt(0);
                    continue;
                }
                parcel.writeInt(n9);
                homeTabItem.writeToParcel(parcel, n8);
            }
        }
        int n11 = this.statusWhite;
        parcel.writeInt(n11);
        object = this.icon;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((Icon)object).writeToParcel(parcel, n8);
        }
        object = this.text;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((Text)object).writeToParcel(parcel, n8);
        }
        object = this.operateTabId;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = (Integer)object;
            parcel.writeInt(n10);
        }
        object = this.url;
        parcel.writeString((String)object);
        object = this.badge;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((Badge)object).writeToParcel(parcel, n8);
        }
        object = this.displayType;
        parcel.writeString((String)object);
        object = this.gradeFilter;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((GradeBean)object).writeToParcel(parcel, n8);
        }
        String string2 = this.defaultSubTabCode;
        parcel.writeString(string2);
    }
}

