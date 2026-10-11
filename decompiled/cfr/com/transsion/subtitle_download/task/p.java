/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.task;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.blankj.utilcode.util.Utils;
import com.transsion.subtitle_download.SubtitleDownloadManager;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase$d;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.task.b;
import com.transsion.subtitle_download.task.f;
import com.transsion.subtitle_download.task.i;
import com.transsion.subtitle_download.task.l;
import com.transsion.subtitle_download.task.m;
import com.transsion.subtitle_download.task.n;
import com.transsion.subtitle_download.task.o;
import com.transsion.subtitle_download.task.q;
import com.transsion.subtitle_download.utils.e;
import java.util.AbstractCollection;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class p {
    public static final p a;
    private static final LinkedBlockingDeque b;
    private static volatile boolean c;

    static {
        LinkedBlockingDeque linkedBlockingDeque = new LinkedBlockingDeque();
        a = linkedBlockingDeque;
        b = linkedBlockingDeque = new LinkedBlockingDeque();
    }

    private p() {
    }

    public static /* synthetic */ Unit a(p p8) {
        return p.i(p8);
    }

    public static /* synthetic */ Unit b(p p8) {
        return p.h(p8);
    }

    public static /* synthetic */ Unit c(p p8) {
        return p.j(p8);
    }

    public static /* synthetic */ void e(p p8, SubtitleDownloadTable subtitleDownloadTable, boolean bl, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl = false;
        }
        p8.d(subtitleDownloadTable, bl);
    }

    private final void f() {
        c = false;
        this.g();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void g() {
        Object object;
        int n8;
        int n9;
        block8: {
            Object object2;
            Object object3;
            block10: {
                Throwable throwable2;
                block7: {
                    block9: {
                        block3: {
                            block6: {
                                block4: {
                                    block5: {
                                        n9 = c;
                                        if (n9 != 0 || (n8 = ((AbstractCollection)(object = b)).isEmpty()) != 0) break block8;
                                        c = n8 = 1;
                                        try {
                                            int n10;
                                            object3 = Result.Companion;
                                            object = ((LinkedBlockingDeque)object).removeFirst();
                                            object = (SubtitleDownloadTable)object;
                                            if (object == null) break block3;
                                            n8 = ((SubtitleDownloadTable)object).getType();
                                            if (n8 == (n10 = 4)) break block4;
                                            n10 = 5;
                                            if (n8 == n10) break block5;
                                            object3 = new f();
                                            object2 = new o(this);
                                            ((b)object3).k((SubtitleDownloadTable)object, (Function0)object2);
                                            break block6;
                                        }
                                        catch (Throwable throwable2) {
                                            break block7;
                                        }
                                    }
                                    object3 = new i();
                                    object2 = new n(this);
                                    ((b)object3).k((SubtitleDownloadTable)object, (Function0)object2);
                                    break block6;
                                }
                                object3 = new l();
                                object2 = new m(this);
                                ((b)object3).k((SubtitleDownloadTable)object, (Function0)object2);
                            }
                            object = Unit.a;
                            break block9;
                        }
                        n9 = 0;
                        object = null;
                    }
                    object = Result.constructor-impl(object);
                    break block10;
                }
                object3 = Result.Companion;
                object = Result.constructor-impl(ResultKt.a(throwable2));
            }
            object = Result.exceptionOrNull-impl(object);
            if (object == null) {
                return;
            }
            object3 = com.transsion.subtitle_download.utils.b.a;
            object2 = a;
            String string2 = ((p)object2).k();
            object = Log.getStackTraceString((Throwable)object);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            string2 = " --> downloadNext() --> \u6267\u884c\u4e0b\u8f7d\u4efb\u52a1\u53d1\u751f\u5f02\u5e38 -- it = ";
            stringBuilder.append(string2);
            stringBuilder.append((String)object);
            object = stringBuilder.toString();
            ((com.transsion.subtitle_download.utils.b)object3).b((String)object);
            super.f();
            return;
        }
        object = b;
        n8 = ((AbstractCollection)object).isEmpty();
        if (n8 == 0) return;
        com.transsion.subtitle_download.utils.b b9 = com.transsion.subtitle_download.utils.b.a;
        String string3 = this.k();
        n9 = ((LinkedBlockingDeque)object).size();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        string3 = " --> downloadNext() --> taskList = ";
        stringBuilder.append(string3);
        stringBuilder.append(n9);
        stringBuilder.append(" -- \u5f53\u524d\u6ca1\u6709\u53ef\u6267\u884c\u4efb\u52a1\u4e86");
        object = stringBuilder.toString();
        b9.c((String)object);
    }

    private static final Unit h(p p8) {
        p8.f();
        return Unit.a;
    }

    private static final Unit i(p p8) {
        p8.f();
        return Unit.a;
    }

    private static final Unit j(p p8) {
        p8.f();
        return Unit.a;
    }

    private final String k() {
        String string2 = p.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public final void d(SubtitleDownloadTable object, boolean bl) {
        Object object2;
        CharSequence charSequence;
        boolean bl2;
        Intrinsics.h(object, "dbBean");
        Object object3 = e.a;
        String string2 = ((SubtitleDownloadTable)object).getPath();
        boolean bl3 = ((e)object3).i(string2);
        if (bl3) {
            Object object4 = com.transsion.subtitle_download.utils.b.a;
            object3 = this.k();
            string2 = ((SubtitleDownloadTable)object).getSubtitleInfo();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object3);
            stringBuilder.append(" --> addTaskAndExecute() --> \u5f00\u59cb\u4e0b\u8f7d\u5b57\u5e55 --> \u5982\u679c\u5b57\u5e55\u8d44\u6e90\u5df2\u7ecf\u4e0b\u8f7d\u5b8c\u6210\u4e86\uff0c\u90a3\u5c31\u76f4\u63a5\u8df3\u8fc7 --> next() -- getSubtitleInfo = ");
            stringBuilder.append(string2);
            object3 = stringBuilder.toString();
            ((com.transsion.subtitle_download.utils.b)object4).c((String)object3);
            ((SubtitleDownloadTable)object).setStatus(5);
            object4 = SubtitleDownloadDatabase.p;
            object3 = Utils.a();
            Intrinsics.g(object3, "getApp(...)");
            ((SubtitleDownloadDatabase$d)object4).b((Context)object3).l0().f((SubtitleDownloadTable)object);
            SubtitleDownloadManager.a.n((SubtitleDownloadTable)object);
            return;
        }
        object3 = b.iterator();
        int n8 = 0;
        string2 = null;
        while (bl2 = object3.hasNext()) {
            String string3 = ((SubtitleDownloadTable)object3.next()).getId();
            bl2 = TextUtils.equals(string3, charSequence = ((SubtitleDownloadTable)object).getId());
            if (!bl2) continue;
            n8 = 1;
        }
        if (n8 != 0) {
            return;
        }
        object3 = q.a;
        ((q)object3).d((SubtitleDownloadTable)object);
        if (bl) {
            object2 = b;
            ((LinkedBlockingDeque)object2).addFirst(object);
        } else {
            object2 = b;
            ((LinkedBlockingDeque)object2).add(object);
        }
        object2 = com.transsion.subtitle_download.utils.b.a;
        object3 = this.k();
        n8 = b.size();
        bl2 = c;
        int n9 = ((SubtitleDownloadTable)object).getFailCount();
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append((String)object3);
        ((StringBuilder)charSequence).append(" --> addTaskAndExecute() --> \u5269\u4f59\u4efb\u52a1\u6570\u91cf -- taskList.size = ");
        ((StringBuilder)charSequence).append(n8);
        ((StringBuilder)charSequence).append(" --> isDownloading = ");
        ((StringBuilder)charSequence).append(bl2);
        ((StringBuilder)charSequence).append(" --> dbBean.failCount = ");
        ((StringBuilder)charSequence).append(n9);
        object = ((StringBuilder)charSequence).toString();
        ((com.transsion.subtitle_download.utils.b)object2).a((String)object);
        this.g();
    }
}

