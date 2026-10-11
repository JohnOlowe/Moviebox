/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate;

import com.transsion.edcation.bean.CourseBean;
import com.transsion.home.adapter.suboperate.SubTabAdapter;
import com.transsion.home.bean.BannerBean;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingListData;
import com.transsion.home.bean.RankingListItem;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;

final class SubTabAdapter$registerCourse$1$a
implements c {
    final /* synthetic */ SubTabAdapter a;

    SubTabAdapter$registerCourse$1$a(SubTabAdapter subTabAdapter) {
        this.a = subTabAdapter;
    }

    public final Object a(CourseBean courseBean, Continuation object) {
        int n8;
        object = ((Iterable)this.a.getData()).iterator();
        int n9 = 0;
        Object object2 = null;
        while ((n8 = object.hasNext()) != 0) {
            Object object3 = object.next();
            int n10 = n9 + 1;
            if (n9 < 0) {
                CollectionsKt.u();
            }
            object3 = (OperateItem)object3;
            object2 = ((OperateItem)object3).getType();
            Object object4 = PostItemType.SUBJECT.getValue();
            int n11 = Intrinsics.c(object2, object4);
            int n12 = 0;
            Object object5 = null;
            if (n11 != 0) {
                object2 = ((OperateItem)object3).getFeedsSubject();
                if (object2 != null) {
                    object5 = ((Subject)object2).getSubjectId();
                }
                if ((n9 = (int)(Intrinsics.c(object5, object2 = courseBean.getSubjectId()) ? 1 : 0)) != 0 && (object2 = ((OperateItem)object3).getFeedsSubject()) != null) {
                    n8 = courseBean.getSeenStatus();
                    object3 = Boxing.d(n8);
                    ((Subject)object2).setSeenStatus((Integer)object3);
                }
            } else {
                String string2;
                object4 = PostItemType.BANNER.getValue();
                n11 = Intrinsics.c(object2, object4);
                if (n11 != 0) {
                    object2 = ((OperateItem)object3).getBanner();
                    if (object2 != null && (object2 = ((BannerBean)object2).getBanners()) != null) {
                        object2 = ((Iterable)object2).iterator();
                        while ((n8 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                            object3 = (BannerData)object2.next();
                            if (object3 != null) {
                                object4 = ((BannerData)object3).getSubjectId();
                            } else {
                                n11 = 0;
                                object4 = null;
                            }
                            if ((n11 = Intrinsics.c(object4, string2 = courseBean.getSubjectId())) == 0 || object3 == null) continue;
                            n11 = courseBean.getSeenStatus();
                            object4 = Boxing.d(n11);
                            ((BannerData)object3).setSeenStatus((Integer)object4);
                        }
                    }
                } else {
                    object4 = PostItemType.RANKING_LIST.getValue();
                    n11 = Intrinsics.c(object2, object4);
                    if (n11 != 0) {
                        object2 = ((OperateItem)object3).getRankingListData();
                        if (object2 != null && (object2 = ((RankingListData)object2).getItems()) != null) {
                            object2 = ((Iterable)object2).iterator();
                            while ((n8 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                                object3 = ((RankingListItem)object2.next()).getSubjects();
                                if (object3 == null) continue;
                                object3 = ((Iterable)object3).iterator();
                                while ((n11 = object3.hasNext()) != 0) {
                                    object4 = (Subject)object3.next();
                                    object5 = ((Subject)object4).getSubjectId();
                                    n12 = Intrinsics.c(object5, string2 = courseBean.getSubjectId());
                                    if (n12 == 0) continue;
                                    n12 = courseBean.getSeenStatus();
                                    object5 = Boxing.d(n12);
                                    ((Subject)object4).setSeenStatus((Integer)object5);
                                }
                            }
                        }
                    } else {
                        object4 = PostItemType.OP_RANKING.getValue();
                        n9 = Intrinsics.c(object2, object4) ? 1 : 0;
                        if (n9 != 0 && (object2 = ((OperateItem)object3).getRankings()) != null) {
                            object2 = ((Iterable)object2).iterator();
                            while ((n8 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                                object3 = (Subject)object2.next();
                                object4 = ((Subject)object3).getSubjectId();
                                n11 = Intrinsics.c(object4, object5 = courseBean.getSubjectId()) ? 1 : 0;
                                if (n11 == 0) continue;
                                n11 = courseBean.getSeenStatus();
                                object4 = Boxing.d(n11);
                                ((Subject)object3).setSeenStatus((Integer)object4);
                            }
                        }
                    }
                }
            }
            n9 = n10;
        }
        return Unit.a;
    }
}

