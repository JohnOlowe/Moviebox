/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.config;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.transsion.core.deviceinfo.DeviceInfo;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.ga.AthenaAnalytics;
import com.transsion.push.ITopicListener;
import com.transsion.push.bean.ConfigInfo;
import com.transsion.push.bean.PushRequest;
import com.transsion.push.bean.PushRequest$ReportContentData;
import com.transsion.push.bean.PushRequest$SelfDestroyContentData;
import com.transsion.push.bean.PushRequest$TopicContentData;
import com.transsion.push.bean.PushResponse;
import com.transsion.push.bean.PushResponse$SignedEncryptedData;
import com.transsion.push.bean.SelfDestroyInfo;
import com.transsion.push.config.PushRepository;
import com.transsion.push.utils.NotificationAssistUtils;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.PushUtils;
import com.transsion.push.utils.e;
import com.transsion.push.utils.e0;
import com.transsion.push.utils.f0;
import com.transsion.push.utils.l;
import com.transsion.push.utils.n;
import com.transsion.push.utils.v;
import com.transsion.push.utils.z;
import java.util.ArrayList;
import java.util.Locale;
import sk.b;
import sk.c;

public final class a {
    private PushRequest$ReportContentData a() {
        int n8;
        PushRequest$ReportContentData pushRequest$ReportContentData = new PushRequest$ReportContentData();
        Object object = Locale.getDefault();
        Object object2 = qk.a.a();
        int n9 = 1;
        pushRequest$ReportContentData.vaid = object2 = AthenaAnalytics.H((Context)object2, n9 != 0);
        pushRequest$ReportContentData.gaid = object2 = DeviceInfo.e();
        pushRequest$ReportContentData.sdkVersion = "2.0.2.01";
        pushRequest$ReportContentData.sdkVersionCode = 17004;
        pushRequest$ReportContentData.pkg = object2 = e.f();
        pushRequest$ReportContentData.confVersion = n8 = v.a();
        pushRequest$ReportContentData.whitelistVersion = n8 = f0.b();
        n8 = z.e() ? 1 : 0;
        if (n8 != 0) {
            pushRequest$ReportContentData.platVer = n8 = z.c();
        }
        object2 = PushRepository.getInstance();
        Object object3 = Boolean.TRUE;
        String string2 = "push_is_report_detail";
        object2 = (Boolean)((PushRepository)object2).getSpValue(string2, object3);
        n8 = ((Boolean)object2).booleanValue() ? 1 : 0;
        object3 = pushRequest$ReportContentData.clientId;
        boolean bl = TextUtils.isEmpty((CharSequence)object3);
        if (bl) {
            n8 = n9;
        }
        pushRequest$ReportContentData.withDetail = n8;
        object3 = "";
        if (n8 != 0) {
            pushRequest$ReportContentData.aid = object2 = DeviceInfo.c();
            object2 = Build.BRAND;
            boolean bl2 = TextUtils.isEmpty((CharSequence)object2);
            String string3 = " ";
            if (!bl2) {
                object2 = ((String)object2).toUpperCase().replace(string3, (CharSequence)object3);
            }
            pushRequest$ReportContentData.brand = object2;
            pushRequest$ReportContentData.androidVersion = object2 = Build.VERSION.RELEASE;
            n8 = 0;
            pushRequest$ReportContentData.cid = 0;
            pushRequest$ReportContentData.lac = 0;
            object2 = ((Locale)object).getLanguage();
            bl2 = false;
            string2 = null;
            if (object2 == null) {
                n8 = 0;
                object2 = null;
            } else {
                object2 = ((Locale)object).getLanguage().toLowerCase();
            }
            pushRequest$ReportContentData.language = object2;
            pushRequest$ReportContentData.mcc = n8 = e.d();
            pushRequest$ReportContentData.mnc = n8 = e.e();
            object2 = Build.MODEL;
            boolean bl3 = TextUtils.isEmpty((CharSequence)object2);
            if (!bl3) {
                object2 = ((String)object2).toUpperCase().replace(string3, (CharSequence)object3);
            }
            pushRequest$ReportContentData.model = object2;
            pushRequest$ReportContentData.network = object2 = n.a();
            pushRequest$ReportContentData.osVersion = object2 = String.valueOf(Build.VERSION.SDK_INT);
            pushRequest$ReportContentData.appVersion = object2 = e.g(qk.a.a());
            pushRequest$ReportContentData.appVersionCode = n8 = com.transsion.core.utils.a.b();
            object2 = PushRepository.getInstance();
            string3 = "push_token";
            pushRequest$ReportContentData.token = object2 = (String)((PushRepository)object2).getSpValue(string3, object3);
            object2 = ((Locale)object).getCountry();
            if (object2 != null) {
                object = ((Locale)object).getCountry();
                string2 = ((String)object).toUpperCase();
            }
            pushRequest$ReportContentData.country = string2;
        }
        z.h(pushRequest$ReportContentData);
        pushRequest$ReportContentData.appId = object = PushUtils.e();
        pushRequest$ReportContentData.appKey = object = PushUtils.f();
        object = PushRepository.getInstance();
        object2 = "push_client_id";
        pushRequest$ReportContentData.clientId = object = (String)((PushRepository)object).getSpValue((String)object2, object3);
        object = qk.a.a();
        boolean bl4 = NotificationAssistUtils.isOpenNotification((Context)object);
        if (!bl4) {
            n9 = 2;
        }
        pushRequest$ReportContentData.noticeEnable = n9;
        return pushRequest$ReportContentData;
    }

