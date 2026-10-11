package com.transsion.search.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/transsion/search/bean/AccurateSubject;", "Ljava/io/Serializable;", "subject", "Lcom/transsion/search/bean/SearchSubject;", "seasons", "", "Lcom/transsion/search/bean/Season;", "<init>", "(Lcom/transsion/search/bean/SearchSubject;Ljava/util/List;)V", "getSubject", "()Lcom/transsion/search/bean/SearchSubject;", "getSeasons", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class AccurateSubject implements Serializable {
    @SerializedName("seasons")
    private final List<Season> seasons;
    @SerializedName("subject")
    private final SearchSubject subject;

    public AccurateSubject(SearchSubject searchSubject, List<Season> list) {
        this.subject = searchSubject;
        this.seasons = list;
    }

    public static /* synthetic */ AccurateSubject copy$default(AccurateSubject accurateSubject, SearchSubject searchSubject, List<Season> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            searchSubject = accurateSubject.subject;
        }
        if ((i11 & 2) != 0) {
            list = accurateSubject.seasons;
        }
        return accurateSubject.copy(searchSubject, list);
    }

    public final SearchSubject component1() {
        return this.subject;
    }

    public final List<Season> component2() {
        return this.seasons;
    }

    public final AccurateSubject copy(SearchSubject searchSubject, List<Season> list) {
        return new AccurateSubject(searchSubject, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccurateSubject)) {
            return false;
        }
        AccurateSubject accurateSubject = (AccurateSubject) obj;
        if (Intrinsics.c(this.subject, accurateSubject.subject) && Intrinsics.c(this.seasons, accurateSubject.seasons)) {
            return true;
        }
        return false;
    }

    public final List<Season> getSeasons() {
        return this.seasons;
    }

    public final SearchSubject getSubject() {
        return this.subject;
    }

    public int hashCode() {
        int i11;
        SearchSubject searchSubject = this.subject;
        int i12 = 0;
        if (searchSubject == null) {
            i11 = 0;
        } else {
            i11 = searchSubject.hashCode();
        }
        int i13 = i11 * 31;
        List<Season> list = this.seasons;
        if (list != null) {
            i12 = list.hashCode();
        }
        return i13 + i12;
    }

    public String toString() {
        SearchSubject searchSubject = this.subject;
        List<Season> list = this.seasons;
        return "AccurateSubject(subject=" + searchSubject + ", seasons=" + list + ")";
    }
}
