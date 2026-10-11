package com.transsion.home.tv;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import rl.e;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/transsion/home/tv/TVChannelHomeViewModel$localeChangedReceiver$1", "Landroid/content/BroadcastReceiver;", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TVChannelHomeViewModel$localeChangedReceiver$1 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ TVChannelHomeViewModel f54658a;

    TVChannelHomeViewModel$localeChangedReceiver$1(TVChannelHomeViewModel tVChannelHomeViewModel) {
        this.f54658a = tVChannelHomeViewModel;
    }

    public void onReceive(Context context, Intent intent) {
        Intrinsics.h(context, "context");
        Intrinsics.h(intent, "intent");
        e.f63050a.b().remove("default_tv_country");
        this.f54658a.q().n((Object) null);
        a.f27369a.c("TVChannelHomeViewModel", "locale changed, clear cached tv country", false);
    }
}
