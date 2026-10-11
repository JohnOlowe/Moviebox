/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.bean;

import kotlin.jvm.internal.Intrinsics;

public final class QueryParameters {
    private final String episode;
    private final String query;
    private final String season;
    private final String sublanguageid;

    public QueryParameters(String string2, String string3, String string4, String string5) {
        Intrinsics.h(string2, "episode");
        Intrinsics.h(string3, "query");
        Intrinsics.h(string4, "season");
        Intrinsics.h(string5, "sublanguageid");
        this.episode = string2;
        this.query = string3;
        this.season = string4;
        this.sublanguageid = string5;
    }

    public static /* synthetic */ QueryParameters copy$default(QueryParameters queryParameters, String string2, String string3, String string4, String string5, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = queryParameters.episode;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = queryParameters.query;
        }
        if ((n9 = n8 & 4) != 0) {
            string4 = queryParameters.season;
        }
        if ((n8 &= 8) != 0) {
            string5 = queryParameters.sublanguageid;
        }
        return queryParameters.copy(string2, string3, string4, string5);
    }

    public final String component1() {
        return this.episode;
    }

    public final String component2() {
        return this.query;
    }

    public final String component3() {
        return this.season;
    }

    public final String component4() {
        return this.sublanguageid;
    }

    public final QueryParameters copy(String string2, String string3, String string4, String string5) {
        Intrinsics.h(string2, "episode");
        Intrinsics.h(string3, "query");
        Intrinsics.h(string4, "season");
        Intrinsics.h(string5, "sublanguageid");
        QueryParameters queryParameters = new QueryParameters(string2, string3, string4, string5);
        return queryParameters;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof QueryParameters;
        if (!bl2) {
            return false;
        }
        object = (QueryParameters)object;
        String string2 = this.episode;
        String string3 = ((QueryParameters)object).episode;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.query;
        string3 = ((QueryParameters)object).query;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.season;
        string3 = ((QueryParameters)object).season;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.sublanguageid;
        object = ((QueryParameters)object).sublanguageid;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getEpisode() {
        return this.episode;
    }

    public final String getQuery() {
        return this.query;
    }

    public final String getSeason() {
        return this.season;
    }

    public final String getSublanguageid() {
        return this.sublanguageid;
    }

    public int hashCode() {
        int n8 = this.episode.hashCode() * 31;
        int n9 = this.query.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.season.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.sublanguageid.hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.episode;
        String string3 = this.query;
        String string4 = this.season;
        String string5 = this.sublanguageid;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("QueryParameters(episode=");
        stringBuilder.append(string2);
        stringBuilder.append(", query=");
        stringBuilder.append(string3);
        stringBuilder.append(", season=");
        stringBuilder.append(string4);
        stringBuilder.append(", sublanguageid=");
        stringBuilder.append(string5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

