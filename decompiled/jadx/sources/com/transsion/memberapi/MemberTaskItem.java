package com.transsion.memberapi;

import androidx.annotation.Keep;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b.\b\b\u0018\u0000 s2\u00020\u0001:\u0001tB³\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b(\u0010'J\u0012\u0010)\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b)\u0010'J\u0012\u0010*\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b*\u0010'J\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010%J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010%J\u0012\u0010-\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b-\u0010'J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010%J\u0012\u0010/\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b/\u0010'J\u0012\u00100\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b0\u0010'J\u0012\u00101\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b1\u0010'J\u0018\u00102\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b2\u00103J\u0018\u00104\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b4\u00103J\u0012\u00105\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\b5\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b7\u0010'J\u0012\u00108\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b8\u0010'J\u0012\u00109\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b9\u0010%J\u0012\u0010:\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b:\u0010%J\u0012\u0010;\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b;\u0010'J\u0012\u0010<\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b<\u0010'J\u0012\u0010=\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b=\u0010%J\u0012\u0010>\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b>\u0010%J\u0012\u0010?\u001a\u0004\u0018\u00010 HÆ\u0003¢\u0006\u0004\b?\u0010@J¼\u0002\u0010A\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 HÆ\u0001¢\u0006\u0004\bA\u0010BJ\u0010\u0010C\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bC\u0010%J\u0010\u0010D\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bD\u0010EJ\u001a\u0010H\u001a\u00020G2\b\u0010F\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\bH\u0010IR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010J\u001a\u0004\bK\u0010%R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010L\u001a\u0004\bM\u0010'R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010L\u001a\u0004\bN\u0010'R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010L\u001a\u0004\bO\u0010'R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010L\u001a\u0004\bP\u0010'R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010J\u001a\u0004\bQ\u0010%R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010J\u001a\u0004\bR\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010L\u001a\u0004\bS\u0010'R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010J\u001a\u0004\bT\u0010%R$\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010L\u001a\u0004\bU\u0010'\"\u0004\bV\u0010WR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010L\u001a\u0004\bX\u0010'\"\u0004\bY\u0010WR$\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010L\u001a\u0004\bZ\u0010'\"\u0004\b[\u0010WR*\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\\\u001a\u0004\b]\u00103\"\u0004\b^\u0010_R*\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\\\u001a\u0004\b`\u00103\"\u0004\ba\u0010_R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010b\u001a\u0004\bc\u00106\"\u0004\bd\u0010eR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010L\u001a\u0004\bf\u0010'R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010L\u001a\u0004\bg\u0010'R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010J\u001a\u0004\bh\u0010%R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010J\u001a\u0004\bi\u0010%R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010L\u001a\u0004\bj\u0010'R$\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010L\u001a\u0004\bk\u0010'\"\u0004\bl\u0010WR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010J\u001a\u0004\bm\u0010%R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010J\u001a\u0004\bn\u0010%R\u0019\u0010!\u001a\u0004\u0018\u00010 8\u0006¢\u0006\f\n\u0004\b!\u0010o\u001a\u0004\bp\u0010@R\u0011\u0010q\u001a\u00020G8F¢\u0006\u0006\u001a\u0004\bq\u0010r¨\u0006u"}, d2 = {"Lcom/transsion/memberapi/MemberTaskItem;", "Ljava/io/Serializable;", "", "taskId", "", "taskType", "taskSubType", "durationCondition", "timesCondition", "title", "subTitle", "jumpType", "jumpUrl", "progress", "totalProgress", "status", "", "Lcom/transsion/memberapi/MemberTaskItemInvite;", "inviteList", "", "Lcom/transsion/memberapi/MemberTaskItemCheckInInfo;", "checkInList", "Lcom/transsion/memberapi/MemberTaskRewardInfo;", "rewardInfo", "rewardType", "rewardAmount", "buttonName", "icon", "timeInterval", "lastId", "groupName", "groupUrl", "", "groupInfo", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Lcom/transsion/memberapi/MemberTaskRewardInfo;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "()Ljava/util/List;", "component14", "component15", "()Lcom/transsion/memberapi/MemberTaskRewardInfo;", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "()Ljava/lang/Object;", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Lcom/transsion/memberapi/MemberTaskRewardInfo;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lcom/transsion/memberapi/MemberTaskItem;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTaskId", "Ljava/lang/Integer;", "getTaskType", "getTaskSubType", "getDurationCondition", "getTimesCondition", "getTitle", "getSubTitle", "getJumpType", "getJumpUrl", "getProgress", "setProgress", "(Ljava/lang/Integer;)V", "getTotalProgress", "setTotalProgress", "getStatus", "setStatus", "Ljava/util/List;", "getInviteList", "setInviteList", "(Ljava/util/List;)V", "getCheckInList", "setCheckInList", "Lcom/transsion/memberapi/MemberTaskRewardInfo;", "getRewardInfo", "setRewardInfo", "(Lcom/transsion/memberapi/MemberTaskRewardInfo;)V", "getRewardType", "getRewardAmount", "getButtonName", "getIcon", "getTimeInterval", "getLastId", "setLastId", "getGroupName", "getGroupUrl", "Ljava/lang/Object;", "getGroupInfo", "isClaimCompleted", "()Z", "Companion", "a", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MemberTaskItem implements Serializable {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final int TASK_GROUP_TYPE_DAILY = 1;
    public static final int TASK_GROUP_TYPE_DURATION = 2;
    public static final int TASK_GROUP_TYPE_RESIDENT = 0;
    public static final int TASK_STATUS_END = 3;
    public static final int TASK_SUB_TYPE_CHECK_IN = 8;
    public static final int TASK_SUB_TYPE_INVITE_USER = 2;
    private final String buttonName;
    private List<MemberTaskItemCheckInInfo> checkInList;
    private final Integer durationCondition;
    private final Object groupInfo;
    private final String groupName;
    private final String groupUrl;
    private final String icon;
    private List<MemberTaskItemInvite> inviteList;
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

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public MemberTaskItem() {
        this((String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (List) null, (List) null, (MemberTaskRewardInfo) null, (Integer) null, (Integer) null, (String) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (Object) null, 16777215, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ MemberTaskItem copy$default(MemberTaskItem memberTaskItem, String str, Integer num, Integer num2, Integer num3, Integer num4, String str2, String str3, Integer num5, String str4, Integer num6, Integer num7, Integer num8, List list, List list2, MemberTaskRewardInfo memberTaskRewardInfo, Integer num9, Integer num10, String str5, String str6, Integer num11, Integer num12, String str7, String str8, Object obj, int i11, Object obj2) {
        MemberTaskItem memberTaskItem2 = memberTaskItem;
        int i12 = i11;
        return memberTaskItem.copy((i12 & 1) != 0 ? memberTaskItem2.taskId : str, (i12 & 2) != 0 ? memberTaskItem2.taskType : num, (i12 & 4) != 0 ? memberTaskItem2.taskSubType : num2, (i12 & 8) != 0 ? memberTaskItem2.durationCondition : num3, (i12 & 16) != 0 ? memberTaskItem2.timesCondition : num4, (i12 & 32) != 0 ? memberTaskItem2.title : str2, (i12 & 64) != 0 ? memberTaskItem2.subTitle : str3, (i12 & 128) != 0 ? memberTaskItem2.jumpType : num5, (i12 & 256) != 0 ? memberTaskItem2.jumpUrl : str4, (i12 & 512) != 0 ? memberTaskItem2.progress : num6, (i12 & 1024) != 0 ? memberTaskItem2.totalProgress : num7, (i12 & 2048) != 0 ? memberTaskItem2.status : num8, (i12 & 4096) != 0 ? memberTaskItem2.inviteList : list, (i12 & 8192) != 0 ? memberTaskItem2.checkInList : list2, (i12 & 16384) != 0 ? memberTaskItem2.rewardInfo : memberTaskRewardInfo, (i12 & 32768) != 0 ? memberTaskItem2.rewardType : num9, (i12 & 65536) != 0 ? memberTaskItem2.rewardAmount : num10, (i12 & 131072) != 0 ? memberTaskItem2.buttonName : str5, (i12 & 262144) != 0 ? memberTaskItem2.icon : str6, (i12 & 524288) != 0 ? memberTaskItem2.timeInterval : num11, (i12 & 1048576) != 0 ? memberTaskItem2.lastId : num12, (i12 & 2097152) != 0 ? memberTaskItem2.groupName : str7, (i12 & 4194304) != 0 ? memberTaskItem2.groupUrl : str8, (i12 & 8388608) != 0 ? memberTaskItem2.groupInfo : obj);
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

    public final List<MemberTaskItemInvite> component13() {
        return this.inviteList;
    }

    public final List<MemberTaskItemCheckInInfo> component14() {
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

    public final MemberTaskItem copy(String str, Integer num, Integer num2, Integer num3, Integer num4, String str2, String str3, Integer num5, String str4, Integer num6, Integer num7, Integer num8, List<MemberTaskItemInvite> list, List<MemberTaskItemCheckInInfo> list2, MemberTaskRewardInfo memberTaskRewardInfo, Integer num9, Integer num10, String str5, String str6, Integer num11, Integer num12, String str7, String str8, Object obj) {
        return new MemberTaskItem(str, num, num2, num3, num4, str2, str3, num5, str4, num6, num7, num8, list, list2, memberTaskRewardInfo, num9, num10, str5, str6, num11, num12, str7, str8, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemberTaskItem)) {
            return false;
        }
        MemberTaskItem memberTaskItem = (MemberTaskItem) obj;
        if (Intrinsics.c(this.taskId, memberTaskItem.taskId) && Intrinsics.c(this.taskType, memberTaskItem.taskType) && Intrinsics.c(this.taskSubType, memberTaskItem.taskSubType) && Intrinsics.c(this.durationCondition, memberTaskItem.durationCondition) && Intrinsics.c(this.timesCondition, memberTaskItem.timesCondition) && Intrinsics.c(this.title, memberTaskItem.title) && Intrinsics.c(this.subTitle, memberTaskItem.subTitle) && Intrinsics.c(this.jumpType, memberTaskItem.jumpType) && Intrinsics.c(this.jumpUrl, memberTaskItem.jumpUrl) && Intrinsics.c(this.progress, memberTaskItem.progress) && Intrinsics.c(this.totalProgress, memberTaskItem.totalProgress) && Intrinsics.c(this.status, memberTaskItem.status) && Intrinsics.c(this.inviteList, memberTaskItem.inviteList) && Intrinsics.c(this.checkInList, memberTaskItem.checkInList) && Intrinsics.c(this.rewardInfo, memberTaskItem.rewardInfo) && Intrinsics.c(this.rewardType, memberTaskItem.rewardType) && Intrinsics.c(this.rewardAmount, memberTaskItem.rewardAmount) && Intrinsics.c(this.buttonName, memberTaskItem.buttonName) && Intrinsics.c(this.icon, memberTaskItem.icon) && Intrinsics.c(this.timeInterval, memberTaskItem.timeInterval) && Intrinsics.c(this.lastId, memberTaskItem.lastId) && Intrinsics.c(this.groupName, memberTaskItem.groupName) && Intrinsics.c(this.groupUrl, memberTaskItem.groupUrl) && Intrinsics.c(this.groupInfo, memberTaskItem.groupInfo)) {
            return true;
        }
        return false;
    }

    public final String getButtonName() {
        return this.buttonName;
    }

    public final List<MemberTaskItemCheckInInfo> getCheckInList() {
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

    public final List<MemberTaskItemInvite> getInviteList() {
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
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        String str = this.taskId;
        int i34 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i35 = i11 * 31;
        Integer num = this.taskType;
        if (num == null) {
            i12 = 0;
        } else {
            i12 = num.hashCode();
        }
        int i36 = (i35 + i12) * 31;
        Integer num2 = this.taskSubType;
        if (num2 == null) {
            i13 = 0;
        } else {
            i13 = num2.hashCode();
        }
        int i37 = (i36 + i13) * 31;
        Integer num3 = this.durationCondition;
        if (num3 == null) {
            i14 = 0;
        } else {
            i14 = num3.hashCode();
        }
        int i38 = (i37 + i14) * 31;
        Integer num4 = this.timesCondition;
        if (num4 == null) {
            i15 = 0;
        } else {
            i15 = num4.hashCode();
        }
        int i39 = (i38 + i15) * 31;
        String str2 = this.title;
        if (str2 == null) {
            i16 = 0;
        } else {
            i16 = str2.hashCode();
        }
        int i40 = (i39 + i16) * 31;
        String str3 = this.subTitle;
        if (str3 == null) {
            i17 = 0;
        } else {
            i17 = str3.hashCode();
        }
        int i41 = (i40 + i17) * 31;
        Integer num5 = this.jumpType;
        if (num5 == null) {
            i18 = 0;
        } else {
            i18 = num5.hashCode();
        }
        int i42 = (i41 + i18) * 31;
        String str4 = this.jumpUrl;
        if (str4 == null) {
            i19 = 0;
        } else {
            i19 = str4.hashCode();
        }
        int i43 = (i42 + i19) * 31;
        Integer num6 = this.progress;
        if (num6 == null) {
            i20 = 0;
        } else {
            i20 = num6.hashCode();
        }
        int i44 = (i43 + i20) * 31;
        Integer num7 = this.totalProgress;
        if (num7 == null) {
            i21 = 0;
        } else {
            i21 = num7.hashCode();
        }
        int i45 = (i44 + i21) * 31;
        Integer num8 = this.status;
        if (num8 == null) {
            i22 = 0;
        } else {
            i22 = num8.hashCode();
        }
        int i46 = (i45 + i22) * 31;
        List<MemberTaskItemInvite> list = this.inviteList;
        if (list == null) {
            i23 = 0;
        } else {
            i23 = list.hashCode();
        }
        int i47 = (i46 + i23) * 31;
        List<MemberTaskItemCheckInInfo> list2 = this.checkInList;
        if (list2 == null) {
            i24 = 0;
        } else {
            i24 = list2.hashCode();
        }
        int i48 = (i47 + i24) * 31;
        MemberTaskRewardInfo memberTaskRewardInfo = this.rewardInfo;
        if (memberTaskRewardInfo == null) {
            i25 = 0;
        } else {
            i25 = memberTaskRewardInfo.hashCode();
        }
        int i49 = (i48 + i25) * 31;
        Integer num9 = this.rewardType;
        if (num9 == null) {
            i26 = 0;
        } else {
            i26 = num9.hashCode();
        }
        int i50 = (i49 + i26) * 31;
        Integer num10 = this.rewardAmount;
        if (num10 == null) {
            i27 = 0;
        } else {
            i27 = num10.hashCode();
        }
        int i51 = (i50 + i27) * 31;
        String str5 = this.buttonName;
        if (str5 == null) {
            i28 = 0;
        } else {
            i28 = str5.hashCode();
        }
        int i52 = (i51 + i28) * 31;
        String str6 = this.icon;
        if (str6 == null) {
            i29 = 0;
        } else {
            i29 = str6.hashCode();
        }
        int i53 = (i52 + i29) * 31;
        Integer num11 = this.timeInterval;
        if (num11 == null) {
            i30 = 0;
        } else {
            i30 = num11.hashCode();
        }
        int i54 = (i53 + i30) * 31;
        Integer num12 = this.lastId;
        if (num12 == null) {
            i31 = 0;
        } else {
            i31 = num12.hashCode();
        }
        int i55 = (i54 + i31) * 31;
        String str7 = this.groupName;
        if (str7 == null) {
            i32 = 0;
        } else {
            i32 = str7.hashCode();
        }
        int i56 = (i55 + i32) * 31;
        String str8 = this.groupUrl;
        if (str8 == null) {
            i33 = 0;
        } else {
            i33 = str8.hashCode();
        }
        int i57 = (i56 + i33) * 31;
        Object obj = this.groupInfo;
        if (obj != null) {
            i34 = obj.hashCode();
        }
        return i57 + i34;
    }

    public final boolean isClaimCompleted() {
        Integer num = this.status;
        if (num != null && num.intValue() == 3) {
            return true;
        }
        return false;
    }

    public final void setCheckInList(List<MemberTaskItemCheckInInfo> list) {
        this.checkInList = list;
    }

    public final void setInviteList(List<MemberTaskItemInvite> list) {
        this.inviteList = list;
    }

    public final void setLastId(Integer num) {
        this.lastId = num;
    }

    public final void setProgress(Integer num) {
        this.progress = num;
    }

    public final void setRewardInfo(MemberTaskRewardInfo memberTaskRewardInfo) {
        this.rewardInfo = memberTaskRewardInfo;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }

    public final void setTotalProgress(Integer num) {
        this.totalProgress = num;
    }

    public String toString() {
        String str = this.taskId;
        Integer num = this.taskType;
        Integer num2 = this.taskSubType;
        Integer num3 = this.durationCondition;
        Integer num4 = this.timesCondition;
        String str2 = this.title;
        String str3 = this.subTitle;
        Integer num5 = this.jumpType;
        String str4 = this.jumpUrl;
        Integer num6 = this.progress;
        Integer num7 = this.totalProgress;
        Integer num8 = this.status;
        List<MemberTaskItemInvite> list = this.inviteList;
        List<MemberTaskItemCheckInInfo> list2 = this.checkInList;
        MemberTaskRewardInfo memberTaskRewardInfo = this.rewardInfo;
        Integer num9 = this.rewardType;
        Integer num10 = this.rewardAmount;
        String str5 = this.buttonName;
        String str6 = this.icon;
        Integer num11 = this.timeInterval;
        Integer num12 = this.lastId;
        String str7 = this.groupName;
        String str8 = this.groupUrl;
        Object obj = this.groupInfo;
        return "MemberTaskItem(taskId=" + str + ", taskType=" + num + ", taskSubType=" + num2 + ", durationCondition=" + num3 + ", timesCondition=" + num4 + ", title=" + str2 + ", subTitle=" + str3 + ", jumpType=" + num5 + ", jumpUrl=" + str4 + ", progress=" + num6 + ", totalProgress=" + num7 + ", status=" + num8 + ", inviteList=" + list + ", checkInList=" + list2 + ", rewardInfo=" + memberTaskRewardInfo + ", rewardType=" + num9 + ", rewardAmount=" + num10 + ", buttonName=" + str5 + ", icon=" + str6 + ", timeInterval=" + num11 + ", lastId=" + num12 + ", groupName=" + str7 + ", groupUrl=" + str8 + ", groupInfo=" + obj + ")";
    }

    public MemberTaskItem(String str, Integer num, Integer num2, Integer num3, Integer num4, String str2, String str3, Integer num5, String str4, Integer num6, Integer num7, Integer num8, List<MemberTaskItemInvite> list, List<MemberTaskItemCheckInInfo> list2, MemberTaskRewardInfo memberTaskRewardInfo, Integer num9, Integer num10, String str5, String str6, Integer num11, Integer num12, String str7, String str8, Object obj) {
        this.taskId = str;
        this.taskType = num;
        this.taskSubType = num2;
        this.durationCondition = num3;
        this.timesCondition = num4;
        this.title = str2;
        this.subTitle = str3;
        this.jumpType = num5;
        this.jumpUrl = str4;
        this.progress = num6;
        this.totalProgress = num7;
        this.status = num8;
        this.inviteList = list;
        this.checkInList = list2;
        this.rewardInfo = memberTaskRewardInfo;
        this.rewardType = num9;
        this.rewardAmount = num10;
        this.buttonName = str5;
        this.icon = str6;
        this.timeInterval = num11;
        this.lastId = num12;
        this.groupName = str7;
        this.groupUrl = str8;
        this.groupInfo = obj;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ MemberTaskItem(java.lang.String r26, java.lang.Integer r27, java.lang.Integer r28, java.lang.Integer r29, java.lang.Integer r30, java.lang.String r31, java.lang.String r32, java.lang.Integer r33, java.lang.String r34, java.lang.Integer r35, java.lang.Integer r36, java.lang.Integer r37, java.util.List r38, java.util.List r39, com.transsion.memberapi.MemberTaskRewardInfo r40, java.lang.Integer r41, java.lang.Integer r42, java.lang.String r43, java.lang.String r44, java.lang.Integer r45, java.lang.Integer r46, java.lang.String r47, java.lang.String r48, java.lang.Object r49, int r50, kotlin.jvm.internal.DefaultConstructorMarker r51) {
        /*
            r25 = this;
            r0 = r50
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x000a
        L_0x0008:
            r1 = r26
        L_0x000a:
            r3 = r0 & 2
            r4 = 0
            if (r3 == 0) goto L_0x0014
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            goto L_0x0016
        L_0x0014:
            r3 = r27
        L_0x0016:
            r5 = r0 & 4
            if (r5 == 0) goto L_0x001f
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            goto L_0x0021
        L_0x001f:
            r5 = r28
        L_0x0021:
            r6 = r0 & 8
            if (r6 == 0) goto L_0x002a
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
            goto L_0x002c
        L_0x002a:
            r6 = r29
        L_0x002c:
            r7 = r0 & 16
            if (r7 == 0) goto L_0x0035
            java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
            goto L_0x0037
        L_0x0035:
            r7 = r30
        L_0x0037:
            r8 = r0 & 32
            if (r8 == 0) goto L_0x003d
            r8 = 0
            goto L_0x003f
        L_0x003d:
            r8 = r31
        L_0x003f:
            r9 = r0 & 64
            if (r9 == 0) goto L_0x0045
            r9 = 0
            goto L_0x0047
        L_0x0045:
            r9 = r32
        L_0x0047:
            r10 = r0 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L_0x0050
            java.lang.Integer r10 = java.lang.Integer.valueOf(r4)
            goto L_0x0052
        L_0x0050:
            r10 = r33
        L_0x0052:
            r11 = r0 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L_0x0059
            java.lang.String r11 = ""
            goto L_0x005b
        L_0x0059:
            r11 = r34
        L_0x005b:
            r12 = r0 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto L_0x0064
            java.lang.Integer r12 = java.lang.Integer.valueOf(r4)
            goto L_0x0066
        L_0x0064:
            r12 = r35
        L_0x0066:
            r13 = r0 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L_0x006f
            java.lang.Integer r13 = java.lang.Integer.valueOf(r4)
            goto L_0x0071
        L_0x006f:
            r13 = r36
        L_0x0071:
            r14 = r0 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L_0x007a
            java.lang.Integer r14 = java.lang.Integer.valueOf(r4)
            goto L_0x007c
        L_0x007a:
            r14 = r37
        L_0x007c:
            r15 = r0 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto L_0x0082
            r15 = 0
            goto L_0x0084
        L_0x0082:
            r15 = r38
        L_0x0084:
            r2 = r0 & 8192(0x2000, float:1.148E-41)
            if (r2 == 0) goto L_0x008a
            r2 = 0
            goto L_0x008c
        L_0x008a:
            r2 = r39
        L_0x008c:
            r4 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r4 == 0) goto L_0x0092
            r4 = 0
            goto L_0x0094
        L_0x0092:
            r4 = r40
        L_0x0094:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L_0x00a2
            r16 = 0
            java.lang.Integer r17 = java.lang.Integer.valueOf(r16)
            goto L_0x00a6
        L_0x00a2:
            r16 = 0
            r17 = r41
        L_0x00a6:
            r18 = 65536(0x10000, float:9.1835E-41)
            r18 = r0 & r18
            if (r18 == 0) goto L_0x00b1
            java.lang.Integer r18 = java.lang.Integer.valueOf(r16)
            goto L_0x00b3
        L_0x00b1:
            r18 = r42
        L_0x00b3:
            r16 = 131072(0x20000, float:1.83671E-40)
            r16 = r0 & r16
            if (r16 == 0) goto L_0x00bc
            r16 = 0
            goto L_0x00be
        L_0x00bc:
            r16 = r43
        L_0x00be:
            r19 = 262144(0x40000, float:3.67342E-40)
            r19 = r0 & r19
            if (r19 == 0) goto L_0x00c7
            r19 = 0
            goto L_0x00c9
        L_0x00c7:
            r19 = r44
        L_0x00c9:
            r20 = 524288(0x80000, float:7.34684E-40)
            r20 = r0 & r20
            if (r20 == 0) goto L_0x00d6
            r20 = 0
            java.lang.Integer r20 = java.lang.Integer.valueOf(r20)
            goto L_0x00d8
        L_0x00d6:
            r20 = r45
        L_0x00d8:
            r21 = 1048576(0x100000, float:1.469368E-39)
            r21 = r0 & r21
            if (r21 == 0) goto L_0x00e1
            r21 = 0
            goto L_0x00e3
        L_0x00e1:
            r21 = r46
        L_0x00e3:
            r22 = 2097152(0x200000, float:2.938736E-39)
            r22 = r0 & r22
            if (r22 == 0) goto L_0x00ec
            r22 = 0
            goto L_0x00ee
        L_0x00ec:
            r22 = r47
        L_0x00ee:
            r23 = 4194304(0x400000, float:5.877472E-39)
            r23 = r0 & r23
            if (r23 == 0) goto L_0x00f7
            r23 = 0
            goto L_0x00f9
        L_0x00f7:
            r23 = r48
        L_0x00f9:
            r24 = 8388608(0x800000, float:1.1754944E-38)
            r0 = r0 & r24
            if (r0 == 0) goto L_0x0101
            r0 = 0
            goto L_0x0103
        L_0x0101:
            r0 = r49
        L_0x0103:
            r26 = r25
            r27 = r1
            r28 = r3
            r29 = r5
            r30 = r6
            r31 = r7
            r32 = r8
            r33 = r9
            r34 = r10
            r35 = r11
            r36 = r12
            r37 = r13
            r38 = r14
            r39 = r15
            r40 = r2
            r41 = r4
            r42 = r17
            r43 = r18
            r44 = r16
            r45 = r19
            r46 = r20
            r47 = r21
            r48 = r22
            r49 = r23
            r50 = r0
            r26.<init>(r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.memberapi.MemberTaskItem.<init>(java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.util.List, java.util.List, com.transsion.memberapi.MemberTaskRewardInfo, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.String, java.lang.Object, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
