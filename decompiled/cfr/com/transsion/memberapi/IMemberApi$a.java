/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.app.Activity;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberSource;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import zm.b;

public abstract class IMemberApi$a {
    public static /* synthetic */ void a(IMemberApi object, Function0 function0, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                function0 = null;
            }
            object.C(function0);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkShowAdState");
        throw object;
    }

    public static /* synthetic */ void b(IMemberApi object, Function2 function2, Function0 function0, int n8, Object object2) {
        if (object2 == null) {
            int n9 = n8 & 1;
            if (n9 != 0) {
                function2 = null;
            }
            if ((n8 &= 2) != 0) {
                function0 = null;
            }
            object.A(function2, function0);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: claimMemberShipReward");
        throw object;
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ void c(IMemberApi object, Activity activity, MemberSource memberSource, b b9, boolean bl, String string2, int n8, Object object2) {
        void var7_9;
        if (var7_9 == null) {
            String string3;
            boolean bl2;
            void var6_8;
            int n9 = var6_8 & 8;
            if (n9 != 0) {
                bl2 = false;
            }
            void var9_11 = bl2;
            int n10 = var6_8 & 0x10;
            if (n10 != 0) {
                string3 = "";
            }
            object.a(activity, memberSource, b9, (boolean)var9_11, string3);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startMemberPage");
        throw object;
    }
}

