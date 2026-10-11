/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.utils;

import android.content.Context;
import android.os.Build;
import android.text.style.ImageSpan;
import com.blankj.utilcode.util.Utils;
import com.google.gson.Gson;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$mipmap;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoHasTag;
import com.transsion.shorttv_pugc.bean.BannerData;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.bean.Subject;
import com.transsion.shorttv_pugc.bean.Video;
import com.transsion.shorttv_pugc.utils.ShortTvExtKt$fillPlaceholdersAndInsertSorted$$inlined$sortedBy$1;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kt.b;
import kt.b$a;

public abstract class ShortTvExtKt {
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

    public static final int d(int n8) {
        return n8 + -1;
    }

    public static final List e(List object, List object2) {
        Object object3;
        int n8;
        Intrinsics.h(object, "<this>");
        Intrinsics.h(object2, "other");
        Object object4 = object;
        object4 = (Iterable)object;
        Collection<String> collection = new Collection<String>();
        ArrayList<Collection<String>> arrayList = object4.iterator();
        while ((n8 = arrayList.hasNext()) != 0) {
            object3 = ((ShorttvModel$UGCVideo)arrayList.next()).getUgcVideoId();
            if (object3 == null) continue;
            collection.add((String)object3);
        }
        collection = CollectionsKt.V0(collection);
        n8 = CollectionsKt.v(object4, 10);
        arrayList = new ArrayList<Collection<String>>(n8);
        object4 = object4.iterator();
        while ((n8 = (int)(object4.hasNext() ? 1 : 0)) != 0) {
            n8 = ((ShorttvModel$UGCVideo)object4.next()).getEp();
            object3 = n8;
            arrayList.add((Collection<String>)object3);
        }
        object4 = CollectionsKt.V0(arrayList);
        arrayList = new ArrayList<Collection<String>>();
        object2 = ((Iterable)object2).iterator();
        while ((n8 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
            int n9;
            int n10;
            Object object5;
            int n11;
            int n12;
            Object object6;
            block11: {
                ShorttvModel$UGCVideo shorttvModel$UGCVideo;
                int n13;
                object3 = (ShorttvModel$UGCVideo)object2.next();
                object6 = ((ShorttvModel$UGCVideo)object3).getUgcVideoId();
                n12 = ((ShorttvModel$UGCVideo)object3).getEp();
                if (object6 != null && (n11 = collection.contains(object6)) != 0) continue;
                object5 = n12;
                n11 = object4.contains(object5);
                n10 = 0;
                n9 = -1;
                if (n11 != 0) {
                    String string2;
                    block10: {
                        object5 = object.iterator();
                        while ((n13 = object5.hasNext()) != 0) {
                            shorttvModel$UGCVideo = (ShorttvModel$UGCVideo)object5.next();
                            n13 = shorttvModel$UGCVideo.getEp();
                            if (n13 != n12) {
                                ++n10;
                                continue;
                            }
                            break block10;
                        }
                        n10 = n9;
                    }
                    if (n10 == n9 || (string2 = ((ShorttvModel$UGCVideo)object.get(n10)).getUgcVideoId()) != null) continue;
                    object.set(n10, object3);
                    arrayList.add((Collection<String>)object3);
                    if (object6 == null) continue;
                    object3 = collection;
                    object3 = collection;
                    object3.add(object6);
                    continue;
                }
                object5 = object.iterator();
                while ((n13 = object5.hasNext()) != 0) {
                    shorttvModel$UGCVideo = (ShorttvModel$UGCVideo)object5.next();
                    n13 = shorttvModel$UGCVideo.getEp();
                    if (n13 <= n12) {
                        ++n10;
                        continue;
                    }
                    break block11;
                }
                n10 = n9;
            }
            object5 = n10;
            n10 = ((Number)object5).intValue();
            if (n10 == n9) {
                n11 = 0;
                object5 = null;
            }
            n11 = object5 != null ? ((Integer)object5).intValue() : object.size();
            object.add(n11, object3);
            arrayList.add((Collection<String>)object3);
            if (object6 != null) {
                object3 = collection;
                object3 = collection;
                object3.add(object6);
            }
            object3 = n12;
            object6 = object4;
            object6 = (Collection)object4;
            object6.add(object3);
        }
        object = new ShortTvExtKt$fillPlaceholdersAndInsertSorted$$inlined$sortedBy$1();
        return CollectionsKt.I0(arrayList, (Comparator)object);
    }

    public static final ImageSpan f(Context context) {
        ImageSpan imageSpan;
        String string2 = "context";
        Intrinsics.h(context, string2);
        int n8 = R$mipmap.short_tv_ic_split;
        int n9 = Build.VERSION.SDK_INT;
        int n10 = 29;
        if (n9 >= n10) {
            n10 = 2;
            imageSpan = new ImageSpan(context, n8, n10);
        } else {
            n10 = 1;
            imageSpan = new ImageSpan(context, n8, n10);
        }
        return imageSpan;
    }

    public static final Video g(List object, int n8) {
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

    public static final List h(List list2, List object) {
        Object object2;
        String string2;
        boolean bl;
        Intrinsics.h(list2, "<this>");
        Intrinsics.h(object, "other");
        ArrayList<Collection<String>> arrayList = new ArrayList<Collection<String>>();
        Object object3 = list2;
        object3 = list2;
        int n8 = 10;
        int n9 = CollectionsKt.v((Iterable)object3, n8);
        Collection<String> collection = new Collection<String>(n9);
        Object object4 = object3.iterator();
        while (bl = object4.hasNext()) {
            string2 = ((ShorttvModel$UGCVideo)object4.next()).getUgcVideoId();
            collection.add(string2);
        }
        collection = CollectionsKt.V0(collection);
        n8 = CollectionsKt.v(object3, n8);
        object4 = new ArrayList(n8);
        object3 = object3.iterator();
        while ((n8 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
            n8 = ((ShorttvModel$UGCVideo)object3.next()).getEp();
            object2 = n8;
            object4.add(object2);
        }
        object3 = CollectionsKt.V0(object4);
        object = ((Iterable)object).iterator();
        while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            int n10;
            int n11;
            Object object5;
            int n12;
            block6: {
                object2 = (ShorttvModel$UGCVideo)object.next();
                n9 = ((ShorttvModel$UGCVideo)object2).getEp();
                string2 = ((ShorttvModel$UGCVideo)object2).getUgcVideoId();
                n12 = collection.contains(string2);
                if (n12 != 0 || (n12 = object3.contains(object5 = Integer.valueOf(n9))) != 0) continue;
                object5 = list2.iterator();
                n11 = 0;
                while (true) {
                    int n13 = object5.hasNext();
                    n10 = -1;
                    if (n13 == 0) break;
                    ShorttvModel$UGCVideo shorttvModel$UGCVideo = (ShorttvModel$UGCVideo)object5.next();
                    n13 = shorttvModel$UGCVideo.getEp();
                    if (n13 <= n9) {
                        ++n11;
                        continue;
                    }
                    break block6;
                    break;
                }
                n11 = n10;
            }
            object5 = n11;
            n11 = ((Number)object5).intValue();
            if (n11 == n10) {
                n12 = 0;
                object5 = null;
            }
            n12 = object5 != null ? ((Integer)object5).intValue() : list2.size();
            list2.add(n12, object2);
            object2 = n12;
            arrayList.add((Collection<String>)object2);
            object2 = collection;
            collection.add(string2);
            object2 = n9;
            object4 = object3;
            object4 = (Collection)object3;
            object4.add(object2);
        }
        return arrayList;
    }

    public static final List i(List arrayList, List iterator) {
        int n8;
        Object object;
        int n9;
        int n10;
        int n11;
        Object object2;
        Object object3;
        boolean bl;
        ArrayList arrayList2;
        int n12;
        Intrinsics.h(arrayList, "<this>");
        Intrinsics.h(iterator, "other");
        ArrayList<Object> arrayList3 = new ArrayList<Object>();
        boolean bl2 = iterator.isEmpty();
        if (bl2) {
            return arrayList3;
        }
        Object object4 = arrayList;
        object4 = arrayList;
        int n13 = 10;
        int n14 = CollectionsKt.v((Iterable)object4, n13);
        Object object5 = new ArrayList(n14);
        Object object6 = object4.iterator();
        while ((n12 = object6.hasNext()) != 0) {
            arrayList2 = ((ShorttvModel$UGCVideo)object6.next()).getUgcVideoId();
            object5.add(arrayList2);
        }
        object5 = CollectionsKt.V0(object5);
        n12 = CollectionsKt.v(object4, n13);
        object6 = new ArrayList(n12);
        object4 = object4.iterator();
        while ((n12 = (int)(object4.hasNext() ? 1 : 0)) != 0) {
            n12 = ((ShorttvModel$UGCVideo)object4.next()).getEp();
            arrayList2 = n12;
            object6.add(arrayList2);
        }
        object4 = CollectionsKt.V0(object6);
        object6 = iterator;
        object6 = (Iterable)((Object)iterator);
        arrayList2 = new ArrayList();
        object6 = object6.iterator();
        while (bl = object6.hasNext()) {
            object2 = object3 = object6.next();
            object2 = (ShorttvModel$UGCVideo)object3;
            String string2 = ((ShorttvModel$UGCVideo)object2).getUgcVideoId();
            n11 = ((ShorttvModel$UGCVideo)object2).getEp();
            n10 = object5.contains(string2);
            if (n10 != 0 || (n11 = (int)(object4.contains(object2 = Integer.valueOf(n11)) ? 1 : 0)) != 0) continue;
            arrayList2.add(object3);
        }
        n14 = arrayList2.isEmpty() ? 1 : 0;
        if (n14 != 0) {
            return arrayList3;
        }
        n14 = arrayList2.size();
        int n15 = iterator.size();
        bl = false;
        object3 = null;
        n11 = 0;
        object2 = null;
        n10 = -1;
        if (n14 == n15) {
            block16: {
                iterator = arrayList.iterator();
                while ((n14 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                    object6 = (ShorttvModel$UGCVideo)iterator.next();
                    n14 = ((ShorttvModel$UGCVideo)object6).getEp();
                    if (n14 <= (n9 = ((ShorttvModel$UGCVideo)(object = (ShorttvModel$UGCVideo)CollectionsKt.i0(arrayList2))).getEp())) {
                        ++n11;
                        continue;
                    }
                    break block16;
                }
                n11 = n10;
            }
            iterator = n11;
            n14 = ((Number)((Object)iterator)).intValue();
            if (n14 != n10) {
                object3 = iterator;
            }
            n15 = object3 != null ? ((Integer)object3).intValue() : arrayList.size();
            arrayList.addAll(n15, arrayList2);
            int n16 = arrayList2.size();
            ShortTvExtKt.k(arrayList3, n15, n16);
        } else {
            iterator = arrayList2.iterator();
            while ((n14 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                int n17;
                block17: {
                    int n18;
                    object6 = (ShorttvModel$UGCVideo)iterator.next();
                    object = arrayList.iterator();
                    n17 = 0;
                    while ((n18 = object.hasNext()) != 0) {
                        int n19;
                        ShorttvModel$UGCVideo shorttvModel$UGCVideo = (ShorttvModel$UGCVideo)object.next();
                        n18 = shorttvModel$UGCVideo.getEp();
                        if (n18 <= (n19 = ((ShorttvModel$UGCVideo)object6).getEp())) {
                            ++n17;
                            continue;
                        }
                        break block17;
                    }
                    n17 = n10;
                }
                object = n17;
                n17 = ((Number)object).intValue();
                if (n17 == n10) {
                    n9 = 0;
                    object = null;
                }
                n9 = object != null ? ((Integer)object).intValue() : arrayList.size();
                arrayList.add(n9, object6);
                object6 = n9;
                arrayList3.add(object6);
            }
        }
        n15 = CollectionsKt.v(arrayList2, n13);
        arrayList = new ArrayList<Object>(n15);
        iterator = arrayList2.iterator();
        while ((n14 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
            object6 = ((ShorttvModel$UGCVideo)iterator.next()).getUgcVideoId();
            arrayList.add(object6);
        }
        object5.addAll(arrayList);
        n15 = CollectionsKt.v(arrayList2, n13);
        arrayList = new ArrayList<Object>(n15);
        iterator = arrayList2.iterator();
        while ((n8 = iterator.hasNext()) != 0) {
            n8 = ((ShorttvModel$UGCVideo)iterator.next()).getEp();
            object5 = n8;
            arrayList.add(object5);
        }
        object4.addAll(arrayList);
        return arrayList3;
    }

    private static final String j(String string2) {
        if (string2 != null) {
            int n8 = string2.hashCode();
            switch (n8) {
                default: {
                    break;
                }
                case 52: {
                    String string3 = "4";
                    n8 = string2.equals(string3) ? 1 : 0;
                    if (n8 == 0) break;
                    string2 = "TAG_STAFF";
                    break;
                }
                case 51: {
                    String string4 = "3";
                    n8 = string2.equals(string4) ? 1 : 0;
                    if (n8 == 0) break;
                    string2 = "TAG_YEAR";
                    break;
                }
                case 50: {
                    String string5 = "2";
                    n8 = string2.equals(string5) ? 1 : 0;
                    if (n8 == 0) break;
                    string2 = "TAG_COUNTRY";
                    break;
                }
                case 49: {
                    String string6 = "1";
                    n8 = string2.equals(string6) ? 1 : 0;
                    if (n8 == 0) break;
                    string2 = "TAG_GENRE";
                }
            }
        }
        return string2;
    }

    private static final void k(List collection, int n8, int n9) {
        collection.clear();
        collection = collection;
        IntRange intRange = RangesKt.t(n8, n9 += n8);
        CollectionsKt.B(collection, intRange);
    }

    public static final int l(int n8) {
        return n8 + 1;
    }

    public static final void m(int n8) {
        Object object = Result.Companion;
        b$a b$a = b.a;
        int n9 = R$layout.short_tv_base_layout_new_success_toast;
        object = Utils.a();
        String string2 = ((Context)object).getString(n8);
        Object object2 = "getString(...)";
        Intrinsics.g(string2, (String)object2);
        int n10 = 28;
        b$a.g(b$a, n9, string2, 0, 0, 0, n10, null);
        object2 = Unit.a;
        try {
            Result.constructor-impl(object2);
        }
        catch (Throwable throwable) {
            object = Result.Companion;
            Object object3 = ResultKt.a(throwable);
            Result.constructor-impl(object3);
        }
    }

    public static final String n(Integer object) {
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

    public static final String o(List object, ShorttvModel$UGCVideoHasTag object2) {
        boolean bl;
        Object object3;
        Object object4;
        boolean bl2;
        Intrinsics.h(object, "<this>");
        Intrinsics.h(object2, "mainTag");
        Object object5 = ((ShorttvModel$UGCVideoHasTag)object2).getTag();
        Pair[] pairArray = "tag";
        object5 = TuplesKt.a(pairArray, object5);
        Object object6 = ((ShorttvModel$UGCVideoHasTag)object2).getTitle();
        String string2 = "title";
        object6 = TuplesKt.a(string2, object6);
        Object object7 = ShortTvExtKt.j(((ShorttvModel$UGCVideoHasTag)object2).getTagType());
        String string3 = "tag_type";
        object7 = TuplesKt.a(string3, object7);
        int n8 = 3;
        Object object8 = new Pair[n8];
        object8[0] = object5;
        int n9 = 1;
        object8[n9] = object6;
        int n10 = 2;
        object8[n10] = object7;
        object7 = MapsKt.l((Pair[])object8);
        object = (Iterable)object;
        object8 = new ArrayList();
        object = object.iterator();
        while (bl2 = object.hasNext()) {
            object3 = object4 = object.next();
            object3 = (ShorttvModel$UGCVideoHasTag)object4;
            boolean bl3 = Intrinsics.c(object3, object2);
            if (bl3) continue;
            object8.add(object4);
        }
        int n11 = CollectionsKt.v((Iterable)object8, 10);
        object = new ArrayList(n11);
        object2 = object8.iterator();
        while (bl = object2.hasNext()) {
            object8 = (ShorttvModel$UGCVideoHasTag)object2.next();
            object4 = ((ShorttvModel$UGCVideoHasTag)object8).getTag();
            object4 = TuplesKt.a(pairArray, object4);
            object3 = ((ShorttvModel$UGCVideoHasTag)object8).getTitle();
            object3 = TuplesKt.a(string2, object3);
            object8 = ShortTvExtKt.j(((ShorttvModel$UGCVideoHasTag)object8).getTagType());
            object8 = TuplesKt.a(string3, object8);
            Pair[] pairArray2 = new Pair[n8];
            pairArray2[0] = object4;
            pairArray2[n9] = object3;
            pairArray2[n10] = object8;
            object8 = MapsKt.l(pairArray2);
            object.add(object8);
        }
        object2 = TuplesKt.a("main_hashtag", object7);
        object = TuplesKt.a("sub_hashtag", object);
        pairArray = new Pair[n10];
        pairArray[0] = object2;
        pairArray[n9] = object;
        object = MapsKt.l(pairArray);
        object2 = new Gson();
        object = ((Gson)object2).toJson(object);
        Intrinsics.g(object, "toJson(...)");
        return object;
    }

    public static final String p(long l8) {
        long l9 = 60;
        long l10 = l8 / l9;
        Long l11 = l10;
        Object object = Long.valueOf(l8 %= l9);
        int n8 = 2;
        Object[] objectArray = new Object[n8];
        objectArray[0] = l11;
        objectArray[1] = object;
        object = Arrays.copyOf(objectArray, n8);
        object = String.format("%02d:%02d", object);
        Intrinsics.g(object, "format(...)");
        return object;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static final String q(String object) {
        long l8;
        long l9;
        long l10;
        Intrinsics.h(object, "<this>");
        Object object2 = new Regex("^\\d+$");
        boolean bl = ((Regex)object2).matches((CharSequence)object);
        if (bl) {
            if ((object = StringsKt.x((String)object)) == null) return null;
            l10 = (Long)object;
            long l11 = l10 - (l9 = 1000000000000L);
            l8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
            if (l8 < 0) {
                l8 = 1000;
                l9 = l8;
                l10 *= l9;
            }
            object = l10;
        } else {
            Locale locale;
            String string2 = "^\\d{4}-\\d{2}-\\d{2}$";
            object2 = new Regex(string2);
            bl = ((Regex)object2).matches((CharSequence)object);
            if (bl && (object = ((DateFormat)(object2 = new SimpleDateFormat(string2 = "yyyy-MM-dd", locale = Locale.US))).parse((String)object)) != null) {
                l10 = ((Date)object).getTime();
                object = l10;
            } else {
                l8 = 0;
                return null;
            }
        }
        if (object == null) return null;
        long l12 = (Long)object;
        l12 = Math.abs(System.currentTimeMillis() - l12);
        long l13 = l12 - (l10 = 60000L);
        l8 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
        if (l8 < 0) {
            return "Just now";
        }
        l10 = 120000L;
        long l14 = l12 - l10;
        l8 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
        if (l8 < 0) {
            return "< 1 minute";
        }
        l10 = 3600000L;
        long l15 = l12 - l10;
        l8 = l15 == 0L ? 0 : (l15 < 0L ? -1 : 1);
        if (l8 < 0) {
            return "< 1 hour";
        }
        l10 = 0x6DDD00L;
        long l16 = l12 - l10;
        l8 = l16 == 0L ? 0 : (l16 < 0L ? -1 : 1);
        if (l8 < 0) {
            return "1 hour ago";
        }
        l10 = 86400000L;
        long l17 = l12 - l10;
        l8 = l17 == 0L ? 0 : (l17 < 0L ? -1 : 1);
        if (l8 < 0) {
            l8 = 60000;
            l10 = l8;
            object = new StringBuilder();
            ((StringBuilder)object).append(l12 /= l10);
            object2 = " minutes ago";
            ((StringBuilder)object).append((String)object2);
            return ((StringBuilder)object).toString();
        }
        l10 = 172800000L;
        long l18 = l12 - l10;
        l8 = l18 == 0L ? 0 : (l18 < 0L ? -1 : 1);
        if (l8 < 0) {
            return "1 day ago";
        }
        l10 = 604800000L;
        long l19 = l12 - l10;
        l8 = l19 == 0L ? 0 : (l19 < 0L ? -1 : 1);
        if (l8 < 0) {
            l8 = 86400000;
            l10 = l8;
            object = new StringBuilder();
            ((StringBuilder)object).append(l12 /= l10);
            object2 = " days ago";
            ((StringBuilder)object).append((String)object2);
            return ((StringBuilder)object).toString();
        }
        l10 = 1209600000L;
        long l20 = l12 - l10;
        l8 = l20 == 0L ? 0 : (l20 < 0L ? -1 : 1);
        if (l8 < 0) {
            return "1 week ago";
        }
        l10 = 2592000000L;
        long l21 = l12 - l10;
        l8 = l21 == 0L ? 0 : (l21 < 0L ? -1 : 1);
        if (l8 < 0) {
            l8 = 604800000;
            l10 = l8;
            object = new StringBuilder();
            ((StringBuilder)object).append(l12 /= l10);
            object2 = " weeks ago";
            ((StringBuilder)object).append((String)object2);
            return ((StringBuilder)object).toString();
        }
        l9 = 5184000000L;
        long l22 = l12 - l9;
        l8 = l22 == 0L ? 0 : (l22 < 0L ? -1 : 1);
        if (l8 < 0) {
            return "1 month ago";
        }
        l9 = 31536000000L;
        long l23 = l12 - l9;
        l8 = l23 == 0L ? 0 : (l23 < 0L ? -1 : 1);
        if (l8 < 0) {
            object = new StringBuilder();
            ((StringBuilder)object).append(l12 /= l10);
            object2 = " months ago";
            ((StringBuilder)object).append((String)object2);
            return ((StringBuilder)object).toString();
        }
        l10 = 63072000000L;
        long l24 = l12 - l10;
        l8 = l24 == 0L ? 0 : (l24 < 0L ? -1 : 1);
        if (l8 < 0) {
            return "1 year ago";
        }
        object = new StringBuilder();
        ((StringBuilder)object).append(l12 /= l9);
        object2 = " years ago";
        ((StringBuilder)object).append((String)object2);
        return ((StringBuilder)object).toString();
    }

    public static final List r(int n8, int n9) {
        int n10;
        ArrayList<IntRange> arrayList = new ArrayList<IntRange>();
        int n11 = 1;
        if (n8 <= n9) {
            IntRange intRange = new IntRange(n11, n9);
            arrayList.add(intRange);
            return arrayList;
        }
        for (n10 = n9; n10 < n8; n10 += n9) {
            IntRange intRange = new IntRange(n11, n10);
            arrayList.add(intRange);
            n11 += n9;
        }
        IntRange intRange = new IntRange(n11, n10);
        arrayList.add(intRange);
        return arrayList;
    }

    public static /* synthetic */ List s(int n8, int n9, int n10, Object object) {
        if ((n10 &= 1) != 0) {
            n9 = 50;
        }
        return ShortTvExtKt.r(n8, n9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static final String t(String string2) {
        int n8;
        int n9;
        Object object;
        int n10;
        block19: {
            Object var1_1 = null;
            n10 = 1;
            object = "<this>";
            Intrinsics.h(string2, (String)object);
            try {
                n9 = Integer.parseInt(string2);
                n8 = 1000;
                if (n9 >= n8) break block19;
            }
            catch (NumberFormatException numberFormatException) {
                return string2;
            }
            return String.valueOf(n9);
        }
        n8 = 1000000;
        String string3 = ".0";
        String string4 = "format(...)";
        if (n9 < n8) {
            String string5 = "%.1fk";
            double d9 = n9;
            double d10 = 1000.0;
            d9 /= d10;
            object = d9;
            Object[] objectArray = new Object[n10];
            objectArray[0] = object;
            Object[] objectArray2 = Arrays.copyOf(objectArray, n10);
            String string6 = String.format(string5, objectArray2);
            Intrinsics.g(string6, string4);
            return StringsKt.J0(string6, string3);
        }
        n8 = 1000000000;
        if (n9 >= n8) return "999M+";
        String string7 = "%.1fM";
        double d11 = n9;
        double d12 = 1000000.0;
        d11 /= d12;
        object = d11;
        Object[] objectArray = new Object[n10];
        objectArray[0] = object;
        Object[] objectArray3 = Arrays.copyOf(objectArray, n10);
        String string8 = String.format(string7, objectArray3);
        Intrinsics.g(string8, string4);
        return StringsKt.J0(string8, string3);
    }

    public static final void u(List object, List object2) {
        int n8;
        Intrinsics.h(object, "<this>");
        Object object3 = object2;
        object3 = (Collection)object2;
        if (object3 != null && (n8 = object3.isEmpty()) == 0) {
            boolean bl;
            object2 = (Iterable)object2;
            n8 = MapsKt.e(CollectionsKt.v((Iterable)object2, 10));
            int n9 = 16;
            n8 = RangesKt.f(n8, n9);
            LinkedHashMap<Object, List> linkedHashMap = new LinkedHashMap<Object, List>(n8);
            object2 = object2.iterator();
            while ((n8 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                Object object4 = object3 = object2.next();
                object4 = ((ShorttvModel$UGCVideo)object3).getUgcVideoId();
                linkedHashMap.put(object4, (List)object3);
            }
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                object2 = (ShorttvModel$UGCVideo)object.next();
                object3 = ((ShorttvModel$UGCVideo)object2).getUgcVideoId();
                if ((object3 = (ShorttvModel$UGCVideo)linkedHashMap.get(object3)) == null || (object3 = ((ShorttvModel$UGCVideo)object3).getPlayUrl()) == null) continue;
                boolean bl2 = StringsKt.q0((CharSequence)object3);
                if (bl2) {
                    n8 = 0;
                    object3 = null;
                }
                if (object3 == null) continue;
                ((ShorttvModel$UGCVideo)object2).setPlayUrl((String)object3);
            }
        }
    }
}