    private PushRequest$SelfDestroyContentData b() {
        int n8;
        String string2;
        PushRequest$SelfDestroyContentData pushRequest$SelfDestroyContentData = new PushRequest$SelfDestroyContentData();
        pushRequest$SelfDestroyContentData.appId = string2 = PushUtils.e();
        pushRequest$SelfDestroyContentData.appKey = string2 = PushUtils.f();
        pushRequest$SelfDestroyContentData.clientId = string2 = (String)PushRepository.getInstance().getSpValue("push_client_id", "");
        pushRequest$SelfDestroyContentData.sdkVersion = "2.0.2.01";
        pushRequest$SelfDestroyContentData.sdkVersionCode = 17004;
        pushRequest$SelfDestroyContentData.appVersion = string2 = e.g(qk.a.a());
        pushRequest$SelfDestroyContentData.appVersionCode = n8 = com.transsion.core.utils.a.b();
        pushRequest$SelfDestroyContentData.confVersion = n8 = v.a();
        pushRequest$SelfDestroyContentData.whitelistVersion = n8 = f0.b();
        return pushRequest$SelfDestroyContentData;
    }

    private PushRequest$TopicContentData c(String object, String string2) {
        int n8;
        PushRequest$TopicContentData pushRequest$TopicContentData = new PushRequest$TopicContentData();
        Object object2 = PushRepository.getInstance();
        String string3 = "push_client_id";
        String string4 = "";
        pushRequest$TopicContentData.clientId = object2 = (String)((PushRepository)object2).getSpValue(string3, string4);
        pushRequest$TopicContentData.gaid = object2 = DeviceInfo.e();
        pushRequest$TopicContentData.appId = object2 = PushUtils.e();
        pushRequest$TopicContentData.appKey = object2 = PushUtils.f();
        pushRequest$TopicContentData.appVersion = object2 = com.transsion.core.utils.a.c();
        pushRequest$TopicContentData.appVersionCode = n8 = com.transsion.core.utils.a.b();
        pushRequest$TopicContentData.sdkVersion = object2 = "2.0.2.01";
        pushRequest$TopicContentData.sdkVersionCode = 17004;
        n8 = TextUtils.isEmpty((CharSequence)object) ? 1 : 0;
        if (n8 == 0) {
            object2 = new ArrayList();
            pushRequest$TopicContentData.topics = object2;
            object2 = ",";
            int n9 = object.contains((CharSequence)object2);
            if (n9 != 0) {
                object = object.split((String)object2);
                n8 = ((String[])object).length;
                string3 = null;
                for (n9 = 0; n9 < n8; ++n9) {
                    string4 = object[n9];
                    ArrayList arrayList = pushRequest$TopicContentData.topics;
                    string4 = string4.toLowerCase();
                    arrayList.add(string4);
                }
            } else {
                object2 = pushRequest$TopicContentData.topics;
                object = object.toLowerCase();
                ((ArrayList)object2).add(object);
            }
        }
        pushRequest$TopicContentData.action = string2;
        return pushRequest$TopicContentData;
    }

