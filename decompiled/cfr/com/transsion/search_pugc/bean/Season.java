/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class Season
implements Serializable {
    private final String allEp;
    private final Integer maxEp;
    private final List resolutions;
    private final Integer se;

    public Season(Integer n8, Integer n9, String string2, List list2) {
        this.se = n8;
        this.maxEp = n9;
        this.allEp = string2;
        this.resolutions = list2;
    }

    public static /* synthetic */ Season copy$default(Season season, Integer n8, Integer n9, String string2, List list2, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            n8 = season.se;
        }
        if ((n11 = n10 & 2) != 0) {
            n9 = season.maxEp;
        }
        if ((n11 = n10 & 4) != 0) {
            string2 = season.allEp;
        }
        if ((n10 &= 8) != 0) {
            list2 = season.resolutions;
        }
        return season.copy(n8, n9, string2, list2);
    }

    public final Integer component1() {
        return this.se;
    }

    public final Integer component2() {
        return this.maxEp;
    }

    public final String component3() {
        return this.allEp;
    }

    public final List component4() {
        return this.resolutions;
    }

    public final Season copy(Integer n8, Integer n9, String string2, List list2) {
        Season season = new Season(n8, n9, string2, list2);
        return season;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof Season;
        if (!bl2) {
            return false;
        }
        object = (Season)object;
        Object object2 = this.se;
        Object object3 = ((Season)object).se;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.maxEp;
        object3 = ((Season)object).maxEp;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.allEp;
        object3 = ((Season)object).allEp;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.resolutions;
        object = ((Season)object).resolutions;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getAllEp() {
        return this.allEp;
    }

    public final Integer getMaxEp() {
        return this.maxEp;
    }

    public final List getResolutions() {
        return this.resolutions;
    }

    public final Integer getSe() {
        return this.se;
    }

    public int hashCode() {
        int n8;
        int n9;
        Integer n10 = this.se;
        int n11 = 0;
        if (n10 == null) {
            n9 = 0;
            n10 = null;
        } else {
            n9 = ((Object)n10).hashCode();
        }
        n9 *= 31;
        Object object = this.maxEp;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.allEp;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.resolutions;
        if (object != null) {
            n11 = object.hashCode();
        }
        return n9 + n11;
    }

    public String toString() {
        Integer n8 = this.se;
        Integer n9 = this.maxEp;
        String string2 = this.allEp;
        List list2 = this.resolutions;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Season(se=");
        stringBuilder.append(n8);
        stringBuilder.append(", maxEp=");
        stringBuilder.append(n9);
        stringBuilder.append(", allEp=");
        stringBuilder.append(string2);
        stringBuilder.append(", resolutions=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

