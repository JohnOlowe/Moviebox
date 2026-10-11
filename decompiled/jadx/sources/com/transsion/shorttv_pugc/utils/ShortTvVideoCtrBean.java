package com.transsion.shorttv_pugc.utils;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/transsion/shorttv_pugc/utils/ShortTvVideoCtrBean;", "Ljava/io/Serializable;", "content", "", "name", "", "<init>", "(FLjava/lang/String;)V", "getContent", "()F", "getName", "()Ljava/lang/String;", "isSelect", "", "()Z", "setSelect", "(Z)V", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ShortTvVideoCtrBean implements Serializable {
    private final float content;
    private boolean isSelect;
    private final String name;

    public ShortTvVideoCtrBean(float f11, String str) {
        Intrinsics.h(str, "name");
        this.content = f11;
        this.name = str;
    }

    public static /* synthetic */ ShortTvVideoCtrBean copy$default(ShortTvVideoCtrBean shortTvVideoCtrBean, float f11, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = shortTvVideoCtrBean.content;
        }
        if ((i11 & 2) != 0) {
            str = shortTvVideoCtrBean.name;
        }
        return shortTvVideoCtrBean.copy(f11, str);
    }

    public final float component1() {
        return this.content;
    }

    public final String component2() {
        return this.name;
    }

    public final ShortTvVideoCtrBean copy(float f11, String str) {
        Intrinsics.h(str, "name");
        return new ShortTvVideoCtrBean(f11, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortTvVideoCtrBean)) {
            return false;
        }
        ShortTvVideoCtrBean shortTvVideoCtrBean = (ShortTvVideoCtrBean) obj;
        if (Float.compare(this.content, shortTvVideoCtrBean.content) == 0 && Intrinsics.c(this.name, shortTvVideoCtrBean.name)) {
            return true;
        }
        return false;
    }

    public final float getContent() {
        return this.content;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (Float.floatToIntBits(this.content) * 31) + this.name.hashCode();
    }

    public final boolean isSelect() {
        return this.isSelect;
    }

    public final void setSelect(boolean z10) {
        this.isSelect = z10;
    }

    public String toString() {
        float f11 = this.content;
        String str = this.name;
        return "ShortTvVideoCtrBean(content=" + f11 + ", name=" + str + ")";
    }
}
