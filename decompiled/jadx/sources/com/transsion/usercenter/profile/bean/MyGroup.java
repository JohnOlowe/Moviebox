package com.transsion.usercenter.profile.bean;

import androidx.annotation.Keep;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/transsion/usercenter/profile/bean/MyGroup;", "Ljava/io/Serializable;", "count", "", "groups", "", "", "<init>", "(ILjava/util/List;)V", "getCount", "()I", "setCount", "(I)V", "getGroups", "()Ljava/util/List;", "setGroups", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MyGroup implements Serializable {
    private int count;
    private List<String> groups;

    public MyGroup(int i11, List<String> list) {
        this.count = i11;
        this.groups = list;
    }

    public static /* synthetic */ MyGroup copy$default(MyGroup myGroup, int i11, List<String> list, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = myGroup.count;
        }
        if ((i12 & 2) != 0) {
            list = myGroup.groups;
        }
        return myGroup.copy(i11, list);
    }

    public final int component1() {
        return this.count;
    }

    public final List<String> component2() {
        return this.groups;
    }

    public final MyGroup copy(int i11, List<String> list) {
        return new MyGroup(i11, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MyGroup)) {
            return false;
        }
        MyGroup myGroup = (MyGroup) obj;
        if (this.count == myGroup.count && Intrinsics.c(this.groups, myGroup.groups)) {
            return true;
        }
        return false;
    }

    public final int getCount() {
        return this.count;
    }

    public final List<String> getGroups() {
        return this.groups;
    }

    public int hashCode() {
        int i11;
        int i12 = this.count * 31;
        List<String> list = this.groups;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        return i12 + i11;
    }

    public final void setCount(int i11) {
        this.count = i11;
    }

    public final void setGroups(List<String> list) {
        this.groups = list;
    }

    public String toString() {
        int i11 = this.count;
        List<String> list = this.groups;
        return "MyGroup(count=" + i11 + ", groups=" + list + ")";
    }
}
