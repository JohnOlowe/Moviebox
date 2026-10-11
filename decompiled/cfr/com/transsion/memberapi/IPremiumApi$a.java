/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.MemberSource;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import zm.b;
import zm.f;

public abstract class IPremiumApi$a {
    public static /* synthetic */ View a(IPremiumApi iPremiumApi, Context context, int n8, Function0 function0, Function0 function02, MemberSource memberSource, Function2 function2, String string2, String string3, String string4, String string5, int n9, Object object) {
        int n10 = n9;
        if (object == null) {
            int n11 = n9 & 4;
            Function0 function03 = n11 != 0 ? null : function0;
            n11 = n10 & 8;
            Function0 function04 = n11 != 0 ? null : function02;
            n11 = n10 & 0x10;
            MemberSource memberSource2 = n11 != 0 ? null : memberSource;
            n11 = n10 & 0x20;
            Function2 function22 = n11 != 0 ? null : function2;
            n11 = n10 & 0x40;
            String string6 = n11 != 0 ? null : string2;
            n11 = n10 & 0x80;
            String string7 = n11 != 0 ? null : string3;
            n11 = n10 & 0x100;
            String string8 = n11 != 0 ? null : string4;
            String string9 = (n10 &= 0x200) != 0 ? null : string5;
            return iPremiumApi.r(context, n8, function03, function04, memberSource2, function22, string6, string7, string8, string9);
        }
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMemberLayoutView");
        throw unsupportedOperationException;
    }

    public static /* synthetic */ void b(IPremiumApi iPremiumApi, Context context, f object, Function0 object2, String object3, String object4, String string2, String string3, int n8, Object object5) {
        if (object5 == null) {
            f f9;
            int n9 = n8 & 2;
            Function0 function0 = null;
            if (n9 != 0) {
                n9 = 0;
                f9 = null;
            } else {
                f9 = object;
            }
            int n10 = n8 & 4;
            if (n10 == 0) {
                function0 = object2;
            }
            n10 = n8 & 8;
            String string4 = "";
            Object object6 = n10 != 0 ? string4 : object3;
            int n11 = n8 & 0x10;
            Object object7 = n11 != 0 ? string4 : object4;
            int n12 = n8 & 0x20;
            String string5 = n12 != 0 ? string4 : string2;
            int n13 = n8 & 0x40;
            if (n13 == 0) {
                string4 = string3;
            }
            object = iPremiumApi;
            object2 = context;
            object3 = f9;
            object4 = function0;
            string2 = object6;
            string3 = object7;
            object5 = string4;
            iPremiumApi.h(context, f9, function0, (String)object6, (String)object7, string5, string4);
            return;
        }
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showMemberProDialog");
        throw unsupportedOperationException;
    }

    public static /* synthetic */ void c(IPremiumApi iPremiumApi, Context context, String string2, Function0 function0, Function0 function02, Function0 function03, Function1 function1, int n8, Object object) {
        if (object == null) {
            int n9 = n8 & 4;
            Function0 function04 = n9 != 0 ? null : function0;
            n9 = n8 & 8;
            Function0 function05 = n9 != 0 ? null : function02;
            n9 = n8 & 0x10;
            Function0 function06 = n9 != 0 ? null : function03;
            n9 = n8 & 0x20;
            Function1 function12 = n9 != 0 ? null : function1;
            iPremiumApi.d(context, string2, function04, function05, function06, function12);
            return;
        }
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showMemberPromotionDialog");
        throw unsupportedOperationException;
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ void d(IPremiumApi object, Activity activity, MemberSource memberSource, b b9, boolean bl, String string2, int n8, Object object2) {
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

