/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.push.utils.PushLogUtils;

public abstract class IPushBroadcastReceiver
extends BroadcastReceiver {
    private static boolean a;

    public abstract void onMessageReceive(Context var1, long var2, String var4);

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onReceive(Context object, Intent object2) {
        Exception exception2;
        block4: {
            try {
                Object object3 = PushLogUtils.LOG;
                CharSequence charSequence = new StringBuilder();
                String string2 = ((Context)object).getPackageName();
                ((StringBuilder)charSequence).append(string2);
                string2 = " push receiver action:";
                ((StringBuilder)charSequence).append(string2);
                string2 = ((Intent)object2).getAction();
                ((StringBuilder)charSequence).append(string2);
                charSequence = ((StringBuilder)charSequence).toString();
                ((ObjectLogUtils)object3).g(charSequence);
                object3 = "tpush.intent.action.TPUSH_RECEIVER";
                charSequence = ((Intent)object2).getAction();
                boolean bl = ((String)object3).equals(charSequence);
                if (!bl) {
                    object3 = "tpush.intent.action.INIT_COMPLETE";
                    charSequence = ((Intent)object2).getAction();
                    bl = ((String)object3).equals(charSequence);
                    if (!bl) return;
                    bl = a;
                    if (bl) return;
                    a = bl = true;
                    object3 = PushLogUtils.LOG;
                    charSequence = new StringBuilder();
                    string2 = ((Context)object).getPackageName();
                    ((StringBuilder)charSequence).append(string2);
                    string2 = " init complete";
                    ((StringBuilder)charSequence).append(string2);
                    charSequence = ((StringBuilder)charSequence).toString();
                    ((ObjectLogUtils)object3).g(charSequence);
                    object3 = "extra_key_clientid";
                    object3 = ((Intent)object2).getStringExtra((String)object3);
                    charSequence = "extra_key_token";
                    object2 = ((Intent)object2).getStringExtra((String)charSequence);
                    this.onSdkInitSuccess((Context)object, (String)object3, (String)object2);
                    return;
                }
                object3 = "message_id";
                long l8 = -1;
                long l9 = ((Intent)object2).getLongExtra((String)object3, l8);
                string2 = "trans_data";
                object2 = ((Intent)object2).getStringExtra(string2);
                long l10 = 0L;
                long l11 = l9 - l10;
                long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                if (l12 >= 0 && (l12 = (long)TextUtils.isEmpty((CharSequence)object2)) == false) {
                    this.onMessageReceive((Context)object, l9, (String)object2);
                    return;
                }
            }
            catch (Exception exception2) {
                break block4;
            }
            object = PushLogUtils.LOG;
            object2 = "msgId is -1 or transData is null";
            ((ObjectLogUtils)object).z(object2);
            return;
        }
        object2 = PushLogUtils.LOG;
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "onReceive fail, e:";
        stringBuilder.append(string3);
        String string4 = exception2.getMessage();
        stringBuilder.append(string4);
        string4 = stringBuilder.toString();
        ((ObjectLogUtils)object2).i(string4);
    }

    public abstract void onSdkInitSuccess(Context var1, String var2, String var3);
}

