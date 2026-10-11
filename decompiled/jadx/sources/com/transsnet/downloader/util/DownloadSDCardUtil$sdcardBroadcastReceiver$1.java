package com.transsnet.downloader.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import my.e;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/transsnet/downloader/util/DownloadSDCardUtil$sdcardBroadcastReceiver$1", "Landroid/content/BroadcastReceiver;", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownloadSDCardUtil$sdcardBroadcastReceiver$1 extends BroadcastReceiver {
    DownloadSDCardUtil$sdcardBroadcastReceiver$1() {
    }

    public void onReceive(Context context, Intent intent) {
        Intrinsics.h(intent, "intent");
        String action = intent.getAction();
        if (action != null) {
            Class<e> cls = e.class;
            Class<DownloadRefreshEvent> cls2 = DownloadRefreshEvent.class;
            Class cls3 = FlowEventBus.class;
            switch (action.hashCode()) {
                case -1665311200:
                    if (!action.equals("android.intent.action.MEDIA_REMOVED")) {
                        return;
                    }
                    break;
                case -1514214344:
                    if (action.equals("android.intent.action.MEDIA_MOUNTED")) {
                        DownloadSDCardUtil.f2278a.d(true);
                        a.f27369a.c("DownloadSDCard", "SD/TF卡已插入", true);
                        DownloadRefreshEvent downloadRefreshEvent = new DownloadRefreshEvent("", "", false, false, 12, (DefaultConstructorMarker) null);
                        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
                        String name = cls2.getName();
                        Intrinsics.g(name, "getName(...)");
                        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls3)).postEvent(name, downloadRefreshEvent, 0);
                        e eVar = new e(true, false);
                        String name2 = cls.getName();
                        Intrinsics.g(name2, "getName(...)");
                        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls3)).postEvent(name2, eVar, 0);
                        return;
                    }
                    return;
                case -963871873:
                    if (!action.equals("android.intent.action.MEDIA_UNMOUNTED")) {
                        return;
                    }
                    break;
                case 2045140818:
                    if (!action.equals("android.intent.action.MEDIA_BAD_REMOVAL")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            DownloadSDCardUtil.f2278a.d(false);
            a.f27369a.c("DownloadSDCard", "SD/TF卡已拔出", true);
            DownloadRefreshEvent downloadRefreshEvent2 = new DownloadRefreshEvent("", "", false, false, 12, (DefaultConstructorMarker) null);
            AppScopeVMlProvider appScopeVMlProvider2 = AppScopeVMlProvider.INSTANCE;
            String name3 = cls2.getName();
            Intrinsics.g(name3, "getName(...)");
            ((FlowEventBus) appScopeVMlProvider2.getApplicationScopeViewModel(cls3)).postEvent(name3, downloadRefreshEvent2, 0);
            e eVar2 = new e(true, false);
            String name4 = cls.getName();
            Intrinsics.g(name4, "getName(...)");
            ((FlowEventBus) appScopeVMlProvider2.getApplicationScopeViewModel(cls3)).postEvent(name4, eVar2, 0);
        }
    }
}
