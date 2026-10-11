/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.data;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.music.MusicLikedDbBean;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.videodetail.music.bean.LikeListActionEnum;
import com.transsion.videodetail.music.bean.MusicLikedMultiItemEntity;
import com.transsion.videodetail.music.bean.MusicLikedRemoteBean;
import com.transsion.videodetail.music.bean.MusicLikedRemoteItemBean;
import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel$clickLikedMusic$1;
import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel$getDownloadEntity$1;
import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel$getLocalMusicLiked$1;
import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel$getMusicLiked$1;
import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel$getMusicLikedEntity$1;
import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel$isDownload$1;
import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel$isLiked$1;
import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel$likedMusic$1;
import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel$loadLocalData$1;
import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel$loadNetData$1;
import com.transsion.videodetail.music.data.a;
import com.transsion.videodetail.music.data.a$a;
import com.transsion.videodetail.music.data.b;
import com.transsion.videodetail.music.data.c;
import com.transsion.videodetail.music.data.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

public final class MusicLikedFragmentViewModel
extends t0 {
    private String a = "0";
    private final List b;
    private final Lazy c;
    private final Lazy d;
    private final Lazy e;
    private final b0 f;
    private final b0 g;

    public MusicLikedFragmentViewModel() {
        Object object = new ArrayList();
        this.b = object;
        object = new b();
        this.c = object = LazyKt.b((Function0)object);
        object = new c();
        this.d = object = LazyKt.b((Function0)object);
        object = new d();
        this.e = object = LazyKt.b((Function0)object);
        this.f = object = new b0();
        this.g = object = new b0();
    }

    private final oj.a A() {
        return (oj.a)this.c.getValue();
    }

    private final Object D(MusicLikedRemoteItemBean object, Continuation object2) {
        if (object != null) {
            oj.a a9 = this.A();
            object = this.q((MusicLikedRemoteItemBean)object);
            if ((object = a9.f((MusicLikedDbBean)object, (Continuation)object2)) == (object2 = IntrinsicsKt.f())) {
                return object;
            }
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    private final Object H(Continuation var1_1) {
        block10: {
            block7: {
                block8: {
                    block9: {
                        var2_2 = var1_1 instanceof MusicLikedFragmentViewModel$loadLocalData$1;
                        if (!var2_2) ** GOTO lbl-1000
                        var3_3 = var1_1;
                        var3_3 = (MusicLikedFragmentViewModel$loadLocalData$1)var1_1;
                        var4_4 = var3_3.label;
                        var5_5 = -1 << -1;
                        var6_6 = var4_4 & var5_5;
                        if (var6_6 != 0) {
                            var3_3.label = var4_4 -= var5_5;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var3_3 = new MusicLikedFragmentViewModel$loadLocalData$1(this, (Continuation)var1_1);
                        }
                        var1_1 = var3_3.result;
                        var7_7 = IntrinsicsKt.f();
                        var5_5 = var3_3.label;
                        var6_6 = 2;
                        var8_8 = 1;
                        if (var5_5 == 0) break block7;
                        if (var5_5 == var8_8) break block8;
                        if (var5_5 != var6_6) break block9;
                        var9_9 = (MusicLikedDbBean)var3_3.L$3;
                        var10_10 = (MusicLikedDbBean)var3_3.L$2;
                        var11_11 = (Iterator<T>)var3_3.L$1;
                        var12_12 = (List)var3_3.L$0;
                        ResultKt.b(var1_1);
                        var13_13 = var11_11;
                        var14_14 = var12_12;
                        var11_11 = var10_10;
                        ** GOTO lbl62
                    }
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                ResultKt.b(var1_1);
                break block10;
            }
            ResultKt.b(var1_1);
            var1_1 = this.A();
            var3_3.label = var8_8;
            var1_1 = var1_1.c(var3_3);
            if (var1_1 == var7_7) {
                return var7_7;
            }
        }
        var1_1 = (List)var1_1;
        var9_9 = new ArrayList();
        var11_11 = var1_1 = ((Iterable)var1_1).iterator();
        var12_12 = var9_9;
        while (var15_15 = var11_11.hasNext()) {
            var9_9 = var1_1 = var11_11.next();
            var9_9 = (MusicLikedDbBean)var1_1;
            var1_1 = this.u();
            var10_10 = var9_9.getSubjectId();
            var3_3.L$0 = var12_12;
            var3_3.L$1 = var11_11;
            var3_3.L$2 = var9_9;
            var3_3.L$3 = var9_9;
            var3_3.label = var6_6;
            if ((var1_1 = var1_1.E((String)var10_10, var3_3)) == var7_7) {
                return var7_7;
            }
            var13_13 = var11_11;
            var14_14 = var12_12;
            var11_11 = var9_9;
lbl62:
            // 2 sources

            var1_1 = (DownloadBean)var1_1;
            if (var1_1 != null) {
                var1_1 = var1_1.getPath();
            } else {
                var15_15 = false;
                var1_1 = null;
            }
            var9_9.setPath((String)var1_1);
            var16_16 = 6;
            var10_10 = var1_1;
            var1_1 = new MusicLikedMultiItemEntity((MusicLikedDbBean)var11_11, 0, null, var16_16, null);
            var14_14.add(var1_1);
            var11_11 = var13_13;
            var12_12 = var14_14;
        }
        this.g.n(var12_12);
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object I(Continuation var1_1) {
        block24: {
            block23: {
                block28: {
                    block25: {
                        block27: {
                            block26: {
                                block29: {
                                    var2_3 = var1_1 instanceof MusicLikedFragmentViewModel$loadNetData$1;
                                    if (!var2_3) ** GOTO lbl-1000
                                    var3_4 = var1_1;
                                    var3_4 = (MusicLikedFragmentViewModel$loadNetData$1)var1_1;
                                    var4_5 = var3_4.label;
                                    var5_6 = -1 << -1;
                                    var6_7 = var4_5 & var5_6;
                                    if (var6_7 != 0) {
                                        var3_4.label = var4_5 -= var5_6;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        var3_4 = new MusicLikedFragmentViewModel$loadNetData$1(this, (Continuation)var1_1);
                                    }
                                    var1_1 = var3_4.result;
                                    var7_8 = IntrinsicsKt.f();
                                    var4_5 = var3_4.label;
                                    var8_9 = 4;
                                    var9_10 = 3;
                                    var10_11 = 2;
                                    var11_12 = 1;
                                    if (var4_5 == 0) break block29;
                                    if (var4_5 == var11_12) ** GOTO lbl36
                                    if (var4_5 != var10_11) {
                                        if (var4_5 != var9_10) {
                                            if (var4_5 != var8_9) {
                                                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                throw var1_1;
                                            } else {
                                                ** GOTO lbl-1000
                                            }
                                        }
                                    } else lbl-1000:
                                    // 3 sources

                                    {
                                        try {
                                            ResultKt.b(var1_1);
                                            break block23;
                                        }
                                        finally {
                                            break block24;
                                        }
                                    }
                                    var12_13 = (List)var3_4.L$0;
                                    ResultKt.b(var1_1);
                                    break block25;
lbl36:
                                    // 1 sources

                                    ResultKt.b(var1_1);
                                    break block26;
                                }
                                ResultKt.b(var1_1);
                                var1_1 = Result.Companion;
                                var1_1 = kx.a.a;
                                var12_13 = this.t();
                                var13_14 = this.a;
                                var14_15 = new StringBuilder();
                                var14_15.append((String)var12_13);
                                var12_13 = " --> loadNetData() --> \u83b7\u53d6\u670d\u52a1\u7aef\u7684\u6570\u636e --> page = ";
                                var14_15.append((String)var12_13);
                                var14_15.append((String)var13_14);
                                var12_13 = var14_15.toString();
                                var1_1.a((String)var12_13);
                                var12_13 = this.z();
                                var13_14 = this.a;
                                var3_4.label = var11_12;
                                var6_7 = 0;
                                var14_15 = null;
                                var15_16 = 6;
                                var1_1 = a$a.a(var12_13, (String)var13_14, 0, null, (Continuation)var3_4, var15_16, null);
                                if (var1_1 != var7_8) break block26;
                                return var7_8;
                            }
                            var1_1 = (BaseDto)var1_1;
                            var12_13 = var1_1.getData();
                            var12_13 = (MusicLikedRemoteBean)var12_13;
                            if (var12_13 != null && (var12_13 = var12_13.getItems()) != null) {
                                var13_14 = this.b;
                                var12_13 = (Collection)var12_13;
                                var4_5 = (int)var13_14.addAll(var12_13);
                                Boxing.a((boolean)var4_5);
                            }
                            var12_13 = var1_1.getData();
                            if ((var12_13 = (MusicLikedRemoteBean)var12_13) != null && (var12_13 = var12_13.getPager()) != null) {
                                var12_13 = var12_13.getHasMore();
                                var13_14 = Boxing.a((boolean)var11_12);
                                var4_5 = Intrinsics.c(var12_13, var13_14);
                            } else {
                                var4_5 = 0;
                                var12_13 = null;
                            }
                            if (var4_5 == 0) break block27;
                            var1_1 = var1_1.getData();
                            if ((var1_1 = (MusicLikedRemoteBean)var1_1) != null && (var1_1 = var1_1.getPager()) != null) {
                                var1_1 = var1_1.getNextPage();
                            } else {
                                var16_17 = false;
                                var1_1 = null;
                            }
                            this.a = var1_1 = String.valueOf(var1_1);
                            var3_4.label = var10_11;
                            var1_1 = this.I((Continuation)var3_4);
                            if (var1_1 == var7_8) {
                                return var7_8;
                            }
                            break block23;
                        }
                        try {
                            var1_1 = this.b;
                            var1_1 = (Iterable)var1_1;
                            var5_6 = 10;
                            var5_6 = CollectionsKt.v((Iterable)var1_1, var5_6);
                            var12_13 = new ArrayList(var5_6);
                            var1_1 = var1_1.iterator();
                            while ((var5_6 = (int)var1_1.hasNext()) != 0) {
                                var13_14 = var1_1.next();
                                var13_14 = (MusicLikedRemoteItemBean)var13_14;
                                var13_14 = this.q((MusicLikedRemoteItemBean)var13_14);
                                var12_13.add(var13_14);
                            }
                            var16_18 = var12_13.isEmpty();
                            if (var16_18) break block28;
                            var1_1 = this.A();
                            var3_4.L$0 = var12_13;
                            var3_4.label = var9_10;
                            if ((var1_1 = var1_1.b((List)var12_13, (Continuation)var3_4)) != var7_8) break block25;
                            return var7_8;
                        }
                        catch (Throwable var1_2) {}
                    }
                    var1_1 = kx.a.a;
                    var13_14 = this.t();
                    var4_5 = var12_13.size();
                    var14_15 = new StringBuilder();
                    var14_15.append((String)var13_14);
                    var13_14 = " --> loadNetData() --> \u6570\u636e\u5e93\u5199\u5165\u6210\u529f --> size = ";
                    var14_15.append((String)var13_14);
                    var14_15.append(var4_5);
                    var12_13 = var14_15.toString();
                    var1_1.a((String)var12_13);
                    var3_4.L$0 = null;
                    var3_4.label = var8_9;
                    var1_1 = this.H((Continuation)var3_4);
                    if (var1_1 != var7_8) break block23;
                    return var7_8;
                }
                var1_1 = kx.a.a;
                var3_4 = this.t();
                var12_13 = new StringBuilder();
                var12_13.append((String)var3_4);
                var3_4 = " --> loadNetData() --> \u672c\u5730\u548c\u670d\u52a1\u7aef\u90fd\u6ca1\u6570\u636e";
                var12_13.append((String)var3_4);
                var3_4 = var12_13.toString();
                var1_1.c((String)var3_4);
                var1_1 = this.g;
                var1_1.n(null);
            }
            var1_1 = Unit.a;
            return Result.constructor-impl(var1_1);
        }
        var3_4 = Result.Companion;
        var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        var1_1 = Result.exceptionOrNull-impl(var1_1);
        if (var1_1 == null) {
            return Unit.a;
        }
        var3_4 = kx.a.a;
        var12_13 = this.t();
        var1_1 = var1_1.getMessage();
        var13_14 = new StringBuilder();
        var13_14.append((String)var12_13);
        var12_13 = " --> loadNetData() --> \u7f51\u7edc\u8bf7\u6c42\u5f02\u5e38 --> ";
        var13_14.append((String)var12_13);
        var13_14.append((String)var1_1);
        var1_1 = var13_14.toString();
        var3_4.b((String)var1_1);
        var1_1 = this.g;
        var1_1.n(null);
        return Unit.a;
    }

    private static final a J() {
        return (a)zg.c.e.a().h(a.class);
    }

    private static final oj.a K() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).t1();
    }

    public static /* synthetic */ oj.a b() {
        return MusicLikedFragmentViewModel.K();
    }

    public static /* synthetic */ a c() {
        return MusicLikedFragmentViewModel.J();
    }

    public static /* synthetic */ lj.c d() {
        return MusicLikedFragmentViewModel.s();
    }

    public static final /* synthetic */ Object e(MusicLikedFragmentViewModel musicLikedFragmentViewModel, MusicLikedRemoteItemBean musicLikedRemoteItemBean, Continuation continuation) {
        return musicLikedFragmentViewModel.r(musicLikedRemoteItemBean, continuation);
    }

    public static final /* synthetic */ String f(MusicLikedFragmentViewModel musicLikedFragmentViewModel) {
        return musicLikedFragmentViewModel.t();
    }

    public static final /* synthetic */ lj.c g(MusicLikedFragmentViewModel musicLikedFragmentViewModel) {
        return musicLikedFragmentViewModel.u();
    }

    public static final /* synthetic */ b0 h(MusicLikedFragmentViewModel musicLikedFragmentViewModel) {
        return musicLikedFragmentViewModel.f;
    }

    public static final /* synthetic */ void i(MusicLikedFragmentViewModel musicLikedFragmentViewModel) {
        musicLikedFragmentViewModel.x();
    }

    public static final /* synthetic */ a j(MusicLikedFragmentViewModel musicLikedFragmentViewModel) {
        return musicLikedFragmentViewModel.z();
    }

    public static final /* synthetic */ oj.a k(MusicLikedFragmentViewModel musicLikedFragmentViewModel) {
        return musicLikedFragmentViewModel.A();
    }

    public static final /* synthetic */ List l(MusicLikedFragmentViewModel musicLikedFragmentViewModel) {
        return musicLikedFragmentViewModel.b;
    }

    public static final /* synthetic */ Object m(MusicLikedFragmentViewModel musicLikedFragmentViewModel, MusicLikedRemoteItemBean musicLikedRemoteItemBean, Continuation continuation) {
        return musicLikedFragmentViewModel.D(musicLikedRemoteItemBean, continuation);
    }

    public static final /* synthetic */ Object n(MusicLikedFragmentViewModel musicLikedFragmentViewModel, Continuation continuation) {
        return musicLikedFragmentViewModel.H(continuation);
    }

    public static final /* synthetic */ Object o(MusicLikedFragmentViewModel musicLikedFragmentViewModel, Continuation continuation) {
        return musicLikedFragmentViewModel.I(continuation);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final MusicLikedDbBean q(MusicLikedRemoteItemBean object) {
        MusicLikedDbBean musicLikedDbBean;
        int n8;
        Object object2 = ((MusicLikedRemoteItemBean)object).getSubjectId();
        if (object2 == null) {
            object2 = "";
        }
        String string2 = object2;
        String string3 = ((MusicLikedRemoteItemBean)object).getTitle();
        object2 = ((MusicLikedRemoteItemBean)object).getCover();
        if (object2 != null) {
            object2 = ((Cover)object2).getUrl();
        } else {
            n8 = 0;
            object2 = null;
        }
        Object object3 = object2;
        String string4 = ((MusicLikedRemoteItemBean)object).getCountryName();
        String string5 = ((MusicLikedRemoteItemBean)object).getGenre();
        String string6 = ((MusicLikedRemoteItemBean)object).getReleaseDate();
        object2 = ((MusicLikedRemoteItemBean)object).getDurationSeconds();
        if (object2 != null) {
            n8 = (Integer)object2;
        } else {
            n8 = 0;
            object2 = null;
        }
        int n9 = n8;
        String string7 = ((MusicLikedRemoteItemBean)object).getSingerName();
        String string8 = ((MusicLikedRemoteItemBean)object).getSingerAvatar();
        object = ((MusicLikedRemoteItemBean)object).getLikeTime();
        long l8 = object != null ? (Long)object : System.currentTimeMillis();
        object2 = musicLikedDbBean;
        return new MusicLikedDbBean(string2, string3, (String)object3, string4, string5, string6, n9, string7, string8, "", l8);
    }

    private final Object r(MusicLikedRemoteItemBean object, Continuation object2) {
        if (object != null) {
            oj.a a9 = this.A();
            if ((object = ((MusicLikedRemoteItemBean)object).getSubjectId()) == null) {
                object = "";
            }
            if ((object = a9.d((String)object, (Continuation)object2)) == (object2 = IntrinsicsKt.f())) {
                return object;
            }
        }
        return Unit.a;
    }

    private static final lj.c s() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).p1();
    }

    private final String t() {
        String string2 = MusicLikedFragmentViewModel.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final lj.c u() {
        return (lj.c)this.d.getValue();
    }

    private final void x() {
        n0 n02 = u0.a(this);
        MusicLikedFragmentViewModel$getLocalMusicLiked$1 musicLikedFragmentViewModel$getLocalMusicLiked$1 = new MusicLikedFragmentViewModel$getLocalMusicLiked$1(this, null);
        i.d(n02, null, null, musicLikedFragmentViewModel$getLocalMusicLiked$1, 3, null);
    }

    private final a z() {
        return (a)this.e.getValue();
    }

    public final void B(String string2, Function1 function1) {
        Intrinsics.h(function1, "callback");
        n0 n02 = u0.a(this);
        MusicLikedFragmentViewModel$getMusicLikedEntity$1 musicLikedFragmentViewModel$getMusicLikedEntity$1 = new MusicLikedFragmentViewModel$getMusicLikedEntity$1(this, string2, function1, null);
        i.d(n02, null, null, musicLikedFragmentViewModel$getMusicLikedEntity$1, 3, null);
    }

    public final LiveData C() {
        return this.g;
    }

    public final void E(String string2, Function1 function1) {
        Intrinsics.h(function1, "callback");
        n0 n02 = u0.a(this);
        MusicLikedFragmentViewModel$isDownload$1 musicLikedFragmentViewModel$isDownload$1 = new MusicLikedFragmentViewModel$isDownload$1(this, string2, function1, null);
        i.d(n02, null, null, musicLikedFragmentViewModel$isDownload$1, 3, null);
    }

    public final void F(String string2, Function1 function1) {
        Intrinsics.h(function1, "callback");
        n0 n02 = u0.a(this);
        MusicLikedFragmentViewModel$isLiked$1 musicLikedFragmentViewModel$isLiked$1 = new MusicLikedFragmentViewModel$isLiked$1(this, string2, function1, null);
        i.d(n02, null, null, musicLikedFragmentViewModel$isLiked$1, 3, null);
    }

    public final void G(String string2, LikeListActionEnum likeListActionEnum) {
        Intrinsics.h((Object)likeListActionEnum, "action");
        n0 n02 = u0.a(this);
        MusicLikedFragmentViewModel$likedMusic$1 musicLikedFragmentViewModel$likedMusic$1 = new MusicLikedFragmentViewModel$likedMusic$1(string2, likeListActionEnum, this, null);
        i.d(n02, null, null, musicLikedFragmentViewModel$likedMusic$1, 3, null);
    }

    public final void p(Subject subject) {
        Intrinsics.h(subject, "subject");
        n0 n02 = u0.a(this);
        MusicLikedFragmentViewModel$clickLikedMusic$1 musicLikedFragmentViewModel$clickLikedMusic$1 = new MusicLikedFragmentViewModel$clickLikedMusic$1(subject, this, null);
        i.d(n02, null, null, musicLikedFragmentViewModel$clickLikedMusic$1, 3, null);
    }

    public final void v(String string2, Function1 function1) {
        Intrinsics.h(function1, "callback");
        n0 n02 = u0.a(this);
        MusicLikedFragmentViewModel$getDownloadEntity$1 musicLikedFragmentViewModel$getDownloadEntity$1 = new MusicLikedFragmentViewModel$getDownloadEntity$1(this, string2, function1, null);
        i.d(n02, null, null, musicLikedFragmentViewModel$getDownloadEntity$1, 3, null);
    }

    public final LiveData w() {
        return this.f;
    }

    public final void y(String string2) {
        Intrinsics.h(string2, "from");
        n0 n02 = u0.a(this);
        MusicLikedFragmentViewModel$getMusicLiked$1 musicLikedFragmentViewModel$getMusicLiked$1 = new MusicLikedFragmentViewModel$getMusicLiked$1(this, string2, null);
        i.d(n02, null, null, musicLikedFragmentViewModel$getMusicLiked$1, 3, null);
    }
}

