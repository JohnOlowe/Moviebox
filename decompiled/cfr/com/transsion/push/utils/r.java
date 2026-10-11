/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.json.b;
import com.transsion.push.PushManager;
import com.transsion.push.bean.PushExtButtonList;
import com.transsion.push.bean.PushExtensionBtn;
import com.transsion.push.bean.PushMessage;
import com.transsion.push.tracker.Tracker;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.PushUtils;
import com.transsion.push.utils.p;
import com.transsion.push.utils.q;
import com.transsion.push.utils.z;
import java.util.Iterator;
import java.util.List;
import m.e;
import qk.a;

public final class r {
    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void a(long l8) {
        Object object;
        block6: {
            String string2;
            try {
                object = a.a();
                string2 = "notification";
            }
            catch (Exception exception) {
                return;
            }
            object = ((Context)object).getSystemService(string2);
            object = (NotificationManager)object;
            if (object != null) break block6;
            return;
        }
        int n8 = (int)l8;
        ((NotificationManager)object).cancel(n8);
    }

    private static PushMessage b(PushMessage object, int n8, String string2) {
        PushMessage pushMessage = new PushMessage();
        long l8 = ((PushMessage)object).messageId;
        pushMessage.setMessageId(l8);
        String string3 = ((PushMessage)object).channelName;
        pushMessage.setChannelName(string3);
        pushMessage.setNotiOpenType(n8);
        pushMessage.setNotiOpenContent(string2);
        object = ((PushMessage)object).packageName;
        pushMessage.setPackageName((String)object);
        return pushMessage;
    }

    private static List c(PushMessage object) {
        block8: {
            Object object2 = ((PushMessage)object).notiExtensionBtn;
            int n8 = TextUtils.isEmpty((CharSequence)object2);
            if (n8 != 0) {
                return null;
            }
            try {
                object = ((PushMessage)object).notiExtensionBtn;
                object2 = PushExtButtonList.class;
            }
            catch (Exception exception) {
                PushLogUtils.LOG.i(exception);
                return null;
            }
            object = b.a((String)object, (Class)object2);
            object = (PushExtButtonList)object;
            object2 = ((PushExtButtonList)object).list;
            n8 = object2.size();
            if (n8 != 0) break block8;
            return null;
        }
        return ((PushExtButtonList)object).list;
    }

    private static PushMessage d(Intent object) {
        Object object2 = null;
        if (object == null) {
            return null;
        }
        object = ((Intent)object).getStringExtra("message");
        Object object3 = PushMessage.class;
        object = b.a((String)object, object3);
        try {
            object2 = object = (PushMessage)object;
        }
        catch (Exception exception) {
            object = PushLogUtils.LOG;
            object3 = "Notification service message is empty";
            ((ObjectLogUtils)object).i(object3);
        }
        return object2;
    }

