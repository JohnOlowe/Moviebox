package com.transsion.videodetail.bean;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\tHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/transsion/videodetail/bean/ExtCaption;", "Ljava/io/Serializable;", "id", "", "lan", "lanName", "url", "size", "delay", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getLan", "getLanName", "getUrl", "getSize", "getDelay", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "VideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ExtCaption implements Serializable {
    private final int delay;

    /* renamed from: id  reason: collision with root package name */
    private final String f69785id;
    private final String lan;
    private final String lanName;
    private final String size;
    private final String url;

    public ExtCaption(String str, String str2, String str3, String str4, String str5, int i11) {
        Intrinsics.h(str, "id");
        Intrinsics.h(str2, "lan");
        Intrinsics.h(str3, "lanName");
        Intrinsics.h(str4, "url");
        Intrinsics.h(str5, "size");
        this.f69785id = str;
        this.lan = str2;
        this.lanName = str3;
        this.url = str4;
        this.size = str5;
        this.delay = i11;
    }

    public static /* synthetic */ ExtCaption copy$default(ExtCaption extCaption, String str, String str2, String str3, String str4, String str5, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = extCaption.f69785id;
        }
        if ((i12 & 2) != 0) {
            str2 = extCaption.lan;
        }
        String str6 = str2;
        if ((i12 & 4) != 0) {
            str3 = extCaption.lanName;
        }
        String str7 = str3;
        if ((i12 & 8) != 0) {
            str4 = extCaption.url;
        }
        String str8 = str4;
        if ((i12 & 16) != 0) {
            str5 = extCaption.size;
        }
        String str9 = str5;
        if ((i12 & 32) != 0) {
            i11 = extCaption.delay;
        }
        return extCaption.copy(str, str6, str7, str8, str9, i11);
    }

    public final String component1() {
        return this.f69785id;
    }

    public final String component2() {
        return this.lan;
    }

    public final String component3() {
        return this.lanName;
    }

    public final String component4() {
        return this.url;
    }

    public final String component5() {
        return this.size;
    }

    public final int component6() {
        return this.delay;
    }

    public final ExtCaption copy(String str, String str2, String str3, String str4, String str5, int i11) {
        Intrinsics.h(str, "id");
        Intrinsics.h(str2, "lan");
        Intrinsics.h(str3, "lanName");
        Intrinsics.h(str4, "url");
        Intrinsics.h(str5, "size");
        return new ExtCaption(str, str2, str3, str4, str5, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExtCaption)) {
            return false;
        }
        ExtCaption extCaption = (ExtCaption) obj;
        if (Intrinsics.c(this.f69785id, extCaption.f69785id) && Intrinsics.c(this.lan, extCaption.lan) && Intrinsics.c(this.lanName, extCaption.lanName) && Intrinsics.c(this.url, extCaption.url) && Intrinsics.c(this.size, extCaption.size) && this.delay == extCaption.delay) {
            return true;
        }
        return false;
    }

    public final int getDelay() {
        return this.delay;
    }

    public final String getId() {
        return this.f69785id;
    }

    public final String getLan() {
        return this.lan;
    }

    public final String getLanName() {
        return this.lanName;
    }

    public final String getSize() {
        return this.size;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((((((((this.f69785id.hashCode() * 31) + this.lan.hashCode()) * 31) + this.lanName.hashCode()) * 31) + this.url.hashCode()) * 31) + this.size.hashCode()) * 31) + this.delay;
    }

    public String toString() {
        String str = this.f69785id;
        String str2 = this.lan;
        String str3 = this.lanName;
        String str4 = this.url;
        String str5 = this.size;
        int i11 = this.delay;
        return "ExtCaption(id=" + str + ", lan=" + str2 + ", lanName=" + str3 + ", url=" + str4 + ", size=" + str5 + ", delay=" + i11 + ")";
    }
}
