package com.transsion.upgradesdk.net;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;
import zv.f;

/* compiled from: source */
public final class g extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f68735a;

    public g(f fVar) {
        this.f68735a = fVar;
    }

    public final void onReceive(Context context, Intent intent) {
        String str;
        if (intent != null) {
            try {
                str = intent.getAction();
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        } else {
            str = null;
        }
        if (Intrinsics.c(str, "android.net.conn.CONNECTIVITY_CHANGE")) {
            f.b(this.f68735a);
            throw null;
        }
    }
}
