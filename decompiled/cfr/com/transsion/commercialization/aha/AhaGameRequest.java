/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.aha;

import com.transsion.commercialization.aha.AhaGameQuery;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class AhaGameRequest
implements Serializable {
    private AhaGameQuery query;

    public AhaGameRequest(AhaGameQuery ahaGameQuery) {
        Intrinsics.h(ahaGameQuery, "query");
        this.query = ahaGameQuery;
    }

    public static /* synthetic */ AhaGameRequest copy$default(AhaGameRequest ahaGameRequest, AhaGameQuery ahaGameQuery, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            ahaGameQuery = ahaGameRequest.query;
        }
        return ahaGameRequest.copy(ahaGameQuery);
    }

    public final AhaGameQuery component1() {
        return this.query;
    }

    public final AhaGameRequest copy(AhaGameQuery ahaGameQuery) {
        Intrinsics.h(ahaGameQuery, "query");
        AhaGameRequest ahaGameRequest = new AhaGameRequest(ahaGameQuery);
        return ahaGameRequest;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof AhaGameRequest;
        if (!bl2) {
            return false;
        }
        object = (AhaGameRequest)object;
        AhaGameQuery ahaGameQuery = this.query;
        object = ((AhaGameRequest)object).query;
        boolean bl3 = Intrinsics.c(ahaGameQuery, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final AhaGameQuery getQuery() {
        return this.query;
    }

    public int hashCode() {
        return this.query.hashCode();
    }

    public final void setQuery(AhaGameQuery ahaGameQuery) {
        Intrinsics.h(ahaGameQuery, "<set-?>");
        this.query = ahaGameQuery;
    }

    public String toString() {
        AhaGameQuery ahaGameQuery = this.query;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AhaGameRequest(query=");
        stringBuilder.append(ahaGameQuery);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

