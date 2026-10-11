/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.task;

import android.content.Context;
import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase$d;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.utils.b;
import com.transsion.subtitle_download.utils.e;
import hj.i;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

public final class q {
    public static final q a;

    static {
        q q8;
        a = q8 = new q();
    }

    private q() {
    }

    private final String a() {
        String string2 = q.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final void b(String string2, SubtitleDownloadTable object) {
        int n8;
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
        String string3 = ((SubtitleDownloadTable)object).getResourceId();
        linkedHashMap.put("resource_id", string3);
        string3 = ((SubtitleDownloadTable)object).getTaskId();
        String string4 = "";
        if (string3 == null) {
            string3 = string4;
        }
        String string5 = "taskId";
        linkedHashMap.put(string5, string3);
        string3 = ((SubtitleDownloadTable)object).getSubjectId();
        if (string3 != null && (n8 = string3.length()) != 0) {
            string3 = ((SubtitleDownloadTable)object).getSubjectId();
            if (string3 == null) {
                string3 = string4;
            }
            string5 = "subject_id";
            linkedHashMap.put(string5, string3);
        }
        if ((string3 = ((SubtitleDownloadTable)object).getOps()) != null && (n8 = string3.length()) != 0) {
            string3 = ((SubtitleDownloadTable)object).getOps();
            if (string3 == null) {
                string3 = string4;
            }
            string5 = "ops";
            linkedHashMap.put(string5, string3);
        }
        if ((n8 = ((SubtitleDownloadTable)object).getEp()) > 0) {
            n8 = ((SubtitleDownloadTable)object).getEp();
            string3 = String.valueOf(n8);
            string5 = "ep";
            linkedHashMap.put(string5, string3);
        }
        if ((n8 = ((SubtitleDownloadTable)object).getSe()) > 0) {
            n8 = ((SubtitleDownloadTable)object).getSe();
            string3 = String.valueOf(n8);
            string5 = "se";
            linkedHashMap.put(string5, string3);
        }
        if ((string3 = ((SubtitleDownloadTable)object).getLan()) == null) {
            string3 = string4;
        }
        string5 = "lan";
        linkedHashMap.put(string5, string3);
        string3 = ((SubtitleDownloadTable)object).getLanName();
        if (string3 != null) {
            string4 = string3;
        }
        linkedHashMap.put("lan_name", string4);
        string3 = String.valueOf(((SubtitleDownloadTable)object).getType());
        linkedHashMap.put("type", string3);
        object = String.valueOf(((SubtitleDownloadTable)object).getStatus());
        linkedHashMap.put("status", object);
        linkedHashMap.put("action", string2);
        i.a.s("st_download_v2", "subtitle_download", linkedHashMap);
    }

    public final void c(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
        b b9 = b.a;
        String string2 = this.a();
        String string3 = subtitleDownloadTable.getTaskId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> reportDownloadSuccess() --> \u5b57\u5e55\u4efb\u52a1\u4e0b\u8f7d\u6210\u529f --> taskId = ");
        stringBuilder.append(string3);
        stringBuilder.append(" ");
        string2 = stringBuilder.toString();
        b9.c(string2);
        this.b("success", subtitleDownloadTable);
    }

    public final void d(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
        String string2 = subtitleDownloadTable.getTaskId();
        boolean bl = TextUtils.isEmpty(string2);
        if (bl) {
            string2 = e.a.g();
            subtitleDownloadTable.setTaskId(string2);
            Object object = SubtitleDownloadDatabase.p;
            Object object2 = Utils.a();
            Intrinsics.g(object2, "getApp(...)");
            ((SubtitleDownloadDatabase$d)object).b((Context)object2).l0().f(subtitleDownloadTable);
            object = b.a;
            object2 = this.a();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            object2 = " --> reportDownloadTrigger() --> \u7528\u6237\u521b\u5efa\u4e86\u5b57\u5e55\u4e0b\u8f7d\u4efb\u52a1 --> taskId = ";
            stringBuilder.append((String)object2);
            stringBuilder.append(string2);
            string2 = stringBuilder.toString();
            ((b)object).c(string2);
            string2 = "trigger";
            this.b(string2, subtitleDownloadTable);
        }
    }
}

