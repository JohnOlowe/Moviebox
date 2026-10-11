package com.transsion.videofloat.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/transsion/videofloat/manager/VideoPipManagerImp$pipActionReceiver$1", "Landroid/content/BroadcastReceiver;", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "VideoFloat_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class VideoPipManagerImp$pipActionReceiver$1 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ VideoPipManagerImp f70039a;

    VideoPipManagerImp$pipActionReceiver$1(VideoPipManagerImp videoPipManagerImp) {
        this.f70039a = videoPipManagerImp;
    }

    public void onReceive(Context context, Intent intent) {
        String str;
        a.C0299a aVar = a.f27369a;
        String t11 = this.f70039a.f70015b;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        a.C0299a.v(aVar, "VideoFloat-pip", t11 + " --pipActionReceiver action:" + str, false, 4, (Object) null);
        if (intent != null && Intrinsics.c(intent.getAction(), "pip_action_control")) {
            int intExtra = intent.getIntExtra("control_type", 0);
            String t12 = this.f70039a.f70015b;
            a.C0299a.r(aVar, "VideoFloat-pip", new String[]{t12 + " --pipActionReceiver controlType:" + intExtra}, false, 4, (Object) null);
            if (intExtra == 1) {
                this.f70039a.M();
            } else if (intExtra == 2) {
                this.f70039a.H(true);
            } else if (intExtra == 3) {
                this.f70039a.H(false);
            }
        }
    }
}
