/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment.download;

import androidx.compose.foundation.e;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$a$a;

public final class ShortTVDownloadReFragment$a$a$d
extends ShortTVDownloadReFragment$a$a {
    private final boolean a;

    public ShortTVDownloadReFragment$a$a$d(boolean bl) {
        super(null);
        this.a = bl;
    }

    public final boolean a() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ShortTVDownloadReFragment$a$a$d;
        if (!bl2) {
            return false;
        }
        object = (ShortTVDownloadReFragment$a$a$d)object;
        bl2 = this.a;
        boolean bl3 = ((ShortTVDownloadReFragment$a$a$d)object).a;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        return e.a(this.a);
    }

    public String toString() {
        boolean bl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("WatchAd(unlockAll=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

