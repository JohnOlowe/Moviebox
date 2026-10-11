package com.transsion.rewardscenterapi;

import androidx.annotation.Keep;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/transsion/rewardscenterapi/Rule;", "Ljava/io/Serializable;", "terms", "", "", "<init>", "(Ljava/util/List;)V", "getTerms", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RewardsCenterApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class Rule implements Serializable {
    private final List<String> terms;

    public Rule() {
        this((List) null, 1, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ Rule copy$default(Rule rule, List<String> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = rule.terms;
        }
        return rule.copy(list);
    }

    public final List<String> component1() {
        return this.terms;
    }

    public final Rule copy(List<String> list) {
        return new Rule(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof Rule) && Intrinsics.c(this.terms, ((Rule) obj).terms)) {
            return true;
        }
        return false;
    }

    public final List<String> getTerms() {
        return this.terms;
    }

    public int hashCode() {
        List<String> list = this.terms;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        List<String> list = this.terms;
        return "Rule(terms=" + list + ")";
    }

    public Rule(List<String> list) {
        this.terms = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Rule(List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list);
    }
}
