/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.media.MediaMetadataRetriever;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import java.io.Serializable;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class LocalVideoDetailFragment$localVideoPrepare$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $path;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LocalVideoDetailFragment this$0;

    LocalVideoDetailFragment$localVideoPrepare$1$1(String string2, LocalVideoDetailFragment localVideoDetailFragment, Continuation continuation) {
        this.$path = string2;
        this.this$0 = localVideoDetailFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$path;
        LocalVideoDetailFragment localVideoDetailFragment = this.this$0;
        LocalVideoDetailFragment$localVideoPrepare$1$1 localVideoDetailFragment$localVideoPrepare$1$1 = new LocalVideoDetailFragment$localVideoPrepare$1$1(string2, localVideoDetailFragment, continuation);
        localVideoDetailFragment$localVideoPrepare$1$1.L$0 = object;
        return localVideoDetailFragment$localVideoPrepare$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (LocalVideoDetailFragment$localVideoPrepare$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocalVideoDetailFragment$localVideoPrepare$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        block11: {
            Object object3;
            Ref$LongRef ref$LongRef;
            Ref$IntRef ref$IntRef;
            Serializable serializable;
            Object object4;
            Object object5;
            int n8;
            Object object6;
            LocalVideoDetailFragment$localVideoPrepare$1$1 localVideoDetailFragment$localVideoPrepare$1$1;
            block10: {
                localVideoDetailFragment$localVideoPrepare$1$1 = this;
                object6 = IntrinsicsKt.f();
                int n9 = this.label;
                n8 = 1;
                if (n9 != 0) {
                    if (n9 == n8) {
                        ResultKt.b(object);
                        return Unit.a;
                    }
                    IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw illegalStateException;
                }
                ResultKt.b(object);
                object4 = object5 = this.L$0;
                object4 = (c)object5;
                object2 = new MediaMetadataRetriever();
                serializable = new Ref$IntRef();
                ref$IntRef = new Ref$IntRef();
                ref$LongRef = new Ref$LongRef();
                long l8 = 0L;
                try {
                    object5 = this.$path;
                    LocalVideoDetailFragment localVideoDetailFragment = this.this$0;
                    ((MediaMetadataRetriever)object2).setDataSource((String)object5);
                    n9 = 18;
                    object5 = ((MediaMetadataRetriever)object2).extractMetadata(n9);
                    if (object5 != null && (object5 = StringsKt.v((String)object5)) != null) {
                        n9 = (Integer)object5;
                    } else {
                        n9 = 0;
                        object5 = null;
                    }
                    serializable.element = n9;
                    n9 = 19;
                    object5 = ((MediaMetadataRetriever)object2).extractMetadata(n9);
                    if (object5 != null && (object5 = StringsKt.v((String)object5)) != null) {
                        n9 = (Integer)object5;
                    } else {
                        n9 = 0;
                        object5 = null;
                    }
                    ref$IntRef.element = n9;
                    n9 = 9;
                    object5 = ((MediaMetadataRetriever)object2).extractMetadata(n9);
                    long l9 = object5 != null && (object5 = StringsKt.x((String)object5)) != null ? (Long)object5 : l8;
                    ref$LongRef.element = l9;
                    object5 = a.a;
                    String string2 = LocalVideoDetailFragment.e1(localVideoDetailFragment);
                    int n10 = serializable.element;
                    int n11 = ref$IntRef.element;
                    Object object7 = new StringBuilder();
                    object3 = "play width:";
                    ((StringBuilder)object7).append((String)object3);
                    ((StringBuilder)object7).append(n10);
                    object3 = ",height:";
                    ((StringBuilder)object7).append((String)object3);
                    ((StringBuilder)object7).append(n11);
                    String string3 = ((StringBuilder)object7).toString();
                    int n12 = 4;
                    object7 = object5;
                    a$a.f((a$a)object5, string2, string3, false, n12, null);
                    string2 = LocalVideoDetailFragment.e1(localVideoDetailFragment);
                    long l10 = ref$LongRef.element;
                    object3 = new StringBuilder();
                    String string4 = "play duration:";
                    ((StringBuilder)object3).append(string4);
                    ((StringBuilder)object3).append(l10);
                    string3 = ((StringBuilder)object3).toString();
                    n12 = 4;
                    a$a.f((a$a)object5, string2, string3, false, n12, null);
                    break block10;
                }
                catch (Throwable throwable2) {
                    break block11;
                }
                catch (Exception exception) {}
                exception.printStackTrace();
                serializable.element = 0;
                ref$IntRef.element = 0;
                ref$LongRef.element = l8;
            }
            ((MediaMetadataRetriever)object2).release();
            object3 = Boxing.d(serializable.element);
            int n13 = ref$IntRef.element;
            object2 = Boxing.d(n13);
            long l11 = ref$LongRef.element;
            serializable = Boxing.e(l11);
            object5 = new Triple(object3, object2, serializable);
            localVideoDetailFragment$localVideoPrepare$1$1.label = n8 = 1;
            object5 = object4.emit(object5, localVideoDetailFragment$localVideoPrepare$1$1);
            if (object5 != object6) return Unit.a;
            return object6;
        }
        ((MediaMetadataRetriever)object2).release();
        throw throwable2;
    }
}

