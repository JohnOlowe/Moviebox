package com.transsion.player.mediasession;

import android.content.BroadcastReceiver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/transsion/player/mediasession/MusicIntentReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "", "a", "()Ljava/lang/String;", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "LibPlayer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MusicIntentReceiver extends BroadcastReceiver {
    private final String a() {
        String simpleName = MusicIntentReceiver.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onReceive(android.content.Context r5, android.content.Intent r6) {
        /*
            r4 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.h(r5, r0)
            java.lang.String r5 = "intent"
            kotlin.jvm.internal.Intrinsics.h(r6, r5)
            kotlin.Result$Companion r5 = kotlin.Result.Companion     // Catch:{ all -> 0x0033 }
            java.lang.String r5 = r6.getAction()     // Catch:{ all -> 0x0033 }
            if (r5 == 0) goto L_0x00bc
            int r0 = r5.hashCode()     // Catch:{ all -> 0x0033 }
            r1 = 1997055314(0x7708a552, float:2.7715057E33)
            if (r0 == r1) goto L_0x001d
            goto L_0x00bc
        L_0x001d:
            java.lang.String r0 = "android.intent.action.MEDIA_BUTTON"
            boolean r5 = r5.equals(r0)     // Catch:{ all -> 0x0033 }
            if (r5 == 0) goto L_0x00bc
            android.os.Bundle r5 = r6.getExtras()     // Catch:{ all -> 0x0033 }
            r6 = 0
            if (r5 == 0) goto L_0x0036
            java.lang.String r0 = "android.intent.extra.KEY_EVENT"
            java.lang.Object r5 = r5.get(r0)     // Catch:{ all -> 0x0033 }
            goto L_0x0037
        L_0x0033:
            r5 = move-exception
            goto L_0x00c3
        L_0x0036:
            r5 = r6
        L_0x0037:
            boolean r0 = r5 instanceof android.view.KeyEvent     // Catch:{ all -> 0x0033 }
            if (r0 == 0) goto L_0x003e
            android.view.KeyEvent r5 = (android.view.KeyEvent) r5     // Catch:{ all -> 0x0033 }
            goto L_0x003f
        L_0x003e:
            r5 = r6
        L_0x003f:
            if (r5 == 0) goto L_0x00be
            com.transsion.player.mediasession.i r0 = com.transsion.player.mediasession.i.f57297a     // Catch:{ all -> 0x0033 }
            java.lang.String r1 = r4.a()     // Catch:{ all -> 0x0033 }
            int r2 = r5.getKeyCode()     // Catch:{ all -> 0x0033 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0033 }
            r3.<init>()     // Catch:{ all -> 0x0033 }
            r3.append(r1)     // Catch:{ all -> 0x0033 }
            java.lang.String r1 = " --> onReceive --> 接收到通知点击事件, = "
            r3.append(r1)     // Catch:{ all -> 0x0033 }
            r3.append(r5)     // Catch:{ all -> 0x0033 }
            java.lang.String r1 = ", "
            r3.append(r1)     // Catch:{ all -> 0x0033 }
            r3.append(r2)     // Catch:{ all -> 0x0033 }
            java.lang.String r1 = r3.toString()     // Catch:{ all -> 0x0033 }
            r0.a(r1)     // Catch:{ all -> 0x0033 }
            int r5 = r5.getKeyCode()     // Catch:{ all -> 0x0033 }
            r0 = 126(0x7e, float:1.77E-43)
            if (r5 == r0) goto L_0x00ae
            r0 = 127(0x7f, float:1.78E-43)
            if (r5 == r0) goto L_0x00a0
            switch(r5) {
                case 86: goto L_0x0094;
                case 87: goto L_0x0088;
                case 88: goto L_0x007c;
                default: goto L_0x0079;
            }     // Catch:{ all -> 0x0033 }
        L_0x0079:
            kotlin.Unit r6 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0033 }
            goto L_0x00be
        L_0x007c:
            com.transsion.player.mediasession.MediaBrowserCompatHelper$a r5 = com.transsion.player.mediasession.MediaBrowserCompatHelper.f57270h     // Catch:{ all -> 0x0033 }
            com.transsion.player.mediasession.MediaBrowserCompatHelper r5 = r5.a()     // Catch:{ all -> 0x0033 }
            r5.z()     // Catch:{ all -> 0x0033 }
            kotlin.Unit r6 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0033 }
            goto L_0x00be
        L_0x0088:
            com.transsion.player.mediasession.MediaBrowserCompatHelper$a r5 = com.transsion.player.mediasession.MediaBrowserCompatHelper.f57270h     // Catch:{ all -> 0x0033 }
            com.transsion.player.mediasession.MediaBrowserCompatHelper r5 = r5.a()     // Catch:{ all -> 0x0033 }
            r5.x()     // Catch:{ all -> 0x0033 }
            kotlin.Unit r6 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0033 }
            goto L_0x00be
        L_0x0094:
            ko.l0 r5 = ko.l0.f2391a     // Catch:{ all -> 0x0033 }
            com.transsion.player.orplayer.g r5 = r5.h()     // Catch:{ all -> 0x0033 }
            if (r5 == 0) goto L_0x00be
            r5.stop()     // Catch:{ all -> 0x0033 }
            goto L_0x0079
        L_0x00a0:
            ko.l0 r5 = ko.l0.f2391a     // Catch:{ all -> 0x0033 }
            com.transsion.player.orplayer.g r5 = r5.h()     // Catch:{ all -> 0x0033 }
            if (r5 == 0) goto L_0x00be
            r5.pause()     // Catch:{ all -> 0x0033 }
            kotlin.Unit r6 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0033 }
            goto L_0x00be
        L_0x00ae:
            ko.l0 r5 = ko.l0.f2391a     // Catch:{ all -> 0x0033 }
            com.transsion.player.orplayer.g r5 = r5.h()     // Catch:{ all -> 0x0033 }
            if (r5 == 0) goto L_0x00be
            r5.play()     // Catch:{ all -> 0x0033 }
            kotlin.Unit r6 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0033 }
            goto L_0x00be
        L_0x00bc:
            kotlin.Unit r6 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0033 }
        L_0x00be:
            java.lang.Object r5 = kotlin.Result.m1constructorimpl(r6)     // Catch:{ all -> 0x0033 }
            goto L_0x00cd
        L_0x00c3:
            kotlin.Result$Companion r6 = kotlin.Result.Companion
            java.lang.Object r5 = kotlin.ResultKt.a(r5)
            java.lang.Object r5 = kotlin.Result.m1constructorimpl(r5)
        L_0x00cd:
            java.lang.Throwable r5 = kotlin.Result.m4exceptionOrNullimpl(r5)
            if (r5 != 0) goto L_0x00d4
            goto L_0x00f1
        L_0x00d4:
            com.transsion.player.mediasession.i r6 = com.transsion.player.mediasession.i.f57297a
            java.lang.String r0 = r4.a()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " --> onReceive --> 接收到通知点击事件 --- it = "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            r6.a(r5)
        L_0x00f1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.player.mediasession.MusicIntentReceiver.onReceive(android.content.Context, android.content.Intent):void");
    }
}
