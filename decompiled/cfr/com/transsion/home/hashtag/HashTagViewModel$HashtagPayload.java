/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.hashtag;

import com.transsion.home.hashtag.HashTagViewModel$DeeplinkTag;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class HashTagViewModel$HashtagPayload {
    public static final int $stable = 8;
    private final HashTagViewModel$DeeplinkTag mainHashtag;
    private final List subHashtag;
    private final String type;

    public HashTagViewModel$HashtagPayload() {
        this(null, null, null, 7, null);
    }

    public HashTagViewModel$HashtagPayload(String string2, HashTagViewModel$DeeplinkTag hashTagViewModel$DeeplinkTag, List list2) {
        this.type = string2;
        this.mainHashtag = hashTagViewModel$DeeplinkTag;
        this.subHashtag = list2;
    }

    public /* synthetic */ HashTagViewModel$HashtagPayload(String string2, HashTagViewModel$DeeplinkTag hashTagViewModel$DeeplinkTag, List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            hashTagViewModel$DeeplinkTag = null;
        }
        if ((n8 &= 4) != 0) {
            list2 = null;
        }
        this(string2, hashTagViewModel$DeeplinkTag, list2);
    }

    public static /* synthetic */ HashTagViewModel$HashtagPayload copy$default(HashTagViewModel$HashtagPayload hashTagViewModel$HashtagPayload, String string2, HashTagViewModel$DeeplinkTag hashTagViewModel$DeeplinkTag, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = hashTagViewModel$HashtagPayload.type;
        }
        if ((n9 = n8 & 2) != 0) {
            hashTagViewModel$DeeplinkTag = hashTagViewModel$HashtagPayload.mainHashtag;
        }
        if ((n8 &= 4) != 0) {
            list2 = hashTagViewModel$HashtagPayload.subHashtag;
        }
        return hashTagViewModel$HashtagPayload.copy(string2, hashTagViewModel$DeeplinkTag, list2);
    }

    public final String component1() {
        return this.type;
    }

    public final HashTagViewModel$DeeplinkTag component2() {
        return this.mainHashtag;
    }

    public final List component3() {
        return this.subHashtag;
    }

    public final HashTagViewModel$HashtagPayload copy(String string2, HashTagViewModel$DeeplinkTag hashTagViewModel$DeeplinkTag, List list2) {
        HashTagViewModel$HashtagPayload hashTagViewModel$HashtagPayload = new HashTagViewModel$HashtagPayload(string2, hashTagViewModel$DeeplinkTag, list2);
        return hashTagViewModel$HashtagPayload;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof HashTagViewModel$HashtagPayload;
        if (!bl2) {
            return false;
        }
        object = (HashTagViewModel$HashtagPayload)object;
        Object object2 = this.type;
        Object object3 = ((HashTagViewModel$HashtagPayload)object).type;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.mainHashtag;
        object3 = ((HashTagViewModel$HashtagPayload)object).mainHashtag;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subHashtag;
        object = ((HashTagViewModel$HashtagPayload)object).subHashtag;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final HashTagViewModel$DeeplinkTag getMainHashtag() {
        return this.mainHashtag;
    }

    public final List getSubHashtag() {
        return this.subHashtag;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.type;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.mainHashtag;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((HashTagViewModel$DeeplinkTag)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.subHashtag;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.type;
        HashTagViewModel$DeeplinkTag hashTagViewModel$DeeplinkTag = this.mainHashtag;
        List list2 = this.subHashtag;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HashtagPayload(type=");
        stringBuilder.append(string2);
        stringBuilder.append(", mainHashtag=");
        stringBuilder.append(hashTagViewModel$DeeplinkTag);
        stringBuilder.append(", subHashtag=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

