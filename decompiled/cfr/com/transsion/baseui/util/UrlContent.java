/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.util;

import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class UrlContent
implements Serializable {
    public static final int $stable = 8;
    private ClickableSpan clickableSpan;
    private ImageSpan iconSpan;
    private int indexOfUrl;
    private String originUrl;
    private String url;

    public UrlContent(ClickableSpan clickableSpan, ImageSpan imageSpan, String string2, String string3, int n8) {
        Intrinsics.h(clickableSpan, "clickableSpan");
        Intrinsics.h(string2, "originUrl");
        Intrinsics.h(string3, "url");
        this.clickableSpan = clickableSpan;
        this.iconSpan = imageSpan;
        this.originUrl = string2;
        this.url = string3;
        this.indexOfUrl = n8;
    }

    public static /* synthetic */ UrlContent copy$default(UrlContent urlContent, ClickableSpan clickableSpan, ImageSpan object, String object2, String object3, int n8, int n9, Object object4) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            clickableSpan = urlContent.clickableSpan;
        }
        if ((n10 = n9 & 2) != 0) {
            object = urlContent.iconSpan;
        }
        object4 = object;
        int n11 = n9 & 4;
        if (n11 != 0) {
            object2 = urlContent.originUrl;
        }
        String string2 = object2;
        n11 = n9 & 8;
        if (n11 != 0) {
            object3 = urlContent.url;
        }
        String string3 = object3;
        n11 = n9 & 0x10;
        if (n11 != 0) {
            n8 = urlContent.indexOfUrl;
        }
        object = urlContent;
        object2 = clickableSpan;
        object3 = object4;
        n10 = n8;
        return urlContent.copy(clickableSpan, (ImageSpan)object4, string2, string3, n8);
    }

    public final ClickableSpan component1() {
        return this.clickableSpan;
    }

    public final ImageSpan component2() {
        return this.iconSpan;
    }

    public final String component3() {
        return this.originUrl;
    }

    public final String component4() {
        return this.url;
    }

    public final int component5() {
        return this.indexOfUrl;
    }

    public final UrlContent copy(ClickableSpan clickableSpan, ImageSpan imageSpan, String string2, String string3, int n8) {
        Intrinsics.h(clickableSpan, "clickableSpan");
        Intrinsics.h(string2, "originUrl");
        Intrinsics.h(string3, "url");
        UrlContent urlContent = new UrlContent(clickableSpan, imageSpan, string2, string3, n8);
        return urlContent;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof UrlContent;
        if (n8 == 0) {
            return false;
        }
        object = (UrlContent)object;
        Object object2 = this.clickableSpan;
        Object object3 = ((UrlContent)object).clickableSpan;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.iconSpan;
        object3 = ((UrlContent)object).iconSpan;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.originUrl;
        object3 = ((UrlContent)object).originUrl;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.url;
        object3 = ((UrlContent)object).url;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.indexOfUrl;
        int n9 = ((UrlContent)object).indexOfUrl;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public final ClickableSpan getClickableSpan() {
        return this.clickableSpan;
    }

    public final ImageSpan getIconSpan() {
        return this.iconSpan;
    }

    public final int getIndexOfUrl() {
        return this.indexOfUrl;
    }

    public final String getOriginUrl() {
        return this.originUrl;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int n8;
        ClickableSpan clickableSpan = this.clickableSpan;
        int n9 = clickableSpan.hashCode() * 31;
        ImageSpan imageSpan = this.iconSpan;
        if (imageSpan == null) {
            n8 = 0;
            imageSpan = null;
        } else {
            n8 = imageSpan.hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = this.originUrl.hashCode();
        n9 = (n9 + n8) * 31;
        n8 = this.url.hashCode();
        n9 = (n9 + n8) * 31;
        n8 = this.indexOfUrl;
        return n9 + n8;
    }

    public final void setClickableSpan(ClickableSpan clickableSpan) {
        Intrinsics.h(clickableSpan, "<set-?>");
        this.clickableSpan = clickableSpan;
    }

    public final void setIconSpan(ImageSpan imageSpan) {
        this.iconSpan = imageSpan;
    }

    public final void setIndexOfUrl(int n8) {
        this.indexOfUrl = n8;
    }

    public final void setOriginUrl(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.originUrl = string2;
    }

    public final void setUrl(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.url = string2;
    }

    public String toString() {
        ClickableSpan clickableSpan = this.clickableSpan;
        ImageSpan imageSpan = this.iconSpan;
        String string2 = this.originUrl;
        String string3 = this.url;
        int n8 = this.indexOfUrl;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UrlContent(clickableSpan=");
        stringBuilder.append(clickableSpan);
        stringBuilder.append(", iconSpan=");
        stringBuilder.append(imageSpan);
        stringBuilder.append(", originUrl=");
        stringBuilder.append(string2);
        stringBuilder.append(", url=");
        stringBuilder.append(string3);
        stringBuilder.append(", indexOfUrl=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

