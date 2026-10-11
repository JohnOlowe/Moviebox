package com.transsion.push.utils;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.ga.AthenaAnalytics;
import com.transsion.push.PushConstants;
import com.transsion.push.config.PushRepository;
import qk.a;

/* compiled from: source */
public final class u {
    private static boolean a() {
        if (!z.e()) {
            return true;
        }
        try {
            Class.forName("com.transsion.tpush.tpms.PushContentProvider");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static boolean b(Context context) {
        int i11;
        if (!a()) {
            return false;
        }
        try {
            String str = (String) PushRepository.getInstance().getSpValue(PushConstants.SP_KEY_FCM_TOKEN, "");
            if (TextUtils.isEmpty(str)) {
                PushLogUtils.LOG.i("update provider active fail, token is empty");
                return false;
            }
            Uri parse = Uri.parse("content://com.transsion.tpush.tpms.PushContentProvider/active");
            ContentResolver contentResolver = context.getContentResolver();
            ContentValues contentValues = new ContentValues();
            contentValues.put(PushConstants.PROVIDER_VAID, AthenaAnalytics.H(a.a(), true));
            contentValues.put(PushConstants.PROVIDER_FIELD_PKG, context.getPackageName());
            contentValues.put("appId", PushUtils.e());
            contentValues.put(PushConstants.PROVIDER_FIELD_APP_KEY, PushUtils.f());
            contentValues.put("token", str);
            contentValues.put(PushConstants.PROVIDER_FIELD_UPDATE_TIME, Long.valueOf(System.currentTimeMillis()));
            if (NotificationAssistUtils.isOpenNotification(context)) {
                i11 = 1;
            } else {
                i11 = 2;
            }
            contentValues.put(PushConstants.PROVIDER_FIELD_NOTICE_ENABLE, Integer.valueOf(i11));
            contentValues.put("sdkVersion", "2.0.2.01");
            contentValues.put(PushConstants.PROVIDER_FIELD_SDK_VERSION_CODE, 17004);
            contentResolver.update(parse, contentValues, (String) null, (String[]) null);
            return true;
        } catch (Exception e11) {
            PushLogUtils.LOG.i("update provider active fail, e:" + e11.getMessage());
            return false;
        }
    }

    public static boolean c(Context context) {
        if (!a()) {
            return false;
        }
        Cursor cursor = null;
        try {
            Cursor query = context.getContentResolver().query(Uri.parse("content://com.transsion.tpush.tpms.PushContentProvider/config"), new String[]{PushUtils.e()}, (String) null, (String[]) null, (String) null);
            if (query == null || query.getCount() <= 0) {
                if (query != null) {
                    query.close();
                }
                return false;
            }
            query.moveToNext();
            int i11 = query.getInt(query.getColumnIndex(PushConstants.PROVIDER_FIELD_DESTROY));
            int i12 = query.getInt(query.getColumnIndex(PushConstants.PROVIDER_FIELD_SYNC_INFO_INTERVAL));
            ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
            objectLogUtils.g("updateConfig----->destroy:" + i11 + ", interval:" + i12);
            PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_SELF_DESTROYING, Integer.valueOf(i11));
            PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_SELF_DESTROYING_INTERVAL, Integer.valueOf(i12));
            query.close();
            return true;
        } catch (Exception e11) {
            ObjectLogUtils objectLogUtils2 = PushLogUtils.LOG;
            objectLogUtils2.i("update provider config fail, e:" + e11.getMessage());
            if (cursor != null) {
                cursor.close();
            }
            return false;
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }
}
