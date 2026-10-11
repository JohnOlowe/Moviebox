/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.bean.StartlDownloadBean;
import com.transsnet.downloader.manager.StartDownloadHelper;
import com.transsnet.downloader.manager.StartDownloadHelper$startDownloadResource$1$2;
import com.transsnet.downloader.manager.StartDownloadHelper$startDownloadResource$1$3;
import com.transsnet.downloader.manager.StartDownloadHelper$startDownloadResource$1$4;
import com.transsnet.downloader.manager.UGCStartDownloadBean;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class StartDownloadHelper$startDownloadResource$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $beanList;
    int label;
    final /* synthetic */ StartDownloadHelper this$0;

    StartDownloadHelper$startDownloadResource$1(List list2, StartDownloadHelper startDownloadHelper, Continuation continuation) {
        this.$beanList = list2;
        this.this$0 = startDownloadHelper;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$beanList;
        StartDownloadHelper startDownloadHelper = this.this$0;
        object = new StartDownloadHelper$startDownloadResource$1(list2, startDownloadHelper, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (StartDownloadHelper$startDownloadResource$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((StartDownloadHelper$startDownloadResource$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block6: {
            int n8;
            Object object2;
            Iterator iterator;
            Object object3;
            Object object4;
            Object object5;
            StartDownloadHelper$startDownloadResource$1 startDownloadHelper$startDownloadResource$1;
            block7: {
                int n9;
                int n10;
                int n11;
                block4: {
                    block5: {
                        startDownloadHelper$startDownloadResource$1 = this;
                        object5 = IntrinsicsKt.f();
                        int n12 = this.label;
                        n11 = 1;
                        if (n12 == 0) break block4;
                        if (n12 != n11) break block5;
                        ResultKt.b(object);
                        break block6;
                    }
                    object5 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object5;
                }
                ResultKt.b(object);
                object4 = new ArrayList();
                object3 = new ArrayList();
                iterator = this.$beanList;
                if (iterator == null || (n10 = (iterator = (Collection)((Object)iterator)).isEmpty() ^ n11) != n11) break block7;
                iterator = this.$beanList;
                StartDownloadHelper startDownloadHelper = this.this$0;
                iterator = iterator.iterator();
                while ((n9 = iterator.hasNext()) != 0) {
                    block9: {
                        int n13;
                        CharSequence charSequence;
                        Object object6;
                        Object object7;
                        CharSequence charSequence2;
                        Object object8;
                        block11: {
                            int n14;
                            Object object9;
                            String string2;
                            boolean bl;
                            block13: {
                                block12: {
                                    block10: {
                                        String string3;
                                        String string4;
                                        block8: {
                                            object8 = (DownloadBean)iterator.next();
                                            bl = ((DownloadBean)object8).getSubtitleStarted();
                                            charSequence2 = ", subjectId = ";
                                            if (bl != n11) break block8;
                                            object7 = a.a;
                                            string2 = StartDownloadHelper.c(startDownloadHelper);
                                            object6 = ((DownloadBean)object8).getName();
                                            charSequence = ((DownloadBean)object8).getSubjectId();
                                            object9 = new StringBuilder();
                                            string4 = "onStartDownload\uff0cis started, do not try again, name =  ";
                                            ((StringBuilder)object9).append(string4);
                                            ((StringBuilder)object9).append((String)object6);
                                            ((StringBuilder)object9).append((String)charSequence2);
                                            ((StringBuilder)object9).append((String)charSequence);
                                            charSequence = ((StringBuilder)object9).toString();
                                            int n15 = 4;
                                            string3 = null;
                                            n14 = 0;
                                            object9 = null;
                                            a$a.v((a$a)object7, string2, (String)charSequence, false, n15, null);
                                            ((DownloadBean)object8).setStartRequested(n11 != 0);
                                            break block9;
                                        }
                                        bl = ((DownloadBean)object8).isUGCVideo();
                                        object7 = ", resourceId = ";
                                        if (!bl) break block10;
                                        object6 = ((DownloadBean)object8).getUgcVideoId();
                                        if (object6 != null && (bl = object6.length()) && (object6 = ((DownloadBean)object8).getResourceId()) != null && (bl = object6.length())) {
                                            charSequence2 = ((DownloadBean)object8).getUgcVideoId();
                                            string2 = ((DownloadBean)object8).getResourceId();
                                            charSequence = ((DownloadBean)object8).getSubtitleIdType();
                                            object6 = new UGCStartDownloadBean((String)charSequence2, string2, (String)charSequence);
                                            ((ArrayList)object4).add(object6);
                                            ((DownloadBean)object8).setStartRequested(n11 != 0);
                                            object9 = a.a;
                                            string4 = StartDownloadHelper.c(startDownloadHelper);
                                            object6 = ((DownloadBean)object8).getName();
                                            charSequence2 = ((DownloadBean)object8).getUgcVideoId();
                                            string2 = ((DownloadBean)object8).getResourceId();
                                            object8 = ((DownloadBean)object8).getSubtitleIdType();
                                            charSequence = new StringBuilder();
                                            ((StringBuilder)charSequence).append("onStartDownload UGC, name = ");
                                            ((StringBuilder)charSequence).append((String)object6);
                                            ((StringBuilder)charSequence).append(", ugcVideoId = ");
                                            ((StringBuilder)charSequence).append((String)charSequence2);
                                            ((StringBuilder)charSequence).append((String)object7);
                                            ((StringBuilder)charSequence).append(string2);
                                            object2 = ", idType = ";
                                            ((StringBuilder)charSequence).append((String)object2);
                                            ((StringBuilder)charSequence).append((String)object8);
                                            string3 = ((StringBuilder)charSequence).toString();
                                            int n16 = 4;
                                            a$a.f((a$a)object9, string4, string3, false, n16, null);
                                        } else {
                                            object2 = a.a;
                                            object6 = StartDownloadHelper.c(startDownloadHelper);
                                            object8 = ((DownloadBean)object8).getName();
                                            charSequence2 = new StringBuilder();
                                            ((StringBuilder)charSequence2).append("onStartDownload fail\uff0c has no ugcVideoId or resourceId, name = ");
                                            ((StringBuilder)charSequence2).append((String)object8);
                                            charSequence2 = ((StringBuilder)charSequence2).toString();
                                            n13 = 4;
                                            charSequence = null;
                                            object7 = null;
                                            object8 = object2;
                                            a$a.f((a$a)object2, (String)object6, (String)charSequence2, false, n13, null);
                                        }
                                        break block9;
                                    }
                                    object2 = ((DownloadBean)object8).getResourceId();
                                    if (object2 == null || (n11 = object2.length()) == 0) break block11;
                                    object2 = ((DownloadBean)object8).getResourceId();
                                    if (object2 == null) break block12;
                                    object6 = null;
                                    charSequence = "http";
                                    n13 = 2;
                                    n11 = StringsKt.c0((CharSequence)object2, charSequence, false, n13, null) ? 1 : 0;
                                    if (n11 != (bl = true)) break block13;
                                    break block11;
                                }
                                bl = true;
                            }
                            string2 = ((DownloadBean)object8).getSubjectId();
                            charSequence = ((DownloadBean)object8).getResourceId();
                            n14 = ((DownloadBean)object8).getEpse();
                            object9 = Boxing.d(n14);
                            object2 = new StartlDownloadBean(string2, (String)charSequence, (Integer)object9);
                            ((ArrayList)object3).add(object2);
                            ((DownloadBean)object8).setStartRequested(bl);
                            a$a a$a = a.a;
                            String string5 = StartDownloadHelper.c(startDownloadHelper);
                            object2 = ((DownloadBean)object8).getName();
                            object6 = ((DownloadBean)object8).getSubjectId();
                            string2 = ((DownloadBean)object8).getResourceId();
                            n9 = ((DownloadBean)object8).getEpse();
                            charSequence = new StringBuilder();
                            object9 = "onStartDownload, name = ";
                            ((StringBuilder)charSequence).append((String)object9);
                            ((StringBuilder)charSequence).append((String)object2);
                            ((StringBuilder)charSequence).append((String)charSequence2);
                            ((StringBuilder)charSequence).append((String)object6);
                            ((StringBuilder)charSequence).append((String)object7);
                            ((StringBuilder)charSequence).append(string2);
                            object2 = ", episode = ";
                            ((StringBuilder)charSequence).append((String)object2);
                            ((StringBuilder)charSequence).append(n9);
                            String string6 = ((StringBuilder)charSequence).toString();
                            int n17 = 4;
                            a$a.f(a$a, string5, string6, false, n17, null);
                            break block9;
                        }
                        object2 = a.a;
                        object6 = StartDownloadHelper.c(startDownloadHelper);
                        object8 = ((DownloadBean)object8).getName();
                        charSequence2 = new StringBuilder();
                        ((StringBuilder)charSequence2).append("onStartDownload fail\uff0c has no resourceId, name = ");
                        ((StringBuilder)charSequence2).append((String)object8);
                        charSequence2 = ((StringBuilder)charSequence2).toString();
                        n13 = 4;
                        charSequence = null;
                        object7 = null;
                        object8 = object2;
                        a$a.f((a$a)object2, (String)object6, (String)charSequence2, false, n13, null);
                    }
                    n11 = 1;
                }
            }
            iterator = startDownloadHelper$startDownloadResource$1.this$0;
            object2 = new StartDownloadHelper$startDownloadResource$1$2((ArrayList)object4, (StartDownloadHelper)((Object)iterator), (ArrayList)object3, null);
            object4 = d.s((Function2)object2);
            object3 = startDownloadHelper$startDownloadResource$1.this$0;
            object2 = new StartDownloadHelper$startDownloadResource$1$3((StartDownloadHelper)object3, null);
            object4 = d.f((b)object4, (Function3)object2);
            object3 = startDownloadHelper$startDownloadResource$1.$beanList;
            object2 = new StartDownloadHelper$startDownloadResource$1$4((List)object3);
            startDownloadHelper$startDownloadResource$1.label = n8 = 1;
            if ((object4 = object4.a((c)object2, startDownloadHelper$startDownloadResource$1)) == object5) {
                return object5;
            }
        }
        return Unit.a;
    }
}

