package com.transsion.home.preload;

import android.content.Context;
import com.transsion.home.bean.AppointSubject;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.CustomData;
import com.transsion.home.bean.FilterItem;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import java.util.Iterator;
import java.util.List;
import jn.d;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public abstract class c {
    public static final void a(Context context, List list) {
        Cover cover;
        String url;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Subject feedsSubject = ((OperateItem) it.next()).getFeedsSubject();
                if (!(feedsSubject == null || (cover = feedsSubject.getCover()) == null || (url = cover.getUrl()) == null || context == null)) {
                    d.b(url);
                }
            }
        }
    }

    public static final void b(List list) {
        CustomData customData;
        List<BannerData> items;
        int i11;
        String str;
        String str2;
        String str3;
        if (list != null) {
            int i12 = 0;
            for (Object next : list) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.u();
                }
                OperateItem operateItem = (OperateItem) next;
                if (i12 >= 2) {
                    String type = operateItem.getType();
                    if (Intrinsics.c(type, PostItemType.FILTER.getValue())) {
                        List<FilterItem> filters = operateItem.getFilters();
                        if (filters != null) {
                            int i14 = 0;
                            for (Object next2 : filters) {
                                int i15 = i14 + 1;
                                if (i14 < 0) {
                                    CollectionsKt.u();
                                }
                                FilterItem filterItem = (FilterItem) next2;
                                if (i14 < 3) {
                                    Cover image = filterItem.getImage();
                                    if (image == null || (str3 = image.getUrl()) == null) {
                                        str3 = "";
                                    }
                                    d.b(str3);
                                }
                                i14 = i15;
                            }
                        }
                    } else if (Intrinsics.c(type, PostItemType.OP_SUBJECTS_MOVIE.getValue())) {
                        List<AppointSubject> subjects = operateItem.getSubjects();
                        if (subjects != null) {
                            int i16 = 0;
                            for (Object next3 : subjects) {
                                int i17 = i16 + 1;
                                if (i16 < 0) {
                                    CollectionsKt.u();
                                }
                                AppointSubject appointSubject = (AppointSubject) next3;
                                if (i16 < 4) {
                                    Cover cover = appointSubject.getCover();
                                    if (cover == null || (str2 = cover.getUrl()) == null) {
                                        str2 = "";
                                    }
                                    d.b(str2);
                                }
                                i16 = i17;
                            }
                        }
                    } else if (!(!Intrinsics.c(type, PostItemType.CUSTOM_DATA.getValue()) || (customData = operateItem.getCustomData()) == null || (items = customData.getItems()) == null)) {
                        int i18 = 0;
                        for (Object next4 : items) {
                            int i19 = i18 + 1;
                            if (i18 < 0) {
                                CollectionsKt.u();
                            }
                            BannerData bannerData = (BannerData) next4;
                            CustomData customData2 = operateItem.getCustomData();
                            if (customData2 != null) {
                                i11 = customData2.getRowCount();
                            } else {
                                i11 = 0;
                            }
                            if (i18 < i11) {
                                Image image2 = bannerData.getImage();
                                if (image2 == null || (str = image2.getUrl()) == null) {
                                    str = "";
                                }
                                d.b(str);
                            }
                            i18 = i19;
                        }
                    }
                }
                i12 = i13;
            }
        }
    }
}