    public static Notification.Builder e(Context object, PushMessage object2) {
        int n8;
        int n9;
        Iterator iterator;
        Object object3;
        int n92 = 0;
        Object object4 = null;
        if (object2 == null) {
            PushLogUtils.LOG.i("Get the notification object, the message is empty");
            return null;
        }
        int n10 = ((PushMessage)object2).notiType;
        int n11 = 3;
        int n12 = 1;
        if (n10 != n12 && n10 != n11) {
            object = PushLogUtils.LOG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Notification type is not supported\uff0cnotiType:");
            int n13 = ((PushMessage)object2).notiType;
            stringBuilder.append(n13);
            object2 = stringBuilder.toString();
            ((ObjectLogUtils)object).i(object2);
            return null;
        }
        n10 = ((PushMessage)object2).notiExType;
        int n14 = 2;
        if (n10 != n12 && n10 != n14 && n10 != n11) {
            object = PushLogUtils.LOG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Notification expansion type is not supported\uff0cnotiExType:");
            int n15 = ((PushMessage)object2).notiExType;
            stringBuilder.append(n15);
            object2 = stringBuilder.toString();
            ((ObjectLogUtils)object).i(object2);
            return null;
        }
        n92 = Build.VERSION.SDK_INT;
        String string2 = "twibida";
        n11 = 26;
        if (n92 >= n11) {
            q.a();
            object4 = ((PushMessage)object2).channelId;
            n92 = TextUtils.isEmpty((CharSequence)object4) ? 1 : 0;
            object4 = n92 != 0 ? string2 : ((PushMessage)object2).channelId;
            object4 = p.a((Context)object, (String)object4);
        } else {
            object4 = new Notification.Builder((Context)object);
        }
        long l8 = System.currentTimeMillis();
        Object object5 = ((Notification.Builder)object4).setWhen(l8).setShowWhen(n12 != 0).setAutoCancel(n12 != 0).setDefaults(n14).setDefaults(n12);
        Object object6 = z.b((Context)object, (PushMessage)object2);
        ((Notification.Builder)object5).setContentIntent((PendingIntent)object6);
        object5 = ((PushMessage)object2).floatNotice;
        object6 = "1";
        boolean n16 = ((String)object6).equals(object5);
        if (n16) {
            object5 = PushLogUtils.LOG;
            object3 = "head up";
            ((ObjectLogUtils)object5).g(object3);
            ((Notification.Builder)object4).setPriority(n14);
        } else {
            iterator = PushLogUtils.LOG;
            object5 = "no head up";
            ((ObjectLogUtils)((Object)iterator)).g(object5);
            ((Notification.Builder)object4).setPriority(0);
        }
        iterator = r.c((PushMessage)object2);
        if (iterator != null && (n9 = iterator.size()) > 0) {
            boolean bl;
            iterator = iterator.iterator();
            while (bl = iterator.hasNext()) {
                object5 = (PushExtensionBtn)iterator.next();
                int n13 = ((PushExtensionBtn)object5).type;
                Object object7 = ((PushExtensionBtn)object5).content;
                object3 = r.b((PushMessage)object2, n13, (String)object7);
                object5 = ((PushExtensionBtn)object5).txt;
                object3 = z.b((Context)object, (PushMessage)object3);
                object7 = new Notification.Action(0, (CharSequence)object5, (PendingIntent)object3);
                ((Notification.Builder)object4).addAction((Notification.Action)object7);
            }
        }
        if ((n8 = Build.VERSION.SDK_INT) >= n11) {
            object = ((PushMessage)object2).channelId;
            n8 = TextUtils.isEmpty((CharSequence)object) ? 1 : 0;
            if (n8 == 0) {
                string2 = ((PushMessage)object2).channelId;
            }
            e.a((Notification.Builder)object4, string2);
            object = ((PushMessage)object2).floatNotice;
            n8 = ((String)object6).equals(object) ? 1 : 0;
            if (n8 != 0) {
                object = "headup";
                e.a((Notification.Builder)object4, (String)object);
            }
        }
        object = new Bundle();
        ((BaseBundle)object).putBoolean("extra_from_tpush_noti", n12 != 0);
        ((Notification.Builder)object4).addExtras((Bundle)object);
        return object4;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void f(Context object, Intent object2) {
        block10: {
            int n8;
            String string2;
            int n9;
            block11: {
                Exception exception2;
                block9: {
                    Intent intent;
                    block8: {
                        String string3;
                        Object object3;
                        block7: {
                            if ((object2 = r.d((Intent)object2)) == null) {
                                PushLogUtils.LOG.i("handler notification messages, message empty");
                                return;
                            }
                            n9 = ((PushMessage)object2).notiOpenType;
                            string2 = "e:";
                            n8 = 1;
                            if (n8 != n9) break block11;
                            try {
                                intent = new Intent();
                                object3 = ((PushMessage)object2).notiOpenContent;
                                n8 = TextUtils.isEmpty((CharSequence)object3) ? 1 : 0;
                                if (n8 != 0 || (n8 = (int)(((String)(object3 = ((PushMessage)object2).notiOpenContent)).contains(string3 = "://") ? 1 : 0)) == 0) break block7;
                                object3 = ((PushMessage)object2).notiOpenContent;
                                object3 = Uri.parse((String)object3);
                                intent.setData((Uri)object3);
                                break block8;
                            }
                            catch (Exception exception2) {
                                break block9;
                            }
                        }
                        object3 = ((PushMessage)object2).packageName;
                        string3 = ((PushMessage)object2).notiOpenContent;
                        intent.setClassName((String)object3, string3);
                    }
                    n8 = 0x10800000;
                    intent.setFlags(n8);
                    ((Context)object).startActivity(intent);
                    break block10;
                }
                ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                string2 = exception2.getMessage();
                stringBuilder.append(string2);
                string2 = stringBuilder.toString();
                objectLogUtils.z(string2);
                r.g((Context)object, (PushMessage)object2);
                object = PushManager.getInstance().getPushListener();
                if (object != null) {
                    object = PushManager.getInstance().getPushListener();
                    long l8 = ((PushMessage)object2).messageId;
                    String string4 = exception2.getMessage();
                    object.onClickException(l8, string4);
                }
                break block10;
            }
            n8 = 2;
            if (n8 == n9) {
                try {
                    Object object4 = ((PushMessage)object2).notiOpenContent;
                    object4 = Uri.parse((String)object4);
                    String string5 = "android.intent.action.VIEW";
                    Intent intent = new Intent(string5, (Uri)object4);
                    n9 = 0x10000000;
                    intent.setFlags(n9);
                    ((Context)object).startActivity(intent);
                }
                catch (Exception exception) {
                    ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string2);
                    string2 = exception.getMessage();
                    stringBuilder.append(string2);
                    string2 = stringBuilder.toString();
                    objectLogUtils.z(string2);
                    r.g((Context)object, (PushMessage)object2);
                    object = PushManager.getInstance().getPushListener();
                    if (object == null) break block10;
                    object = PushManager.getInstance().getPushListener();
                    long l9 = ((PushMessage)object2).messageId;
                    String string6 = exception.getMessage();
                    object.onClickException(l9, string6);
                }
            }
        }
        r.a(((PushMessage)object2).messageId);
        PushUtils.x(((PushMessage)object2).messageId);
        object = Tracker.getInstance();
        long l10 = ((PushMessage)object2).messageId;
        ((Tracker)object).trackClick(l10, (PushMessage)object2);
    }