    private void d(ITopicListener iTopicListener, String string2) {
        if (iTopicListener != null) {
            iTopicListener.onFail(string2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    SelfDestroyInfo e() {
        Exception exception2;
        block9: {
            int n8;
            Object object;
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            try {
                object5 = this.b();
                object4 = PushLogUtils.LOG;
                object3 = new StringBuilder();
                object2 = "get self-destroying request data: ";
                ((StringBuilder)object3).append((String)object2);
                object2 = ((PushRequest$SelfDestroyContentData)object5).toString();
                ((StringBuilder)object3).append((String)object2);
                object3 = ((StringBuilder)object3).toString();
                ((ObjectLogUtils)object4).g(object3);
                object4 = new b();
                object2 = "MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAKEaYIhDF/GSQZagVqAOo7UU/GqDjQBU5muTCS6qPMfAdtKOzbhRpNCJA/ZmgBxPhc8RVLPO9yiJn5g+hy+tz3cCAwEAAQ==";
                object3 = new c((String)object2);
                object2 = new PushRequest();
                object5 = com.transsion.json.b.b(object5);
                object5 = ((b)object4).e((String)object5);
                object5 = ((rk.a)object4).c((byte[])object5);
                object = ((b)object4).i();
                object = ((c)object3).d((byte[])object);
                object = ((rk.a)object4).c((byte[])object);
                ((PushRequest)object2).data = object5;
                ((PushRequest)object2).key = object;
                object5 = com.transsion.json.b.b(object2);
                object5 = ((String)object5).getBytes();
                object2 = z.d();
                n8 = TextUtils.isEmpty((CharSequence)object2);
                if (n8 != 0) {
                    return null;
                }
                object = new StringBuilder;
                object();
                object.append((String)object2);
                object2 = PushUtils.e();
                object.append((String)object2);
                object2 = "/config";
                object.append((String)object2);
                object2 = object.toString();
                object = PushLogUtils.LOG;
                CharSequence charSequence = new StringBuilder();
                String string2 = "self-destroying request url:";
                charSequence.append(string2);
                charSequence.append((String)object2);
                charSequence = charSequence.toString();
                object.g(charSequence);
                object5 = l.c((String)object2, (byte[])object5);
                if (object5 == null) {
                    object5 = PushLogUtils.LOG;
                    object4 = "the response data is empty";
                    ((ObjectLogUtils)object5).i(object4);
                    return null;
                }
            }
            catch (Exception exception2) {
                break block9;
            }
            object2 = new String((byte[])object5);
            object5 = PushResponse.class;
            object5 = com.transsion.json.b.a((String)object2, object5);
            if ((object5 = (PushResponse)object5) == null) {
                object5 = PushLogUtils.LOG;
                object4 = "parse self-destroying BaseResponse failed";
                ((ObjectLogUtils)object5).i(object4);
                return null;
            }
            int n9 = ((PushResponse)object5).status;
            n8 = 200;
            if (n9 != n8) {
                object4 = PushLogUtils.LOG;
                object3 = new StringBuilder();
                object2 = "self-destroying BaseResponse status error, status:";
                ((StringBuilder)object3).append((String)object2);
                n9 = ((PushResponse)object5).status;
                ((StringBuilder)object3).append(n9);
                object2 = ", ";
                ((StringBuilder)object3).append((String)object2);
                object5 = ((PushResponse)object5).message;
                ((StringBuilder)object3).append((String)object5);
                object5 = ((StringBuilder)object3).toString();
                ((ObjectLogUtils)object4).i(object5);
                return null;
            }
            object5 = ((PushResponse)object5).data;
            if (object5 == null) {
                object5 = PushLogUtils.LOG;
                object4 = "parse self-destroying signedResponse failed";
                ((ObjectLogUtils)object5).i(object4);
                return null;
            }
            object2 = ((PushResponse$SignedEncryptedData)object5).data;
            object2 = ((rk.a)object4).a((String)object2);
            object2 = e0.a((byte[])object2);
            object = ((PushResponse$SignedEncryptedData)object5).sign;
            boolean bl = ((c)object3).g((byte[])object2, (byte[])(object = (Object)((rk.a)object4).a((String)object)));
            if (!bl) {
                object5 = PushLogUtils.LOG;
                object4 = "self-destroying verify signature failed";
                ((ObjectLogUtils)object5).i(object4);
                return null;
            }
            object5 = ((PushResponse$SignedEncryptedData)object5).data;
            object5 = ((rk.a)object4).a((String)object5);
            object5 = ((b)object4).d((byte[])object5);
            object3 = new String((byte[])object5);
            object5 = SelfDestroyInfo.class;
            object5 = com.transsion.json.b.a((String)object3, object5);
            if ((object5 = (SelfDestroyInfo)object5) == null) {
                object5 = PushLogUtils.LOG;
                object4 = "parse self-destroying info failed";
                ((ObjectLogUtils)object5).i(object4);
                return null;
            }
            return object5;
        }
        ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("self-destroying Exception: ");
        String string3 = exception2.getMessage();
        stringBuilder.append(string3);
        string3 = stringBuilder.toString();
        objectLogUtils.z(string3);
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    ConfigInfo f() {
        Exception exception2;
        block11: {
            int n8;
            Object object;
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            block10: {
                block9: {
                    try {
                        object5 = this.a();
                        object4 = PushLogUtils.LOG;
                        object3 = new StringBuilder();
                        object2 = "get config request data: ";
                        ((StringBuilder)object3).append((String)object2);
                        object2 = ((PushRequest$ReportContentData)object5).toString();
                        ((StringBuilder)object3).append((String)object2);
                        object3 = ((StringBuilder)object3).toString();
                        ((ObjectLogUtils)object4).g(object3);
                        object4 = new b();
                        object2 = "MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAKEaYIhDF/GSQZagVqAOo7UU/GqDjQBU5muTCS6qPMfAdtKOzbhRpNCJA/ZmgBxPhc8RVLPO9yiJn5g+hy+tz3cCAwEAAQ==";
                        object3 = new c((String)object2);
                        object2 = new PushRequest();
                        object5 = com.transsion.json.b.b(object5);
                        object5 = ((b)object4).e((String)object5);
                        object5 = ((rk.a)object4).c((byte[])object5);
                        object = ((b)object4).i();
                        object = ((c)object3).d((byte[])object);
                        object = ((rk.a)object4).c((byte[])object);
                        ((PushRequest)object2).data = object5;
                        ((PushRequest)object2).key = object;
                        object5 = com.transsion.json.b.b(object2);
                        object5 = ((String)object5).getBytes();
                        object2 = z.d();
                        n8 = TextUtils.isEmpty((CharSequence)object2);
                        if (n8 != 0) {
                            return null;
                        }
                        n8 = z.e();
                        if (n8 == 0) break block9;
                        object = new StringBuilder;
                        object();
                        object.append((String)object2);
                        object2 = "tpms";
                        object.append((String)object2);
                        object2 = object.toString();
                        break block10;
                    }
                    catch (Exception exception2) {
                        break block11;
                    }
                }
                object = new StringBuilder;
                object();
                object.append((String)object2);
                object2 = PushUtils.e();
                object.append((String)object2);
                object2 = "/report";
                object.append((String)object2);
                object2 = object.toString();
            }
            object = PushLogUtils.LOG;
            CharSequence charSequence = new StringBuilder();
            String string2 = "request url:";
            charSequence.append(string2);
            charSequence.append((String)object2);
            charSequence = charSequence.toString();
            object.g(charSequence);
            object5 = l.c((String)object2, (byte[])object5);
            if (object5 == null) {
                object5 = PushLogUtils.LOG;
                object4 = "the response data is empty";
                ((ObjectLogUtils)object5).i(object4);
                return null;
            }
            object2 = new String((byte[])object5);
            object5 = PushResponse.class;
            object5 = com.transsion.json.b.a((String)object2, object5);
            if ((object5 = (PushResponse)object5) == null) {
                object5 = PushLogUtils.LOG;
                object4 = "parse syncActive BaseResponse failed";
                ((ObjectLogUtils)object5).i(object4);
                return null;
            }
            int n9 = ((PushResponse)object5).status;
            n8 = 200;
            if (n9 != n8) {
                object4 = PushLogUtils.LOG;
                object3 = new StringBuilder();
                object2 = "syncActive BaseResponse status error, status:";
                ((StringBuilder)object3).append((String)object2);
                n9 = ((PushResponse)object5).status;
                ((StringBuilder)object3).append(n9);
                object2 = ", ";
                ((StringBuilder)object3).append((String)object2);
                object5 = ((PushResponse)object5).message;
                ((StringBuilder)object3).append((String)object5);
                object5 = ((StringBuilder)object3).toString();
                ((ObjectLogUtils)object4).i(object5);
                return null;
            }
            object5 = ((PushResponse)object5).data;
            if (object5 == null) {
                object5 = PushLogUtils.LOG;
                object4 = "parse syncActive signedResponse failed";
                ((ObjectLogUtils)object5).i(object4);
                return null;
            }
            object2 = ((PushResponse$SignedEncryptedData)object5).data;
            object2 = ((rk.a)object4).a((String)object2);
            object2 = e0.a((byte[])object2);
            object = ((PushResponse$SignedEncryptedData)object5).sign;
            boolean bl = ((c)object3).g((byte[])object2, (byte[])(object = (Object)((rk.a)object4).a((String)object)));
            if (!bl) {
                object5 = PushLogUtils.LOG;
                object4 = "syncActive verify signature failed";
                ((ObjectLogUtils)object5).i(object4);
                return null;
            }
            object5 = ((PushResponse$SignedEncryptedData)object5).data;
            object5 = ((rk.a)object4).a((String)object5);
            object5 = ((b)object4).d((byte[])object5);
            object3 = new String((byte[])object5);
            object5 = ConfigInfo.class;
            object5 = com.transsion.json.b.a((String)object3, object5);
            if ((object5 = (ConfigInfo)object5) == null) {
                object5 = PushLogUtils.LOG;
                object4 = "parse syncActive reportResponse failed";
                ((ObjectLogUtils)object5).i(object4);
                return null;
            }
            return object5;
        }
        ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("syncActive Exception: ");
        String string3 = exception2.getMessage();
        stringBuilder.append(string3);
        string3 = stringBuilder.toString();
        objectLogUtils.i(string3);
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    void g(String object, String object2, ITopicListener iTopicListener) {
        Exception exception2;
        CharSequence charSequence;
        String string2;
        CharSequence charSequence2;
        block6: {
            charSequence2 = ", ";
            string2 = "topics BaseResponse status error, status:";
            charSequence = "parse topics BaseResponse failed";
            String string3 = "the response data is empty";
            object = this.c((String)object, (String)object2);
            object2 = PushLogUtils.LOG;
            Object object3 = new StringBuilder();
            ((StringBuilder)object3).append("topics request data: ");
            Object object4 = ((PushRequest$TopicContentData)object).toString();
            ((StringBuilder)object3).append((String)object4);
            object3 = ((StringBuilder)object3).toString();
            ((ObjectLogUtils)object2).g(object3);
            object2 = new b();
            object3 = new c("MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAKEaYIhDF/GSQZagVqAOo7UU/GqDjQBU5muTCS6qPMfAdtKOzbhRpNCJA/ZmgBxPhc8RVLPO9yiJn5g+hy+tz3cCAwEAAQ==");
            object4 = new PushRequest();
            try {
                object = com.transsion.json.b.b(object);
                object = ((b)object2).e((String)object);
                object = ((rk.a)object2).c((byte[])object);
                Object object5 = ((b)object2).i();
                object3 = ((c)object3).d((byte[])object5);
                object2 = ((rk.a)object2).c((byte[])object3);
                ((PushRequest)object4).data = object;
                ((PushRequest)object4).key = object2;
                object = com.transsion.json.b.b(object4);
                object = ((String)object).getBytes();
                object2 = z.d();
                boolean bl = TextUtils.isEmpty((CharSequence)object2);
                if (bl) {
                    return;
                }
                object3 = new StringBuilder();
                ((StringBuilder)object3).append((String)object2);
                object2 = PushUtils.e();
                ((StringBuilder)object3).append((String)object2);
                object2 = "/topics";
                ((StringBuilder)object3).append((String)object2);
                object2 = ((StringBuilder)object3).toString();
                object3 = PushLogUtils.LOG;
                object4 = new StringBuilder();
                object5 = "topics request url:";
                ((StringBuilder)object4).append((String)object5);
                ((StringBuilder)object4).append((String)object2);
                object4 = ((StringBuilder)object4).toString();
                ((ObjectLogUtils)object3).g(object4);
                object = l.c((String)object2, (byte[])object);
                if (object == null) {
                    object = PushLogUtils.LOG;
                    ((ObjectLogUtils)object).i(string3);
                    this.d(iTopicListener, string3);
                    return;
                }
            }
            catch (Exception exception2) {
                break block6;
            }
            object2 = new String((byte[])object);
            object = PushResponse.class;
            object = com.transsion.json.b.a((String)object2, object);
            if ((object = (PushResponse)object) == null) {
                object = PushLogUtils.LOG;
                ((ObjectLogUtils)object).i(charSequence);
                this.d(iTopicListener, (String)charSequence);
                return;
            }
            int n8 = ((PushResponse)object).status;
            int n9 = 200;
            if (n8 != n9) {
                object2 = PushLogUtils.LOG;
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append(string2);
                int n10 = ((PushResponse)object).status;
                ((StringBuilder)charSequence).append(n10);
                ((StringBuilder)charSequence).append((String)charSequence2);
                string3 = ((PushResponse)object).message;
                ((StringBuilder)charSequence).append(string3);
                charSequence = ((StringBuilder)charSequence).toString();
                ((ObjectLogUtils)object2).i(charSequence);
                object2 = new StringBuilder();
                ((StringBuilder)object2).append(string2);
                int n11 = ((PushResponse)object).status;
                ((StringBuilder)object2).append(n11);
                ((StringBuilder)object2).append((String)charSequence2);
                object = ((PushResponse)object).message;
                ((StringBuilder)object2).append((String)object);
                object = ((StringBuilder)object2).toString();
                this.d(iTopicListener, (String)object);
                return;
            }
            if (iTopicListener == null) return;
            iTopicListener.onSuccess();
            return;
        }
        object2 = PushLogUtils.LOG;
        charSequence2 = new StringBuilder();
        string2 = "topics Exception: ";
        ((StringBuilder)charSequence2).append(string2);
        charSequence = exception2.getMessage();
        ((StringBuilder)charSequence2).append((String)charSequence);
        charSequence2 = ((StringBuilder)charSequence2).toString();
        ((ObjectLogUtils)object2).z(charSequence2);
        object2 = new StringBuilder();
        ((StringBuilder)object2).append(string2);
        String string4 = exception2.getMessage();
        ((StringBuilder)object2).append(string4);
        string4 = ((StringBuilder)object2).toString();
        this.d(iTopicListener, string4);
    }
}

