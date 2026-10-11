package com.transsion.subtitle;

import android.text.TextUtils;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.integration.constants.IntegrationConstants;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.subtitle_download.a;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

/* compiled from: source */
public final class VideoSubtitleControl$downloadListener$1 implements a {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ VideoSubtitleControl f66885a;

    VideoSubtitleControl$downloadListener$1(VideoSubtitleControl videoSubtitleControl) {
        this.f66885a = videoSubtitleControl;
    }

    /* access modifiers changed from: private */
    public final void e(eu.a aVar) {
        String str;
        SimpleSubtitleView simpleSubtitleView;
        Iterator it = this.f66885a.f66867l.iterator();
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        while (true) {
            str = "1st";
            if (!it.hasNext()) {
                break;
            }
            eu.a aVar2 = (eu.a) it.next();
            if (TextUtils.equals(aVar2.a(), str)) {
                z11 = true;
            }
            if (TextUtils.equals(aVar2.a(), "2nd")) {
                z12 = true;
            }
        }
        if (!z11) {
            a.f66886a.a(this.f66885a.getClass().getSimpleName() + " --> subtitleSelectFromSearch() --> 一个都没有 --> 直接添加到第一个");
            this.f66885a.F.clear();
            simpleSubtitleView = (SimpleSubtitleView) this.f66885a.f66875t.get(IntegrationConstants.TAB_BAR_POSITION_TOP);
            z10 = true;
        } else {
            if (!z12) {
                a.f66886a.a(this.f66885a.getClass().getSimpleName() + " --> subtitleSelectFromSearch() --> 没有第二个 --> 直接添加到第二个");
                simpleSubtitleView = (SimpleSubtitleView) this.f66885a.f66875t.get(IntegrationConstants.TAB_BAR_POSITION_DEFAULT);
            } else {
                str = "";
                if (z12) {
                    VideoSubtitleControl videoSubtitleControl = this.f66885a;
                    for (eu.a aVar3 : this.f66885a.f66867l) {
                        if (aVar3.f() && TextUtils.equals(aVar3.a(), "2nd")) {
                            aVar3.l(false);
                            aVar3.g(str);
                            videoSubtitleControl.F.remove(aVar3);
                        }
                    }
                    a.f66886a.a(this.f66885a.getClass().getSimpleName() + " --> subtitleSelectFromSearch() --> 有第二个 --> 替换");
                    simpleSubtitleView = (SimpleSubtitleView) this.f66885a.f66875t.get(IntegrationConstants.TAB_BAR_POSITION_DEFAULT);
                } else {
                    simpleSubtitleView = null;
                }
            }
            str = "2nd";
        }
        aVar.l(true);
        aVar.g(str);
        this.f66885a.F.add(aVar);
        VideoSubtitleControl videoSubtitleControl2 = this.f66885a;
        for (eu.a aVar4 : this.f66885a.f66867l) {
            if (TextUtils.equals(aVar4.b().getId(), aVar.b().getId())) {
                aVar4.l(true);
                aVar4.b().setStatus(aVar.b().getStatus());
                aVar4.g(aVar.a());
                a.f66886a.a(videoSubtitleControl2.getClass().getSimpleName() + " --> handleSetImmediately() --> 双语字幕模式 --> 列表字幕下载处理 -- 下载状态处理");
            }
        }
        this.f66885a.f0(aVar, simpleSubtitleView, z10);
    }

    /* access modifiers changed from: private */
    public static final void f(SubtitleDownloadTable subtitleDownloadTable, VideoSubtitleControl videoSubtitleControl) {
        String str;
        Function1 n11;
        if (subtitleDownloadTable.isSetImmediately()) {
            DownloadBean j11 = videoSubtitleControl.f66871p;
            if (j11 != null) {
                str = j11.getResourceId();
            } else {
                str = null;
            }
            if (TextUtils.equals(str, subtitleDownloadTable.getResourceId()) && (n11 = videoSubtitleControl.f66865j) != null) {
                n11.invoke(Utils.a().getString(R$string.subtitle_download_failed));
            }
        }
    }

    /* access modifiers changed from: private */
    public final void g() {
        String str = "";
        String str2 = str;
        for (eu.a aVar : this.f66885a.F) {
            if (TextUtils.equals(aVar.a(), "1st")) {
                str = aVar.b().getLan();
                if (str == null) {
                    str = "";
                }
            } else if (TextUtils.equals(aVar.a(), "2nd") && (str2 = aVar.b().getLan()) == null) {
                str2 = "";
            }
        }
        this.f66885a.f66866k.invoke(str, str2);
    }

    /* access modifiers changed from: private */
    public final void h(eu.a aVar) {
        VideoSubtitleControl videoSubtitleControl = this.f66885a;
        for (eu.a aVar2 : this.f66885a.f66867l) {
            aVar2.l(false);
            if (TextUtils.equals(aVar2.b().getId(), aVar.b().getId())) {
                aVar2.l(true);
                aVar2.b().setStatus(5);
                a aVar3 = a.f66886a;
                String simpleName = videoSubtitleControl.getClass().getSimpleName();
                aVar3.a(simpleName + " --> handleSetImmediately() --> 单字幕模式 --> 如果是单语字幕仅需要将之前设置的全部置空 当前设置选中");
            }
        }
        this.f66885a.F.clear();
        this.f66885a.F.add(aVar);
        VideoSubtitleControl videoSubtitleControl2 = this.f66885a;
        videoSubtitleControl2.f0(aVar, (SimpleSubtitleView) videoSubtitleControl2.f66875t.get(IntegrationConstants.TAB_BAR_POSITION_TOP), true);
    }

    public void onComplete(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
        t1 unused = k.d(this.f66885a.f66874s, (CoroutineContext) null, (CoroutineStart) null, new VideoSubtitleControl$downloadListener$1$onComplete$1(subtitleDownloadTable, this.f66885a, this, (Continuation<? super VideoSubtitleControl$downloadListener$1$onComplete$1>) null), 3, (Object) null);
    }

    public void onDownloading(int i11, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
    }

    public void onFail(Exception exc, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(exc, "e");
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        this.f66885a.f66856a.runOnUiThread(new f(subtitleDownloadTable, this.f66885a));
    }

    public void onSaveDownload(SubtitleDownloadTable subtitleDownloadTable) {
        String str;
        Intrinsics.h(subtitleDownloadTable, "bean");
        String resourceId = subtitleDownloadTable.getResourceId();
        DownloadBean j11 = this.f66885a.f66871p;
        if (j11 != null) {
            str = j11.getSubtitleResId();
        } else {
            str = null;
        }
        if (!Intrinsics.c(resourceId, str)) {
            a.f66886a.a(this.f66885a.getClass().getSimpleName() + " --> -------- onSaveDownload，不是当前视频，不做处理");
            return;
        }
        t1 unused = k.d(this.f66885a.f66874s, (CoroutineContext) null, (CoroutineStart) null, new VideoSubtitleControl$downloadListener$1$onSaveDownload$1(this.f66885a, subtitleDownloadTable, (Continuation<? super VideoSubtitleControl$downloadListener$1$onSaveDownload$1>) null), 3, (Object) null);
    }

    public void onUnGzZip(SubtitleDownloadTable subtitleDownloadTable) {
        a.C0758a.b(this, subtitleDownloadTable);
    }
}
