/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.home.bean.AppTab$a;
import com.transsion.home.bean.BottomTabItem;
import com.transsion.home.bean.GradeBean;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class AppTab
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private String badgeVer;
    private List bottomTabs;
    private BottomTabItem homeTab;
    private boolean isUgcEnabled;
    private String version;

    static {
        AppTab$a appTab$a = new AppTab$a();
        CREATOR = appTab$a;
        $stable = 8;
    }

    public AppTab(List list2, String string2, String string3, boolean bl, BottomTabItem bottomTabItem) {
        this.bottomTabs = list2;
        this.version = string2;
        this.badgeVer = string3;
        this.isUgcEnabled = bl;
        this.homeTab = bottomTabItem;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ AppTab(List list2, String string2, String string3, boolean bl, BottomTabItem bottomTabItem, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        BottomTabItem bottomTabItem2;
        boolean bl2;
        void var6_8;
        int n9 = var6_8 & 8;
        if (n9 != 0) {
            bl2 = false;
        }
        void var9_11 = bl2;
        int n10 = var6_8 & 0x10;
        if (n10 != 0) {
            bottomTabItem2 = null;
        }
        this(list2, string2, string3, (boolean)var9_11, bottomTabItem2);
    }

    private final BottomTabItem component5() {
        return this.homeTab;
    }

    public static /* synthetic */ AppTab copy$default(AppTab appTab, List list2, String object, String object2, boolean bl, BottomTabItem object3, int n8, Object object4) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = appTab.bottomTabs;
        }
        if ((n9 = n8 & 2) != 0) {
            object = appTab.version;
        }
        object4 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            object2 = appTab.badgeVer;
        }
        String string2 = object2;
        n10 = n8 & 8;
        if (n10 != 0) {
            bl = appTab.isUgcEnabled;
        }
        boolean bl2 = bl;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            object3 = appTab.homeTab;
        }
        BottomTabItem bottomTabItem = object3;
        object = appTab;
        object2 = list2;
        Object object5 = object4;
        object3 = string2;
        n8 = bl2 ? 1 : 0;
        object4 = bottomTabItem;
        return appTab.copy(list2, (String)object5, string2, bl2, bottomTabItem);
    }

    private final void ensureHomeBottomTab() {
        Object object = this.homeTab;
        if (object == null && (object = this.bottomTabs) != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                String string2;
                BottomTabItem bottomTabItem = (BottomTabItem)object.next();
                String string3 = bottomTabItem.getBtTabCode();
                boolean bl2 = Intrinsics.c(string3, string2 = "HOME");
                if (!bl2) continue;
                this.homeTab = bottomTabItem;
            }
        }
    }

    public final List component1() {
        return this.bottomTabs;
    }

    public final String component2() {
        return this.version;
    }

    public final String component3() {
        return this.badgeVer;
    }

    public final boolean component4() {
        return this.isUgcEnabled;
    }

    public final AppTab copy(List list2, String string2, String string3, boolean bl, BottomTabItem bottomTabItem) {
        AppTab appTab = new AppTab(list2, string2, string3, bl, bottomTabItem);
        return appTab;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof AppTab;
        if (!bl2) {
            return false;
        }
        object = (AppTab)object;
        Object object2 = this.bottomTabs;
        Object object3 = ((AppTab)object).bottomTabs;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.version;
        object3 = ((AppTab)object).version;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.badgeVer;
        object3 = ((AppTab)object).badgeVer;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        bl2 = this.isUgcEnabled;
        boolean bl3 = ((AppTab)object).isUgcEnabled;
        if (bl2 != bl3) {
            return false;
        }
        object2 = this.homeTab;
        object = ((AppTab)object).homeTab;
        boolean bl4 = Intrinsics.c(object2, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final String getBadgeVer() {
        return this.badgeVer;
    }

    public final List getBottomTabs() {
        return this.bottomTabs;
    }

    public final BottomTabItem getHomeBottomTab() {
        this.ensureHomeBottomTab();
        return this.homeTab;
    }

    public final List getHomeGradeList() {
        this.ensureHomeBottomTab();
        List list2 = this.homeTab;
        list2 = list2 != null && (list2 = ((BottomTabItem)((Object)list2)).getGradeFilter()) != null ? ((GradeBean)((Object)list2)).getLevels() : null;
        return list2;
    }

    public final List getHomeTabs() {
        this.ensureHomeBottomTab();
        List list2 = this.homeTab;
        list2 = list2 != null ? ((BottomTabItem)((Object)list2)).getSubTabs() : null;
        return list2;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int n8;
        int n9;
        List list2 = this.bottomTabs;
        int n10 = 0;
        if (list2 == null) {
            n9 = 0;
            list2 = null;
        } else {
            n9 = ((Object)list2).hashCode();
        }
        n9 *= 31;
        Object object = this.version;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.badgeVer;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.isUgcEnabled);
        n9 = (n9 + n8) * 31;
        object = this.homeTab;
        if (object != null) {
            n10 = ((BottomTabItem)object).hashCode();
        }
        return n9 + n10;
    }

    public final boolean isUgcEnabled() {
        return this.isUgcEnabled;
    }

    public final void resetHomeTabs(List list2) {
        this.ensureHomeBottomTab();
        BottomTabItem bottomTabItem = this.homeTab;
        if (bottomTabItem != null) {
            bottomTabItem.setSubTabs(list2);
        }
    }

    public final void setBadgeVer(String string2) {
        this.badgeVer = string2;
    }

    public final void setBottomTabs(List list2) {
        this.bottomTabs = list2;
    }

    public final void setUgcEnabled(boolean bl) {
        this.isUgcEnabled = bl;
    }

    public final void setVersion(String string2) {
        this.version = string2;
    }

    public String toString() {
        List list2 = this.bottomTabs;
        String string2 = this.version;
        String string3 = this.badgeVer;
        boolean bl = this.isUgcEnabled;
        BottomTabItem bottomTabItem = this.homeTab;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppTab(bottomTabs=");
        stringBuilder.append(list2);
        stringBuilder.append(", version=");
        stringBuilder.append(string2);
        stringBuilder.append(", badgeVer=");
        stringBuilder.append(string3);
        stringBuilder.append(", isUgcEnabled=");
        stringBuilder.append(bl);
        stringBuilder.append(", homeTab=");
        stringBuilder.append(bottomTabItem);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.bottomTabs;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = object.size();
            parcel.writeInt(n10);
            object = object.iterator();
            while ((n10 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                BottomTabItem bottomTabItem = (BottomTabItem)object.next();
                bottomTabItem.writeToParcel(parcel, n8);
            }
        }
        object = this.version;
        parcel.writeString((String)object);
        object = this.badgeVer;
        parcel.writeString((String)object);
        int n11 = this.isUgcEnabled;
        parcel.writeInt(n11);
        object = this.homeTab;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((BottomTabItem)object).writeToParcel(parcel, n8);
        }
    }
}

