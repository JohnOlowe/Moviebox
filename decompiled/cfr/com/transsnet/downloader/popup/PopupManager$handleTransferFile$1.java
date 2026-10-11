/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.popup;

import android.content.Context;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog;
import com.transsnet.downloader.popup.PopupManager;
import com.transsnet.downloader.popup.PopupManager$handleTransferFile$1$1;
import com.transsnet.downloader.popup.PopupManager$handleTransferFile$1$2$2;
import com.transsnet.downloader.popup.PopupManager$handleTransferFile$1$3$1;
import com.transsnet.downloader.popup.PopupManager$handleTransferFile$1$3$2;
import com.transsnet.downloader.popup.PopupManager$handleTransferFile$1$4$1;
import com.transsnet.downloader.popup.PopupManager$handleTransferFile$1$5$1;
import com.transsnet.downloader.popup.m;
import com.transsnet.downloader.popup.n;
import com.transsnet.downloader.popup.o;
import com.transsnet.downloader.popup.p;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;
import my.b;

final class PopupManager$handleTransferFile$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $checkTransferFailed;
    final /* synthetic */ Context $context;
    final /* synthetic */ b $info;
    final /* synthetic */ DownloadReDetectorSaveDialog $loadingDialog;
    final /* synthetic */ Function2 $resultCallback;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ PopupManager this$0;

    PopupManager$handleTransferFile$1(PopupManager popupManager, boolean bl, Context context, b b9, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, Function2 function2, Continuation continuation) {
        this.this$0 = popupManager;
        this.$checkTransferFailed = bl;
        this.$context = context;
        this.$info = b9;
        this.$loadingDialog = downloadReDetectorSaveDialog;
        this.$resultCallback = function2;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(PopupManager popupManager, Function2 function2, b b9, boolean bl, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, boolean bl2) {
        return PopupManager$handleTransferFile$1.l(popupManager, function2, b9, bl, downloadReDetectorSaveDialog, bl2);
    }

    public static /* synthetic */ Unit d(DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, PopupManager popupManager, long l8, long l9) {
        return PopupManager$handleTransferFile$1.k(downloadReDetectorSaveDialog, popupManager, l8, l9);
    }

    public static /* synthetic */ Unit g(Ref$LongRef ref$LongRef, Ref$LongRef ref$LongRef2, PopupManager popupManager, b b9, Function2 function2, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, boolean bl, boolean bl2) {
        return PopupManager$handleTransferFile$1.j(ref$LongRef, ref$LongRef2, popupManager, b9, function2, downloadReDetectorSaveDialog, bl, bl2);
    }

    public static /* synthetic */ Unit h(Map map2, DownloadBean downloadBean, Ref$LongRef ref$LongRef, Ref$LongRef ref$LongRef2, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, long l8, long l9) {
        return PopupManager$handleTransferFile$1.i(map2, downloadBean, ref$LongRef, ref$LongRef2, downloadReDetectorSaveDialog, l8, l9);
    }

    private static final Unit i(Map object, DownloadBean object2, Ref$LongRef ref$LongRef, Ref$LongRef ref$LongRef2, DownloadReDetectorSaveDialog object3, long l8, long l9) {
        boolean bl;
        Long l10 = l8;
        object.put(object2, l10);
        object = ((Iterable)object.values()).iterator();
        l8 = 0L;
        while (bl = object.hasNext()) {
            object2 = (Number)object.next();
            l9 = ((Number)object2).longValue();
            l8 += l9;
        }
        ref$LongRef.element = l8;
        object2 = o0.a(y0.c());
        object3 = object = new PopupManager$handleTransferFile$1$2$2(ref$LongRef, ref$LongRef2, (DownloadReDetectorSaveDialog)object3, null);
        i.d((n0)object2, null, null, (Function2)object, 3, null);
        return Unit.a;
    }

    private static final Unit j(Ref$LongRef object, Ref$LongRef object2, PopupManager popupManager, b b9, Function2 object3, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, boolean bl, boolean bl2) {
        long l8;
        long l9;
        long l10;
        long l11;
        long l12;
        long l13;
        if (bl2 && ((l13 = (l12 = (l11 = ((Ref$LongRef)object).element) - (l10 = ((Ref$LongRef)object2).element)) == 0L ? 0 : (l12 < 0L ? -1 : 1)) >= 0 || (l9 = (l8 = (l10 = Math.abs(l11 - l10)) - (l11 = 102400L)) == 0L ? 0 : (l8 < 0L ? -1 : 1)) < 0)) {
            object = PopupManager.l(popupManager);
            object2 = b9.b();
            ((DownloadBean)object).setRootPath((String)object2);
            object = PopupManager.l(popupManager);
            int n8 = b9.e();
            ((DownloadBean)object).setRootPathType(n8);
            object = new DownloadRefreshEvent("", "", false, false, 12, null);
            object2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            String string2 = DownloadRefreshEvent.class.getName();
            Intrinsics.g(string2, "getName(...)");
            l11 = 0L;
            ((FlowEventBus)object2).postEvent(string2, object, l11);
            object2 = o0.a(y0.c());
            object = new PopupManager$handleTransferFile$1$3$1(popupManager, b9, (Function2)object3, downloadReDetectorSaveDialog, bl, null);
            int n9 = 3;
            bl = false;
            popupManager = null;
            b9 = null;
            object3 = object;
            i.d((n0)object2, null, null, (Function2)object, n9, null);
        } else if (!bl2) {
            object2 = o0.a(y0.c());
            object = new PopupManager$handleTransferFile$1$3$2((Function2)object3, b9, downloadReDetectorSaveDialog, bl, null);
            int n10 = 3;
            bl = false;
            popupManager = null;
            b9 = null;
            object3 = object;
            i.d((n0)object2, null, null, (Function2)object, n10, null);
        }
        return Unit.a;
    }

    private static final Unit k(DownloadReDetectorSaveDialog object, PopupManager popupManager, long l8, long l9) {
        n0 n02 = o0.a(y0.c());
        PopupManager$handleTransferFile$1$4$1 popupManager$handleTransferFile$1$4$1 = new PopupManager$handleTransferFile$1$4$1((DownloadReDetectorSaveDialog)object, l8, popupManager, l9, null);
        object = n02;
        i.d(n02, null, null, popupManager$handleTransferFile$1$4$1, 3, null);
        return Unit.a;
    }

    private static final Unit l(PopupManager object, Function2 function2, b b9, boolean bl, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, boolean bl2) {
        PopupManager$handleTransferFile$1$5$1 popupManager$handleTransferFile$1$5$1;
        Object object2;
        Object object3 = PopupManager.l((PopupManager)object).getSubjectId();
        Object object4 = PopupManager.l((PopupManager)object).getResourceId();
        Object object5 = object2;
        object2 = new DownloadRefreshEvent((String)object3, (String)object4, false, false, 12, null);
        object5 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object3 = DownloadRefreshEvent.class.getName();
        Intrinsics.g(object3, "getName(...)");
        ((FlowEventBus)object5).postEvent((String)object3, object2, 0L);
        object5 = o0.a(y0.c());
        object3 = popupManager$handleTransferFile$1$5$1;
        object4 = function2;
        object2 = downloadReDetectorSaveDialog;
        popupManager$handleTransferFile$1$5$1 = new PopupManager$handleTransferFile$1$5$1(function2, bl2, b9, (PopupManager)object, bl, downloadReDetectorSaveDialog, null);
        object = object5;
        i.d((n0)object5, null, null, popupManager$handleTransferFile$1$5$1, 3, null);
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        PopupManager popupManager = this.this$0;
        boolean bl = this.$checkTransferFailed;
        Context context = this.$context;
        b b9 = this.$info;
        DownloadReDetectorSaveDialog downloadReDetectorSaveDialog = this.$loadingDialog;
        Function2 function2 = this.$resultCallback;
        object = new PopupManager$handleTransferFile$1(popupManager, bl, context, b9, downloadReDetectorSaveDialog, function2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PopupManager$handleTransferFile$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PopupManager$handleTransferFile$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        int n8;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        Object object6;
        Object object7;
        Object object8;
        Object object9;
        Object object10;
        Object object11;
        int n9;
        Object object12;
        int n10;
        int n11;
        Object object13;
        PopupManager$handleTransferFile$1 popupManager$handleTransferFile$1;
        block16: {
            int n12;
            block21: {
                long l8;
                long l9;
                int n13;
                boolean bl;
                long l10;
                block20: {
                    block19: {
                        p p8;
                        int n14;
                        block17: {
                            block18: {
                                block15: {
                                    popupManager$handleTransferFile$1 = this;
                                    object13 = IntrinsicsKt.f();
                                    n11 = this.label;
                                    n10 = 2;
                                    object12 = "resource_save";
                                    n9 = 1;
                                    if (!n11) break block15;
                                    if (n11 != n9) {
                                        if (n11 == n10) {
                                            ResultKt.b(object);
                                            return Unit.a;
                                        }
                                        IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        throw illegalStateException;
                                    }
                                    object11 = (Iterator)this.L$3;
                                    object10 = (Ref$LongRef)this.L$2;
                                    object9 = (Map)this.L$1;
                                    object8 = (Ref$LongRef)this.L$0;
                                    ResultKt.b(object);
                                    object7 = object11;
                                    object6 = object10;
                                    object5 = object9;
                                    object4 = object8;
                                    break block16;
                                }
                                ResultKt.b(object);
                                object11 = PopupManager.l(this.this$0);
                                n11 = ((DownloadBean)object11).getStatus();
                                object9 = ", subjectId = ";
                                n12 = 10;
                                if (n11 != n12) break block17;
                                object11 = a.a;
                                object10 = PopupManager.l(this.this$0).getName();
                                object3 = PopupManager.l(this.this$0).getSubjectId();
                                object2 = new StringBuilder();
                                String string2 = "\u5267\u96c6\u8f6c\u5b58\u64cd\u4f5c, name = ";
                                ((StringBuilder)object2).append(string2);
                                ((StringBuilder)object2).append((String)object10);
                                ((StringBuilder)object2).append((String)object9);
                                ((StringBuilder)object2).append((String)object3);
                                object10 = ((StringBuilder)object2).toString();
                                ((a$a)object11).c((String)object12, (String)object10, n9 != 0);
                                object11 = new Ref$LongRef();
                                object10 = new LinkedHashMap();
                                object9 = new Ref$LongRef();
                                object3 = new ArrayList();
                                n8 = this.$checkTransferFailed;
                                l10 = 0L;
                                if (!n8) break block18;
                                object2 = PopupManager.l(this.this$0).getSeriesList().iterator();
                                break block19;
                            }
                            object2 = PopupManager.l(this.this$0).getSeriesList().iterator();
                            break block20;
                        }
                        object11 = a.a;
                        Object object14 = PopupManager.l(this.this$0).getName();
                        Object object15 = PopupManager.l(this.this$0).getSubjectId();
                        String string3 = PopupManager.l(this.this$0).getResourceId();
                        StringBuilder stringBuilder = new StringBuilder();
                        Object object16 = "\u5355\u8d44\u6e90\u8f6c\u5b58\u64cd\u4f5c, name = ";
                        stringBuilder.append((String)object16);
                        stringBuilder.append((String)object14);
                        stringBuilder.append((String)object9);
                        stringBuilder.append((String)object15);
                        stringBuilder.append(",resourceId = ");
                        stringBuilder.append(string3);
                        object9 = stringBuilder.toString();
                        ((a$a)object11).c((String)object12, (String)object9, n9 != 0);
                        object11 = PopupManager.l(this.this$0);
                        n11 = ((DownloadBean)object11).isTransferFailed();
                        if (n11) {
                            object11 = lj.b.a.e();
                        } else {
                            object11 = PopupManager.l(this.this$0).getRootPath();
                            if (object11 == null) {
                                object11 = PopupManager.l(this.this$0);
                                object9 = lj.b.a.e();
                                ((DownloadBean)object11).setRootPath((String)object9);
                            }
                            object11 = PopupManager.l(popupManager$handleTransferFile$1.this$0).getRootPath();
                            Intrinsics.e(object11);
                        }
                        object15 = object11;
                        object11 = PopupManager.l(popupManager$handleTransferFile$1.this$0);
                        n11 = ((DownloadBean)object11).isTransferFailed();
                        if (n11) {
                            n14 = n9;
                        } else {
                            object11 = PopupManager.l(popupManager$handleTransferFile$1.this$0);
                            n14 = n11 = ((DownloadBean)object11).getRootPathType();
                        }
                        object11 = DownloadUtil.a;
                        object9 = popupManager$handleTransferFile$1.$context;
                        object14 = PopupManager.l(popupManager$handleTransferFile$1.this$0);
                        String string4 = popupManager$handleTransferFile$1.$info.b();
                        object16 = popupManager$handleTransferFile$1.$info;
                        int n15 = ((b)object16).e();
                        Object object17 = popupManager$handleTransferFile$1.$loadingDialog;
                        Object object18 = popupManager$handleTransferFile$1.this$0;
                        o o8 = new o((DownloadReDetectorSaveDialog)object17, (PopupManager)object18);
                        PopupManager popupManager = popupManager$handleTransferFile$1.this$0;
                        object17 = popupManager$handleTransferFile$1.$resultCallback;
                        object18 = popupManager$handleTransferFile$1.$info;
                        boolean bl2 = popupManager$handleTransferFile$1.$checkTransferFailed;
                        Object object19 = object12 = popupManager$handleTransferFile$1.$loadingDialog;
                        object12 = p8;
                        Object object20 = object17;
                        Object object21 = object18;
                        boolean bl3 = bl2;
                        p8 = new p(popupManager, (Function2)object17, (b)object18, bl2, (DownloadReDetectorSaveDialog)object19);
                        bl2 = popupManager$handleTransferFile$1.$checkTransferFailed;
                        popupManager$handleTransferFile$1.label = n10;
                        boolean bl4 = false;
                        Object object22 = object9;
                        boolean bl5 = false;
                        object9 = null;
                        object17 = o8;
                        object18 = p8;
                        PopupManager$handleTransferFile$1 popupManager$handleTransferFile$12 = this;
                        object11 = ((DownloadUtil)object11).J((Context)object22, false, (DownloadBean)object14, (String)object15, n14, string4, n15, o8, p8, bl2, this);
                        if (object11 != object13) return Unit.a;
                        return object13;
                    }
                    while (bl = object2.hasNext()) {
                        object4 = (DownloadBean)object2.next();
                        n13 = ((DownloadBean)object4).getStatus();
                        if (n13 >= n12 || !(n13 = (int)(((DownloadBean)object4).isTransferFailed() ? 1 : 0))) continue;
                        object3.add(object4);
                        l9 = ((Ref$LongRef)object11).element;
                        object4 = ((DownloadBean)object4).getSize();
                        l8 = object4 != null ? (Long)object4 : l10;
                        ((Ref$LongRef)object11).element = l9 += l8;
                    }
                    break block21;
                }
                while (bl = object2.hasNext()) {
                    object4 = (DownloadBean)object2.next();
                    n13 = ((DownloadBean)object4).getStatus();
                    if (n13 >= n12 || !(n13 = (int)(((DownloadBean)object4).isFileExist() ? 1 : 0))) continue;
                    object3.add(object4);
                    l9 = ((Ref$LongRef)object11).element;
                    object4 = ((DownloadBean)object4).getSize();
                    l8 = object4 != null ? (Long)object4 : l10;
                    ((Ref$LongRef)object11).element = l9 += l8;
                }
            }
            if (n12 = object3.isEmpty()) {
                object10 = o0.a(y0.c());
                object11 = popupManager$handleTransferFile$1.$loadingDialog;
                object9 = popupManager$handleTransferFile$1.this$0;
                n12 = popupManager$handleTransferFile$1.$checkTransferFailed ? 1 : 0;
                object3 = new PopupManager$handleTransferFile$1$1((DownloadReDetectorSaveDialog)object11, (PopupManager)object9, n12 != 0, null);
                i.d((n0)object10, null, null, (Function2)object3, 3, null);
                return Unit.a;
            }
            object8 = object3.iterator();
            object4 = object11;
            object5 = object10;
            object6 = object9;
            object7 = object8;
        }
        while ((n11 = (int)(object7.hasNext() ? 1 : 0)) != 0) {
            n n16;
            m m8;
            Object object23 = object11 = object7.next();
            object23 = (DownloadBean)object11;
            object11 = a.a;
            n10 = ((DownloadBean)object23).getEpse();
            boolean bl = ((DownloadBean)object23).isTransferFailed();
            object8 = new StringBuilder();
            object3 = "save video, epse = ";
            ((StringBuilder)object8).append((String)object3);
            ((StringBuilder)object8).append(n10);
            ((StringBuilder)object8).append(",isTransferFailed = ");
            ((StringBuilder)object8).append(bl);
            object10 = ((StringBuilder)object8).toString();
            ((a$a)object11).c((String)object12, (String)object10, n9 != 0);
            n11 = ((DownloadBean)object23).isTransferFailed();
            if (n11) {
                object11 = lj.b.a.e();
            } else {
                object11 = ((DownloadBean)object23).getRootPath();
                if (object11 == null) {
                    object11 = lj.b.a.e();
                    ((DownloadBean)object23).setRootPath((String)object11);
                }
                object11 = ((DownloadBean)object23).getRootPath();
                Intrinsics.e(object11);
            }
            Object object24 = object11;
            Object object25 = DownloadUtil.a;
            Context context = popupManager$handleTransferFile$1.$context;
            n11 = ((DownloadBean)object23).isTransferFailed();
            int n17 = n11 != 0 ? n9 : (n11 = ((DownloadBean)object23).getRootPathType());
            Object object26 = popupManager$handleTransferFile$1.$info.b();
            int n18 = popupManager$handleTransferFile$1.$info.e();
            object2 = popupManager$handleTransferFile$1.$loadingDialog;
            object11 = m8;
            object10 = object5;
            object9 = object23;
            object8 = object6;
            object3 = object4;
            m8 = new m((Map)object5, (DownloadBean)object23, (Ref$LongRef)object6, (Ref$LongRef)object4, (DownloadReDetectorSaveDialog)object2);
            object8 = popupManager$handleTransferFile$1.this$0;
            object3 = popupManager$handleTransferFile$1.$info;
            object2 = popupManager$handleTransferFile$1.$resultCallback;
            object9 = popupManager$handleTransferFile$1.$loadingDialog;
            n10 = popupManager$handleTransferFile$1.$checkTransferFailed;
            object11 = n16;
            object10 = object6;
            Object object27 = object9;
            object9 = object4;
            Context context2 = context;
            Object object28 = object27;
            object27 = object23;
            int n19 = n10;
            n16 = new n((Ref$LongRef)object6, (Ref$LongRef)object4, (PopupManager)object8, (b)object3, (Function2)object2, (DownloadReDetectorSaveDialog)object28, n10 != 0);
            n19 = popupManager$handleTransferFile$1.$checkTransferFailed;
            popupManager$handleTransferFile$1.L$0 = object4;
            popupManager$handleTransferFile$1.L$1 = object5;
            popupManager$handleTransferFile$1.L$2 = object6;
            popupManager$handleTransferFile$1.L$3 = object7;
            popupManager$handleTransferFile$1.label = n9;
            bl = false;
            object9 = null;
            object11 = object25;
            object10 = context2;
            object8 = object23;
            object3 = object24;
            n8 = n17;
            String string5 = object26;
            int n20 = n19;
            n19 = n18;
            object25 = object4;
            object4 = m8;
            Object object29 = object5;
            object5 = n16;
            object26 = object6;
            object24 = object7;
            object7 = this;
            object11 = ((DownloadUtil)object11).J(context2, false, (DownloadBean)object23, (String)object3, n17, string5, n18, m8, n16, n20 != 0, this);
            if (object11 == object13) {
                return object13;
            }
            object7 = object24;
            object4 = object25;
            object5 = object29;
        }
        return Unit.a;
    }
}

