package com.transsnet.downloader.util;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.c0;
import com.blankj.utilcode.util.o;
import com.cloud.tmc.kernel.utils.UrlUtils;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadException;
import com.transsion.baselib.db.download.DownloadRange;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baseui.R$mipmap;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Audio;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.FirstFrame;
import com.transsion.moviedetailapi.bean.GifBean;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.LayoutStyle;
import com.transsion.moviedetailapi.bean.Link;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PlayUrl;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.ResolutionItem;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.SubjectDl;
import com.transsion.moviedetailapi.bean.SubjectGameInfo;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.moviedetailapi.bean.Video;
import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.bean.DownloadUrlBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import lj.n0;
import okhttp3.internal.http2.Settings;
import sm.f;

/* compiled from: source */
public final class DownloadUtil {

    /* renamed from: a  reason: collision with root package name */
    public static final DownloadUtil f2283a = new DownloadUtil();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f2284b = LazyKt.b(new m());

    /* renamed from: c  reason: collision with root package name */
    private static final Lazy f2285c = LazyKt.b(new n());

    /* renamed from: d  reason: collision with root package name */
    private static final String[] f2286d = {"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};

    private DownloadUtil() {
    }

    public static /* synthetic */ Object K(DownloadUtil downloadUtil, Context context, boolean z10, DownloadBean downloadBean, String str, int i11, String str2, int i12, Function2 function2, Function1 function1, boolean z11, Continuation continuation, int i13, Object obj) {
        int i14 = i13;
        return downloadUtil.J(context, z10, downloadBean, str, i11, str2, i12, (i14 & 128) != 0 ? null : function2, (i14 & 256) != 0 ? null : function1, (i14 & 512) != 0 ? false : z11, continuation);
    }

    /* access modifiers changed from: private */
    public static final Unit L(Function2 function2, long j11, long j12) {
        if (function2 != null) {
            function2.invoke(Long.valueOf(j11), Long.valueOf(j12));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit M(Ref.ObjectRef objectRef, String str) {
        Intrinsics.h(str, "newPath");
        objectRef.element = str;
        a.C0299a aVar = a.f27369a;
        aVar.u("resource_save", "转存到相册 newPath = " + str, true);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit N(Function2 function2, long j11, long j12) {
        if (function2 != null) {
            function2.invoke(Long.valueOf(j11), Long.valueOf(j12));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit O(Ref.ObjectRef objectRef, String str) {
        Intrinsics.h(str, "newPath");
        objectRef.element = str;
        a.C0299a aVar = a.f27369a;
        aVar.u("resource_save", "转存到sdcard newPath = " + str, true);
        return Unit.f74408a;
    }

    private final Object P(DownloadBean downloadBean, boolean z10, Continuation continuation) {
        if (!z10) {
            return Unit.f74408a;
        }
        downloadBean.setTransferFailed(true);
        Object b02 = DownloadEsHelper.f2194m.a().b0(downloadBean, continuation);
        if (b02 == IntrinsicsKt.f()) {
            return b02;
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x015f  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0031  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Q(com.transsion.baselib.db.download.DownloadBean r17, java.lang.String r18, java.lang.String r19, int r20, java.lang.String r21, int r22, java.lang.String r23, boolean r24, kotlin.coroutines.Continuation r25) {
        /*
            r16 = this;
            r1 = r17
            r8 = r18
            r0 = r20
            r2 = r25
            boolean r3 = r2 instanceof com.transsnet.downloader.util.DownloadUtil$transferFileSuccessNext$1
            if (r3 == 0) goto L_0x001e
            r3 = r2
            com.transsnet.downloader.util.DownloadUtil$transferFileSuccessNext$1 r3 = (com.transsnet.downloader.util.DownloadUtil$transferFileSuccessNext$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x001e
            int r4 = r4 - r5
            r3.label = r4
            r9 = r16
        L_0x001c:
            r10 = r3
            goto L_0x0026
        L_0x001e:
            com.transsnet.downloader.util.DownloadUtil$transferFileSuccessNext$1 r3 = new com.transsnet.downloader.util.DownloadUtil$transferFileSuccessNext$1
            r9 = r16
            r3.<init>(r9, r2)
            goto L_0x001c
        L_0x0026:
            java.lang.Object r2 = r10.result
            java.lang.Object r11 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r3 = r10.label
            r12 = 1
            if (r3 == 0) goto L_0x0044
            if (r3 != r12) goto L_0x003c
            java.lang.Object r0 = r10.L$0
            com.transsion.baselib.db.download.DownloadBean r0 = (com.transsion.baselib.db.download.DownloadBean) r0
            kotlin.ResultKt.b(r2)
            goto L_0x0159
        L_0x003c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0044:
            kotlin.ResultKt.b(r2)
            java.lang.String r13 = "， new path = "
            java.lang.String r14 = " old path = "
            java.lang.String r15 = "resource_save"
            if (r24 == 0) goto L_0x0167
            java.lang.String r2 = "content"
            r7 = 0
            r3 = 2
            r4 = 0
            boolean r2 = kotlin.text.StringsKt.W(r8, r2, r7, r3, r4)
            if (r2 == 0) goto L_0x008e
            android.app.Application r0 = com.blankj.utilcode.util.Utils.a()     // Catch:{ all -> 0x0071 }
            android.net.Uri r2 = android.net.Uri.parse(r18)     // Catch:{ all -> 0x0071 }
            k1.a r0 = k1.a.g(r0, r2)     // Catch:{ all -> 0x0071 }
            if (r0 == 0) goto L_0x0073
            boolean r0 = r0.d()     // Catch:{ all -> 0x0071 }
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.a(r0)     // Catch:{ all -> 0x0071 }
            goto L_0x0073
        L_0x0071:
            r0 = move-exception
            goto L_0x008a
        L_0x0073:
            lg.a$a r0 = lg.a.f27369a     // Catch:{ all -> 0x0071 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0071 }
            r2.<init>()     // Catch:{ all -> 0x0071 }
            java.lang.String r3 = "DocumentFile ,删除结果 = "
            r2.append(r3)     // Catch:{ all -> 0x0071 }
            r2.append(r4)     // Catch:{ all -> 0x0071 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0071 }
            r0.u(r15, r2, r12)     // Catch:{ all -> 0x0071 }
            goto L_0x00f3
        L_0x008a:
            r0.printStackTrace()
            goto L_0x00f3
        L_0x008e:
            java.io.File r2 = new java.io.File
            r2.<init>(r8)
            boolean r4 = r2.exists()
            if (r4 == 0) goto L_0x00ec
            java.lang.String r4 = "getApp(...)"
            r5 = 29
            if (r0 == r3) goto L_0x00b4
            r3 = 3
            if (r0 == r3) goto L_0x00a3
            goto L_0x00c4
        L_0x00a3:
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r5) goto L_0x00c4
            com.transsnet.downloader.y r0 = com.transsnet.downloader.y.f72193a
            android.app.Application r3 = com.blankj.utilcode.util.Utils.a()
            kotlin.jvm.internal.Intrinsics.g(r3, r4)
            r0.d(r3, r8)
            goto L_0x00c4
        L_0x00b4:
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r5) goto L_0x00c4
            com.transsnet.downloader.y r0 = com.transsnet.downloader.y.f72193a
            android.app.Application r3 = com.blankj.utilcode.util.Utils.a()
            kotlin.jvm.internal.Intrinsics.g(r3, r4)
            r0.e(r3, r8)
        L_0x00c4:
            boolean r0 = r2.delete()     // Catch:{ all -> 0x00e7 }
            lg.a$a r2 = lg.a.f27369a     // Catch:{ all -> 0x00e7 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x00e7 }
            r3.<init>()     // Catch:{ all -> 0x00e7 }
            java.lang.String r4 = "转存到成功 ,删除结果 = "
            r3.append(r4)     // Catch:{ all -> 0x00e7 }
            r3.append(r0)     // Catch:{ all -> 0x00e7 }
            java.lang.String r0 = ", videoPath = "
            r3.append(r0)     // Catch:{ all -> 0x00e7 }
            r3.append(r8)     // Catch:{ all -> 0x00e7 }
            java.lang.String r0 = r3.toString()     // Catch:{ all -> 0x00e7 }
            r2.u(r15, r0, r12)     // Catch:{ all -> 0x00e7 }
            goto L_0x00f3
        L_0x00e7:
            r0 = move-exception
            r0.printStackTrace()
            goto L_0x00f3
        L_0x00ec:
            lg.a$a r0 = lg.a.f27369a
            java.lang.String r2 = "转存到成功 ,源文件不存在，无法删除"
            r0.x(r15, r2, r12)
        L_0x00f3:
            int r0 = r23.length()
            if (r0 != 0) goto L_0x0109
            r6 = 4
            r0 = 0
            r5 = 0
            r2 = r18
            r3 = r19
            r4 = r21
            r12 = r7
            r7 = r0
            java.lang.String r0 = kotlin.text.StringsKt.Q(r2, r3, r4, r5, r6, r7)
            goto L_0x010c
        L_0x0109:
            r12 = r7
            r0 = r23
        L_0x010c:
            r1.setPath(r0)
            r1.setTransferFailed(r12)
            r2 = r22
            r1.setRootPathType(r2)
            r2 = r21
            r1.setRootPath(r2)
            lg.a$a r0 = lg.a.f27369a
            java.lang.String r2 = r17.getResourceId()
            java.lang.String r3 = r17.getPath()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "转存到成功, resourceId:"
            r4.append(r5)
            r4.append(r2)
            r4.append(r14)
            r4.append(r8)
            r4.append(r13)
            r4.append(r3)
            java.lang.String r2 = r4.toString()
            r3 = 1
            r0.u(r15, r2, r3)
            com.transsnet.downloader.manager.DownloadEsHelper$a r0 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r0 = r0.a()
            r10.L$0 = r1
            r10.label = r3
            java.lang.Object r0 = r0.b0(r1, r10)
            if (r0 != r11) goto L_0x0158
            return r11
        L_0x0158:
            r0 = r1
        L_0x0159:
            boolean r0 = r0.isDownloadingPlay()
            if (r0 == 0) goto L_0x0192
            com.transsnet.downloader.manager.g r0 = r16.p()
            r0.q()
            goto L_0x0192
        L_0x0167:
            lg.a$a r0 = lg.a.f27369a
            java.lang.String r2 = r17.getResourceId()
            java.lang.String r1 = r17.getPath()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "save to成功, resourceId:"
            r3.append(r4)
            r3.append(r2)
            r3.append(r14)
            r3.append(r8)
            r3.append(r13)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2 = 1
            r0.u(r15, r1, r2)
        L_0x0192:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.util.DownloadUtil.Q(com.transsion.baselib.db.download.DownloadBean, java.lang.String, java.lang.String, int, java.lang.String, int, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public static final g m() {
        return p.f71502a.a(Utils.a());
    }

    /* access modifiers changed from: private */
    public static final n0 n() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).q1();
    }

    private final g p() {
        return (g) f2284b.getValue();
    }

    /* access modifiers changed from: private */
    public final n0 q() {
        return (n0) f2285c.getValue();
    }

    private final File u(String str) {
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            int i11 = 1;
            if (parentFile == null || !parentFile.exists()) {
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
            }
            String x10 = FilesKt.x(file);
            String w11 = FilesKt.w(file);
            File file2 = new File(parentFile, file.getName());
            while (file2.exists()) {
                file2 = new File(parentFile, x10 + "_" + i11 + "." + w11);
                i11++;
            }
            return file2;
        } catch (Throwable unused) {
            return new File(str);
        }
    }

    public static /* synthetic */ List y(DownloadUtil downloadUtil, DownloadListBean downloadListBean, Subject subject, String str, String str2, String str3, String str4, String str5, List list, int i11, Object obj) {
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        List list2;
        int i12 = i11;
        if ((i12 & 4) != 0) {
            str6 = null;
        } else {
            str6 = str;
        }
        if ((i12 & 8) != 0) {
            str7 = null;
        } else {
            str7 = str2;
        }
        if ((i12 & 16) != 0) {
            str8 = null;
        } else {
            str8 = str3;
        }
        if ((i12 & 32) != 0) {
            str9 = null;
        } else {
            str9 = str4;
        }
        if ((i12 & 64) != 0) {
            str10 = null;
        } else {
            str10 = str5;
        }
        if ((i12 & 128) != 0) {
            list2 = null;
        } else {
            list2 = list;
        }
        return downloadUtil.x(downloadListBean, subject, str6, str7, str8, str9, str10, list2);
    }

    private final DownloadBean z(DownloadListBean downloadListBean, Subject subject, DownloadItem downloadItem, String str, String str2, String str3, String str4, String str5) {
        String str6;
        String str7;
        String str8;
        String str9;
        String genre;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        Integer num;
        String str15;
        String str16;
        int i11;
        String str17;
        String str18;
        int i12;
        Cover cover;
        String url;
        String url2 = downloadItem.getUrl();
        if (url2 == null) {
            str6 = "";
        } else {
            str6 = url2;
        }
        String resourceId = downloadItem.getResourceId();
        if (resourceId == null) {
            str7 = "";
        } else {
            str7 = resourceId;
        }
        String name = downloadItem.getName();
        if (name == null) {
            str8 = "";
        } else {
            str8 = name;
        }
        Cover cover2 = downloadListBean.getCover();
        if (cover2 == null || (url = cover2.getUrl()) == null) {
            str9 = "";
        } else {
            str9 = url;
        }
        DownloadBean downloadBean = r0;
        DownloadBean downloadBean2 = new DownloadBean(str6, str7, str8, str9, downloadItem.getSize(), (String) null, (String) null, (String) null, (Long) null, (Long) null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, (String) null, (String) null, 0, (String) null, (String) null, 0, 0, 0, (String) null, 0, (String) null, (String) null, false, false, 0, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Long) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, -32, -1, Settings.DEFAULT_INITIAL_WINDOW_SIZE, (DefaultConstructorMarker) null);
        if (subject == null || (genre = subject.getGenre()) == null) {
            genre = downloadListBean.getGenre();
        }
        DownloadBean downloadBean3 = downloadBean;
        downloadBean3.setGenre(genre);
        downloadBean3.setCreateAt(System.currentTimeMillis());
        Integer num2 = null;
        if (subject == null || (cover = subject.getCover()) == null || (str10 = cover.getThumbnail()) == null) {
            Cover cover3 = downloadListBean.getCover();
            if (cover3 != null) {
                str10 = cover3.getThumbnail();
            } else {
                str10 = null;
            }
            if (str10 == null) {
                str10 = "";
            }
        }
        downloadBean3.setThumbnail(str10);
        if (subject == null || (str11 = subject.getGenre()) == null) {
            str11 = downloadListBean.getReleaseDate();
        }
        downloadBean3.setReleaseDate(str11);
        if (subject == null || (str12 = subject.getCountryName()) == null) {
            str12 = downloadListBean.getCountryName();
        }
        downloadBean3.setCountryName(str12);
        if (subject != null) {
            str13 = subject.getRestrictLevel();
        } else {
            str13 = null;
        }
        downloadBean3.setRestrictLevel(str13);
        if (subject != null) {
            str14 = subject.getImdbRate();
        } else {
            str14 = null;
        }
        downloadBean3.setImdbRate(str14);
        if (subject != null) {
            num = subject.getSeNum();
        } else {
            num = null;
        }
        downloadBean3.setSeNum(num);
        if (subject != null) {
            str15 = subject.getSubtitles();
        } else {
            str15 = null;
        }
        downloadBean3.setSubtitles(str15);
        downloadBean3.setDuration(downloadItem.getDuration());
        Cover cover4 = downloadListBean.getCover();
        if (cover4 != null) {
            str16 = cover4.getAverageHueLight();
        } else {
            str16 = null;
        }
        downloadBean3.setAverageHueLight(str16);
        String uploadBy = downloadItem.getUploadBy();
        if (uploadBy == null) {
            uploadBy = "";
        }
        downloadBean3.setUploadBy(uploadBy);
        downloadBean3.setPostId(downloadItem.getPostId());
        Integer epse = downloadItem.getEpse();
        int i13 = 0;
        if (epse != null) {
            i11 = epse.intValue();
        } else {
            i11 = 0;
        }
        downloadBean3.setEpse(i11);
        downloadBean3.setEp(downloadItem.getEp());
        downloadBean3.setSe(downloadItem.getSe());
        Integer resolution = downloadItem.getResolution();
        if (resolution != null) {
            i13 = resolution.intValue();
        }
        downloadBean3.setResolution(i13);
        downloadBean3.setSubjectId(downloadListBean.getSubjectId());
        if (str == null) {
            str17 = downloadListBean.getGroupId();
        } else {
            str17 = str;
        }
        downloadBean3.setGroupId(str17);
        if (str5 == null || str5.length() == 0) {
            str18 = downloadListBean.getTitle();
        } else {
            str18 = str5;
        }
        downloadBean3.setSubjectName(str18);
        downloadBean3.setPageFrom(str2);
        downloadBean3.setLastPageFrom(str3);
        downloadBean3.setOps(str4);
        String sourceUrl = downloadItem.getSourceUrl();
        if (sourceUrl == null) {
            sourceUrl = "";
        }
        downloadBean3.setSourceUrl(sourceUrl);
        downloadBean3.setRequireMemberType(downloadItem.getRequireMemberType());
        downloadBean3.setType(DownloadBean.Companion.c(Integer.valueOf(downloadListBean.getSubjectType())));
        downloadBean3.setSubjectType(downloadListBean.getSubjectType());
        downloadBean3.setSubjectDurationSeconds(downloadListBean.getDurationSeconds());
        Integer totalEpisode = downloadListBean.getTotalEpisode();
        if (totalEpisode != null) {
            i12 = totalEpisode.intValue();
        } else {
            i12 = 1;
        }
        downloadBean3.setTotalEpisode(i12);
        List<DownloadItem> items = downloadListBean.getItems();
        if (items != null) {
            num2 = Integer.valueOf(items.size());
        }
        Intrinsics.e(num2);
        if (num2.intValue() > downloadBean3.getTotalEpisode()) {
            downloadBean3.setMultiresolution(1);
        }
        return downloadBean3;
    }

    public final Pair A(List list, int i11, int i12) {
        int epNum;
        Intrinsics.h(list, "seasons");
        Iterable<ResourcesSeason> iterable = list;
        CollectionsKt.I0(iterable, new DownloadUtil$initGetPositions$$inlined$sortedBy$1());
        int i13 = 0;
        int i14 = 0;
        for (ResourcesSeason resourcesSeason : iterable) {
            Object obj = null;
            if (i12 == 0) {
                List<ResolutionItem> resolutions = resourcesSeason.getResolutions();
                if (resolutions != null) {
                    Iterator it = resolutions.iterator();
                    if (it.hasNext()) {
                        obj = it.next();
                        if (it.hasNext()) {
                            int epNum2 = ((ResolutionItem) obj).getEpNum();
                            do {
                                Object next = it.next();
                                int epNum3 = ((ResolutionItem) next).getEpNum();
                                if (epNum2 < epNum3) {
                                    obj = next;
                                    epNum2 = epNum3;
                                }
                            } while (it.hasNext());
                        }
                    }
                    ResolutionItem resolutionItem = (ResolutionItem) obj;
                    if (resolutionItem != null) {
                        a.f27369a.c("DownloadRes", "initGetPositions,分辨率0  it.epNum:" + resolutionItem.getEpNum() + " ", true);
                        if (resourcesSeason.getSe() < i11) {
                            i13 += resolutionItem.getEpNum();
                        }
                        if (resourcesSeason.getSe() <= i11) {
                            epNum = resolutionItem.getEpNum();
                        }
                    }
                }
            } else {
                List<ResolutionItem> resolutions2 = resourcesSeason.getResolutions();
                if (resolutions2 != null) {
                    Iterator it2 = resolutions2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (((ResolutionItem) next2).getResolution() == i12) {
                            obj = next2;
                            break;
                        }
                    }
                    ResolutionItem resolutionItem2 = (ResolutionItem) obj;
                    if (resolutionItem2 != null) {
                        a.f27369a.c("DownloadRes", "initGetPositions,分辨率0  resolution:" + i12 + " ", true);
                        if (resourcesSeason.getSe() < i11) {
                            i13 += resolutionItem2.getEpNum();
                        }
                        if (resourcesSeason.getSe() <= i11) {
                            epNum = resolutionItem2.getEpNum();
                        }
                    }
                }
            }
            i14 += epNum;
        }
        int i15 = i13 + 1;
        if (i14 < i15) {
            i14 = i15;
        }
        return new Pair(Integer.valueOf(i14), Integer.valueOf(i15));
    }

    public final void B(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "bean");
        if (downloadBean.getDownloadRanges().isEmpty()) {
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new DownloadUtil$initSetDownloadInfoAndRanges$1(downloadBean, (Continuation<? super DownloadUtil$initSetDownloadInfoAndRanges$1>) null), 3, (Object) null);
        }
    }

    public final boolean C(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "data");
        boolean z10 = true;
        if (!downloadBean.isSeriesCollection()) {
            return true;
        }
        for (DownloadBean isCheck : downloadBean.getSeriesList()) {
            if (!isCheck.isCheck()) {
                z10 = false;
            }
        }
        return z10;
    }

    public final boolean D() {
        if (Build.VERSION.SDK_INT > 29) {
            return true;
        }
        try {
            return PermissionUtils.s("android.permission.WRITE_EXTERNAL_STORAGE");
        } catch (Throwable unused) {
            return false;
        }
    }

    public final boolean E(DownloadBean downloadBean) {
        String subjectId;
        String resourceId;
        Object obj;
        Intrinsics.h(downloadBean, "bean");
        if (!(!downloadBean.isVideo() || (subjectId = downloadBean.getSubjectId()) == null || subjectId.length() == 0 || (resourceId = downloadBean.getResourceId()) == null || resourceId.length() == 0)) {
            ConfigBean c11 = f.f2508c.a().c("download_error_opt_off", false);
            if (c11 == null || (obj = c11.getValue()) == null) {
                obj = 0;
            }
            DownloadException exception = downloadBean.getException();
            if (exception != null && exception.getCode() == downloadBean.getPreErrorCode() && Intrinsics.c(obj, 0)) {
                return false;
            }
            if ((downloadBean.isCNDError() || downloadBean.is4xxError()) && downloadBean.getRequestNewSourceCount() < 5) {
                return true;
            }
        }
        return false;
    }

    public final boolean F(Fragment fragment) {
        Intrinsics.h(fragment, "fragment");
        boolean z10 = false;
        for (String shouldShowRequestPermissionRationale : f2286d) {
            if (!fragment.shouldShowRequestPermissionRationale(shouldShowRequestPermissionRationale)) {
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: com.transsion.baselib.db.download.DownloadBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: com.transsion.baselib.db.download.DownloadBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: com.transsion.baselib.db.download.DownloadBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r43v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v11, resolved type: com.transsion.baselib.db.download.DownloadBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v12, resolved type: com.transsion.baselib.db.download.DownloadBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v13, resolved type: com.transsion.baselib.db.download.DownloadBean} */
    /* JADX WARNING: type inference failed for: r2v10, types: [java.lang.String] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.transsion.baselib.db.download.DownloadBean G(com.transsion.moviedetailapi.bean.PostSubjectItem r97) {
        /*
            r96 = this;
            r0 = r97
            java.lang.String r1 = "item"
            kotlin.jvm.internal.Intrinsics.h(r0, r1)
            com.transsion.moviedetailapi.bean.Media r1 = r97.getMedia()
            r2 = 0
            if (r1 == 0) goto L_0x0013
            java.lang.String r1 = r1.getMediaType()
            goto L_0x0014
        L_0x0013:
            r1 = r2
        L_0x0014:
            com.transsion.moviedetailapi.bean.MediaType r3 = com.transsion.moviedetailapi.bean.MediaType.VIDEO
            java.lang.String r3 = r3.getValue()
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r3)
            if (r1 != 0) goto L_0x0035
            com.transsion.moviedetailapi.bean.Media r1 = r97.getMedia()
            if (r1 == 0) goto L_0x002b
            java.lang.String r1 = r1.getMediaType()
            goto L_0x002c
        L_0x002b:
            r1 = r2
        L_0x002c:
            java.lang.String r3 = "VIDEO"
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r3)
            if (r1 != 0) goto L_0x0035
            return r2
        L_0x0035:
            com.transsion.moviedetailapi.bean.Media r1 = r97.getMedia()
            if (r1 == 0) goto L_0x0048
            java.util.List r1 = r1.getVideo()
            if (r1 == 0) goto L_0x0048
            java.lang.Object r1 = kotlin.collections.CollectionsKt.k0(r1)
            com.transsion.moviedetailapi.bean.Video r1 = (com.transsion.moviedetailapi.bean.Video) r1
            goto L_0x0049
        L_0x0048:
            r1 = r2
        L_0x0049:
            if (r1 == 0) goto L_0x0051
            java.lang.String r3 = r1.getUrl()
            r5 = r3
            goto L_0x0052
        L_0x0051:
            r5 = r2
        L_0x0052:
            if (r5 == 0) goto L_0x01d9
            int r3 = r5.length()
            if (r3 != 0) goto L_0x005c
            goto L_0x01d9
        L_0x005c:
            java.lang.String r3 = r97.getTitle()
            if (r3 == 0) goto L_0x006f
            int r3 = r3.length()
            if (r3 != 0) goto L_0x0069
            goto L_0x006f
        L_0x0069:
            java.lang.String r3 = r97.getTitle()
        L_0x006d:
            r7 = r3
            goto L_0x0084
        L_0x006f:
            java.lang.String r3 = r97.getContent()
            if (r3 == 0) goto L_0x0081
            int r3 = r3.length()
            if (r3 != 0) goto L_0x007c
            goto L_0x0081
        L_0x007c:
            java.lang.String r3 = r97.getContent()
            goto L_0x006d
        L_0x0081:
            java.lang.String r3 = ""
            goto L_0x006d
        L_0x0084:
            java.lang.String r3 = r97.getPostId()
            if (r3 != 0) goto L_0x0092
            int r3 = r5.hashCode()
            java.lang.String r3 = java.lang.String.valueOf(r3)
        L_0x0092:
            r6 = r3
            r3 = 0
            java.lang.String r8 = r0.getCoverUrl(r3)
            r9 = 0
            if (r1 == 0) goto L_0x00a8
            java.lang.Integer r4 = r1.getSize()
            if (r4 == 0) goto L_0x00a8
            int r4 = r4.intValue()
            long r11 = (long) r4
            goto L_0x00a9
        L_0x00a8:
            r11 = r9
        L_0x00a9:
            java.lang.String r28 = r97.getPostId()
            if (r1 == 0) goto L_0x00ba
            java.lang.Integer r4 = r1.getDuration()
            if (r4 == 0) goto L_0x00ba
            int r4 = r4.intValue()
            long r9 = (long) r4
        L_0x00ba:
            r13 = 1000(0x3e8, double:4.94E-321)
            long r13 = r13 * r9
            com.transsion.moviedetailapi.bean.Subject r4 = r97.getSubject()
            if (r4 == 0) goto L_0x00ca
            java.lang.String r4 = r4.getSubjectId()
            r35 = r4
            goto L_0x00cc
        L_0x00ca:
            r35 = r2
        L_0x00cc:
            com.transsion.moviedetailapi.bean.Subject r4 = r97.getSubject()
            if (r4 == 0) goto L_0x00d9
            java.lang.String r4 = r4.getTitle()
            r38 = r4
            goto L_0x00db
        L_0x00d9:
            r38 = r2
        L_0x00db:
            com.transsion.moviedetailapi.bean.User r4 = r97.getUser()
            if (r4 == 0) goto L_0x00e5
            java.lang.String r2 = r4.getNickname()
        L_0x00e5:
            r43 = r2
            if (r1 == 0) goto L_0x00f6
            java.lang.Integer r2 = r1.getWidth()
            if (r2 == 0) goto L_0x00f6
            int r2 = r2.intValue()
            r31 = r2
            goto L_0x00f8
        L_0x00f6:
            r31 = r3
        L_0x00f8:
            if (r1 == 0) goto L_0x0107
            java.lang.Integer r2 = r1.getHeight()
            if (r2 == 0) goto L_0x0107
            int r2 = r2.intValue()
            r32 = r2
            goto L_0x0109
        L_0x0107:
            r32 = r3
        L_0x0109:
            if (r1 == 0) goto L_0x0116
            java.lang.Integer r1 = r1.getHeight()
            if (r1 == 0) goto L_0x0116
            int r1 = r1.intValue()
            goto L_0x0117
        L_0x0116:
            r1 = r3
        L_0x0117:
            java.lang.String r65 = r97.getOps()
            r2 = 1
            java.lang.String r56 = r0.getCoverUrl(r2)
            long r22 = java.lang.System.currentTimeMillis()
            long r2 = java.lang.System.currentTimeMillis()
            java.util.UUID r4 = java.util.UUID.randomUUID()
            java.lang.String r48 = r4.toString()
            com.transsion.baselib.db.download.DownloadBean r10 = new com.transsion.baselib.db.download.DownloadBean
            r4 = r10
            java.lang.Long r9 = java.lang.Long.valueOf(r11)
            java.lang.Long r13 = java.lang.Long.valueOf(r13)
            java.lang.Long r14 = java.lang.Long.valueOf(r2)
            r94 = 65535(0xffff, float:9.1834E-41)
            r95 = 0
            r11 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 9
            r20 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r29 = 0
            r30 = 0
            r33 = 0
            r34 = 0
            r36 = 0
            r37 = 0
            r39 = 0
            r41 = 1
            r42 = 0
            r44 = 0
            r45 = 0
            r47 = 0
            r49 = 0
            r51 = 0
            r52 = 0
            r54 = 0
            r55 = 0
            r57 = 0
            r58 = 0
            r59 = 0
            r60 = 1
            r61 = 0
            r62 = 0
            r63 = 0
            r64 = 0
            r66 = 0
            r67 = 0
            r68 = 0
            r69 = 0
            r70 = 0
            r71 = 0
            r72 = 0
            r73 = 0
            r74 = 0
            r75 = 0
            r76 = 0
            r77 = 0
            r78 = 0
            r79 = 0
            r80 = 0
            r81 = 0
            r82 = 0
            r83 = 0
            r84 = 0
            r85 = 0
            r86 = 0
            r87 = 0
            r88 = 0
            r89 = 0
            r90 = 0
            r91 = 0
            r92 = -1234219968(0xffffffffb66f4c40, float:-3.5658159E-6)
            r93 = -2166854(0xffffffffffdeefba, float:NaN)
            java.lang.String r12 = ""
            r2 = r10
            r10 = r28
            r28 = r1
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r17, r18, r19, r20, r22, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r41, r42, r43, r44, r45, r47, r48, r49, r51, r52, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95)
            java.lang.String r0 = com.blankj.utilcode.util.o.j(r97)     // Catch:{ Exception -> 0x01d5 }
            r2.setOriginData(r0)     // Catch:{ Exception -> 0x01d5 }
            goto L_0x01d9
        L_0x01d5:
            r0 = move-exception
            r0.printStackTrace()
        L_0x01d9:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.util.DownloadUtil.G(com.transsion.moviedetailapi.bean.PostSubjectItem):com.transsion.baselib.db.download.DownloadBean");
    }

    public final void H(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "bean");
        downloadBean.setProgress(0);
        for (DownloadRange progress : downloadBean.getDownloadRanges()) {
            progress.setProgress(0);
        }
    }

    public final void I(boolean z10, DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "data");
        if (downloadBean.isSeriesCollection()) {
            downloadBean.setSeriesAllCheck(z10);
            for (DownloadBean check : downloadBean.getSeriesList()) {
                check.setCheck(z10);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x014a  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0174  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x022a  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0253  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x003e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object J(android.content.Context r26, boolean r27, com.transsion.baselib.db.download.DownloadBean r28, java.lang.String r29, int r30, java.lang.String r31, int r32, kotlin.jvm.functions.Function2 r33, kotlin.jvm.functions.Function1 r34, boolean r35, kotlin.coroutines.Continuation r36) {
        /*
            r25 = this;
            r10 = r25
            r0 = r27
            r1 = r28
            r9 = r29
            r11 = r30
            r12 = r31
            r13 = r32
            r2 = r33
            r14 = r34
            r3 = r36
            boolean r4 = r3 instanceof com.transsnet.downloader.util.DownloadUtil$transferFile$1
            if (r4 == 0) goto L_0x0028
            r4 = r3
            com.transsnet.downloader.util.DownloadUtil$transferFile$1 r4 = (com.transsnet.downloader.util.DownloadUtil$transferFile$1) r4
            int r5 = r4.label
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L_0x0028
            int r5 = r5 - r6
            r4.label = r5
        L_0x0026:
            r15 = r4
            goto L_0x002e
        L_0x0028:
            com.transsnet.downloader.util.DownloadUtil$transferFile$1 r4 = new com.transsnet.downloader.util.DownloadUtil$transferFile$1
            r4.<init>(r10, r3)
            goto L_0x0026
        L_0x002e:
            java.lang.Object r3 = r15.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r4 = r15.label
            r16 = 0
            r5 = 2
            java.lang.String r7 = "resource_save"
            r6 = 1
            if (r4 == 0) goto L_0x0084
            if (r4 == r6) goto L_0x007a
            if (r4 == r5) goto L_0x006b
            r0 = 3
            if (r4 == r0) goto L_0x0061
            r0 = 4
            if (r4 != r0) goto L_0x0059
            java.lang.Object r0 = r15.L$1
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r15.L$0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            kotlin.ResultKt.b(r3)
            r14 = r0
            r0 = r10
            r10 = r1
            r1 = r7
            goto L_0x0251
        L_0x0059:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0061:
            java.lang.Object r0 = r15.L$0
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            kotlin.ResultKt.b(r3)
            r10 = r0
            goto L_0x0228
        L_0x006b:
            java.lang.Object r0 = r15.L$1
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r15.L$0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            kotlin.ResultKt.b(r3)
            r14 = r1
            r1 = r7
            goto L_0x0172
        L_0x007a:
            java.lang.Object r0 = r15.L$0
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            kotlin.ResultKt.b(r3)
            r14 = r0
            goto L_0x0148
        L_0x0084:
            r18 = 4
            kotlin.ResultKt.b(r3)
            java.lang.String r3 = r28.getPath()
            if (r3 == 0) goto L_0x0095
            java.lang.String r3 = r28.getRootPath()
            if (r3 != 0) goto L_0x0098
        L_0x0095:
            r0 = r10
            goto L_0x0274
        L_0x0098:
            java.lang.String r19 = r28.getPath()
            kotlin.jvm.internal.Intrinsics.e(r19)
            if (r0 == 0) goto L_0x00a5
            java.lang.String r3 = "下载完成"
        L_0x00a3:
            r4 = r3
            goto L_0x00a8
        L_0x00a5:
            java.lang.String r3 = "下载目录转存"
            goto L_0x00a3
        L_0x00a8:
            java.lang.String r3 = ", targetRootPath = "
            java.lang.String r5 = " targetRootPathType:"
            r20 = r8
            java.lang.String r8 = ", beforeRootPath = "
            java.lang.String r0 = " ，转存到相册 成功 beforeRootPathType:"
            java.lang.String r6 = ""
            r21 = r5
            r5 = 2
            if (r13 == r5) goto L_0x0194
            r36 = r7
            r7 = 3
            if (r13 == r7) goto L_0x00c1
        L_0x00be:
            r0 = r10
            goto L_0x0271
        L_0x00c1:
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            r7.element = r6
            com.transsnet.downloader.y r6 = com.transsnet.downloader.y.f72193a
            com.transsnet.downloader.util.o r1 = new com.transsnet.downloader.util.o
            r1.<init>(r2)
            com.transsnet.downloader.util.p r2 = new com.transsnet.downloader.util.p
            r2.<init>(r7)
            r17 = r2
            r2 = r6
            r6 = r3
            r3 = r26
            r10 = r4
            r4 = r19
            r14 = r21
            r5 = r29
            r21 = r15
            r15 = r6
            r6 = r1
            r1 = r36
            r22 = r7
            r7 = r17
            boolean r2 = r2.i(r3, r4, r5, r6, r7)
            if (r2 == 0) goto L_0x0156
            lg.a$a r2 = lg.a.f27369a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r10)
            r3.append(r0)
            r3.append(r11)
            r3.append(r8)
            r3.append(r9)
            r3.append(r14)
            r3.append(r13)
            r3.append(r15)
            r3.append(r12)
            java.lang.String r0 = r3.toString()
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r3 = 1
            r2.p(r1, r0, r3)
            r0 = r22
            T r0 = r0.element
            r7 = r0
            java.lang.String r7 = (java.lang.String) r7
            r14 = r34
            r15 = r21
            r15.L$0 = r14
            r15.label = r3
            r0 = r25
            r1 = r28
            r2 = r19
            r3 = r29
            r4 = r30
            r5 = r31
            r6 = r32
            r11 = r20
            r8 = r35
            r9 = r15
            java.lang.Object r0 = r0.Q(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            if (r0 != r11) goto L_0x0148
            return r11
        L_0x0148:
            if (r14 == 0) goto L_0x0152
            r0 = 1
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.a(r0)
            r14.invoke(r0)
        L_0x0152:
            r0 = r25
            goto L_0x0271
        L_0x0156:
            r14 = r34
            r11 = r20
            r15 = r21
            r15.L$0 = r14
            r15.L$1 = r10
            r0 = 2
            r15.label = r0
            r0 = r27
            r5 = r28
            r4 = r10
            r10 = r25
            java.lang.Object r0 = r10.P(r5, r0, r15)
            if (r0 != r11) goto L_0x0171
            return r11
        L_0x0171:
            r0 = r4
        L_0x0172:
            if (r14 == 0) goto L_0x017b
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.a(r16)
            r14.invoke(r2)
        L_0x017b:
            lg.a$a r2 = lg.a.f27369a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            java.lang.String r0 = " ，转存到相册 失败"
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r3 = 1
            r2.x(r1, r0, r3)
            goto L_0x00be
        L_0x0194:
            r10 = r0
            r5 = r1
            r1 = r7
            r0 = r21
            r7 = 3
            r24 = r15
            r15 = r3
            r3 = r24
            kotlin.jvm.internal.Ref$ObjectRef r14 = new kotlin.jvm.internal.Ref$ObjectRef
            r14.<init>()
            r14.element = r6
            com.transsnet.downloader.y r6 = com.transsnet.downloader.y.f72193a
            com.transsnet.downloader.util.q r7 = new com.transsnet.downloader.util.q
            r7.<init>(r2)
            com.transsnet.downloader.util.r r2 = new com.transsnet.downloader.util.r
            r2.<init>(r14)
            r21 = r2
            r2 = r6
            r6 = r3
            r3 = r26
            r36 = r14
            r14 = r4
            r4 = r19
            r5 = r29
            r23 = r6
            r6 = r31
            r17 = r1
            r1 = r8
            r8 = r21
            boolean r2 = r2.m(r3, r4, r5, r6, r7, r8)
            if (r2 == 0) goto L_0x0234
            lg.a$a r2 = lg.a.f27369a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r14)
            r3.append(r10)
            r3.append(r11)
            r3.append(r1)
            r3.append(r9)
            r3.append(r0)
            r3.append(r13)
            r3.append(r15)
            r3.append(r12)
            java.lang.String r0 = r3.toString()
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1 = r17
            r3 = 1
            r2.p(r1, r0, r3)
            r0 = r36
            T r0 = r0.element
            r7 = r0
            java.lang.String r7 = (java.lang.String) r7
            r10 = r34
            r15 = r23
            r15.L$0 = r10
            r0 = 3
            r15.label = r0
            r0 = r25
            r1 = r28
            r2 = r19
            r3 = r29
            r4 = r30
            r5 = r31
            r6 = r32
            r8 = r35
            r9 = r15
            java.lang.Object r0 = r0.Q(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r2 = r20
            if (r0 != r2) goto L_0x0228
            return r2
        L_0x0228:
            if (r10 == 0) goto L_0x0152
            r0 = 1
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.a(r0)
            r10.invoke(r0)
            goto L_0x0152
        L_0x0234:
            r10 = r34
            r1 = r17
            r2 = r20
            r15 = r23
            r15.L$0 = r10
            r15.L$1 = r14
            r0 = 4
            r15.label = r0
            r0 = r25
            r3 = r28
            r4 = r2
            r2 = r27
            java.lang.Object r2 = r0.P(r3, r2, r15)
            if (r2 != r4) goto L_0x0251
            return r4
        L_0x0251:
            if (r10 == 0) goto L_0x025a
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.a(r16)
            r10.invoke(r2)
        L_0x025a:
            lg.a$a r2 = lg.a.f27369a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r14)
            java.lang.String r4 = " ，转存到sdcard，转存失败"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r4 = 1
            r2.x(r1, r3, r4)
        L_0x0271:
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        L_0x0274:
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.util.DownloadUtil.J(android.content.Context, boolean, com.transsion.baselib.db.download.DownloadBean, java.lang.String, int, java.lang.String, int, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean i(DownloadBean downloadBean) {
        long j11;
        String path;
        Intrinsics.h(downloadBean, "bean");
        if (downloadBean.getProgress() != 0) {
            Long size = downloadBean.getSize();
            if (size != null) {
                j11 = size.longValue();
            } else {
                j11 = 0;
            }
            if (j11 > 31457280 && (path = downloadBean.getPath()) != null) {
                File file = new File(path);
                long length = file.length();
                if (!file.exists() || length <= 0) {
                    a.f27369a.i("download", "文件不存在，重新下载，fileLength = " + length + ",progress = " + downloadBean.getProgress() + "，path = " + path, true);
                    return true;
                }
                long progress = downloadBean.getProgress() - length;
                if (progress > 5120) {
                    a.f27369a.x("download", "文件已经开始出现异常 name：" + downloadBean.getTitleName(), true);
                }
                if (progress > 10485760) {
                    a.f27369a.i("download", "重新下载，fileLength = " + length + ",progress = " + downloadBean.getProgress() + ",extra = " + progress + "，path = " + path, true);
                    return true;
                }
            }
        }
        return false;
    }

    public final DownloadBean j(Subject subject, String str, String str2, String str3, String str4, String str5) {
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        Long l11;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        Integer num;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        int i11;
        Integer num2;
        int i12;
        String str22;
        ResourceDetectors resourceDetector;
        String resourceLink;
        ResourceDetectors resourceDetector2;
        Integer subjectType;
        ResourceDetectors resourceDetector3;
        Integer resolution;
        ResourceDetectors resourceDetector4;
        Cover cover;
        ResourceDetectors resourceDetector5;
        Cover cover2;
        String title;
        ResourceDetectors resourceDetector6;
        String resourceId;
        ResourceDetectors resourceDetector7;
        String downloadUrl;
        ResourceDetectors resourceDetector8;
        ResourceDetectors resourceDetector9;
        DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
        String str23 = "";
        Long l12 = null;
        if (subject == null || (resourceDetector9 = subject.getResourceDetector()) == null || (str6 = resourceDetector9.getResourceId()) == null) {
            if (subject == null || (resourceDetector8 = subject.getResourceDetector()) == null) {
                str6 = null;
            } else {
                str6 = resourceDetector8.getDownloadUrl();
            }
            if (str6 == null) {
                str6 = str23;
            }
        }
        DownloadBean q11 = a11.q(str6);
        if (q11 != null) {
            a.C0299a.f(a.f27369a, "downloadAna", "single， get download bean from database", false, 4, (Object) null);
        } else {
            if (subject == null || (resourceDetector7 = subject.getResourceDetector()) == null || (downloadUrl = resourceDetector7.getDownloadUrl()) == null) {
                str7 = str23;
            } else {
                str7 = downloadUrl;
            }
            if (subject == null || (resourceDetector6 = subject.getResourceDetector()) == null || (resourceId = resourceDetector6.getResourceId()) == null) {
                str8 = str23;
            } else {
                str8 = resourceId;
            }
            if (subject == null || (title = subject.getTitle()) == null) {
                str9 = str23;
            } else {
                str9 = title;
            }
            if (subject == null || (cover2 = subject.getCover()) == null) {
                str10 = null;
            } else {
                str10 = cover2.getUrl();
            }
            if (subject == null || (resourceDetector5 = subject.getResourceDetector()) == null) {
                l11 = null;
            } else {
                l11 = resourceDetector5.getTotalSize();
            }
            if (subject != null) {
                str11 = subject.getGenre();
            } else {
                str11 = null;
            }
            q11 = new DownloadBean(str7, str8, str9, str10, l11, (String) null, (String) null, (String) null, (Long) null, (Long) null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, (String) null, (String) null, 0, (String) null, (String) null, 0, 0, 0, (String) null, 0, (String) null, (String) null, false, false, 0, str11, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Long) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, -32, -131073, Settings.DEFAULT_INITIAL_WINDOW_SIZE, (DefaultConstructorMarker) null);
            if (subject != null) {
                str12 = subject.getGenre();
            } else {
                str12 = null;
            }
            q11.setGenre(str12);
            if (subject != null) {
                str13 = subject.getRestrictLevel();
            } else {
                str13 = null;
            }
            q11.setRestrictLevel(str13);
            if (subject != null) {
                str14 = subject.getReleaseDate();
            } else {
                str14 = null;
            }
            q11.setReleaseDate(str14);
            if (subject != null) {
                str15 = subject.getImdbRate();
            } else {
                str15 = null;
            }
            q11.setImdbRate(str15);
            if (subject != null) {
                str16 = subject.getCountryName();
            } else {
                str16 = null;
            }
            q11.setCountryName(str16);
            if (subject != null) {
                num = subject.getSeNum();
            } else {
                num = null;
            }
            q11.setSeNum(num);
            if (subject != null) {
                str17 = subject.getSubtitles();
            } else {
                str17 = null;
            }
            q11.setSubtitles(str17);
            if (subject == null || (cover = subject.getCover()) == null) {
                str18 = null;
            } else {
                str18 = cover.getThumbnail();
            }
            q11.setThumbnail(str18);
            if (subject == null || (resourceDetector4 = subject.getResourceDetector()) == null) {
                str19 = null;
            } else {
                str19 = resourceDetector4.getPostId();
            }
            q11.setPostId(str19);
            if (subject != null) {
                str20 = subject.getSubjectId();
            } else {
                str20 = null;
            }
            q11.setSubjectId(str20);
            q11.setGroupId(str4);
            if (subject != null) {
                str21 = subject.getTitle();
            } else {
                str21 = null;
            }
            q11.setSubjectName(str21);
            if (subject == null || (resourceDetector3 = subject.getResourceDetector()) == null || (resolution = resourceDetector3.getResolution()) == null) {
                i11 = 0;
            } else {
                i11 = resolution.intValue();
            }
            q11.setResolution(i11);
            DownloadBean.a aVar = DownloadBean.Companion;
            if (subject != null) {
                num2 = subject.getSubjectType();
            } else {
                num2 = null;
            }
            q11.setType(aVar.c(num2));
            if (subject == null || (subjectType = subject.getSubjectType()) == null) {
                i12 = SubjectType.MOVIE.getValue();
            } else {
                i12 = subjectType.intValue();
            }
            q11.setSubjectType(i12);
            if (subject == null || (resourceDetector2 = subject.getResourceDetector()) == null || (str22 = resourceDetector2.getUploadBy()) == null) {
                if (str5 == null) {
                    str22 = str23;
                } else {
                    str22 = str5;
                }
            }
            q11.setUploadBy(str22);
            if (!(subject == null || (resourceDetector = subject.getResourceDetector()) == null || (resourceLink = resourceDetector.getResourceLink()) == null)) {
                str23 = resourceLink;
            }
            q11.setSourceUrl(str23);
        }
        a.C0299a.f(a.f27369a, "downloadAna", "single， add download task， " + q11, false, 4, (Object) null);
        q11.setCreateAt(System.currentTimeMillis());
        q11.setUpdateTimeStamp(Long.valueOf(System.currentTimeMillis()));
        q11.setPageFrom(str);
        q11.setLastPageFrom(str2);
        q11.setOps(str3);
        String uuid = UUID.randomUUID().toString();
        Intrinsics.g(uuid, "toString(...)");
        q11.setTaskId(uuid);
        if (subject != null) {
            l12 = Long.valueOf(subject.getResourceAboutDuration());
        }
        q11.setDuration(l12);
        return q11;
    }

    public final DownloadBean k(DownloadUrlBean downloadUrlBean, Subject subject, String str, String str2, String str3) {
        String str4;
        String str5;
        String str6;
        String str7;
        Long l11;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        Integer num;
        String str15;
        String str16;
        Integer num2;
        String str17;
        String str18;
        String str19;
        int i11;
        int i12;
        int i13;
        String str20;
        Integer num3;
        int i14;
        String str21;
        String str22;
        Integer subjectType;
        Integer resolution;
        Integer epse;
        Cover cover;
        Cover cover2;
        Cover cover3;
        String name;
        String resourceId;
        String url;
        Intrinsics.h(downloadUrlBean, "urlBean");
        DownloadItem resource = downloadUrlBean.getResource();
        int totalEpisode = downloadUrlBean.getTotalEpisode();
        if (resource == null || (url = resource.getUrl()) == null) {
            str4 = "";
        } else {
            str4 = url;
        }
        if (resource == null || (resourceId = resource.getResourceId()) == null) {
            str5 = "";
        } else {
            str5 = resourceId;
        }
        if (resource == null || (name = resource.getName()) == null) {
            str6 = "";
        } else {
            str6 = name;
        }
        Long l12 = null;
        if (subject == null || (cover3 = subject.getCover()) == null) {
            str7 = null;
        } else {
            str7 = cover3.getUrl();
        }
        if (resource != null) {
            l11 = resource.getSize();
        } else {
            l11 = null;
        }
        if (subject != null) {
            str8 = subject.getGenre();
        } else {
            str8 = null;
        }
        DownloadBean downloadBean = r3;
        DownloadBean downloadBean2 = new DownloadBean(str4, str5, str6, str7, l11, (String) null, (String) null, (String) null, (Long) null, (Long) null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, (String) null, (String) null, 0, (String) null, (String) null, 0, 0, 0, (String) null, 0, (String) null, (String) null, false, false, 0, str8, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Long) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, -32, -131073, Settings.DEFAULT_INITIAL_WINDOW_SIZE, (DefaultConstructorMarker) null);
        if (subject == null || (cover2 = subject.getCover()) == null) {
            str9 = null;
        } else {
            str9 = cover2.getThumbnail();
        }
        DownloadBean downloadBean3 = downloadBean;
        downloadBean3.setThumbnail(str9);
        if (subject != null) {
            str10 = subject.getGenre();
        } else {
            str10 = null;
        }
        downloadBean3.setGenre(str10);
        if (subject != null) {
            str11 = subject.getRestrictLevel();
        } else {
            str11 = null;
        }
        downloadBean3.setRestrictLevel(str11);
        if (subject != null) {
            str12 = subject.getReleaseDate();
        } else {
            str12 = null;
        }
        downloadBean3.setReleaseDate(str12);
        if (subject != null) {
            str13 = subject.getImdbRate();
        } else {
            str13 = null;
        }
        downloadBean3.setImdbRate(str13);
        if (subject != null) {
            str14 = subject.getCountryName();
        } else {
            str14 = null;
        }
        downloadBean3.setCountryName(str14);
        if (subject != null) {
            num = subject.getSeNum();
        } else {
            num = null;
        }
        downloadBean3.setSeNum(num);
        if (subject != null) {
            str15 = subject.getSubtitles();
        } else {
            str15 = null;
        }
        downloadBean3.setSubtitles(str15);
        if (subject == null || (cover = subject.getCover()) == null) {
            str16 = null;
        } else {
            str16 = cover.getAverageHueLight();
        }
        downloadBean3.setAverageHueLight(str16);
        if (subject != null) {
            num2 = subject.getDurationSeconds();
        } else {
            num2 = null;
        }
        downloadBean3.setSubjectDurationSeconds(num2);
        if (resource == null || (str17 = resource.getUploadBy()) == null) {
            str17 = "";
        }
        downloadBean3.setUploadBy(str17);
        if (resource == null || (str18 = resource.getSourceUrl()) == null) {
            str18 = "";
        }
        downloadBean3.setSourceUrl(str18);
        if (resource != null) {
            str19 = resource.getPostId();
        } else {
            str19 = null;
        }
        downloadBean3.setPostId(str19);
        int i15 = 0;
        if (resource == null || (epse = resource.getEpse()) == null) {
            i11 = 0;
        } else {
            i11 = epse.intValue();
        }
        downloadBean3.setEpse(i11);
        if (resource != null) {
            i12 = resource.getEp();
        } else {
            i12 = 0;
        }
        downloadBean3.setEp(i12);
        if (resource != null) {
            i13 = resource.getSe();
        } else {
            i13 = 0;
        }
        downloadBean3.setSe(i13);
        if (!(resource == null || (resolution = resource.getResolution()) == null)) {
            i15 = resolution.intValue();
        }
        downloadBean3.setResolution(i15);
        if (subject != null) {
            str20 = subject.getSubjectId();
        } else {
            str20 = null;
        }
        downloadBean3.setSubjectId(str20);
        DownloadBean.a aVar = DownloadBean.Companion;
        if (subject != null) {
            num3 = subject.getSubjectType();
        } else {
            num3 = null;
        }
        downloadBean3.setType(aVar.c(num3));
        if (subject == null || (subjectType = subject.getSubjectType()) == null) {
            i14 = SubjectType.MOVIE.getValue();
        } else {
            i14 = subjectType.intValue();
        }
        downloadBean3.setSubjectType(i14);
        downloadBean3.setTotalEpisode(totalEpisode);
        downloadBean3.setCreateAt(System.currentTimeMillis());
        downloadBean3.setUpdateTimeStamp(Long.valueOf(System.currentTimeMillis()));
        if (subject != null) {
            str21 = subject.getTitle();
        } else {
            str21 = null;
        }
        if (str21 == null || str21.length() == 0) {
            str22 = downloadUrlBean.getName();
        } else if (subject != null) {
            str22 = subject.getTitle();
        } else {
            str22 = null;
        }
        downloadBean3.setSubjectName(str22);
        downloadBean3.setPageFrom(str);
        downloadBean3.setLastPageFrom(str2);
        downloadBean3.setOps(str3);
        String uuid = UUID.randomUUID().toString();
        Intrinsics.g(uuid, "toString(...)");
        downloadBean3.setTaskId(uuid);
        if (subject != null) {
            l12 = Long.valueOf(subject.getResourceAboutDuration());
        }
        downloadBean3.setDuration(l12);
        return downloadBean3;
    }

    public final PostSubjectItem l(DownloadBean downloadBean) {
        Video video;
        List<Video> video2;
        Intrinsics.h(downloadBean, "bean");
        String originData = downloadBean.getOriginData();
        Integer num = null;
        if (!(originData == null || originData.length() == 0)) {
            try {
                PostSubjectItem postSubjectItem = (PostSubjectItem) o.d(downloadBean.getOriginData(), PostSubjectItem.class);
                if (postSubjectItem != null) {
                    Media media = postSubjectItem.getMedia();
                    if (media == null || (video2 = media.getVideo()) == null) {
                        video = null;
                    } else {
                        video = (Video) CollectionsKt.k0(video2);
                    }
                    if (video != null) {
                        video.setUrl(downloadBean.getPath());
                    }
                    return postSubjectItem;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        String path = downloadBean.getPath();
        int videoWidth = downloadBean.getVideoWidth();
        int videoHeight = downloadBean.getVideoHeight();
        Long duration = downloadBean.getDuration();
        if (duration != null) {
            num = Integer.valueOf((int) duration.longValue());
        }
        Media media2 = new Media((List<Audio>) null, new Cover((Integer) null, (Integer) null, (Integer) null, downloadBean.getCover(), (String) null, downloadBean.getThumbnail(), (GifBean) null, (String) null, (String) null, 471, (DefaultConstructorMarker) null), (FirstFrame) null, (List<Image>) null, MediaType.VIDEO.getValue(), CollectionsKt.e(new Video((Integer) null, (Integer) null, num, (Integer) null, Integer.valueOf(videoHeight), (Integer) null, path, Integer.valueOf(videoWidth))), (Video) null);
        String subjectId = downloadBean.getSubjectId();
        String subjectName = downloadBean.getSubjectName();
        int subjectType = downloadBean.getSubjectType();
        String releaseDate = downloadBean.getReleaseDate();
        if (releaseDate == null) {
            releaseDate = c0.i(downloadBean.getCreateAt(), "yyyy-MM-dd");
        }
        Subject subject = r34;
        Subject subject2 = new Subject(subjectId, Integer.valueOf(subjectType), subjectName, (String) null, (Cover) null, releaseDate, (String) null, (String) null, (Integer) null, downloadBean.getGenre(), (List) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, (String) null, (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (SubjectGameInfo) null, (String) null, (List) null, (String) null, (String) null, 0, (Long) null, (Integer) null, (LayoutStyle) null, (PlayUrl) null, (Boolean) null, (VipInfo) null, -552, 134217727, (DefaultConstructorMarker) null);
        return new PostSubjectItem((String) null, String.valueOf(downloadBean.getCreateAt()), (Group) null, (Boolean) null, (Boolean) null, (Link) null, media2, downloadBean.getPostId(), (Stat) null, (Integer) null, subject, (Integer) null, downloadBean.getTitleName(), (String) null, (User) null, (String) null, (String) null, (Integer) null, (String) null, false, (Float) null, (Float) null, (String) null, (String) null, false, (List) null, false, (BiddingNativeManager) null, true, false, false, false, (CommentBean) null, -268440771, 1, (DefaultConstructorMarker) null);
    }

    public final long o(DownloadBean downloadBean) {
        Long duration;
        Intrinsics.h(downloadBean, "bean");
        if (downloadBean.getDuration() != null && ((duration = downloadBean.getDuration()) == null || duration.longValue() != 0)) {
            Long duration2 = downloadBean.getDuration();
            Intrinsics.e(duration2);
            long longValue = duration2.longValue() - 3600000;
            if (longValue > 0) {
                long j11 = ((((long) 46080) * longValue) / 60000) + 5242880;
                if (j11 > 9437184) {
                    return 9437184;
                }
                return j11;
            }
            long abs = 5242880 - ((((long) 87040) * Math.abs(longValue)) / 60000);
            if (abs < 3145728) {
                return 3145728;
            }
            return abs;
        } else if (downloadBean.getType() != 2) {
            return 5242880;
        } else {
            return 7864320;
        }
    }

    public final int r(DownloadBean downloadBean) {
        Integer num;
        if (downloadBean != null) {
            num = Integer.valueOf(downloadBean.getType());
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 1) {
            return R$mipmap.home_ic_audio_white;
        }
        if (num == null || num.intValue() != 3) {
            return R$mipmap.home_ic_movie_white;
        }
        if (downloadBean.isShotTV()) {
            return R$mipmap.home_ic_short_tv_white;
        }
        return R$mipmap.home_ic_tv_white;
    }

    public final String s(DownloadBean downloadBean) {
        File parentFile;
        Intrinsics.h(downloadBean, "bean");
        String replace = new Regex("[\\\\/:#*?\"<>|&,]").replace((CharSequence) downloadBean.getFileName(), "");
        String f12 = StringsKt.f1(StringsKt.h1(downloadBean.getUrl(), UrlUtils.QUESTION_MARK, (String) null, 2, (Object) null), ".", (String) null, 2, (Object) null);
        if (f12.length() == 0) {
            f12 = "mp4";
        }
        DownloadEsHelper.a aVar = DownloadEsHelper.f2194m;
        String absolutePath = u((aVar.a().h().getAbsolutePath() + File.separatorChar + replace) + "." + f12).getAbsolutePath();
        downloadBean.setRootPath(aVar.a().t());
        downloadBean.setRootPathType(aVar.a().u());
        File file = new File(absolutePath);
        if (!file.exists()) {
            try {
                Result.Companion companion = Result.Companion;
                File parentFile2 = file.getParentFile();
                if (!(parentFile2 == null || !(!parentFile2.exists()) || (parentFile = file.getParentFile()) == null)) {
                    parentFile.mkdirs();
                }
                Result.m1constructorimpl(Boolean.valueOf(file.createNewFile()));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
        Intrinsics.e(absolutePath);
        return absolutePath;
    }

    public final int t(List list, int i11) {
        Object obj;
        Object obj2;
        List<ResolutionItem> resolutions;
        Intrinsics.h(list, "seasons");
        Iterator it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (((ResourcesSeason) obj2).getSe() == i11) {
                break;
            }
        }
        ResourcesSeason resourcesSeason = (ResourcesSeason) obj2;
        if (resourcesSeason == null || (resolutions = resourcesSeason.getResolutions()) == null) {
            return 0;
        }
        Iterator it2 = resolutions.iterator();
        if (it2.hasNext()) {
            obj = it2.next();
            if (it2.hasNext()) {
                int epNum = ((ResolutionItem) obj).getEpNum();
                do {
                    Object next = it2.next();
                    int epNum2 = ((ResolutionItem) next).getEpNum();
                    if (epNum < epNum2) {
                        obj = next;
                        epNum = epNum2;
                    }
                } while (it2.hasNext());
            }
        }
        ResolutionItem resolutionItem = (ResolutionItem) obj;
        if (resolutionItem != null) {
            return resolutionItem.getResolution();
        }
        return 0;
    }

    public final String[] v() {
        return f2286d;
    }

    public final int w(List list) {
        int i11;
        if (list == null) {
            return 0;
        }
        Iterator it = list.iterator();
        int i12 = 0;
        while (it.hasNext()) {
            DownloadBean downloadBean = (DownloadBean) it.next();
            if (downloadBean.getStatus() != 10) {
                i11 = 1;
            } else if (downloadBean.isSeriesAllCheck()) {
                i11 = downloadBean.getSeriesList().size();
            } else {
                int i13 = 0;
                for (DownloadBean isCheck : downloadBean.getSeriesList()) {
                    if (isCheck.isCheck()) {
                        i13++;
                    }
                }
                i11 = i13;
            }
            i12 += i11;
        }
        return i12;
    }

    public final List x(DownloadListBean downloadListBean, Subject subject, String str, String str2, String str3, String str4, String str5, List list) {
        List<DownloadItem> items;
        DownloadBean downloadBean;
        Object obj;
        ArrayList arrayList = new ArrayList();
        if (!(downloadListBean == null || (items = downloadListBean.getItems()) == null)) {
            for (DownloadItem downloadItem : items) {
                if (list == null || !(!list.isEmpty())) {
                    downloadBean = f2283a.z(downloadListBean, subject, downloadItem, str, str2, str3, str4, str5);
                } else {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (Intrinsics.c(((DownloadBean) obj).getResourceId(), downloadItem.getResourceId())) {
                            break;
                        }
                    }
                    downloadBean = (DownloadBean) obj;
                    if (downloadBean == null) {
                        downloadBean = f2283a.z(downloadListBean, subject, downloadItem, str, str2, str3, str4, str5);
                    }
                }
                downloadBean.setVipInfo(downloadListBean.getVipInfo());
                arrayList.add(downloadBean);
            }
        }
        return arrayList;
    }
}
