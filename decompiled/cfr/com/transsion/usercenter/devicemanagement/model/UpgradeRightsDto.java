/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.devicemanagement.model;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UpgradeRightsDto {
    private final Integer basicLinkedDevice;
    private final String description;
    private final Integer proLinkedDevice;
    private final List rights;

    public UpgradeRightsDto() {
        this(null, null, null, null, 15, null);
    }

    public UpgradeRightsDto(Integer n8, Integer n9, List list2, String string2) {
        this.basicLinkedDevice = n8;
        this.proLinkedDevice = n9;
        this.rights = list2;
        this.description = string2;
    }

    public /* synthetic */ UpgradeRightsDto(Integer n8, Integer n9, List list2, String string2, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            n8 = null;
        }
        if ((n11 = n10 & 2) != 0) {
            n9 = null;
        }
        if ((n11 = n10 & 4) != 0) {
            list2 = null;
        }
        if ((n10 &= 8) != 0) {
            string2 = null;
        }
        this(n8, n9, list2, string2);
    }

    public static /* synthetic */ UpgradeRightsDto copy$default(UpgradeRightsDto upgradeRightsDto, Integer n8, Integer n9, List list2, String string2, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            n8 = upgradeRightsDto.basicLinkedDevice;
        }
        if ((n11 = n10 & 2) != 0) {
            n9 = upgradeRightsDto.proLinkedDevice;
        }
        if ((n11 = n10 & 4) != 0) {
            list2 = upgradeRightsDto.rights;
        }
        if ((n10 &= 8) != 0) {
            string2 = upgradeRightsDto.description;
        }
        return upgradeRightsDto.copy(n8, n9, list2, string2);
    }

    public final Integer component1() {
        return this.basicLinkedDevice;
    }

    public final Integer component2() {
        return this.proLinkedDevice;
    }

    public final List component3() {
        return this.rights;
    }

    public final String component4() {
        return this.description;
    }

    public final UpgradeRightsDto copy(Integer n8, Integer n9, List list2, String string2) {
        UpgradeRightsDto upgradeRightsDto = new UpgradeRightsDto(n8, n9, list2, string2);
        return upgradeRightsDto;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UpgradeRightsDto;
        if (!bl2) {
            return false;
        }
        object = (UpgradeRightsDto)object;
        Object object2 = this.basicLinkedDevice;
        Object object3 = ((UpgradeRightsDto)object).basicLinkedDevice;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.proLinkedDevice;
        object3 = ((UpgradeRightsDto)object).proLinkedDevice;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.rights;
        object3 = ((UpgradeRightsDto)object).rights;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.description;
        object = ((UpgradeRightsDto)object).description;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getBasicLinkedDevice() {
        return this.basicLinkedDevice;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Integer getProLinkedDevice() {
        return this.proLinkedDevice;
    }

    public final List getRights() {
        return this.rights;
    }

    public int hashCode() {
        int n8;
        int n9;
        Integer n10 = this.basicLinkedDevice;
        int n11 = 0;
        if (n10 == null) {
            n9 = 0;
            n10 = null;
        } else {
            n9 = ((Object)n10).hashCode();
        }
        n9 *= 31;
        Object object = this.proLinkedDevice;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.rights;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.description;
        if (object != null) {
            n11 = ((String)object).hashCode();
        }
        return n9 + n11;
    }

    public String toString() {
        Integer n8 = this.basicLinkedDevice;
        Integer n9 = this.proLinkedDevice;
        List list2 = this.rights;
        String string2 = this.description;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UpgradeRightsDto(basicLinkedDevice=");
        stringBuilder.append(n8);
        stringBuilder.append(", proLinkedDevice=");
        stringBuilder.append(n9);
        stringBuilder.append(", rights=");
        stringBuilder.append(list2);
        stringBuilder.append(", description=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

