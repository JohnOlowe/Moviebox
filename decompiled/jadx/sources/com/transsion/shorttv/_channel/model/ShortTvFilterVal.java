package com.transsion.shorttv._channel.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/transsion/shorttv/_channel/model/ShortTvFilterVal;", "Ljava/io/Serializable;", "id", "", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvFilterVal implements Serializable {

    /* renamed from: id  reason: collision with root package name */
    private final String f64790id;
    private final String name;

    public ShortTvFilterVal(String str, String str2) {
        Intrinsics.h(str, "id");
        Intrinsics.h(str2, "name");
        this.f64790id = str;
        this.name = str2;
    }

    public static /* synthetic */ ShortTvFilterVal copy$default(ShortTvFilterVal shortTvFilterVal, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = shortTvFilterVal.f64790id;
        }
        if ((i11 & 2) != 0) {
            str2 = shortTvFilterVal.name;
        }
        return shortTvFilterVal.copy(str, str2);
    }

    public final String component1() {
        return this.f64790id;
    }

    public final String component2() {
        return this.name;
    }

    public final ShortTvFilterVal copy(String str, String str2) {
        Intrinsics.h(str, "id");
        Intrinsics.h(str2, "name");
        return new ShortTvFilterVal(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortTvFilterVal)) {
            return false;
        }
        ShortTvFilterVal shortTvFilterVal = (ShortTvFilterVal) obj;
        if (Intrinsics.c(this.f64790id, shortTvFilterVal.f64790id) && Intrinsics.c(this.name, shortTvFilterVal.name)) {
            return true;
        }
        return false;
    }

    public final String getId() {
        return this.f64790id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (this.f64790id.hashCode() * 31) + this.name.hashCode();
    }

    public String toString() {
        String str = this.f64790id;
        String str2 = this.name;
        return "ShortTvFilterVal(id=" + str + ", name=" + str2 + ")";
    }
}
