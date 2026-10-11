package com.transsion.home.hashtag.model;

import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/transsion/home/hashtag/model/HashTagTab;", "", "id", "", "name", "selected", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getName", "getSelected", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class HashTagTab {
    public static final int $stable = 0;

    /* renamed from: id  reason: collision with root package name */
    private final String f54629id;
    private final String name;
    private final boolean selected;

    public HashTagTab(String str, String str2, boolean z10) {
        Intrinsics.h(str, "id");
        Intrinsics.h(str2, "name");
        this.f54629id = str;
        this.name = str2;
        this.selected = z10;
    }

    public static /* synthetic */ HashTagTab copy$default(HashTagTab hashTagTab, String str, String str2, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = hashTagTab.f54629id;
        }
        if ((i11 & 2) != 0) {
            str2 = hashTagTab.name;
        }
        if ((i11 & 4) != 0) {
            z10 = hashTagTab.selected;
        }
        return hashTagTab.copy(str, str2, z10);
    }

    public final String component1() {
        return this.f54629id;
    }

    public final String component2() {
        return this.name;
    }

    public final boolean component3() {
        return this.selected;
    }

    public final HashTagTab copy(String str, String str2, boolean z10) {
        Intrinsics.h(str, "id");
        Intrinsics.h(str2, "name");
        return new HashTagTab(str, str2, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HashTagTab)) {
            return false;
        }
        HashTagTab hashTagTab = (HashTagTab) obj;
        if (Intrinsics.c(this.f54629id, hashTagTab.f54629id) && Intrinsics.c(this.name, hashTagTab.name) && this.selected == hashTagTab.selected) {
            return true;
        }
        return false;
    }

    public final String getId() {
        return this.f54629id;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public int hashCode() {
        return (((this.f54629id.hashCode() * 31) + this.name.hashCode()) * 31) + e.a(this.selected);
    }

    public String toString() {
        String str = this.f54629id;
        String str2 = this.name;
        boolean z10 = this.selected;
        return "HashTagTab(id=" + str + ", name=" + str2 + ", selected=" + z10 + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ HashTagTab(String str, String str2, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i11 & 4) != 0 ? false : z10);
    }
}
