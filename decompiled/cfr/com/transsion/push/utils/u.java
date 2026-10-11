/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.ga.AthenaAnalytics;
import com.transsion.push.config.PushRepository;
import com.transsion.push.utils.NotificationAssistUtils;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.PushUtils;
import com.transsion.push.utils.z;
import qk.a;

public final class u {
    private static boolean a() {
        boolean bl = z.e();
        boolean bl2 = true;
        if (!bl) {
            return bl2;
        }
        String string2 = "com.transsion.tpush.tpms.PushContentProvider";
        try {
            Class.forName(string2);
            return bl2;
        }
        catch (ClassNotFoundException classNotFoundException) {
            return false;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Context object) {
        Exception exception2;
        block4: {
            Object object2;
            Object object3;
            Object object4;
            int n8 = u.a();
            if (n8 == 0) {
                return false;
            }
            try {
                object4 = PushRepository.getInstance();
                object3 = "push_token";
                object2 = "";
                object4 = ((PushRepository)object4).getSpValue((String)object3, object2);
                object4 = (String)object4;
                boolean bl = TextUtils.isEmpty((CharSequence)object4);
                if (bl) {
                    object = PushLogUtils.LOG;
                    object4 = "update provider active fail, token is empty";
                    ((ObjectLogUtils)object).i(object4);
                    return false;
                }
            }
            catch (Exception exception2) {
                break block4;
            }
            object3 = "content://com.transsion.tpush.tpms.PushContentProvider/active";
            object3 = Uri.parse((String)object3);
            object2 = ((Context)object).getContentResolver();
            ContentValues contentValues = new ContentValues();
            Object object5 = "vaid";
            Object object6 = a.a();
            int n9 = 1;
            object6 = AthenaAnalytics.H((Context)object6, n9 != 0);
            contentValues.put((String)object5, (String)object6);
            object5 = "pkg";
            object6 = ((Context)object).getPackageName();
            contentValues.put((String)object5, (String)object6);
            object5 = "appId";
            object6 = PushUtils.e();
            contentValues.put((String)object5, (String)object6);
            object5 = "appKey";
            object6 = PushUtils.f();
            contentValues.put((String)object5, (String)object6);
            object5 = "token";
            contentValues.put((String)object5, (String)object4);
            object4 = "update_time";
            long l8 = System.currentTimeMillis();
            object5 = l8;
            contentValues.put((String)object4, (Long)object5);
            object4 = "noticeEnable";
            int n10 = NotificationAssistUtils.isOpenNotification((Context)object);
            n10 = n10 != 0 ? n9 : 2;
            object = n10;
            contentValues.put((String)object4, (Integer)object);
            object = "sdkVersion";
            object4 = "2.0.2.01";
            contentValues.put((String)object, (String)object4);
            object = "sdkVersionCode";
            n8 = 17004;
            object4 = n8;
            contentValues.put((String)object, (Integer)object4);
            n10 = 0;
            object = null;
            ((ContentResolver)object2).update((Uri)object3, contentValues, null, null);
            return n9 != 0;
        }
        ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("update provider active fail, e:");
        String string2 = exception2.getMessage();
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        objectLogUtils.i(string2);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean c(Context object) {
        Throwable throwable2;
        Cursor cursor;
        block9: {
            boolean bl = u.a();
            if (!bl) {
                return false;
            }
            bl = false;
            cursor = null;
            Object object2 = "content://com.transsion.tpush.tpms.PushContentProvider/config";
            try {
                int n8;
                Object object3 = Uri.parse((String)object2);
                Object object4 = ((Context)object).getContentResolver();
                object = PushUtils.e();
                Object object5 = new String[]{object};
                cursor = ((ContentResolver)object4).query((Uri)object3, (String[])object5, null, null, null);
                if (cursor != null && (n8 = cursor.getCount()) > 0) {
                    cursor.moveToNext();
                    object = "destroy";
                    n8 = cursor.getColumnIndex((String)object);
                    n8 = cursor.getInt(n8);
                    object2 = "syncInfoInterval";
                    int n9 = cursor.getColumnIndex((String)object2);
                    n9 = cursor.getInt(n9);
                    object4 = PushLogUtils.LOG;
                    object3 = new StringBuilder();
                    object5 = "updateConfig----->destroy:";
                    ((StringBuilder)object3).append((String)object5);
                    ((StringBuilder)object3).append(n8);
                    object5 = ", interval:";
                    ((StringBuilder)object3).append((String)object5);
                    ((StringBuilder)object3).append(n9);
                    object3 = ((StringBuilder)object3).toString();
                    ((ObjectLogUtils)object4).g(object3);
                    object4 = PushRepository.getInstance();
                    object3 = "push_self_destroying";
                    object = n8;
                    ((PushRepository)object4).putSpValue((String)object3, object);
                    object = PushRepository.getInstance();
                    object4 = "push_self_destroying_interval";
                    object2 = n9;
                    ((PushRepository)object).putSpValue((String)object4, object2);
                    cursor.close();
                    return true;
                }
                if (cursor != null) {
                    cursor.close();
                }
                return false;
            }
            catch (Throwable throwable2) {
                break block9;
            }
            catch (Exception exception) {}
            {
                object2 = PushLogUtils.LOG;
                StringBuilder stringBuilder = new StringBuilder();
                String string2 = "update provider config fail, e:";
                stringBuilder.append(string2);
                String string3 = exception.getMessage();
                stringBuilder.append(string3);
                string3 = stringBuilder.toString();
                ((ObjectLogUtils)object2).i(string3);
                if (cursor != null) {
                    cursor.close();
                }
                return false;
            }
        }
        if (cursor != null) {
            cursor.close();
        }
        throw throwable2;
    }
}

