/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.bean;

import kotlin.jvm.internal.Intrinsics;

public final class OpenSubtitleFeatureDetails {
    private final int ep;
    private final int featureId;
    private final Integer imdbId;
    private final String movieName;
    private final int se;
    private final int year;

    public OpenSubtitleFeatureDetails(int n8, int n9, int n10, int n11, String string2, Integer n12) {
        this.featureId = n8;
        this.year = n9;
        this.se = n10;
        this.ep = n11;
        this.movieName = string2;
        this.imdbId = n12;
    }

    public static /* synthetic */ OpenSubtitleFeatureDetails copy$default(OpenSubtitleFeatureDetails openSubtitleFeatureDetails, int n8, int n9, int n10, int n11, String string2, Integer n12, int n13, Object object) {
        int n14 = n13 & 1;
        if (n14 != 0) {
            n8 = openSubtitleFeatureDetails.featureId;
        }
        if ((n14 = n13 & 2) != 0) {
            n9 = openSubtitleFeatureDetails.year;
        }
        n14 = n9;
        n9 = n13 & 4;
        if (n9 != 0) {
            n10 = openSubtitleFeatureDetails.se;
        }
        int n15 = n10;
        n9 = n13 & 8;
        if (n9 != 0) {
            n11 = openSubtitleFeatureDetails.ep;
        }
        int n16 = n11;
        n9 = n13 & 0x10;
        if (n9 != 0) {
            string2 = openSubtitleFeatureDetails.movieName;
        }
        String string3 = string2;
        n9 = n13 & 0x20;
        if (n9 != 0) {
            n12 = openSubtitleFeatureDetails.imdbId;
        }
        n10 = n8;
        n11 = n14;
        return openSubtitleFeatureDetails.copy(n8, n14, n15, n16, string3, n12);
    }

    public final int component1() {
        return this.featureId;
    }

    public final int component2() {
        return this.year;
    }

    public final int component3() {
        return this.se;
    }

    public final int component4() {
        return this.ep;
    }

    public final String component5() {
        return this.movieName;
    }

    public final Integer component6() {
        return this.imdbId;
    }

    public final OpenSubtitleFeatureDetails copy(int n8, int n9, int n10, int n11, String string2, Integer n12) {
        OpenSubtitleFeatureDetails openSubtitleFeatureDetails = new OpenSubtitleFeatureDetails(n8, n9, n10, n11, string2, n12);
        return openSubtitleFeatureDetails;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof OpenSubtitleFeatureDetails;
        if (n8 == 0) {
            return false;
        }
        object = (OpenSubtitleFeatureDetails)object;
        n8 = this.featureId;
        int n9 = ((OpenSubtitleFeatureDetails)object).featureId;
        if (n8 != n9) {
            return false;
        }
        n8 = this.year;
        n9 = ((OpenSubtitleFeatureDetails)object).year;
        if (n8 != n9) {
            return false;
        }
        n8 = this.se;
        n9 = ((OpenSubtitleFeatureDetails)object).se;
        if (n8 != n9) {
            return false;
        }
        n8 = this.ep;
        n9 = ((OpenSubtitleFeatureDetails)object).ep;
        if (n8 != n9) {
            return false;
        }
        Object object2 = this.movieName;
        String string2 = ((OpenSubtitleFeatureDetails)object).movieName;
        n8 = Intrinsics.c(object2, string2) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.imdbId;
        object = ((OpenSubtitleFeatureDetails)object).imdbId;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final int getEp() {
        return this.ep;
    }

    public final int getFeatureId() {
        return this.featureId;
    }

    public final Integer getImdbId() {
        return this.imdbId;
    }

    public final String getMovieName() {
        return this.movieName;
    }

    public final int getSe() {
        return this.se;
    }

    public final int getYear() {
        return this.year;
    }

    public int hashCode() {
        int n8 = this.featureId * 31;
        int n9 = this.year;
        n8 = (n8 + n9) * 31;
        n9 = this.se;
        n8 = (n8 + n9) * 31;
        n9 = this.ep;
        n8 = (n8 + n9) * 31;
        Object object = this.movieName;
        int n10 = 0;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.imdbId;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n8 + n10;
    }

    public String toString() {
        int n8 = this.featureId;
        int n9 = this.year;
        int n10 = this.se;
        int n11 = this.ep;
        String string2 = this.movieName;
        Integer n12 = this.imdbId;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OpenSubtitleFeatureDetails(featureId=");
        stringBuilder.append(n8);
        stringBuilder.append(", year=");
        stringBuilder.append(n9);
        stringBuilder.append(", se=");
        stringBuilder.append(n10);
        stringBuilder.append(", ep=");
        stringBuilder.append(n11);
        stringBuilder.append(", movieName=");
        stringBuilder.append(string2);
        stringBuilder.append(", imdbId=");
        stringBuilder.append(n12);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

