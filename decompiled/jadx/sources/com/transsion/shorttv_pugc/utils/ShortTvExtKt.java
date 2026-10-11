package com.transsion.shorttv_pugc.utils;

import android.content.Context;
import android.os.Build;
import android.text.style.ImageSpan;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.integration.MiniAppConfigHelper;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.cloud.tmc.miniutils.constant.TimeConstants;
import com.cloud.tmc.offline.download.constants.OfflineConstantsKt;
import com.google.gson.Gson;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$mipmap;
import com.transsion.shorttv_pugc.ShorttvModel;
import com.transsion.shorttv_pugc.bean.BannerData;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.bean.Subject;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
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

/* compiled from: source */
public abstract class ShortTvExtKt {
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

    public static final int d(int i11) {
        return i11 - 1;
    }

    public static final List e(List list, List list2) {
        int i11;
        Intrinsics.h(list, "<this>");
        Intrinsics.h(list2, OfflineConstantsKt.OFFLINE_DOWNLOAD_CHANNEL_MODE_OTHER);
        Iterable<ShorttvModel.UGCVideo> iterable = list;
        ArrayList arrayList = new ArrayList();
        for (ShorttvModel.UGCVideo ugcVideoId : iterable) {
            String ugcVideoId2 = ugcVideoId.getUgcVideoId();
            if (ugcVideoId2 != null) {
                arrayList.add(ugcVideoId2);
            }
        }
        Set V0 = CollectionsKt.V0(arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.v(iterable, 10));
        for (ShorttvModel.UGCVideo ep2 : iterable) {
            arrayList2.add(Integer.valueOf(ep2.getEp()));
        }
        Set V02 = CollectionsKt.V0(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ShorttvModel.UGCVideo uGCVideo = (ShorttvModel.UGCVideo) it.next();
            String ugcVideoId3 = uGCVideo.getUgcVideoId();
            int ep3 = uGCVideo.getEp();
            if (ugcVideoId3 == null || !V0.contains(ugcVideoId3)) {
                int i12 = 0;
                if (V02.contains(Integer.valueOf(ep3))) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            i12 = -1;
                            break;
                        } else if (((ShorttvModel.UGCVideo) it2.next()).getEp() == ep3) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                    if (i12 != -1 && ((ShorttvModel.UGCVideo) list.get(i12)).getUgcVideoId() == null) {
                        list.set(i12, uGCVideo);
                        arrayList3.add(uGCVideo);
                        if (ugcVideoId3 != null) {
                            V0.add(ugcVideoId3);
                        }
                    }
                } else {
                    Iterator it3 = list.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            i12 = -1;
                            break;
                        } else if (((ShorttvModel.UGCVideo) it3.next()).getEp() > ep3) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                    Integer valueOf = Integer.valueOf(i12);
                    if (valueOf.intValue() == -1) {
                        valueOf = null;
                    }
                    if (valueOf != null) {
                        i11 = valueOf.intValue();
                    } else {
                        i11 = list.size();
                    }
                    list.add(i11, uGCVideo);
                    arrayList3.add(uGCVideo);
                    if (ugcVideoId3 != null) {
                        V0.add(ugcVideoId3);
                    }
                    V02.add(Integer.valueOf(ep3));
                }
            }
        }
        return CollectionsKt.I0(arrayList3, new ShortTvExtKt$fillPlaceholdersAndInsertSorted$$inlined$sortedBy$1());
    }

    public static final ImageSpan f(Context context) {
        Intrinsics.h(context, "context");
        int i11 = R$mipmap.short_tv_ic_split;
        if (Build.VERSION.SDK_INT >= 29) {
            return new ImageSpan(context, i11, 2);
        }
        return new ImageSpan(context, i11, 1);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: com.transsion.shorttv_pugc.bean.Video} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: com.transsion.shorttv_pugc.bean.Video} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.transsion.shorttv_pugc.bean.Video} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: com.transsion.shorttv_pugc.bean.Video} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.transsion.shorttv_pugc.bean.Video g(java.util.List r6, int r7) {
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
            com.transsion.shorttv_pugc.bean.Video r4 = (com.transsion.shorttv_pugc.bean.Video) r4
            java.lang.String r4 = r4.getResolution()
            java.lang.String r5 = java.lang.String.valueOf(r7)
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r4, r5)
            if (r4 == 0) goto L_0x000c
            goto L_0x002a
        L_0x0029:
            r2 = r3
        L_0x002a:
            com.transsion.shorttv_pugc.bean.Video r2 = (com.transsion.shorttv_pugc.bean.Video) r2
            if (r2 != 0) goto L_0x0058
            java.util.Iterator r7 = r0.iterator()
        L_0x0032:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L_0x004c
            java.lang.Object r0 = r7.next()
            r1 = r0
            com.transsion.shorttv_pugc.bean.Video r1 = (com.transsion.shorttv_pugc.bean.Video) r1
            java.lang.String r1 = r1.getResolution()
            java.lang.String r2 = "480"
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r2)
            if (r1 == 0) goto L_0x0032
            r3 = r0
        L_0x004c:
            r2 = r3
            com.transsion.shorttv_pugc.bean.Video r2 = (com.transsion.shorttv_pugc.bean.Video) r2
            if (r2 != 0) goto L_0x0058
            java.lang.Object r6 = kotlin.collections.CollectionsKt.k0(r6)
            r2 = r6
            com.transsion.shorttv_pugc.bean.Video r2 = (com.transsion.shorttv_pugc.bean.Video) r2
        L_0x0058:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.utils.ShortTvExtKt.g(java.util.List, int):com.transsion.shorttv_pugc.bean.Video");
    }

    public static final List h(List list, List list2) {
        int i11;
        Intrinsics.h(list, "<this>");
        Intrinsics.h(list2, OfflineConstantsKt.OFFLINE_DOWNLOAD_CHANNEL_MODE_OTHER);
        ArrayList arrayList = new ArrayList();
        Iterable<ShorttvModel.UGCVideo> iterable = list;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.v(iterable, 10));
        for (ShorttvModel.UGCVideo ugcVideoId : iterable) {
            arrayList2.add(ugcVideoId.getUgcVideoId());
        }
        Set V0 = CollectionsKt.V0(arrayList2);
        ArrayList arrayList3 = new ArrayList(CollectionsKt.v(iterable, 10));
        for (ShorttvModel.UGCVideo ep2 : iterable) {
            arrayList3.add(Integer.valueOf(ep2.getEp()));
        }
        Set V02 = CollectionsKt.V0(arrayList3);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ShorttvModel.UGCVideo uGCVideo = (ShorttvModel.UGCVideo) it.next();
            int ep3 = uGCVideo.getEp();
            String ugcVideoId2 = uGCVideo.getUgcVideoId();
            if (!V0.contains(ugcVideoId2) && !V02.contains(Integer.valueOf(ep3))) {
                Iterator it2 = list.iterator();
                int i12 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i12 = -1;
                        break;
                    } else if (((ShorttvModel.UGCVideo) it2.next()).getEp() > ep3) {
                        break;
                    } else {
                        i12++;
                    }
                }
                Integer valueOf = Integer.valueOf(i12);
                if (valueOf.intValue() == -1) {
                    valueOf = null;
                }
                if (valueOf != null) {
                    i11 = valueOf.intValue();
                } else {
                    i11 = list.size();
                }
                list.add(i11, uGCVideo);
                arrayList.add(Integer.valueOf(i11));
                V0.add(ugcVideoId2);
                V02.add(Integer.valueOf(ep3));
            }
        }
        return arrayList;
    }

    public static final List i(List list, List list2) {
        int i11;
        int i12;
        Intrinsics.h(list, "<this>");
        Intrinsics.h(list2, OfflineConstantsKt.OFFLINE_DOWNLOAD_CHANNEL_MODE_OTHER);
        ArrayList arrayList = new ArrayList();
        if (list2.isEmpty()) {
            return arrayList;
        }
        Iterable<ShorttvModel.UGCVideo> iterable = list;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.v(iterable, 10));
        for (ShorttvModel.UGCVideo ugcVideoId : iterable) {
            arrayList2.add(ugcVideoId.getUgcVideoId());
        }
        Set V0 = CollectionsKt.V0(arrayList2);
        ArrayList arrayList3 = new ArrayList(CollectionsKt.v(iterable, 10));
        for (ShorttvModel.UGCVideo ep2 : iterable) {
            arrayList3.add(Integer.valueOf(ep2.getEp()));
        }
        Set V02 = CollectionsKt.V0(arrayList3);
        ArrayList<ShorttvModel.UGCVideo> arrayList4 = new ArrayList<>();
        for (Object next : list2) {
            ShorttvModel.UGCVideo uGCVideo = (ShorttvModel.UGCVideo) next;
            String ugcVideoId2 = uGCVideo.getUgcVideoId();
            int ep3 = uGCVideo.getEp();
            if (!V0.contains(ugcVideoId2) && !V02.contains(Integer.valueOf(ep3))) {
                arrayList4.add(next);
            }
        }
        if (arrayList4.isEmpty()) {
            return arrayList;
        }
        Integer num = null;
        int i13 = 0;
        if (arrayList4.size() == list2.size()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    i13 = -1;
                    break;
                } else if (((ShorttvModel.UGCVideo) it.next()).getEp() > ((ShorttvModel.UGCVideo) CollectionsKt.i0(arrayList4)).getEp()) {
                    break;
                } else {
                    i13++;
                }
            }
            Integer valueOf = Integer.valueOf(i13);
            if (valueOf.intValue() != -1) {
                num = valueOf;
            }
            if (num != null) {
                i12 = num.intValue();
            } else {
                i12 = list.size();
            }
            list.addAll(i12, arrayList4);
            k(arrayList, i12, arrayList4.size());
        } else {
            for (ShorttvModel.UGCVideo uGCVideo2 : arrayList4) {
                Iterator it2 = list.iterator();
                int i14 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i14 = -1;
                        break;
                    } else if (((ShorttvModel.UGCVideo) it2.next()).getEp() > uGCVideo2.getEp()) {
                        break;
                    } else {
                        i14++;
                    }
                }
                Integer valueOf2 = Integer.valueOf(i14);
                if (valueOf2.intValue() == -1) {
                    valueOf2 = null;
                }
                if (valueOf2 != null) {
                    i11 = valueOf2.intValue();
                } else {
                    i11 = list.size();
                }
                list.add(i11, uGCVideo2);
                arrayList.add(Integer.valueOf(i11));
            }
        }
        ArrayList arrayList5 = new ArrayList(CollectionsKt.v(arrayList4, 10));
        for (ShorttvModel.UGCVideo ugcVideoId3 : arrayList4) {
            arrayList5.add(ugcVideoId3.getUgcVideoId());
        }
        V0.addAll(arrayList5);
        ArrayList arrayList6 = new ArrayList(CollectionsKt.v(arrayList4, 10));
        for (ShorttvModel.UGCVideo ep4 : arrayList4) {
            arrayList6.add(Integer.valueOf(ep4.getEp()));
        }
        V02.addAll(arrayList6);
        return arrayList;
    }

    private static final String j(String str) {
        if (str == null) {
            return str;
        }
        switch (str.hashCode()) {
            case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                if (!str.equals("1")) {
                    return str;
                }
                return "TAG_GENRE";
            case 50:
                if (!str.equals("2")) {
                    return str;
                }
                return "TAG_COUNTRY";
            case AD_REWARD_USER_VALUE:
                if (!str.equals("3")) {
                    return str;
                }
                return "TAG_YEAR";
            case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                if (!str.equals("4")) {
                    return str;
                }
                return "TAG_STAFF";
            default:
                return str;
        }
    }

    private static final void k(List list, int i11, int i12) {
        list.clear();
        CollectionsKt.B(list, RangesKt.t(i11, i12 + i11));
    }

    public static final int l(int i11) {
        return i11 + 1;
    }

    public static final void m(int i11) {
        try {
            Result.Companion companion = Result.Companion;
            b.a aVar = b.f75609a;
            int i12 = R$layout.short_tv_base_layout_new_success_toast;
            String string = Utils.a().getString(i11);
            Intrinsics.g(string, "getString(...)");
            b.a.g(aVar, i12, string, 0, 0, 0, 28, (Object) null);
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    public static final String n(Integer num) {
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

    public static final String o(List list, ShorttvModel.UGCVideoHasTag uGCVideoHasTag) {
        Intrinsics.h(list, "<this>");
        Intrinsics.h(uGCVideoHasTag, "mainTag");
        Map l11 = MapsKt.l(TuplesKt.a("tag", uGCVideoHasTag.getTag()), TuplesKt.a(CampaignEx.JSON_KEY_TITLE, uGCVideoHasTag.getTitle()), TuplesKt.a("tag_type", j(uGCVideoHasTag.getTagType())));
        ArrayList<ShorttvModel.UGCVideoHasTag> arrayList = new ArrayList<>();
        for (Object next : list) {
            if (!Intrinsics.c((ShorttvModel.UGCVideoHasTag) next, uGCVideoHasTag)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.v(arrayList, 10));
        for (ShorttvModel.UGCVideoHasTag uGCVideoHasTag2 : arrayList) {
            arrayList2.add(MapsKt.l(TuplesKt.a("tag", uGCVideoHasTag2.getTag()), TuplesKt.a(CampaignEx.JSON_KEY_TITLE, uGCVideoHasTag2.getTitle()), TuplesKt.a("tag_type", j(uGCVideoHasTag2.getTagType()))));
        }
        String json = new Gson().toJson((Object) MapsKt.l(TuplesKt.a("main_hashtag", l11), TuplesKt.a("sub_hashtag", arrayList2)));
        Intrinsics.g(json, "toJson(...)");
        return json;
    }

    public static final String p(long j11) {
        long j12 = (long) 60;
        long j13 = j11 / j12;
        long j14 = j11 % j12;
        String format = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j13), Long.valueOf(j14)}, 2));
        Intrinsics.g(format, "format(...)");
        return format;
    }

    public static final String q(String str) {
        Long l11;
        Date parse;
        Intrinsics.h(str, "<this>");
        if (new Regex("^\\d+$").matches(str)) {
            Long x10 = StringsKt.x(str);
            if (x10 == null) {
                return null;
            }
            long longValue = x10.longValue();
            if (longValue < 1000000000000L) {
                longValue *= (long) 1000;
            }
            l11 = Long.valueOf(longValue);
        } else if (!new Regex("^\\d{4}-\\d{2}-\\d{2}$").matches(str) || (parse = new SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(str)) == null) {
            l11 = null;
        } else {
            l11 = Long.valueOf(parse.getTime());
        }
        if (l11 == null) {
            return null;
        }
        long abs = Math.abs(System.currentTimeMillis() - l11.longValue());
        if (abs < 60000) {
            return "Just now";
        }
        if (abs < TmcConstants.DEBUG_REQUEST_TIME_INTERVAL) {
            return "< 1 minute";
        }
        if (abs < 3600000) {
            return "< 1 hour";
        }
        if (abs < 7200000) {
            return "1 hour ago";
        }
        if (abs < 86400000) {
            return (abs / ((long) 60000)) + " minutes ago";
        } else if (abs < TmcConstants.MINI_POPWINDOW_ADD_HOME_INTERVAL) {
            return "1 day ago";
        } else {
            if (abs < 604800000) {
                return (abs / ((long) TimeConstants.DAY)) + " days ago";
            } else if (abs < 1209600000) {
                return "1 week ago";
            } else {
                if (abs < 2592000000L) {
                    return (abs / ((long) MiniAppConfigHelper.DEFAULT_MINI_SCOPE_REQUEST_DIFF)) + " weeks ago";
                } else if (abs < 5184000000L) {
                    return "1 month ago";
                } else {
                    if (abs < 31536000000L) {
                        return (abs / 2592000000L) + " months ago";
                    } else if (abs < 63072000000L) {
                        return "1 year ago";
                    } else {
                        return (abs / 31536000000L) + " years ago";
                    }
                }
            }
        }
    }

    public static final List r(int i11, int i12) {
        ArrayList arrayList = new ArrayList();
        int i13 = 1;
        if (i11 <= i12) {
            arrayList.add(new IntRange(1, i12));
            return arrayList;
        }
        int i14 = i12;
        while (i14 < i11) {
            arrayList.add(new IntRange(i13, i14));
            i13 += i12;
            i14 += i12;
        }
        arrayList.add(new IntRange(i13, i14));
        return arrayList;
    }

    public static /* synthetic */ List s(int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i12 = 50;
        }
        return r(i11, i12);
    }

    public static final String t(String str) {
        Intrinsics.h(str, "<this>");
        try {
            int parseInt = Integer.parseInt(str);
            if (parseInt < 1000) {
                return String.valueOf(parseInt);
            }
            if (parseInt < 1000000) {
                String format = String.format("%.1fk", Arrays.copyOf(new Object[]{Double.valueOf(((double) parseInt) / 1000.0d)}, 1));
                Intrinsics.g(format, "format(...)");
                return StringsKt.J0(format, ".0");
            } else if (parseInt >= 1000000000) {
                return "999M+";
            } else {
                String format2 = String.format("%.1fM", Arrays.copyOf(new Object[]{Double.valueOf(((double) parseInt) / 1000000.0d)}, 1));
                Intrinsics.g(format2, "format(...)");
                return StringsKt.J0(format2, ".0");
            }
        } catch (NumberFormatException unused) {
            return str;
        }
    }

    public static final void u(List list, List list2) {
        String playUrl;
        Intrinsics.h(list, "<this>");
        Collection collection = list2;
        if (collection != null && !collection.isEmpty()) {
            Iterable iterable = list2;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.f(MapsKt.e(CollectionsKt.v(iterable, 10)), 16));
            for (Object next : iterable) {
                linkedHashMap.put(((ShorttvModel.UGCVideo) next).getUgcVideoId(), next);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ShorttvModel.UGCVideo uGCVideo = (ShorttvModel.UGCVideo) it.next();
                ShorttvModel.UGCVideo uGCVideo2 = (ShorttvModel.UGCVideo) linkedHashMap.get(uGCVideo.getUgcVideoId());
                if (!(uGCVideo2 == null || (playUrl = uGCVideo2.getPlayUrl()) == null)) {
                    if (StringsKt.q0(playUrl)) {
                        playUrl = null;
                    }
                    if (playUrl != null) {
                        uGCVideo.setPlayUrl(playUrl);
                    }
                }
            }
        }
    }
}
