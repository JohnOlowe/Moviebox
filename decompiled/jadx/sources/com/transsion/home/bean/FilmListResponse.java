package com.transsion.home.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.transsion.moviedetailapi.bean.Pager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/transsion/home/bean/FilmListResponse;", "", "desc", "", "items", "", "Lcom/transsion/home/bean/UgcGenreTopRespGenreItem;", "pager", "Lcom/transsion/moviedetailapi/bean/Pager;", "ops", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/transsion/moviedetailapi/bean/Pager;Ljava/lang/String;)V", "getDesc", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "getPager", "()Lcom/transsion/moviedetailapi/bean/Pager;", "getOps", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class FilmListResponse {
    public static final int $stable = 8;
    @SerializedName("desc")
    private final String desc;
    @SerializedName("list")
    private final List<UgcGenreTopRespGenreItem> items;
    @SerializedName("ops")
    private final String ops;
    @SerializedName("pager")
    private final Pager pager;

    public FilmListResponse() {
        this((String) null, (List) null, (Pager) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ FilmListResponse copy$default(FilmListResponse filmListResponse, String str, List<UgcGenreTopRespGenreItem> list, Pager pager2, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = filmListResponse.desc;
        }
        if ((i11 & 2) != 0) {
            list = filmListResponse.items;
        }
        if ((i11 & 4) != 0) {
            pager2 = filmListResponse.pager;
        }
        if ((i11 & 8) != 0) {
            str2 = filmListResponse.ops;
        }
        return filmListResponse.copy(str, list, pager2, str2);
    }

    public final String component1() {
        return this.desc;
    }

    public final List<UgcGenreTopRespGenreItem> component2() {
        return this.items;
    }

    public final Pager component3() {
        return this.pager;
    }

    public final String component4() {
        return this.ops;
    }

    public final FilmListResponse copy(String str, List<UgcGenreTopRespGenreItem> list, Pager pager2, String str2) {
        return new FilmListResponse(str, list, pager2, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FilmListResponse)) {
            return false;
        }
        FilmListResponse filmListResponse = (FilmListResponse) obj;
        if (Intrinsics.c(this.desc, filmListResponse.desc) && Intrinsics.c(this.items, filmListResponse.items) && Intrinsics.c(this.pager, filmListResponse.pager) && Intrinsics.c(this.ops, filmListResponse.ops)) {
            return true;
        }
        return false;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final List<UgcGenreTopRespGenreItem> getItems() {
        return this.items;
    }

    public final String getOps() {
        return this.ops;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        String str = this.desc;
        int i14 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i15 = i11 * 31;
        List<UgcGenreTopRespGenreItem> list = this.items;
        if (list == null) {
            i12 = 0;
        } else {
            i12 = list.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        Pager pager2 = this.pager;
        if (pager2 == null) {
            i13 = 0;
        } else {
            i13 = pager2.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        String str2 = this.ops;
        if (str2 != null) {
            i14 = str2.hashCode();
        }
        return i17 + i14;
    }

    public String toString() {
        String str = this.desc;
        List<UgcGenreTopRespGenreItem> list = this.items;
        Pager pager2 = this.pager;
        String str2 = this.ops;
        return "FilmListResponse(desc=" + str + ", items=" + list + ", pager=" + pager2 + ", ops=" + str2 + ")";
    }

    public FilmListResponse(String str, List<UgcGenreTopRespGenreItem> list, Pager pager2, String str2) {
        this.desc = str;
        this.items = list;
        this.pager = pager2;
        this.ops = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FilmListResponse(String str, List list, Pager pager2, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : list, (i11 & 4) != 0 ? null : pager2, (i11 & 8) != 0 ? null : str2);
    }
}
