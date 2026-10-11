package com.transsion.subtitle_download.task;

import android.app.Application;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.integration.event.EventConstants;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.utils.b;
import com.transsion.subtitle_download.utils.e;
import hj.i;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    public static final q f67177a = new q();

    private q() {
    }

    private final String a() {
        String simpleName = q.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    private final void b(String str, SubtitleDownloadTable subtitleDownloadTable) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("resource_id", subtitleDownloadTable.getResourceId());
        String taskId = subtitleDownloadTable.getTaskId();
        String str2 = "";
        if (taskId == null) {
            taskId = str2;
        }
        linkedHashMap.put("taskId", taskId);
        String subjectId = subtitleDownloadTable.getSubjectId();
        if (!(subjectId == null || subjectId.length() == 0)) {
            String subjectId2 = subtitleDownloadTable.getSubjectId();
            if (subjectId2 == null) {
                subjectId2 = str2;
            }
            linkedHashMap.put("subject_id", subjectId2);
        }
        String ops = subtitleDownloadTable.getOps();
        if (!(ops == null || ops.length() == 0)) {
            String ops2 = subtitleDownloadTable.getOps();
            if (ops2 == null) {
                ops2 = str2;
            }
            linkedHashMap.put("ops", ops2);
        }
        if (subtitleDownloadTable.getEp() > 0) {
            linkedHashMap.put("ep", String.valueOf(subtitleDownloadTable.getEp()));
        }
        if (subtitleDownloadTable.getSe() > 0) {
            linkedHashMap.put("se", String.valueOf(subtitleDownloadTable.getSe()));
        }
        String lan = subtitleDownloadTable.getLan();
        if (lan == null) {
            lan = str2;
        }
        linkedHashMap.put("lan", lan);
        String lanName = subtitleDownloadTable.getLanName();
        if (lanName != null) {
            str2 = lanName;
        }
        linkedHashMap.put("lan_name", str2);
        linkedHashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, String.valueOf(subtitleDownloadTable.getType()));
        linkedHashMap.put(NotificationCompat.CATEGORY_STATUS, String.valueOf(subtitleDownloadTable.getStatus()));
        linkedHashMap.put(EventConstants.KEY_ACTION, str);
        i.f61672a.s("st_download_v2", "subtitle_download", linkedHashMap);
    }

    public final void c(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
        b bVar = b.f67179a;
        String a11 = a();
        String taskId = subtitleDownloadTable.getTaskId();
        bVar.c(a11 + " --> reportDownloadSuccess() --> 字幕任务下载成功 --> taskId = " + taskId + " ");
        b(NativeComponentConstants.KEY_COMPONENT_RESULT_SUCCESS, subtitleDownloadTable);
    }

    public final void d(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
        if (TextUtils.isEmpty(subtitleDownloadTable.getTaskId())) {
            String g11 = e.f67182a.g();
            subtitleDownloadTable.setTaskId(g11);
            SubtitleDownloadDatabase.d dVar = SubtitleDownloadDatabase.f67139p;
            Application a11 = Utils.a();
            Intrinsics.g(a11, "getApp(...)");
            dVar.b(a11).l0().f(subtitleDownloadTable);
            b bVar = b.f67179a;
            String a12 = a();
            bVar.c(a12 + " --> reportDownloadTrigger() --> 用户创建了字幕下载任务 --> taskId = " + g11);
            b("trigger", subtitleDownloadTable);
        }
    }
}
