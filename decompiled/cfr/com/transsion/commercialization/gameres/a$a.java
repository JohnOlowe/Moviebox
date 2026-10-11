/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.gameres;

import com.transsion.bean.GameInfoType;
import com.transsion.commercialization.gameres.a;
import com.transsion.commercialization.gameres.a$a$a;
import com.transsion.commercialization.gameres.aha.AHAGameResLoader;
import com.transsion.commercialization.gameres.ps.PSGameResLoader;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

public final class a$a {
    static final /* synthetic */ a$a a;

    static {
        a$a a$a;
        a = a$a = new a$a();
    }

    private a$a() {
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public final a a(GameInfoType object) {
        void var1_5;
        Intrinsics.h(object, "type");
        int[] nArray = a$a$a.a;
        int n8 = ((Enum)object).ordinal();
        n8 = nArray[n8];
        int n9 = 1;
        if (n8 == n9) {
            AHAGameResLoader aHAGameResLoader = new AHAGameResLoader();
            return var1_5;
        }
        n9 = 2;
        if (n8 == n9) {
            PSGameResLoader pSGameResLoader = new PSGameResLoader();
            return var1_5;
        }
        NoWhenBranchMatchedException noWhenBranchMatchedException = new NoWhenBranchMatchedException();
        throw noWhenBranchMatchedException;
    }
}

