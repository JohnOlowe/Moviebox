/*
 * Decompiled with CFR 0.152.
 */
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
import java.util.List;
import jn.d;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public abstract class c {
    public static final void a(Context context, List object) {
        if (object != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                Object object2 = ((OperateItem)object.next()).getFeedsSubject();
                if (object2 == null || (object2 = ((Subject)object2).getCover()) == null || (object2 = ((Cover)object2).getUrl()) == null || context == null) continue;
                d.b((String)object2);
            }
        }
    }

    public static final void b(List object) {
        if (object != null) {
            int n8;
            object = ((Iterable)object).iterator();
            int n9 = 0;
            Object object2 = null;
            while ((n8 = object.hasNext()) != 0) {
                Object object3 = object.next();
                int n10 = n9 + 1;
                if (n9 < 0) {
                    CollectionsKt.u();
                }
                object3 = (OperateItem)object3;
                int n11 = 2;
                if (n9 >= n11) {
                    int n12;
                    int n13;
                    object2 = ((OperateItem)object3).getType();
                    Object object4 = PostItemType.FILTER.getValue();
                    n11 = Intrinsics.c(object2, object4) ? 1 : 0;
                    String string2 = "";
                    if (n11 != 0) {
                        object2 = ((OperateItem)object3).getFilters();
                        if (object2 != null) {
                            object2 = ((Iterable)object2).iterator();
                            n8 = 0;
                            object3 = null;
                            while ((n11 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                                object4 = object2.next();
                                n13 = n8 + 1;
                                if (n8 < 0) {
                                    CollectionsKt.u();
                                }
                                object4 = (FilterItem)object4;
                                n12 = 3;
                                if (n8 < n12) {
                                    object3 = ((FilterItem)object4).getImage();
                                    if (object3 == null || (object3 = ((Cover)object3).getUrl()) == null) {
                                        object3 = string2;
                                    }
                                    d.b((String)object3);
                                }
                                n8 = n13;
                            }
                        }
                    } else {
                        object4 = PostItemType.OP_SUBJECTS_MOVIE.getValue();
                        n11 = Intrinsics.c(object2, object4) ? 1 : 0;
                        if (n11 != 0) {
                            object2 = ((OperateItem)object3).getSubjects();
                            if (object2 != null) {
                                object2 = ((Iterable)object2).iterator();
                                n8 = 0;
                                object3 = null;
                                while ((n11 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                                    object4 = object2.next();
                                    n13 = n8 + 1;
                                    if (n8 < 0) {
                                        CollectionsKt.u();
                                    }
                                    object4 = (AppointSubject)object4;
                                    n12 = 4;
                                    if (n8 < n12) {
                                        object3 = ((Subject)object4).getCover();
                                        if (object3 == null || (object3 = ((Cover)object3).getUrl()) == null) {
                                            object3 = string2;
                                        }
                                        d.b((String)object3);
                                    }
                                    n8 = n13;
                                }
                            }
                        } else {
                            object4 = PostItemType.CUSTOM_DATA.getValue();
                            n9 = Intrinsics.c(object2, object4) ? 1 : 0;
                            if (n9 != 0 && (object2 = ((OperateItem)object3).getCustomData()) != null && (object2 = ((CustomData)object2).getItems()) != null) {
                                object2 = ((Iterable)object2).iterator();
                                n11 = 0;
                                object4 = null;
                                while ((n13 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                                    int n14;
                                    Object object5 = object2.next();
                                    n12 = n11 + 1;
                                    if (n11 < 0) {
                                        CollectionsKt.u();
                                    }
                                    object5 = (BannerData)object5;
                                    CustomData customData = ((OperateItem)object3).getCustomData();
                                    if (customData != null) {
                                        n14 = customData.getRowCount();
                                    } else {
                                        n14 = 0;
                                        customData = null;
                                    }
                                    if (n11 < n14) {
                                        object4 = ((BannerData)object5).getImage();
                                        if (object4 == null || (object4 = ((Image)object4).getUrl()) == null) {
                                            object4 = string2;
                                        }
                                        d.b((String)object4);
                                    }
                                    n11 = n12;
                                }
                            }
                        }
                    }
                }
                n9 = n10;
            }
        }
    }
}

