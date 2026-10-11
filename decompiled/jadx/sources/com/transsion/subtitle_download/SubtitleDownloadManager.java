package com.transsion.subtitle_download;

import android.text.TextUtils;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.subtitle_download.bean.SubtitleAppType;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.task.GetInStationSubtitleListTask;
import com.transsion.subtitle_download.task.q;
import com.transsion.subtitle_download.utils.ObserveNetworkState;
import com.transsion.subtitle_download.utils.b;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class SubtitleDownloadManager {

    /* renamed from: a  reason: collision with root package name */
    public static final SubtitleDownloadManager f2118a = new SubtitleDownloadManager();

    /* renamed from: b  reason: collision with root package name */
    private static SubtitleAppType f2119b = SubtitleAppType.MB;

    /* renamed from: c  reason: collision with root package name */
    private static final CopyOnWriteArrayList f2120c = new CopyOnWriteArrayList();

    /* renamed from: d  reason: collision with root package name */
    private static Function0 f2121d;

    private SubtitleDownloadManager() {
    }

    /* access modifiers changed from: private */
    public final String i() {
        String simpleName = SubtitleDownloadManager.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final void b(a aVar) {
        Intrinsics.h(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        f2120c.add(aVar);
    }

    public final Object c(String str, Continuation continuation) {
        Object g11 = i.g(y0.b(), new SubtitleDownloadManager$deleteSubtitle$2(str, (Continuation<? super SubtitleDownloadManager$deleteSubtitle$2>) null), continuation);
        if (g11 == IntrinsicsKt.f()) {
            return g11;
        }
        return Unit.f74408a;
    }

    public final void d(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        GetInStationSubtitleListTask.f67149a.h(subtitleDownloadTable);
    }

    public final void e(String str, String str2, String str3, String str4, String str5, int i11, int i12, int i13, int i14, String str6, Function1 function1) {
        GetInStationSubtitleListTask.f67149a.i(str, str2, str4, i12, i13, i14, str3, str5, str6, i11, function1);
    }

    public final void f(String str, String str2, String str3, String str4, String str5, String str6, String str7, Function1 function1) {
        Intrinsics.h(str3, "videoResourceId");
        String str8 = str7;
        Intrinsics.h(str8, "idType");
        GetInStationSubtitleListTask.f67149a.j(str, str2, str3, str4, str5, str6, str8, function1);
    }

    public final String g() {
        Function0 function0 = f2121d;
        if (function0 != null) {
            return (String) function0.invoke();
        }
        return null;
    }

    public final SubtitleAppType h() {
        return f2119b;
    }

    public final Object j(String str, Continuation continuation) {
        return i.g(y0.b(), new SubtitleDownloadManager$getSubtitleList$2(str, (Continuation<? super SubtitleDownloadManager$getSubtitleList$2>) null), continuation);
    }

    public final void k(SubtitleAppType subtitleAppType) {
        Intrinsics.h(subtitleAppType, TmcConstants.EXTRA_APPTYPE);
        f2119b = subtitleAppType;
        b bVar = b.f67179a;
        String i11 = i();
        bVar.b(i11 + " --> init() --> 字幕下载工具初始化");
        ObserveNetworkState.f2122a.d();
    }

    public final void l(Function0 function0) {
        f2121d = function0;
    }

    public final Object m(SubtitleDownloadTable subtitleDownloadTable, Continuation continuation) {
        if (TextUtils.isEmpty(subtitleDownloadTable.getPath()) || TextUtils.isEmpty(subtitleDownloadTable.getResourceId()) || TextUtils.isEmpty(subtitleDownloadTable.getId())) {
            b bVar = b.f67179a;
            String i11 = i();
            String path = subtitleDownloadTable.getPath();
            String resourceId = subtitleDownloadTable.getResourceId();
            String id2 = subtitleDownloadTable.getId();
            bVar.b(i11 + " --> migration() --> 缺少必要字段 --> path = " + path + " -- resourceId = " + resourceId + " -- id = " + id2);
            return Unit.f74408a;
        }
        Object g11 = i.g(y0.b(), new SubtitleDownloadManager$migration$2(subtitleDownloadTable, (Continuation<? super SubtitleDownloadManager$migration$2>) null), continuation);
        if (g11 == IntrinsicsKt.f()) {
            return g11;
        }
        return Unit.f74408a;
    }

    public final void n(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
        q.f67177a.c(subtitleDownloadTable);
        for (a onComplete : f2120c) {
            onComplete.onComplete(subtitleDownloadTable);
        }
    }

    public final void o(Exception exc, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(exc, "e");
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        for (a onFail : f2120c) {
            onFail.onFail(exc, subtitleDownloadTable);
        }
    }

    public final void p(int i11, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
        for (a onDownloading : f2120c) {
            onDownloading.onDownloading(i11, subtitleDownloadTable);
        }
    }

    public final void q(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "bean");
        for (a onSaveDownload : f2120c) {
            onSaveDownload.onSaveDownload(subtitleDownloadTable);
        }
    }

    public final void r(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
        for (a onUnGzZip : f2120c) {
            onUnGzZip.onUnGzZip(subtitleDownloadTable);
        }
    }

    public final void s(a aVar) {
        Intrinsics.h(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        f2120c.remove(aVar);
    }
}
