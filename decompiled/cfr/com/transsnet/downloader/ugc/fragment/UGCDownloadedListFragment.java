/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LiveData;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.u0$b;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.popup.PopupManager;
import com.transsnet.downloader.ugc.adapter.c;
import com.transsnet.downloader.ugc.adapter.c$b;
import com.transsnet.downloader.ugc.adapter.c$d;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedListFragment$a;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedListFragment$b;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedListFragment$c;
import com.transsnet.downloader.ugc.fragment.UGCStaggeredListBaseFragment;
import com.transsnet.downloader.ugc.fragment.u;
import com.transsnet.downloader.ugc.fragment.v;
import com.transsnet.downloader.ugc.fragment.w;
import com.transsnet.downloader.ugc.fragment.x;
import com.transsnet.downloader.ugc.fragment.y;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import hj.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import my.a;
import my.g;

public final class UGCDownloadedListFragment
extends UGCStaggeredListBaseFragment {
    public static final UGCDownloadedListFragment$a m;
    private String l;

    static {
        UGCDownloadedListFragment$a uGCDownloadedListFragment$a;
        m = uGCDownloadedListFragment$a = new UGCDownloadedListFragment$a(null);
    }

    public static /* synthetic */ Unit k1(UGCDownloadedListFragment uGCDownloadedListFragment, a a9) {
        return UGCDownloadedListFragment.r1(uGCDownloadedListFragment, a9);
    }

    public static /* synthetic */ Unit l1(UGCDownloadedListFragment uGCDownloadedListFragment, g g9) {
        return UGCDownloadedListFragment.s1(uGCDownloadedListFragment, g9);
    }

    public static /* synthetic */ Unit m1(UGCDownloadedListFragment uGCDownloadedListFragment, Map map2) {
        return UGCDownloadedListFragment.t1(uGCDownloadedListFragment, map2);
    }

    public static /* synthetic */ Unit n1(UGCDownloadedListFragment uGCDownloadedListFragment) {
        return UGCDownloadedListFragment.v1(uGCDownloadedListFragment);
    }

    public static /* synthetic */ Unit o1(UGCDownloadedListFragment uGCDownloadedListFragment, Map map2) {
        return UGCDownloadedListFragment.u1(uGCDownloadedListFragment, map2);
    }

    private final String p1(String string2) {
        Object object = Utils.a();
        int n8 = R$string.ugc_tab_video;
        String string3 = ((Context)object).getString(n8);
        if ((n8 = (int)(Intrinsics.c(string2, string3) ? 1 : 0)) != 0) {
            string2 = "video";
        } else {
            n8 = R$string.ugc_tab_music;
            string3 = ((Context)object).getString(n8);
            if ((n8 = (int)(Intrinsics.c(string2, string3) ? 1 : 0)) != 0) {
                string2 = "music";
            } else {
                n8 = R$string.ugc_tab_education;
                string3 = ((Context)object).getString(n8);
                if ((n8 = (int)(Intrinsics.c(string2, string3) ? 1 : 0)) != 0) {
                    string2 = "education";
                } else {
                    n8 = R$string.ugc_tab_short_tv;
                    string3 = ((Context)object).getString(n8);
                    if ((n8 = (int)(Intrinsics.c(string2, string3) ? 1 : 0)) != 0) {
                        string2 = "short_tv";
                    } else {
                        n8 = R$string.ugc_tab_sport;
                        string3 = ((Context)object).getString(n8);
                        if ((n8 = (int)(Intrinsics.c(string2, string3) ? 1 : 0)) != 0) {
                            string2 = "sport";
                        } else {
                            n8 = R$string.ugc_tab_room;
                            string3 = ((Context)object).getString(n8);
                            if ((n8 = (int)(Intrinsics.c(string2, string3) ? 1 : 0)) != 0) {
                                string2 = "room";
                            } else {
                                n8 = R$string.ugc_tab_novel;
                                string3 = ((Context)object).getString(n8);
                                if ((n8 = (int)(Intrinsics.c(string2, string3) ? 1 : 0)) != 0) {
                                    string2 = "novel";
                                } else {
                                    n8 = R$string.ugc_tab_live;
                                    string3 = ((Context)object).getString(n8);
                                    if ((n8 = (int)(Intrinsics.c(string2, string3) ? 1 : 0)) != 0) {
                                        string2 = "live";
                                    } else {
                                        n8 = R$string.ugc_tab_kids;
                                        string3 = ((Context)object).getString(n8);
                                        if ((n8 = (int)(Intrinsics.c(string2, string3) ? 1 : 0)) != 0) {
                                            string2 = "kids";
                                        } else {
                                            n8 = R$string.ugc_tab_recreation;
                                            string3 = ((Context)object).getString(n8);
                                            if ((n8 = (int)(Intrinsics.c(string2, string3) ? 1 : 0)) != 0) {
                                                string2 = "recreation";
                                            } else {
                                                n8 = R$string.ugc_tab_movie;
                                                string3 = ((Context)object).getString(n8);
                                                if ((n8 = (int)(Intrinsics.c(string2, string3) ? 1 : 0)) != 0) {
                                                    string2 = "movie";
                                                } else {
                                                    n8 = R$string.ugc_tab_tv;
                                                    string3 = ((Context)object).getString(n8);
                                                    if ((n8 = (int)(Intrinsics.c(string2, string3) ? 1 : 0)) != 0) {
                                                        string2 = "tv";
                                                    } else {
                                                        n8 = R$string.ugc_tab_post;
                                                        boolean bl = Intrinsics.c(string2, object = ((Context)object).getString(n8));
                                                        if (bl) {
                                                            string2 = "post";
                                                        } else {
                                                            object = "TAB_ALL";
                                                            bl = Intrinsics.c(string2, object);
                                                            if (bl) {
                                                                string2 = "all";
                                                            } else {
                                                                object = Locale.ROOT;
                                                                string3 = string2.toLowerCase((Locale)object);
                                                                Intrinsics.g(string3, "toLowerCase(...)");
                                                                int n9 = 4;
                                                                String string4 = " ";
                                                                String string5 = "_";
                                                                string2 = StringsKt.Q(string3, string4, string5, false, n9, null);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return string2;
    }

    private final void q1() {
        Function1 function1 = new w(this);
        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
        Class<FlowEventBus> clazz = FlowEventBus.class;
        FlowEventBus flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
        String string2 = a.class.getName();
        String string3 = "getName(...)";
        Intrinsics.g(string2, string3);
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
        function1 = new x(this);
        flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
        string2 = g.class.getName();
        Intrinsics.g(string2, string3);
        a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
    }

    private static final Unit r1(UGCDownloadedListFragment object, a a9) {
        String string2 = "it";
        Intrinsics.h(a9, string2);
        object = ((UGCStaggeredListBaseFragment)object).x0();
        int n8 = 1;
        string2 = null;
        try {
            DownloadViewModel.N((DownloadViewModel)object, false, n8, null);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return Unit.a;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit s1(UGCDownloadedListFragment var0, g var1_2) {
        block12: {
            block11: {
                var2_3 = "event";
                Intrinsics.h(var1_2, (String)var2_3);
                try {
                    var2_3 = new ArrayList();
                    var3_4 = var0.D0();
                    if (var3_4 == null || (var3_4 = var3_4.getData()) == null) ** GOTO lbl46
                    var3_4 = (Iterable)var3_4;
                    var3_4 = var3_4.iterator();
                    var4_5 = 0;
                    var5_6 = null;
lbl11:
                    // 2 sources

                    while (var6_7 = var3_4.hasNext()) {
                        var7_8 = var3_4.next();
                        var8_9 = var4_5 + 1;
                        if (var4_5 >= 0) break block11;
                        CollectionsKt.u();
                        break block11;
                    }
                    ** GOTO lbl46
                }
                catch (Throwable var0_1) {
                    break block12;
                }
            }
            if ((var9_10 = (var7_8 = (c)var7_8) instanceof c$b) == 0) ** GOTO lbl44
            {
                var7_8 = (c$b)var7_8;
                var7_8 = var7_8.b();
                var10_11 = var7_8.getUgcVideoCollectionId();
                var11_12 = 1;
                if (var10_11 != null && (var9_10 = var10_11.length()) != 0) {
                    var9_10 = 0;
                    var10_11 = null;
                } else {
                    var9_10 = var11_12;
                }
                if (var9_10 == 0) {
                    var10_11 = var7_8.getUgcVideoCollectionId();
                    var9_10 = (int)Intrinsics.c(var10_11, var12_13 = var1_2.a());
                    if (var9_10 == 0 || !(var6_7 = Intrinsics.c(var7_8 = var7_8.getUgcVideoId(), var10_11 = var1_2.c()))) {
                        var11_12 = 0;
                    }
                } else {
                    var7_8 = var7_8.getUgcVideoId();
                    var10_11 = var1_2.c();
                    var11_12 = (int)Intrinsics.c(var7_8, var10_11);
                }
                if (var11_12 != 0) {
                    var5_6 = var4_5;
                    var2_3.add(var5_6);
                }
lbl44:
                // 4 sources

                var4_5 = var8_9;
                ** GOTO lbl11
lbl46:
                // 2 sources

                var2_3 = var2_3.iterator();
                while ((var13_14 = var2_3.hasNext()) != 0) {
                    var3_4 = var2_3.next();
                    var3_4 = (Number)var3_4;
                    var13_14 = var3_4.intValue();
                    var14_15 = var1_2.b();
                    var0.g1(var13_14, var14_15);
                }
                return Unit.a;
            }
        }
        var0_1.printStackTrace();
        return Unit.a;
    }

    private static final Unit t1(UGCDownloadedListFragment uGCDownloadedListFragment, Map list2) {
        int n8;
        String string2 = uGCDownloadedListFragment.l;
        String string3 = "TAB_ALL";
        int n9 = Intrinsics.c(string2, string3);
        if (n9 != 0) {
            if (list2 == null || (list2 = list2.values()) == null || (list2 = CollectionsKt.x(list2)) == null) {
                list2 = CollectionsKt.l();
            }
        } else if (list2 == null || (list2 = (List)list2.get(string2 = uGCDownloadedListFragment.l)) == null) {
            list2 = CollectionsKt.l();
        }
        if ((n9 = list2.size()) > (n8 = 3)) {
            n9 = 0;
            string2 = null;
            list2 = list2.subList(0, n8);
        }
        uGCDownloadedListFragment.w1(list2);
        return Unit.a;
    }

    private static final Unit u1(UGCDownloadedListFragment uGCDownloadedListFragment, Map object) {
        String string2 = uGCDownloadedListFragment.l;
        boolean bl = Intrinsics.c(string2, "TAB_ALL");
        Object object2 = null;
        if (bl) {
            if (object != null && (object = object.values()) != null) {
                object = (Iterable)object;
                object2 = CollectionsKt.x((Iterable)object);
            }
        } else if (object != null) {
            string2 = uGCDownloadedListFragment.l;
            object2 = object = object.get(string2);
            object2 = (List)object;
        }
        uGCDownloadedListFragment.w1((List)object2);
        return Unit.a;
    }

    private static final Unit v1(UGCDownloadedListFragment object) {
        Navigator navigator = TheRouter.c("/download/transfer");
        object = ((Fragment)object).requireContext();
        Navigator.x(navigator, (Context)object, null, 2, null);
        return Unit.a;
    }

    private final void w1(List object) {
        boolean bl;
        boolean bl2;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Object object2 = object;
        object2 = (Collection)object;
        if (object2 != null && !(bl2 = object2.isEmpty())) {
            object = ((Iterable)object).iterator();
            while (bl2 = object.hasNext()) {
                object2 = (DownloadBean)object.next();
                c$b c$b = new c$b((DownloadBean)object2);
                arrayList.add(c$b);
            }
        } else {
            object = c$d.a;
            arrayList.add(object);
        }
        this.a1(arrayList);
        object = this.D0();
        if (object != null) {
            ((BaseQuickAdapter)object).n1(arrayList);
        }
        object = this.getLogViewConfig();
        boolean bl3 = true;
        if (object == null || (bl = ((b)object).i()) != bl3) {
            this.u0();
            object = this.getLogViewConfig();
            if (object != null) {
                ((b)object).k(bl3);
            }
        }
        this.b1();
    }

    public String E0() {
        int n8;
        String string2;
        String string3 = this.C0();
        boolean bl = Intrinsics.c(string3, string2 = "ugc_sub");
        string3 = bl ? "/download/ugc_my_downloaded" : "/download/ugc_downloaded";
        string2 = this.l;
        if (string2 == null || (string2 = this.p1(string2)) == null) {
            string2 = "";
        }
        if ((n8 = string2.length()) > 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append("_");
            stringBuilder.append(string2);
            string3 = stringBuilder.toString();
        }
        return string3;
    }

    public void S0(DownloadBean object, View view, int n8) {
        Intrinsics.h(object, "bean");
        Intrinsics.h(view, "view");
        Object object2 = DownloadEsHelper.m.a();
        String string2 = ((DownloadBean)object).getResourceId();
        if (string2 == null) {
            string2 = ((DownloadBean)object).getUrl();
        }
        if ((object2 = ((DownloadEsHelper)object2).q(string2)) != null) {
            object = object2;
        }
        object2 = new PopupManager(n8, (DownloadBean)object);
        ((PopupManager)object2).J(view, 1);
        object = new y(this);
        ((PopupManager)object2).C((Function0)object);
        object = new UGCDownloadedListFragment$b(this);
        ((PopupManager)object2).B((u0$b)object);
    }

    public void initListener() {
        super.initListener();
        this.q1();
    }

    public void initViewModel() {
        super.initViewModel();
        Object object = this.C0();
        Object object2 = "ugc_home";
        boolean bl = Intrinsics.c(object, object2);
        if (bl) {
            object = this.x0().L();
            object2 = new u(this);
            UGCDownloadedListFragment$c uGCDownloadedListFragment$c = new UGCDownloadedListFragment$c((Function1)object2);
            ((LiveData)object).j(this, uGCDownloadedListFragment$c);
        } else {
            object2 = "ugc_sub";
            boolean bl2 = Intrinsics.c(object, object2);
            if (bl2) {
                object = this.x0().L();
                object2 = new v(this);
                UGCDownloadedListFragment$c uGCDownloadedListFragment$c = new UGCDownloadedListFragment$c((Function1)object2);
                ((LiveData)object).j(this, uGCDownloadedListFragment$c);
            }
        }
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = this.getArguments();
        if (object != null) {
            String string2 = "arg_tab_title";
            this.l = object = ((BaseBundle)object).getString(string2);
        }
    }

    public void receiveArguments() {
        super.receiveArguments();
    }
}

