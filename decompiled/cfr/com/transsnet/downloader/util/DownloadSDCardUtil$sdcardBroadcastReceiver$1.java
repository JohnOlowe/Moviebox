/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.transsnet.downloader.util.DownloadSDCardUtil;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import my.e;

public final class DownloadSDCardUtil$sdcardBroadcastReceiver$1
extends BroadcastReceiver {
    DownloadSDCardUtil$sdcardBroadcastReceiver$1() {
    }

    public void onReceive(Context context, Intent intent) {
        block7: {
            Object object = intent;
            Intrinsics.h(intent, "intent");
            Object object2 = intent.getAction();
            if (object2 == null) break block7;
            int n8 = ((String)object2).hashCode();
            Object object3 = e.class;
            Object object4 = DownloadRefreshEvent.class;
            Object object5 = "DownloadSDCard";
            String string2 = "getName(...)";
            Class<FlowEventBus> clazz = FlowEventBus.class;
            long l8 = 0L;
            boolean bl = true;
            switch (n8) {
                default: {
                    break block7;
                }
                case 2045140818: {
                    object = "android.intent.action.MEDIA_BAD_REMOVAL";
                    boolean bl2 = ((String)object2).equals(object);
                    if (bl2) break;
                    break block7;
                }
                case -963871873: {
                    object = "android.intent.action.MEDIA_UNMOUNTED";
                    boolean bl3 = ((String)object2).equals(object);
                    if (bl3) break;
                    break block7;
                }
                case -1514214344: {
                    object = "android.intent.action.MEDIA_MOUNTED";
                    boolean bl4 = ((String)object2).equals(object);
                    if (bl4) {
                        DownloadSDCardUtil.a.d(bl);
                        a.a.c((String)object5, "SD/TF\u5361\u5df2\u63d2\u5165", bl);
                        int n9 = 12;
                        String string3 = "";
                        String string4 = "";
                        object2 = new DownloadRefreshEvent(string3, string4, false, false, n9, null);
                        object = AppScopeVMlProvider.INSTANCE;
                        object5 = (FlowEventBus)((AppScopeVMlProvider)object).getApplicationScopeViewModel(clazz);
                        object4 = ((Class)object4).getName();
                        Intrinsics.g(object4, string2);
                        ((FlowEventBus)object5).postEvent((String)object4, object2, l8);
                        object2 = new e(bl, false);
                        object = (FlowEventBus)((AppScopeVMlProvider)object).getApplicationScopeViewModel(clazz);
                        object3 = ((Class)object3).getName();
                        Intrinsics.g(object3, string2);
                        ((FlowEventBus)object).postEvent((String)object3, object2, l8);
                    }
                    break block7;
                }
                case -1665311200: {
                    object = "android.intent.action.MEDIA_REMOVED";
                    boolean bl5 = ((String)object2).equals(object);
                    if (!bl5) break block7;
                }
            }
            DownloadSDCardUtil.a.d(false);
            a.a.c((String)object5, "SD/TF\u5361\u5df2\u62d4\u51fa", bl);
            int n10 = 12;
            String string5 = "";
            String string6 = "";
            object2 = new DownloadRefreshEvent(string5, string6, false, false, n10, null);
            object = AppScopeVMlProvider.INSTANCE;
            object5 = (FlowEventBus)((AppScopeVMlProvider)object).getApplicationScopeViewModel(clazz);
            object4 = ((Class)object4).getName();
            Intrinsics.g(object4, string2);
            ((FlowEventBus)object5).postEvent((String)object4, object2, l8);
            object2 = new e(bl, false);
            object = (FlowEventBus)((AppScopeVMlProvider)object).getApplicationScopeViewModel(clazz);
            object3 = ((Class)object3).getName();
            Intrinsics.g(object3, string2);
            ((FlowEventBus)object).postEvent((String)object3, object2, l8);
        }
    }
}

