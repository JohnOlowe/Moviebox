/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.utils;

import com.transsion.shorttv.bean.BannerData;
import com.transsion.shorttv.bean.OperateItem;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.bean.Video;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public abstract class i {
    public static final void a(OperateItem object, Map map2) {
        Intrinsics.h(object, "<this>");
        Intrinsics.h(map2, "map");
        map2.put("item_type", "opt");
        String string2 = ((OperateItem)object).getType();
        Object object2 = "";
        if (string2 == null) {
            string2 = object2;
        }
        String string3 = "opt_type";
        map2.put(string3, string2);
        string2 = ((OperateItem)object).getTitle();
        if (string2 == null) {
            string2 = object2;
        }
        string3 = "opTitle";
        map2.put(string3, string2);
        object = ((OperateItem)object).getOpId();
        if (object != null) {
            object2 = object;
        }
        map2.put("opId", object2);
    }

    public static final void b(BannerData object, Map map2) {
        Intrinsics.h(object, "<this>");
        Intrinsics.h(map2, "map");
        String string2 = ((BannerData)object).getSubjectId();
        String string3 = "";
        if (string2 == null) {
            string2 = string3;
        }
        map2.put("subject_id", string2);
        string2 = String.valueOf(((BannerData)object).getHasResource());
        map2.put("has_resource", string2);
        string2 = String.valueOf(((BannerData)object).getSubjectType());
        map2.put("subject_type", string2);
        int n8 = ((BannerData)object).getType();
        string2 = String.valueOf(n8);
        String string4 = "type";
        map2.put(string4, string2);
        string2 = ((BannerData)object).getOps();
        if (string2 == null) {
            string2 = string3;
        }
        string4 = "ops";
        map2.put(string4, string2);
        string2 = ((BannerData)object).getContent();
        if (string2 == null) {
            string2 = string3;
        }
        string4 = "content";
        map2.put(string4, string2);
        n8 = ((BannerData)object).getBuiltIn() ? 1 : 0;
        string2 = n8 != 0 ? "1" : "0";
        string4 = "builtin";
        map2.put(string4, string2);
        string2 = ((BannerData)object).getDeepLink();
        if (string2 != null) {
            string3 = string2;
        }
        map2.put("deeplink", string3);
        object = String.valueOf(((BannerData)object).getSeenStatus());
        map2.put("seenStatus", object);
    }

    public static final void c(Subject object, Map map2) {
        Intrinsics.h(object, "<this>");
        Intrinsics.h(map2, "map");
        String string2 = ((Subject)object).getSubjectId();
        String string3 = "";
        if (string2 == null) {
            string2 = string3;
        }
        map2.put("subject_id", string2);
        string2 = String.valueOf(((Subject)object).getHasResource());
        map2.put("has_resource", string2);
        string2 = String.valueOf(((Subject)object).getSubjectType());
        String string4 = "subject_type";
        map2.put(string4, string2);
        string2 = ((Subject)object).getOps();
        if (string2 != null) {
            string3 = string2;
        }
        string2 = "ops";
        map2.put(string2, string3);
        boolean bl = ((Subject)object).getBuiltIn();
        string2 = bl ? "1" : "0";
        map2.put("builtin", string2);
        string2 = String.valueOf(((Subject)object).getTags());
        map2.put("tag", string2);
        object = String.valueOf(((Subject)object).getSeenStatus());
        map2.put("seenStatus", object);
    }

    public static final Video d(List object, int n8) {
        Iterable iterable;
        Object object2;
        Object object3;
        Iterable iterable2;
        block5: {
            boolean bl;
            block4: {
                String string2;
                Object object4;
                boolean bl2;
                Intrinsics.h(object, "<this>");
                iterable2 = object;
                iterable2 = (Iterable)object;
                object3 = iterable2.iterator();
                do {
                    bl = object3.hasNext();
                    iterable = null;
                    if (!bl) break block4;
                    object4 = object2 = object3.next();
                } while (!(bl2 = Intrinsics.c(object4 = ((Video)object2).getResolution(), string2 = String.valueOf(n8))));
                break block5;
            }
            bl = false;
            object2 = null;
        }
        object2 = (Video)object2;
        if (object2 == null) {
            boolean bl;
            Iterator iterator = iterable2.iterator();
            while (bl = iterator.hasNext()) {
                iterable2 = iterator.next();
                object3 = iterable2;
                object3 = ((Video)((Object)iterable2)).getResolution();
                boolean bl3 = Intrinsics.c(object3, object2 = "480");
                if (!bl3) continue;
                iterable = iterable2;
                break;
            }
            object2 = iterable;
            object2 = (Video)((Object)iterable);
            if (object2 == null) {
                object = CollectionsKt.k0((List)object);
                object2 = object;
                object2 = (Video)object;
            }
        }
        return object2;
    }

    public static final String e(Integer object) {
        int n8;
        if (object != null) {
            n8 = (Integer)object;
        } else {
            n8 = 0;
            object = null;
        }
        int n9 = 1;
        if (n9 <= n8 && n8 < (n9 = 10)) {
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "0";
            stringBuilder.append(string2);
            stringBuilder.append(n8);
            object = stringBuilder.toString();
        } else {
            object = String.valueOf(n8);
        }
        return object;
    }
}

