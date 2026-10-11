/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.ActivityCompat;
import androidx.core.content.b;
import androidx.core.content.f;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.c0;
import com.tencent.mmkv.MMKV;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.viewmodel.j0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class a0 {
    public static final a0 a;
    private static final ContentResolver b;

    static {
        a0 a02;
        a = a02 = new a0();
        b = ((Context)Utils.a()).getContentResolver();
    }

    private a0() {
    }

    private final boolean b(File object) {
        boolean bl;
        boolean bl2;
        boolean bl3 = true;
        if (object == null) {
            return bl3;
        }
        boolean bl4 = ((File)object).exists();
        if (bl4) {
            return bl3;
        }
        Object object2 = ((File)object).getParentFile();
        if (object2 != null && !(bl2 = ((File)object2).exists())) {
            bl = this.b((File)object2);
        } else {
            bl4 = ((File)object).mkdirs();
            if (!bl4 && !(bl4 = ((File)object).exists())) {
                bl3 = false;
            }
            if (!bl3) {
                object2 = new StringBuilder();
                String string2 = "createFileDir fail ";
                ((StringBuilder)object2).append(string2);
                ((StringBuilder)object2).append(object);
                object = ((StringBuilder)object2).toString();
                object2 = "FileUtil";
                Log.e((String)object2, (String)object);
            }
            bl = bl3;
        }
        return bl;
    }

    private final void c(File object) {
        block10: {
            this.b((File)object);
            boolean bl = ((File)object).exists();
            if (bl && (bl = ((File)object).isDirectory())) {
                ((File)object).delete();
            }
            if (!(bl = ((File)object).exists())) {
                bl = ((File)object).createNewFile();
                if (bl) break block10;
                object = ((File)object).getAbsolutePath();
                StringBuilder stringBuilder = new StringBuilder();
                String string2 = "create file failure --> file.path = ";
                stringBuilder.append(string2);
                stringBuilder.append((String)object);
                object = stringBuilder.toString();
                try {
                    this.t((String)object);
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                }
            }
        }
    }

    private final File g(Context object) {
        String string2;
        File file;
        boolean bl;
        object = ((Context)Utils.a()).getFilesDir();
        File file2 = null;
        if (object != null && ((bl = (file = new File((File)object, string2 = "outside")).mkdirs()) || (bl = file.exists()) && (bl = file.isDirectory()))) {
            file2 = file;
        }
        return file2;
    }

    private final File h(String string2) {
        Object object = Utils.a();
        String string3 = "getApp(...)";
        Intrinsics.g(object, string3);
        object = this.g((Context)object);
        object = object != null ? ((File)object).getAbsolutePath() : null;
        string2 = this.i((String)object, string2);
        object = new File(string2);
        this.c((File)object);
        return object;
    }

    private final String i(String string2, String string3) {
        String string4 = File.separator;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(string4);
        stringBuilder.append(string3);
        stringBuilder.append(".jpg");
        return stringBuilder.toString();
    }

    private final String[] l() {
        String[] stringArray;
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 33;
        int n10 = 1;
        if (n8 < n9) {
            String string2;
            stringArray = new String[n10];
            stringArray[0] = string2 = "android.permission.WRITE_EXTERNAL_STORAGE";
        } else {
            String string3;
            stringArray = new String[n10];
            stringArray[0] = string3 = "android.permission.READ_MEDIA_VIDEO";
        }
        return stringArray;
    }

    private final boolean q(long l8, String string2) {
        Date date = new Date(l8);
        Object object = new SimpleDateFormat(string2);
        String string3 = ((DateFormat)object).format(date);
        string2 = "format(...)";
        Intrinsics.g(string3, string2);
        date = new Date();
        object = ((DateFormat)object).format(date);
        Intrinsics.g(object, string2);
        return Intrinsics.c(string3, object);
    }

    private final boolean r(long l8) {
        return this.q(l8, "yyyy-MM-dd");
    }

    private final boolean s(long l8) {
        Date date = c0.k(c0.h(l8));
        Object object = new Date();
        String string2 = "yyyy-MM-dd";
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(string2);
        object = simpleDateFormat.format((Date)object);
        object = simpleDateFormat.parse((String)object);
        boolean bl = false;
        simpleDateFormat = null;
        if (object != null) {
            long l9;
            long l10 = ((Date)object).getTime();
            l8 = date.getTime();
            l8 = 1L;
            long l11 = l8 - (l10 -= l8);
            long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
            if (l12 <= 0 && (l12 = (l9 = l10 - (l8 = 86400000L)) == 0L ? 0 : (l9 < 0L ? -1 : 1)) < 0) {
                bl = true;
            }
        }
        return bl;
    }

    private final String v(String string2) {
        int n8 = string2.hashCode();
        switch (n8) {
            default: {
                switch (n8) {
                    default: {
                        break;
                    }
                    case 1569: {
                        String string3 = "12";
                        n8 = string2.equals(string3) ? 1 : 0;
                        if (n8 == 0) break;
                        string2 = "Dec";
                        break;
                    }
                    case 1568: {
                        String string4 = "11";
                        n8 = string2.equals(string4) ? 1 : 0;
                        if (n8 == 0) break;
                        string2 = "Nov";
                        break;
                    }
                    case 1567: {
                        String string5 = "10";
                        n8 = string2.equals(string5) ? 1 : 0;
                        if (n8 == 0) break;
                        string2 = "Oct";
                        break;
                    }
                }
                break;
            }
            case 1545: {
                String string6 = "09";
                n8 = string2.equals(string6) ? 1 : 0;
                if (n8 == 0) break;
                string2 = "Sept";
                break;
            }
            case 1544: {
                String string7 = "08";
                n8 = string2.equals(string7) ? 1 : 0;
                if (n8 == 0) break;
                string2 = "Aug";
                break;
            }
            case 1543: {
                String string8 = "07";
                n8 = string2.equals(string8) ? 1 : 0;
                if (n8 == 0) break;
                string2 = "Jul";
                break;
            }
            case 1542: {
                String string9 = "06";
                n8 = string2.equals(string9) ? 1 : 0;
                if (n8 == 0) break;
                string2 = "Jun";
                break;
            }
            case 1541: {
                String string10 = "05";
                n8 = string2.equals(string10) ? 1 : 0;
                if (n8 == 0) break;
                string2 = "May";
                break;
            }
            case 1540: {
                String string11 = "04";
                n8 = string2.equals(string11) ? 1 : 0;
                if (n8 == 0) break;
                string2 = "Apr";
                break;
            }
            case 1539: {
                String string12 = "03";
                n8 = string2.equals(string12) ? 1 : 0;
                if (n8 == 0) break;
                string2 = "Mar";
                break;
            }
            case 1538: {
                String string13 = "02";
                n8 = string2.equals(string13) ? 1 : 0;
                if (n8 == 0) break;
                string2 = "Feb";
                break;
            }
            case 1537: {
                String string14 = "01";
                n8 = string2.equals(string14) ? 1 : 0;
                if (n8 == 0) break;
                string2 = "Jan";
            }
        }
        return string2;
    }

    public final boolean a() {
        Application application;
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 33;
        if (n8 < n9) {
            application = Utils.a();
            String string2 = "android.permission.WRITE_EXTERNAL_STORAGE";
            n8 = f.b(application, string2);
        } else {
            application = Utils.a();
            String string3 = "android.permission.READ_MEDIA_VIDEO";
            n8 = androidx.core.content.b.checkSelfPermission(application, string3);
        }
        if (!n8) {
            n8 = 1;
        } else {
            n8 = 0;
            application = null;
        }
        return n8 != 0;
    }

    public final Bitmap d(String string2) {
        String string3 = "path";
        Intrinsics.h(string2, string3);
        boolean bl = TextUtils.isEmpty(string2);
        if (bl) {
            return null;
        }
        return BitmapFactory.decodeFile(string2);
    }

    public final long e(String object) {
        Intrinsics.h(object, "filePath");
        File file = new File((String)object);
        long l8 = file.lastModified();
        object = new Date(l8);
        return c0.a((Date)object);
    }

    public final long f(String string2) {
        Intrinsics.h(string2, "path");
        File file = new File(string2);
        return file.length();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final String j(j0 object) {
        Exception exception2;
        Object object2;
        String string2;
        block4: {
            Object object3;
            string2 = "";
            object2 = "video";
            Intrinsics.h(object, (String)object2);
            try {
                object2 = Utils.a();
                object3 = "getApp(...)";
                Intrinsics.g(object2, (String)object3);
                object2 = this.g((Context)object2);
                object2 = object2 != null ? ((File)object2).getAbsolutePath() : null;
            }
            catch (Exception exception2) {
                break block4;
            }
            object = ((j0)object).e();
            if (object == null) {
                object = string2;
            }
            object = this.k((String)object);
            object3 = new File((String)(object = this.i((String)object2, (String)object)));
            boolean bl = ((File)object3).exists();
            if (!bl || !(bl = ((File)object3).isFile())) return string2;
            object = ((File)object3).getAbsolutePath();
            object2 = "getAbsolutePath(...)";
            Intrinsics.g(object, (String)object2);
            return object;
        }
        String string3 = Log.getStackTraceString(exception2);
        object2 = new StringBuilder();
        String string4 = "getLocalVideoCover e = ";
        ((StringBuilder)object2).append(string4);
        ((StringBuilder)object2).append(string3);
        string3 = ((StringBuilder)object2).toString();
        this.t(string3);
        return string2;
    }

    public final String k(String string2) {
        Object object = "filePath";
        Intrinsics.h(string2, (String)object);
        boolean bl = TextUtils.isEmpty(string2);
        if (bl) {
            return "";
        }
        object = new File(string2);
        string2 = ((File)object).getName();
        Intrinsics.g(string2, "getName(...)");
        return string2;
    }

    public final Bitmap m(j0 object) {
        Intrinsics.h(object, "video");
        Object object2 = new BitmapFactory.Options();
        ((BitmapFactory.Options)object2).inDither = false;
        Object object3 = Bitmap.Config.ARGB_8888;
        ((BitmapFactory.Options)object2).inPreferredConfig = object3;
        object3 = b;
        long l8 = ((j0)object).c();
        object2 = MediaStore.Video.Thumbnails.getThumbnail((ContentResolver)object3, l8, 1, (BitmapFactory.Options)object2);
        object = ((j0)object).d();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("getVideoThumbnail --- name = ");
        ((StringBuilder)object3).append((String)object);
        ((StringBuilder)object3).append(" ----  bitmap = ");
        ((StringBuilder)object3).append(object2);
        object = ((StringBuilder)object3).toString();
        this.u((String)object);
        return object2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final List n() {
        Throwable throwable2;
        Cursor cursor;
        block7: {
            ArrayList<j0> arrayList;
            block6: {
                arrayList = new ArrayList<j0>();
                cursor = null;
                try {
                    Object object = b;
                    Object object2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    String string2 = "title";
                    int n8 = 0;
                    Object var7_11 = null;
                    String string3 = null;
                    String string4 = null;
                    cursor = ((ContentResolver)object).query((Uri)object2, null, null, null, string2);
                    while (true) {
                        Intrinsics.e(cursor);
                        int n9 = cursor.moveToNext();
                        if (n9 != 0) {
                            j0 j02;
                            object = "_data";
                            n9 = cursor.getColumnIndexOrThrow((String)object);
                            string3 = cursor.getString(n9);
                            if ((n9 = (int)(this.o(string3) ? 1 : 0)) == 0) continue;
                            object = "_id";
                            n9 = cursor.getColumnIndexOrThrow((String)object);
                            n8 = cursor.getInt(n9);
                            object = "_display_name";
                            n9 = cursor.getColumnIndexOrThrow((String)object);
                            string4 = cursor.getString(n9);
                            object = "resolution";
                            n9 = cursor.getColumnIndexOrThrow((String)object);
                            string2 = cursor.getString(n9);
                            object = "_size";
                            n9 = cursor.getColumnIndexOrThrow((String)object);
                            long l8 = cursor.getLong(n9);
                            Object object3 = "duration";
                            int n10 = cursor.getColumnIndexOrThrow((String)object3);
                            long l9 = cursor.getLong(n10);
                            Object object4 = "date_modified";
                            int n11 = cursor.getColumnIndexOrThrow((String)object4);
                            long l10 = cursor.getLong(n11);
                            String string5 = "width";
                            int n12 = cursor.getColumnIndexOrThrow(string5);
                            n12 = cursor.getInt(n12);
                            String string6 = "height";
                            int n13 = cursor.getColumnIndexOrThrow(string6);
                            n13 = cursor.getInt(n13);
                            object = l8;
                            object4 = l10;
                            Long l11 = l9;
                            object2 = j02;
                            object3 = object;
                            Object object5 = object4;
                            object4 = l11;
                            int n14 = n12;
                            n12 = n13;
                            j02 = new j0(n8, string3, string4, string2, (Long)object, (Long)object5, l11, n14, n13);
                            arrayList.add(j02);
                            continue;
                        }
                        break block6;
                        break;
                    }
                }
                catch (Throwable throwable2) {
                    break block7;
                }
                catch (Exception exception) {}
                {
                    exception.printStackTrace();
                    String string7 = Log.getStackTraceString(exception);
                    StringBuilder stringBuilder = new StringBuilder();
                    String string8 = "\u51fa\u95ee\u9898\u4e86 --- ";
                    stringBuilder.append(string8);
                    stringBuilder.append(string7);
                    string7 = stringBuilder.toString();
                    this.u(string7);
                    if (cursor == null) return arrayList;
                }
            }
            cursor.close();
            return arrayList;
        }
        if (cursor == null) throw throwable2;
        cursor.close();
        throw throwable2;
    }

    public final boolean o(String string2) {
        if (string2 != null) {
            File file = new File(string2);
            return file.exists();
        }
        return false;
    }

    public final boolean p(Activity activity) {
        Intrinsics.h(activity, "activity");
        String[] stringArray = com.transsion.baselib.report.launch.b.a;
        MMKV mMKV = stringArray.b();
        String string2 = "download_local_permission_first";
        boolean bl = true;
        int n8 = mMKV.getBoolean(string2, bl);
        if (n8 != 0) {
            stringArray.b().putBoolean(string2, false);
            return false;
        }
        stringArray = this.l();
        n8 = stringArray.length;
        boolean bl2 = false;
        string2 = null;
        for (int i8 = 0; i8 < n8; ++i8) {
            String string3 = stringArray[i8];
            boolean bl3 = ActivityCompat.j(activity, string3);
            if (bl3) continue;
            bl2 = bl;
        }
        return bl2;
    }

    public final void t(String string2) {
        Intrinsics.h(string2, "msg");
    }

    public final void u(String string2) {
        Intrinsics.h(string2, "msg");
        Log.e("zxb_log_historical", string2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final String w(String object, Bitmap object2) {
        StringBuilder stringBuilder;
        Object object3;
        Object object4;
        block4: {
            Intrinsics.h(object2, "bm");
            object4 = "";
            object = this.h((String)object);
            try {
                object3 = new FileOutputStream((File)object);
                Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                int n8 = 100;
                ((Bitmap)object2).compress(compressFormat, n8, (OutputStream)object3);
                ((OutputStream)object3).flush();
                ((FileOutputStream)object3).close();
                object = ((File)object).getAbsolutePath();
                object2 = "getAbsolutePath(...)";
                Intrinsics.g(object, (String)object2);
            }
            catch (IOException iOException) {
                // empty catch block
                break block4;
            }
            try {
                object2 = new StringBuilder();
                object4 = "the picture is save to your phone! --- coverPath = ";
                ((StringBuilder)object2).append((String)object4);
                ((StringBuilder)object2).append((String)object);
                object2 = ((StringBuilder)object2).toString();
                this.t((String)object2);
                return object;
            }
            catch (IOException iOException) {
                object4 = object;
            }
        }
        ((Throwable)((Object)stringBuilder)).printStackTrace();
        object = Log.getStackTraceString((Throwable)((Object)stringBuilder));
        stringBuilder = new StringBuilder();
        object3 = "\u4fdd\u5b58\u56fe\u7247\u51fa\u73b0\u4e86\u5f02\u5e38 --- ex = ";
        stringBuilder.append((String)object3);
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        this.t((String)object);
        return object4;
    }

    public final void x() {
        Object object = Utils.a();
        object = ((Context)object).getPackageName();
        Object object2 = new Intent((String)object);
        int n8 = 0x10000000;
        ((Intent)object2).setFlags(n8);
        String string2 = "com.google.android.permissioncontroller";
        String string3 = "com.android.permissioncontroller.permission.ui.ManagePermissionsActivity";
        object = new ComponentName(string2, string3);
        ((Intent)object2).setComponent((ComponentName)object);
        object = Utils.a();
        try {
            ((Context)object).startActivity((Intent)object2);
        }
        catch (Exception exception) {
            object2 = Log.getStackTraceString(exception);
            object = new StringBuilder();
            string2 = "\u8df3\u8f6c\u5e94\u7528\u6743\u9650\u8bbe\u7f6e\u754c\u9762\u5931\u8d25 e = ";
            ((StringBuilder)object).append(string2);
            ((StringBuilder)object).append((String)object2);
            object2 = ((StringBuilder)object).toString();
            this.u((String)object2);
            this.y();
        }
    }

    public final void y() {
        Intent intent = new Intent();
        intent.addFlags(0x10000000);
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        Object object = ((Context)Utils.a()).getPackageName();
        object = Uri.fromParts("package", (String)object, null);
        intent.setData((Uri)object);
        ((Context)Utils.a()).startActivity(intent);
    }

    public final String z(long l8) {
        int n8;
        boolean n9 = this.r(l8);
        String string2 = "getString(...)";
        if (n9) {
            Object list2 = Utils.a();
            int n82 = R$string.download_today;
            list2 = ((Context)list2).getString(n82);
            Intrinsics.g(list2, string2);
            return list2;
        }
        boolean bl = this.s(l8);
        if (bl) {
            Object object = Utils.a();
            int n10 = R$string.download_yesterday;
            object = ((Context)object).getString(n10);
            Intrinsics.g(object, string2);
            return object;
        }
        String string3 = TimeUtilKt.k(l8);
        int n11 = string3.length();
        if (n11 == (n8 = 5)) {
            String[] stringArray = new String[]{"-"};
            int n12 = 6;
            List list2 = StringsKt.S0(string3, stringArray, false, 0, n12, null);
            n8 = 0;
            String string4 = (String)list2.get(0);
            string4 = this.v(string4);
            int n13 = 1;
            list2 = list2.get(n13);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string4);
            string4 = ".";
            stringBuilder.append(string4);
            stringBuilder.append(list2);
            string3 = stringBuilder.toString();
        }
        return string3;
    }
}

