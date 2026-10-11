/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IAudioApi$a;
import com.transsnet.downloader.fragment.DownloadingListFragment;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DownloadingListFragment$openAudio$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $item;
    Object L$0;
    int label;
    final /* synthetic */ DownloadingListFragment this$0;

    DownloadingListFragment$openAudio$1(DownloadingListFragment downloadingListFragment, DownloadBean downloadBean, Continuation continuation) {
        this.this$0 = downloadingListFragment;
        this.$item = downloadBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadingListFragment downloadingListFragment = this.this$0;
        DownloadBean downloadBean = this.$item;
        object = new DownloadingListFragment$openAudio$1(downloadingListFragment, downloadBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadingListFragment$openAudio$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadingListFragment$openAudio$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        Object object2;
        Object object3;
        Object object4;
        int n9;
        int n10;
        Object object5;
        DownloadingListFragment$openAudio$1 downloadingListFragment$openAudio$1;
        block28: {
            block26: {
                block27: {
                    int n11;
                    block23: {
                        block24: {
                            block25: {
                                downloadingListFragment$openAudio$1 = this;
                                object5 = IntrinsicsKt.f();
                                n11 = this.label;
                                n10 = 1;
                                n9 = 2;
                                if (n11 == 0) break block23;
                                if (n11 == n10) break block24;
                                if (n11 != n9) break block25;
                                object5 = (AppCompatActivity)this.L$0;
                                ResultKt.b(object);
                                object4 = object;
                                break block26;
                            }
                            object5 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object5;
                        }
                        object3 = (AppCompatActivity)this.L$0;
                        ResultKt.b(object);
                        object4 = object;
                        break block27;
                    }
                    ResultKt.b(object);
                    object3 = this.this$0.getView();
                    if (object3 != null) {
                        object3 = ((View)object3).getContext();
                    } else {
                        n11 = 0;
                        object3 = null;
                    }
                    boolean bl = object3 instanceof AppCompatActivity;
                    if (bl) {
                        object3 = (AppCompatActivity)object3;
                    } else {
                        n11 = 0;
                        object3 = null;
                    }
                    if (object3 == null) {
                        return Unit.a;
                    }
                    object4 = DownloadingListFragment.Q0(downloadingListFragment$openAudio$1.this$0);
                    object2 = downloadingListFragment$openAudio$1.$item;
                    object4.k((DownloadBean)object2);
                    object4 = DownloadingListFragment.P0(downloadingListFragment$openAudio$1.this$0);
                    object2 = downloadingListFragment$openAudio$1.$item.getResourceId();
                    if (object2 == null) {
                        object2 = downloadingListFragment$openAudio$1.$item.getUrl();
                    }
                    downloadingListFragment$openAudio$1.L$0 = object3;
                    downloadingListFragment$openAudio$1.label = n10;
                    if ((object4 = object4.d((String)object2, downloadingListFragment$openAudio$1)) == object5) {
                        return object5;
                    }
                }
                object4 = (AudioBean)object4;
                if (object4 != null) break block28;
                object4 = DownloadingListFragment.P0(downloadingListFragment$openAudio$1.this$0);
                object2 = downloadingListFragment$openAudio$1.$item.getUrl();
                downloadingListFragment$openAudio$1.L$0 = object3;
                downloadingListFragment$openAudio$1.label = n9;
                if ((object4 = object4.c((String)object2, downloadingListFragment$openAudio$1)) == object5) {
                    return object5;
                }
                object5 = object3;
            }
            object4 = (AudioBean)object4;
            object3 = object5;
        }
        if (object4 == null) {
            object2 = downloadingListFragment$openAudio$1.$item.getUrl();
            String string2 = downloadingListFragment$openAudio$1.$item.getCover();
            Long l8 = downloadingListFragment$openAudio$1.$item.getSize();
            String string3 = downloadingListFragment$openAudio$1.$item.getUrl();
            String string4 = downloadingListFragment$openAudio$1.$item.getName();
            String string5 = downloadingListFragment$openAudio$1.$item.getSubjectId();
            String string6 = downloadingListFragment$openAudio$1.$item.getPostId();
            int n12 = downloadingListFragment$openAudio$1.$item.getSe();
            int n13 = downloadingListFragment$openAudio$1.$item.getEp();
            String string7 = downloadingListFragment$openAudio$1.$item.getSubjectName();
            object4 = object5;
            long l9 = 0L;
            Long l10 = Boxing.e(l9);
            int n14 = 106432;
            object5 = new AudioBean((String)object2, string2, l10, l8, string3, string4, null, null, null, null, null, null, null, string6, string5, null, 0, string7, n12, n13, n14, null);
            object4 = downloadingListFragment$openAudio$1.$item.getPostId();
            ((AudioBean)object5).setPostId((String)object4);
            object4 = downloadingListFragment$openAudio$1.$item.getResourceId();
            ((AudioBean)object5).setResourceId((String)object4);
            object4 = downloadingListFragment$openAudio$1.$item.getSubjectId();
            ((AudioBean)object5).setSubjectId((String)object4);
            object4 = downloadingListFragment$openAudio$1.$item.getGroupId();
            ((AudioBean)object5).setGroupId((String)object4);
            object4 = object5;
        }
        object5 = DownloadingListFragment.R0(downloadingListFragment$openAudio$1.this$0);
        object2 = null;
        if (object5 != null && (n8 = object5.f()) == n10) {
            object5 = DownloadingListFragment.R0(downloadingListFragment$openAudio$1.this$0);
            if (object5 != null) {
                n8 = object5.b((AudioBean)object4) ? 1 : 0;
            } else {
                n8 = 0;
                object5 = null;
            }
            if (n8 != 0) {
                object5 = DownloadingListFragment.R0(downloadingListFragment$openAudio$1.this$0);
                if (object5 != null) {
                    object5.pause();
                }
            } else {
                object5 = DownloadingListFragment.R0(downloadingListFragment$openAudio$1.this$0);
                if (object5 != null) {
                    IAudioApi$a.a((IAudioApi)object5, (AudioBean)object4, false, n9, null);
                }
            }
        } else {
            object5 = DownloadingListFragment.R0(downloadingListFragment$openAudio$1.this$0);
            if (object5 != null) {
                IAudioApi$a.a((IAudioApi)object5, (AudioBean)object4, false, n9, null);
            }
        }
        if ((object5 = DownloadingListFragment.S0(downloadingListFragment$openAudio$1.this$0)) != null) {
            WeakReference<Object> weakReference = new WeakReference<Object>(object3);
            object5.a(weakReference, (AudioBean)object4);
        }
        return Unit.a;
    }
}

