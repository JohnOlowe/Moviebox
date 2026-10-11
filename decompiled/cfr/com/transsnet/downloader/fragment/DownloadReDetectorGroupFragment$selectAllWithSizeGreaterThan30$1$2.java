/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsnet.downloader.adapter.g;
import com.transsnet.downloader.fragment.DownloadReDetectorBaseFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment;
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
import oh.b;

final class DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isSelected;
    final /* synthetic */ Ref$LongRef $totalSize;
    int label;
    final /* synthetic */ DownloadReDetectorGroupFragment this$0;

    DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1$2(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment, boolean bl, Ref$LongRef ref$LongRef, Continuation continuation) {
        this.this$0 = downloadReDetectorGroupFragment;
        this.$isSelected = bl;
        this.$totalSize = ref$LongRef;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadReDetectorGroupFragment downloadReDetectorGroupFragment = this.this$0;
        boolean bl = this.$isSelected;
        Ref$LongRef ref$LongRef = this.$totalSize;
        object = new DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1$2(downloadReDetectorGroupFragment, bl, ref$LongRef, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1$2)object).invokeSuspend(object2);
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
                String string2;
                bl2 = this.$isSelected;
                int n8 = 1;
                int n9 = 0;
                Object object3 = null;
                if (bl2) {
                    object = this.this$0;
                    long l8 = this.$totalSize.element;
                    string2 = b.a(l8, n8);
                    DownloadReDetectorGroupFragment.V0((DownloadReDetectorGroupFragment)object, string2);
                    object = DownloadReDetectorGroupFragment.Q0(this.this$0);
                    if (object != null) {
                        string2 = DownloadReDetectorGroupFragment.P0(this.this$0);
                        object.invoke(string2);
                    }
                } else {
                    object = DownloadReDetectorGroupFragment.Q0(this.this$0);
                    if (object != null) {
                        object.invoke(null);
                    }
                }
                object = DownloadReDetectorGroupFragment.S0(this.this$0);
                string2 = null;
                if (object != null) {
                    object2 = Boxing.a(false);
                    object.invoke(object2);
                }
                if ((object = DownloadReDetectorGroupFragment.R0(this.this$0)) != null && (object = ((g)object).F1()) != null) {
                    object2 = this.this$0;
                    a$a a$a = a.a;
                    String string3 = ((DownloadReDetectorBaseFragment)object2).getTAG();
                    Intrinsics.g(string3, "<get-TAG>(...)");
                    Object object4 = DownloadReDetectorGroupFragment.R0((DownloadReDetectorGroupFragment)object2);
                    if (object4 != null && (object4 = ((g)object4).F1()) != null) {
                        int n10 = ((CopyOnWriteArrayList)object4).size();
                        object4 = Boxing.d(n10);
                    } else {
                        boolean bl3 = false;
                        object4 = null;
                    }
                    int n11 = DownloadReDetectorGroupFragment.T0((DownloadReDetectorGroupFragment)object2);
                    Object object5 = DownloadReDetectorGroupFragment.R0((DownloadReDetectorGroupFragment)object2);
                    if (object5 != null && (object5 = ((BaseQuickAdapter)object5).getData()) != null) {
                        n9 = object5.size();
                        object3 = Boxing.d(n9);
                    }
                    object5 = new StringBuilder();
                    ((StringBuilder)object5).append("selectAllWithSizeGreaterThan30,checkedSize = ");
                    ((StringBuilder)object5).append(object4);
                    ((StringBuilder)object5).append(",unableSize = ");
                    ((StringBuilder)object5).append(n11);
                    ((StringBuilder)object5).append(", dataSize = ");
                    ((StringBuilder)object5).append(object3);
                    object4 = ((StringBuilder)object5).toString();
                    int n12 = 4;
                    n11 = 0;
                    a$a.v(a$a, string3, (String)object4, false, n12, null);
                    DownloadReDetectorGroupFragment.U0((DownloadReDetectorGroupFragment)object2);
                    object3 = DownloadReDetectorGroupFragment.O0((DownloadReDetectorGroupFragment)object2);
                    if (object3 != null) {
                        Boolean bl4;
                        boolean bl5;
                        int n13 = ((CopyOnWriteArrayList)object).size();
                        int n14 = DownloadReDetectorGroupFragment.T0((DownloadReDetectorGroupFragment)object2);
                        object2 = DownloadReDetectorGroupFragment.R0((DownloadReDetectorGroupFragment)object2);
                        Intrinsics.e(object2);
                        object2 = ((BaseQuickAdapter)object2).getData();
                        int n15 = object2.size();
                        if ((n13 += n14) != n15) {
                            bl5 = false;
                            bl4 = null;
                        }
                        bl4 = Boxing.a(bl5);
                        object3.invoke(object, bl4);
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

