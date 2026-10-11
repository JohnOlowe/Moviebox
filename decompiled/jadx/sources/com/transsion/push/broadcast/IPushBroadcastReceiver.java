package com.transsion.push.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.push.PushConstants;
import com.transsion.push.utils.PushLogUtils;

/* compiled from: source */
public abstract class IPushBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f59676a;

    public abstract void onMessageReceive(Context context, long j11, String str);

    public void onReceive(Context context, Intent intent) {
        try {
            ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
            objectLogUtils.g(context.getPackageName() + " push receiver action:" + intent.getAction());
            if (PushConstants.ACTION_PUSH_RECEIVER.equals(intent.getAction())) {
                long longExtra = intent.getLongExtra(PushConstants.EXTRA_PUSH_MESSAGE_ID, -1);
                String stringExtra = intent.getStringExtra("trans_data");
                if (longExtra >= 0) {
                    if (!TextUtils.isEmpty(stringExtra)) {
                        onMessageReceive(context, longExtra, stringExtra);
                        return;
                    }
                }
                PushLogUtils.LOG.z("msgId is -1 or transData is null");
            } else if (PushConstants.ACTION_PUSH_INIT_COMPLETE.equals(intent.getAction()) && !f59676a) {
                f59676a = true;
                ObjectLogUtils objectLogUtils2 = PushLogUtils.LOG;
                objectLogUtils2.g(context.getPackageName() + " init complete");
                onSdkInitSuccess(context, intent.getStringExtra(PushConstants.EXTRA_KEY_CLIENT_ID), intent.getStringExtra(PushConstants.EXTRA_KEY_TOKEN));
            }
        } catch (Exception e11) {
            ObjectLogUtils objectLogUtils3 = PushLogUtils.LOG;
            objectLogUtils3.i("onReceive fail, e:" + e11.getMessage());
        }
    }

    public abstract void onSdkInitSuccess(Context context, String str, String str2);
}
