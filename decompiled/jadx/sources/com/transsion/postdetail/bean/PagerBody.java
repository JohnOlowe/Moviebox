package com.transsion.postdetail.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ&\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/transsion/postdetail/bean/PagerBody;", "Ljava/io/Serializable;", "page", "", "perPage", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getPage", "()Ljava/lang/String;", "setPage", "(Ljava/lang/String;)V", "getPerPage", "()Ljava/lang/Integer;", "setPerPage", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/transsion/postdetail/bean/PagerBody;", "equals", "", "other", "", "hashCode", "toString", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PagerBody implements Serializable {
    @SerializedName("page")
    private String page;
    @SerializedName("perPage")
    private Integer perPage;

    public PagerBody(String str, Integer num) {
        this.page = str;
        this.perPage = num;
    }

    public static /* synthetic */ PagerBody copy$default(PagerBody pagerBody, String str, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = pagerBody.page;
        }
        if ((i11 & 2) != 0) {
            num = pagerBody.perPage;
        }
        return pagerBody.copy(str, num);
    }

    public final String component1() {
        return this.page;
    }

    public final Integer component2() {
        return this.perPage;
    }

    public final PagerBody copy(String str, Integer num) {
        return new PagerBody(str, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PagerBody)) {
            return false;
        }
        PagerBody pagerBody = (PagerBody) obj;
        if (Intrinsics.c(this.page, pagerBody.page) && Intrinsics.c(this.perPage, pagerBody.perPage)) {
            return true;
        }
        return false;
    }

    public final String getPage() {
        return this.page;
    }

    public final Integer getPerPage() {
        return this.perPage;
    }

    public int hashCode() {
        int i11;
        String str = this.page;
        int i12 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i13 = i11 * 31;
        Integer num = this.perPage;
        if (num != null) {
            i12 = num.hashCode();
        }
        return i13 + i12;
    }

    public final void setPage(String str) {
        this.page = str;
    }

    public final void setPerPage(Integer num) {
        this.perPage = num;
    }

    public String toString() {
        String str = this.page;
        Integer num = this.perPage;
        return "PagerBody(page=" + str + ", perPage=" + num + ")";
    }
}
