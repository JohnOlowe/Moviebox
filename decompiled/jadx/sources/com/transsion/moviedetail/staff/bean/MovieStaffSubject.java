package com.transsion.moviedetail.staff.bean;

import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.LayoutStyle;
import com.transsion.moviedetailapi.bean.PlayUrl;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.SubjectDl;
import com.transsion.moviedetailapi.bean.SubjectGameInfo;
import com.transsion.moviedetailapi.bean.Trailer;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n6.a;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\b\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0011\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/transsion/moviedetail/staff/bean/MovieStaffSubject;", "Lcom/transsion/moviedetailapi/bean/Subject;", "Ln6/a;", "Ljava/io/Serializable;", "", "itemType", "<init>", "(I)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "component1", "copy", "(I)Lcom/transsion/moviedetail/staff/bean/MovieStaffSubject;", "", "toString", "()Ljava/lang/String;", "I", "getItemType", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MovieStaffSubject extends Subject implements a, Serializable {
    private final int itemType;

    public MovieStaffSubject() {
        this(0, 1, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ MovieStaffSubject copy$default(MovieStaffSubject movieStaffSubject, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = movieStaffSubject.itemType;
        }
        return movieStaffSubject.copy(i11);
    }

    public final int component1() {
        return this.itemType;
    }

    public final MovieStaffSubject copy(int i11) {
        return new MovieStaffSubject(i11);
    }

    public boolean equals(Object obj) {
        String subjectId;
        if (!(obj instanceof MovieStaffSubject) || !Intrinsics.c(((MovieStaffSubject) obj).getSubjectId(), getSubjectId()) || (subjectId = getSubjectId()) == null || subjectId.length() == 0) {
            return false;
        }
        return true;
    }

    public int getItemType() {
        return this.itemType;
    }

    public int hashCode() {
        String subjectId = getSubjectId();
        if (subjectId != null) {
            return subjectId.hashCode();
        }
        return super.hashCode();
    }

    public String toString() {
        int i11 = this.itemType;
        return "MovieStaffSubject(itemType=" + i11 + ")";
    }

    public MovieStaffSubject(int i11) {
        super((String) null, (Integer) null, (String) null, (String) null, (Cover) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, (String) null, (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (SubjectGameInfo) null, (String) null, (List) null, (String) null, (String) null, 0, (Long) null, (Integer) null, (LayoutStyle) null, (PlayUrl) null, (Boolean) null, (VipInfo) null, -1, 134217727, (DefaultConstructorMarker) null);
        this.itemType = i11;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MovieStaffSubject(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 1 : i11);
    }
}
