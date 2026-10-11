package com.transsion.baselib.db.home;

import androidx.annotation.Keep;
import androidx.collection.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003JO\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006("}, d2 = {"Lcom/transsion/baselib/db/home/HomePreferencesIntervalTimeDbBean;", "", "id", "", "showTime", "", "closeTime", "chooseTime", "showIntervalSeconds", "closeIntervalSeconds", "chooseIntervalSeconds", "<init>", "(Ljava/lang/String;JJJJJJ)V", "getId", "()Ljava/lang/String;", "getShowTime", "()J", "setShowTime", "(J)V", "getCloseTime", "setCloseTime", "getChooseTime", "setChooseTime", "getShowIntervalSeconds", "getCloseIntervalSeconds", "getChooseIntervalSeconds", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class HomePreferencesIntervalTimeDbBean {
    private final long chooseIntervalSeconds;
    private long chooseTime;
    private final long closeIntervalSeconds;
    private long closeTime;

    /* renamed from: id  reason: collision with root package name */
    private final String f52323id;
    private final long showIntervalSeconds;
    private long showTime;

    public HomePreferencesIntervalTimeDbBean(String str, long j11, long j12, long j13, long j14, long j15, long j16) {
        Intrinsics.h(str, "id");
        this.f52323id = str;
        this.showTime = j11;
        this.closeTime = j12;
        this.chooseTime = j13;
        this.showIntervalSeconds = j14;
        this.closeIntervalSeconds = j15;
        this.chooseIntervalSeconds = j16;
    }

    public static /* synthetic */ HomePreferencesIntervalTimeDbBean copy$default(HomePreferencesIntervalTimeDbBean homePreferencesIntervalTimeDbBean, String str, long j11, long j12, long j13, long j14, long j15, long j16, int i11, Object obj) {
        String str2;
        long j17;
        long j18;
        long j19;
        long j20;
        long j21;
        long j22;
        HomePreferencesIntervalTimeDbBean homePreferencesIntervalTimeDbBean2 = homePreferencesIntervalTimeDbBean;
        if ((i11 & 1) != 0) {
            str2 = homePreferencesIntervalTimeDbBean2.f52323id;
        } else {
            str2 = str;
        }
        if ((i11 & 2) != 0) {
            j17 = homePreferencesIntervalTimeDbBean2.showTime;
        } else {
            j17 = j11;
        }
        if ((i11 & 4) != 0) {
            j18 = homePreferencesIntervalTimeDbBean2.closeTime;
        } else {
            j18 = j12;
        }
        if ((i11 & 8) != 0) {
            j19 = homePreferencesIntervalTimeDbBean2.chooseTime;
        } else {
            j19 = j13;
        }
        if ((i11 & 16) != 0) {
            j20 = homePreferencesIntervalTimeDbBean2.showIntervalSeconds;
        } else {
            j20 = j14;
        }
        if ((i11 & 32) != 0) {
            j21 = homePreferencesIntervalTimeDbBean2.closeIntervalSeconds;
        } else {
            j21 = j15;
        }
        if ((i11 & 64) != 0) {
            j22 = homePreferencesIntervalTimeDbBean2.chooseIntervalSeconds;
        } else {
            j22 = j16;
        }
        return homePreferencesIntervalTimeDbBean.copy(str2, j17, j18, j19, j20, j21, j22);
    }

    public final String component1() {
        return this.f52323id;
    }

    public final long component2() {
        return this.showTime;
    }

    public final long component3() {
        return this.closeTime;
    }

    public final long component4() {
        return this.chooseTime;
    }

    public final long component5() {
        return this.showIntervalSeconds;
    }

    public final long component6() {
        return this.closeIntervalSeconds;
    }

    public final long component7() {
        return this.chooseIntervalSeconds;
    }

    public final HomePreferencesIntervalTimeDbBean copy(String str, long j11, long j12, long j13, long j14, long j15, long j16) {
        String str2 = str;
        Intrinsics.h(str2, "id");
        return new HomePreferencesIntervalTimeDbBean(str2, j11, j12, j13, j14, j15, j16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomePreferencesIntervalTimeDbBean)) {
            return false;
        }
        HomePreferencesIntervalTimeDbBean homePreferencesIntervalTimeDbBean = (HomePreferencesIntervalTimeDbBean) obj;
        if (Intrinsics.c(this.f52323id, homePreferencesIntervalTimeDbBean.f52323id) && this.showTime == homePreferencesIntervalTimeDbBean.showTime && this.closeTime == homePreferencesIntervalTimeDbBean.closeTime && this.chooseTime == homePreferencesIntervalTimeDbBean.chooseTime && this.showIntervalSeconds == homePreferencesIntervalTimeDbBean.showIntervalSeconds && this.closeIntervalSeconds == homePreferencesIntervalTimeDbBean.closeIntervalSeconds && this.chooseIntervalSeconds == homePreferencesIntervalTimeDbBean.chooseIntervalSeconds) {
            return true;
        }
        return false;
    }

    public final long getChooseIntervalSeconds() {
        return this.chooseIntervalSeconds;
    }

    public final long getChooseTime() {
        return this.chooseTime;
    }

    public final long getCloseIntervalSeconds() {
        return this.closeIntervalSeconds;
    }

    public final long getCloseTime() {
        return this.closeTime;
    }

    public final String getId() {
        return this.f52323id;
    }

    public final long getShowIntervalSeconds() {
        return this.showIntervalSeconds;
    }

    public final long getShowTime() {
        return this.showTime;
    }

    public int hashCode() {
        return (((((((((((this.f52323id.hashCode() * 31) + s.a(this.showTime)) * 31) + s.a(this.closeTime)) * 31) + s.a(this.chooseTime)) * 31) + s.a(this.showIntervalSeconds)) * 31) + s.a(this.closeIntervalSeconds)) * 31) + s.a(this.chooseIntervalSeconds);
    }

    public final void setChooseTime(long j11) {
        this.chooseTime = j11;
    }

    public final void setCloseTime(long j11) {
        this.closeTime = j11;
    }

    public final void setShowTime(long j11) {
        this.showTime = j11;
    }

    public String toString() {
        String str = this.f52323id;
        long j11 = this.showTime;
        long j12 = this.closeTime;
        long j13 = this.chooseTime;
        long j14 = this.showIntervalSeconds;
        long j15 = this.closeIntervalSeconds;
        long j16 = this.chooseIntervalSeconds;
        return "HomePreferencesIntervalTimeDbBean(id=" + str + ", showTime=" + j11 + ", closeTime=" + j12 + ", chooseTime=" + j13 + ", showIntervalSeconds=" + j14 + ", closeIntervalSeconds=" + j15 + ", chooseIntervalSeconds=" + j16 + ")";
    }
}
