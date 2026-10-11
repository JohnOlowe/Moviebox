/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.fcm;

import com.transsion.mpush.core.fcm.m;
import com.transsion.push.TPushListener;
import com.transsion.push.bean.PushMessage;
import lg.a$a;
import ln.a;

public final class m$a
implements TPushListener {
    m$a() {
    }

    public void onClickException(long l8, String string2) {
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onClickException msgId ");
        stringBuilder.append(l8);
        stringBuilder.append(" reason ");
        stringBuilder.append(string2);
        String string3 = stringBuilder.toString();
        a$a.c("FirebasePush", string3, true);
    }

    public void onMessageReceive(long l8, String string2, int n8) {
        a a9 = a.a;
        String string3 = String.valueOf(l8);
        a9.l(string3, string2);
    }

    public void onNotificationShow(long l8, String string2) {
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onNotificationShow msgId ");
        stringBuilder.append(l8);
        stringBuilder.append(" landingPage ");
        stringBuilder.append(string2);
        String string3 = stringBuilder.toString();
        a$a.f(a$a, "FirebasePush", string3, false, 4, null);
    }

    public void onPushReceive(long l8, PushMessage pushMessage, int n8) {
    }

    public void onSdkInitSuccess(String string2, String string3) {
        Object object = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("onSdkInitSuccess clientId ");
        charSequence.append(string2);
        charSequence.append("  token ");
        charSequence.append(string3);
        CharSequence charSequence2 = charSequence.toString();
        int n8 = 4;
        a$a.f((a$a)object, "FirebasePush", charSequence2, false, n8, null);
        object = m.a;
        charSequence = "";
        charSequence2 = string2 == null ? charSequence : string2;
        ((m)object).u((String)charSequence2);
        if (string3 != null) {
            charSequence = string3;
        }
        ((m)object).v((String)charSequence);
        m.f((m)object).w(string2, string3);
    }
}

