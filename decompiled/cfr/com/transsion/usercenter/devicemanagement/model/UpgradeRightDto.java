/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.devicemanagement.model;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UpgradeRightDto {
    private final Integer basicCount;
    private final String featureIcon;
    private final String featureLink;
    private final String featureName;
    private final Integer proCount;

    public UpgradeRightDto() {
        this(null, null, null, null, null, 31, null);
    }

    public UpgradeRightDto(String string2, String string3, String string4, Integer n8, Integer n9) {
        this.featureIcon = string2;
        this.featureName = string3;
        this.featureLink = string4;
        this.basicCount = n8;
        this.proCount = n9;
    }

    public /* synthetic */ UpgradeRightDto(String object, String object2, String string2, Integer object3, Integer n8, int n9, DefaultConstructorMarker object4) {
        Integer n10;
        int n11 = n9 & 1;
        if (n11 != 0) {
            n11 = 0;
            object4 = null;
        } else {
            object4 = object;
        }
        int n12 = n9 & 2;
        Object object5 = n12 != 0 ? null : object2;
        n12 = n9 & 4;
        String string3 = n12 != 0 ? null : string2;
        n12 = n9 & 8;
        Object object6 = n12 != 0 ? null : object3;
        n12 = n9 & 0x10;
        if (n12 != 0) {
            n9 = 0;
            n10 = null;
        } else {
            n10 = n8;
        }
        object = this;
        object2 = object4;
        string2 = object5;
        object3 = string3;
        n8 = object6;
        this((String)object4, (String)object5, string3, (Integer)object6, n10);
    }

    public static /* synthetic */ UpgradeRightDto copy$default(UpgradeRightDto upgradeRightDto, String string2, String object, String string3, Integer object2, Integer object3, int n8, Object object4) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = upgradeRightDto.featureIcon;
        }
        if ((n9 = n8 & 2) != 0) {
            object = upgradeRightDto.featureName;
        }
        object4 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = upgradeRightDto.featureLink;
        }
        String string4 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = upgradeRightDto.basicCount;
        }
        Integer n11 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            object3 = upgradeRightDto.proCount;
        }
        Integer n12 = object3;
        object = upgradeRightDto;
        string3 = string2;
        object2 = object4;
        object3 = string4;
        object4 = n12;
        return upgradeRightDto.copy(string2, (String)object2, string4, n11, n12);
    }

    public final String component1() {
        return this.featureIcon;
    }

    public final String component2() {
        return this.featureName;
    }

    public final String component3() {
        return this.featureLink;
    }

    public final Integer component4() {
        return this.basicCount;
    }

    public final Integer component5() {
        return this.proCount;
    }

    public final UpgradeRightDto copy(String string2, String string3, String string4, Integer n8, Integer n9) {
        UpgradeRightDto upgradeRightDto = new UpgradeRightDto(string2, string3, string4, n8, n9);
        return upgradeRightDto;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UpgradeRightDto;
        if (!bl2) {
            return false;
        }
        object = (UpgradeRightDto)object;
        Object object2 = this.featureIcon;
        Object object3 = ((UpgradeRightDto)object).featureIcon;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.featureName;
        object3 = ((UpgradeRightDto)object).featureName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.featureLink;
        object3 = ((UpgradeRightDto)object).featureLink;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.basicCount;
        object3 = ((UpgradeRightDto)object).basicCount;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.proCount;
        object = ((UpgradeRightDto)object).proCount;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getBasicCount() {
        return this.basicCount;
    }

    public final String getFeatureIcon() {
        return this.featureIcon;
    }

    public final String getFeatureLink() {
        return this.featureLink;
    }

    public final String getFeatureName() {
        return this.featureName;
    }

    public final Integer getProCount() {
        return this.proCount;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.featureIcon;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.featureName;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.featureLink;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.basicCount;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.proCount;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.featureIcon;
        String string3 = this.featureName;
        String string4 = this.featureLink;
        Integer n8 = this.basicCount;
        Integer n9 = this.proCount;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UpgradeRightDto(featureIcon=");
        stringBuilder.append(string2);
        stringBuilder.append(", featureName=");
        stringBuilder.append(string3);
        stringBuilder.append(", featureLink=");
        stringBuilder.append(string4);
        stringBuilder.append(", basicCount=");
        stringBuilder.append(n8);
        stringBuilder.append(", proCount=");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

