/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.hashtag;

import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class HashTagViewModel$DeeplinkTag {
    public static final int $stable;
    private final String referId;
    private final String tag;
    private final String tagType;
    private final String title;

    public HashTagViewModel$DeeplinkTag() {
        this(null, null, null, null, 15, null);
    }

    public HashTagViewModel$DeeplinkTag(String string2, String string3, String string4, String string5) {
        this.tag = string2;
        this.title = string3;
        this.tagType = string4;
        this.referId = string5;
    }

    public /* synthetic */ HashTagViewModel$DeeplinkTag(String string2, String string3, String string4, String string5, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = null;
        }
        if ((n9 = n8 & 4) != 0) {
            string4 = null;
        }
        if ((n8 &= 8) != 0) {
            string5 = null;
        }
        this(string2, string3, string4, string5);
    }

    public static /* synthetic */ HashTagViewModel$DeeplinkTag copy$default(HashTagViewModel$DeeplinkTag hashTagViewModel$DeeplinkTag, String string2, String string3, String string4, String string5, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = hashTagViewModel$DeeplinkTag.tag;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = hashTagViewModel$DeeplinkTag.title;
        }
        if ((n9 = n8 & 4) != 0) {
            string4 = hashTagViewModel$DeeplinkTag.tagType;
        }
        if ((n8 &= 8) != 0) {
            string5 = hashTagViewModel$DeeplinkTag.referId;
        }
        return hashTagViewModel$DeeplinkTag.copy(string2, string3, string4, string5);
    }

    private final String mapTagType(String string2) {
        if (string2 != null) {
            int n8 = string2.hashCode();
            switch (n8) {
                default: {
                    break;
                }
                case 52: {
                    String string3 = "4";
                    n8 = string2.equals(string3) ? 1 : 0;
                    if (n8 == 0) break;
                    string2 = "TAG_STAFF";
                    break;
                }
                case 51: {
                    String string4 = "3";
                    n8 = string2.equals(string4) ? 1 : 0;
                    if (n8 == 0) break;
                    string2 = "TAG_YEAR";
                    break;
                }
                case 50: {
                    String string5 = "2";
                    n8 = string2.equals(string5) ? 1 : 0;
                    if (n8 == 0) break;
                    string2 = "TAG_COUNTRY";
                    break;
                }
                case 49: {
                    String string6 = "1";
                    n8 = string2.equals(string6) ? 1 : 0;
                    if (n8 == 0) break;
                    string2 = "TAG_GENRE";
                }
            }
        }
        return string2;
    }

    public final String component1() {
        return this.tag;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.tagType;
    }

    public final String component4() {
        return this.referId;
    }

    public final HashTagViewModel$DeeplinkTag copy(String string2, String string3, String string4, String string5) {
        HashTagViewModel$DeeplinkTag hashTagViewModel$DeeplinkTag = new HashTagViewModel$DeeplinkTag(string2, string3, string4, string5);
        return hashTagViewModel$DeeplinkTag;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof HashTagViewModel$DeeplinkTag;
        if (!bl2) {
            return false;
        }
        object = (HashTagViewModel$DeeplinkTag)object;
        String string2 = this.tag;
        String string3 = ((HashTagViewModel$DeeplinkTag)object).tag;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.title;
        string3 = ((HashTagViewModel$DeeplinkTag)object).title;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.tagType;
        string3 = ((HashTagViewModel$DeeplinkTag)object).tagType;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.referId;
        object = ((HashTagViewModel$DeeplinkTag)object).referId;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getReferId() {
        return this.referId;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getTagType() {
        return this.tagType;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.tag;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.title;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.tagType;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.referId;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.tag;
        String string3 = this.title;
        String string4 = this.tagType;
        String string5 = this.referId;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DeeplinkTag(tag=");
        stringBuilder.append(string2);
        stringBuilder.append(", title=");
        stringBuilder.append(string3);
        stringBuilder.append(", tagType=");
        stringBuilder.append(string4);
        stringBuilder.append(", referId=");
        stringBuilder.append(string5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     */
    public final UGCVideoHashTag toUgcTag() {
        String string2;
        Object object;
        int n8;
        Object object2 = this.title;
        if (object2 != null && (n8 = object2.length()) != 0) {
            object2 = this.title;
        } else {
            object2 = this.tag;
            if (object2 == null) {
                object2 = "";
            }
            object = new StringBuilder();
            string2 = "#";
            ((StringBuilder)object).append(string2);
            ((StringBuilder)object).append((String)object2);
            object2 = ((StringBuilder)object).toString();
        }
        String string3 = object2;
        string2 = this.tag;
        object = this.tagType;
        String string4 = this.mapTagType((String)object);
        String string5 = this.referId;
        object = object2;
        return new UGCVideoHashTag(string2, string3, string4, string5, null);
    }
}

