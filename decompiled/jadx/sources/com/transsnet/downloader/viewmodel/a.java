package com.transsnet.downloader.viewmodel;

import android.text.TextUtils;
import androidx.lifecycle.t0;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.moviedetailapi.SubjectType;
import com.transsnet.downloader.bean.HistoricalPlayRecordBean;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Settings;

/* compiled from: source */
public class a extends t0 {

    /* renamed from: a  reason: collision with root package name */
    private final CopyOnWriteArrayList f72042a = new CopyOnWriteArrayList();

    public final DownloadBean b(j0 j0Var) {
        String str;
        j0 j0Var2 = j0Var;
        Intrinsics.h(j0Var2, "video");
        a0 a0Var = a0.f72043a;
        String j11 = a0Var.j(j0Var2);
        if (TextUtils.isEmpty(j11)) {
            this.f72042a.add(j0Var2);
        }
        String e11 = j0Var.e();
        String str2 = "";
        if (e11 == null) {
            str = str2;
        } else {
            str = e11;
        }
        String e12 = j0Var.e();
        String d11 = j0Var.d();
        String e13 = j0Var.e();
        if (e13 == null) {
            e13 = str2;
        }
        long f11 = a0Var.f(e13);
        String e14 = j0Var.e();
        Long a11 = j0Var.a();
        String e15 = j0Var.e();
        if (e15 != null) {
            str2 = e15;
        }
        long e16 = a0Var.e(str2);
        return new DownloadBean(str, e12, d11, j11, Long.valueOf(f11), (String) null, (String) null, e14, a11, Long.valueOf(e16), 0, 0, 0, 2, 0, 0, 1, 0, 0, 0, 0, 0, 0, j0Var.f(), j0Var.b(), 0, 0, (String) null, (String) null, (String) null, (String) null, 0, 2, 0, (String) null, (String) null, 0, (String) null, (String) null, 0, 0, 0, (String) null, 0, (String) null, (String) null, false, false, SubjectType.OUTSIDE_FILE.getValue(), (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Long) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, 108789760, -65538, Settings.DEFAULT_INITIAL_WINDOW_SIZE, (DefaultConstructorMarker) null);
    }

    public final HistoricalPlayRecordBean c(DownloadBean downloadBean) {
        long j11;
        Intrinsics.h(downloadBean, "createDownload");
        Long updateTimeStamp = downloadBean.getUpdateTimeStamp();
        Long updateTimeStamp2 = downloadBean.getUpdateTimeStamp();
        long j12 = 0;
        if (updateTimeStamp2 != null) {
            j11 = updateTimeStamp2.longValue();
        } else {
            j11 = 0;
        }
        String m11 = TimeUtilKt.m(j11);
        a0 a0Var = a0.f72043a;
        Long updateTimeStamp3 = downloadBean.getUpdateTimeStamp();
        if (updateTimeStamp3 != null) {
            j12 = updateTimeStamp3.longValue();
        }
        return new HistoricalPlayRecordBean(2, updateTimeStamp, m11, a0Var.z(j12), (AudioBean) null, downloadBean, (Boolean) null, (VideoDetailPlayBean) null, (UGCVideoDetailPlayBean) null, 448, (DefaultConstructorMarker) null);
    }

    public final CopyOnWriteArrayList d() {
        return this.f72042a;
    }
}
