package com.transsnet.downloader.viewmodel;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.b;
import androidx.core.content.f;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.c0;
import com.cloud.tmc.integration.bridge.NativeRequestBridge;
import com.cloud.tmc.miniapp.prepare.steps.PrepareException;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsnet.downloader.R$string;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.mvel2.ast.ASTNode;

/* compiled from: source */
public final class a0 {

    /* renamed from: a  reason: collision with root package name */
    public static final a0 f72043a = new a0();

    /* renamed from: b  reason: collision with root package name */
    private static final ContentResolver f72044b = Utils.a().getContentResolver();

    private a0() {
    }

    private final boolean b(File file) {
        boolean z10 = true;
        if (file == null || file.exists()) {
            return true;
        }
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            return b(parentFile);
        }
        if (!file.mkdirs() && !file.exists()) {
            z10 = false;
        }
        if (!z10) {
            Log.e("FileUtil", "createFileDir fail " + file);
        }
        return z10;
    }

    private final void c(File file) {
        b(file);
        if (file.exists() && file.isDirectory()) {
            file.delete();
        }
        if (!file.exists()) {
            try {
                if (!file.createNewFile()) {
                    String absolutePath = file.getAbsolutePath();
                    t("create file failure --> file.path = " + absolutePath);
                }
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
    }

    private final File g(Context context) {
        File filesDir = Utils.a().getFilesDir();
        if (filesDir == null) {
            return null;
        }
        File file = new File(filesDir, "outside");
        if (file.mkdirs() || (file.exists() && file.isDirectory())) {
            return file;
        }
        return null;
    }

    private final File h(String str) {
        String str2;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        File g11 = g(a11);
        if (g11 != null) {
            str2 = g11.getAbsolutePath();
        } else {
            str2 = null;
        }
        File file = new File(i(str2, str));
        c(file);
        return file;
    }

    private final String i(String str, String str2) {
        String str3 = File.separator;
        return str + str3 + str2 + ".jpg";
    }

    private final String[] l() {
        if (Build.VERSION.SDK_INT < 33) {
            return new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"};
        }
        return new String[]{"android.permission.READ_MEDIA_VIDEO"};
    }

    private final boolean q(long j11, String str) {
        Date date = new Date(j11);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str);
        String format = simpleDateFormat.format(date);
        Intrinsics.g(format, "format(...)");
        String format2 = simpleDateFormat.format(new Date());
        Intrinsics.g(format2, "format(...)");
        return Intrinsics.c(format, format2);
    }

    private final boolean r(long j11) {
        return q(j11, "yyyy-MM-dd");
    }

    private final boolean s(long j11) {
        Date k11 = c0.k(c0.h(j11));
        Date date = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date parse = simpleDateFormat.parse(simpleDateFormat.format(date));
        if (parse == null) {
            return false;
        }
        long time = parse.getTime() - k11.getTime();
        if (1 > time || time >= 86400000) {
            return false;
        }
        return true;
    }

    private final String v(String str) {
        int hashCode = str.hashCode();
        switch (hashCode) {
            case 1537:
                if (!str.equals("01")) {
                    return str;
                }
                return "Jan";
            case 1538:
                if (!str.equals("02")) {
                    return str;
                }
                return "Feb";
            case 1539:
                if (!str.equals("03")) {
                    return str;
                }
                return "Mar";
            case 1540:
                if (!str.equals("04")) {
                    return str;
                }
                return "Apr";
            case 1541:
                if (!str.equals("05")) {
                    return str;
                }
                return "May";
            case 1542:
                if (!str.equals("06")) {
                    return str;
                }
                return "Jun";
            case 1543:
                if (!str.equals("07")) {
                    return str;
                }
                return "Jul";
            case 1544:
                if (!str.equals("08")) {
                    return str;
                }
                return "Aug";
            case 1545:
                if (!str.equals("09")) {
                    return str;
                }
                return "Sept";
            default:
                switch (hashCode) {
                    case 1567:
                        if (!str.equals("10")) {
                            return str;
                        }
                        return "Oct";
                    case 1568:
                        if (!str.equals(PrepareException.ERROR_DOWNLOAD_PACKAGE_URL_EMPTY)) {
                            return str;
                        }
                        return "Nov";
                    case 1569:
                        if (!str.equals("12")) {
                            return str;
                        }
                        return "Dec";
                    default:
                        return str;
                }
        }
    }

    public final boolean a() {
        int i11;
        if (Build.VERSION.SDK_INT < 33) {
            i11 = f.b(Utils.a(), "android.permission.WRITE_EXTERNAL_STORAGE");
        } else {
            i11 = b.checkSelfPermission(Utils.a(), "android.permission.READ_MEDIA_VIDEO");
        }
        if (i11 == 0) {
            return true;
        }
        return false;
    }

    public final Bitmap d(String str) {
        Intrinsics.h(str, "path");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return BitmapFactory.decodeFile(str);
    }

    public final long e(String str) {
        Intrinsics.h(str, NativeRequestBridge.KEY_FILE_PATH);
        return c0.a(new Date(new File(str).lastModified()));
    }

    public final long f(String str) {
        Intrinsics.h(str, "path");
        return new File(str).length();
    }

    public final String j(j0 j0Var) {
        String str;
        Intrinsics.h(j0Var, "video");
        try {
            Application a11 = Utils.a();
            Intrinsics.g(a11, "getApp(...)");
            File g11 = g(a11);
            if (g11 != null) {
                str = g11.getAbsolutePath();
            } else {
                str = null;
            }
            String e11 = j0Var.e();
            if (e11 == null) {
                e11 = "";
            }
            File file = new File(i(str, k(e11)));
            if (file.exists() && file.isFile()) {
                String absolutePath = file.getAbsolutePath();
                Intrinsics.g(absolutePath, "getAbsolutePath(...)");
                return absolutePath;
            }
        } catch (Exception e12) {
            String stackTraceString = Log.getStackTraceString(e12);
            t("getLocalVideoCover e = " + stackTraceString);
        }
        return "";
    }

    public final String k(String str) {
        Intrinsics.h(str, NativeRequestBridge.KEY_FILE_PATH);
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String name = new File(str).getName();
        Intrinsics.g(name, "getName(...)");
        return name;
    }

    public final Bitmap m(j0 j0Var) {
        Intrinsics.h(j0Var, "video");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = false;
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        Bitmap thumbnail = MediaStore.Video.Thumbnails.getThumbnail(f72044b, (long) j0Var.c(), 1, options);
        String d11 = j0Var.d();
        u("getVideoThumbnail --- name = " + d11 + " ----  bitmap = " + thumbnail);
        return thumbnail;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x00bc, code lost:
        if (r1 == null) goto L_0x00bf;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List n() {
        /*
            r15 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            android.content.ContentResolver r2 = f72044b     // Catch:{ Exception -> 0x009b }
            android.net.Uri r3 = android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI     // Catch:{ Exception -> 0x009b }
            java.lang.String r7 = "title"
            r4 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r1 = r2.query(r3, r4, r5, r6, r7)     // Catch:{ Exception -> 0x009b }
        L_0x0013:
            kotlin.jvm.internal.Intrinsics.e(r1)     // Catch:{ Exception -> 0x009b }
            boolean r2 = r1.moveToNext()     // Catch:{ Exception -> 0x009b }
            if (r2 == 0) goto L_0x009d
            java.lang.String r2 = "_data"
            int r2 = r1.getColumnIndexOrThrow(r2)     // Catch:{ Exception -> 0x009b }
            java.lang.String r5 = r1.getString(r2)     // Catch:{ Exception -> 0x009b }
            boolean r2 = r15.o(r5)     // Catch:{ Exception -> 0x009b }
            if (r2 != 0) goto L_0x002d
            goto L_0x0013
        L_0x002d:
            java.lang.String r2 = "_id"
            int r2 = r1.getColumnIndexOrThrow(r2)     // Catch:{ Exception -> 0x009b }
            int r4 = r1.getInt(r2)     // Catch:{ Exception -> 0x009b }
            java.lang.String r2 = "_display_name"
            int r2 = r1.getColumnIndexOrThrow(r2)     // Catch:{ Exception -> 0x009b }
            java.lang.String r6 = r1.getString(r2)     // Catch:{ Exception -> 0x009b }
            java.lang.String r2 = "resolution"
            int r2 = r1.getColumnIndexOrThrow(r2)     // Catch:{ Exception -> 0x009b }
            java.lang.String r7 = r1.getString(r2)     // Catch:{ Exception -> 0x009b }
            java.lang.String r2 = "_size"
            int r2 = r1.getColumnIndexOrThrow(r2)     // Catch:{ Exception -> 0x009b }
            long r2 = r1.getLong(r2)     // Catch:{ Exception -> 0x009b }
            java.lang.String r8 = "duration"
            int r8 = r1.getColumnIndexOrThrow(r8)     // Catch:{ Exception -> 0x009b }
            long r8 = r1.getLong(r8)     // Catch:{ Exception -> 0x009b }
            java.lang.String r10 = "date_modified"
            int r10 = r1.getColumnIndexOrThrow(r10)     // Catch:{ Exception -> 0x009b }
            long r10 = r1.getLong(r10)     // Catch:{ Exception -> 0x009b }
            java.lang.String r12 = "width"
            int r12 = r1.getColumnIndexOrThrow(r12)     // Catch:{ Exception -> 0x009b }
            int r12 = r1.getInt(r12)     // Catch:{ Exception -> 0x009b }
            java.lang.String r13 = "height"
            int r13 = r1.getColumnIndexOrThrow(r13)     // Catch:{ Exception -> 0x009b }
            int r13 = r1.getInt(r13)     // Catch:{ Exception -> 0x009b }
            com.transsnet.downloader.viewmodel.j0 r14 = new com.transsnet.downloader.viewmodel.j0     // Catch:{ Exception -> 0x009b }
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch:{ Exception -> 0x009b }
            java.lang.Long r10 = java.lang.Long.valueOf(r10)     // Catch:{ Exception -> 0x009b }
            java.lang.Long r11 = java.lang.Long.valueOf(r8)     // Catch:{ Exception -> 0x009b }
            r3 = r14
            r8 = r2
            r9 = r10
            r10 = r11
            r11 = r12
            r12 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)     // Catch:{ Exception -> 0x009b }
            r0.add(r14)     // Catch:{ Exception -> 0x009b }
            goto L_0x0013
        L_0x0099:
            r0 = move-exception
            goto L_0x00c0
        L_0x009b:
            r2 = move-exception
            goto L_0x00a1
        L_0x009d:
            r1.close()
            goto L_0x00bf
        L_0x00a1:
            r2.printStackTrace()     // Catch:{ all -> 0x0099 }
            java.lang.String r2 = android.util.Log.getStackTraceString(r2)     // Catch:{ all -> 0x0099 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0099 }
            r3.<init>()     // Catch:{ all -> 0x0099 }
            java.lang.String r4 = "出问题了 --- "
            r3.append(r4)     // Catch:{ all -> 0x0099 }
            r3.append(r2)     // Catch:{ all -> 0x0099 }
            java.lang.String r2 = r3.toString()     // Catch:{ all -> 0x0099 }
            r15.u(r2)     // Catch:{ all -> 0x0099 }
            if (r1 == 0) goto L_0x00bf
            goto L_0x009d
        L_0x00bf:
            return r0
        L_0x00c0:
            if (r1 == 0) goto L_0x00c5
            r1.close()
        L_0x00c5:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.viewmodel.a0.n():java.util.List");
    }

    public final boolean o(String str) {
        if (str != null) {
            return new File(str).exists();
        }
        return false;
    }

    public final boolean p(Activity activity) {
        Intrinsics.h(activity, "activity");
        com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
        if (bVar.b().getBoolean("download_local_permission_first", true)) {
            bVar.b().putBoolean("download_local_permission_first", false);
            return false;
        }
        boolean z10 = false;
        for (String j11 : l()) {
            if (!ActivityCompat.j(activity, j11)) {
                z10 = true;
            }
        }
        return z10;
    }

    public final void t(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
    }

    public final void u(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        Log.e("zxb_log_historical", str);
    }

    public final String w(String str, Bitmap bitmap) {
        Intrinsics.h(bitmap, "bm");
        String str2 = "";
        File h11 = h(str);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(h11);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            String absolutePath = h11.getAbsolutePath();
            Intrinsics.g(absolutePath, "getAbsolutePath(...)");
            try {
                t("the picture is save to your phone! --- coverPath = " + absolutePath);
                return absolutePath;
            } catch (IOException e11) {
                e = e11;
                str2 = absolutePath;
            }
        } catch (IOException e12) {
            e = e12;
            e.printStackTrace();
            String stackTraceString = Log.getStackTraceString(e);
            t("保存图片出现了异常 --- ex = " + stackTraceString);
            return str2;
        }
    }

    public final void x() {
        try {
            Intent intent = new Intent(Utils.a().getPackageName());
            intent.setFlags(ASTNode.DEOP);
            intent.setComponent(new ComponentName("com.google.android.permissioncontroller", "com.android.permissioncontroller.permission.ui.ManagePermissionsActivity"));
            Utils.a().startActivity(intent);
        } catch (Exception e11) {
            String stackTraceString = Log.getStackTraceString(e11);
            u("跳转应用权限设置界面失败 e = " + stackTraceString);
            y();
        }
    }

    public final void y() {
        Intent intent = new Intent();
        intent.addFlags(ASTNode.DEOP);
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", Utils.a().getPackageName(), (String) null));
        Utils.a().startActivity(intent);
    }

    public final String z(long j11) {
        if (r(j11)) {
            String string = Utils.a().getString(R$string.download_today);
            Intrinsics.g(string, "getString(...)");
            return string;
        } else if (s(j11)) {
            String string2 = Utils.a().getString(R$string.download_yesterday);
            Intrinsics.g(string2, "getString(...)");
            return string2;
        } else {
            String k11 = TimeUtilKt.k(j11);
            if (k11.length() != 5) {
                return k11;
            }
            List S0 = StringsKt.S0(k11, new String[]{"-"}, false, 0, 6, (Object) null);
            String v11 = v((String) S0.get(0));
            Object obj = S0.get(1);
            return v11 + "." + obj;
        }
    }
}
