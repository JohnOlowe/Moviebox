package com.transsion.subtitle_download.task;

import android.app.Application;
import android.text.TextUtils;
import android.util.Log;
import com.blankj.utilcode.util.Utils;
import com.transsion.subtitle_download.SubtitleDownloadManager;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.utils.b;
import com.transsion.subtitle_download.utils.e;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class p {

    /* renamed from: a  reason: collision with root package name */
    public static final p f67174a = new p();

    /* renamed from: b  reason: collision with root package name */
    private static final LinkedBlockingDeque f67175b = new LinkedBlockingDeque();

    /* renamed from: c  reason: collision with root package name */
    private static volatile boolean f67176c;

    private p() {
    }

    public static /* synthetic */ void e(p pVar, SubtitleDownloadTable subtitleDownloadTable, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        pVar.d(subtitleDownloadTable, z10);
    }

    private final void f() {
        f67176c = false;
        g();
    }

    private final void g() {
        Object obj;
        Unit unit;
        if (!f67176c) {
            LinkedBlockingDeque linkedBlockingDeque = f67175b;
            if (!linkedBlockingDeque.isEmpty()) {
                f67176c = true;
                try {
                    Result.Companion companion = Result.Companion;
                    SubtitleDownloadTable subtitleDownloadTable = (SubtitleDownloadTable) linkedBlockingDeque.removeFirst();
                    if (subtitleDownloadTable != null) {
                        int type = subtitleDownloadTable.getType();
                        if (type == 4) {
                            new l().k(subtitleDownloadTable, new m(this));
                        } else if (type != 5) {
                            new f().k(subtitleDownloadTable, new o(this));
                        } else {
                            new i().k(subtitleDownloadTable, new n(this));
                        }
                        unit = Unit.f74408a;
                    } else {
                        unit = null;
                    }
                    obj = Result.m1constructorimpl(unit);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m1constructorimpl(ResultKt.a(th2));
                }
                Throwable r02 = Result.m4exceptionOrNullimpl(obj);
                if (r02 != null) {
                    b bVar = b.f67179a;
                    p pVar = f67174a;
                    String k11 = pVar.k();
                    String stackTraceString = Log.getStackTraceString(r02);
                    bVar.b(k11 + " --> downloadNext() --> 执行下载任务发生异常 -- it = " + stackTraceString);
                    pVar.f();
                    return;
                }
                return;
            }
        }
        LinkedBlockingDeque linkedBlockingDeque2 = f67175b;
        if (linkedBlockingDeque2.isEmpty()) {
            b bVar2 = b.f67179a;
            String k12 = k();
            int size = linkedBlockingDeque2.size();
            bVar2.c(k12 + " --> downloadNext() --> taskList = " + size + " -- 当前没有可执行任务了");
        }
    }

    /* access modifiers changed from: private */
    public static final Unit h(p pVar) {
        pVar.f();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit i(p pVar) {
        pVar.f();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit j(p pVar) {
        pVar.f();
        return Unit.f74408a;
    }

    private final String k() {
        String simpleName = p.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final void d(SubtitleDownloadTable subtitleDownloadTable, boolean z10) {
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        if (e.f67182a.i(subtitleDownloadTable.getPath())) {
            b bVar = b.f67179a;
            String k11 = k();
            String subtitleInfo = subtitleDownloadTable.getSubtitleInfo();
            bVar.c(k11 + " --> addTaskAndExecute() --> 开始下载字幕 --> 如果字幕资源已经下载完成了，那就直接跳过 --> next() -- getSubtitleInfo = " + subtitleInfo);
            subtitleDownloadTable.setStatus(5);
            SubtitleDownloadDatabase.d dVar = SubtitleDownloadDatabase.f67139p;
            Application a11 = Utils.a();
            Intrinsics.g(a11, "getApp(...)");
            dVar.b(a11).l0().f(subtitleDownloadTable);
            SubtitleDownloadManager.f2118a.n(subtitleDownloadTable);
            return;
        }
        boolean z11 = false;
        for (SubtitleDownloadTable id2 : f67175b) {
            if (TextUtils.equals(id2.getId(), subtitleDownloadTable.getId())) {
                z11 = true;
            }
        }
        if (!z11) {
            q.f67177a.d(subtitleDownloadTable);
            if (z10) {
                f67175b.addFirst(subtitleDownloadTable);
            } else {
                f67175b.add(subtitleDownloadTable);
            }
            b bVar2 = b.f67179a;
            String k12 = k();
            int size = f67175b.size();
            boolean z12 = f67176c;
            int failCount = subtitleDownloadTable.getFailCount();
            bVar2.a(k12 + " --> addTaskAndExecute() --> 剩余任务数量 -- taskList.size = " + size + " --> isDownloading = " + z12 + " --> dbBean.failCount = " + failCount);
            g();
        }
    }
}
