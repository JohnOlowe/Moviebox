package com.transsion.usercenter.profile.bean;

import androidx.annotation.Keep;
import com.cloud.tmc.integration.permission.PermissionConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J*\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/transsion/usercenter/profile/bean/Group;", "Ljava/io/Serializable;", "count", "", "groups", "", "Lcom/transsion/usercenter/profile/bean/GroupAvatar;", "<init>", "(Ljava/lang/Integer;Ljava/util/List;)V", "getCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getGroups", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/util/List;)Lcom/transsion/usercenter/profile/bean/Group;", "equals", "", "other", "", "hashCode", "toString", "", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class Group implements Serializable {
    private final Integer count;
    private final List<GroupAvatar> groups;

    public Group() {
        this((Integer) null, (List) null, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ Group copy$default(Group group, Integer num, List<GroupAvatar> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = group.count;
        }
        if ((i11 & 2) != 0) {
            list = group.groups;
        }
        return group.copy(num, list);
    }

    public final Integer component1() {
        return this.count;
    }

    public final List<GroupAvatar> component2() {
        return this.groups;
    }

    public final Group copy(Integer num, List<GroupAvatar> list) {
        Intrinsics.h(list, PermissionConfig.GROUPS);
        return new Group(num, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Group)) {
            return false;
        }
        Group group = (Group) obj;
        if (Intrinsics.c(this.count, group.count) && Intrinsics.c(this.groups, group.groups)) {
            return true;
        }
        return false;
    }

    public final Integer getCount() {
        return this.count;
    }

    public final List<GroupAvatar> getGroups() {
        return this.groups;
    }

    public int hashCode() {
        int i11;
        Integer num = this.count;
        if (num == null) {
            i11 = 0;
        } else {
            i11 = num.hashCode();
        }
        return (i11 * 31) + this.groups.hashCode();
    }

    public String toString() {
        Integer num = this.count;
        List<GroupAvatar> list = this.groups;
        return "Group(count=" + num + ", groups=" + list + ")";
    }

    public Group(Integer num, List<GroupAvatar> list) {
        Intrinsics.h(list, PermissionConfig.GROUPS);
        this.count = num;
        this.groups = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Group(Integer num, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : num, (i11 & 2) != 0 ? new ArrayList() : list);
    }
}
