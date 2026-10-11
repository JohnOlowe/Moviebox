package com.transsion.postdetail.shorttv;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import hj.i;
import java.util.HashSet;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class j {

    /* renamed from: b  reason: collision with root package name */
    public static final a f58111b = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final HashSet f58112a = new HashSet();

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final void a(String str, Subject subject, int i11, long j11, String str2) {
        Intrinsics.h(str, "pageName");
        Intrinsics.h(subject, WebConstants.FIELD_ITEM);
        Intrinsics.h(str2, "optType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!this.f58112a.contains(subject.getSubjectId())) {
            this.f58112a.add(subject.getSubjectId());
            linkedHashMap.put(RequestParameters.POSITION, String.valueOf(i11));
            linkedHashMap.put("opt_type", str2);
            linkedHashMap.put("ops", String.valueOf(subject.getOps()));
            linkedHashMap.put("subject_id", String.valueOf(subject.getSubjectId()));
            linkedHashMap.put("item_type", "subject");
            linkedHashMap.put("browse_duration", String.valueOf(j11));
            i.f61672a.D(str, linkedHashMap);
        }
    }

    public final void b(String str, Subject subject, int i11, String str2) {
        String str3;
        Intrinsics.h(str, "pageName");
        Intrinsics.h(str2, "optType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(RequestParameters.POSITION, String.valueOf(i11));
        linkedHashMap.put("opt_type", str2);
        String str4 = null;
        if (subject != null) {
            str3 = subject.getSubjectId();
        } else {
            str3 = null;
        }
        linkedHashMap.put("subject_id", String.valueOf(str3));
        linkedHashMap.put("item_type", "subject");
        if (subject != null) {
            str4 = subject.getOps();
        }
        linkedHashMap.put("ops", String.valueOf(str4));
        i.f61672a.p(str, linkedHashMap);
    }
}
