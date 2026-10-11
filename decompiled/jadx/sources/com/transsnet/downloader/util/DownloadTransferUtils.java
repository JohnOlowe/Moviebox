package com.transsnet.downloader.util;

import android.content.Context;
import com.blankj.utilcode.util.a0;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.transfer.impl.entity.FileData;
import com.transsnet.downloader.widget.TransferBottomToolsView;
import ej.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;

/* compiled from: source */
public final class DownloadTransferUtils {

    /* renamed from: a  reason: collision with root package name */
    public static final DownloadTransferUtils f71875a = new DownloadTransferUtils();

    private DownloadTransferUtils() {
    }

    /* access modifiers changed from: private */
    public final String d(Map map, int i11, DownloadBean downloadBean) {
        String cover;
        String cover2 = downloadBean.getCover();
        if (cover2 == null || !StringsKt.W(cover2, "http", false, 2, (Object) null)) {
            cover = downloadBean.getCover();
            if (cover == null) {
                return "";
            }
        } else {
            f.a aVar = f.f61182a;
            String cover3 = downloadBean.getCover();
            Intrinsics.e(cover3);
            cover = (String) map.get(f.a.e(aVar, cover3, i11, false, true, 4, (Object) null));
            if (cover == null && (cover = downloadBean.getCover()) == null) {
                return "";
            }
        }
        return cover;
    }

    /* access modifiers changed from: private */
    public static final Unit f(List list, int i11, Function1 function1, Map map) {
        Intrinsics.h(map, "pathMap");
        a.C0299a.f(a.f27369a, TransferBottomToolsView.TAG, "getTransferDataList-----2", false, 4, (Object) null);
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new DownloadTransferUtils$getTransferDataList$2$1(list, map, i11, function1, (Continuation<? super DownloadTransferUtils$getTransferDataList$2$1>) null), 3, (Object) null);
        return Unit.f74408a;
    }

    private final void g(n0 n0Var, Context context, List list, Function1 function1) {
        t1 unused = k.d(n0Var, y0.c(), (CoroutineStart) null, new DownloadTransferUtils$loadPath$1(list, function1, context, (Continuation<? super DownloadTransferUtils$loadPath$1>) null), 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public final FileData h(String str, DownloadBean downloadBean) {
        String str2;
        String str3;
        long j11;
        if (!downloadBean.isInnerRes()) {
            str2 = downloadBean.getName();
            if (str2 == null) {
                str2 = "";
            }
        } else {
            String path = downloadBean.getPath();
            if (path == null || (str2 = new File(path).getName()) == null) {
                str2 = downloadBean.getFileName() + ".mp4";
            }
        }
        String cover = downloadBean.getCover();
        if (cover == null) {
            cover = "";
        }
        String path2 = downloadBean.getPath();
        if (str2.length() == 0 && path2 != null && path2.length() > 0) {
            str2 = new File(path2).getName();
            Intrinsics.g(str2, "getName(...)");
        }
        String str4 = str2;
        a.C0299a.f(a.f27369a, TransferBottomToolsView.TAG, "transLocalData2FileData: coverImagePath:" + cover + ", coverPath:" + str, false, 4, (Object) null);
        if (path2 == null) {
            str3 = "";
        } else {
            str3 = path2;
        }
        Long size = downloadBean.getSize();
        if (size != null) {
            j11 = size.longValue();
        } else {
            j11 = 0;
        }
        FileData fileData = new FileData(str3, str4, j11, str, (String) null, (String) null, 0, 0, 240, (DefaultConstructorMarker) null);
        fileData.setDownloadBean(downloadBean);
        return fileData;
    }

    public final void e(Context context, List list, Function1 function1) {
        Iterator it;
        String cover;
        Iterator it2;
        String str;
        String cover2;
        Context context2 = context;
        List list2 = list;
        Function1 function12 = function1;
        Intrinsics.h(context2, "context");
        Intrinsics.h(function12, "callback");
        Collection collection = list2;
        if (collection == null || collection.isEmpty()) {
            function12.invoke(new ArrayList());
            return;
        }
        int a11 = a0.a(120.0f);
        ArrayList arrayList = new ArrayList();
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            DownloadBean downloadBean = (DownloadBean) it3.next();
            String str2 = "http";
            boolean z10 = true;
            if (downloadBean.isSeriesCollection()) {
                for (DownloadBean downloadBean2 : downloadBean.getSeriesList()) {
                    String cover3 = downloadBean2.getCover();
                    if (cover3 == null || StringsKt.W(cover3, str2, false, 2, (Object) null) != z10 || (cover2 = downloadBean2.getCover()) == null) {
                        it2 = it3;
                        str = str2;
                    } else {
                        it2 = it3;
                        str = str2;
                        arrayList.add(f.a.e(f.f61182a, cover2, a11, false, true, 4, (Object) null));
                    }
                    str2 = str;
                    it3 = it2;
                    z10 = true;
                }
                it = it3;
            } else {
                it = it3;
                String str3 = str2;
                String cover4 = downloadBean.getCover();
                if (!(cover4 == null || !StringsKt.W(cover4, str3, false, 2, (Object) null) || (cover = downloadBean.getCover()) == null)) {
                    arrayList.add(f.a.e(f.f61182a, cover, a11, false, true, 4, (Object) null));
                }
            }
            it3 = it;
        }
        a.C0299a.f(a.f27369a, TransferBottomToolsView.TAG, "getTransferDataList-----1", false, 4, (Object) null);
        g(o0.a(y0.c()), context2, arrayList, new l(list2, a11, function12));
    }
}
