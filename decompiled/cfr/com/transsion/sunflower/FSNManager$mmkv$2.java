/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sunflower;

import com.tencent.mmkv.MMKV;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class FSNManager$mmkv$2
extends Lambda
implements Function0 {
    public static final FSNManager$mmkv$2 INSTANCE;

    static {
        FSNManager$mmkv$2 fSNManager$mmkv$2;
        INSTANCE = fSNManager$mmkv$2 = new FSNManager$mmkv$2();
    }

    FSNManager$mmkv$2() {
        super(0);
    }

    public final MMKV invoke() {
        return MMKV.I("sunflower_app");
    }
}