    private static void g(Context context, PushMessage object) {
        int n8;
        Object object2 = context.getPackageManager();
        Object object3 = new Intent("android.intent.action.MAIN");
        Object object4 = "android.intent.category.LAUNCHER";
        ((Intent)object3).addCategory((String)object4);
        object = ((PushMessage)object).packageName;
        ((Intent)object3).setPackage((String)object);
        object = null;
        object2 = ((PackageManager)object2).queryIntentActivities((Intent)object3, 0);
        if (object2 != null && (n8 = object2.size()) > 0) {
            object3 = ((ResolveInfo)object2.get((int)0)).activityInfo;
            if (object3 == null) {
                return;
            }
            object3 = new Intent();
            int n9 = 343932928;
            ((Intent)object3).setFlags(n9);
            object4 = object2.get(0);
            object4 = (ResolveInfo)object4;
            object4 = ((ResolveInfo)object4).activityInfo;
            object4 = ((ActivityInfo)object4).packageName;
            object = object2.get(0);
            object = (ResolveInfo)object;
            object = ((ResolveInfo)object).activityInfo;
            object = ((ActivityInfo)object).name;
            ((Intent)object3).setClassName((String)object4, (String)object);
            try {
                context.startActivity((Intent)object3);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                object = PushLogUtils.LOG;
                object2 = new StringBuilder();
                object3 = "e:";
                ((StringBuilder)object2).append((String)object3);
                String string2 = exception.getMessage();
                ((StringBuilder)object2).append(string2);
                string2 = ((StringBuilder)object2).toString();
                ((ObjectLogUtils)object).i(string2);
            }
        }
    }
}

