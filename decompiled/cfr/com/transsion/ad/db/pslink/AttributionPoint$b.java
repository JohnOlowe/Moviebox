/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db.pslink;

import com.transsion.ad.db.pslink.AttributionPoint$AttributionType;
import kotlin.jvm.internal.Intrinsics;

public final class AttributionPoint$b {
    public final String a(AttributionPoint$AttributionType attributionPoint$AttributionType) {
        Intrinsics.h((Object)attributionPoint$AttributionType, "type");
        return attributionPoint$AttributionType.name();
    }

    public final AttributionPoint$AttributionType b(String string2) {
        Intrinsics.h(string2, "value");
        return AttributionPoint$AttributionType.valueOf(string2);
    }
}

