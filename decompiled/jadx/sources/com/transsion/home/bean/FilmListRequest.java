package com.transsion.home.bean;

import androidx.annotation.Keep;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/transsion/home/bean/FilmListRequest;", "", "type", "", "page", "", "perPage", "<init>", "(Ljava/lang/String;II)V", "getType", "()Ljava/lang/String;", "getPage", "()I", "getPerPage", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class FilmListRequest {
    public static final int $stable = 0;
    @SerializedName("page")
    private final int page;
    @SerializedName("perPage")
    private final int perPage;
    @SerializedName("type")
    private final String type;

    public FilmListRequest(String str, int i11, int i12) {
        Intrinsics.h(str, NativeComponentConstants.KEY_COMPONENT_TYPE);
        this.type = str;
        this.page = i11;
        this.perPage = i12;
    }

    public static /* synthetic */ FilmListRequest copy$default(FilmListRequest filmListRequest, String str, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = filmListRequest.type;
        }
        if ((i13 & 2) != 0) {
            i11 = filmListRequest.page;
        }
        if ((i13 & 4) != 0) {
            i12 = filmListRequest.perPage;
        }
        return filmListRequest.copy(str, i11, i12);
    }

    public final String component1() {
        return this.type;
    }

    public final int component2() {
        return this.page;
    }

    public final int component3() {
        return this.perPage;
    }

    public final FilmListRequest copy(String str, int i11, int i12) {
        Intrinsics.h(str, NativeComponentConstants.KEY_COMPONENT_TYPE);
        return new FilmListRequest(str, i11, i12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FilmListRequest)) {
            return false;
        }
        FilmListRequest filmListRequest = (FilmListRequest) obj;
        if (Intrinsics.c(this.type, filmListRequest.type) && this.page == filmListRequest.page && this.perPage == filmListRequest.perPage) {
            return true;
        }
        return false;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getPerPage() {
        return this.perPage;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + this.page) * 31) + this.perPage;
    }

    public String toString() {
        String str = this.type;
        int i11 = this.page;
        int i12 = this.perPage;
        return "FilmListRequest(type=" + str + ", page=" + i11 + ", perPage=" + i12 + ")";
    }
}
