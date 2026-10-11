package com.transsion.home.bean;

import androidx.annotation.Keep;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.RoomItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BC\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003JE\u0010\u001f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0006HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006&"}, d2 = {"Lcom/transsion/home/bean/RoomEntranceResponse;", "", "groups", "", "Lcom/transsion/moviedetailapi/bean/RoomItem;", "title", "", "posts", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "pager", "Lcom/transsion/moviedetailapi/bean/Pager;", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lcom/transsion/moviedetailapi/bean/Pager;)V", "getGroups", "()Ljava/util/List;", "setGroups", "(Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getPosts", "setPosts", "getPager", "()Lcom/transsion/moviedetailapi/bean/Pager;", "setPager", "(Lcom/transsion/moviedetailapi/bean/Pager;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class RoomEntranceResponse {
    public static final int $stable = 8;
    private List<RoomItem> groups;
    private Pager pager;
    private List<PostSubjectItem> posts;
    private String title;

    public RoomEntranceResponse() {
        this((List) null, (String) null, (List) null, (Pager) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ RoomEntranceResponse copy$default(RoomEntranceResponse roomEntranceResponse, List<RoomItem> list, String str, List<PostSubjectItem> list2, Pager pager2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = roomEntranceResponse.groups;
        }
        if ((i11 & 2) != 0) {
            str = roomEntranceResponse.title;
        }
        if ((i11 & 4) != 0) {
            list2 = roomEntranceResponse.posts;
        }
        if ((i11 & 8) != 0) {
            pager2 = roomEntranceResponse.pager;
        }
        return roomEntranceResponse.copy(list, str, list2, pager2);
    }

    public final List<RoomItem> component1() {
        return this.groups;
    }

    public final String component2() {
        return this.title;
    }

    public final List<PostSubjectItem> component3() {
        return this.posts;
    }

    public final Pager component4() {
        return this.pager;
    }

    public final RoomEntranceResponse copy(List<RoomItem> list, String str, List<PostSubjectItem> list2, Pager pager2) {
        return new RoomEntranceResponse(list, str, list2, pager2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoomEntranceResponse)) {
            return false;
        }
        RoomEntranceResponse roomEntranceResponse = (RoomEntranceResponse) obj;
        if (Intrinsics.c(this.groups, roomEntranceResponse.groups) && Intrinsics.c(this.title, roomEntranceResponse.title) && Intrinsics.c(this.posts, roomEntranceResponse.posts) && Intrinsics.c(this.pager, roomEntranceResponse.pager)) {
            return true;
        }
        return false;
    }

    public final List<RoomItem> getGroups() {
        return this.groups;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public final List<PostSubjectItem> getPosts() {
        return this.posts;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        List<RoomItem> list = this.groups;
        int i14 = 0;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        int i15 = i11 * 31;
        String str = this.title;
        if (str == null) {
            i12 = 0;
        } else {
            i12 = str.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        List<PostSubjectItem> list2 = this.posts;
        if (list2 == null) {
            i13 = 0;
        } else {
            i13 = list2.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        Pager pager2 = this.pager;
        if (pager2 != null) {
            i14 = pager2.hashCode();
        }
        return i17 + i14;
    }

    public final void setGroups(List<RoomItem> list) {
        this.groups = list;
    }

    public final void setPager(Pager pager2) {
        this.pager = pager2;
    }

    public final void setPosts(List<PostSubjectItem> list) {
        this.posts = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        List<RoomItem> list = this.groups;
        String str = this.title;
        List<PostSubjectItem> list2 = this.posts;
        Pager pager2 = this.pager;
        return "RoomEntranceResponse(groups=" + list + ", title=" + str + ", posts=" + list2 + ", pager=" + pager2 + ")";
    }

    public RoomEntranceResponse(List<RoomItem> list, String str, List<PostSubjectItem> list2, Pager pager2) {
        this.groups = list;
        this.title = str;
        this.posts = list2;
        this.pager = pager2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RoomEntranceResponse(List list, String str, List list2, Pager pager2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : list2, (i11 & 8) != 0 ? null : pager2);
    }
}
