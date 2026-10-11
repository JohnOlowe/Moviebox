package com.transsion.postdetail.ui.fragment;

import com.blankj.utilcode.util.o;
import com.transsion.baselib.report.launch.b;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Subject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.n0;
import lg.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.postdetail.ui.fragment.RoomPostExploreFragment$saveExposedDataCache$1", f = "RoomPostExploreFragment.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class RoomPostExploreFragment$saveExposedDataCache$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<PostSubjectItem> $data;
    final /* synthetic */ int $maxCount;
    int label;
    final /* synthetic */ RoomPostExploreFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RoomPostExploreFragment$saveExposedDataCache$1(List<PostSubjectItem> list, RoomPostExploreFragment roomPostExploreFragment, int i11, Continuation<? super RoomPostExploreFragment$saveExposedDataCache$1> continuation) {
        super(2, continuation);
        this.$data = list;
        this.this$0 = roomPostExploreFragment;
        this.$maxCount = i11;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RoomPostExploreFragment$saveExposedDataCache$1(this.$data, this.this$0, this.$maxCount, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        List list;
        int i11;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            ArrayList arrayList = new ArrayList();
            for (Object next : this.$data) {
                PostSubjectItem postSubjectItem = (PostSubjectItem) next;
                if (!postSubjectItem.getBuiltIn() && !postSubjectItem.isRoomCache()) {
                    arrayList.add(next);
                }
            }
            int i12 = 0;
            if (this.this$0.isNewCacheStrategy()) {
                int i13 = 8;
                if (arrayList.size() <= 8) {
                    i13 = arrayList.size();
                }
                int size = arrayList.size() - i13;
                if (size <= 0) {
                    list = CollectionsKt.l();
                } else {
                    list = arrayList.subList(RangesKt.f(size - this.$maxCount, 0), size);
                }
            } else {
                list = CollectionsKt.L0(arrayList, this.$maxCount);
            }
            a.C0299a aVar = a.f27369a;
            String tag = this.this$0.getTAG();
            int size2 = this.$data.size();
            int size3 = arrayList.size();
            int size4 = list.size();
            Iterable<PostSubjectItem> iterable = this.$data;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                i11 = 0;
                for (PostSubjectItem builtIn : iterable) {
                    if (builtIn.getBuiltIn() && (i11 = i11 + 1) < 0) {
                        CollectionsKt.t();
                    }
                }
            } else {
                i11 = 0;
            }
            Iterable<PostSubjectItem> iterable2 = this.$data;
            if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                for (PostSubjectItem isRoomCache : iterable2) {
                    if (isRoomCache.isRoomCache() && (i12 = i12 + 1) < 0) {
                        CollectionsKt.t();
                    }
                }
            }
            a.C0299a.f(aVar, tag, "saveExposedDataCache, 总条数:" + size2 + ", 过滤后:" + size3 + ", 实际保存:" + size4 + " (builtIn:" + i11 + ", isRoomCache:" + i12 + ")", false, 4, (Object) null);
            if (list.isEmpty()) {
                b.f1681a.b().M("post_explore_exposed_cache");
                return Unit.f74408a;
            }
            b.f1681a.b().putString("post_explore_exposed_cache", o.j(new PostSubjectBean(CollectionsKt.U0(list), (Pager) null, (Subject) null, (Group) null)));
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((RoomPostExploreFragment$saveExposedDataCache$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
