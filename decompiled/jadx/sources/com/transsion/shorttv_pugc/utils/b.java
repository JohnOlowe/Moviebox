package com.transsion.shorttv_pugc.utils;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.transsion.shorttv_pugc.bean.Subject;
import hj.i;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b {
    public static /* synthetic */ void b(b bVar, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            str4 = "minitv_download";
        }
        bVar.a(str, str2, str3, str4);
    }

    public static /* synthetic */ void d(b bVar, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str3 = "minitv_download";
        }
        bVar.c(str, str2, str3);
    }

    public static /* synthetic */ void g(b bVar, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = "minitv_download";
        }
        bVar.f(str, str2);
    }

    public static /* synthetic */ void i(b bVar, Subject subject, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            str3 = "minitv_download";
        }
        bVar.h(subject, str, str2, str3);
    }

    public final void a(String str, String str2, String str3, String str4) {
        Intrinsics.h(str2, "optType");
        Intrinsics.h(str3, RequestParameters.POSITION);
        Intrinsics.h(str4, "pageName");
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", "watch_ad");
        if (str == null) {
            str = "";
        }
        hashMap.put("subject_id", str);
        hashMap.put("opt_type", str2);
        hashMap.put(RequestParameters.POSITION, str3);
        i.f61672a.p(str4, hashMap);
    }

    public final void c(String str, String str2, String str3) {
        Intrinsics.h(str2, "dialogName");
        Intrinsics.h(str3, "pageName");
        HashMap hashMap = new HashMap();
        if (str == null) {
            str = "";
        }
        hashMap.put("subject_id", str);
        hashMap.put("dialog_name", str2);
        i.f61672a.s(str3, "dialog_show", hashMap);
    }

    public final void e(String str, String str2, boolean z10, String str3) {
        Intrinsics.h(str2, "optType");
        Intrinsics.h(str3, "pageName");
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", "favorite");
        if (str == null) {
            str = "";
        }
        hashMap.put("subject_id", str);
        hashMap.put("opt_type", str2);
        hashMap.put("favorite", String.valueOf(!z10));
        i.f61672a.p(str3, hashMap);
    }

    public final void f(String str, String str2) {
        Intrinsics.h(str2, "pageName");
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", "share");
        if (str == null) {
            str = "";
        }
        hashMap.put("subject_id", str);
        i.f61672a.p(str2, hashMap);
    }

    public final void h(Subject subject, String str, String str2, String str3) {
        String str4;
        String ops;
        Intrinsics.h(str, "unlockType");
        Intrinsics.h(str2, "unlockEp");
        Intrinsics.h(str3, "pageName");
        HashMap hashMap = new HashMap();
        String str5 = "";
        if (subject == null || (str4 = subject.getSubjectId()) == null) {
            str4 = str5;
        }
        hashMap.put("subject_id", str4);
        hashMap.put("unlock_ep", str2);
        hashMap.put("unlock_type", str);
        if (!(subject == null || (ops = subject.getOps()) == null || ops.length() <= 0)) {
            String ops2 = subject.getOps();
            if (ops2 != null) {
                str5 = ops2;
            }
            hashMap.put("ops", str5);
        }
        i.f61672a.s(str3, "minitv_unlock", hashMap);
    }
}
