/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.dialog;

import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.view.StateView;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.dialog.BaseViewBindingDialog;
import com.transsion.memberapi.IMemberApi;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCategory;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDownload;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDownloadResource;
import com.transsion.wrapperad.view.DownloadMovieAdView;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.R$style;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.StartDownloadHelper;
import com.transsnet.downloader.manager.p$a;
import com.transsnet.downloader.ugc.dialog.UGCDownloadDialog$a;
import com.transsnet.downloader.ugc.dialog.UGCDownloadDialog$b;
import com.transsnet.downloader.ugc.dialog.UGCDownloadDialog$bindingInflater$1;
import com.transsnet.downloader.ugc.dialog.UGCDownloadDialog$c;
import com.transsnet.downloader.ugc.dialog.UGCDownloadDialog$d;
import com.transsnet.downloader.ugc.dialog.UGCDownloadDialog$special$$inlined$viewModels$default$1;
import com.transsnet.downloader.ugc.dialog.UGCDownloadDialog$special$$inlined$viewModels$default$2;
import com.transsnet.downloader.ugc.dialog.UGCDownloadDialog$special$$inlined$viewModels$default$3;
import com.transsnet.downloader.ugc.dialog.UGCDownloadDialog$startDownload$1;
import com.transsnet.downloader.ugc.dialog.a;
import com.transsnet.downloader.ugc.dialog.b;
import com.transsnet.downloader.ugc.dialog.c;
import com.transsnet.downloader.ugc.dialog.d;
import com.transsnet.downloader.ugc.dialog.e;
import com.transsnet.downloader.ugc.dialog.f;
import com.transsnet.downloader.ugc.dialog.g;
import com.transsnet.downloader.ugc.dialog.h;
import com.transsnet.downloader.ugc.dialog.i;
import com.transsnet.downloader.ugc.dialog.j;
import com.transsnet.downloader.ugc.dialog.k;
import com.transsnet.downloader.ugc.dialog.l;
import com.transsnet.downloader.ugc.dialog.m;
import com.transsnet.downloader.ugc.dialog.n;
import com.transsnet.downloader.ugc.dialog.o;
import com.transsnet.downloader.ugc.dialog.p;
import com.transsnet.downloader.ugc.dialog.q;
import com.transsnet.downloader.ugc.dialog.r;
import com.transsnet.downloader.ugc.dialog.s;
import com.transsnet.downloader.ugc.dialog.t;
import com.transsnet.downloader.ugc.util.UGCDownloadResolutionBean;
import com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.y0;
import lg.a$a;
import py.c1;
import uh.b$a;

