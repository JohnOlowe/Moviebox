package com.transsion.shorttv._channel.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/transsion/shorttv/_channel/model/ShortTvLayoutStyle;", "Ljava/io/Serializable;", "colNum", "", "shape", "", "<init>", "(ILjava/lang/String;)V", "getColNum", "()I", "getShape", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvLayoutStyle implements Serializable {
    @SerializedName("colNum")
    private final int colNum;
    @SerializedName("shape")
    private final String shape;

    public ShortTvLayoutStyle(int i11, String str) {
        Intrinsics.h(str, "shape");
        this.colNum = i11;
        this.shape = str;
    }

    public static /* synthetic */ ShortTvLayoutStyle copy$default(ShortTvLayoutStyle shortTvLayoutStyle, int i11, String str, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = shortTvLayoutStyle.colNum;
        }
        if ((i12 & 2) != 0) {
            str = shortTvLayoutStyle.shape;
        }
        return shortTvLayoutStyle.copy(i11, str);
    }

    public final int component1() {
        return this.colNum;
    }

    public final String component2() {
        return this.shape;
    }

    public final ShortTvLayoutStyle copy(int i11, String str) {
        Intrinsics.h(str, "shape");
        return new ShortTvLayoutStyle(i11, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortTvLayoutStyle)) {
            return false;
        }
        ShortTvLayoutStyle shortTvLayoutStyle = (ShortTvLayoutStyle) obj;
        if (this.colNum == shortTvLayoutStyle.colNum && Intrinsics.c(this.shape, shortTvLayoutStyle.shape)) {
            return true;
        }
        return false;
    }

    public final int getColNum() {
        return this.colNum;
    }

    public final String getShape() {
        return this.shape;
    }

    public int hashCode() {
        return (this.colNum * 31) + this.shape.hashCode();
    }

    public String toString() {
        int i11 = this.colNum;
        String str = this.shape;
        return "ShortTvLayoutStyle(colNum=" + i11 + ", shape=" + str + ")";
    }
}
