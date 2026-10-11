/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.json.b;
import com.transsion.push.PushManager;
import com.transsion.push.bean.PushMessage;
import com.transsion.push.tracker.Tracker;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.ServiceUtils;
import com.transsion.push.utils.e0;
import qk.a;

public class FCMMessageReceiver
extends BroadcastReceiver {
    private boolean a(PushMessage object) {
        boolean bl;
        long l8 = ((PushMessage)object).messageId;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0 && (l11 = (long)((PushMessage)object).type) > 0 && !(bl = TextUtils.isEmpty((CharSequence)(object = ((PushMessage)object).pkgId)))) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    private PushMessage b(Bundle object) {
        int n8;
        long l8;
        PushMessage pushMessage = new PushMessage();
        pushMessage.messageId = l8 = e0.e(((BaseBundle)object).getString("tcm_msg_id"));
        pushMessage.type = n8 = e0.d(((BaseBundle)object).getString("tcm_msg_type"));
        Object object2 = ((BaseBundle)object).getString("tcm_msg_pkg");
        pushMessage.pkgId = object2;
        object2 = ((BaseBundle)object).getString("tcm_msg_pkgname");
        pushMessage.packageName = object2;
        object2 = a.a();
        object2 = ((Context)object2).getPackageName();
        try {
            pushMessage.rpkg = object2;
        }
        catch (Exception exception) {
            pushMessage.rpkg = object2 = "";
        }
        pushMessage.notiType = n8 = e0.d(((BaseBundle)object).getString("noti_type"));
        pushMessage.notiExType = n8 = e0.c(((BaseBundle)object).getString("noti_ex_type"));
        pushMessage.msgTtl = n8 = e0.d(((BaseBundle)object).getString("tcm_msg_ttl"));
        pushMessage.ignoreExpire = n8 = e0.d(((BaseBundle)object).getString("noti_ignore_expire"));
        pushMessage.groupId = object2 = ((BaseBundle)object).getString("noti_group_id");
        pushMessage.groupMaxCount = object2 = ((BaseBundle)object).getString("noti_group_max_count");
        pushMessage.notiTitle = object2 = ((BaseBundle)object).getString("noti_title");
        pushMessage.notiDes = object2 = ((BaseBundle)object).getString("noti_desc");
        pushMessage.notiImg = object2 = ((BaseBundle)object).getString("noti_img");
        pushMessage.notiIcon = object2 = ((BaseBundle)object).getString("noti_icon");
        pushMessage.notiBtn = object2 = ((BaseBundle)object).getString("noti_btn");
        pushMessage.notiImgEx = object2 = ((BaseBundle)object).getString("noti_img_ex");
        pushMessage.notiTitleEx = object2 = ((BaseBundle)object).getString("noti_title_ex");
        pushMessage.notiTxtEx = object2 = ((BaseBundle)object).getString("noti_txt_ex");
        pushMessage.notiOpenType = n8 = e0.d(((BaseBundle)object).getString("noti_open_type"));
        pushMessage.notiOpenContent = object2 = ((BaseBundle)object).getString("noti_open_content");
        pushMessage.transData = object2 = e0.b(((BaseBundle)object).getString("trans_data"));
        pushMessage.timeStamp = object2 = ((BaseBundle)object).getString("tcm_msg_timestamp");
        pushMessage.notiSmallIcon = object2 = ((BaseBundle)object).getString("noti_small_icon");
        pushMessage.displayPolicy = n8 = e0.d(((BaseBundle)object).getString("display_policy"));
        pushMessage.appName = object2 = ((BaseBundle)object).getString("app_name");
        pushMessage.layoutStyleId = n8 = e0.d(((BaseBundle)object).getString("noti_layout_id"));
        pushMessage.channelId = object2 = ((BaseBundle)object).getString("noti_channel_id");
        pushMessage.channelName = object2 = ((BaseBundle)object).getString("noti_channel_name");
        pushMessage.iconColor = object2 = ((BaseBundle)object).getString("noti_small_icon_color");
        pushMessage.impUrlList = object2 = ((BaseBundle)object).getString("noti_imp_urls");
        pushMessage.clickUrlList = object2 = ((BaseBundle)object).getString("noti_click_urls");
        pushMessage.isHeadsUp = n8 = e0.d(((BaseBundle)object).getString("noti_is_headsup"));
        pushMessage.retraceMsgId = l8 = e0.e(((BaseBundle)object).getString("tcm_target_msg_id"));
        pushMessage.notiExtensionBtn = object2 = ((BaseBundle)object).getString("noti_btn_ex");
        pushMessage.notiBtnBgColor = object2 = ((BaseBundle)object).getString("noti_btn_background_color");
        pushMessage.notiBtnTxtColor = object2 = ((BaseBundle)object).getString("noti_btn_word_color");
        pushMessage.notiOptionalIcon = object2 = ((BaseBundle)object).getString("noti_optional_icon");
        pushMessage.priority = n8 = e0.d(((BaseBundle)object).getString("tcm_msg_priority"));
        pushMessage.sdkShow = n8 = e0.d(((BaseBundle)object).getString("tcm_msg_sdkshow"));
        pushMessage.floatNotice = object2 = ((BaseBundle)object).getString("noti_float");
        pushMessage.materialId = object2 = ((BaseBundle)object).getString("tcm_material_id");
        pushMessage.seq = object2 = ((BaseBundle)object).getString("tcm_seq");
        pushMessage.sourceType = object2 = ((BaseBundle)object).getString("tcm_source_type");
        pushMessage.scheduleDate = object2 = ((BaseBundle)object).getString("tcm_schedule_date");
        pushMessage.tag = object = ((BaseBundle)object).getString("tcm_tag");
        return pushMessage;
    }

    private static boolean c(Intent object) {
        boolean bl;
        String string2 = "com.google.android.c2dm.intent.RECEIVE";
        String string3 = ((Intent)object).getAction();
        boolean bl2 = string2.equals(string3);
        if (!bl2 && !(bl = (string3 = "com.google.android.c2dm.intent.REGISTRATION").equals(object = ((Intent)object).getAction()))) {
            bl = false;
            object = null;
        } else {
            bl = true;
        }
        return bl;
    }

    private void d(Context context, Intent object) {
        Object object2 = PushManager.getInstance();
        Object object3 = context.getApplicationContext();
        ((PushManager)object2).init((Context)object3);
        object2 = Tracker.getInstance();
        ((Tracker)object2).trackBroadcastInfoeye();
        if (object != null && (object2 = ((Intent)object).getExtras()) != null) {
            boolean bl = FCMMessageReceiver.c((Intent)object);
            if (!bl) {
                return;
            }
            Tracker.getInstance().trackBroadcastGcmInfoeye();
            object = ((Intent)object).getExtras();
            object = this.b((Bundle)object);
            object2 = PushLogUtils.LOG;
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("Receiving FCM messages packageName:");
            Object object4 = context.getPackageName();
            ((StringBuilder)object3).append((String)object4);
            object4 = "  ";
            ((StringBuilder)object3).append((String)object4);
            ((StringBuilder)object3).append(object);
            object3 = ((StringBuilder)object3).toString();
            ((ObjectLogUtils)object2).g(object3);
            bl = this.a((PushMessage)object);
            int n8 = -1;
            if (!bl) {
                boolean bl2 = this.isOrderedBroadcast();
                if (bl2) {
                    this.setResultCode(n8);
                }
                return;
            }
            bl = this.isOrderedBroadcast();
            if (bl) {
                this.abortBroadcast();
                this.setResultCode(n8);
            }
            object4 = Tracker.getInstance();
            long l8 = ((PushMessage)object).messageId;
            int n9 = ((PushMessage)object).type;
            String string2 = ((PushMessage)object).timeStamp;
            String string3 = "all";
            ((Tracker)object4).trackMessage(l8, n9, string2, string3, 0);
            try {
                object = b.b(object);
            }
            catch (Exception exception) {
                object2 = PushLogUtils.LOG;
                object3 = new StringBuilder();
                object4 = "Receiving FCM messages to messageContent fail, e:";
                ((StringBuilder)object3).append((String)object4);
                object = exception.getMessage();
                ((StringBuilder)object3).append((String)object);
                object = ((StringBuilder)object3).toString();
                ((ObjectLogUtils)object2).i(object);
                object = null;
            }
            bl = TextUtils.isEmpty((CharSequence)object);
            if (bl) {
                return;
            }
            object2 = new Bundle();
            object3 = "message";
            ((BaseBundle)object2).putString((String)object3, (String)object);
            object = "service_type";
            ((BaseBundle)object2).putString((String)object, (String)object3);
            context = context.getApplicationContext();
            ServiceUtils.startTargetIntentService(context, (Bundle)object2);
        }
    }

    public void onReceive(Context context, Intent intent) {
        a.b(context.getApplicationContext());
        this.d(context, intent);
    }
}

