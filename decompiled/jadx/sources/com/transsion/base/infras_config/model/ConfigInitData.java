package com.transsion.base.infras_config.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/transsion/base/infras_config/model/ConfigInitData;", "", "version", "", "items", "", "Lcom/transsion/base/infras_config/model/ConfigInitDataItem;", "code", "Lcom/transsion/base/infras_config/model/ConfigInitRspCode;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/transsion/base/infras_config/model/ConfigInitRspCode;)V", "getVersion", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "getCode", "()Lcom/transsion/base/infras_config/model/ConfigInitRspCode;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "base_infras_config_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ConfigInitData {
    @SerializedName("code")
    private final ConfigInitRspCode code;
    @SerializedName("items")
    private final List<ConfigInitDataItem> items;
    @SerializedName("version")
    private final String version;

    public ConfigInitData() {
        this((String) null, (List) null, (ConfigInitRspCode) null, 7, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ConfigInitData copy$default(ConfigInitData configInitData, String str, List<ConfigInitDataItem> list, ConfigInitRspCode configInitRspCode, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = configInitData.version;
        }
        if ((i11 & 2) != 0) {
            list = configInitData.items;
        }
        if ((i11 & 4) != 0) {
            configInitRspCode = configInitData.code;
        }
        return configInitData.copy(str, list, configInitRspCode);
    }

    public final String component1() {
        return this.version;
    }

    public final List<ConfigInitDataItem> component2() {
        return this.items;
    }

    public final ConfigInitRspCode component3() {
        return this.code;
    }

    public final ConfigInitData copy(String str, List<ConfigInitDataItem> list, ConfigInitRspCode configInitRspCode) {
        return new ConfigInitData(str, list, configInitRspCode);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConfigInitData)) {
            return false;
        }
        ConfigInitData configInitData = (ConfigInitData) obj;
        if (Intrinsics.c(this.version, configInitData.version) && Intrinsics.c(this.items, configInitData.items) && this.code == configInitData.code) {
            return true;
        }
        return false;
    }

    public final ConfigInitRspCode getCode() {
        return this.code;
    }

    public final List<ConfigInitDataItem> getItems() {
        return this.items;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int i11;
        int i12;
        String str = this.version;
        int i13 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i14 = i11 * 31;
        List<ConfigInitDataItem> list = this.items;
        if (list == null) {
            i12 = 0;
        } else {
            i12 = list.hashCode();
        }
        int i15 = (i14 + i12) * 31;
        ConfigInitRspCode configInitRspCode = this.code;
        if (configInitRspCode != null) {
            i13 = configInitRspCode.hashCode();
        }
        return i15 + i13;
    }

    public String toString() {
        return "ConfigInitData(version=" + this.version + ", items=" + this.items + ", code=" + this.code + ')';
    }

    public ConfigInitData(String str, List<ConfigInitDataItem> list, ConfigInitRspCode configInitRspCode) {
        this.version = str;
        this.items = list;
        this.code = configInitRspCode;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ConfigInitData(String str, List list, ConfigInitRspCode configInitRspCode, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : list, (i11 & 4) != 0 ? null : configInitRspCode);
    }
}
