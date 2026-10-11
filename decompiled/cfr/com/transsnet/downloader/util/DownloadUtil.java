/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.c0;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadBean$a;
import com.transsion.baselib.db.download.DownloadException;
import com.transsion.baselib.db.download.DownloadRange;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baseui.R$mipmap;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.ResolutionItem;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.moviedetailapi.bean.Video;
import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.bean.DownloadUrlBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.DownloadEsHelper$a;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p$a;
import com.transsnet.downloader.util.DownloadUtil$initGetPositions$$inlined$sortedBy$1;
import com.transsnet.downloader.util.DownloadUtil$initSetDownloadInfoAndRanges$1;
import com.transsnet.downloader.util.DownloadUtil$transferFile$1;
import com.transsnet.downloader.util.DownloadUtil$transferFileSuccessNext$1;
import com.transsnet.downloader.util.m;
import com.transsnet.downloader.util.n;
import com.transsnet.downloader.util.o;
import com.transsnet.downloader.util.p;
import com.transsnet.downloader.util.q;
import com.transsnet.downloader.util.r;
import com.transsnet.downloader.y;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import k1.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import lj.n0;
import sm.f;

public final class DownloadUtil {
    public static final DownloadUtil a;
    private static final Lazy b;
    private static final Lazy c;
    private static final String[] d;