public final class UGCDownloadDialog
extends BaseViewBindingDialog {
    public static final UGCDownloadDialog$a v;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private String l;
    private String m;
    private String n;
    private boolean o;
    private final Lazy p;
    private com.transsnet.downloader.ugc.adapter.a q;
    private com.transsnet.downloader.ugc.adapter.b r;
    private Function4 s;
    private final Lazy t;
    private final Lazy u;

    static {
        UGCDownloadDialog$a uGCDownloadDialog$a;
        v = uGCDownloadDialog$a = new UGCDownloadDialog$a(null);
    }

    public UGCDownloadDialog() {
        Object object = "";
        this.i = object;
        this.j = object;
        object = new UGCDownloadDialog$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(UGCDownloadViewModel.class);
        UGCDownloadDialog$special$$inlined$viewModels$default$2 uGCDownloadDialog$special$$inlined$viewModels$default$2 = new UGCDownloadDialog$special$$inlined$viewModels$default$2((Function0)object);
        UGCDownloadDialog$special$$inlined$viewModels$default$3 uGCDownloadDialog$special$$inlined$viewModels$default$3 = new UGCDownloadDialog$special$$inlined$viewModels$default$3((Function0)object, this);
        this.p = object = FragmentViewModelLazyKt.a(this, kClass, uGCDownloadDialog$special$$inlined$viewModels$default$2, uGCDownloadDialog$special$$inlined$viewModels$default$3);
        object = new s();
        this.t = object = LazyKt.b((Function0)object);
        object = new t();
        this.u = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ void A0(UGCDownloadDialog uGCDownloadDialog, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UGCDownloadDialog.b1(uGCDownloadDialog, baseQuickAdapter, view, n8);
    }

    private final void A1() {
        List list2 = this.Q0();
        Object object = (c1)this.o0();
        if (object != null && (object = ((c1)object).j) != null) {
            int n8;
            Collection collection = list2;
            collection = list2;
            int n9 = collection.isEmpty();
            if (n9 == 0 && (n9 = (collection = this.R0()).size()) == (n8 = list2.size())) {
                n8 = 1;
            } else {
                n8 = 0;
                list2 = null;
            }
            ((View)object).setSelected(n8 != 0);
        }
    }

    public static /* synthetic */ Unit B0(UGCDownloadDialog uGCDownloadDialog, UGCDownloadResolutionBean uGCDownloadResolutionBean, int n8, Integer n9) {
        return UGCDownloadDialog.v1(uGCDownloadDialog, uGCDownloadResolutionBean, n8, n9);
    }

    public static /* synthetic */ void C0(UGCDownloadDialog uGCDownloadDialog, int n8) {
        UGCDownloadDialog.p1(uGCDownloadDialog, n8);
    }

    public static /* synthetic */ String D0(UGCDownloadDialog uGCDownloadDialog, UGCVideoDownload uGCVideoDownload) {
        return UGCDownloadDialog.a1(uGCDownloadDialog, uGCVideoDownload);
    }

    public static /* synthetic */ Unit E0(UGCDownloadDialog uGCDownloadDialog, Set set) {
        return UGCDownloadDialog.l1(uGCDownloadDialog, set);
    }

    public static /* synthetic */ void F0(UGCDownloadDialog uGCDownloadDialog, View view) {
        UGCDownloadDialog.Z0(uGCDownloadDialog, view);
    }

    public static /* synthetic */ void G0(UGCDownloadDialog uGCDownloadDialog, View view) {
        UGCDownloadDialog.V0(uGCDownloadDialog, view);
    }

    public static /* synthetic */ void H0(UGCDownloadDialog uGCDownloadDialog, com.transsnet.downloader.ugc.adapter.b b9, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UGCDownloadDialog.c1(uGCDownloadDialog, b9, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void I0(UGCDownloadDialog uGCDownloadDialog, View view) {
        UGCDownloadDialog.Y0(uGCDownloadDialog, view);
    }

    private final void J0(List collection) {
        int n8;
        int n9 = collection.isEmpty();
        Object object = "1";
        boolean bl = false;
        ArrayList arrayList = null;
        if (n9 == 0 && (n9 = collection.size()) != (n8 = 1)) {
            Object object2;
            Object object3;
            Object object4 = collection;
            object4 = collection;
            int n10 = CollectionsKt.v((Iterable)object4, 10);
            Object object5 = new ArrayList(n10);
            object4 = object4.iterator();
            while ((n10 = (int)(object4.hasNext() ? 1 : 0)) != 0) {
                n10 = ((Number)object4.next()).intValue();
                object3 = new StringBuilder();
                ((StringBuilder)object3).append(n10);
                ((StringBuilder)object3).append("P");
                object2 = ((StringBuilder)object3).toString();
                object5.add(object2);
            }
            object4 = CollectionsKt.U0(object5);
            object5 = com.transsion.baselib.report.launch.b.a.b();
            object2 = "download_last_resolution";
            boolean bl2 = false;
            object3 = null;
            n8 = collection.indexOf(object5 = Integer.valueOf(((MMKV)object5).getInt((String)object2, 0)));
            if (n8 < 0) {
                n8 = 0;
                object5 = null;
            }
            collection = (Integer)CollectionsKt.l0((List)collection, n8);
            object2 = this.U0().q();
            ((b0)object2).q(collection);
            if (collection != null) {
                int n11 = ((Number)((Object)collection)).intValue();
                object2 = this.d;
                if (object2 != null) {
                    object2 = (Map)this.U0().s().f();
                    if (object2 != null) {
                        object3 = n11;
                        object2 = (List)object2.get(object3);
                    } else {
                        n10 = 0;
                        object2 = null;
                    }
                    object3 = object2;
                    object3 = (Collection)object2;
                    if (object3 != null && !(bl2 = object3.isEmpty())) {
                        collection = this.U0().o();
                        ((b0)((Object)collection)).q(object2);
                    } else {
                        this.showLoading();
                        object2 = this.U0();
                        object3 = this.d;
                        Intrinsics.e(object3);
                        collection = n11;
                        ((UGCDownloadViewModel)object2).F((String)object3, null, (String)object, (Integer)((Object)collection));
                    }
                } else {
                    object = this.e;
                    if (object != null) {
                        object = this.U0().u();
                        collection = n11;
                        if ((collection = (b0)object.get(collection)) != null) {
                            collection = (Map)((LiveData)((Object)collection)).f();
                        } else {
                            n11 = 0;
                            collection = null;
                        }
                        if (collection != null) {
                            object = "tab";
                            collection = collection.get(object);
                            arrayList = collection;
                            arrayList = (List)collection;
                        }
                        collection = arrayList;
                        collection = arrayList;
                        if (collection != null && (n11 = (int)(collection.isEmpty() ? 1 : 0)) == 0) {
                            this.U0().p().q(arrayList);
                            collection = this.U0().C().f();
                            object = Boolean.TRUE;
                            n11 = Intrinsics.c(collection, object) ? 1 : 0;
                            if (n11 != 0) {
                                arrayList = arrayList;
                                collection = new Collection();
                                object = arrayList.iterator();
                                while (bl = object.hasNext()) {
                                    arrayList = object.next();
                                    object2 = arrayList;
                                    object2 = (UGCVideoDownload)((Object)arrayList);
                                    com.transsnet.downloader.ugc.adapter.a a9 = this.q;
                                    if (a9 != null) {
                                        n10 = a9.E1((UGCVideoDownload)object2) ? 1 : 0;
                                    } else {
                                        n10 = 0;
                                        object2 = null;
                                    }
                                    if (n10 != 0) continue;
                                    collection.add(arrayList);
                                }
                                object = this.U0();
                                collection = CollectionsKt.W0(collection);
                                ((UGCDownloadViewModel)object).L((Set)collection);
                            } else {
                                collection = this.U0();
                                ((UGCDownloadViewModel)((Object)collection)).N();
                            }
                        }
                    }
                }
            }
            if ((collection = (c1)this.o0()) != null && (collection = ((c1)((Object)collection)).d) != null) {
                jg.c.k((View)((Object)collection));
            }
            if ((collection = (c1)this.o0()) != null && (collection = ((c1)((Object)collection)).t) != null) {
                if ((object4 = (String)CollectionsKt.l0((List)object4, n8)) == null) {
                    object4 = "";
                }
                ((TextView)((Object)collection)).setText((CharSequence)object4);
            }
            return;
        }
        Object object6 = (c1)this.o0();
        if (object6 != null && (object6 = ((c1)object6).d) != null) {
            jg.c.g((View)object6);
        }
        if ((object6 = this.d) != null) {
            this.showLoading();
            Object object7 = this.U0().q();
            Object object8 = CollectionsKt.k0((List)collection);
            ((b0)object7).q(object8);
            object7 = this.U0();
            collection = (Integer)CollectionsKt.k0((List)collection);
            ((UGCDownloadViewModel)object7).F((String)object6, null, (String)object, (Integer)((Object)collection));
        }
    }

    private final void K0(int n8, Function0 function0) {
        boolean bl;
        Object object = null;
        Object object2 = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        if ((object2 = (IMemberApi)TheRouter.d(clazz, (Object[])object2)) != null) {
            bl = object2.B();
        } else {
            bl = false;
            object2 = null;
        }
        if (!bl) {
            function0.invoke();
            return;
        }
        object = new Object[]{};
        if ((object = (IMemberApi)TheRouter.d(clazz, (Object[])object)) != null) {
            Integer n9 = n8;
            object2 = new UGCDownloadDialog$b(function0);
            object.o(n9, (zm.a)object2);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final List L0(Set set) {
        boolean bl;
        boolean bl2;
        UGCDownloadDialog uGCDownloadDialog = this;
        Object object = this.d;
        boolean bl3 = true;
        if (object != null) {
            object = this.U0();
            bl = bl2 = ((UGCDownloadViewModel)object).A();
        } else {
            bl = bl3;
        }
        Object object2 = this.S0();
        object = set;
        object = set;
        int n8 = CollectionsKt.v((Iterable)object, 10);
        ArrayList<String[]> arrayList = new ArrayList<String[]>(n8);
        Iterator iterator = object.iterator();
        while (true) {
            ArrayList<String[]> arrayList2;
            if (!(bl2 = (boolean)iterator.hasNext())) {
                arrayList2 = arrayList;
                return arrayList;
            }
            object = (UGCVideoDownload)iterator.next();
            String[] stringArray = ((UGCVideoDownload)object).getResource();
            Object object3 = "";
            Object object4 = stringArray != null && (stringArray = stringArray.getUrl()) != null ? stringArray : object3;
            stringArray = ((UGCVideoDownload)object).getResource();
            String[] stringArray2 = stringArray != null ? (stringArray = stringArray.getId()) : null;
            String string2 = ((UGCVideo)object).getTitle();
            stringArray = ((UGCVideo)object).getCover();
            String[] stringArray3 = stringArray != null ? (stringArray = stringArray.getUrl()) : null;
            stringArray = ((UGCVideoDownload)object).getResource();
            String[] stringArray4 = stringArray != null ? (stringArray = stringArray.getSize()) : null;
            stringArray = ((UGCVideo)object).getCover();
            String[] stringArray5 = stringArray != null ? (stringArray = stringArray.getThumbnail()) : null;
            stringArray = ((UGCVideoDownload)object).getResource();
            if (stringArray != null && (stringArray = stringArray.getResolutions()) != null && (stringArray = StringsKt.v((String)stringArray)) != null) {
                n8 = stringArray.intValue();
            } else {
                n8 = 0;
                stringArray = null;
            }
            int n9 = n8;
            stringArray = ((UGCVideoDownload)object).getResource();
            long l8 = stringArray != null ? stringArray.getDuration() : 0L;
            long l9 = 1000L;
            l8 *= l9;
            stringArray = ((UGCVideoDownload)object).getResource();
            String[] stringArray6 = stringArray != null ? (stringArray = stringArray.getIdType()) : null;
            String string3 = ((UGCVideo)object).getUgcVideoId();
            n8 = ((UGCVideo)object).videoUGCPosition();
            arrayList2 = uGCDownloadDialog.d;
            String string4 = ((UGCVideo)object).getTitle();
            Object object5 = uGCDownloadDialog.g;
            if (object5 == null) {
                object5 = ((UGCVideo)object).getCategory();
            }
            String string5 = object5;
            object5 = ((UGCVideo)object).getCateLev1();
            Object object6 = object5 != null ? (object5 = ((UGCVideoCategory)object5).getId()) : null;
            object5 = ((UGCVideo)object).getCateLev2();
            Object object7 = object5 != null ? (object5 = ((UGCVideoCategory)object5).getId()) : null;
            object5 = ((UGCVideo)object).getCateLev3();
            Object object8 = object5 != null ? (object5 = ((UGCVideoCategory)object5).getId()) : null;
            object5 = ((UGCVideo)object).getCateLev4();
            Object object9 = object5 != null ? (object5 = ((UGCVideoCategory)object5).getId()) : null;
            String string6 = uGCDownloadDialog.k;
            String string7 = uGCDownloadDialog.i;
            String string8 = uGCDownloadDialog.j;
            String string9 = uGCDownloadDialog.h;
            String string10 = uGCDownloadDialog.l;
            String string11 = uGCDownloadDialog.m;
            String string12 = uGCDownloadDialog.n;
            String string13 = ak.o.a.d();
            ArrayList<String[]> arrayList3 = arrayList2;
            arrayList2 = object5;
            Long l10 = l8;
            Integer n10 = n8;
            int n11 = 28672;
            long l11 = 0L;
            long l12 = 0L;
            long l13 = 0L;
            long l14 = 0L;
            long l15 = 0L;
            long l16 = 0L;
            long l17 = 0L;
            int n12 = -940572960;
            int n13 = 1071640573;
            object5 = new DownloadBean((String)object4, (String)stringArray2, string2, (String)stringArray3, (Long)stringArray4, null, null, null, l10, null, l11, 0, 0, 0, l12, l13, 0, 0, 0, 0, n9, 0, 0, 0, 0, 0, 0, string9, string7, string8, null, l14, 0, bl ? 1 : 0, null, null, l15, null, null, l16, 0, l17, null, 0, (String)stringArray5, null, false, false, 0, null, null, null, null, string6, null, null, null, null, null, null, null, null, (String)stringArray6, (String)((Object)arrayList3), string3, string4, (String)object2, n10, string5, (Integer)object6, (Integer)object7, (Integer)object8, (Integer)object9, string10, string12, string11, null, false, null, string13, n12, n13, n11, null);
            stringArray = UUID.randomUUID().toString();
            ((DownloadBean)object5).setTaskId((String)stringArray);
            object = ((UGCVideoDownload)object).getResource();
            if (object != null) {
                object = ((UGCVideoDownloadResource)object).getIdType();
            } else {
                bl2 = false;
                object = null;
            }
            ((DownloadBean)object5).setSubtitleIdType((String)object);
            stringArray = ((DownloadBean)object5).getPageFrom();
            object = ((DownloadBean)object5).getLastPageFrom();
            if (object != null) {
                object3 = object;
            }
            arrayList2 = ((DownloadBean)object5).getOps();
            object4 = ((DownloadBean)object5).getTaskId();
            Intrinsics.e(object4);
            object = this;
            stringArray2 = object5;
            object5 = arrayList2;
            arrayList2 = arrayList;
            arrayList = object4;
            object4 = object2;
            object2 = stringArray2;
            this.O0((String)stringArray, (String)object3, (String)object5, (String)((Object)arrayList), (DownloadBean)stringArray2);
            object = lg.a.a;
            stringArray = uGCDownloadDialog.d;
            object3 = stringArray2.getSubjectId();
            object5 = stringArray2.getResourceId();
            arrayList = stringArray2.getName();
            object2 = new StringBuilder();
            string2 = "UGC\u89c6\u9891\uff0c\u5f00\u59cb\u4e0b\u8f7d: collectionId = ";
            ((StringBuilder)object2).append(string2);
            ((StringBuilder)object2).append((String)stringArray);
            ((StringBuilder)object2).append(",collectionName\uff1a");
            ((StringBuilder)object2).append((String)object4);
            ((StringBuilder)object2).append(" subjectId = ");
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append(", resourceId = ");
            ((StringBuilder)object2).append((String)object5);
            ((StringBuilder)object2).append(", name = ");
            ((StringBuilder)object2).append((String)((Object)arrayList));
            stringArray = ((StringBuilder)object2).toString();
            stringArray = new String[]{stringArray};
            object3 = "download";
            ((a$a)object).p((String)object3, stringArray, bl3);
            arrayList2.add(stringArray2);
            arrayList = arrayList2;
            object2 = object4;
        }
    }

    private final View M0() {
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        StateView stateView = new StateView((Context)object);
        object = stateView;
        StateView.showData$default(stateView, 2, 6, false, "", null, 16, null);
        return stateView;
    }

    private static final com.transsnet.downloader.manager.g N0() {
        p$a p$a = com.transsnet.downloader.manager.p.a;
        Application application = Utils.a();
        return p$a.a(application);
    }

    private final void O0(String string2, String string3, String string4, String string5, DownloadBean downloadBean) {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        block6: {
            block5: {
                object5 = string3;
                object4 = TuplesKt.a("page_from", string3);
                object3 = string4;
                object5 = TuplesKt.a("ops", string4);
                object3 = downloadBean.getResourceId();
                object2 = "resource_id";
                object3 = TuplesKt.a(object2, object3);
                Object object6 = string5;
                object = TuplesKt.a("task_id", string5);
                Object object7 = downloadBean.getSubjectId();
                object6 = TuplesKt.a("refer_subject_id", object7);
                Object object8 = downloadBean.getUgcVideoId();
                object7 = TuplesKt.a("content_id", object8);
                Object object9 = downloadBean.getUgcVideoCollectionId();
                object8 = TuplesKt.a("belong_to_collection_id", object9);
                Object object10 = downloadBean.getUgcVideoType();
                object9 = TuplesKt.a("category_type", object10);
                Object object11 = downloadBean.getUgcVideoTrackId();
                object10 = TuplesKt.a("video_track_id", object11);
                Object object12 = downloadBean.getUgcVideoParentVideoId();
                object11 = TuplesKt.a("video_parent_content_id", object12);
                Pair[] pairArray = downloadBean.getUgcVideoParentTrackId();
                object12 = TuplesKt.a("video_parent_video_track_id", pairArray);
                int n8 = 11;
                pairArray = new Pair[n8];
                pairArray[0] = object4;
                pairArray[1] = object5;
                pairArray[2] = object3;
                pairArray[3] = object;
                pairArray[4] = object6;
                pairArray[5] = object7;
                pairArray[6] = object8;
                pairArray[7] = object9;
                pairArray[8] = object10;
                pairArray[9] = object11;
                int n9 = 10;
                pairArray[n9] = object12;
                object4 = MapsKt.l(pairArray);
                object5 = hj.i.a;
                object3 = "download_click";
                if (string2 == null) break block5;
                boolean bl = StringsKt.q0(string2);
                if (!bl) {
                    object = string2;
                } else {
                    bl = false;
                    object = null;
                }
                if (object != null) break block6;
            }
            object = object3;
        }
        ((hj.i)object5).s((String)object, (String)object3, (Map)object4);
        object4 = new Bundle();
        object5 = downloadBean.getResourceId();
        ((BaseBundle)object4).putString((String)object2, (String)object5);
        object5 = com.transsion.baselib.report.e.a;
        object2 = this.getContext();
        ((com.transsion.baselib.report.e)object5).l((String)object3, (Bundle)object4, (Context)object2);
    }

    private final com.transsnet.downloader.manager.g P0() {
        return (com.transsnet.downloader.manager.g)this.t.getValue();
    }

    private final List Q0() {
        ArrayList arrayList;
        Object object = (List)this.U0().p().f();
        if (object != null) {
            boolean bl;
            object = (Iterable)object;
            arrayList = new ArrayList();
            object = object.iterator();
            while (bl = object.hasNext()) {
                Object e9;
                Object object2 = e9 = object.next();
                object2 = (UGCVideoDownload)e9;
                boolean bl2 = this.j1((UGCVideoDownload)object2);
                if (!bl2) continue;
                arrayList.add(e9);
            }
        } else {
            arrayList = CollectionsKt.l();
        }
        return arrayList;
    }

    private final Set R0() {
        Object object;
        block4: {
            block3: {
                boolean bl;
                object = (Set)this.U0().x().f();
                if (object == null) break block3;
                object = (Iterable)object;
                ArrayList arrayList = new ArrayList();
                object = object.iterator();
                while (bl = object.hasNext()) {
                    Object e9;
                    Object object2 = e9 = object.next();
                    object2 = (UGCVideoDownload)e9;
                    boolean bl2 = this.j1((UGCVideoDownload)object2);
                    if (!bl2) continue;
                    arrayList.add(e9);
                }
                object = CollectionsKt.W0(arrayList);
                if (object != null) break block4;
            }
            object = SetsKt.f();
        }
        return object;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final String S0() {
        Object object = this.f;
        Object object2 = null;
        if (object != null) {
            int n8 = object.length();
            if (n8 <= 0) {
                object = null;
            }
            if (object != null) return object;
        }
        if ((object = (UGCCollection)this.U0().n().f()) == null) return object2;
        return ((UGCCollection)object).getTitle();
    }

    private final StartDownloadHelper T0() {
        return (StartDownloadHelper)this.u.getValue();
    }

    private final UGCDownloadViewModel U0() {
        return (UGCDownloadViewModel)this.p.getValue();
    }

    private static final void V0(UGCDownloadDialog uGCDownloadDialog, View view) {
        uGCDownloadDialog.dismissAllowingStateLoss();
    }

    private static final void W0(UGCDownloadDialog uGCDownloadDialog, View view) {
        Intrinsics.e(view);
        uGCDownloadDialog.t1(view);
    }

    private static final void X0(UGCDownloadDialog uGCDownloadDialog, View view) {
        uGCDownloadDialog.y1();
    }

    private static final void Y0(UGCDownloadDialog uGCDownloadDialog, View view) {
        uGCDownloadDialog.y1();
    }

    private static final void Z0(UGCDownloadDialog object, View view) {
        ((UGCDownloadDialog)object).k1();
        object = (c1)((BaseViewBindingDialog)object).o0();
        if (object != null && (object = ((c1)object).z) != null) {
            ((DownloadMovieAdView)object).download();
        }
    }

    private static final String a1(UGCDownloadDialog uGCDownloadDialog, UGCVideoDownload uGCVideoDownload) {
        Intrinsics.h(uGCVideoDownload, "item");
        return uGCDownloadDialog.U0().t(uGCVideoDownload);
    }

    private static final void b1(UGCDownloadDialog uGCDownloadDialog, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(view, "view");
        com.transsion.baseui.util.c c9 = com.transsion.baseui.util.c.a;
        int n9 = view.getId();
        long l8 = 500L;
        n9 = c9.a(n9, l8) ? 1 : 0;
        if (n9 != 0) {
            return;
        }
        n9 = (object = ((BaseQuickAdapter)object).getItem(n8)) instanceof UGCVideoDownload;
        if ((object = n9 != 0 ? (UGCVideoDownload)object : null) == null) {
            return;
        }
        n9 = uGCDownloadDialog.j1((UGCVideoDownload)object) ? 1 : 0;
        if (n9 == 0) {
            return;
        }
        uGCDownloadDialog.U0().O((UGCVideoDownload)object);
    }

    private static final void c1(UGCDownloadDialog object, com.transsnet.downloader.ugc.adapter.b object2, BaseQuickAdapter object3, View object4, int n8) {
        Intrinsics.h(object3, "adapter");
        Intrinsics.h(object4, "view");
        com.transsion.baseui.util.c c9 = com.transsion.baseui.util.c.a;
        int n9 = ((View)object4).getId();
        long l8 = 500L;
        n9 = c9.a(n9, l8) ? 1 : 0;
        if (n9 != 0) {
            return;
        }
        n9 = (object3 = ((BaseQuickAdapter)object3).getItem(n8)) instanceof String;
        if ((object3 = n9 != 0 ? (String)object3 : null) == null) {
            return;
        }
        object4 = ((UGCDownloadDialog)object).d;
        if (object4 != null) {
            ((com.transsnet.downloader.ugc.adapter.b)object2).D1(n8);
            object2 = String.valueOf(++n8);
            object = ((UGCDownloadDialog)object).U0();
            ((UGCDownloadViewModel)object).I((String)object4, (String)object3, (String)object2);
        }
    }

    private static final Unit d1(UGCDownloadDialog uGCDownloadDialog, List collection) {
        boolean bl;
        Object object;
        uGCDownloadDialog.hideLoading();
        Object object2 = uGCDownloadDialog.q;
        if (object2 != null) {
            object = collection;
            object = collection;
            ((BaseQuickAdapter)object2).n1((Collection)object);
        }
        if ((object2 = uGCDownloadDialog.q) != null) {
            object2 = ((BaseQuickAdapter)object2).getData();
        } else {
            bl = false;
            object2 = null;
        }
        object2 = (Collection)object2;
        if (object2 == null || (bl = object2.isEmpty())) {
            object2 = collection;
            object2 = collection;
            if (object2 == null || (bl = object2.isEmpty())) {
                object2 = uGCDownloadDialog.M0();
                object = uGCDownloadDialog.q;
                if (object != null) {
                    ((BaseQuickAdapter)object).Y0((View)object2);
                }
            }
        }
        if ((object2 = (c1)uGCDownloadDialog.o0()) != null && (object2 = ((c1)object2).p) != null) {
            object = new h(uGCDownloadDialog);
            ((View)object2).post((Runnable)object);
        }
        uGCDownloadDialog.z1((List)collection);
        object2 = uGCDownloadDialog.U0().C().f();
        object = Boolean.TRUE;
        bl = Intrinsics.c(object2, object);
        if (bl) {
            collection = uGCDownloadDialog.Q0();
            object2 = uGCDownloadDialog.U0();
            collection = CollectionsKt.W0(collection);
            ((UGCDownloadViewModel)object2).L((Set)collection);
        } else {
            uGCDownloadDialog.m1();
            uGCDownloadDialog.q1((List)collection);
        }
        uGCDownloadDialog.A1();
        return Unit.a;
    }

    private static final void e1(UGCDownloadDialog object) {
        if ((object = (c1)((BaseViewBindingDialog)object).o0()) != null && (object = ((c1)object).p) != null) {
            ((RecyclerView)object).scrollToPosition(0);
        }
    }

    private static final Unit f1(UGCDownloadDialog object, List list2) {
        boolean bl;
        Collection collection = list2;
        collection = list2;
        if (collection != null && !(bl = collection.isEmpty())) {
            boolean bl2;
            com.transsnet.downloader.ugc.adapter.b b9;
            Object object2 = (c1)((BaseViewBindingDialog)object).o0();
            if (object2 != null && (object2 = ((c1)object2).q) != null) {
                jg.c.k((View)object2);
            }
            if ((object2 = ((UGCDownloadDialog)object).r) == null || (object2 = ((BaseQuickAdapter)object2).getData()) == null || (object2 = CollectionsKt.R0((Iterable)object2)) == null) {
                object2 = CollectionsKt.l();
            }
            if ((b9 = ((UGCDownloadDialog)object).r) != null) {
                collection = CollectionsKt.U0(collection);
                b9.n1(collection);
            }
            if (!(bl2 = Intrinsics.c(object2, list2)) && (object = ((UGCDownloadDialog)object).r) != null) {
                bl2 = false;
                list2 = null;
                ((com.transsnet.downloader.ugc.adapter.b)object).D1(0);
            }
            return Unit.a;
        }
        if ((object = (c1)((BaseViewBindingDialog)object).o0()) != null && (object = ((c1)object).q) != null) {
            jg.c.g((View)object);
        }
        return Unit.a;
    }

    private static final Unit g1(UGCDownloadDialog uGCDownloadDialog, Set collection) {
        Object object = (c1)uGCDownloadDialog.o0();
        if (object != null && (object = ((c1)object).c) != null) {
            float f9;
            int n8;
            if ((collection = (Collection)collection) != null && (n8 = (int)(collection.isEmpty() ? 1 : 0)) == 0) {
                n8 = 1065353216;
                f9 = 1.0f;
            } else {
                n8 = 0x3F000000;
                f9 = 0.5f;
            }
            ((View)object).setAlpha(f9);
        }
        collection = uGCDownloadDialog.U0().y();
        object = uGCDownloadDialog.q;
        if (object != null) {
            ((com.transsnet.downloader.ugc.adapter.a)object).H1((Set)collection);
        }
        uGCDownloadDialog.A1();
        uGCDownloadDialog.m1();
        return Unit.a;
    }

    private static final Unit h1(UGCDownloadDialog object, String object2) {
        int n8;
        if (object2 != null && (n8 = object2.length()) != 0) {
            if ((object = (c1)((BaseViewBindingDialog)object).o0()) != null && (object = ((c1)object).r) != null) {
                StringBuilder stringBuilder = new StringBuilder();
                Object object3 = Utils.a();
                int n9 = R$string.str_download;
                object3 = ((Context)object3).getString(n9);
                stringBuilder.append((String)object3);
                object3 = " \u00b7 ";
                stringBuilder.append((String)object3);
                stringBuilder.append((String)object2);
                object2 = stringBuilder.toString();
                ((TextView)object).setText((CharSequence)object2);
            }
        } else if ((object = (c1)((BaseViewBindingDialog)object).o0()) != null && (object = ((c1)object).r) != null) {
            object2 = Utils.a();
            n8 = R$string.str_download;
            object2 = ((Context)object2).getString(n8);
            ((TextView)object).setText((CharSequence)object2);
        }
        return Unit.a;
    }

    private final void hideLoading() {
        Object object = (c1)this.o0();
        if (object != null && (object = ((c1)object).h) != null) {
            jg.c.g((View)object);
        }
    }

    private static final Unit i1(UGCDownloadDialog uGCDownloadDialog, List list2) {
        Intrinsics.e(list2);
        uGCDownloadDialog.J0(list2);
        return Unit.a;
    }

    private final void initListener() {
        View.OnClickListener onClickListener;
        Object object = (c1)this.o0();
        if (object != null && (object = ((c1)object).k) != null) {
            onClickListener = new n(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (c1)this.o0()) != null && (object = ((c1)object).d) != null) {
            onClickListener = new o(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (c1)this.o0()) != null && (object = ((c1)object).v) != null) {
            onClickListener = new p(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (c1)this.o0()) != null && (object = ((c1)object).j) != null) {
            onClickListener = new q(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (c1)this.o0()) != null && (object = ((c1)object).c) != null) {
            onClickListener = new r(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    private final void initView() {
        int n8;
        Object object;
        Object object2 = this.requireActivity().getWindow().getDecorView();
        int n9 = ((View)object2).getHeight();
        Object object3 = (c1)this.o0();
        int n10 = 0;
        Context context = null;
        if (object3 != null && (object3 = ((c1)object3).e) != null && (object3 = ((View)object3).getLayoutParams()) != null) {
            int n11 = y.e() * 9 / 16;
            n9 -= n11;
            n11 = Build.VERSION.SDK_INT;
            int n12 = 35;
            if (n11 >= n12) {
                n11 = com.blankj.utilcode.util.d.a();
            } else {
                n11 = 0;
                object = null;
            }
            ((ViewGroup.LayoutParams)object3).height = n9 -= n11;
        }
        object3 = new ArrayList();
        object2 = new com.transsnet.downloader.ugc.adapter.b((List)object3);
        object3 = new a(this, (com.transsnet.downloader.ugc.adapter.b)object2);
        ((BaseQuickAdapter)object2).w1((p6.d)object3);
        this.r = object2;
        object2 = (c1)this.o0();
        if (object2 != null && (object2 = ((c1)object2).q) != null) {
            object = ((View)object2).getContext();
            object3 = new LinearLayoutManager((Context)object, 0, false);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object3);
            object3 = this.r;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object3);
            n8 = dk.a.b(8);
            n10 = dk.a.b(12);
            object = new UGCDownloadDialog$c(n10, n8);
            ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object);
        }
        object2 = new com.transsnet.downloader.ugc.adapter.a();
        object3 = new l(this);
        ((com.transsnet.downloader.ugc.adapter.a)object2).F1((Function1)object3);
        object3 = new m(this);
        ((BaseQuickAdapter)object2).w1((p6.d)object3);
        this.q = object2;
        object2 = (c1)this.o0();
        if (object2 != null && (object2 = ((c1)object2).p) != null) {
            context = ((View)object2).getContext();
            object3 = new NpaLinearLayoutManager(context);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object3);
            object3 = this.q;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object3);
        }
        if ((object2 = (c1)this.o0()) != null && (object2 = ((c1)object2).z) != null) {
            n8 = 1;
            n10 = 0;
            context = null;
            DownloadMovieAdView.loadAd$default((DownloadMovieAdView)object2, null, n8, null);
        }
    }

    private final void initViewModel() {
        Object object = this.U0().p();
        Object object2 = new b(this);
        Object object3 = new UGCDownloadDialog$d((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
        object = this.U0().o();
        object2 = new c(this);
        object3 = new UGCDownloadDialog$d((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
        object = this.U0().x();
        object2 = new d(this);
        object3 = new UGCDownloadDialog$d((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
        object = this.U0().B();
        object2 = new e(this);
        object3 = new UGCDownloadDialog$d((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
        object = this.U0().w();
        object2 = new f(this);
        object3 = new UGCDownloadDialog$d((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
        object = this.d;
        if (object != null) {
            this.showLoading();
            object = this.U0();
            object2 = this.d;
            Intrinsics.e(object2);
            ((UGCDownloadViewModel)object).E((String)object2);
            object = (List)this.U0().w().f();
            if (object != null) {
                object2 = object;
                object2 = (Collection)object;
                int n8 = object2.isEmpty();
                if (n8 == 0) {
                    object2 = com.transsion.baselib.report.launch.b.a.b();
                    object3 = "download_last_resolution";
                    int n9 = 0;
                    n8 = object.indexOf(object2 = Integer.valueOf(((MMKV)object2).getInt((String)object3, 0)));
                    if (n8 >= 0) {
                        n9 = n8;
                    }
                    object2 = (Integer)CollectionsKt.l0((List)object, n9);
                    if (object2 == null) {
                        object2 = object = CollectionsKt.k0((List)object);
                        object2 = (Integer)object;
                    }
                    this.U0().q().q(object2);
                    object = this.U0();
                    object3 = this.d;
                    Intrinsics.e(object3);
                    n9 = 0;
                    String string2 = "1";
                    ((UGCDownloadViewModel)object).F((String)object3, null, string2, (Integer)object2);
                }
            }
        } else {
            object = this.e;
            if (object != null) {
                object = (c1)this.o0();
                if (object != null && (object = ((c1)object).q) != null) {
                    jg.c.g((View)object);
                }
                this.showLoading();
                object = this.U0();
                object2 = this.e;
                Intrinsics.e(object2);
                ((UGCDownloadViewModel)object).G((String)object2);
            }
        }
    }

    private final boolean j1(UGCVideoDownload uGCVideoDownload) {
        boolean bl;
        com.transsnet.downloader.ugc.adapter.a a9 = this.q;
        if (a9 != null) {
            bl = a9.E1(uGCVideoDownload);
        } else {
            bl = false;
            uGCVideoDownload = null;
        }
        return bl ^ true;
    }

    private final void k1() {
        boolean bl;
        Object object = (Set)this.U0().x().f();
        Object object2 = nh.m.a;
        boolean n8 = ((nh.m)object2).e();
        if (!n8) {
            object = uh.b.a;
            int n9 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n9);
            return;
        }
        object2 = object;
        object2 = (Collection)object;
        if (object2 != null && !(bl = object2.isEmpty())) {
            object2 = this.d;
            int n10 = 0;
            if (object2 != null) {
                object2 = (Integer)this.U0().q().f();
                if (object2 != null) {
                    n10 = (Integer)object2;
                }
            } else {
                object2 = object;
                object2 = (UGCVideoDownload)CollectionsKt.j0((Iterable)object);
                if (object2 != null && (object2 = ((UGCVideoDownload)object2).getResource()) != null && (object2 = ((UGCVideoDownloadResource)object2).getResolutions()) != null && (object2 = StringsKt.v((String)object2)) != null) {
                    n10 = (Integer)object2;
                }
            }
            object2 = new g(this, (Set)object);
            this.K0(n10, (Function0)object2);
            return;
        }
        object = uh.b.a;
        int n11 = R$string.download_unselected_tips;
        ((b$a)object).d(n11);
    }

    private static final Unit l1(UGCDownloadDialog uGCDownloadDialog, Set collection) {
        uGCDownloadDialog.r1();
        collection = uGCDownloadDialog.L0((Set)collection);
        uGCDownloadDialog.w1((List)collection);
        int n8 = collection.size();
        uGCDownloadDialog.o1(n8);
        return Unit.a;
    }

    private final void m1() {
        int n8;
        boolean bl;
        Object object = (Set)this.U0().x().f();
        if (object == null) {
            return;
        }
        Object object2 = object;
        object2 = (Iterable)object;
        ArrayList arrayList = new ArrayList();
        object2 = object2.iterator();
        while (bl = object2.hasNext()) {
            Object e9;
            Object object3 = e9 = object2.next();
            object3 = (UGCVideoDownload)e9;
            boolean bl2 = this.j1((UGCVideoDownload)object3);
            if (!bl2) continue;
            arrayList.add(e9);
        }
        object2 = CollectionsKt.W0(arrayList);
        int n9 = object2.size();
        if (n9 != (n8 = object.size())) {
            object = this.U0();
            ((UGCDownloadViewModel)object).L((Set)object2);
        }
    }

    private final void n1(String string2) {
        hj.i i8 = hj.i.a;
        Map map2 = MapsKt.f(TuplesKt.a("dialog_name", "download"));
        i8.r(string2, map2);
    }

    private final void o1(int n8) {
        int n9 = n8 / 20 * 100;
        long l8 = (long)n9 + 300L;
        long l9 = 2000L;
        l8 = Math.min(l8, l9);
        Object object = (c1)this.o0();
        if (object != null && (object = ((c1)object).o) != null) {
            k k8 = new k(this, n8);
            ((View)object).postDelayed(k8, l8);
        }
    }

    public static /* synthetic */ void p0(UGCDownloadDialog uGCDownloadDialog, View view) {
        UGCDownloadDialog.X0(uGCDownloadDialog, view);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final void p1(UGCDownloadDialog uGCDownloadDialog, int n8) {
        Throwable throwable2;
        block11: {
            Object object;
            block14: {
                block13: {
                    String string2;
                    String string3;
                    Object object2;
                    Object object3;
                    Object object4;
                    Object object5;
                    block12: {
                        Object object6;
                        block9: {
                            DownloadBean downloadBean;
                            int n9;
                            String string4;
                            block10: {
                                object = uGCDownloadDialog;
                                try {
                                    object5 = Result.Companion;
                                    string4 = uGCDownloadDialog.S0();
                                    object5 = uGCDownloadDialog.U0();
                                    object5 = ((UGCDownloadViewModel)object5).x();
                                    object5 = ((LiveData)object5).f();
                                    object5 = (Set)object5;
                                    object6 = "";
                                    object4 = null;
                                    if (object5 == null) break block9;
                                    object5 = (Iterable)object5;
                                    object5 = CollectionsKt.j0((Iterable)object5);
                                    if ((object5 = (UGCVideoDownload)object5) == null) break block9;
                                    object3 = ((UGCVideoDownload)object5).getResource();
                                    if (object3 != null && (object3 = ((UGCVideoDownloadResource)object3).getUrl()) != null) break block10;
                                }
                                catch (Throwable throwable2) {
                                    break block11;
                                }
                                object3 = object6;
                            }
                            object2 = (object2 = ((UGCVideoDownload)object5).getResource()) != null ? ((UGCVideoDownloadResource)object2).getId() : null;
                            string3 = ((UGCVideo)object5).getTitle();
                            Object object7 = ((UGCVideo)object5).getCover();
                            object7 = object7 != null ? ((Cover)object7).getUrl() : null;
                            Object object8 = ((UGCVideoDownload)object5).getResource();
                            Object object9 = object8 != null ? (object8 = ((UGCVideoDownloadResource)object8).getSize()) : null;
                            object8 = ((UGCVideo)object5).getCover();
                            Object object10 = object8 != null ? (object8 = ((Cover)object8).getThumbnail()) : null;
                            object8 = ((UGCDownloadDialog)object).e;
                            if (object8 != null) {
                                n9 = 1;
                            } else {
                                object8 = uGCDownloadDialog.U0();
                                n9 = ((UGCDownloadViewModel)object8).A();
                            }
                            int n10 = n9;
                            String string5 = ((UGCVideo)object5).getUgcVideoId();
                            n9 = ((UGCVideo)object5).videoUGCPosition();
                            String string6 = ((UGCDownloadDialog)object).d;
                            String string7 = ((UGCVideo)object5).getTitle();
                            Object object11 = ((UGCDownloadDialog)object).g;
                            if (object11 == null) {
                                object11 = ((UGCVideo)object5).getCategory();
                            }
                            String string8 = object11;
                            object11 = ((UGCVideo)object5).getCateLev1();
                            Object object12 = object11 != null ? (object11 = ((UGCVideoCategory)object11).getId()) : null;
                            object11 = ((UGCVideo)object5).getCateLev2();
                            Object object13 = object11 != null ? (object11 = ((UGCVideoCategory)object11).getId()) : null;
                            object11 = ((UGCVideo)object5).getCateLev3();
                            Object object14 = object11 != null ? (object11 = ((UGCVideoCategory)object11).getId()) : null;
                            object11 = ((UGCVideo)object5).getCateLev4();
                            if (object11 != null) {
                                object4 = ((UGCVideoCategory)object11).getId();
                            }
                            Integer n11 = object4;
                            String string9 = ((UGCVideo)object5).getEpTitle();
                            object5 = ((UGCDownloadDialog)object).l;
                            object4 = ((UGCDownloadDialog)object).m;
                            String string10 = ((UGCDownloadDialog)object).n;
                            boolean bl = ((UGCDownloadDialog)object).o;
                            Integer n12 = n9;
                            int n13 = 49152;
                            n9 = 0;
                            object8 = null;
                            object11 = null;
                            long l8 = 0L;
                            Object object15 = string6;
                            string6 = null;
                            long l9 = 0L;
                            long l10 = 0L;
                            long l11 = 0L;
                            long l12 = 0L;
                            long l13 = 0L;
                            long l14 = 0L;
                            int n14 = -32;
                            int n15 = 2147479549;
                            Object object16 = object4;
                            object4 = downloadBean;
                            string2 = object6;
                            object6 = object9;
                            String string11 = object15;
                            object15 = object5;
                            downloadBean = new DownloadBean((String)object3, (String)object2, string3, (String)object7, (Long)object9, null, null, null, null, null, l8, 0, 0, 0, l9, l10, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, l11, 0, n10, null, null, l12, null, null, l13, 0, l14, null, 0, (String)object10, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, string11, string5, string7, string4, n12, string8, (Integer)object12, (Integer)object13, (Integer)object14, n11, (String)object5, string10, (String)object16, string9, bl, null, null, n14, n15, n13, null);
                            break block12;
                        }
                        string2 = object6;
                    }
                    object5 = ((UGCDownloadDialog)object).s;
                    if (object5 == null) break block13;
                    object3 = n8;
                    if (object4 == null) break block14;
                    object2 = Boolean.FALSE;
                    string3 = string2;
                    object5.invoke(object3, string2, object4, object2);
                }
                uGCDownloadDialog.dismissAllowingStateLoss();
            }
            object = Unit.a;
            Result.constructor-impl(object);
            return;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object = ResultKt.a(throwable2);
        Result.constructor-impl(object);
    }

    public static /* synthetic */ StartDownloadHelper q0() {
        return UGCDownloadDialog.x1();
    }

    private final void q1(List object) {
        boolean bl;
        Collection collection = object;
        collection = (Collection)object;
        if (collection != null && !(bl = collection.isEmpty())) {
            boolean bl2;
            Object object2;
            Object object3;
            boolean bl3;
            collection = (Set)this.U0().x().f();
            if (collection != null && !(bl = collection.isEmpty())) {
                return;
            }
            object = (Iterable)object;
            collection = new Collection();
            object = object.iterator();
            while (bl3 = object.hasNext()) {
                object2 = object3 = object.next();
                object2 = (UGCVideoDownload)object3;
                bl2 = this.j1((UGCVideoDownload)object2);
                if (!bl2) continue;
                collection.add(object3);
            }
            int n8 = collection.isEmpty();
            if (n8 != 0) {
                return;
            }
            object = this.d;
            if (object != null && (object = this.e) != null && (n8 = object.length()) != 0) {
                block9: {
                    object = collection.iterator();
                    while (bl3 = object.hasNext()) {
                        String string2;
                        object2 = object3 = object.next();
                        object2 = ((UGCVideoDownload)object3).getUgcVideoId();
                        bl2 = Intrinsics.c(object2, string2 = this.e);
                        if (!bl2) continue;
                        break block9;
                    }
                    bl3 = false;
                    object3 = null;
                }
                object3 = (UGCVideoDownload)object3;
                if (object3 == null) {
                    object = CollectionsKt.k0(collection);
                    object3 = object;
                    object3 = (UGCVideoDownload)object;
                }
            } else {
                object = CollectionsKt.k0(collection);
                object3 = object;
                object3 = (UGCVideoDownload)object;
            }
            if (object3 != null) {
                object = this.U0();
                collection = SetsKt.d(object3);
                ((UGCDownloadViewModel)object).L((Set)collection);
            }
        }
    }

    public static /* synthetic */ void r0(UGCDownloadDialog uGCDownloadDialog, View view) {
        UGCDownloadDialog.W0(uGCDownloadDialog, view);
    }

    private final void r1() {
        Object object = (c1)this.o0();
        if (object != null) {
            Object object2 = ((c1)object).y;
            Intrinsics.g(object2, "vContentGap");
            jg.c.k((View)object2);
            object2 = ((c1)object).i;
            Intrinsics.g(object2, "ivBtnDownloadIcon");
            jg.c.g((View)object2);
            object2 = ((c1)object).r;
            String string2 = "tvBtnDownload";
            Intrinsics.g(object2, string2);
            jg.c.g((View)object2);
            object = ((c1)object).o;
            object2 = "progressBarBtnDownload";
            Intrinsics.g(object, (String)object2);
            jg.c.k((View)object);
        }
    }

    public static /* synthetic */ Unit s0(UGCDownloadDialog uGCDownloadDialog, List list2) {
        return UGCDownloadDialog.f1(uGCDownloadDialog, list2);
    }

    private final void showLoading() {
        Object object = (c1)this.o0();
        if (object != null && (object = ((c1)object).h) != null) {
            jg.c.k((View)object);
        }
    }

    public static /* synthetic */ Unit t0(UGCDownloadDialog uGCDownloadDialog, UGCDownloadResolutionBean uGCDownloadResolutionBean) {
        return UGCDownloadDialog.u1(uGCDownloadDialog, uGCDownloadResolutionBean);
    }

    private final void t1(View view) {
        Object object = (List)this.U0().w().f();
        if (object == null) {
            return;
        }
        Object object2 = (Integer)this.U0().q().f();
        object = (Iterable)object;
        int n8 = CollectionsKt.v((Iterable)object, 10);
        ArrayList<UGCDownloadResolutionBean> arrayList = new ArrayList<UGCDownloadResolutionBean>(n8);
        object = object.iterator();
        while (n8 = (int)(object.hasNext() ? 1 : 0)) {
            int n9;
            Number number = (Number)object.next();
            n8 = number.intValue();
            CharSequence charSequence = new StringBuilder();
            charSequence.append(n8);
            String string2 = "P";
            charSequence.append(string2);
            charSequence = charSequence.toString();
            UGCDownloadResolutionBean uGCDownloadResolutionBean = new UGCDownloadResolutionBean(n8, (String)charSequence);
            if (object2 != null && n8 == (n9 = ((Integer)object2).intValue())) {
                n8 = 1;
            } else {
                n8 = 0;
                number = null;
            }
            uGCDownloadResolutionBean.setSelected(n8 != 0);
            arrayList.add(uGCDownloadResolutionBean);
        }
        object = CollectionsKt.U0(arrayList);
        object2 = new i(this);
        com.transsnet.downloader.ugc.util.h.b(view, (List)object, (Function1)object2);
    }

    public static /* synthetic */ void u0(UGCDownloadDialog uGCDownloadDialog) {
        UGCDownloadDialog.e1(uGCDownloadDialog);
    }

    private static final Unit u1(UGCDownloadDialog uGCDownloadDialog, UGCDownloadResolutionBean uGCDownloadResolutionBean) {
        int n8;
        String string2 = "item";
        Intrinsics.h(uGCDownloadResolutionBean, string2);
        int n9 = uGCDownloadResolutionBean.getContent();
        Integer n10 = (Integer)uGCDownloadDialog.U0().q().f();
        if (n10 != null && n9 == (n8 = n10.intValue())) {
            return Unit.a;
        }
        j j8 = new j(uGCDownloadDialog, uGCDownloadResolutionBean, n9, n10);
        uGCDownloadDialog.K0(n9, j8);
        return Unit.a;
    }

    public static /* synthetic */ Unit v0(UGCDownloadDialog uGCDownloadDialog, Set set) {
        return UGCDownloadDialog.g1(uGCDownloadDialog, set);
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final Unit v1(UGCDownloadDialog object, UGCDownloadResolutionBean object2, int n8, Integer object3) {
        boolean bl;
        Object object4 = (c1)((BaseViewBindingDialog)object).o0();
        if (object4 != null && (object4 = ((c1)object4).t) != null) {
            object2 = ((UGCDownloadResolutionBean)object2).getName();
            ((TextView)object4).setText((CharSequence)object2);
        }
        object2 = super.U0().q();
        object4 = n8;
        ((b0)object2).q(object4);
        object2 = ((UGCDownloadDialog)object).d;
        object4 = "tab";
        ArrayList arrayList = null;
        if (object2 != null) {
            boolean bl2;
            boolean bl3;
            int n9;
            if (object3 != null && (n9 = ((Integer)object3).intValue()) != n8 && (object2 = ((UGCDownloadDialog)object).r) != null) {
                bl3 = false;
                object3 = null;
                ((com.transsnet.downloader.ugc.adapter.b)object2).D1(0);
            }
            object2 = super.U0().u();
            object3 = n8;
            if ((object2 = (b0)object2.get(object3)) != null) {
                object2 = (Map)((LiveData)object2).f();
            } else {
                n9 = 0;
                object2 = null;
            }
            object3 = "1";
            if (object2 != null && !(bl2 = object2.isEmpty())) {
                boolean bl4;
                Object object5;
                Object object6 = (Map)super.U0().s().f();
                if (object6 != null) {
                    object5 = n8;
                    object6 = (List)object6.get(object5);
                } else {
                    bl2 = false;
                    object6 = null;
                }
                object5 = super.U0().o();
                Object object7 = object6 == null ? CollectionsKt.l() : object6;
                ((b0)object5).q(object7);
                if (object6 != null && (object6 = (String)CollectionsKt.k0((List)object6)) != null || (object6 = (String)CollectionsKt.j0(object2.keySet())) != null) {
                    object4 = object6;
                }
                object4 = object2 = (List)object2.get(object4);
                object4 = (Collection)object2;
                if (object4 != null && !(bl4 = object4.isEmpty())) {
                    super.U0().p().q(object2);
                    ArrayList<Object> arrayList2 = super.U0().C().f();
                    object3 = Boolean.TRUE;
                    n8 = Intrinsics.c(arrayList2, object3) ? 1 : 0;
                    if (n8 == 0) {
                        object = super.U0();
                        ((UGCDownloadViewModel)object).N();
                        return Unit.a;
                    }
                    object2 = (Iterable)object2;
                    arrayList2 = new ArrayList<Object>();
                    object2 = object2.iterator();
                    while (true) {
                        if (!(bl3 = object2.hasNext())) {
                            object = super.U0();
                            object2 = CollectionsKt.W0(arrayList2);
                            ((UGCDownloadViewModel)object).L((Set)object2);
                            return Unit.a;
                        }
                        object4 = object3 = object2.next();
                        object4 = (UGCVideoDownload)object3;
                        bl4 = super.j1((UGCVideoDownload)object4);
                        if (!bl4) continue;
                        arrayList2.add(object3);
                    }
                }
                super.showLoading();
                object2 = super.U0();
                object = ((UGCDownloadDialog)object).d;
                Intrinsics.e(object);
                Integer n10 = n8;
                ((UGCDownloadViewModel)object2).F((String)object, null, (String)object3, n10);
                return Unit.a;
            }
            super.showLoading();
            object2 = super.U0();
            object = ((UGCDownloadDialog)object).d;
            Intrinsics.e(object);
            Integer n11 = n8;
            ((UGCDownloadViewModel)object2).F((String)object, null, (String)object3, n11);
            return Unit.a;
        }
        object2 = ((UGCDownloadDialog)object).e;
        if (object2 == null) return Unit.a;
        object2 = super.U0().u();
        Object object8 = n8;
        if ((object2 = (b0)object2.get(object8)) != null) {
            object2 = (Map)((LiveData)object2).f();
        } else {
            bl = false;
            object2 = null;
        }
        if (object2 != null) {
            object2 = object2.get(object4);
            arrayList = object2;
            arrayList = (List)object2;
        }
        object2 = arrayList;
        object2 = arrayList;
        if (object2 == null) return Unit.a;
        bl = object2.isEmpty();
        if (bl) {
            return Unit.a;
        }
        super.U0().p().q(arrayList);
        object2 = super.U0().C().f();
        object8 = Boolean.TRUE;
        bl = Intrinsics.c(object2, object8);
        if (!bl) {
            object = super.U0();
            ((UGCDownloadViewModel)object).N();
            return Unit.a;
        }
        arrayList = arrayList;
        object2 = new ArrayList();
        object8 = arrayList.iterator();
        while (true) {
            boolean bl5;
            if (!(bl5 = object8.hasNext())) {
                object = super.U0();
                object2 = CollectionsKt.W0(object2);
                ((UGCDownloadViewModel)object).L((Set)object2);
                return Unit.a;
            }
            object4 = object3 = object8.next();
            object4 = (UGCVideoDownload)object3;
            boolean bl6 = super.j1((UGCVideoDownload)object4);
            if (!bl6) continue;
            object2.add(object3);
        }
    }

    public static /* synthetic */ com.transsnet.downloader.manager.g w0() {
        return UGCDownloadDialog.N0();
    }

    private final void w1(List list2) {
        this.P0().D(list2);
        this.T0().f(list2);
        LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
        i0 i02 = y0.b();
        UGCDownloadDialog$startDownload$1 uGCDownloadDialog$startDownload$1 = new UGCDownloadDialog$startDownload$1(list2, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, i02, null, uGCDownloadDialog$startDownload$1, 2, null);
    }

    public static /* synthetic */ Unit x0(UGCDownloadDialog uGCDownloadDialog, String string2) {
        return UGCDownloadDialog.h1(uGCDownloadDialog, string2);
    }

    private static final StartDownloadHelper x1() {
        StartDownloadHelper startDownloadHelper = new StartDownloadHelper();
        return startDownloadHelper;
    }

    public static /* synthetic */ Unit y0(UGCDownloadDialog uGCDownloadDialog, List list2) {
        return UGCDownloadDialog.d1(uGCDownloadDialog, list2);
    }

    private final void y1() {
        int n8;
        Object object = this.Q0();
        int n9 = object.isEmpty();
        if (n9 != 0) {
            return;
        }
        Object object2 = this.R0();
        n9 = object2.size();
        if (n9 == (n8 = object.size())) {
            object = this.U0();
            n9 = 0;
            ((UGCDownloadViewModel)object).K(false);
            object = this.U0().C();
            object2 = Boolean.FALSE;
            ((b0)object).q(object2);
        } else {
            object2 = this.U0();
            object = CollectionsKt.W0((Iterable)object);
            ((UGCDownloadViewModel)object2).L((Set)object);
            object = this.U0().C();
            object2 = Boolean.TRUE;
            ((b0)object).q(object2);
        }
    }

    public static /* synthetic */ Unit z0(UGCDownloadDialog uGCDownloadDialog, List list2) {
        return UGCDownloadDialog.i1(uGCDownloadDialog, list2);
    }

    private final void z1(List object) {
        ArrayList<String> arrayList;
        block9: {
            block8: {
                boolean bl;
                if (object == null) break block8;
                object = (Iterable)object;
                arrayList = new ArrayList<String>();
                object = object.iterator();
                while (bl = object.hasNext()) {
                    UGCVideoDownload uGCVideoDownload = (UGCVideoDownload)object.next();
                    Object object2 = uGCVideoDownload.getResource();
                    String string2 = null;
                    if (object2 != null && (object2 = ((UGCVideoDownloadResource)object2).getId()) != null) {
                        DownloadEsHelper downloadEsHelper;
                        int n8 = object2.length();
                        if (n8 == 0) {
                            object2 = null;
                        }
                        if (object2 != null && (object2 = (downloadEsHelper = DownloadEsHelper.m.a()).q((String)object2)) != null) {
                            object2 = this.U0();
                            string2 = ((UGCDownloadViewModel)object2).t(uGCVideoDownload);
                        }
                    }
                    if (string2 == null) continue;
                    arrayList.add(string2);
                }
                object = CollectionsKt.W0(arrayList);
                if (object != null) break block9;
            }
            object = SetsKt.f();
        }
        if ((arrayList = this.q) != null) {
            ((com.transsnet.downloader.ugc.adapter.a)((Object)arrayList)).G1((Set)object);
        }
    }

    public Function3 n0() {
        return UGCDownloadDialog$bindingInflater$1.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public void onCreate(Bundle object) {
        String string2;
        Object object2;
        void var5_7;
        String string3;
        super.onCreate((Bundle)object);
        boolean bl = false;
        String string4 = null;
        if (object != null) {
            string3 = "key_download_save_instance";
            boolean n8 = ((BaseBundle)object).getBoolean(string3);
        } else {
            boolean bl2 = false;
            object = null;
        }
        if (var5_7 != false) {
            this.dismissAllowingStateLoss();
            return;
        }
        int n8 = R$style.DownloadBottomDialogTheme;
        this.setStyle(0, n8);
        object = this.getArguments();
        string3 = null;
        if (object != null) {
            object2 = "collection_id";
            object = ((BaseBundle)object).getString((String)object2);
        } else {
            boolean bl3 = false;
            object = null;
        }
        this.d = object;
        object = this.getArguments();
        if (object != null) {
            object2 = "COLLECTION_NAME";
            object = ((BaseBundle)object).getString((String)object2);
        } else {
            boolean bl4 = false;
            object = null;
        }
        this.f = object;
        object = this.getArguments();
        if (object != null) {
            object2 = "CATEGORY";
            object = ((BaseBundle)object).getString((String)object2);
        } else {
            boolean bl5 = false;
            object = null;
        }
        this.g = object;
        object = this.getArguments();
        if (object != null) {
            object2 = "SUBJECT_ID";
            object = ((BaseBundle)object).getString((String)object2);
        } else {
            boolean bl6 = false;
            object = null;
        }
        this.h = object;
        object = this.getArguments();
        if (object != null) {
            object2 = "ugc_video_id";
            object = ((BaseBundle)object).getString((String)object2);
        } else {
            boolean bl7 = false;
            object = null;
        }
        this.e = object;
        object = this.getArguments();
        object2 = "";
        if (object == null || (object = ((BaseBundle)object).getString(string2 = "PAGE_FROM")) == null) {
            object = object2;
        }
        this.i = object;
        object = this.getArguments();
        if (object != null && (object = ((BaseBundle)object).getString(string2 = "LAST_PAGE_FROM")) != null) {
            object2 = object;
        }
        this.j = object2;
        object = this.getArguments();
        if (object != null) {
            object2 = "OPS";
            object = ((BaseBundle)object).getString((String)object2);
        } else {
            boolean bl8 = false;
            object = null;
        }
        this.k = object;
        object = this.getArguments();
        if (object != null) {
            object2 = "TRACK_ID";
            object = ((BaseBundle)object).getString((String)object2);
        } else {
            boolean bl9 = false;
            object = null;
        }
        this.l = object;
        object = this.getArguments();
        if (object != null) {
            object2 = "PREVIOUS_TRACK_ID";
            object = ((BaseBundle)object).getString((String)object2);
        } else {
            boolean bl10 = false;
            object = null;
        }
        this.m = object;
        object = this.getArguments();
        if (object != null) {
            string3 = ((BaseBundle)object).getString("PREVIOUS_PAGE_VIDEO_ID");
        }
        this.n = string3;
        object = this.getArguments();
        if (object != null) {
            string4 = "IS_IMM_VERTICAL_VIDEO";
            bl = ((BaseBundle)object).getBoolean(string4);
        }
        this.o = bl;
        object = this.i;
        this.n1((String)object);
    }

    public Dialog onCreateDialog(Bundle object) {
        object = super.onCreateDialog((Bundle)object);
        Intrinsics.g(object, "onCreateDialog(...)");
        Window window = ((Dialog)object).getWindow();
        if (window != null) {
            int n8 = R$style.BottomShowAnimation;
            window.setWindowAnimations(n8);
            window.setGravity(80);
            n8 = 0x3F000000;
            float f9 = 0.5f;
            window.setDimAmount(f9);
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams layoutParams = window.getAttributes();
            if (layoutParams == null) {
                layoutParams = new WindowManager.LayoutParams();
            }
            layoutParams.width = -1;
            window.setBackgroundDrawable(null);
            window.setAttributes(layoutParams);
        }
        return object;
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("key_download_save_instance", true);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.initListener();
        this.initView();
        this.initViewModel();
    }

    public final void s1(Function4 function4) {
        Intrinsics.h(function4, "listener");
        this.s = function4;
    }
}

