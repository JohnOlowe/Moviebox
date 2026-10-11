package com.transsion.home.adapter.suboperate;

import com.transsion.edcation.CourseManager;
import com.transsion.edcation.bean.CourseBean;
import com.transsion.home.bean.BannerBean;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingListData;
import com.transsion.home.bean.RankingListItem;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.x0;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.home.adapter.suboperate.SubTabAdapter$registerCourse$1", f = "SubTabAdapter.kt", l = {288}, m = "invokeSuspend")
/* compiled from: source */
final class SubTabAdapter$registerCourse$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SubTabAdapter this$0;

    /* compiled from: source */
    static final class a implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SubTabAdapter f53538a;

        a(SubTabAdapter subTabAdapter) {
            this.f53538a = subTabAdapter;
        }

        /* renamed from: a */
        public final Object emit(CourseBean courseBean, Continuation continuation) {
            List<Subject> rankings;
            List<RankingListItem> items;
            List<BannerData> banners;
            String str;
            Subject feedsSubject;
            int i11 = 0;
            for (Object next : this.f53538a.getData()) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.u();
                }
                OperateItem operateItem = (OperateItem) next;
                String type = operateItem.getType();
                String str2 = null;
                if (Intrinsics.c(type, PostItemType.SUBJECT.getValue())) {
                    Subject feedsSubject2 = operateItem.getFeedsSubject();
                    if (feedsSubject2 != null) {
                        str2 = feedsSubject2.getSubjectId();
                    }
                    if (Intrinsics.c(str2, courseBean.getSubjectId()) && (feedsSubject = operateItem.getFeedsSubject()) != null) {
                        feedsSubject.setSeenStatus(Boxing.d(courseBean.getSeenStatus()));
                    }
                } else if (Intrinsics.c(type, PostItemType.BANNER.getValue())) {
                    BannerBean banner = operateItem.getBanner();
                    if (!(banner == null || (banners = banner.getBanners()) == null)) {
                        for (BannerData bannerData : banners) {
                            if (bannerData != null) {
                                str = bannerData.getSubjectId();
                            } else {
                                str = null;
                            }
                            if (Intrinsics.c(str, courseBean.getSubjectId()) && bannerData != null) {
                                bannerData.setSeenStatus(Boxing.d(courseBean.getSeenStatus()));
                            }
                        }
                    }
                } else if (Intrinsics.c(type, PostItemType.RANKING_LIST.getValue())) {
                    RankingListData rankingListData = operateItem.getRankingListData();
                    if (!(rankingListData == null || (items = rankingListData.getItems()) == null)) {
                        for (RankingListItem subjects : items) {
                            List<Subject> subjects2 = subjects.getSubjects();
                            if (subjects2 != null) {
                                for (Subject subject : subjects2) {
                                    if (Intrinsics.c(subject.getSubjectId(), courseBean.getSubjectId())) {
                                        subject.setSeenStatus(Boxing.d(courseBean.getSeenStatus()));
                                    }
                                }
                            }
                        }
                    }
                } else if (Intrinsics.c(type, PostItemType.OP_RANKING.getValue()) && (rankings = operateItem.getRankings()) != null) {
                    for (Subject subject2 : rankings) {
                        if (Intrinsics.c(subject2.getSubjectId(), courseBean.getSubjectId())) {
                            subject2.setSeenStatus(Boxing.d(courseBean.getSeenStatus()));
                        }
                    }
                }
                i11 = i12;
            }
            return Unit.f74408a;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SubTabAdapter$registerCourse$1(SubTabAdapter subTabAdapter, Continuation<? super SubTabAdapter$registerCourse$1> continuation) {
        super(2, continuation);
        this.this$0 = subTabAdapter;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubTabAdapter$registerCourse$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            x0 k11 = CourseManager.f53240a.k();
            a aVar = new a(this.this$0);
            this.label = 1;
            if (k11.a(aVar, this) == f11) {
                return f11;
            }
        } else if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.b(obj);
        }
        throw new KotlinNothingValueException();
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((SubTabAdapter$registerCourse$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
