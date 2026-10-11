package com.transsion.push.utils;

import android.content.Intent;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.transsion.json.b;
import com.transsion.push.bean.PushMessage;
import com.transsion.push.tracker.Tracker;
import com.transsion.pushui.activity.TransparentActivity;
import org.mvel2.ast.ASTNode;
import qk.a;

/* compiled from: source */
class PushIml$1 implements Runnable {
    final /* synthetic */ PushMessage val$message;

    PushIml$1(PushMessage pushMessage) {
        this.val$message = pushMessage;
    }

    public void run() {
        try {
            Intent intent = new Intent();
            intent.putExtra("message", b.b(this.val$message));
            intent.setClassName(this.val$message.packageName, TransparentActivity.class.getName());
            intent.setFlags(ASTNode.DEOP);
            a.a().startActivity(intent);
            Tracker instance = Tracker.getInstance();
            PushMessage pushMessage = this.val$message;
            instance.trackMessage(pushMessage.messageId, pushMessage.type, pushMessage.timeStamp, NativeComponentConstants.KEY_COMPONENT_RESULT_SUCCESS, 0);
        } catch (Exception e11) {
            PushLogUtils.LOG.i(e11);
        }
    }
}
