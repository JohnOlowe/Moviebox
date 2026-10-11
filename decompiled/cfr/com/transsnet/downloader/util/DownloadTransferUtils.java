/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import android.content.Context;
import com.blankj.utilcode.util.a0;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.transfer.impl.entity.FileData;
import com.transsnet.downloader.util.DownloadTransferUtils$getTransferDataList$2$1;
import com.transsnet.downloader.util.DownloadTransferUtils$loadPath$1;
import com.transsnet.downloader.util.l;
import ej.f;
import ej.f$a;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;

public final class DownloadTransferUtils {
    public static final DownloadTransferUtils a;

    static {
        DownloadTransferUtils downloadTransferUtils;
        a = downloadTransferUtils = new DownloadTransferUtils();
    }

    private DownloadTransferUtils() {
    }

    public static /* synthetic */ Unit a(List list2, int n8, Function1 function1, Map map2) {
        return DownloadTransferUtils.f(list2, n8, function1, map2);
    }

    public static final /* synthetic */ String b(DownloadTransferUtils downloadTransferUtils, Map map2, int n8, DownloadBean downloadBean) {
        return downloadTransferUtils.d(map2, n8, downloadBean);
    }

    public static final /* synthetic */ FileData c(DownloadTransferUtils downloadTransferUtils, String string2, DownloadBean downloadBean) {
        return downloadTransferUtils.h(string2, downloadBean);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final String d(Map object, int n8, DownloadBean downloadBean) {
        String string2 = downloadBean.getCover();
        String string3 = "";
        if (string2 != null) {
            boolean bl;
            f$a f$a = null;
            String string4 = "http";
            boolean bl2 = StringsKt.W(string2, string4, false, 2, null);
            if (bl2 == (bl = true)) {
                f$a = f.a;
                string4 = downloadBean.getCover();
                Intrinsics.e(string4);
                int n9 = 4;
                boolean bl3 = true;
                String string5 = f$a.e(f$a, string4, n8, false, bl3, n9, null);
                object = (String)object.get(string5);
                if (object != null) return object;
                object = downloadBean.getCover();
                if (object != null) return object;
                return string3;
            }
        }
        if ((object = downloadBean.getCover()) == null) return string3;
        return object;
    }

    private static final Unit f(List list2, int n8, Function1 function1, Map map2) {
        Intrinsics.h(map2, "pathMap");
        a$a.f(lg.a.a, "Transfer_d", "getTransferDataList-----2", false, 4, null);
        n0 n02 = o0.a(y0.b());
        DownloadTransferUtils$getTransferDataList$2$1 downloadTransferUtils$getTransferDataList$2$1 = new DownloadTransferUtils$getTransferDataList$2$1(list2, map2, n8, function1, null);
        i.d(n02, null, null, downloadTransferUtils$getTransferDataList$2$1, 3, null);
        return Unit.a;
    }

    private final void g(n0 n02, Context context, List list2, Function1 function1) {
        a2 a22 = y0.c();
        DownloadTransferUtils$loadPath$1 downloadTransferUtils$loadPath$1 = new DownloadTransferUtils$loadPath$1(list2, function1, context, null);
        i.d(n02, a22, null, downloadTransferUtils$loadPath$1, 2, null);
    }

    private final FileData h(String string2, DownloadBean downloadBean) {
        String string3;
        Object object;
        Object object2;
        boolean bl = downloadBean.isInnerRes();
        boolean bl2 = true;
        Object object3 = "";
        if (bl != bl2) {
            object2 = downloadBean.getName();
            if (object2 == null) {
                object2 = object3;
            }
        } else {
            object2 = downloadBean.getPath();
            if (object2 == null || (object2 = ((File)(object = new File((String)object2))).getName()) == null) {
                object2 = downloadBean.getFileName();
                object = new StringBuilder();
                ((StringBuilder)object).append((String)object2);
                ((StringBuilder)object).append(".mp4");
                object2 = ((StringBuilder)object).toString();
            }
        }
        if ((object = downloadBean.getCover()) == null) {
            object = object3;
        }
        String string4 = downloadBean.getPath();
        int n8 = object2.length();
        if (n8 == 0 && string4 != null && (n8 = string4.length()) > 0) {
            object2 = new File(string4);
            object2 = ((File)object2).getName();
            string3 = "getName(...)";
            Intrinsics.g(object2, string3);
        }
        String string5 = object2;
        a$a a$a = lg.a.a;
        object2 = new StringBuilder();
        string3 = "transLocalData2FileData: coverImagePath:";
        ((StringBuilder)object2).append(string3);
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append(", coverPath:");
        object = string2;
        ((StringBuilder)object2).append(string2);
        String string6 = ((StringBuilder)object2).toString();
        int n9 = 4;
        String string7 = "Transfer_d";
        a$a.f(a$a, string7, string6, false, n9, null);
        Object object4 = string4 == null ? object3 : string4;
        object3 = downloadBean.getSize();
        long l8 = object3 != null ? (Long)object3 : 0L;
        string6 = string2;
        object2 = new FileData((String)object4, string5, l8, string2, null, null, 0, 0L, 240, null);
        object = downloadBean;
        ((FileData)object2).setDownloadBean(downloadBean);
        return object2;
    }

    public final void e(Context context, List list2, Function1 function1) {
        int n8;
        ArrayList arrayList = context;
        Object object = list2;
        Function1 function12 = function1;
        Intrinsics.h(context, "context");
        Intrinsics.h(function1, "callback");
        Collection collection = list2;
        collection = list2;
        if (collection != null && (n8 = collection.isEmpty()) == 0) {
            Object object2;
            boolean bl;
            float f9 = 120.0f;
            n8 = a0.a(f9);
            ArrayList<Object> arrayList2 = new ArrayList<Object>();
            Object object3 = list2;
            object3 = list2;
            Object object4 = object3.iterator();
            while (bl = object4.hasNext()) {
                Iterator iterator;
                int n9;
                boolean bl2;
                object3 = (DownloadBean)object4.next();
                int n10 = ((DownloadBean)object3).isSeriesCollection();
                int n11 = 2;
                Object object5 = "http";
                int n12 = 1;
                if (n10 == n12) {
                    object3 = ((DownloadBean)object3).getSeriesList();
                    Iterator iterator2 = object3.iterator();
                    while (bl = iterator2.hasNext()) {
                        object3 = (DownloadBean)iterator2.next();
                        object2 = ((DownloadBean)object3).getCover();
                        if (object2 != null && (n10 = StringsKt.W((String)object2, (String)object5, false, n11, null)) == n12 && (object2 = ((DownloadBean)object3).getCover()) != null) {
                            object3 = f.a;
                            int n13 = 4;
                            bl2 = true;
                            n9 = n8;
                            n12 = n13;
                            iterator = object4;
                            object4 = object5;
                            object5 = null;
                            object3 = f$a.e((f$a)object3, (String)object2, n8, false, bl2, n13, null);
                            arrayList2.add(object3);
                        } else {
                            iterator = object4;
                            object4 = object5;
                        }
                        object5 = object4;
                        object4 = iterator;
                        n12 = 1;
                    }
                    iterator = object4;
                } else {
                    iterator = object4;
                    object4 = object5;
                    object2 = ((DownloadBean)object3).getCover();
                    if (object2 != null && (n10 = StringsKt.W((String)object2, (String)object5, false, n11, null)) == (n9 = 1) && (object2 = ((DownloadBean)object3).getCover()) != null) {
                        object3 = f.a;
                        n12 = 4;
                        object5 = null;
                        bl2 = true;
                        n9 = n8;
                        object3 = f$a.e((f$a)object3, (String)object2, n8, false, bl2, n12, null);
                        arrayList2.add(object3);
                    }
                }
                object4 = iterator;
            }
            a$a.f(lg.a.a, "Transfer_d", "getTransferDataList-----1", false, 4, null);
            object3 = o0.a(y0.c());
            object2 = new l((List)object, n8, function12);
            object = this;
            this.g((n0)object3, (Context)((Object)arrayList), arrayList2, (Function1)object2);
            return;
        }
        object = this;
        arrayList = new ArrayList();
        function12.invoke(arrayList);
    }
}

