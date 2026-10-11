package com.transsion.memberapi;

import androidx.annotation.Keep;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/transsion/memberapi/EntitlementsBean;", "Ljava/io/Serializable;", "entitlementKey", "", "properties", "", "Lcom/transsion/memberapi/PropertiesBean;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getEntitlementKey", "()Ljava/lang/String;", "setEntitlementKey", "(Ljava/lang/String;)V", "getProperties", "()Ljava/util/List;", "setProperties", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class EntitlementsBean implements Serializable {
    private String entitlementKey;
    private List<PropertiesBean> properties;

    public EntitlementsBean(String str, List<PropertiesBean> list) {
        this.entitlementKey = str;
        this.properties = list;
    }

    public static /* synthetic */ EntitlementsBean copy$default(EntitlementsBean entitlementsBean, String str, List<PropertiesBean> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = entitlementsBean.entitlementKey;
        }
        if ((i11 & 2) != 0) {
            list = entitlementsBean.properties;
        }
        return entitlementsBean.copy(str, list);
    }

    public final String component1() {
        return this.entitlementKey;
    }

    public final List<PropertiesBean> component2() {
        return this.properties;
    }

    public final EntitlementsBean copy(String str, List<PropertiesBean> list) {
        return new EntitlementsBean(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntitlementsBean)) {
            return false;
        }
        EntitlementsBean entitlementsBean = (EntitlementsBean) obj;
        if (Intrinsics.c(this.entitlementKey, entitlementsBean.entitlementKey) && Intrinsics.c(this.properties, entitlementsBean.properties)) {
            return true;
        }
        return false;
    }

    public final String getEntitlementKey() {
        return this.entitlementKey;
    }

    public final List<PropertiesBean> getProperties() {
        return this.properties;
    }

    public int hashCode() {
        int i11;
        String str = this.entitlementKey;
        int i12 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i13 = i11 * 31;
        List<PropertiesBean> list = this.properties;
        if (list != null) {
            i12 = list.hashCode();
        }
        return i13 + i12;
    }

    public final void setEntitlementKey(String str) {
        this.entitlementKey = str;
    }

    public final void setProperties(List<PropertiesBean> list) {
        this.properties = list;
    }

    public String toString() {
        String str = this.entitlementKey;
        List<PropertiesBean> list = this.properties;
        return "EntitlementsBean(entitlementKey=" + str + ", properties=" + list + ")";
    }
}
