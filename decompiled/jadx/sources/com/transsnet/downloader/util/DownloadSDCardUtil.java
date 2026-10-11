package com.transsnet.downloader.util;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.miniutils.util.i;
import com.cloud.tmc.offline.download.constants.OfflineConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.transsnet.downloader.R$string;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import lj.b;
import my.f;

/* compiled from: source */
public final class DownloadSDCardUtil {

    /* renamed from: a  reason: collision with root package name */
    public static final DownloadSDCardUtil f2278a = new DownloadSDCardUtil();

    /* renamed from: b  reason: collision with root package name */
    private static final String f2279b;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f2280c;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f2281d;

    /* renamed from: e  reason: collision with root package name */
    private static final DownloadSDCardUtil$sdcardBroadcastReceiver$1 f2282e = new DownloadSDCardUtil$sdcardBroadcastReceiver$1();

    static {
        String string = Utils.a().getString(R$string.sdcard_name);
        Intrinsics.g(string, "getString(...)");
        f2279b = string;
    }

    private DownloadSDCardUtil() {
    }

    public final List a() {
        boolean z10;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            List<f> b11 = b();
            if (b11.size() < 2) {
                return arrayList;
            }
            String str2 = "";
            Iterator it = b11.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                f fVar = (f) it.next();
                if (!fVar.c()) {
                    str2 = fVar.b();
                    break;
                }
            }
            if (str2.length() == 0) {
                return arrayList;
            }
            int i11 = 0;
            if (b11.size() > 2) {
                z10 = true;
            } else {
                z10 = false;
            }
            for (f fVar2 : b11) {
                if (fVar2.c()) {
                    i11++;
                    String b12 = fVar2.b();
                    String str3 = File.separator;
                    b.a aVar = b.f62524a;
                    String str4 = b12 + str3 + aVar.f();
                    String str5 = str3 + aVar.f();
                    if (z10) {
                        str = f2279b + " " + i11 + " ";
                    } else {
                        str = f2279b;
                    }
                    arrayList.add(new my.b(str4, str5, str, 2, fVar2.a(), 3));
                }
            }
            return arrayList;
        } catch (Throwable unused) {
        }
    }

    public final List b() {
        Class<?> cls;
        int i11 = 1;
        Class<StorageManager> cls2 = StorageManager.class;
        Object systemService = Utils.a().getSystemService(PlaceTypes.STORAGE);
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.os.storage.StorageManager");
        StorageManager storageManager = (StorageManager) systemService;
        ArrayList arrayList = new ArrayList();
        Object[] objArr = null;
        if (Build.VERSION.SDK_INT >= 24) {
            List<Object> a11 = storageManager.getStorageVolumes();
            Intrinsics.g(a11, "getStorageVolumes(...)");
            try {
                for (Object a12 : a11) {
                    StorageVolume a13 = i.a(a12);
                    boolean a14 = a13.isRemovable();
                    boolean a15 = a13.isEmulated();
                    String a16 = a13.getState();
                    if (a14) {
                        f2281d = true;
                    }
                    try {
                        cls = Class.forName(a13.getClass().getName());
                        Method declaredMethod = cls.getDeclaredMethod("getPath", new Class[]{null});
                        declaredMethod.setAccessible(true);
                        Object invoke = declaredMethod.invoke(a13, (Object[]) null);
                        Intrinsics.f(invoke, "null cannot be cast to non-null type kotlin.String");
                        Intrinsics.e(a16);
                        arrayList.add(new f((String) invoke, a16, a14, a15));
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        Unit unit = Unit.f74408a;
                    }
                }
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        } else {
            try {
                Class<?> cls3 = Class.forName("android.os.storage.StorageVolume");
                Method method = cls3.getMethod("getPath", (Class[]) null);
                Method method2 = cls3.getMethod("isRemovable", (Class[]) null);
                Method method3 = cls3.getMethod("isEmulated", (Class[]) null);
                Method method4 = cls2.getMethod("getVolumeState", new Class[]{String.class});
                Object invoke2 = cls2.getMethod("getVolumeList", (Class[]) null).invoke(storageManager, (Object[]) null);
                int length = Array.getLength(invoke2);
                int i12 = 0;
                while (i12 < length) {
                    Object obj = Array.get(invoke2, i12);
                    Object invoke3 = method.invoke(obj, objArr);
                    Intrinsics.f(invoke3, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) invoke3;
                    Object invoke4 = method2.invoke(obj, objArr);
                    Intrinsics.f(invoke4, "null cannot be cast to non-null type kotlin.Boolean");
                    boolean booleanValue = ((Boolean) invoke4).booleanValue();
                    Object invoke5 = method3.invoke(obj, objArr);
                    Intrinsics.f(invoke5, "null cannot be cast to non-null type kotlin.Boolean");
                    boolean booleanValue2 = ((Boolean) invoke5).booleanValue();
                    Object[] objArr2 = new Object[i11];
                    objArr2[0] = str;
                    Object invoke6 = method4.invoke(storageManager, objArr2);
                    Intrinsics.f(invoke6, "null cannot be cast to non-null type kotlin.String");
                    arrayList.add(new f(str, (String) invoke6, booleanValue, booleanValue2));
                    i12++;
                    i11 = 1;
                    objArr = null;
                }
            } catch (Throwable th4) {
                th4.printStackTrace();
            }
        }
        return arrayList;
    }

    public final void c() {
        if (!f2280c) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
            intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTED");
            intentFilter.addAction("android.intent.action.MEDIA_REMOVED");
            intentFilter.addAction("android.intent.action.MEDIA_BAD_REMOVAL");
            intentFilter.addDataScheme(OfflineConstantsKt.OFFLINE_DOWNLOAD_SEARCH_MODE_FILE);
            if (Build.VERSION.SDK_INT >= 33) {
                Intent unused = Utils.a().registerReceiver(f2282e, intentFilter, 2);
            } else {
                Utils.a().registerReceiver(f2282e, intentFilter);
            }
            f2280c = true;
        }
    }

    public final void d(boolean z10) {
        f2281d = z10;
    }

    public final void e() {
        try {
            if (f2280c) {
                f2280c = false;
                Utils.a().unregisterReceiver(f2282e);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
