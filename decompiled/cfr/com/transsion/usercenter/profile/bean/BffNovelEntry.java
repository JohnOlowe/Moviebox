/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class BffNovelEntry {
    private final String buttonText;
    private final String buttonUrl;
    private final String description;
    private final String icon;
    private final List subItems;
    private final String title;

    public BffNovelEntry(String string2, String string3, String string4, String string5, List list2, String string6) {
        this.title = string2;
        this.icon = string3;
        this.buttonText = string4;
        this.buttonUrl = string5;
        this.subItems = list2;
        this.description = string6;
    }

    public static /* synthetic */ BffNovelEntry copy$default(BffNovelEntry bffNovelEntry, String string2, String object, String string3, String object2, List object3, String string4, int n8, Object object4) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = bffNovelEntry.title;
        }
        if ((n9 = n8 & 2) != 0) {
            object = bffNovelEntry.icon;
        }
        object4 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = bffNovelEntry.buttonText;
        }
        String string5 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = bffNovelEntry.buttonUrl;
        }
        String string6 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            object3 = bffNovelEntry.subItems;
        }
        List list2 = object3;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            string4 = bffNovelEntry.description;
        }
        String string7 = string4;
        object = bffNovelEntry;
        string3 = string2;
        object2 = object4;
        object3 = string5;
        string4 = string6;
        object4 = string7;
        return bffNovelEntry.copy(string2, (String)object2, string5, string6, list2, string7);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.icon;
    }

    public final String component3() {
        return this.buttonText;
    }

    public final String component4() {
        return this.buttonUrl;
    }

    public final List component5() {
        return this.subItems;
    }

    public final String component6() {
        return this.description;
    }

    public final BffNovelEntry copy(String string2, String string3, String string4, String string5, List list2, String string6) {
        BffNovelEntry bffNovelEntry = new BffNovelEntry(string2, string3, string4, string5, list2, string6);
        return bffNovelEntry;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof BffNovelEntry;
        if (!bl2) {
            return false;
        }
        object = (BffNovelEntry)object;
        Object object2 = this.title;
        Object object3 = ((BffNovelEntry)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.icon;
        object3 = ((BffNovelEntry)object).icon;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.buttonText;
        object3 = ((BffNovelEntry)object).buttonText;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.buttonUrl;
        object3 = ((BffNovelEntry)object).buttonUrl;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subItems;
        object3 = ((BffNovelEntry)object).subItems;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.description;
        object = ((BffNovelEntry)object).description;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getButtonUrl() {
        return this.buttonUrl;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final List getSubItems() {
        return this.subItems;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.title;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.icon;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.buttonText;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.buttonUrl;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.subItems;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.description;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.title;
        String string3 = this.icon;
        String string4 = this.buttonText;
        String string5 = this.buttonUrl;
        List list2 = this.subItems;
        String string6 = this.description;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BffNovelEntry(title=");
        stringBuilder.append(string2);
        stringBuilder.append(", icon=");
        stringBuilder.append(string3);
        stringBuilder.append(", buttonText=");
        stringBuilder.append(string4);
        stringBuilder.append(", buttonUrl=");
        stringBuilder.append(string5);
        stringBuilder.append(", subItems=");
        stringBuilder.append(list2);
        stringBuilder.append(", description=");
        stringBuilder.append(string6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

