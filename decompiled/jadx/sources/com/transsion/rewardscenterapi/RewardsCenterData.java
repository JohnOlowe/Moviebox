package com.transsion.rewardscenterapi;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003JE\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lcom/transsion/rewardscenterapi/RewardsCenterData;", "Ljava/io/Serializable;", "lottery", "Lcom/transsion/rewardscenterapi/Lottery;", "user", "Lcom/transsion/rewardscenterapi/User;", "redeem", "Lcom/transsion/rewardscenterapi/Redeem;", "task", "Lcom/transsion/rewardscenterapi/Task;", "rule", "Lcom/transsion/rewardscenterapi/Rule;", "<init>", "(Lcom/transsion/rewardscenterapi/Lottery;Lcom/transsion/rewardscenterapi/User;Lcom/transsion/rewardscenterapi/Redeem;Lcom/transsion/rewardscenterapi/Task;Lcom/transsion/rewardscenterapi/Rule;)V", "getLottery", "()Lcom/transsion/rewardscenterapi/Lottery;", "getUser", "()Lcom/transsion/rewardscenterapi/User;", "getRedeem", "()Lcom/transsion/rewardscenterapi/Redeem;", "getTask", "()Lcom/transsion/rewardscenterapi/Task;", "getRule", "()Lcom/transsion/rewardscenterapi/Rule;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RewardsCenterApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class RewardsCenterData implements Serializable {
    private final Lottery lottery;
    private final Redeem redeem;
    private final Rule rule;
    private final Task task;
    private final User user;

    public RewardsCenterData() {
        this((Lottery) null, (User) null, (Redeem) null, (Task) null, (Rule) null, 31, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ RewardsCenterData copy$default(RewardsCenterData rewardsCenterData, Lottery lottery2, User user2, Redeem redeem2, Task task2, Rule rule2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            lottery2 = rewardsCenterData.lottery;
        }
        if ((i11 & 2) != 0) {
            user2 = rewardsCenterData.user;
        }
        User user3 = user2;
        if ((i11 & 4) != 0) {
            redeem2 = rewardsCenterData.redeem;
        }
        Redeem redeem3 = redeem2;
        if ((i11 & 8) != 0) {
            task2 = rewardsCenterData.task;
        }
        Task task3 = task2;
        if ((i11 & 16) != 0) {
            rule2 = rewardsCenterData.rule;
        }
        return rewardsCenterData.copy(lottery2, user3, redeem3, task3, rule2);
    }

    public final Lottery component1() {
        return this.lottery;
    }

    public final User component2() {
        return this.user;
    }

    public final Redeem component3() {
        return this.redeem;
    }

    public final Task component4() {
        return this.task;
    }

    public final Rule component5() {
        return this.rule;
    }

    public final RewardsCenterData copy(Lottery lottery2, User user2, Redeem redeem2, Task task2, Rule rule2) {
        return new RewardsCenterData(lottery2, user2, redeem2, task2, rule2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RewardsCenterData)) {
            return false;
        }
        RewardsCenterData rewardsCenterData = (RewardsCenterData) obj;
        if (Intrinsics.c(this.lottery, rewardsCenterData.lottery) && Intrinsics.c(this.user, rewardsCenterData.user) && Intrinsics.c(this.redeem, rewardsCenterData.redeem) && Intrinsics.c(this.task, rewardsCenterData.task) && Intrinsics.c(this.rule, rewardsCenterData.rule)) {
            return true;
        }
        return false;
    }

    public final Lottery getLottery() {
        return this.lottery;
    }

    public final Redeem getRedeem() {
        return this.redeem;
    }

    public final Rule getRule() {
        return this.rule;
    }

    public final Task getTask() {
        return this.task;
    }

    public final User getUser() {
        return this.user;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        Lottery lottery2 = this.lottery;
        int i15 = 0;
        if (lottery2 == null) {
            i11 = 0;
        } else {
            i11 = lottery2.hashCode();
        }
        int i16 = i11 * 31;
        User user2 = this.user;
        if (user2 == null) {
            i12 = 0;
        } else {
            i12 = user2.hashCode();
        }
        int i17 = (i16 + i12) * 31;
        Redeem redeem2 = this.redeem;
        if (redeem2 == null) {
            i13 = 0;
        } else {
            i13 = redeem2.hashCode();
        }
        int i18 = (i17 + i13) * 31;
        Task task2 = this.task;
        if (task2 == null) {
            i14 = 0;
        } else {
            i14 = task2.hashCode();
        }
        int i19 = (i18 + i14) * 31;
        Rule rule2 = this.rule;
        if (rule2 != null) {
            i15 = rule2.hashCode();
        }
        return i19 + i15;
    }

    public String toString() {
        Lottery lottery2 = this.lottery;
        User user2 = this.user;
        Redeem redeem2 = this.redeem;
        Task task2 = this.task;
        Rule rule2 = this.rule;
        return "RewardsCenterData(lottery=" + lottery2 + ", user=" + user2 + ", redeem=" + redeem2 + ", task=" + task2 + ", rule=" + rule2 + ")";
    }

    public RewardsCenterData(Lottery lottery2, User user2, Redeem redeem2, Task task2, Rule rule2) {
        this.lottery = lottery2;
        this.user = user2;
        this.redeem = redeem2;
        this.task = task2;
        this.rule = rule2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ RewardsCenterData(com.transsion.rewardscenterapi.Lottery r5, com.transsion.rewardscenterapi.User r6, com.transsion.rewardscenterapi.Redeem r7, com.transsion.rewardscenterapi.Task r8, com.transsion.rewardscenterapi.Rule r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
        /*
            r4 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L_0x0007
            r11 = r0
            goto L_0x0008
        L_0x0007:
            r11 = r5
        L_0x0008:
            r5 = r10 & 2
            if (r5 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r6
        L_0x000f:
            r5 = r10 & 4
            if (r5 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r7
        L_0x0016:
            r5 = r10 & 8
            if (r5 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r8
        L_0x001d:
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0023
            r10 = r0
            goto L_0x0024
        L_0x0023:
            r10 = r9
        L_0x0024:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenterapi.RewardsCenterData.<init>(com.transsion.rewardscenterapi.Lottery, com.transsion.rewardscenterapi.User, com.transsion.rewardscenterapi.Redeem, com.transsion.rewardscenterapi.Task, com.transsion.rewardscenterapi.Rule, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
