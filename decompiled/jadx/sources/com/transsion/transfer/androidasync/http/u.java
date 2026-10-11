package com.transsion.transfer.androidasync.http;

import android.text.TextUtils;
import com.cloud.tmc.kernel.utils.UrlUtils;

/* compiled from: source */
public class u implements w, Cloneable {

    /* renamed from: a  reason: collision with root package name */
    private final String f67653a;

    /* renamed from: b  reason: collision with root package name */
    private final String f67654b;

    public u(String str, String str2) {
        if (str != null) {
            this.f67653a = str;
            this.f67654b = str2;
            return;
        }
        throw new IllegalArgumentException("Name may not be null");
    }

    public Object clone() {
        return super.clone();
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        u uVar = (u) obj;
        if (!this.f67653a.equals(uVar.f67653a) || !TextUtils.equals(this.f67654b, uVar.f67654b)) {
            return false;
        }
        return true;
    }

    public String getName() {
        return this.f67653a;
    }

    public String getValue() {
        return this.f67654b;
    }

    public int hashCode() {
        return this.f67653a.hashCode() ^ this.f67654b.hashCode();
    }

    public String toString() {
        return this.f67653a + UrlUtils.EQUAL_MARK + this.f67654b;
    }
}