    static {
        Object object = new DownloadUtil();
        a = object;
        object = new m();
        b = LazyKt.b((Function0)object);
        object = new n();
        c = LazyKt.b((Function0)object);
        d = new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};
    }

    private DownloadUtil() {
    }

    public static /* synthetic */ Object K(DownloadUtil downloadUtil, Context context, boolean bl, DownloadBean downloadBean, String string2, int n8, String string3, int n9, Function2 function2, Function1 function1, boolean bl2, Continuation continuation, int n10, Object object) {
        boolean bl3;
        int n11 = n10;
        int n12 = n10 & 0x80;
        Function2 function22 = n12 != 0 ? null : function2;
        n12 = n11 & 0x100;
        Function1 function12 = n12 != 0 ? null : function1;
        if ((n11 &= 0x200) != 0) {
            n11 = 0;
            bl3 = false;
        } else {
            bl3 = bl2;
        }
        return downloadUtil.J(context, bl, downloadBean, string2, n8, string3, n9, function22, function12, bl3, continuation);
    }

    private static final Unit L(Function2 function2, long l8, long l9) {
        if (function2 != null) {
            Long l10 = l8;
            Long l11 = l9;
            function2.invoke(l10, l11);
        }
        return Unit.a;
    }

    private static final Unit M(Ref$ObjectRef object, String string2) {
        Intrinsics.h(string2, "newPath");
        ((Ref$ObjectRef)object).element = string2;
        object = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\u8f6c\u5b58\u5230\u76f8\u518c newPath = ");
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        ((a$a)object).u("resource_save", string2, true);
        return Unit.a;
    }

    private static final Unit N(Function2 function2, long l8, long l9) {
        if (function2 != null) {
            Long l10 = l8;
            Long l11 = l9;
            function2.invoke(l10, l11);
        }
        return Unit.a;
    }

    private static final Unit O(Ref$ObjectRef object, String string2) {
        Intrinsics.h(string2, "newPath");
        ((Ref$ObjectRef)object).element = string2;
        object = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\u8f6c\u5b58\u5230sdcard newPath = ");
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        ((a$a)object).u("resource_save", string2, true);
        return Unit.a;
    }

    private final Object P(DownloadBean object, boolean bl, Continuation continuation) {
        if (!bl) {
            return Unit.a;
        }
        bl = true;
        ((DownloadBean)object).setTransferFailed(bl);
        object = DownloadEsHelper.m.a().b0((DownloadBean)object, continuation);
        Object object2 = IntrinsicsKt.f();
        if (object == object2) {
            return object;
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object Q(DownloadBean var1_1, String var2_2, String var3_3, int var4_4, String var5_5, int var6_6, String var7_7, boolean var8_8, Continuation var9_9) {
        block20: {
            block22: {
                block21: {
                    block18: {
                        block17: {
                            block19: {
                                var10_10 = var1_1;
                                var11_11 = var2_2;
                                var12_12 = var4_4;
                                var13_13 = var9_9;
                                var14_14 = var9_9 instanceof DownloadUtil$transferFileSuccessNext$1;
                                if (var14_14 == 0) ** GOTO lbl-1000
                                var15_15 = var9_9;
                                var15_15 = (DownloadUtil$transferFileSuccessNext$1)var9_9;
                                var16_16 = var15_15.label;
                                var17_17 = -1 << -1;
                                var18_18 = var16_16 & var17_17;
                                if (var18_18 != 0) {
                                    var15_15.label = var16_16 -= var17_17;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    var15_15 = new DownloadUtil$transferFileSuccessNext$1(this, (Continuation)var13_13);
                                }
                                var19_19 = var15_15;
                                var13_13 = var15_15.result;
                                var20_20 = IntrinsicsKt.f();
                                var14_14 = var15_15.label;
                                var21_21 = 1;
                                if (var14_14 == 0) break block19;
                                if (var14_14 != var21_21) {
                                    var22_23 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw var22_23;
                                }
                                var22_22 = (DownloadBean)var15_15.L$0;
                                ResultKt.b(var13_13);
                                break block20;
                            }
                            ResultKt.b(var13_13);
                            var23_27 = "\uff0c new path = ";
                            var24_28 = " old path = ";
                            var25_29 = "resource_save";
                            if (!var8_8) {
                                var22_26 = lg.a.a;
                                var13_13 = var1_1.getResourceId();
                                var10_10 = var1_1.getPath();
                                var15_15 = new StringBuilder();
                                var26_31 = "save to\u6210\u529f, resourceId:";
                                var15_15.append(var26_31);
                                var15_15.append((String)var13_13);
                                var15_15.append(var24_28);
                                var15_15.append(var11_11);
                                var15_15.append(var23_27);
                                var15_15.append((String)var10_10);
                                var10_10 = var15_15.toString();
                                var27_33 = true;
                                var22_26.u(var25_29, (String)var10_10, var27_33);
                                return Unit.a;
                            }
                            var13_13 = "content";
                            var14_14 = 2;
                            var16_16 = 0;
                            var26_30 = null;
                            var27_32 = StringsKt.W(var11_11, (String)var13_13, false, var14_14, null);
                            if (var27_32 == 0) break block21;
                            try {
                                var22_22 = Utils.a();
                                var13_13 = Uri.parse(var2_2);
                                var22_22 = k1.a.g((Context)var22_22, (Uri)var13_13);
                                if (var22_22 == null) break block17;
                                var12_12 = (int)var22_22.d();
                                var26_30 = Boxing.a((boolean)var12_12);
                            }
                            catch (Throwable var22_24) {
                                break block18;
                            }
                        }
                        var22_22 = lg.a.a;
                        var13_13 = new StringBuilder();
                        var15_15 = "DocumentFile ,\u5220\u9664\u7ed3\u679c = ";
                        var13_13.append((String)var15_15);
                        var13_13.append(var26_30);
                        var13_13 = var13_13.toString();
                        var22_22.u(var25_29, (String)var13_13, (boolean)var21_21);
                        break block22;
                    }
                    var22_24.printStackTrace();
                    break block22;
                }
                var13_13 = new File(var11_11);
                var16_16 = (int)var13_13.exists();
                if (var16_16 != 0) {
                    var26_30 = "getApp(...)";
                    var17_17 = 29;
                    if (var12_12 != var14_14) {
                        var14_14 = 3;
                        if (var12_12 == var14_14 && (var12_12 = Build.VERSION.SDK_INT) >= var17_17) {
                            var22_22 = y.a;
                            var15_15 = Utils.a();
                            Intrinsics.g(var15_15, (String)var26_30);
                            var22_22.d((Context)var15_15, var11_11);
                        }
                    } else {
                        var12_12 = Build.VERSION.SDK_INT;
                        if (var12_12 >= var17_17) {
                            var22_22 = y.a;
                            var15_15 = Utils.a();
                            Intrinsics.g(var15_15, (String)var26_30);
                            var22_22.e((Context)var15_15, var11_11);
                        }
                    }
                    try {
                        var12_12 = (int)var13_13.delete();
                        var13_13 = lg.a.a;
                        var15_15 = new StringBuilder();
                        var26_30 = "\u8f6c\u5b58\u5230\u6210\u529f ,\u5220\u9664\u7ed3\u679c = ";
                        var15_15.append((String)var26_30);
                        var15_15.append((boolean)var12_12);
                        var22_22 = ", videoPath = ";
                        var15_15.append((String)var22_22);
                        var15_15.append(var11_11);
                        var22_22 = var15_15.toString();
                        var13_13.u(var25_29, (String)var22_22, (boolean)var21_21);
                    }
                    catch (Throwable var22_25) {
                        var22_25.printStackTrace();
                    }
                } else {
                    var22_22 = lg.a.a;
                    var13_13 = "\u8f6c\u5b58\u5230\u6210\u529f ,\u6e90\u6587\u4ef6\u4e0d\u5b58\u5728\uff0c\u65e0\u6cd5\u5220\u9664";
                    var22_22.x(var25_29, (String)var13_13, (boolean)var21_21);
                }
            }
            var12_12 = var7_7.length();
            if (var12_12 == 0) {
                var18_18 = 4;
                var12_12 = 0;
                var17_17 = 0;
                var28_34 = null;
                var13_13 = var2_2;
                var15_15 = var3_3;
                var26_30 = var5_5;
                var21_21 = 0;
                var22_22 = StringsKt.Q(var2_2, var3_3, var5_5, false, var18_18, null);
            } else {
                var21_21 = 0;
                var22_22 = var7_7;
            }
            var10_10.setPath((String)var22_22);
            var10_10.setTransferFailed(false);
            var27_32 = var6_6;
            var10_10.setRootPathType(var6_6);
            var13_13 = var5_5;
            var10_10.setRootPath(var5_5);
            var22_22 = lg.a.a;
            var13_13 = var1_1.getResourceId();
            var15_15 = var1_1.getPath();
            var26_30 = new StringBuilder();
            var28_34 = "\u8f6c\u5b58\u5230\u6210\u529f, resourceId:";
            var26_30.append(var28_34);
            var26_30.append((String)var13_13);
            var26_30.append(var24_28);
            var26_30.append(var11_11);
            var26_30.append(var23_27);
            var26_30.append((String)var15_15);
            var13_13 = var26_30.toString();
            var14_14 = 1;
            var22_22.u(var25_29, (String)var13_13, (boolean)var14_14);
            var22_22 = DownloadEsHelper.m.a();
            var19_19.L$0 = var10_10;
            var19_19.label = var14_14;
            var22_22 = var22_22.b0((DownloadBean)var10_10, var19_19);
            if (var22_22 == var20_20) {
                return var20_20;
            }
            var22_22 = var10_10;
        }
        var12_12 = (int)var22_22.isDownloadingPlay();
        if (var12_12 == 0) return Unit.a;
        var22_22 = this.p();
        var22_22.q();
        return Unit.a;
    }

    public static /* synthetic */ Unit a(Ref$ObjectRef ref$ObjectRef, String string2) {
        return DownloadUtil.O(ref$ObjectRef, string2);
    }

    public static /* synthetic */ n0 b() {
        return DownloadUtil.n();
    }

    public static /* synthetic */ g c() {
        return DownloadUtil.m();
    }

    public static /* synthetic */ Unit d(Function2 function2, long l8, long l9) {
        return DownloadUtil.L(function2, l8, l9);
    }

    public static /* synthetic */ Unit e(Ref$ObjectRef ref$ObjectRef, String string2) {
        return DownloadUtil.M(ref$ObjectRef, string2);
    }

    public static /* synthetic */ Unit f(Function2 function2, long l8, long l9) {
        return DownloadUtil.N(function2, l8, l9);
    }

    public static final /* synthetic */ n0 g(DownloadUtil downloadUtil) {
        return downloadUtil.q();
    }

    public static final /* synthetic */ Object h(DownloadUtil downloadUtil, DownloadBean downloadBean, String string2, String string3, int n8, String string4, int n9, String string5, boolean bl, Continuation continuation) {
        return downloadUtil.Q(downloadBean, string2, string3, n8, string4, n9, string5, bl, continuation);
    }

    private static final g m() {
        p$a p$a = com.transsnet.downloader.manager.p.a;
        Application application = Utils.a();
        return p$a.a(application);
    }

    private static final n0 n() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).q1();
    }

    private final g p() {
        return (g)b.getValue();
    }

    private final n0 q() {
        return (n0)c.getValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final File u(String string2) {
        try {
            int n8;
            Object object = new File(string2);
            File file = ((File)object).getParentFile();
            int n9 = 1;
            if ((file == null || (n8 = file.exists()) != n9) && file != null) {
                file.mkdirs();
            }
            String string3 = FilesKt.x((File)object);
            String string4 = FilesKt.w((File)object);
            object = ((File)object).getName();
            Object object2 = new File(file, (String)object);
            while (true) {
                boolean bl;
                if (!(bl = ((File)object2).exists())) {
                    return object2;
                }
                object = new StringBuilder();
                ((StringBuilder)object).append(string3);
                object2 = "_";
                ((StringBuilder)object).append((String)object2);
                ((StringBuilder)object).append(n9);
                object2 = ".";
                ((StringBuilder)object).append((String)object2);
                ((StringBuilder)object).append(string4);
                object = ((StringBuilder)object).toString();
                object2 = new File(file, (String)object);
                ++n9;
            }
        }
        catch (Throwable throwable) {
            return new File(string2);
        }
    }

    public static /* synthetic */ List y(DownloadUtil downloadUtil, DownloadListBean downloadListBean, Subject subject, String string2, String string3, String string4, String string5, String string6, List list2, int n8, Object object) {
        int n9 = n8;
        int n10 = n8 & 4;
        String string7 = n10 != 0 ? null : string2;
        n10 = n9 & 8;
        String string8 = n10 != 0 ? null : string3;
        n10 = n9 & 0x10;
        String string9 = n10 != 0 ? null : string4;
        n10 = n9 & 0x20;
        String string10 = n10 != 0 ? null : string5;
        n10 = n9 & 0x40;
        String string11 = n10 != 0 ? null : string6;
        List list3 = (n9 &= 0x80) != 0 ? null : list2;
        return downloadUtil.x(downloadListBean, subject, string7, string8, string9, string10, string11, list3);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final DownloadBean z(DownloadListBean downloadListBean, Subject subject, DownloadItem downloadItem, String string2, String string3, String string4, String string5, String string6) {
        int n8;
        Object object;
        Object object2 = downloadItem.getUrl();
        String string7 = "";
        Object object3 = object2 == null ? string7 : object2;
        object2 = downloadItem.getResourceId();
        Object object4 = object2 == null ? string7 : object2;
        object2 = downloadItem.getName();
        Object object5 = object2 == null ? string7 : object2;
        object2 = downloadListBean.getCover();
        Object object6 = object2 != null && (object2 = ((Cover)object2).getUrl()) != null ? object2 : string7;
        Long l8 = downloadItem.getSize();
        char c9 = (char)-1;
        long l9 = 0L;
        long l10 = 0L;
        long l11 = 0L;
        long l12 = 0L;
        long l13 = 0L;
        long l14 = 0L;
        long l15 = 0L;
        int n9 = -32;
        int n10 = -1;
        object2 = object;
        DownloadBean downloadBean = object;
        object = object6;
        ((DownloadBean)object2)((String)object3, (String)object4, (String)object5, (String)object6, l8, null, null, null, null, null, l9, 0, 0, 0, l10, l11, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, l12, 0, 0, null, null, l13, null, null, l14, 0, l15, null, 0, null, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, n9, n10, c9, null);
        if (subject == null || (object2 = subject.getGenre()) == null) {
            object2 = downloadListBean.getGenre();
        }
        object3 = downloadBean;
        downloadBean.setGenre((String)object2);
        long l16 = System.currentTimeMillis();
        downloadBean.setCreateAt(l16);
        int n11 = 0;
        object2 = null;
        if (subject == null || (object4 = subject.getCover()) == null || (object4 = ((Cover)object4).getThumbnail()) == null) {
            object4 = downloadListBean.getCover();
            if (object4 != null) {
                object4 = ((Cover)object4).getThumbnail();
            } else {
                n8 = 0;
                object4 = null;
            }
            if (object4 == null) {
                object4 = string7;
            }
        }
        ((DownloadBean)object3).setThumbnail((String)object4);
        if (subject == null || (object4 = subject.getGenre()) == null) {
            object4 = downloadListBean.getReleaseDate();
        }
        ((DownloadBean)object3).setReleaseDate((String)object4);
        if (subject == null || (object4 = subject.getCountryName()) == null) {
            object4 = downloadListBean.getCountryName();
        }
        ((DownloadBean)object3).setCountryName((String)object4);
        if (subject != null) {
            object4 = subject.getRestrictLevel();
        } else {
            n8 = 0;
            object4 = null;
        }
        ((DownloadBean)object3).setRestrictLevel((String)object4);
        if (subject != null) {
            object4 = subject.getImdbRate();
        } else {
            n8 = 0;
            object4 = null;
        }
        ((DownloadBean)object3).setImdbRate((String)object4);
        if (subject != null) {
            object4 = subject.getSeNum();
        } else {
            n8 = 0;
            object4 = null;
        }
        ((DownloadBean)object3).setSeNum((Integer)object4);
        if (subject != null) {
            object4 = subject.getSubtitles();
        } else {
            n8 = 0;
            object4 = null;
        }
        ((DownloadBean)object3).setSubtitles((String)object4);
        object4 = downloadItem.getDuration();
        ((DownloadBean)object3).setDuration((Long)object4);
        object4 = downloadListBean.getCover();
        if (object4 != null) {
            object4 = ((Cover)object4).getAverageHueLight();
        } else {
            n8 = 0;
            object4 = null;
        }
        ((DownloadBean)object3).setAverageHueLight((String)object4);
        object4 = downloadItem.getUploadBy();
        if (object4 == null) {
            object4 = string7;
        }
        ((DownloadBean)object3).setUploadBy((String)object4);
        object4 = downloadItem.getPostId();
        ((DownloadBean)object3).setPostId((String)object4);
        object4 = downloadItem.getEpse();
        int n12 = 0;
        object5 = null;
        if (object4 != null) {
            n8 = (Integer)object4;
        } else {
            n8 = 0;
            object4 = null;
        }
        ((DownloadBean)object3).setEpse(n8);
        n8 = downloadItem.getEp();
        ((DownloadBean)object3).setEp(n8);
        n8 = downloadItem.getSe();
        ((DownloadBean)object3).setSe(n8);
        object4 = downloadItem.getResolution();
        if (object4 != null) {
            n12 = (Integer)object4;
        }
        ((DownloadBean)object3).setResolution(n12);
        object4 = downloadListBean.getSubjectId();
        ((DownloadBean)object3).setSubjectId((String)object4);
        object4 = string2 == null ? downloadListBean.getGroupId() : string2;
        ((DownloadBean)object3).setGroupId((String)object4);
        object4 = string6 != null && (n8 = string6.length()) != 0 ? string6 : downloadListBean.getTitle();
        ((DownloadBean)object3).setSubjectName((String)object4);
        object4 = string3;
        ((DownloadBean)object3).setPageFrom(string3);
        object4 = string4;
        ((DownloadBean)object3).setLastPageFrom(string4);
        object4 = string5;
        ((DownloadBean)object3).setOps(string5);
        object4 = downloadItem.getSourceUrl();
        if (object4 == null) {
            object4 = string7;
        }
        ((DownloadBean)object3).setSourceUrl((String)object4);
        object4 = downloadItem.getRequireMemberType();
        ((DownloadBean)object3).setRequireMemberType((Integer)object4);
        object4 = DownloadBean.Companion;
        object5 = downloadListBean.getSubjectType();
        n8 = ((DownloadBean$a)object4).c((Integer)object5);
        ((DownloadBean)object3).setType(n8);
        n8 = downloadListBean.getSubjectType();
        ((DownloadBean)object3).setSubjectType(n8);
        object4 = downloadListBean.getDurationSeconds();
        ((DownloadBean)object3).setSubjectDurationSeconds((Integer)object4);
        object4 = downloadListBean.getTotalEpisode();
        n12 = 1;
        n8 = object4 != null ? (Integer)object4 : n12;
        ((DownloadBean)object3).setTotalEpisode(n8);
        object4 = downloadListBean.getItems();
        if (object4 != null) {
            n11 = object4.size();
            object2 = n11;
        }
        Intrinsics.e(object2);
        n11 = (Integer)object2;
        n8 = ((DownloadBean)object3).getTotalEpisode();
        if (n11 > n8) {
            ((DownloadBean)object3).setMultiresolution(n12);
        }
        return object3;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Pair A(List object, int n8, int n9) {
        int n10;
        Intrinsics.h(object, "seasons");
        object = (Iterable)object;
        DownloadUtil$initGetPositions$$inlined$sortedBy$1 downloadUtil$initGetPositions$$inlined$sortedBy$1 = new DownloadUtil$initGetPositions$$inlined$sortedBy$1();
        CollectionsKt.I0((Iterable)object, downloadUtil$initGetPositions$$inlined$sortedBy$1);
        object = object.iterator();
        int n11 = 0;
        downloadUtil$initGetPositions$$inlined$sortedBy$1 = null;
        int n12 = 0;
        while (true) {
            Object object2;
            int n13;
            Object object3;
            int n14;
            Object object4;
            int n15 = object.hasNext();
            n10 = 1;
            if (n15 == 0) break;
            ResourcesSeason resourcesSeason = (ResourcesSeason)object.next();
            String string2 = " ";
            String string3 = "DownloadRes";
            Object object5 = null;
            if (n9 == 0) {
                Object object6;
                object4 = resourcesSeason.getResolutions();
                if (object4 == null) continue;
                n14 = (object4 = ((Iterable)object4).iterator()).hasNext();
                if (n14 != 0) {
                    object5 = object4.next();
                    n14 = object4.hasNext();
                    if (n14 != 0) {
                        object3 = object5;
                        object3 = object5;
                        n14 = ((ResolutionItem)object3).getEpNum();
                        do {
                            object6 = object2 = object4.next();
                            object6 = (ResolutionItem)object2;
                            int n16 = ((ResolutionItem)object6).getEpNum();
                            if (n14 >= n16) continue;
                            object5 = object2;
                            n14 = n16;
                        } while ((n13 = (int)(object4.hasNext() ? 1 : 0)) != 0);
                    }
                }
                if ((object5 = (ResolutionItem)object5) == null) continue;
                object4 = lg.a.a;
                n14 = ((ResolutionItem)object5).getEpNum();
                object2 = new StringBuilder();
                object6 = "initGetPositions,\u5206\u8fa8\u73870  it.epNum:";
                ((StringBuilder)object2).append((String)object6);
                ((StringBuilder)object2).append(n14);
                ((StringBuilder)object2).append(string2);
                string2 = ((StringBuilder)object2).toString();
                ((a$a)object4).c(string3, string2, n10 != 0);
                n10 = resourcesSeason.getSe();
                if (n10 < n8) {
                    n10 = ((ResolutionItem)object5).getEpNum();
                    n11 += n10;
                }
                if ((n15 = resourcesSeason.getSe()) > n8) continue;
                n15 = ((ResolutionItem)object5).getEpNum();
            } else {
                object4 = resourcesSeason.getResolutions();
                if (object4 == null) continue;
                object4 = ((Iterable)object4).iterator();
                while ((n14 = object4.hasNext()) != 0) {
                    object2 = object3 = object4.next();
                    object2 = (ResolutionItem)object3;
                    n13 = ((ResolutionItem)object2).getResolution();
                    if (n13 != n9) continue;
                    object5 = object3;
                    break;
                }
                if ((object5 = (ResolutionItem)object5) == null) continue;
                object4 = lg.a.a;
                object3 = new StringBuilder();
                object2 = "initGetPositions,\u5206\u8fa8\u73870  resolution:";
                ((StringBuilder)object3).append((String)object2);
                ((StringBuilder)object3).append(n9);
                ((StringBuilder)object3).append(string2);
                string2 = ((StringBuilder)object3).toString();
                ((a$a)object4).c(string3, string2, n10 != 0);
                n10 = resourcesSeason.getSe();
                if (n10 < n8) {
                    n10 = ((ResolutionItem)object5).getEpNum();
                    n11 += n10;
                }
                if ((n15 = resourcesSeason.getSe()) > n8) continue;
                n15 = ((ResolutionItem)object5).getEpNum();
            }
            n12 += n15;
        }
        if (n12 < (n11 += n10)) {
            n12 = n11;
        }
        Integer n17 = n12;
        Integer n18 = n11;
        return new Pair(n17, n18);
    }

    public final void B(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "bean");
        List list2 = downloadBean.getDownloadRanges();
        boolean bl = list2.isEmpty();
        if (bl) {
            kotlinx.coroutines.n0 n02 = o0.a(y0.b());
            bl = false;
            list2 = null;
            DownloadUtil$initSetDownloadInfoAndRanges$1 downloadUtil$initSetDownloadInfoAndRanges$1 = new DownloadUtil$initSetDownloadInfoAndRanges$1(downloadBean, null);
            int n8 = 3;
            i.d(n02, null, null, downloadUtil$initSetDownloadInfoAndRanges$1, n8, null);
        }
    }

    public final boolean C(DownloadBean object) {
        Object object2 = "data";
        Intrinsics.h(object, (String)object2);
        boolean bl = ((DownloadBean)object).isSeriesCollection();
        boolean bl2 = true;
        if (!bl) {
            return bl2;
        }
        object = ((Iterable)((DownloadBean)object).getSeriesList()).iterator();
        while (bl = object.hasNext()) {
            object2 = (DownloadBean)object.next();
            bl = ((DownloadBean)object2).isCheck();
            if (bl) continue;
            bl = false;
            object2 = null;
            bl2 = false;
        }
        return bl2;
    }

    public final boolean D() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        if (n8 <= n9) {
            String[] stringArray = "android.permission.WRITE_EXTERNAL_STORAGE";
            stringArray = new String[]{stringArray};
            try {
                n8 = PermissionUtils.s(stringArray);
            }
            catch (Throwable throwable) {
                n8 = 0;
                stringArray = null;
            }
        } else {
            n8 = 1;
        }
        return n8 != 0;
    }

    public final boolean E(DownloadBean downloadBean) {
        Object object = "bean";
        Intrinsics.h(downloadBean, (String)object);
        int n8 = downloadBean.isVideo();
        Integer n9 = 0;
        if (n8 != 0 && (object = downloadBean.getSubjectId()) != null && (n8 = object.length()) != 0 && (object = downloadBean.getResourceId()) != null && (n8 = object.length()) != 0) {
            int n10;
            int n11;
            int n12;
            object = f.c.a();
            Object object2 = "download_error_opt_off";
            if ((object = ((f)object).c((String)object2, false)) == null || (object = ((ConfigBean)object).getValue()) == null) {
                object = n9;
            }
            if ((object2 = downloadBean.getException()) != null && (n12 = ((DownloadException)object2).getCode()) == (n11 = downloadBean.getPreErrorCode()) && (n8 = (int)(Intrinsics.c(object, n9) ? 1 : 0)) != 0) {
                return false;
            }
            n8 = downloadBean.isCNDError() ? 1 : 0;
            if ((n8 != 0 || (n8 = (int)(downloadBean.is4xxError() ? 1 : 0)) != 0) && (n10 = downloadBean.getRequestNewSourceCount()) < (n8 = 5)) {
                return true;
            }
        }
        return false;
    }

    public final boolean F(Fragment fragment) {
        Intrinsics.h(fragment, "fragment");
        String[] stringArray = d;
        int n8 = stringArray.length;
        boolean bl = false;
        for (int i8 = 0; i8 < n8; ++i8) {
            String string2 = stringArray[i8];
            boolean bl2 = fragment.shouldShowRequestPermissionRationale(string2);
            if (bl2) continue;
            bl = true;
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final DownloadBean G(PostSubjectItem postSubjectItem) {
        String string2;
        long l8;
        int n8;
        Object object;
        int n9;
        Object object2 = postSubjectItem;
        Intrinsics.h(postSubjectItem, "item");
        Object object3 = postSubjectItem.getMedia();
        int n10 = 0;
        Object object4 = null;
        if (object3 != null) {
            object3 = ((Media)object3).getMediaType();
        } else {
            n9 = 0;
            object3 = null;
        }
        String string3 = MediaType.VIDEO.getValue();
        n9 = Intrinsics.c(object3, string3);
        if (n9 == 0) {
            object3 = postSubjectItem.getMedia();
            if (object3 != null) {
                object3 = ((Media)object3).getMediaType();
            } else {
                n9 = 0;
                object3 = null;
            }
            string3 = "VIDEO";
            n9 = Intrinsics.c(object3, string3);
            if (n9 == 0) {
                return null;
            }
        }
        if ((object3 = postSubjectItem.getMedia()) != null && (object3 = ((Media)object3).getVideo()) != null) {
            object3 = (Video)CollectionsKt.k0((List)object3);
        } else {
            n9 = 0;
            object3 = null;
        }
        String string4 = object3 != null ? (string3 = ((Video)object3).getUrl()) : null;
        if (string4 == null) return object4;
        int n11 = string4.length();
        if (n11 == 0) {
            return object4;
        }
        string3 = postSubjectItem.getTitle();
        string3 = string3 != null && (n11 = string3.length()) != 0 ? postSubjectItem.getTitle() : ((string3 = postSubjectItem.getContent()) != null && (n11 = string3.length()) != 0 ? postSubjectItem.getContent() : "");
        String string5 = string3;
        string3 = postSubjectItem.getPostId();
        if (string3 == null) {
            n11 = string4.hashCode();
            string3 = String.valueOf(n11);
        }
        String string6 = string3;
        n11 = 0;
        string3 = null;
        String string7 = ((PostSubjectItem)object2).getCoverUrl(false);
        long l9 = 0L;
        if (object3 != null && (object = ((Video)object3).getSize()) != null) {
            n8 = (Integer)object;
            l8 = n8;
        } else {
            l8 = l9;
        }
        String string8 = postSubjectItem.getPostId();
        if (object3 != null && (object = ((Video)object3).getDuration()) != null) {
            n8 = (Integer)object;
            l9 = n8;
        }
        long l10 = 1000L * l9;
        object = postSubjectItem.getSubject();
        Object object5 = object != null ? (object = ((Subject)object).getSubjectId()) : null;
        object = postSubjectItem.getSubject();
        Object object6 = object != null ? (object = ((Subject)object).getTitle()) : null;
        object = postSubjectItem.getUser();
        if (object != null) {
            object4 = ((User)object).getNickname();
        }
        String string9 = object4;
        int n12 = object3 != null && (object4 = ((Video)object3).getWidth()) != null ? (n10 = ((Integer)object4).intValue()) : 0;
        int n13 = object3 != null && (object4 = ((Video)object3).getHeight()) != null ? (n10 = ((Integer)object4).intValue()) : 0;
        if (object3 != null && (object3 = ((Video)object3).getHeight()) != null) {
            n9 = (Integer)object3;
        } else {
            n9 = 0;
            object3 = null;
        }
        String string10 = postSubjectItem.getOps();
        n10 = 1;
        String string11 = ((PostSubjectItem)object2).getCoverUrl(n10 != 0);
        long l11 = System.currentTimeMillis();
        long l12 = System.currentTimeMillis();
        String string12 = UUID.randomUUID().toString();
        object = string2;
        Long l13 = l8;
        Long l14 = l10;
        Long l15 = l12;
        char c9 = (char)-1;
        long l16 = 0L;
        int n14 = 9;
        long l17 = 0L;
        long l18 = 0L;
        int n15 = 1;
        long l19 = 0L;
        long l20 = 0L;
        long l21 = 0L;
        int n16 = 1;
        int n17 = -1234219968;
        int n18 = -2166854;
        String string13 = "";
        object4 = string2;
        string2 = string8;
        ((DownloadBean)object)(string4, string6, string5, string7, l13, string8, null, string13, l14, l15, l16, 0, 0, n14, l17, l11, 0, 0, 0, 0, n9, 0, 0, n12, n13, 0, 0, (String)object5, null, null, (String)object6, l18, n15, 0, string9, null, l19, null, string12, l20, 0, l21, null, 0, string11, null, false, false, n16, null, null, null, null, string10, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, n17, n18, c9, null);
        try {
            object2 = com.blankj.utilcode.util.o.j(postSubjectItem);
            ((DownloadBean)object).setOriginData((String)object2);
            return object4;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return object4;
    }

    public final void H(DownloadBean object) {
        boolean bl;
        String string2 = "bean";
        Intrinsics.h(object, string2);
        long l8 = 0L;
        ((DownloadBean)object).setProgress(l8);
        object = ((Iterable)((DownloadBean)object).getDownloadRanges()).iterator();
        while (bl = object.hasNext()) {
            DownloadRange downloadRange = (DownloadRange)object.next();
            downloadRange.setProgress(l8);
        }
    }

    public final void I(boolean bl, DownloadBean object) {
        Object object2 = "data";
        Intrinsics.h(object, (String)object2);
        boolean bl2 = ((DownloadBean)object).isSeriesCollection();
        if (!bl2) {
            return;
        }
        ((DownloadBean)object).setSeriesAllCheck(bl);
        object = ((Iterable)((DownloadBean)object).getSeriesList()).iterator();
        while (bl2 = object.hasNext()) {
            object2 = (DownloadBean)object.next();
            ((DownloadBean)object2).setCheck(bl);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object J(Context var1_1, boolean var2_2, DownloadBean var3_3, String var4_4, int var5_5, String var6_6, int var7_7, Function2 var8_8, Function1 var9_9, boolean var10_10, Continuation var11_11) {
        block27: {
            block17: {
                block23: {
                    block30: {
                        block24: {
                            block28: {
                                block25: {
                                    block29: {
                                        block26: {
                                            block18: {
                                                block19: {
                                                    block20: {
                                                        block21: {
                                                            block22: {
                                                                var12_12 = this;
                                                                var13_13 = var2_2;
                                                                var14_14 = var3_3;
                                                                var15_15 = var4_4;
                                                                var16_16 = var5_5;
                                                                var17_17 = var6_6;
                                                                var18_18 = var7_7;
                                                                var19_19 = var8_8;
                                                                var20_20 = var9_9;
                                                                var21_21 = var11_11;
                                                                var22_22 = var11_11 instanceof DownloadUtil$transferFile$1;
                                                                if (var22_22 != 0) {
                                                                    var23_23 = var11_11;
                                                                    var23_23 = (DownloadUtil$transferFile$1)var11_11;
                                                                    var24_24 = var23_23.label;
                                                                    var25_25 = -1 << -1;
                                                                    var26_26 = var24_24 & var25_25;
                                                                    if (var26_26 != 0) {
                                                                        var23_23.label = var24_24 -= var25_25;
lbl20:
                                                                        // 2 sources

                                                                        while (true) {
                                                                            continue;
                                                                            break;
                                                                        }
                                                                    }
                                                                }
                                                                var23_23 = new DownloadUtil$transferFile$1((DownloadUtil)var12_12, (Continuation)var21_21);
                                                                ** while (true)
                                                                var27_27 = var23_23;
                                                                var21_21 = var23_23.result;
                                                                var28_28 = IntrinsicsKt.f();
                                                                var22_22 = var23_23.label;
                                                                var24_24 = 2;
                                                                var29_29 /* !! */  = "resource_save";
                                                                var25_25 = 1;
                                                                if (var22_22 == 0) break block18;
                                                                if (var22_22 == var25_25) break block19;
                                                                if (var22_22 == var24_24) break block20;
                                                                var13_13 = 3;
                                                                if (var22_22 == var13_13) break block21;
                                                                var13_13 = 4;
                                                                if (var22_22 != var13_13) break block22;
                                                                var30_30 = (String)var23_23.L$1;
                                                                var14_14 = (Function1)var23_23.L$0;
                                                                ResultKt.b(var21_21);
                                                                var20_20 = var30_30;
                                                                var30_30 = var12_12;
                                                                var12_12 = var14_14;
                                                                var14_14 = var29_29 /* !! */ ;
                                                                break block23;
                                                            }
                                                            var30_31 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                            throw var30_31;
                                                        }
                                                        var30_32 /* !! */  = (Function1)var23_23.L$0;
                                                        ResultKt.b(var21_21);
                                                        var12_12 = var30_32 /* !! */ ;
                                                        break block24;
                                                    }
                                                    var30_32 /* !! */  = (String)var23_23.L$1;
                                                    var14_14 = (Function1)var23_23.L$0;
                                                    ResultKt.b(var21_21);
                                                    var20_20 = var14_14;
                                                    var14_14 = var29_29 /* !! */ ;
                                                    break block25;
                                                }
                                                var30_32 /* !! */  = (Function1)var23_23.L$0;
                                                ResultKt.b(var21_21);
                                                var20_20 = var30_32 /* !! */ ;
                                                break block26;
                                            }
                                            ResultKt.b(var21_21);
                                            var21_21 = var3_3.getPath();
                                            if (var21_21 == null || (var21_21 = var3_3.getRootPath()) == null) break block27;
                                            var31_34 = var3_3.getPath();
                                            Intrinsics.e(var31_34);
                                            if (var13_13 != 0) {
                                                var21_21 = "\u4e0b\u8f7d\u5b8c\u6210";
lbl74:
                                                // 2 sources

                                                while (true) {
                                                    continue;
                                                    break;
                                                }
                                            }
                                            var21_21 = "\u4e0b\u8f7d\u76ee\u5f55\u8f6c\u5b58";
                                            ** while (true)
                                            var23_23 = var21_21;
                                            var21_21 = ", targetRootPath = ";
                                            var32_35 = " targetRootPathType:";
                                            var33_36 = var28_28;
                                            var28_28 = ", beforeRootPath = ";
                                            var30_32 /* !! */  = " \uff0c\u8f6c\u5b58\u5230\u76f8\u518c \u6210\u529f beforeRootPathType:";
                                            var34_37 = "";
                                            var35_38 = var32_35;
                                            var24_24 = 2;
                                            if (var18_18 == var24_24) break block28;
                                            var11_11 = var29_29 /* !! */ ;
                                            var26_26 = 3;
                                            if (var18_18 != var26_26) lbl-1000:
                                            // 2 sources

                                            {
                                                while (true) {
                                                    var30_32 /* !! */  = var12_12;
                                                    break block17;
                                                    break;
                                                }
                                            }
                                            var29_29 /* !! */  = new Ref$ObjectRef();
                                            var29_29 /* !! */ .element = var34_37;
                                            var34_37 = y.a;
                                            var14_14 = new o((Function2)var19_19);
                                            var36_39 = var19_19 = new p((Ref$ObjectRef)var29_29 /* !! */ );
                                            var19_19 = var34_37;
                                            var34_37 = var21_21;
                                            var21_21 = var1_1;
                                            var12_12 = var23_23;
                                            var23_23 = var31_34;
                                            var20_20 = var32_35;
                                            var32_35 = var4_4;
                                            var35_38 = var27_27;
                                            var27_27 = var34_37;
                                            var34_37 = var14_14;
                                            var14_14 = var11_11;
                                            var37_41 = var29_29 /* !! */ ;
                                            var29_29 /* !! */  = var36_39;
                                            var38_42 = var19_19.i(var1_1, var31_34, var4_4, (Function2)var34_37, (Function1)var36_39);
                                            if (var38_42) {
                                                var19_19 = lg.a.a;
                                                var21_21 = new StringBuilder();
                                                var21_21.append((String)var12_12);
                                                var21_21.append((String)var30_32 /* !! */ );
                                                var21_21.append(var16_16);
                                                var21_21.append((String)var28_28);
                                                var21_21.append((String)var15_15);
                                                var21_21.append((String)var20_20);
                                                var21_21.append(var18_18);
                                                var21_21.append((String)var27_27);
                                                var21_21.append(var17_17);
                                                var30_32 /* !! */  = var21_21.toString();
                                                var30_32 /* !! */  = new String[]{var30_32 /* !! */ };
                                                var39_44 = 1;
                                                var19_19.p((String)var11_11, var30_32 /* !! */ , (boolean)var39_44);
                                                var30_32 /* !! */  = var37_41;
                                                var29_29 /* !! */  = var30_32 /* !! */  = var37_41.element;
                                                var29_29 /* !! */  = (String)var30_32 /* !! */ ;
                                                var20_20 = var9_9;
                                                var27_27 = var35_38;
                                                var35_38.L$0 = var9_9;
                                                var35_38.label = var39_44;
                                                var30_32 /* !! */  = this;
                                                var14_14 = var3_3;
                                                var19_19 = var31_34;
                                                var21_21 = var4_4;
                                                var22_22 = var5_5;
                                                var32_35 = var6_6;
                                                var25_25 = var7_7;
                                                var15_15 = var35_38;
                                                var30_32 /* !! */  = this.Q(var3_3, var31_34, var4_4, var5_5, var6_6, var7_7, (String)var29_29 /* !! */ , var10_10, (Continuation)var35_38);
                                                if (var30_32 /* !! */  == var33_36) {
                                                    return var33_36;
                                                } else {
                                                    ** GOTO lbl157
                                                }
                                            }
                                            break block29;
                                        }
                                        if (var20_20 != null) {
                                            var13_13 = 1;
                                            var30_32 /* !! */  = Boxing.a((boolean)var13_13);
                                            var20_20.invoke(var30_32 /* !! */ );
                                        }
lbl163:
                                        // 5 sources

                                        while (true) {
                                            var30_32 /* !! */  = this;
                                            break block17;
                                            break;
                                        }
                                    }
                                    var20_20 = var9_9;
                                    var27_27 = var35_38;
                                    var35_38.L$0 = var9_9;
                                    var35_38.L$1 = var12_12;
                                    var35_38.label = 2;
                                    var13_13 = var2_2;
                                    var32_35 = var3_3;
                                    var23_23 = var12_12;
                                    var12_12 = this;
                                    var30_32 /* !! */  = this.P(var3_3, (boolean)var2_2, (Continuation)var35_38);
                                    if (var30_32 /* !! */  == var33_36) {
                                        return var33_36;
                                    }
                                    var30_32 /* !! */  = var23_23;
                                }
                                if (var20_20 != null) {
                                    var19_19 = Boxing.a(false);
                                    var20_20.invoke(var19_19);
                                }
                                var19_19 = lg.a.a;
                                var21_21 = new StringBuilder();
                                var21_21.append((String)var30_32 /* !! */ );
                                var21_21.append(" \uff0c\u8f6c\u5b58\u5230\u76f8\u518c \u5931\u8d25");
                                var30_32 /* !! */  = var21_21.toString();
                                var39_45 = true;
                                var19_19.x((String)var14_14, (String)var30_32 /* !! */ , var39_45);
                                ** while (true)
                            }
                            var12_12 = var30_32 /* !! */ ;
                            var32_35 = var14_14;
                            var14_14 = var29_29 /* !! */ ;
                            var30_32 /* !! */  = var35_38;
                            var26_26 = 3;
                            var40_47 = var27_27;
                            var27_27 = var21_21;
                            var21_21 = var40_47;
                            var20_20 = new Ref$ObjectRef();
                            var20_20.element = var34_37;
                            var34_37 = y.a;
                            var29_29 /* !! */  = new q((Function2)var19_19);
                            var35_38 = var19_19 = new r((Ref$ObjectRef)var20_20);
                            var19_19 = var34_37;
                            var34_37 = var40_47;
                            var21_21 = var1_1;
                            var11_11 = var20_20;
                            var20_20 = var23_23;
                            var23_23 = var31_34;
                            var32_35 = var4_4;
                            var34_37 = var6_6;
                            var36_40 = var14_14;
                            var14_14 = var28_28;
                            var28_28 = var35_38;
                            var38_43 = var19_19.m(var1_1, var31_34, var4_4, var6_6, (Function2)var29_29 /* !! */ , (Function1)var35_38);
                            if (var38_43 != 0) {
                                var19_19 = lg.a.a;
                                var21_21 = new StringBuilder();
                                var21_21.append((String)var20_20);
                                var21_21.append((String)var12_12);
                                var21_21.append(var16_16);
                                var21_21.append((String)var14_14);
                                var21_21.append((String)var15_15);
                                var21_21.append((String)var30_32 /* !! */ );
                                var21_21.append(var18_18);
                                var21_21.append((String)var27_27);
                                var21_21.append(var17_17);
                                var30_32 /* !! */  = var21_21.toString();
                                var30_32 /* !! */  = new String[]{var30_32 /* !! */ };
                                var14_14 = var36_40;
                                var39_46 = true;
                                var19_19.p((String)var36_40, var30_32 /* !! */ , var39_46);
                                var30_32 /* !! */  = var11_11;
                                var29_29 /* !! */  = var30_32 /* !! */  = var11_11.element;
                                var29_29 /* !! */  = (String)var30_32 /* !! */ ;
                                var12_12 = var9_9;
                                var27_27 = var40_47;
                                var40_47.L$0 = var9_9;
                                var40_47.label = var13_13 = 3;
                                var30_32 /* !! */  = this;
                                var14_14 = var3_3;
                                var19_19 = var31_34;
                                var21_21 = var4_4;
                                var22_22 = var5_5;
                                var32_35 = var6_6;
                                var25_25 = var7_7;
                                var15_15 = var40_47;
                                var30_32 /* !! */  = this.Q(var3_3, var31_34, var4_4, var5_5, var6_6, var7_7, (String)var29_29 /* !! */ , var10_10, var40_47);
                                var19_19 = var33_36;
                                if (var30_32 /* !! */  == var33_36) {
                                    return var33_36;
                                } else {
                                    ** GOTO lbl267
                                }
                            }
                            break block30;
                        }
                        if (var12_12 == null) ** GOTO lbl163
                        var13_13 = 1;
                        var30_32 /* !! */  = Boxing.a((boolean)var13_13);
                        var12_12.invoke(var30_32 /* !! */ );
                        ** while (true)
                    }
                    var12_12 = var9_9;
                    var14_14 = var36_40;
                    var19_19 = var33_36;
                    var27_27 = var40_47;
                    var40_47.L$0 = var9_9;
                    var40_47.L$1 = var20_20;
                    var40_47.label = var13_13 = 4;
                    var30_32 /* !! */  = this;
                    var21_21 = var3_3;
                    var23_23 = var33_36;
                    var38_43 = var2_2;
                    var19_19 = this.P(var3_3, (boolean)var2_2, var40_47);
                    if (var19_19 == var33_36) {
                        return var33_36;
                    }
                }
                if (var12_12 != null) {
                    var19_19 = Boxing.a(false);
                    var12_12.invoke(var19_19);
                }
                var19_19 = lg.a.a;
                var21_21 = new StringBuilder();
                var21_21.append((String)var20_20);
                var23_23 = " \uff0c\u8f6c\u5b58\u5230sdcard\uff0c\u8f6c\u5b58\u5931\u8d25";
                var21_21.append((String)var23_23);
                var21_21 = var21_21.toString();
                var22_22 = 1;
                var19_19.x((String)var14_14, (String)var21_21, (boolean)var22_22);
            }
            return Unit.a;
        }
        var30_33 = var12_12;
        return Unit.a;
    }

    public final boolean i(DownloadBean object) {
        long l8;
        long l9;
        long l10;
        Object object2 = "bean";
        Intrinsics.h(object, (String)object2);
        long l11 = ((DownloadBean)object).getProgress();
        long l12 = 0L;
        long l13 = l11 == l12 ? 0 : (l11 < l12 ? -1 : 1);
        a$a a$a = null;
        if (l13 != false && (l13 = (l10 = (l9 = (object2 = ((DownloadBean)object).getSize()) != null ? (Long)object2 : l12) - (l8 = 0x1E00000L)) == 0L ? 0 : (l10 < 0L ? -1 : 1)) > 0 && (object2 = ((DownloadBean)object).getPath()) != null) {
            long l14;
            Object object3 = new File((String)object2);
            long l15 = ((File)object3).length();
            boolean n8 = ((File)object3).exists();
            String string2 = "\uff0cpath = ";
            String string3 = ",progress = ";
            String string4 = "download";
            boolean bl = true;
            if (n8 && (l14 = l15 == l12 ? 0 : (l15 < l12 ? -1 : 1)) > 0) {
                long l16;
                long l17;
                long l18;
                l12 = ((DownloadBean)object).getProgress() - l15;
                long l19 = l12 - (l18 = 5120L);
                long l20 = l19 == 0L ? 0 : (l19 < 0L ? -1 : 1);
                if (l20 > 0) {
                    object3 = lg.a.a;
                    String string5 = ((DownloadBean)object).getTitleName();
                    StringBuilder stringBuilder = new StringBuilder();
                    String string6 = "\u6587\u4ef6\u5df2\u7ecf\u5f00\u59cb\u51fa\u73b0\u5f02\u5e38 name\uff1a";
                    stringBuilder.append(string6);
                    stringBuilder.append(string5);
                    string5 = stringBuilder.toString();
                    ((a$a)object3).x(string4, string5, bl);
                }
                if ((l17 = (l16 = l12 - (l18 = 0xA00000L)) == 0L ? 0 : (l16 < 0L ? -1 : 1)) > 0) {
                    a$a = lg.a.a;
                    l18 = ((DownloadBean)object).getProgress();
                    object = new StringBuilder();
                    ((StringBuilder)object).append("\u91cd\u65b0\u4e0b\u8f7d\uff0cfileLength = ");
                    ((StringBuilder)object).append(l15);
                    ((StringBuilder)object).append(string3);
                    ((StringBuilder)object).append(l18);
                    ((StringBuilder)object).append(",extra = ");
                    ((StringBuilder)object).append(l12);
                    ((StringBuilder)object).append(string2);
                    ((StringBuilder)object).append((String)object2);
                    object = ((StringBuilder)object).toString();
                    a$a.i(string4, (String)object, bl);
                    return bl;
                }
            } else {
                a$a = lg.a.a;
                l12 = ((DownloadBean)object).getProgress();
                object = new StringBuilder();
                ((StringBuilder)object).append("\u6587\u4ef6\u4e0d\u5b58\u5728\uff0c\u91cd\u65b0\u4e0b\u8f7d\uff0cfileLength = ");
                ((StringBuilder)object).append(l15);
                ((StringBuilder)object).append(string3);
                ((StringBuilder)object).append(l12);
                ((StringBuilder)object).append(string2);
                ((StringBuilder)object).append((String)object2);
                object = ((StringBuilder)object).toString();
                a$a.i(string4, (String)object, bl);
                return bl;
            }
        }
        return false;
    }

    public final DownloadBean j(Subject subject, String string2, String string3, String string4, String string5, String string6) {
        String string7;
        Object object;
        int n8;
        int n9;
        Object object2;
        Object object3 = DownloadEsHelper.m.a();
        Object object4 = "";
        Long l8 = null;
        if (subject == null || (object2 = subject.getResourceDetector()) == null || (object2 = ((ResourceDetectors)object2).getResourceId()) == null) {
            if (subject != null && (object2 = subject.getResourceDetector()) != null) {
                object2 = ((ResourceDetectors)object2).getDownloadUrl();
            } else {
                n9 = 0;
                object2 = null;
            }
            if (object2 == null) {
                object2 = object4;
            }
        }
        if ((object3 = ((DownloadEsHelper)object3).q((String)object2)) != null) {
            object2 = lg.a.a;
            n8 = 4;
            object = "downloadAna";
            string7 = "single\uff0c get download bean from database";
            a$a.f((a$a)object2, (String)object, string7, false, n8, null);
        } else {
            Object object5 = subject != null && (object2 = subject.getResourceDetector()) != null && (object2 = ((ResourceDetectors)object2).getDownloadUrl()) != null ? object2 : object4;
            Object object6 = subject != null && (object2 = subject.getResourceDetector()) != null && (object2 = ((ResourceDetectors)object2).getResourceId()) != null ? object2 : object4;
            Object object7 = subject != null && (object2 = subject.getTitle()) != null ? object2 : object4;
            Object object8 = subject != null && (object2 = subject.getCover()) != null ? (object2 = ((Cover)object2).getUrl()) : null;
            Object object9 = subject != null && (object2 = subject.getResourceDetector()) != null ? (object2 = ((ResourceDetectors)object2).getTotalSize()) : null;
            Object object10 = subject != null ? (object2 = subject.getGenre()) : null;
            char c9 = (char)-1;
            long l9 = 0L;
            long l10 = 0L;
            long l11 = 0L;
            long l12 = 0L;
            long l13 = 0L;
            long l14 = 0L;
            long l15 = 0L;
            int n10 = -32;
            int n11 = -131073;
            object3 = new DownloadBean((String)object5, (String)object6, (String)object7, (String)object8, (Long)object9, null, null, null, null, null, l9, 0, 0, 0, l10, l11, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, l12, 0, 0, null, null, l13, null, null, l14, 0, l15, null, 0, null, null, false, false, 0, (String)object10, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, n10, n11, c9, null);
            if (subject != null) {
                object2 = subject.getGenre();
            } else {
                n9 = 0;
                object2 = null;
            }
            ((DownloadBean)object3).setGenre((String)object2);
            if (subject != null) {
                object2 = subject.getRestrictLevel();
            } else {
                n9 = 0;
                object2 = null;
            }
            ((DownloadBean)object3).setRestrictLevel((String)object2);
            if (subject != null) {
                object2 = subject.getReleaseDate();
            } else {
                n9 = 0;
                object2 = null;
            }
            ((DownloadBean)object3).setReleaseDate((String)object2);
            if (subject != null) {
                object2 = subject.getImdbRate();
            } else {
                n9 = 0;
                object2 = null;
            }
            ((DownloadBean)object3).setImdbRate((String)object2);
            if (subject != null) {
                object2 = subject.getCountryName();
            } else {
                n9 = 0;
                object2 = null;
            }
            ((DownloadBean)object3).setCountryName((String)object2);
            if (subject != null) {
                object2 = subject.getSeNum();
            } else {
                n9 = 0;
                object2 = null;
            }
            ((DownloadBean)object3).setSeNum((Integer)object2);
            if (subject != null) {
                object2 = subject.getSubtitles();
            } else {
                n9 = 0;
                object2 = null;
            }
            ((DownloadBean)object3).setSubtitles((String)object2);
            if (subject != null && (object2 = subject.getCover()) != null) {
                object2 = ((Cover)object2).getThumbnail();
            } else {
                n9 = 0;
                object2 = null;
            }
            ((DownloadBean)object3).setThumbnail((String)object2);
            if (subject != null && (object2 = subject.getResourceDetector()) != null) {
                object2 = ((ResourceDetectors)object2).getPostId();
            } else {
                n9 = 0;
                object2 = null;
            }
            ((DownloadBean)object3).setPostId((String)object2);
            if (subject != null) {
                object2 = subject.getSubjectId();
            } else {
                n9 = 0;
                object2 = null;
            }
            ((DownloadBean)object3).setSubjectId((String)object2);
            object2 = string5;
            ((DownloadBean)object3).setGroupId(string5);
            if (subject != null) {
                object2 = subject.getTitle();
            } else {
                n9 = 0;
                object2 = null;
            }
            ((DownloadBean)object3).setSubjectName((String)object2);
            if (subject != null && (object2 = subject.getResourceDetector()) != null && (object2 = ((ResourceDetectors)object2).getResolution()) != null) {
                n9 = (Integer)object2;
            } else {
                n9 = 0;
                object2 = null;
            }
            ((DownloadBean)object3).setResolution(n9);
            object2 = DownloadBean.Companion;
            object = subject != null ? subject.getSubjectType() : null;
            n9 = ((DownloadBean$a)object2).c((Integer)object);
            ((DownloadBean)object3).setType(n9);
            if (subject != null && (object2 = subject.getSubjectType()) != null) {
                n9 = (Integer)object2;
            } else {
                object2 = SubjectType.MOVIE;
                n9 = ((SubjectType)((Object)object2)).getValue();
            }
            ((DownloadBean)object3).setSubjectType(n9);
            if (subject == null || (object2 = subject.getResourceDetector()) == null || (object2 = ((ResourceDetectors)object2).getUploadBy()) == null) {
                object2 = string6 == null ? object4 : string6;
            }
            ((DownloadBean)object3).setUploadBy((String)object2);
            if (subject != null && (object2 = subject.getResourceDetector()) != null && (object2 = ((ResourceDetectors)object2).getResourceLink()) != null) {
                object4 = object2;
            }
            ((DownloadBean)object3).setSourceUrl((String)object4);
        }
        object2 = lg.a.a;
        object4 = new StringBuilder();
        ((StringBuilder)object4).append("single\uff0c add download task\uff0c ");
        ((StringBuilder)object4).append(object3);
        string7 = ((StringBuilder)object4).toString();
        n8 = 4;
        object = "downloadAna";
        a$a.f((a$a)object2, (String)object, string7, false, n8, null);
        long l16 = System.currentTimeMillis();
        ((DownloadBean)object3).setCreateAt(l16);
        l16 = System.currentTimeMillis();
        object4 = l16;
        ((DownloadBean)object3).setUpdateTimeStamp((Long)object4);
        object4 = string2;
        ((DownloadBean)object3).setPageFrom(string2);
        object4 = string3;
        ((DownloadBean)object3).setLastPageFrom(string3);
        object4 = string4;
        ((DownloadBean)object3).setOps(string4);
        object4 = UUID.randomUUID().toString();
        object2 = "toString(...)";
        Intrinsics.g(object4, (String)object2);
        ((DownloadBean)object3).setTaskId((String)object4);
        if (subject != null) {
            long l17 = subject.getResourceAboutDuration();
            l8 = l17;
        }
        ((DownloadBean)object3).setDuration(l8);
        return object3;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final DownloadBean k(DownloadUrlBean downloadUrlBean, Subject subject, String string2, String string3, String string4) {
        int n8;
        int n9;
        int n10;
        Object object;
        Object object2;
        Object object3 = downloadUrlBean;
        Intrinsics.h(downloadUrlBean, "urlBean");
        Object object4 = downloadUrlBean.getResource();
        int n11 = downloadUrlBean.getTotalEpisode();
        String string5 = "";
        Object object5 = object4 != null && (object2 = ((DownloadItem)object4).getUrl()) != null ? object2 : string5;
        Object object6 = object4 != null && (object2 = ((DownloadItem)object4).getResourceId()) != null ? object2 : string5;
        Object object7 = object4 != null && (object2 = ((DownloadItem)object4).getName()) != null ? object2 : string5;
        Long l8 = null;
        Object object8 = subject != null && (object2 = subject.getCover()) != null ? (object2 = ((Cover)object2).getUrl()) : null;
        Object object9 = object4 != null ? (object2 = ((DownloadItem)object4).getSize()) : null;
        Object object10 = subject != null ? (object2 = subject.getGenre()) : null;
        char c9 = (char)-1;
        long l9 = 0L;
        long l10 = 0L;
        long l11 = 0L;
        long l12 = 0L;
        long l13 = 0L;
        long l14 = 0L;
        long l15 = 0L;
        int n12 = -32;
        int n13 = -131073;
        object2 = object;
        DownloadBean downloadBean = object;
        object = object9;
        object9 = object10;
        ((DownloadBean)object2)((String)object5, (String)object6, (String)object7, (String)object8, (Long)object, null, null, null, null, null, l9, 0, 0, 0, l10, l11, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, l12, 0, 0, null, null, l13, null, null, l14, 0, l15, null, 0, null, null, false, false, 0, (String)object10, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, n12, n13, c9, null);
        if (subject != null && (object2 = subject.getCover()) != null) {
            object2 = ((Cover)object2).getThumbnail();
        } else {
            n10 = 0;
            object2 = null;
        }
        object5 = downloadBean;
        downloadBean.setThumbnail((String)object2);
        if (subject != null) {
            object2 = subject.getGenre();
        } else {
            n10 = 0;
            object2 = null;
        }
        ((DownloadBean)object5).setGenre((String)object2);
        if (subject != null) {
            object2 = subject.getRestrictLevel();
        } else {
            n10 = 0;
            object2 = null;
        }
        ((DownloadBean)object5).setRestrictLevel((String)object2);
        if (subject != null) {
            object2 = subject.getReleaseDate();
        } else {
            n10 = 0;
            object2 = null;
        }
        ((DownloadBean)object5).setReleaseDate((String)object2);
        if (subject != null) {
            object2 = subject.getImdbRate();
        } else {
            n10 = 0;
            object2 = null;
        }
        ((DownloadBean)object5).setImdbRate((String)object2);
        if (subject != null) {
            object2 = subject.getCountryName();
        } else {
            n10 = 0;
            object2 = null;
        }
        ((DownloadBean)object5).setCountryName((String)object2);
        if (subject != null) {
            object2 = subject.getSeNum();
        } else {
            n10 = 0;
            object2 = null;
        }
        ((DownloadBean)object5).setSeNum((Integer)object2);
        if (subject != null) {
            object2 = subject.getSubtitles();
        } else {
            n10 = 0;
            object2 = null;
        }
        ((DownloadBean)object5).setSubtitles((String)object2);
        if (subject != null && (object2 = subject.getCover()) != null) {
            object2 = ((Cover)object2).getAverageHueLight();
        } else {
            n10 = 0;
            object2 = null;
        }
        ((DownloadBean)object5).setAverageHueLight((String)object2);
        if (subject != null) {
            object2 = subject.getDurationSeconds();
        } else {
            n10 = 0;
            object2 = null;
        }
        ((DownloadBean)object5).setSubjectDurationSeconds((Integer)object2);
        if (object4 == null || (object2 = ((DownloadItem)object4).getUploadBy()) == null) {
            object2 = string5;
        }
        ((DownloadBean)object5).setUploadBy((String)object2);
        if (object4 == null || (object2 = ((DownloadItem)object4).getSourceUrl()) == null) {
            object2 = string5;
        }
        ((DownloadBean)object5).setSourceUrl((String)object2);
        if (object4 != null) {
            object2 = ((DownloadItem)object4).getPostId();
        } else {
            n10 = 0;
            object2 = null;
        }
        ((DownloadBean)object5).setPostId((String)object2);
        n10 = 0;
        object2 = null;
        if (object4 != null && (object6 = ((DownloadItem)object4).getEpse()) != null) {
            n9 = (Integer)object6;
        } else {
            n9 = 0;
            object6 = null;
        }
        ((DownloadBean)object5).setEpse(n9);
        if (object4 != null) {
            n9 = ((DownloadItem)object4).getEp();
        } else {
            n9 = 0;
            object6 = null;
        }
        ((DownloadBean)object5).setEp(n9);
        if (object4 != null) {
            n9 = ((DownloadItem)object4).getSe();
        } else {
            n9 = 0;
            object6 = null;
        }
        ((DownloadBean)object5).setSe(n9);
        if (object4 != null && (object4 = ((DownloadItem)object4).getResolution()) != null) {
            n10 = (Integer)object4;
        }
        ((DownloadBean)object5).setResolution(n10);
        if (subject != null) {
            object4 = subject.getSubjectId();
        } else {
            n8 = 0;
            object4 = null;
        }
        ((DownloadBean)object5).setSubjectId((String)object4);
        object4 = DownloadBean.Companion;
        if (subject != null) {
            object2 = subject.getSubjectType();
        } else {
            n10 = 0;
            object2 = null;
        }
        n8 = ((DownloadBean$a)object4).c((Integer)object2);
        ((DownloadBean)object5).setType(n8);
        if (subject != null && (object4 = subject.getSubjectType()) != null) {
            n8 = (Integer)object4;
        } else {
            object4 = SubjectType.MOVIE;
            n8 = ((SubjectType)((Object)object4)).getValue();
        }
        ((DownloadBean)object5).setSubjectType(n8);
        ((DownloadBean)object5).setTotalEpisode(n11);
        long l16 = System.currentTimeMillis();
        ((DownloadBean)object5).setCreateAt(l16);
        l16 = System.currentTimeMillis();
        object4 = l16;
        ((DownloadBean)object5).setUpdateTimeStamp((Long)object4);
        if (subject != null) {
            object4 = subject.getTitle();
        } else {
            n8 = 0;
            object4 = null;
        }
        if (object4 != null && (n8 = object4.length()) != 0) {
            if (subject != null) {
                object4 = subject.getTitle();
            } else {
                n8 = 0;
                object4 = null;
            }
        } else {
            object4 = downloadUrlBean.getName();
        }
        ((DownloadBean)object5).setSubjectName((String)object4);
        object4 = string2;
        ((DownloadBean)object5).setPageFrom(string2);
        object4 = string3;
        ((DownloadBean)object5).setLastPageFrom(string3);
        object4 = string4;
        ((DownloadBean)object5).setOps(string4);
        object4 = UUID.randomUUID().toString();
        object3 = "toString(...)";
        Intrinsics.g(object4, (String)object3);
        ((DownloadBean)object5).setTaskId((String)object4);
        if (subject != null) {
            long l17 = subject.getResourceAboutDuration();
            l8 = l17;
        }
        object4 = l8;
        ((DownloadBean)object5).setDuration(l8);
        return object5;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final PostSubjectItem l(DownloadBean downloadBean) {
        Media media;
        Object object;
        int n8;
        Object object2;
        int n9;
        Object object3;
        block5: {
            Intrinsics.h(downloadBean, "bean");
            object3 = downloadBean.getOriginData();
            n9 = 0;
            object2 = null;
            if (object3 != null && (n8 = object3.length()) != 0) {
                Exception exception2;
                block8: {
                    block7: {
                        block6: {
                            try {
                                object3 = downloadBean.getOriginData();
                                object = PostSubjectItem.class;
                                object3 = com.blankj.utilcode.util.o.d((String)object3, object);
                                object3 = (PostSubjectItem)object3;
                                if (object3 == null) break block5;
                                object = ((PostSubjectItem)object3).getMedia();
                                if (object == null || (object = ((Media)object).getVideo()) == null) break block6;
                                object = CollectionsKt.k0((List)object);
                                object = (Video)object;
                                break block7;
                            }
                            catch (Exception exception2) {
                                break block8;
                            }
                        }
                        boolean bl = false;
                        object = null;
                    }
                    if (object == null) return object3;
                    String string2 = downloadBean.getPath();
                    ((Video)object).setUrl(string2);
                    return object3;
                }
                exception2.printStackTrace();
            }
        }
        Object object4 = downloadBean.getPath();
        n8 = downloadBean.getVideoWidth();
        int n10 = downloadBean.getVideoHeight();
        Object object5 = downloadBean.getDuration();
        if (object5 != null) {
            long l8 = (Long)object5;
            n9 = (int)l8;
            object2 = n9;
        }
        Video video = object2;
        Serializable serializable = 0;
        Integer n11 = 0;
        Object object6 = 0;
        Object object7 = n10;
        Object object8 = 0;
        object3 = n8;
        object = object2;
        object5 = serializable;
        serializable = n11;
        n11 = object6;
        object6 = object7;
        object7 = object8;
        object8 = object3;
        object2 = new Video((Integer)object5, (Integer)serializable, (Integer)((Object)video), n11, (Integer)object6, (Integer)object7, (String)object4, (Integer)object3);
        object3 = MediaType.VIDEO;
        object6 = ((MediaType)((Object)object3)).getValue();
        object7 = CollectionsKt.e(object2);
        String string3 = downloadBean.getCover();
        String string4 = downloadBean.getThumbnail();
        int n12 = 471;
        object8 = null;
        object4 = serializable;
        serializable = new Cover(null, null, null, string3, null, string4, null, null, null, n12, null);
        n11 = null;
        object4 = null;
        object5 = null;
        video = null;
        object = media;
        media = new Media(null, (Cover)serializable, null, null, (String)object6, (List)object7, null);
        String string5 = downloadBean.getSubjectId();
        String string6 = downloadBean.getSubjectName();
        n8 = downloadBean.getSubjectType();
        object2 = downloadBean.getReleaseDate();
        if (object2 == null) {
            long l9 = downloadBean.getCreateAt();
            object5 = "yyyy-MM-dd";
            object2 = c0.i(l9, (String)object5);
        }
        String string7 = downloadBean.getGenre();
        Integer n13 = n8;
        Subject subject = new Subject(string5, n13, string6, null, null, (String)object2, null, null, null, string7, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, 0L, null, null, 0L, null, 0, false, null, 0, null, null, null, null, null, 0, null, null, null, null, null, null, -552, -1 >>> 5, null);
        String string8 = downloadBean.getPostId();
        string5 = downloadBean.getTitleName();
        String string9 = String.valueOf(downloadBean.getCreateAt());
        return new PostSubjectItem(null, string9, null, null, null, null, media, string8, null, null, subject, null, string5, null, null, null, null, null, null, false, null, null, null, null, false, null, false, null, true, false, false, false, null, -268440771, 1, null);
    }

    public final long o(DownloadBean object) {
        int n8;
        int n9;
        Intrinsics.h(object, "bean");
        Long l8 = ((DownloadBean)object).getDuration();
        long l9 = 0x500000L;
        if (l8 != null) {
            long l10;
            long l11;
            l8 = ((DownloadBean)object).getDuration();
            long l12 = 0L;
            if (l8 == null || (n9 = (int)((l11 = (l10 = l8.longValue()) - l12) == 0L ? 0 : (l11 < 0L ? -1 : 1))) != 0) {
                object = ((DownloadBean)object).getDuration();
                Intrinsics.e(object);
                l10 = (Long)object;
                long l13 = 3600000L;
                long l14 = (l10 -= l13) - l12;
                long l15 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
                l12 = 60000L;
                if (l15 > 0) {
                    l13 = (long)46080 * l10 / l12 + l9;
                    long l16 = 0x900000L;
                    long l17 = l13 - l16;
                    l15 = l17 == 0L ? 0 : (l17 < 0L ? -1 : 1);
                    if (l15 > 0) {
                        l13 = l16;
                    }
                } else {
                    l13 = 87040;
                    long l18 = (l9 -= (l13 = l13 * (l10 = Math.abs(l10)) / l12)) - (l12 = 0x300000L);
                    l15 = l18 == 0L ? 0 : (l18 < 0L ? -1 : 1);
                    l13 = l15 < 0 ? l12 : l9;
                }
                return l13;
            }
        }
        if ((n8 = ((DownloadBean)object).getType()) == (n9 = 2)) {
            l9 = 0x780000L;
        }
        return l9;
    }

    public final int r(DownloadBean downloadBean) {
        int n8;
        int n9;
        int n10;
        Integer n11;
        int n12;
        if (downloadBean != null) {
            n12 = downloadBean.getType();
            n11 = n12;
        } else {
            n12 = 0;
            n11 = null;
        }
        n8 = n11 != null && (n10 = n11.intValue()) == (n9 = 1) ? R$mipmap.home_ic_audio_white : (n11 != null && (n12 = n11.intValue()) == (n10 = 3) ? ((n8 = (int)(downloadBean.isShotTV() ? 1 : 0)) != 0 ? R$mipmap.home_ic_short_tv_white : R$mipmap.home_ic_tv_white) : R$mipmap.home_ic_movie_white);
        return n8;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final String s(DownloadBean object) {
        Object object2;
        block8: {
            Intrinsics.h(object, "bean");
            object2 = new Regex("[\\\\/:#*?\"<>|&,]");
            Object object3 = ((DownloadBean)object).getFileName();
            object2 = ((Regex)object2).replace((CharSequence)object3, "");
            object3 = ((DownloadBean)object).getUrl();
            DownloadEsHelper$a downloadEsHelper$a = null;
            int n8 = 2;
            object3 = StringsKt.h1((String)object3, "?", null, n8, null);
            String string2 = ".";
            object3 = StringsKt.f1((String)object3, string2, null, n8, null);
            int n9 = object3.length();
            if (n9 == 0) {
                object3 = "mp4";
            }
            downloadEsHelper$a = DownloadEsHelper.m;
            CharSequence charSequence = downloadEsHelper$a.a().h().getAbsolutePath();
            char c9 = File.separatorChar;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)charSequence);
            stringBuilder.append(c9);
            stringBuilder.append((String)object2);
            object2 = stringBuilder.toString();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append((String)object2);
            ((StringBuilder)charSequence).append(string2);
            ((StringBuilder)charSequence).append((String)object3);
            object2 = ((StringBuilder)charSequence).toString();
            object2 = this.u((String)object2).getAbsolutePath();
            object3 = downloadEsHelper$a.a().t();
            ((DownloadBean)object).setRootPath((String)object3);
            object3 = downloadEsHelper$a.a();
            int n10 = ((DownloadEsHelper)object3).u();
            ((DownloadBean)object).setRootPathType(n10);
            object = new File((String)object2);
            n10 = ((File)object).exists() ? 1 : 0;
            if (n10 == 0) {
                Throwable throwable2;
                block7: {
                    block6: {
                        try {
                            object3 = Result.Companion;
                            object3 = ((File)object).getParentFile();
                            if (object3 == null) break block6;
                            n10 = ((File)object3).exists() ? 1 : 0;
                            int n11 = 1;
                            if ((n10 ^= n11) != n11) break block6;
                        }
                        catch (Throwable throwable2) {
                            break block7;
                        }
                        object3 = ((File)object).getParentFile();
                        if (object3 != null) {
                            ((File)object3).mkdirs();
                        }
                    }
                    boolean bl = ((File)object).createNewFile();
                    object = bl;
                    Result.constructor-impl(object);
                    break block8;
                }
                object3 = Result.Companion;
                Object object4 = ResultKt.a(throwable2);
                Result.constructor-impl(object4);
            }
        }
        Intrinsics.e(object2);
        return object2;
    }

    public final int t(List object, int n8) {
        Object object2;
        Object object3;
        int n9;
        Object object4;
        int n10;
        Object object5;
        block7: {
            block6: {
                object5 = "seasons";
                Intrinsics.h(object, (String)object5);
                object = ((Iterable)object).iterator();
                do {
                    n9 = object.hasNext();
                    object3 = null;
                    if (n9 == 0) break block6;
                    object4 = object5 = object.next();
                } while ((n10 = ((ResourcesSeason)(object4 = (ResourcesSeason)object5)).getSe()) != n8);
                break block7;
            }
            n9 = 0;
            object5 = null;
        }
        object5 = (ResourcesSeason)object5;
        int n11 = 0;
        object = null;
        if (object5 != null && (object2 = ((ResourcesSeason)object5).getResolutions()) != null) {
            n9 = (object2 = ((Iterable)object2).iterator()).hasNext();
            if (n9 != 0) {
                object3 = object2.next();
                n9 = object2.hasNext();
                if (n9 != 0) {
                    object5 = object3;
                    object5 = object3;
                    n9 = ((ResolutionItem)object5).getEpNum();
                    do {
                        Object object6 = object4 = object2.next();
                        object6 = (ResolutionItem)object4;
                        int n12 = ((ResolutionItem)object6).getEpNum();
                        if (n9 >= n12) continue;
                        object3 = object4;
                        n9 = n12;
                    } while ((n10 = (int)(object2.hasNext() ? 1 : 0)) != 0);
                }
            }
            object3 = (ResolutionItem)object3;
            if (object3 != null) {
                n11 = ((ResolutionItem)object3).getResolution();
            }
        }
        return n11;
    }

    public final String[] v() {
        return d;
    }

    public final int w(List object) {
        int n8 = 0;
        if (object != null) {
            int n9;
            object = ((Iterable)object).iterator();
            int n10 = 0;
            while ((n9 = object.hasNext()) != 0) {
                int n11;
                Object object2 = (DownloadBean)object.next();
                int n12 = ((DownloadBean)object2).getStatus();
                if (n12 == (n11 = 10)) {
                    n12 = ((DownloadBean)object2).isSeriesAllCheck() ? 1 : 0;
                    if (n12 != 0) {
                        object2 = ((DownloadBean)object2).getSeriesList();
                        n9 = object2.size();
                    } else {
                        object2 = ((Iterable)((DownloadBean)object2).getSeriesList()).iterator();
                        n12 = 0;
                        while ((n11 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                            DownloadBean downloadBean = (DownloadBean)object2.next();
                            n11 = downloadBean.isCheck() ? 1 : 0;
                            if (n11 == 0) continue;
                            ++n12;
                        }
                        n9 = n12;
                    }
                } else {
                    n9 = 1;
                }
                n10 += n9;
            }
            n8 = n10;
        }
        return n8;
    }

    /*
     * Unable to fully structure code
     */
    public final List x(DownloadListBean var1_1, Subject var2_2, String var3_3, String var4_4, String var5_5, String var6_6, String var7_7, List var8_8) {
        block7: {
            var9_9 = new ArrayList<Object>();
            if (var1_1 == null) {
                return var9_9;
            }
            var10_10 = var1_1.getItems();
            if (var10_10 == null) break block7;
            var10_10 = ((Iterable)var10_10).iterator();
            while (var11_11 = var10_10.hasNext()) {
                var13_13 = var12_12 = var10_10.next();
                var13_13 = (DownloadItem)var12_12;
                if (var8_8 == null) ** GOTO lbl-1000
                var12_12 = var8_8;
                var12_12 = var8_8;
                var11_11 = var12_12.isEmpty();
                var14_14 = true;
                if ((var11_11 ^= var14_14) == var14_14) {
                    block6: {
                        var12_12 = var8_8;
                        var12_12 = ((Iterable)var8_8).iterator();
                        while (var14_14 = var12_12.hasNext()) {
                            var16_16 = var15_15 = var12_12.next();
                            var16_16 = ((DownloadBean)var15_15).getResourceId();
                            var18_18 = Intrinsics.c(var16_16, var17_17 = var13_13.getResourceId());
                            if (!var18_18) continue;
                            break block6;
                        }
                        var14_14 = false;
                        var15_15 = null;
                    }
                    var15_15 = (DownloadBean)var15_15;
                    if (var15_15 == null) {
                        var15_15 = DownloadUtil.a;
                        var16_16 = var1_1;
                        var17_17 = var2_2;
                        var15_15 = super.z(var1_1, var2_2, (DownloadItem)var13_13, var3_3, var4_4, var5_5, var6_6, var7_7);
                    }
                } else lbl-1000:
                // 2 sources

                {
                    var15_15 = DownloadUtil.a;
                    var16_16 = var1_1;
                    var17_17 = var2_2;
                    var15_15 = var15_15.z(var1_1, var2_2, (DownloadItem)var13_13, var3_3, var4_4, var5_5, var6_6, var7_7);
                }
                var12_12 = var1_1.getVipInfo();
                var15_15.setVipInfo((VipInfo)var12_12);
                var9_9.add(var15_15);
            }
        }
        return var9_9;
    }
}

