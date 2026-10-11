package com.transsion.shorttv.utils;

import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.transsion.shorttv.bean.BannerData;
import com.transsion.shorttv.bean.OperateItem;
import com.transsion.shorttv.bean.Subject;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public abstract class i {
    public static final void a(OperateItem operateItem, Map map) {
        Intrinsics.h(operateItem, "<this>");
        Intrinsics.h(map, "map");
        map.put("item_type", "opt");
        String type = operateItem.getType();
        String str = "";
        if (type == null) {
            type = str;
        }
        map.put("opt_type", type);
        String title = operateItem.getTitle();
        if (title == null) {
            title = str;
        }
        map.put("opTitle", title);
        String opId = operateItem.getOpId();
        if (opId != null) {
            str = opId;
        }
        map.put("opId", str);
    }

    public static final void b(BannerData bannerData, Map map) {
        String str;
        Intrinsics.h(bannerData, "<this>");
        Intrinsics.h(map, "map");
        String subjectId = bannerData.getSubjectId();
        String str2 = "";
        if (subjectId == null) {
            subjectId = str2;
        }
        map.put("subject_id", subjectId);
        map.put("has_resource", String.valueOf(bannerData.getHasResource()));
        map.put("subject_type", String.valueOf(bannerData.getSubjectType()));
        map.put(NativeComponentConstants.KEY_COMPONENT_TYPE, String.valueOf(bannerData.getType()));
        String ops = bannerData.getOps();
        if (ops == null) {
            ops = str2;
        }
        map.put("ops", ops);
        String content = bannerData.getContent();
        if (content == null) {
            content = str2;
        }
        map.put("content", content);
        if (bannerData.getBuiltIn()) {
            str = "1";
        } else {
            str = "0";
        }
        map.put("builtin", str);
        String deepLink = bannerData.getDeepLink();
        if (deepLink != null) {
            str2 = deepLink;
        }
        map.put("deeplink", str2);
        map.put("seenStatus", String.valueOf(bannerData.getSeenStatus()));
    }

    public static final void c(Subject subject, Map map) {
        String str;
        Intrinsics.h(subject, "<this>");
        Intrinsics.h(map, "map");
        String subjectId = subject.getSubjectId();
        String str2 = "";
        if (subjectId == null) {
            subjectId = str2;
        }
        map.put("subject_id", subjectId);
        map.put("has_resource", String.valueOf(subject.getHasResource()));
        map.put("subject_type", String.valueOf(subject.getSubjectType()));
        String ops = subject.getOps();
        if (ops != null) {
            str2 = ops;
        }
        map.put("ops", str2);
        if (subject.getBuiltIn()) {
            str = "1";
        } else {
            str = "0";
        }
        map.put("builtin", str);
        map.put("tag", String.valueOf(subject.getTags()));
        map.put("seenStatus", String.valueOf(subject.getSeenStatus()));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: com.transsion.shorttv.bean.Video} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: com.transsion.shorttv.bean.Video} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.transsion.shorttv.bean.Video} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: com.transsion.shorttv.bean.Video} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.transsion.shorttv.bean.Video d(java.util.List r6, int r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.h(r6, r0)
            r0 = r6
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r1 = r0.iterator()
        L_0x000c:
            boolean r2 = r1.hasNext()
            r3 = 0
            if (r2 == 0) goto L_0x0029
            java.lang.Object r2 = r1.next()
            r4 = r2
            com.transsion.shorttv.bean.Video r4 = (com.transsion.shorttv.bean.Video) r4
            java.lang.String r4 = r4.getResolution()
            java.lang.String r5 = java.lang.String.valueOf(r7)
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r4, r5)
            if (r4 == 0) goto L_0x000c
            goto L_0x002a
        L_0x0029:
            r2 = r3
        L_0x002a:
            com.transsion.shorttv.bean.Video r2 = (com.transsion.shorttv.bean.Video) r2
            if (r2 != 0) goto L_0x0058
            java.util.Iterator r7 = r0.iterator()
        L_0x0032:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L_0x004c
            java.lang.Object r0 = r7.next()
            r1 = r0
            com.transsion.shorttv.bean.Video r1 = (com.transsion.shorttv.bean.Video) r1
            java.lang.String r1 = r1.getResolution()
            java.lang.String r2 = "480"
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r2)
            if (r1 == 0) goto L_0x0032
            r3 = r0
        L_0x004c:
            r2 = r3
            com.transsion.shorttv.bean.Video r2 = (com.transsion.shorttv.bean.Video) r2
            if (r2 != 0) goto L_0x0058
            java.lang.Object r6 = kotlin.collections.CollectionsKt.k0(r6)
            r2 = r6
            com.transsion.shorttv.bean.Video r2 = (com.transsion.shorttv.bean.Video) r2
        L_0x0058:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.utils.i.d(java.util.List, int):com.transsion.shorttv.bean.Video");
    }

    public static final String e(Integer num) {
        int i11;
        if (num != null) {
            i11 = num.intValue();
        } else {
            i11 = 0;
        }
        if (1 > i11 || i11 >= 10) {
            return String.valueOf(i11);
        }
        return "0" + i11;
    }
}
