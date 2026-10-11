/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.broadcast;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.json.b;
import com.transsion.push.PushManager;
import com.transsion.push.bean.PushMessage;
import com.transsion.push.tracker.Tracker;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.PushUtils;
import com.transsion.push.utils.ServiceUtils;
import com.transsion.push.utils.e0;
import qk.a;

public class FCMMessageService
extends FirebaseMessagingService {
    private boolean w(PushMessage object) {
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

    private PushMessage x(RemoteMessage object) {
        int n8;
        PushMessage pushMessage = new PushMessage();
        if ((object = ((RemoteMessage)object).getData()) != null && (n8 = object.isEmpty()) == 0) {
            long l8;
            pushMessage.messageId = l8 = e0.e((String)object.get("tcm_msg_id"));
            pushMessage.type = n8 = e0.d((String)object.get("tcm_msg_type"));
            Object object2 = (String)object.get("tcm_msg_pkg");
            pushMessage.pkgId = object2;
            object2 = (String)object.get("tcm_msg_pkgname");
            pushMessage.packageName = object2;
            object2 = a.a();
            object2 = ((Context)object2).getPackageName();
            try {
                pushMessage.rpkg = object2;
            }
            catch (Exception exception) {
                pushMessage.rpkg = object2 = "";
            }
            pushMessage.notiType = n8 = e0.d((String)object.get("noti_type"));
            pushMessage.notiExType = n8 = e0.c((String)object.get("noti_ex_type"));
            pushMessage.msgTtl = n8 = e0.d((String)object.get("tcm_msg_ttl"));
            pushMessage.ignoreExpire = n8 = e0.d((String)object.get("noti_ignore_expire"));
            pushMessage.groupId = object2 = (String)object.get("noti_group_id");
            pushMessage.groupMaxCount = object2 = (String)object.get("noti_group_max_count");
            pushMessage.notiTitle = object2 = (String)object.get("noti_title");
            pushMessage.notiDes = object2 = (String)object.get("noti_desc");
            pushMessage.notiImg = object2 = (String)object.get("noti_img");
            pushMessage.notiIcon = object2 = (String)object.get("noti_icon");
            pushMessage.notiBtn = object2 = (String)object.get("noti_btn");
            pushMessage.notiImgEx = object2 = (String)object.get("noti_img_ex");
            pushMessage.notiTitleEx = object2 = (String)object.get("noti_title_ex");
            pushMessage.notiTxtEx = object2 = (String)object.get("noti_txt_ex");
            pushMessage.notiOpenType = n8 = e0.d((String)object.get("noti_open_type"));
            pushMessage.notiOpenContent = object2 = (String)object.get("noti_open_content");
            pushMessage.transData = object2 = e0.b((String)object.get("trans_data"));
            pushMessage.timeStamp = object2 = (String)object.get("tcm_msg_timestamp");
            pushMessage.notiSmallIcon = object2 = (String)object.get("noti_small_icon");
            pushMessage.displayPolicy = n8 = e0.d((String)object.get("display_policy"));
            pushMessage.appName = object2 = (String)object.get("app_name");
            pushMessage.layoutStyleId = n8 = e0.d((String)object.get("noti_layout_id"));
            pushMessage.channelId = object2 = (String)object.get("noti_channel_id");
            pushMessage.channelName = object2 = (String)object.get("noti_channel_name");
            pushMessage.iconColor = object2 = (String)object.get("noti_small_icon_color");
            pushMessage.impUrlList = object2 = (String)object.get("noti_imp_urls");
            pushMessage.clickUrlList = object2 = (String)object.get("noti_click_urls");
            pushMessage.isHeadsUp = n8 = e0.d((String)object.get("noti_is_headsup"));
            pushMessage.retraceMsgId = l8 = e0.e((String)object.get("tcm_target_msg_id"));
            pushMessage.notiExtensionBtn = object2 = (String)object.get("noti_btn_ex");
            pushMessage.notiBtnBgColor = object2 = (String)object.get("noti_btn_background_color");
            pushMessage.notiBtnTxtColor = object2 = (String)object.get("noti_btn_word_color");
            pushMessage.notiOptionalIcon = object2 = (String)object.get("noti_optional_icon");
            pushMessage.priority = n8 = e0.d((String)object.get("tcm_msg_priority"));
            pushMessage.sdkShow = n8 = e0.d((String)object.get("tcm_msg_sdkshow"));
            pushMessage.floatNotice = object2 = (String)object.get("noti_float");
            pushMessage.materialId = object2 = (String)object.get("tcm_material_id");
            pushMessage.seq = object2 = (String)object.get("tcm_seq");
            pushMessage.sourceType = object2 = (String)object.get("tcm_source_type");
            pushMessage.scheduleDate = object2 = (String)object.get("tcm_schedule_date");
            object2 = "tcm_tag";
            pushMessage.tag = object = (String)object.get(object2);
        }
        return pushMessage;
    }

    public void r(RemoteMessage object) {
        Object object2 = PushLogUtils.LOG;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("Receiving FCM messages by FirebaseMessagingService:");
        Object object4 = ((RemoteMessage)object).getData();
        ((StringBuilder)object3).append(object4);
        object3 = ((StringBuilder)object3).toString();
        ((ObjectLogUtils)object2).g(object3);
        super.r((RemoteMessage)object);
        object2 = ((Context)this).getApplicationContext();
        a.b((Context)object2);
        object3 = PushManager.getInstance();
        object4 = ((Context)object2).getApplicationContext();
        ((PushManager)object3).init((Context)object4);
        object = this.x((RemoteMessage)object);
        object3 = PushLogUtils.LOG;
        object4 = new StringBuilder();
        ((StringBuilder)object4).append("Receiving FCM messages packageName:");
        String string2 = ((Context)object2).getPackageName();
        ((StringBuilder)object4).append(string2);
        string2 = "  ";
        ((StringBuilder)object4).append(string2);
        ((StringBuilder)object4).append(object);
        object4 = ((StringBuilder)object4).toString();
        ((ObjectLogUtils)object3).g(object4);
        boolean bl = this.w((PushMessage)object);
        if (!bl) {
            return;
        }
        object4 = Tracker.getInstance();
        long l8 = ((PushMessage)object).messageId;
        int n8 = ((PushMessage)object).type;
        String string3 = ((PushMessage)object).timeStamp;
        String string4 = "all";
        ((Tracker)object4).trackMessage(l8, n8, string3, string4, 0);
        try {
            object = b.b(object);
        }
        catch (Exception exception) {
            object3 = PushLogUtils.LOG;
            object4 = new StringBuilder();
            string2 = "Receiving FCM messages to messageContent fail, e:";
            ((StringBuilder)object4).append(string2);
            object = exception.getMessage();
            ((StringBuilder)object4).append((String)object);
            object = ((StringBuilder)object4).toString();
            ((ObjectLogUtils)object3).i(object);
            object = null;
        }
        bl = TextUtils.isEmpty((CharSequence)object);
        if (bl) {
            return;
        }
        object3 = new Bundle();
        object4 = "message";
        ((BaseBundle)object3).putString((String)object4, (String)object);
        ((BaseBundle)object3).putString("service_type", (String)object4);
        ServiceUtils.startTargetIntentService((Context)object2, (Bundle)object3);
    }

    public void t(String string2) {
        super.t(string2);
        ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
        CharSequence charSequence = new StringBuilder();
        String string3 = "FCM MessageService onNewToken: ";
        charSequence.append(string3);
        charSequence.append(string2);
        charSequence = charSequence.toString();
        objectLogUtils.g(charSequence);
        boolean bl = TextUtils.isEmpty(string2);
        if (!bl) {
            PushUtils.B(string2);
        }
    }
}

