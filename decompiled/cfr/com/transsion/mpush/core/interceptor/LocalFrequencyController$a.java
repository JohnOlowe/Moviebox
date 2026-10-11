/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.interceptor;

import com.transsion.mpush.api.LocalPushMessage;
import kotlin.jvm.internal.Intrinsics;

final class LocalFrequencyController$a {
    private final LocalPushMessage a;
    private final int b;

    public LocalFrequencyController$a(LocalPushMessage localPushMessage, int n8) {
        Intrinsics.h(localPushMessage, "message");
        this.a = localPushMessage;
        this.b = n8;
    }

    public final LocalPushMessage a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof LocalFrequencyController$a;
        if (n8 == 0) {
            return false;
        }
        object = (LocalFrequencyController$a)object;
        LocalPushMessage localPushMessage = this.a;
        LocalPushMessage localPushMessage2 = ((LocalFrequencyController$a)object).a;
        n8 = Intrinsics.c(localPushMessage, localPushMessage2);
        if (n8 == 0) {
            return false;
        }
        n8 = this.b;
        int n9 = ((LocalFrequencyController$a)object).b;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8 = this.a.hashCode() * 31;
        int n9 = this.b;
        return n8 + n9;
    }

    public String toString() {
        LocalPushMessage localPushMessage = this.a;
        int n8 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TimedMessage(message=");
        stringBuilder.append(localPushMessage);
        stringBuilder.append(", pushSeconds=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

