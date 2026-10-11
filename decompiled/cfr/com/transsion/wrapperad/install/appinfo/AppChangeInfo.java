/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.install.appinfo;

import android.graphics.drawable.Drawable;
import com.transsion.wrapperad.install.open.ChangeType;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class AppChangeInfo
implements Serializable {
    private final String appName;
    private final ChangeType changeType;
    private final Drawable icon;
    private final String installerPackage;
    private final String packageName;
    private final Long versionCode;
    private final String versionName;

    public AppChangeInfo(String string2, String string3, String string4, Long l8, String string5, ChangeType changeType, Drawable drawable2) {
        Intrinsics.h(string2, "packageName");
        Intrinsics.h((Object)changeType, "changeType");
        this.packageName = string2;
        this.appName = string3;
        this.versionName = string4;
        this.versionCode = l8;
        this.installerPackage = string5;
        this.changeType = changeType;
        this.icon = drawable2;
    }

    public static /* synthetic */ AppChangeInfo copy$default(AppChangeInfo appChangeInfo, String string2, String object, String string3, Long object2, String string4, ChangeType object3, Drawable object4, int n8, Object object5) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = appChangeInfo.packageName;
        }
        if ((n9 = n8 & 2) != 0) {
            object = appChangeInfo.appName;
        }
        object5 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = appChangeInfo.versionName;
        }
        String string5 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = appChangeInfo.versionCode;
        }
        Long l8 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            string4 = appChangeInfo.installerPackage;
        }
        String string6 = string4;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            object3 = appChangeInfo.changeType;
        }
        ChangeType changeType = object3;
        n10 = n8 & 0x40;
        if (n10 != 0) {
            object4 = appChangeInfo.icon;
        }
        Drawable drawable2 = object4;
        object = appChangeInfo;
        string3 = string2;
        object2 = object5;
        string4 = string5;
        object3 = l8;
        object4 = string6;
        object5 = drawable2;
        return appChangeInfo.copy(string2, (String)object2, string5, l8, string6, changeType, drawable2);
    }

    public final String component1() {
        return this.packageName;
    }

    public final String component2() {
        return this.appName;
    }

    public final String component3() {
        return this.versionName;
    }

    public final Long component4() {
        return this.versionCode;
    }

    public final String component5() {
        return this.installerPackage;
    }

    public final ChangeType component6() {
        return this.changeType;
    }

    public final Drawable component7() {
        return this.icon;
    }

    public final AppChangeInfo copy(String string2, String string3, String string4, Long l8, String string5, ChangeType changeType, Drawable drawable2) {
        Intrinsics.h(string2, "packageName");
        Intrinsics.h((Object)changeType, "changeType");
        AppChangeInfo appChangeInfo = new AppChangeInfo(string2, string3, string4, l8, string5, changeType, drawable2);
        return appChangeInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof AppChangeInfo;
        if (!bl2) {
            return false;
        }
        object = (AppChangeInfo)object;
        Object object2 = this.packageName;
        Object object3 = ((AppChangeInfo)object).packageName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.appName;
        object3 = ((AppChangeInfo)object).appName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.versionName;
        object3 = ((AppChangeInfo)object).versionName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.versionCode;
        object3 = ((AppChangeInfo)object).versionCode;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.installerPackage;
        object3 = ((AppChangeInfo)object).installerPackage;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.changeType;
        object3 = ((AppChangeInfo)object).changeType;
        if (object2 != object3) {
            return false;
        }
        object2 = this.icon;
        object = ((AppChangeInfo)object).icon;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final ChangeType getChangeType() {
        return this.changeType;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final String getInstallerPackage() {
        return this.installerPackage;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final Long getVersionCode() {
        return this.versionCode;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public int hashCode() {
        int n8;
        String string2 = this.packageName;
        int n9 = string2.hashCode() * 31;
        Object object = this.appName;
        int n10 = 0;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.versionName;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.versionCode;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.installerPackage;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = ((Object)((Object)this.changeType)).hashCode();
        n9 = (n9 + n8) * 31;
        object = this.icon;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.packageName;
        String string3 = this.appName;
        String string4 = this.versionName;
        Long l8 = this.versionCode;
        String string5 = this.installerPackage;
        ChangeType changeType = this.changeType;
        Drawable drawable2 = this.icon;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppChangeInfo(packageName=");
        stringBuilder.append(string2);
        stringBuilder.append(", appName=");
        stringBuilder.append(string3);
        stringBuilder.append(", versionName=");
        stringBuilder.append(string4);
        stringBuilder.append(", versionCode=");
        stringBuilder.append(l8);
        stringBuilder.append(", installerPackage=");
        stringBuilder.append(string5);
        stringBuilder.append(", changeType=");
        stringBuilder.append((Object)changeType);
        stringBuilder.append(", icon=");
        stringBuilder.append(drawable2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

