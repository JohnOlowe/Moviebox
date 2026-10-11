package com.transsion.home.bean;

import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/transsion/home/bean/HomePreferencesContentItem;", "", "name", "", "value", "isSelect", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getName", "()Ljava/lang/String;", "getValue", "()Z", "setSelect", "(Z)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class HomePreferencesContentItem {
    public static final int $stable = 8;
    @SerializedName("isSelect")
    private boolean isSelect;
    @SerializedName("name")
    private final String name;
    @SerializedName("value")
    private final String value;

    public HomePreferencesContentItem(String str, String str2, boolean z10) {
        Intrinsics.h(str, "name");
        Intrinsics.h(str2, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        this.name = str;
        this.value = str2;
        this.isSelect = z10;
    }

    public static /* synthetic */ HomePreferencesContentItem copy$default(HomePreferencesContentItem homePreferencesContentItem, String str, String str2, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = homePreferencesContentItem.name;
        }
        if ((i11 & 2) != 0) {
            str2 = homePreferencesContentItem.value;
        }
        if ((i11 & 4) != 0) {
            z10 = homePreferencesContentItem.isSelect;
        }
        return homePreferencesContentItem.copy(str, str2, z10);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.value;
    }

    public final boolean component3() {
        return this.isSelect;
    }

    public final HomePreferencesContentItem copy(String str, String str2, boolean z10) {
        Intrinsics.h(str, "name");
        Intrinsics.h(str2, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        return new HomePreferencesContentItem(str, str2, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomePreferencesContentItem)) {
            return false;
        }
        HomePreferencesContentItem homePreferencesContentItem = (HomePreferencesContentItem) obj;
        if (Intrinsics.c(this.name, homePreferencesContentItem.name) && Intrinsics.c(this.value, homePreferencesContentItem.value) && this.isSelect == homePreferencesContentItem.isSelect) {
            return true;
        }
        return false;
    }

    public final String getName() {
        return this.name;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + this.value.hashCode()) * 31) + e.a(this.isSelect);
    }

    public final boolean isSelect() {
        return this.isSelect;
    }

    public final void setSelect(boolean z10) {
        this.isSelect = z10;
    }

    public String toString() {
        String str = this.name;
        String str2 = this.value;
        boolean z10 = this.isSelect;
        return "HomePreferencesContentItem(name=" + str + ", value=" + str2 + ", isSelect=" + z10 + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ HomePreferencesContentItem(String str, String str2, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i11 & 4) != 0 ? false : z10);
    }
}
