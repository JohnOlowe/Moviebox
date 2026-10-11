package com.transsion.edcation.bean;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/transsion/edcation/bean/InterestBean;", "Ljava/io/Serializable;", "id", "", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Education_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class InterestBean implements Serializable {

    /* renamed from: id  reason: collision with root package name */
    private final String f53261id;
    private final String name;

    public InterestBean(String str, String str2) {
        this.f53261id = str;
        this.name = str2;
    }

    public static /* synthetic */ InterestBean copy$default(InterestBean interestBean, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = interestBean.f53261id;
        }
        if ((i11 & 2) != 0) {
            str2 = interestBean.name;
        }
        return interestBean.copy(str, str2);
    }

    public final String component1() {
        return this.f53261id;
    }

    public final String component2() {
        return this.name;
    }

    public final InterestBean copy(String str, String str2) {
        return new InterestBean(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterestBean)) {
            return false;
        }
        InterestBean interestBean = (InterestBean) obj;
        if (Intrinsics.c(this.f53261id, interestBean.f53261id) && Intrinsics.c(this.name, interestBean.name)) {
            return true;
        }
        return false;
    }

    public final String getId() {
        return this.f53261id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int i11;
        String str = this.f53261id;
        int i12 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i13 = i11 * 31;
        String str2 = this.name;
        if (str2 != null) {
            i12 = str2.hashCode();
        }
        return i13 + i12;
    }

    public String toString() {
        String str = this.f53261id;
        String str2 = this.name;
        return "InterestBean(id=" + str + ", name=" + str2 + ")";
    }
}
