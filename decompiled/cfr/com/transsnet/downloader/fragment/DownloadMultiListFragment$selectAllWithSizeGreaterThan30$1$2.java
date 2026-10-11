/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsnet.downloader.adapter.g;
import com.transsnet.downloader.fragment.DownloadMultiListFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorBaseFragment;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class DownloadMultiListFragment$selectAllWithSizeGreaterThan30$1$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Ref$LongRef $totalSize;
    int label;
    final /* synthetic */ DownloadMultiListFragment this$0;

    DownloadMultiListFragment$selectAllWithSizeGreaterThan30$1$2(DownloadMultiListFragment downloadMultiListFragment, Ref$LongRef ref$LongRef, Continuation continuation) {
        this.this$0 = downloadMultiListFragment;
        this.$totalSize = ref$LongRef;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadMultiListFragment downloadMultiListFragment = this.this$0;
        Ref$LongRef ref$LongRef = this.$totalSize;
        object = new DownloadMultiListFragment$selectAllWithSizeGreaterThan30$1$2(downloadMultiListFragment, ref$LongRef, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadMultiListFragment$selectAllWithSizeGreaterThan30$1$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadMultiListFragment$selectAllWithSizeGreaterThan30$1$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int bl = this.label;
        if (bl == 0) {
            ResultKt.b(object);
            object = this.this$0;
            boolean bl2 = ((Fragment)object).isAdded();
            if (bl2 && !(bl2 = ((Fragment)(object = this.this$0)).isDetached()) && !(bl2 = ((Fragment)(object = this.this$0)).isRemoving())) {
                Object object2;
                DownloadMultiListFragment downloadMultiListFragment;
                object = DownloadMultiListFragment.Q0(this.this$0);
                if (object != null) {
                    downloadMultiListFragment = this.this$0;
                    int n8 = DownloadMultiListFragment.P0(downloadMultiListFragment);
                    long l8 = this.$totalSize.element;
                    object2 = Boxing.e(l8);
                    object.x(n8, (Long)object2);
                }
                object = DownloadMultiListFragment.Q0(this.this$0);
                boolean bl3 = false;
                downloadMultiListFragment = null;
                if (object != null) {
                    object.U(false);
                }
                if ((object = DownloadMultiListFragment.O0(this.this$0)) != null && (object = ((g)object).F1()) != null) {
                    int n9;
                    object2 = this.this$0;
                    Object object3 = a.a;
                    String string2 = ((DownloadReDetectorBaseFragment)object2).getTAG();
                    Intrinsics.g(string2, "<get-TAG>(...)");
                    Object object4 = DownloadMultiListFragment.O0((DownloadMultiListFragment)object2);
                    int n10 = 0;
                    Integer n11 = null;
                    if (object4 != null && (object4 = ((g)object4).F1()) != null) {
                        n9 = ((CopyOnWriteArrayList)object4).size();
                        object4 = Boxing.d(n9);
                    } else {
                        n9 = 0;
                        object4 = null;
                    }
                    int n12 = DownloadMultiListFragment.R0((DownloadMultiListFragment)object2);
                    Object object5 = DownloadMultiListFragment.O0((DownloadMultiListFragment)object2);
                    if (object5 != null && (object5 = ((BaseQuickAdapter)object5).getData()) != null) {
                        n10 = object5.size();
                        n11 = Boxing.d(n10);
                    }
                    object5 = new StringBuilder();
                    String string3 = "selectAllWithSizeGreaterThan30,checkedSize = ";
                    ((StringBuilder)object5).append(string3);
                    ((StringBuilder)object5).append(object4);
                    ((StringBuilder)object5).append(",unableSize = ");
                    ((StringBuilder)object5).append(n12);
                    ((StringBuilder)object5).append(", dataSize = ");
                    ((StringBuilder)object5).append(n11);
                    object4 = ((StringBuilder)object5).toString();
                    n12 = 4;
                    object5 = null;
                    n10 = 0;
                    n11 = null;
                    a$a.v((a$a)object3, string2, (String)object4, false, n12, null);
                    DownloadMultiListFragment.S0((DownloadMultiListFragment)object2);
                    object3 = DownloadMultiListFragment.Q0((DownloadMultiListFragment)object2);
                    if (object3 != null) {
                        boolean bl4;
                        int n13 = DownloadMultiListFragment.P0((DownloadMultiListFragment)object2);
                        n9 = ((CopyOnWriteArrayList)object).size();
                        n10 = DownloadMultiListFragment.R0((DownloadMultiListFragment)object2);
                        object2 = DownloadMultiListFragment.O0((DownloadMultiListFragment)object2);
                        Intrinsics.e(object2);
                        object2 = ((BaseQuickAdapter)object2).getData();
                        int n14 = object2.size();
                        if ((n9 += n10) == n14) {
                            bl4 = true;
                        }
                        object3.k(n13, (List)object, bl4);
                    }
                }
                return Unit.a;
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

