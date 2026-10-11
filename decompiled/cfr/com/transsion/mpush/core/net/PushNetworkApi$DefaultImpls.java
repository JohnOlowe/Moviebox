/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.net;

import com.transsion.mpush.core.net.PushNetworkApi;
import kotlin.coroutines.Continuation;
import vg.a;

public final class PushNetworkApi$DefaultImpls {
    public static /* synthetic */ Object getLocalNotifications$default(PushNetworkApi object, String string2, String string3, Continuation continuation, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 2) != 0) {
                string3 = a.a.a();
            }
            return object.getLocalNotifications(string2, string3, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLocalNotifications");
        throw object;
    }

    public static /* synthetic */ Object getPermanentPushData$default(PushNetworkApi object, String string2, String string3, String string4, String string5, Continuation continuation, int n8, Object object2) {
        if (object2 == null) {
            int n9 = n8 & 2;
            if (n9 != 0) {
                string3 = a.a.a();
            }
            String string6 = string3;
            int n10 = n8 & 4;
            if (n10 != 0) {
                string4 = "1";
            }
            String string7 = string4;
            n10 = n8 & 8;
            if (n10 != 0) {
                string5 = "30";
            }
            return object.getPermanentPushData(string2, string6, string7, string5, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPermanentPushData");
        throw object;
    }
}

