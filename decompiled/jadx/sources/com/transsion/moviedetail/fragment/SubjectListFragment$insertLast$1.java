package com.transsion.moviedetail.fragment;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.moviedetail.fragment.SubjectListFragment$insertLast$1", f = "SubjectListFragment.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class SubjectListFragment$insertLast$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<PostSubjectItem> $dataList;
    int label;
    final /* synthetic */ SubjectListFragment this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsion.moviedetail.fragment.SubjectListFragment$insertLast$1$2", f = "SubjectListFragment.kt", l = {1174}, m = "invokeSuspend")
    /* renamed from: com.transsion.moviedetail.fragment.SubjectListFragment$insertLast$1$2  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(subjectListFragment, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object f11 = IntrinsicsKt.f();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.b(obj);
                BiddingNativeManager access$getNativeManager$p = subjectListFragment.nativeManager;
                if (access$getNativeManager$p != null) {
                    this.label = 1;
                    if (AbsAdBidding.w0(access$getNativeManager$p, 0, false, this, 3, (Object) null) == f11) {
                        return f11;
                    }
                }
            } else if (i11 == 1) {
                ResultKt.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f74408a;
        }

        public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
        }
    }

    /* compiled from: source */
    public static final class a extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ SubjectListFragment f55999d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ List f56000e;

        a(SubjectListFragment subjectListFragment, List list) {
            this.f55999d = subjectListFragment;
            this.f56000e = list;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            super.i(tAdErrorCode);
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            Function2 r11;
            super.j(biddingIntermediateMaterialBean);
            BiddingNativeManager access$getNativeManager$p = this.f55999d.nativeManager;
            if (access$getNativeManager$p != null) {
                SubjectListFragment subjectListFragment = this.f55999d;
                List list = this.f56000e;
                BiddingListManager access$getMiddleListManager$p = subjectListFragment.middleListManager;
                if (!(access$getMiddleListManager$p == null || (r11 = access$getMiddleListManager$p.r()) == null)) {
                    Unit unit = (Unit) r11.invoke(Integer.valueOf(list.size()), access$getNativeManager$p);
                }
                BiddingListManager access$getMiddleListManager$p2 = subjectListFragment.middleListManager;
                if (access$getMiddleListManager$p2 != null) {
                    access$getMiddleListManager$p2.D((Function2) null);
                }
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SubjectListFragment$insertLast$1(SubjectListFragment subjectListFragment, List<PostSubjectItem> list, Continuation<? super SubjectListFragment$insertLast$1> continuation) {
        super(2, continuation);
        this.this$0 = subjectListFragment;
        this.$dataList = list;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubjectListFragment$insertLast$1(this.this$0, this.$dataList, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            this.this$0.nativeManager = new BiddingNativeManager();
            BiddingNativeManager access$getNativeManager$p = this.this$0.nativeManager;
            if (access$getNativeManager$p != null) {
                access$getNativeManager$p.O0("SubjectDetailRecommendScene");
            }
            BiddingNativeManager access$getNativeManager$p2 = this.this$0.nativeManager;
            if (access$getNativeManager$p2 != null) {
                access$getNativeManager$p2.N0(new a(this.this$0, this.$dataList));
            }
            LifecycleCoroutineScope a11 = v.a(this.this$0);
            final SubjectListFragment subjectListFragment = this.this$0;
            t1 unused = k.d(a11, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2((Continuation<? super AnonymousClass2>) null), 3, (Object) null);
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((SubjectListFragment$insertLast$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
