package com.transsion.memberapi;

import androidx.annotation.Keep;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/transsion/memberapi/MemberTaskInviteRewards;", "Ljava/io/Serializable;", "lastId", "", "list", "", "Lcom/transsion/memberapi/MemberTaskItemInvite;", "<init>", "(ILjava/util/List;)V", "getLastId", "()I", "getList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MemberTaskInviteRewards implements Serializable {
    private final int lastId;
    private final List<MemberTaskItemInvite> list;

    public MemberTaskInviteRewards() {
        this(0, (List) null, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ MemberTaskInviteRewards copy$default(MemberTaskInviteRewards memberTaskInviteRewards, int i11, List<MemberTaskItemInvite> list2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = memberTaskInviteRewards.lastId;
        }
        if ((i12 & 2) != 0) {
            list2 = memberTaskInviteRewards.list;
        }
        return memberTaskInviteRewards.copy(i11, list2);
    }

    public final int component1() {
        return this.lastId;
    }

    public final List<MemberTaskItemInvite> component2() {
        return this.list;
    }

    public final MemberTaskInviteRewards copy(int i11, List<MemberTaskItemInvite> list2) {
        return new MemberTaskInviteRewards(i11, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemberTaskInviteRewards)) {
            return false;
        }
        MemberTaskInviteRewards memberTaskInviteRewards = (MemberTaskInviteRewards) obj;
        if (this.lastId == memberTaskInviteRewards.lastId && Intrinsics.c(this.list, memberTaskInviteRewards.list)) {
            return true;
        }
        return false;
    }

    public final int getLastId() {
        return this.lastId;
    }

    public final List<MemberTaskItemInvite> getList() {
        return this.list;
    }

    public int hashCode() {
        int i11;
        int i12 = this.lastId * 31;
        List<MemberTaskItemInvite> list2 = this.list;
        if (list2 == null) {
            i11 = 0;
        } else {
            i11 = list2.hashCode();
        }
        return i12 + i11;
    }

    public String toString() {
        int i11 = this.lastId;
        List<MemberTaskItemInvite> list2 = this.list;
        return "MemberTaskInviteRewards(lastId=" + i11 + ", list=" + list2 + ")";
    }

    public MemberTaskInviteRewards(int i11, List<MemberTaskItemInvite> list2) {
        this.lastId = i11;
        this.list = list2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MemberTaskInviteRewards(int i11, List list2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? -1 : i11, (i12 & 2) != 0 ? null : list2);
    }
}
