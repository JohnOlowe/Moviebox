package com.transsnet.downloader.util;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.util.Log;
import com.blankj.utilcode.util.UtilsTransActivity;
import com.cloud.tmc.offline.download.constants.OfflineConstantsKt;
import com.transsion.baselib.report.launch.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import k1.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import my.f;

/* compiled from: source */
public final class DocumentsUtils {

    /* renamed from: a  reason: collision with root package name */
    public static final DocumentsUtils f71871a = new DocumentsUtils();

    /* renamed from: b  reason: collision with root package name */
    private static final String f71872b = DocumentsUtils.class.getSimpleName();

    /* renamed from: c  reason: collision with root package name */
    private static final List f71873c = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static Function1 f71874d;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ1\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/transsnet/downloader/util/DocumentsUtils$DocumentsPermissionTransActivityImpl;", "Lcom/blankj/utilcode/util/UtilsTransActivity$TransActivityDelegate;", "<init>", "()V", "Lcom/blankj/utilcode/util/UtilsTransActivity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreated", "(Lcom/blankj/utilcode/util/UtilsTransActivity;Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(Lcom/blankj/utilcode/util/UtilsTransActivity;IILandroid/content/Intent;)V", "onDestroy", "(Lcom/blankj/utilcode/util/UtilsTransActivity;)V", "Landroid/net/Uri;", "uri", "Landroid/net/Uri;", "Companion", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class DocumentsPermissionTransActivityImpl extends UtilsTransActivity.TransActivityDelegate {
        public static final a Companion = new a((DefaultConstructorMarker) null);
        private static final String ROOT_PATH = "extra_root_path";
        /* access modifiers changed from: private */
        public static final Lazy<DocumentsPermissionTransActivityImpl> instance$delegate = LazyKt.b(new f());
        private Uri uri;

        /* compiled from: source */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* access modifiers changed from: private */
            public static final void d(String str, Intent intent) {
                intent.putExtra(DocumentsPermissionTransActivityImpl.ROOT_PATH, str);
            }

            public final DocumentsPermissionTransActivityImpl b() {
                return (DocumentsPermissionTransActivityImpl) DocumentsPermissionTransActivityImpl.instance$delegate.getValue();
            }

            public final void c(String str) {
                Intrinsics.h(str, "rootPath");
                UtilsTransActivity.T(new g(str), b());
            }

            private a() {
            }
        }

        /* access modifiers changed from: private */
        public static final DocumentsPermissionTransActivityImpl instance_delegate$lambda$2() {
            return new DocumentsPermissionTransActivityImpl();
        }

        public void onActivityResult(UtilsTransActivity utilsTransActivity, int i11, int i12, Intent intent) {
            Uri uri2;
            Intrinsics.h(utilsTransActivity, "activity");
            if (intent != null) {
                uri2 = intent.getData();
            } else {
                uri2 = null;
            }
            this.uri = uri2;
            utilsTransActivity.finish();
        }

        public void onCreated(UtilsTransActivity utilsTransActivity, Bundle bundle) {
            Object obj;
            StorageVolume a11;
            Intrinsics.h(utilsTransActivity, "activity");
            utilsTransActivity.getWindow().addFlags(262160);
            String stringExtra = utilsTransActivity.getIntent().getStringExtra(ROOT_PATH);
            if (stringExtra == null || stringExtra.length() == 0) {
                utilsTransActivity.finish();
                return;
            }
            try {
                Result.Companion companion = Result.Companion;
                if (utilsTransActivity.isFinishing()) {
                    return;
                }
                if (!utilsTransActivity.isDestroyed()) {
                    Intent intent = null;
                    if (Build.VERSION.SDK_INT >= 24 && (a11 = ((StorageManager) utilsTransActivity.getSystemService(StorageManager.class)).getStorageVolume(new File(stringExtra))) != null) {
                        intent = a11.createAccessIntent((String) null);
                    }
                    if (intent == null) {
                        intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
                    }
                    utilsTransActivity.startActivityForResult(intent, 10011);
                    obj = Result.m1constructorimpl(Unit.f74408a);
                    if (Result.m4exceptionOrNullimpl(obj) != null) {
                        utilsTransActivity.finish();
                    }
                }
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
        }

        public void onDestroy(UtilsTransActivity utilsTransActivity) {
            Intrinsics.h(utilsTransActivity, "activity");
            Function1 b11 = DocumentsUtils.f71874d;
            if (b11 != null) {
                b11.invoke(this.uri);
            }
        }
    }

    private DocumentsUtils() {
    }

    private final String f(File file, Context context) {
        String[] g11 = g();
        try {
            int length = g11.length;
            for (int i11 = 0; i11 < length; i11++) {
                String canonicalPath = file.getCanonicalPath();
                Intrinsics.g(canonicalPath, "getCanonicalPath(...)");
                if (StringsKt.W(canonicalPath, g11[i11], false, 2, (Object) null)) {
                    return g11[i11];
                }
            }
        } catch (IOException unused) {
        }
        return null;
    }

