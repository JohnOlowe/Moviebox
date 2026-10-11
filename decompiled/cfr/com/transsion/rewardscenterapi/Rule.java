/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class Rule
implements Serializable {
    private final List terms;

    public Rule() {
        this(null, 1, null);
    }

    public Rule(List list2) {
        this.terms = list2;
    }

    public /* synthetic */ Rule(List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            list2 = null;
        }
        this(list2);
    }

    public static /* synthetic */ Rule copy$default(Rule rule, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = rule.terms;
        }
        return rule.copy(list2);
    }

    public final List component1() {
        return this.terms;
    }

    public final Rule copy(List list2) {
        Rule rule = new Rule(list2);
        return rule;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof Rule;
        if (!bl2) {
            return false;
        }
        object = (Rule)object;
        List list2 = this.terms;
        object = ((Rule)object).terms;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getTerms() {
        return this.terms;
    }

    public int hashCode() {
        int n8;
        List list2 = this.terms;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        return n8;
    }

    public String toString() {
        List list2 = this.terms;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Rule(terms=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

