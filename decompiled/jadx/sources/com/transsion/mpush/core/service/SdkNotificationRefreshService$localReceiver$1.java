package com.transsion.mpush.core.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import kotlin.Metadata;
import lg.a;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/transsion/mpush/core/service/SdkNotificationRefreshService$localReceiver$1", "Landroid/content/BroadcastReceiver;", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "MBPush_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SdkNotificationRefreshService$localReceiver$1 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ SdkNotificationRefreshService f56482a;

    SdkNotificationRefreshService$localReceiver$1(SdkNotificationRefreshService sdkNotificationRefreshService) {
        this.f56482a = sdkNotificationRefreshService;
    }

    public void onReceive(Context context, Intent intent) {
        Parcelable parcelable;
        if (intent != null) {
            parcelable = intent.getParcelableExtra("message");
        } else {
            parcelable = null;
        }
        a.C0299a aVar = a.f27369a;
        a.C0299a.f(aVar, "SdkNoticeRefresh", "[SdkNotificationRefreshService] onReceive -> Msg: " + parcelable, false, 4, (Object) null);
        this.f56482a.i(parcelable);
    }
}
