/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import com.transsion.memberapi.MemberTaskItem$a;
import com.transsion.memberapi.MemberTaskRewardInfo;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MemberTaskItem
implements Serializable {
    public static final MemberTaskItem$a Companion;
    public static final int TASK_GROUP_TYPE_DAILY = 1;
    public static final int TASK_GROUP_TYPE_DURATION = 2;
    public static final int TASK_GROUP_TYPE_RESIDENT = 0;
    public static final int TASK_STATUS_END = 3;
    public static final int TASK_SUB_TYPE_CHECK_IN = 8;
    public static final int TASK_SUB_TYPE_INVITE_USER = 2;
    private final String buttonName;
    private List checkInList;
    private final Integer durationCondition;
    private final Object groupInfo;
    private final String groupName;
    private final String groupUrl;
    private final String icon;
    private List inviteList;
    private final Integer jumpType;
    private final String jumpUrl;
    private Integer lastId;
    private Integer progress;
    private final Integer rewardAmount;
    private MemberTaskRewardInfo rewardInfo;
    private final Integer rewardType;
    private Integer status;
    private final String subTitle;
    private final String taskId;
    private final Integer taskSubType;
    private final Integer taskType;
    private final Integer timeInterval;
    private final Integer timesCondition;
    private final String title;
    private Integer totalProgress;

    static {
        MemberTaskItem$a memberTaskItem$a;
        Companion = memberTaskItem$a = new MemberTaskItem$a(null);
    }

    public MemberTaskItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0xFFFFFF, null);
    }

    public MemberTaskItem(String string2, Integer n8, Integer n9, Integer n10, Integer n11, String string3, String string4, Integer n12, String string5, Integer n13, Integer n14, Integer n15, List list2, List list3, MemberTaskRewardInfo memberTaskRewardInfo, Integer n16, Integer n17, String string6, String string7, Integer n18, Integer n19, String string8, String string9, Object object) {
        this.taskId = string2;
        this.taskType = n8;
        this.taskSubType = n9;
        this.durationCondition = n10;
        this.timesCondition = n11;
        this.title = string3;
        this.subTitle = string4;
        this.jumpType = n12;
        this.jumpUrl = string5;
        this.progress = n13;
        this.totalProgress = n14;
        this.status = n15;
        this.inviteList = list2;
        this.checkInList = list3;
        this.rewardInfo = memberTaskRewardInfo;
        this.rewardType = n16;
        this.rewardAmount = n17;
        this.buttonName = string6;
        this.icon = string7;
        this.timeInterval = n18;
        this.lastId = n19;
        this.groupName = string8;
        this.groupUrl = string9;
        this.groupInfo = object;
    }

    public /* synthetic */ MemberTaskItem(String object, Integer object2, Integer n8, Integer n9, Integer n10, String object3, String string2, Integer object4, String object5, Integer object6, Integer n11, Integer n12, List object7, List list2, MemberTaskRewardInfo object8, Integer serializable, Integer n13, String object9, String string3, Integer object10, Integer n14, String object11, String string4, Object object12, int n15, DefaultConstructorMarker defaultConstructorMarker) {
        Object object13;
        String string5;
        String string6;
        Integer n16;
        Integer n17;
        String string7;
        Integer n18;
        String string8;
        List list3;
        List list4;
        String string9;
        String string10;
        String string11;
        int n19 = n15;
        int n20 = n15 & 1;
        if (n20 != 0) {
            n20 = 0;
            string11 = null;
        } else {
            string11 = object;
        }
        int n21 = n19 & 2;
        int n22 = 0;
        MemberTaskRewardInfo memberTaskRewardInfo = null;
        Object object14 = n21 != 0 ? Integer.valueOf(0) : object2;
        int n23 = n19 & 4;
        Integer n24 = n23 != 0 ? Integer.valueOf(0) : n8;
        int n25 = n19 & 8;
        Integer n26 = n25 != 0 ? Integer.valueOf(0) : n9;
        int n27 = n19 & 0x10;
        Integer n28 = n27 != 0 ? Integer.valueOf(0) : n10;
        int n29 = n19 & 0x20;
        if (n29 != 0) {
            n29 = 0;
            string10 = null;
        } else {
            string10 = object3;
        }
        int n30 = n19 & 0x40;
        if (n30 != 0) {
            n30 = 0;
            string9 = null;
        } else {
            string9 = string2;
        }
        int n31 = n19 & 0x80;
        Object object15 = n31 != 0 ? Integer.valueOf(0) : object4;
        int n32 = n19 & 0x100;
        Object object16 = n32 != 0 ? "" : object5;
        int n33 = n19 & 0x200;
        Object object17 = n33 != 0 ? Integer.valueOf(0) : object6;
        int n34 = n19 & 0x400;
        Integer n35 = n34 != 0 ? Integer.valueOf(0) : n11;
        int n36 = n19 & 0x800;
        Integer n37 = n36 != 0 ? Integer.valueOf(0) : n12;
        int n38 = n19 & 0x1000;
        if (n38 != 0) {
            n38 = 0;
            list4 = null;
        } else {
            list4 = object7;
        }
        int n39 = n19 & 0x2000;
        if (n39 != 0) {
            n39 = 0;
            list3 = null;
        } else {
            list3 = list2;
        }
        n22 = n19 & 0x4000;
        if (n22 != 0) {
            n22 = 0;
            memberTaskRewardInfo = null;
        } else {
            memberTaskRewardInfo = object8;
        }
        int n40 = n19 & 0x8000;
        if (n40 != 0) {
            n40 = 0;
            string8 = null;
            n18 = 0;
        } else {
            n40 = 0;
            string8 = null;
            n18 = serializable;
        }
        int n41 = n19 & 0x10000;
        Integer n42 = n41 != 0 ? Integer.valueOf(0) : n13;
        n40 = n19 & 0x20000;
        if (n40 != 0) {
            n40 = 0;
            string8 = null;
        } else {
            string8 = object9;
        }
        int n43 = n19 & 0x40000;
        if (n43 != 0) {
            n43 = 0;
            string7 = null;
        } else {
            string7 = string3;
        }
        int n44 = n19 & 0x80000;
        if (n44 != 0) {
            n44 = 0;
            n17 = 0;
        } else {
            n17 = object10;
        }
        int n45 = n19 & 0x100000;
        if (n45 != 0) {
            n45 = 0;
            n16 = null;
        } else {
            n16 = n14;
        }
        int n46 = n19 & 0x200000;
        if (n46 != 0) {
            n46 = 0;
            string6 = null;
        } else {
            string6 = object11;
        }
        int n47 = n19 & 0x400000;
        if (n47 != 0) {
            n47 = 0;
            string5 = null;
        } else {
            string5 = string4;
        }
        int n48 = 0x800000;
        if ((n19 &= n48) != 0) {
            n19 = 0;
            object13 = null;
        } else {
            object13 = object12;
        }
        object = this;
        object2 = string11;
        n8 = object14;
        n9 = n24;
        n10 = n26;
        object3 = n28;
        string2 = string10;
        object4 = string9;
        object5 = object15;
        object6 = object16;
        n11 = object17;
        n12 = n35;
        object7 = n37;
        list2 = list4;
        object8 = list3;
        serializable = memberTaskRewardInfo;
        n13 = n18;
        object9 = n42;
        string3 = string8;
        object10 = string7;
        n14 = n17;
        object11 = n16;
        string4 = string6;
        object12 = string5;
        this(string11, (Integer)object14, n24, n26, n28, string10, string9, (Integer)object15, (String)object16, (Integer)object17, n35, n37, list4, list3, memberTaskRewardInfo, n18, n42, string8, string7, n17, n16, string6, string5, object13);
    }

    public static /* synthetic */ MemberTaskItem copy$default(MemberTaskItem memberTaskItem, String string2, Integer n8, Integer n9, Integer n10, Integer n11, String string3, String string4, Integer n12, String string5, Integer n13, Integer n14, Integer n15, List list2, List list3, MemberTaskRewardInfo object, Integer object2, Integer object3, String object4, String object5, Integer object6, Integer object7, String object8, String object9, Object object10, int n16, Object object11) {
        MemberTaskItem memberTaskItem2 = memberTaskItem;
        int n17 = n16;
        int n18 = n16 & 1;
        String string6 = n18 != 0 ? memberTaskItem.taskId : string2;
        int n19 = n17 & 2;
        Integer n20 = n19 != 0 ? memberTaskItem2.taskType : n8;
        int n21 = n17 & 4;
        Integer n22 = n21 != 0 ? memberTaskItem2.taskSubType : n9;
        int n23 = n17 & 8;
        Integer n24 = n23 != 0 ? memberTaskItem2.durationCondition : n10;
        int n25 = n17 & 0x10;
        Integer n26 = n25 != 0 ? memberTaskItem2.timesCondition : n11;
        int n27 = n17 & 0x20;
        String string7 = n27 != 0 ? memberTaskItem2.title : string3;
        int n28 = n17 & 0x40;
        String string8 = n28 != 0 ? memberTaskItem2.subTitle : string4;
        int n29 = n17 & 0x80;
        Integer n30 = n29 != 0 ? memberTaskItem2.jumpType : n12;
        int n31 = n17 & 0x100;
        String string9 = n31 != 0 ? memberTaskItem2.jumpUrl : string5;
        int n32 = n17 & 0x200;
        Integer n33 = n32 != 0 ? memberTaskItem2.progress : n13;
        int n34 = n17 & 0x400;
        Integer n35 = n34 != 0 ? memberTaskItem2.totalProgress : n14;
        int n36 = n17 & 0x800;
        Integer n37 = n36 != 0 ? memberTaskItem2.status : n15;
        int n38 = n17 & 0x1000;
        List list4 = n38 != 0 ? memberTaskItem2.inviteList : list2;
        int n39 = n17 & 0x2000;
        Object object12 = n39 != 0 ? memberTaskItem2.checkInList : list3;
        list3 = object12;
        n39 = n17 & 0x4000;
        object12 = n39 != 0 ? memberTaskItem2.rewardInfo : object;
        int n40 = n17 & 0x8000;
        object = object12;
        object12 = n40 != 0 ? memberTaskItem2.rewardType : object2;
        n40 = n17 & 0x10000;
        object2 = object12;
        object12 = n40 != 0 ? memberTaskItem2.rewardAmount : object3;
        n40 = n17 & 0x20000;
        object3 = object12;
        object12 = n40 != 0 ? memberTaskItem2.buttonName : object4;
        n40 = n17 & 0x40000;
        object4 = object12;
        object12 = n40 != 0 ? memberTaskItem2.icon : object5;
        n40 = n17 & 0x80000;
        object5 = object12;
        object12 = n40 != 0 ? memberTaskItem2.timeInterval : object6;
        n40 = n17 & 0x100000;
        object6 = object12;
        object12 = n40 != 0 ? memberTaskItem2.lastId : object7;
        n40 = n17 & 0x200000;
        object7 = object12;
        object12 = n40 != 0 ? memberTaskItem2.groupName : object8;
        n40 = n17 & 0x400000;
        object8 = object12;
        object12 = n40 != 0 ? memberTaskItem2.groupUrl : object9;
        n40 = 0x800000;
        Object object13 = (n17 &= n40) != 0 ? memberTaskItem2.groupInfo : object10;
        string2 = string6;
        n8 = n20;
        n9 = n22;
        n10 = n24;
        n11 = n26;
        string3 = string7;
        string4 = string8;
        n12 = n30;
        string5 = string9;
        n13 = n33;
        n14 = n35;
        n15 = n37;
        list2 = list4;
        object9 = object12;
        object10 = object13;
        return memberTaskItem.copy(string6, n20, n22, n24, n26, string7, string8, n30, string9, n33, n35, n37, list4, list3, (MemberTaskRewardInfo)object, (Integer)object2, (Integer)object3, (String)object4, (String)object5, (Integer)object6, (Integer)object7, (String)object8, (String)object12, object13);
    }

    public final String component1() {
        return this.taskId;
    }

    public final Integer component10() {
        return this.progress;
    }

    public final Integer component11() {
        return this.totalProgress;
    }

    public final Integer component12() {
        return this.status;
    }

    public final List component13() {
        return this.inviteList;
    }

    public final List component14() {
        return this.checkInList;
    }

    public final MemberTaskRewardInfo component15() {
        return this.rewardInfo;
    }

    public final Integer component16() {
        return this.rewardType;
    }

    public final Integer component17() {
        return this.rewardAmount;
    }

    public final String component18() {
        return this.buttonName;
    }

    public final String component19() {
        return this.icon;
    }

    public final Integer component2() {
        return this.taskType;
    }

    public final Integer component20() {
        return this.timeInterval;
    }

    public final Integer component21() {
        return this.lastId;
    }

    public final String component22() {
        return this.groupName;
    }

    public final String component23() {
        return this.groupUrl;
    }

    public final Object component24() {
        return this.groupInfo;
    }

    public final Integer component3() {
        return this.taskSubType;
    }

    public final Integer component4() {
        return this.durationCondition;
    }

    public final Integer component5() {
        return this.timesCondition;
    }

    public final String component6() {
        return this.title;
    }

    public final String component7() {
        return this.subTitle;
    }

    public final Integer component8() {
        return this.jumpType;
    }

    public final String component9() {
        return this.jumpUrl;
    }

    public final MemberTaskItem copy(String string2, Integer n8, Integer n9, Integer n10, Integer n11, String string3, String string4, Integer n12, String string5, Integer n13, Integer n14, Integer n15, List list2, List list3, MemberTaskRewardInfo memberTaskRewardInfo, Integer n16, Integer n17, String string6, String string7, Integer n18, Integer n19, String string8, String string9, Object object) {
        MemberTaskItem memberTaskItem = new MemberTaskItem(string2, n8, n9, n10, n11, string3, string4, n12, string5, n13, n14, n15, list2, list3, memberTaskRewardInfo, n16, n17, string6, string7, n18, n19, string8, string9, object);
        return memberTaskItem;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MemberTaskItem;
        if (!bl2) {
            return false;
        }
        object = (MemberTaskItem)object;
        Object object2 = this.taskId;
        Object object3 = ((MemberTaskItem)object).taskId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.taskType;
        object3 = ((MemberTaskItem)object).taskType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.taskSubType;
        object3 = ((MemberTaskItem)object).taskSubType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.durationCondition;
        object3 = ((MemberTaskItem)object).durationCondition;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.timesCondition;
        object3 = ((MemberTaskItem)object).timesCondition;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object3 = ((MemberTaskItem)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subTitle;
        object3 = ((MemberTaskItem)object).subTitle;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.jumpType;
        object3 = ((MemberTaskItem)object).jumpType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.jumpUrl;
        object3 = ((MemberTaskItem)object).jumpUrl;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.progress;
        object3 = ((MemberTaskItem)object).progress;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.totalProgress;
        object3 = ((MemberTaskItem)object).totalProgress;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.status;
        object3 = ((MemberTaskItem)object).status;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.inviteList;
        object3 = ((MemberTaskItem)object).inviteList;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.checkInList;
        object3 = ((MemberTaskItem)object).checkInList;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.rewardInfo;
        object3 = ((MemberTaskItem)object).rewardInfo;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.rewardType;
        object3 = ((MemberTaskItem)object).rewardType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.rewardAmount;
        object3 = ((MemberTaskItem)object).rewardAmount;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.buttonName;
        object3 = ((MemberTaskItem)object).buttonName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.icon;
        object3 = ((MemberTaskItem)object).icon;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.timeInterval;
        object3 = ((MemberTaskItem)object).timeInterval;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.lastId;
        object3 = ((MemberTaskItem)object).lastId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.groupName;
        object3 = ((MemberTaskItem)object).groupName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.groupUrl;
        object3 = ((MemberTaskItem)object).groupUrl;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.groupInfo;
        object = ((MemberTaskItem)object).groupInfo;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getButtonName() {
        return this.buttonName;
    }

    public final List getCheckInList() {
        return this.checkInList;
    }

    public final Integer getDurationCondition() {
        return this.durationCondition;
    }

    public final Object getGroupInfo() {
        return this.groupInfo;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final String getGroupUrl() {
        return this.groupUrl;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final List getInviteList() {
        return this.inviteList;
    }

    public final Integer getJumpType() {
        return this.jumpType;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final Integer getLastId() {
        return this.lastId;
    }

    public final Integer getProgress() {
        return this.progress;
    }

    public final Integer getRewardAmount() {
        return this.rewardAmount;
    }

    public final MemberTaskRewardInfo getRewardInfo() {
        return this.rewardInfo;
    }

    public final Integer getRewardType() {
        return this.rewardType;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final Integer getTaskSubType() {
        return this.taskSubType;
    }

    public final Integer getTaskType() {
        return this.taskType;
    }

    public final Integer getTimeInterval() {
        return this.timeInterval;
    }

    public final Integer getTimesCondition() {
        return this.timesCondition;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getTotalProgress() {
        return this.totalProgress;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.taskId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.taskType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.taskSubType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.durationCondition;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.timesCondition;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.title;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.subTitle;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.jumpType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.jumpUrl;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.progress;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.totalProgress;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.status;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.inviteList;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.checkInList;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.rewardInfo;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((MemberTaskRewardInfo)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.rewardType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.rewardAmount;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.buttonName;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.icon;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.timeInterval;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.lastId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.groupName;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.groupUrl;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.groupInfo;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final boolean isClaimCompleted() {
        int n8;
        int n9;
        Integer n10 = this.status;
        if (n10 != null && (n9 = n10.intValue()) == (n8 = 3)) {
            n9 = 1;
        } else {
            n9 = 0;
            n10 = null;
        }
        return n9 != 0;
    }

    public final void setCheckInList(List list2) {
        this.checkInList = list2;
    }

    public final void setInviteList(List list2) {
        this.inviteList = list2;
    }

    public final void setLastId(Integer n8) {
        this.lastId = n8;
    }

    public final void setProgress(Integer n8) {
        this.progress = n8;
    }

    public final void setRewardInfo(MemberTaskRewardInfo memberTaskRewardInfo) {
        this.rewardInfo = memberTaskRewardInfo;
    }

    public final void setStatus(Integer n8) {
        this.status = n8;
    }

    public final void setTotalProgress(Integer n8) {
        this.totalProgress = n8;
    }

    public String toString() {
        Serializable serializable = this;
        Object object = this.taskId;
        Integer n8 = this.taskType;
        Integer n9 = this.taskSubType;
        Integer n10 = this.durationCondition;
        Integer n11 = this.timesCondition;
        String string2 = this.title;
        String string3 = this.subTitle;
        Integer n12 = this.jumpType;
        String string4 = this.jumpUrl;
        Integer n13 = this.progress;
        Integer n14 = this.totalProgress;
        Integer n15 = this.status;
        List list2 = this.inviteList;
        List list3 = this.checkInList;
        MemberTaskRewardInfo memberTaskRewardInfo = this.rewardInfo;
        Integer n16 = this.rewardType;
        Integer n17 = this.rewardAmount;
        String string5 = this.buttonName;
        String string6 = this.icon;
        Integer n18 = this.timeInterval;
        Integer n19 = this.lastId;
        String string7 = this.groupName;
        String string8 = this.groupUrl;
        Object object2 = this.groupInfo;
        serializable = new StringBuilder();
        ((StringBuilder)serializable).append("MemberTaskItem(taskId=");
        ((StringBuilder)serializable).append((String)object);
        ((StringBuilder)serializable).append(", taskType=");
        ((StringBuilder)serializable).append(n8);
        ((StringBuilder)serializable).append(", taskSubType=");
        ((StringBuilder)serializable).append(n9);
        ((StringBuilder)serializable).append(", durationCondition=");
        ((StringBuilder)serializable).append(n10);
        ((StringBuilder)serializable).append(", timesCondition=");
        ((StringBuilder)serializable).append(n11);
        ((StringBuilder)serializable).append(", title=");
        ((StringBuilder)serializable).append(string2);
        ((StringBuilder)serializable).append(", subTitle=");
        ((StringBuilder)serializable).append(string3);
        ((StringBuilder)serializable).append(", jumpType=");
        ((StringBuilder)serializable).append(n12);
        ((StringBuilder)serializable).append(", jumpUrl=");
        ((StringBuilder)serializable).append(string4);
        ((StringBuilder)serializable).append(", progress=");
        ((StringBuilder)serializable).append(n13);
        ((StringBuilder)serializable).append(", totalProgress=");
        ((StringBuilder)serializable).append(n14);
        ((StringBuilder)serializable).append(", status=");
        ((StringBuilder)serializable).append(n15);
        ((StringBuilder)serializable).append(", inviteList=");
        ((StringBuilder)serializable).append(list2);
        ((StringBuilder)serializable).append(", checkInList=");
        ((StringBuilder)serializable).append(list3);
        ((StringBuilder)serializable).append(", rewardInfo=");
        object = memberTaskRewardInfo;
        ((StringBuilder)serializable).append(memberTaskRewardInfo);
        ((StringBuilder)serializable).append(", rewardType=");
        object = n16;
        ((StringBuilder)serializable).append(n16);
        ((StringBuilder)serializable).append(", rewardAmount=");
        object = n17;
        ((StringBuilder)serializable).append(n17);
        ((StringBuilder)serializable).append(", buttonName=");
        object = string5;
        ((StringBuilder)serializable).append(string5);
        ((StringBuilder)serializable).append(", icon=");
        object = string6;
        ((StringBuilder)serializable).append(string6);
        ((StringBuilder)serializable).append(", timeInterval=");
        object = n18;
        ((StringBuilder)serializable).append(n18);
        ((StringBuilder)serializable).append(", lastId=");
        object = n19;
        ((StringBuilder)serializable).append(n19);
        ((StringBuilder)serializable).append(", groupName=");
        object = string7;
        ((StringBuilder)serializable).append(string7);
        ((StringBuilder)serializable).append(", groupUrl=");
        object = string8;
        ((StringBuilder)serializable).append(string8);
        ((StringBuilder)serializable).append(", groupInfo=");
        object = object2;
        ((StringBuilder)serializable).append(object2);
        ((StringBuilder)serializable).append(")");
        return ((StringBuilder)serializable).toString();
    }
}

