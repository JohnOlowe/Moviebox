/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sunflower;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class FSNManager$getShowListTime$1
extends Lambda
implements Function1 {
    final /* synthetic */ long $sevenDaysAgo;

    FSNManager$getShowListTime$1(long l8) {
        this.$sevenDaysAgo = l8;
        super(1);
    }

    public final Boolean invoke(long l8) {
        long l9 = this.$sevenDaysAgo;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        l11 = l11 < 0 ? (long)1 : (long)0;
        return (boolean)l11;
    }
}

