/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import com.transsion.usercenter.profile.bean.BlockInfo;
import com.transsion.usercenter.profile.bean.FissionState;
import com.transsion.usercenter.profile.bean.Group;
import com.transsion.usercenter.profile.bean.GroupAvatar;
import com.transsion.usercenter.profile.bean.Subject;
import com.transsnet.loginapi.bean.UserInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class ProfileInfo
implements Serializable {
    private final BlockInfo blockInfo;
    private FissionState fissionState;
    private final Group myGroup;
    private final Subject mySubject;
    private final UserInfo userInfo;

    public ProfileInfo(UserInfo userInfo, Group group, Subject subject, BlockInfo blockInfo) {
        Intrinsics.h(userInfo, "userInfo");
        Intrinsics.h(subject, "mySubject");
        Intrinsics.h(blockInfo, "blockInfo");
        this.userInfo = userInfo;
        this.myGroup = group;
        this.mySubject = subject;
        this.blockInfo = blockInfo;
    }

    public static /* synthetic */ ProfileInfo copy$default(ProfileInfo profileInfo, UserInfo userInfo, Group group, Subject subject, BlockInfo blockInfo, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            userInfo = profileInfo.userInfo;
        }
        if ((n9 = n8 & 2) != 0) {
            group = profileInfo.myGroup;
        }
        if ((n9 = n8 & 4) != 0) {
            subject = profileInfo.mySubject;
        }
        if ((n8 &= 8) != 0) {
            blockInfo = profileInfo.blockInfo;
        }
        return profileInfo.copy(userInfo, group, subject, blockInfo);
    }

    public final UserInfo component1() {
        return this.userInfo;
    }

    public final Group component2() {
        return this.myGroup;
    }

    public final Subject component3() {
        return this.mySubject;
    }

    public final BlockInfo component4() {
        return this.blockInfo;
    }

    public final ProfileInfo copy(UserInfo userInfo, Group group, Subject subject, BlockInfo blockInfo) {
        Intrinsics.h(userInfo, "userInfo");
        Intrinsics.h(subject, "mySubject");
        Intrinsics.h(blockInfo, "blockInfo");
        ProfileInfo profileInfo = new ProfileInfo(userInfo, group, subject, blockInfo);
        return profileInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ProfileInfo;
        if (!bl2) {
            return false;
        }
        object = (ProfileInfo)object;
        Serializable serializable = this.userInfo;
        Serializable serializable2 = ((ProfileInfo)object).userInfo;
        bl2 = Intrinsics.c(serializable, serializable2);
        if (!bl2) {
            return false;
        }
        serializable = this.myGroup;
        serializable2 = ((ProfileInfo)object).myGroup;
        bl2 = Intrinsics.c(serializable, serializable2);
        if (!bl2) {
            return false;
        }
        serializable = this.mySubject;
        serializable2 = ((ProfileInfo)object).mySubject;
        bl2 = Intrinsics.c(serializable, serializable2);
        if (!bl2) {
            return false;
        }
        serializable = this.blockInfo;
        object = ((ProfileInfo)object).blockInfo;
        boolean bl3 = Intrinsics.c(serializable, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final BlockInfo getBlockInfo() {
        return this.blockInfo;
    }

    public final FissionState getFissionState() {
        return this.fissionState;
    }

    public final Group getMyGroup() {
        return this.myGroup;
    }

    public final String getMyGroupIconByIndex(int n8) {
        GroupAvatar groupAvatar;
        int n9;
        Object object = this.myGroup;
        if (object != null && (object = ((Group)object).getGroups()) != null) {
            n9 = object.size();
        } else {
            n9 = 0;
            object = null;
        }
        String string2 = null;
        if (n8 < n9 && (object = this.myGroup) != null && (object = ((Group)object).getGroups()) != null && (groupAvatar = (GroupAvatar)object.get(n8)) != null) {
            string2 = groupAvatar.getAvatar();
        }
        return string2;
    }

    public final Subject getMySubject() {
        return this.mySubject;
    }

    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public int hashCode() {
        int n8;
        UserInfo userInfo = this.userInfo;
        int n9 = userInfo.hashCode() * 31;
        Group group = this.myGroup;
        if (group == null) {
            n8 = 0;
            group = null;
        } else {
            n8 = group.hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = this.mySubject.hashCode();
        n9 = (n9 + n8) * 31;
        n8 = this.blockInfo.hashCode();
        return n9 + n8;
    }

    public final boolean isVisitor() {
        UserInfo userInfo = this.userInfo;
        int n8 = userInfo.getUserType();
        if (!n8) {
            n8 = 1;
        } else {
            n8 = 0;
            userInfo = null;
        }
        return n8 != 0;
    }

    public final void setFissionState(FissionState fissionState) {
        this.fissionState = fissionState;
    }

    public String toString() {
        UserInfo userInfo = this.userInfo;
        Group group = this.myGroup;
        Subject subject = this.mySubject;
        BlockInfo blockInfo = this.blockInfo;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ProfileInfo(userInfo=");
        stringBuilder.append(userInfo);
        stringBuilder.append(", myGroup=");
        stringBuilder.append(group);
        stringBuilder.append(", mySubject=");
        stringBuilder.append(subject);
        stringBuilder.append(", blockInfo=");
        stringBuilder.append(blockInfo);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

