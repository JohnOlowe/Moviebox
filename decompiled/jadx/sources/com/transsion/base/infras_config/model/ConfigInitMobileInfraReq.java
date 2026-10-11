package com.transsion.base.infras_config.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/transsion/base/infras_config/model/ConfigInitMobileInfraReq;", "", "sourceVersions", "", "Lcom/transsion/base/infras_config/model/ConfigLocalState;", "version", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getSourceVersions", "()Ljava/util/List;", "getVersion", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "base_infras_config_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ConfigInitMobileInfraReq {
    @SerializedName("sourceVersions")
    private final List<ConfigLocalState> sourceVersions;
    @SerializedName("version")
    private final String version;

    public ConfigInitMobileInfraReq() {
        this((List) null, (String) null, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ConfigInitMobileInfraReq copy$default(ConfigInitMobileInfraReq configInitMobileInfraReq, List<ConfigLocalState> list, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = configInitMobileInfraReq.sourceVersions;
        }
        if ((i11 & 2) != 0) {
            str = configInitMobileInfraReq.version;
        }
        return configInitMobileInfraReq.copy(list, str);
    }

    public final List<ConfigLocalState> component1() {
        return this.sourceVersions;
    }

    public final String component2() {
        return this.version;
    }

    public final ConfigInitMobileInfraReq copy(List<ConfigLocalState> list, String str) {
        return new ConfigInitMobileInfraReq(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConfigInitMobileInfraReq)) {
            return false;
        }
        ConfigInitMobileInfraReq configInitMobileInfraReq = (ConfigInitMobileInfraReq) obj;
        if (Intrinsics.c(this.sourceVersions, configInitMobileInfraReq.sourceVersions) && Intrinsics.c(this.version, configInitMobileInfraReq.version)) {
            return true;
        }
        return false;
    }

    public final List<ConfigLocalState> getSourceVersions() {
        return this.sourceVersions;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int i11;
        List<ConfigLocalState> list = this.sourceVersions;
        int i12 = 0;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        int i13 = i11 * 31;
        String str = this.version;
        if (str != null) {
            i12 = str.hashCode();
        }
        return i13 + i12;
    }

    public String toString() {
        return "ConfigInitMobileInfraReq(sourceVersions=" + this.sourceVersions + ", version=" + this.version + ')';
    }

    public ConfigInitMobileInfraReq(List<ConfigLocalState> list, String str) {
        this.sourceVersions = list;
        this.version = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ConfigInitMobileInfraReq(List list, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : str);
    }
}
