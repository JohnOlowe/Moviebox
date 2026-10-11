package com.transsion.baselib.db.consume;

import androidx.annotation.Keep;
import androidx.collection.s;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003J=\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020\tHÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006("}, d2 = {"Lcom/transsion/baselib/db/consume/ConsumeBean;", "Ljava/io/Serializable;", "id", "", "updateTimeStamp", "", "dataType", "appVersion", "consumeJson", "", "<init>", "(IJIILjava/lang/String;)V", "getId", "()I", "setId", "(I)V", "getUpdateTimeStamp", "()J", "setUpdateTimeStamp", "(J)V", "getDataType", "setDataType", "getAppVersion", "setAppVersion", "getConsumeJson", "()Ljava/lang/String;", "setConsumeJson", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ConsumeBean implements Serializable {
    private int appVersion;
    private String consumeJson;
    private int dataType;

    /* renamed from: id  reason: collision with root package name */
    private int f52317id;
    private long updateTimeStamp;

    public ConsumeBean(int i11, long j11, int i12, int i13, String str) {
        this.f52317id = i11;
        this.updateTimeStamp = j11;
        this.dataType = i12;
        this.appVersion = i13;
        this.consumeJson = str;
    }

    public static /* synthetic */ ConsumeBean copy$default(ConsumeBean consumeBean, int i11, long j11, int i12, int i13, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i11 = consumeBean.f52317id;
        }
        if ((i14 & 2) != 0) {
            j11 = consumeBean.updateTimeStamp;
        }
        long j12 = j11;
        if ((i14 & 4) != 0) {
            i12 = consumeBean.dataType;
        }
        int i15 = i12;
        if ((i14 & 8) != 0) {
            i13 = consumeBean.appVersion;
        }
        int i16 = i13;
        if ((i14 & 16) != 0) {
            str = consumeBean.consumeJson;
        }
        return consumeBean.copy(i11, j12, i15, i16, str);
    }

    public final int component1() {
        return this.f52317id;
    }

    public final long component2() {
        return this.updateTimeStamp;
    }

    public final int component3() {
        return this.dataType;
    }

    public final int component4() {
        return this.appVersion;
    }

    public final String component5() {
        return this.consumeJson;
    }

    public final ConsumeBean copy(int i11, long j11, int i12, int i13, String str) {
        return new ConsumeBean(i11, j11, i12, i13, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConsumeBean)) {
            return false;
        }
        ConsumeBean consumeBean = (ConsumeBean) obj;
        if (this.f52317id == consumeBean.f52317id && this.updateTimeStamp == consumeBean.updateTimeStamp && this.dataType == consumeBean.dataType && this.appVersion == consumeBean.appVersion && Intrinsics.c(this.consumeJson, consumeBean.consumeJson)) {
            return true;
        }
        return false;
    }

    public final int getAppVersion() {
        return this.appVersion;
    }

    public final String getConsumeJson() {
        return this.consumeJson;
    }

    public final int getDataType() {
        return this.dataType;
    }

    public final int getId() {
        return this.f52317id;
    }

    public final long getUpdateTimeStamp() {
        return this.updateTimeStamp;
    }

    public int hashCode() {
        int i11;
        int a11 = ((((((this.f52317id * 31) + s.a(this.updateTimeStamp)) * 31) + this.dataType) * 31) + this.appVersion) * 31;
        String str = this.consumeJson;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        return a11 + i11;
    }

    public final void setAppVersion(int i11) {
        this.appVersion = i11;
    }

    public final void setConsumeJson(String str) {
        this.consumeJson = str;
    }

    public final void setDataType(int i11) {
        this.dataType = i11;
    }

    public final void setId(int i11) {
        this.f52317id = i11;
    }

    public final void setUpdateTimeStamp(long j11) {
        this.updateTimeStamp = j11;
    }

    public String toString() {
        int i11 = this.f52317id;
        long j11 = this.updateTimeStamp;
        int i12 = this.dataType;
        int i13 = this.appVersion;
        String str = this.consumeJson;
        return "ConsumeBean(id=" + i11 + ", updateTimeStamp=" + j11 + ", dataType=" + i12 + ", appVersion=" + i13 + ", consumeJson=" + str + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ConsumeBean(int i11, long j11, int i12, int i13, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? 0 : i11, j11, i12, i13, (i14 & 16) != 0 ? "" : str);
    }
}