    private final String[] g() {
        List list = f71873c;
        if (list.size() > 0) {
            return (String[]) list.toArray(new String[0]);
        }
        for (f b11 : DownloadSDCardUtil.f2278a.b()) {
            f71873c.add(b11.b());
        }
        return (String[]) f71873c.toArray(new String[0]);
    }

    /* access modifiers changed from: private */
    public static final Unit l(Function1 function1, Uri uri) {
        function1.invoke(uri);
        f71874d = null;
        return Unit.f74408a;
    }

    public final boolean c(File file) {
        boolean z10;
        Intrinsics.h(file, OfflineConstantsKt.OFFLINE_DOWNLOAD_SEARCH_MODE_FILE);
        boolean z11 = true;
        boolean z12 = false;
        if (!file.exists() || !file.canWrite()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10 || file.exists()) {
            return z10;
        }
        try {
            if (!file.isDirectory()) {
                try {
                    if (!file.createNewFile() || !file.delete()) {
                        z11 = false;
                    }
                } catch (Throwable unused) {
                }
            } else if (!file.mkdirs() || !file.delete()) {
                z11 = false;
            }
            z12 = z11;
            return z12;
        } catch (IOException e11) {
            e11.printStackTrace();
            return z10;
        }
    }

    public final boolean d(Context context, String str) {
        a h11;
        Intrinsics.h(context, "context");
        Intrinsics.h(str, "rootPath");
        File file = new File(str);
        if (file.canWrite()) {
            return false;
        }
        if (j(file, context)) {
            a e11 = e(file, true, context);
            if (e11 != null && e11.a()) {
                return false;
            }
        } else {
            String string = b.f1681a.b().getString(str, "");
            if (!(string == null || string.length() == 0 || (h11 = a.h(context, Uri.parse(string))) == null || !h11.a())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0064 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0065  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final k1.a e(java.io.File r8, boolean r9, android.content.Context r10) {
        /*
            r7 = this;
            java.lang.String r0 = "file"
            kotlin.jvm.internal.Intrinsics.h(r8, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.h(r10, r0)
            java.lang.String r0 = r7.f(r8, r10)
            r1 = 0
            if (r0 != 0) goto L_0x0012
            return r1
        L_0x0012:
            r2 = 1
            r3 = 0
            java.lang.String r8 = r8.getCanonicalPath()     // Catch:{ IOException -> 0x0119, Exception -> 0x0046 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0119, Exception -> 0x0046 }
            r4.<init>()     // Catch:{ IOException -> 0x0119, Exception -> 0x0046 }
            java.lang.String r5 = "getDocumentFile, fullPath = "
            r4.append(r5)     // Catch:{ IOException -> 0x0119, Exception -> 0x0046 }
            r4.append(r8)     // Catch:{ IOException -> 0x0119, Exception -> 0x0046 }
            java.lang.String r5 = ", baseFolder = "
            r4.append(r5)     // Catch:{ IOException -> 0x0119, Exception -> 0x0046 }
            r4.append(r0)     // Catch:{ IOException -> 0x0119, Exception -> 0x0046 }
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r0, r8)     // Catch:{ IOException -> 0x0119, Exception -> 0x0046 }
            if (r4 != 0) goto L_0x0046
            kotlin.jvm.internal.Intrinsics.e(r8)     // Catch:{ IOException -> 0x0119, Exception -> 0x0046 }
            int r4 = r0.length()     // Catch:{ IOException -> 0x0119, Exception -> 0x0046 }
            int r4 = r4 + r2
            java.lang.String r8 = r8.substring(r4)     // Catch:{ IOException -> 0x0119, Exception -> 0x0046 }
            java.lang.String r4 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.g(r8, r4)     // Catch:{ IOException -> 0x0119, Exception -> 0x0046 }
            r4 = r3
            goto L_0x0048
        L_0x0046:
            r8 = r1
            r4 = r2
        L_0x0048:
            com.transsion.baselib.report.launch.b r5 = com.transsion.baselib.report.launch.b.f1681a
            com.tencent.mmkv.MMKV r5 = r5.b()
            java.lang.String r6 = ""
            java.lang.String r0 = r5.getString(r0, r6)
            if (r0 == 0) goto L_0x0061
            int r5 = r0.length()
            if (r5 <= 0) goto L_0x0061
            android.net.Uri r0 = android.net.Uri.parse(r0)
            goto L_0x0062
        L_0x0061:
            r0 = r1
        L_0x0062:
            if (r0 != 0) goto L_0x0065
            return r1
        L_0x0065:
            k1.a r10 = k1.a.h(r10, r0)
            if (r4 == 0) goto L_0x0079
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "originalDirectory, treeUri = "
            r8.append(r9)
            r8.append(r0)
            return r10
        L_0x0079:
            kotlin.jvm.internal.Intrinsics.e(r8)
            kotlin.text.Regex r0 = new kotlin.text.Regex
            java.lang.String r1 = "/"
            r0.<init>((java.lang.String) r1)
            java.util.List r8 = r0.split(r8, r3)
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto L_0x00b4
            int r0 = r8.size()
            java.util.ListIterator r0 = r8.listIterator(r0)
        L_0x0095:
            boolean r1 = r0.hasPrevious()
            if (r1 == 0) goto L_0x00b4
            java.lang.Object r1 = r0.previous()
            java.lang.String r1 = (java.lang.String) r1
            int r1 = r1.length()
            if (r1 != 0) goto L_0x00a8
            goto L_0x0095
        L_0x00a8:
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            int r0 = r0.nextIndex()
            int r0 = r0 + r2
            java.util.List r8 = kotlin.collections.CollectionsKt.K0(r8, r0)
            goto L_0x00b8
        L_0x00b4:
            java.util.List r8 = kotlin.collections.CollectionsKt.l()
        L_0x00b8:
            java.util.Collection r8 = (java.util.Collection) r8
            java.lang.String[] r0 = new java.lang.String[r3]
            java.lang.Object[] r8 = r8.toArray(r0)
            java.lang.String[] r8 = (java.lang.String[]) r8
            int r0 = r8.length
        L_0x00c3:
            if (r3 >= r0) goto L_0x0118
            r1 = r8[r3]
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "----- = "
            r4.append(r5)
            r4.append(r1)
            kotlin.jvm.internal.Intrinsics.e(r10)
            r1 = r8[r3]
            k1.a r1 = r10.f(r1)
            if (r1 != 0) goto L_0x0114
            int r1 = r8.length
            int r1 = r1 - r2
            if (r3 < r1) goto L_0x00fe
            if (r9 == 0) goto L_0x00e6
            goto L_0x00fe
        L_0x00e6:
            r1 = r8[r3]
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "createFile DES = "
            r4.append(r5)
            r4.append(r1)
            java.lang.String r1 = "video"
            r4 = r8[r3]
            k1.a r10 = r10.c(r1, r4)
            goto L_0x0115
        L_0x00fe:
            r1 = r8[r3]
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "createDirector DES = "
            r4.append(r5)
            r4.append(r1)
            r1 = r8[r3]
            k1.a r10 = r10.b(r1)
            goto L_0x0115
        L_0x0114:
            r10 = r1
        L_0x0115:
            int r3 = r3 + 1
            goto L_0x00c3
        L_0x0118:
            return r10
        L_0x0119:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.util.DocumentsUtils.e(java.io.File, boolean, android.content.Context):k1.a");
    }

    public final InputStream h(Context context, File file) {
        Intrinsics.h(context, "context");
        Intrinsics.h(file, "destFile");
        try {
            if (c(file) || !j(file, context)) {
                return new FileInputStream(file);
            }
            a e11 = e(file, false, context);
            if (e11 != null && e11.a()) {
                return context.getContentResolver().openInputStream(e11.j());
            }
            return null;
        } catch (FileNotFoundException e12) {
            e12.printStackTrace();
        }
    }

    public final OutputStream i(Context context, File file, Function1 function1) {
        Intrinsics.h(context, "context");
        Intrinsics.h(file, "destFile");
        try {
            if (c(file) || !j(file, context)) {
                return new FileOutputStream(file);
            }
            a e11 = e(file, false, context);
            if (e11 != null && e11.a()) {
                Uri j11 = e11.j();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("getOutputStream, file.uri = ");
                sb2.append(j11);
                if (function1 != null) {
                    String uri = e11.j().toString();
                    Intrinsics.g(uri, "toString(...)");
                    function1.invoke(uri);
                }
                return context.getContentResolver().openOutputStream(e11.j());
            }
            return null;
        } catch (FileNotFoundException e12) {
            e12.printStackTrace();
        }
    }

    public final boolean j(File file, Context context) {
        Intrinsics.h(file, OfflineConstantsKt.OFFLINE_DOWNLOAD_SEARCH_MODE_FILE);
        Intrinsics.h(context, "c");
        if (f(file, context) != null) {
            return true;
        }
        return false;
    }

    public final void k(String str, Function1 function1) {
        Intrinsics.h(str, "rootPath");
        Intrinsics.h(function1, "callback");
        f71874d = new e(function1);
        DocumentsPermissionTransActivityImpl.Companion.c(str);
    }

    public final boolean m(Context context, String str, Uri uri) {
        Intrinsics.h(str, "rootPath");
        Intrinsics.h(uri, "uri");
        Intrinsics.e(context);
        a h11 = a.h(context, uri);
        if (h11 == null || !h11.a()) {
            String str2 = f71872b;
            Log.e(str2, "no write permission: " + str);
            return false;
        }
        String str3 = f71872b;
        Log.e(str3, "saveTreeUri: rootPath = " + str + "， uri = " + uri);
        b.f1681a.b().putString(str, uri.toString());
        return true;
    }
}
