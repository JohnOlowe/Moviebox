package com.transsion.search;

import ak.k;
import ak.t;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.text.style.ImageSpan;
import androidx.fragment.app.FragmentActivity;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.PlayUrl;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.DownloadManagerApi;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public abstract class f {
    public static final ImageSpan a(Context context, int i11) {
        Intrinsics.h(context, "context");
        if (Build.VERSION.SDK_INT >= 29) {
            return new ImageSpan(context, i11, 2);
        }
        return new ImageSpan(context, i11, 1);
    }

    public static final ImageSpan b(Context context) {
        Intrinsics.h(context, "context");
        int i11 = R$drawable.ic_search_result_split;
        if (Build.VERSION.SDK_INT >= 29) {
            return new ImageSpan(context, i11, 2);
        }
        return new ImageSpan(context, i11, 1);
    }

    public static final void c(Subject subject, String str) {
        int i11;
        String playUrl;
        String playUrl2;
        Intrinsics.h(str, "playModule");
        if (subject != null) {
            if (subject.isJumpBrowser()) {
                PlayUrl playUrl3 = subject.getPlayUrl();
                if (playUrl3 != null && (playUrl2 = playUrl3.getPlayUrl()) != null) {
                    k.i(playUrl2);
                }
            } else if (subject.isJumpWebview()) {
                PlayUrl playUrl4 = subject.getPlayUrl();
                if (playUrl4 != null && (playUrl = playUrl4.getPlayUrl()) != null) {
                    k.h(playUrl, (String) null, 1, (Object) null);
                }
            } else {
                Navigator c11 = TheRouter.c("/movie/detail");
                Integer subjectType = subject.getSubjectType();
                if (subjectType != null) {
                    i11 = subjectType.intValue();
                } else {
                    i11 = SubjectType.MOVIE.getValue();
                }
                k.p(c11.F("subject_type", i11).K("id", subject.getSubjectId()).K("module_name", str).F("season", subject.getSeason()).z("autoPlay", true).K("ops", subject.getOps()));
            }
        }
    }

    public static final String d(Subject subject, String str, Context context, String str2) {
        String str3;
        String str4;
        boolean z10;
        String str5;
        ResourceDetectors resourceDetector;
        String subjectId;
        ResourceDetectors resourceDetector2;
        Subject subject2 = subject;
        Context context2 = context;
        String str6 = str2;
        Intrinsics.h(str, "pageName");
        Intrinsics.h(context2, "context");
        Intrinsics.h(str6, "playModule");
        if (subject2 != null) {
            Integer subjectType = subject.getSubjectType();
            int value = SubjectType.SHORT_TV.getValue();
            if (subjectType != null && subjectType.intValue() == value) {
                DownloadManagerApi.e0(DownloadManagerApi.f2153j.a(), (FragmentActivity) context2, str, "", subject.getOps(), "download_subject", true, subject, (String) null, (Boolean) null, 384, (Object) null);
                return "download_subject";
            }
        }
        if (t.f50110a.b()) {
            c(subject2, str6);
        } else {
            DownloadManagerApi.a aVar = DownloadManagerApi.f2153j;
            DownloadManagerApi a11 = aVar.a();
            String str7 = null;
            if (subject2 != null) {
                str3 = subject.getSubjectId();
            } else {
                str3 = null;
            }
            if (subject2 == null || (resourceDetector2 = subject.getResourceDetector()) == null) {
                str4 = null;
            } else {
                str4 = resourceDetector2.getResourceId();
            }
            if (subject2 == null || !subject.isSeries()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!DownloadManagerApi.x0(a11, str3, str4, z10, false, 8, (Object) null)) {
                DownloadManagerApi a12 = aVar.a();
                FragmentActivity fragmentActivity = (FragmentActivity) context2;
                if (subject2 != null) {
                    str7 = subject.getOps();
                }
                String str8 = str7;
                if (subject2 == null || (resourceDetector = subject.getResourceDetector()) == null || (str5 = resourceDetector.getResourceLink()) == null) {
                    str5 = "";
                }
                DownloadManagerApi.M(a12, fragmentActivity, subject, str, (String) null, str8, str5, (String) null, (String) null, (String) null, false, 960, (Object) null);
                return "download_subject";
            } else if (!(subject2 == null || (subjectId = subject.getSubjectId()) == null)) {
                DownloadManagerApi.z0(aVar.a(), subjectId, context, str, (String) null, 8, (Object) null);
            }
        }
        return "play_subject";
    }

    public static final boolean e(Resources resources) {
        Intrinsics.h(resources, "resources");
        if ((resources.getConfiguration().screenLayout & 15) >= 3) {
            return true;
        }
        return false;
    }
}
