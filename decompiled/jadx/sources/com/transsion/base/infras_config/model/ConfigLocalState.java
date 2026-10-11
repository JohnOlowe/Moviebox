package com.transsion.base.infras_config.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/transsion/base/infras_config/model/ConfigLocalState;", "", "sourceType", "Lcom/transsion/base/infras_config/model/InfrasSourceType;", "curVersion", "", "<init>", "(Lcom/transsion/base/infras_config/model/InfrasSourceType;Ljava/lang/String;)V", "getSourceType", "()Lcom/transsion/base/infras_config/model/InfrasSourceType;", "getCurVersion", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "base_infras_config_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ConfigLocalState {
    @SerializedName("curVersion")
    private final String curVersion;
    @SerializedName("sourceType")
    private final InfrasSourceType sourceType;

    public ConfigLocalState(InfrasSourceType infrasSourceType, String str) {
        Intrinsics.h(infrasSourceType, "sourceType");
        this.sourceType = infrasSourceType;
        this.curVersion = str;
    }

    public static /* synthetic */ ConfigLocalState copy$default(ConfigLocalState configLocalState, InfrasSourceType infrasSourceType, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            infrasSourceType = configLocalState.sourceType;
        }
        if ((i11 & 2) != 0) {
            str = configLocalState.curVersion;
        }
        return configLocalState.copy(infrasSourceType, str);
    }

    public final InfrasSourceType component1() {
        return this.sourceType;
    }

    public final String component2() {
        return this.curVersion;
    }

    public final ConfigLocalState copy(InfrasSourceType infrasSourceType, String str) {
        Intrinsics.h(infrasSourceType, "sourceType");
        return new ConfigLocalState(infrasSourceType, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConfigLocalState)) {
            return false;
        }
        ConfigLocalState configLocalState = (ConfigLocalState) obj;
        if (this.sourceType == configLocalState.sourceType && Intrinsics.c(this.curVersion, configLocalState.curVersion)) {
            return true;
        }
        return false;
    }

    public final String getCurVersion() {
        return this.curVersion;
    }

    public final InfrasSourceType getSourceType() {
        return this.sourceType;
    }

    public int hashCode() {
        int i11;
        int hashCode = this.sourceType.hashCode() * 31;
        String str = this.curVersion;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        return hashCode + i11;
    }

    public String toString() {
        return "ConfigLocalState(sourceType=" + this.sourceType + ", curVersion=" + this.curVersion + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ConfigLocalState(InfrasSourceType infrasSourceType, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(infrasSourceType, (i11 & 2) != 0 ? null : str);
    }
}
