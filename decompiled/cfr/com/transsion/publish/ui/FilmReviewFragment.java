/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.ImageUtils;
import com.blankj.utilcode.util.KeyboardUtils;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.widget.dialog.TRBaseDialog;
import com.tn.lib.widget.dialog.TRDialog;
import com.tn.lib.widget.dialog.TRDialog$a;
import com.tn.lib.widget.dialog.TRDialogListener;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.publish.PublishService;
import com.transsion.publish.PublishService$a;
import com.transsion.publish.R$color;
import com.transsion.publish.R$drawable;
import com.transsion.publish.R$id;
import com.transsion.publish.R$string;
import com.transsion.publish.api.AudioEntity;
import com.transsion.publish.api.GroupBean;
import com.transsion.publish.api.LinkEntity;
import com.transsion.publish.api.PhotoEntity;
import com.transsion.publish.api.VsMediaInfo;
import com.transsion.publish.api.bean.MediaAudioEntity;
import com.transsion.publish.api.bean.MediaCoverEntity;
import com.transsion.publish.api.bean.MediaImageEntity;
import com.transsion.publish.api.bean.MediaLinkEntity;
import com.transsion.publish.api.bean.MediaVideoEntity;
import com.transsion.publish.api.bean.RequestPostEntity;
import com.transsion.publish.api.bean.RequestPostMediaEntity;
import com.transsion.publish.bean.BigImageBean;
import com.transsion.publish.bean.CoverEntity;
import com.transsion.publish.ui.FilmReviewActivity;
import com.transsion.publish.ui.FilmReviewFragment$a;
import com.transsion.publish.ui.FilmReviewFragment$b;
import com.transsion.publish.ui.FilmReviewFragment$c;
import com.transsion.publish.ui.FilmReviewFragment$d;
import com.transsion.publish.ui.SelectImageActivity;
import com.transsion.publish.ui.SelectImageActivity$a;
import com.transsion.publish.ui.SelectLocationActivity;
import com.transsion.publish.ui.SelectMusicActivity;
import com.transsion.publish.ui.SelectVideoActivity;
import com.transsion.publish.ui.a0;
import com.transsion.publish.ui.b0;
import com.transsion.publish.ui.c0;
import com.transsion.publish.ui.d0;
import com.transsion.publish.ui.h;
import com.transsion.publish.ui.i;
import com.transsion.publish.ui.j;
import com.transsion.publish.ui.k;
import com.transsion.publish.ui.l;
import com.transsion.publish.ui.m;
import com.transsion.publish.ui.n;
import com.transsion.publish.ui.o;
import com.transsion.publish.ui.p;
import com.transsion.publish.ui.q;
import com.transsion.publish.ui.r;
import com.transsion.publish.ui.s;
import com.transsion.publish.ui.t;
import com.transsion.publish.ui.u;
import com.transsion.publish.ui.v;
import com.transsion.publish.ui.w;
import com.transsion.publish.ui.x;
import com.transsion.publish.ui.y;
import com.transsion.publish.ui.z;
import com.transsion.publish.view.ObservableScrollView;
import com.transsion.publish.view.ObservableScrollView$a;
import com.transsion.publish.view.operation.OperationBarView;
import com.transsion.publish.viewmodel.d;
import com.transsion.room.api.IRoomApi;
import com.transsion.room.api.bean.LocationPlace;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import ej.f;
import ej.f$a;
import ej.f$b;
import f.g$e;
import f.g$f;
import fp.a;
import ip.b$a;
import ip.b$b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import kp.b;
import lg.a$a;
import mp.g;
import ye.c;

public final class FilmReviewFragment
extends BaseFragment
implements TRDialogListener,
com.transsion.publish.adapter.a,
b$b {
    public static final FilmReviewFragment$a Companion;
    public static final String PAGE_NAME = "publish_post";
    private final int DESC_MAX;
    private String TAG = "TNPublish";
    private final int TITLE_MAX;
    private CoverEntity coverPath;
    private LocationPlace curLocationBean;
    private GroupBean groupBean;
    private boolean hasFocus;
    private com.transsion.publish.adapter.g imageAdapter;
    private ImageView imageIcon;
    private boolean isBold;
    private boolean isNeedShowLoginActivity;
    private MediaLinkEntity linkEntity;
    private LocationPlace locationBean;
    private final Lazy loginApi$delegate;
    private androidx.activity.result.b loginLaunch;
    private final Lazy mRoomApi$delegate;
    private final Runnable mRunnable;
    private Subject mSubject;
    private com.transsion.publish.adapter.r managerAdapter;
    private a operationMenu;
    private int postStar;
    private d postViewModel;
    private final Lazy publishModel$delegate;
    private int publishType;
    private boolean requestGroup;
    private long showTime;
    private int sourceMode;
    private int sourceType;
    private boolean underOS33;
    private com.transsion.publish.adapter.v videoAdapter;
    private ImageView videoIcon;
    private androidx.activity.result.b videoSelectLauncher;

    static {
        FilmReviewFragment$a filmReviewFragment$a;
        Companion = filmReviewFragment$a = new FilmReviewFragment$a(null);
    }

    public FilmReviewFragment() {
        this.TITLE_MAX = 100;
        this.DESC_MAX = 1000;
        Object object = new h();
        this.mRoomApi$delegate = object = LazyKt.b((Function0)object);
        object = new s();
        this.loginApi$delegate = object = LazyKt.b((Function0)object);
        object = new w();
        this.publishModel$delegate = object = LazyKt.b((Function0)object);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 33;
        if (n8 < n9) {
            n8 = 1;
        } else {
            n8 = 0;
            object = null;
        }
        this.underOS33 = n8;
        this.mRunnable = object = new x(this);
    }

    public static /* synthetic */ Unit a0(FilmReviewFragment filmReviewFragment, a a9) {
        return FilmReviewFragment.observe$lambda$23(filmReviewFragment, a9);
    }

    public static final /* synthetic */ int access$getDESC_MAX$p(FilmReviewFragment filmReviewFragment) {
        return filmReviewFragment.DESC_MAX;
    }

    public static final /* synthetic */ int access$getTITLE_MAX$p(FilmReviewFragment filmReviewFragment) {
        return filmReviewFragment.TITLE_MAX;
    }

    public static final /* synthetic */ boolean access$isBold$p(FilmReviewFragment filmReviewFragment) {
        return filmReviewFragment.isBold;
    }

    public static final /* synthetic */ void access$setBold$p(FilmReviewFragment filmReviewFragment, boolean bl) {
        filmReviewFragment.isBold = bl;
    }

    public static /* synthetic */ void b0(FilmReviewFragment filmReviewFragment) {
        FilmReviewFragment.startLink$lambda$32(filmReviewFragment);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final void backSaveDialog() {
        int n8;
        Object object;
        HashMap<Object, String> hashMap = "getString(...)";
        try {
            object = new TRDialog$a();
            n8 = R$string.cover_save_des;
        }
        catch (Exception exception) {
            return;
        }
        String string2 = this.getString(n8);
        Intrinsics.g(string2, (String)((Object)hashMap));
        object = ((TRDialog$a)object).g(string2);
        n8 = R$string.cover_save_right;
        string2 = this.getString(n8);
        Intrinsics.g(string2, (String)((Object)hashMap));
        object = ((TRDialog$a)object).e(string2);
        n8 = R$string.cover_save_left;
        string2 = this.getString(n8);
        Intrinsics.g(string2, (String)((Object)hashMap));
        hashMap = ((TRDialog$a)object).j(string2);
        int n9 = R$drawable.btn_bg_dialog_edit_selector;
        hashMap = ((TRDialog$a)((Object)hashMap)).h(n9);
        n9 = R$drawable.btn_bg_dialog_edit_selector;
        hashMap = ((TRDialog$a)((Object)hashMap)).c(n9);
        n9 = com.tn.lib.widget.R$color.error_50;
        n9 = com.blankj.utilcode.util.h.a(n9);
        hashMap = ((TRDialog$a)((Object)hashMap)).i(n9);
        hashMap = ((TRDialog$a)((Object)hashMap)).f(this);
        hashMap = ((TRDialog$a)((Object)hashMap)).a();
        object = "back_save";
        ((TRBaseDialog)((Object)hashMap)).d0(this, (String)object);
        hashMap = new HashMap<Object, String>();
        object = "module_name";
        string2 = "back_save_dialog";
        hashMap.put(object, string2);
        object = hj.i.a;
        string2 = this.getPageName();
        ((hj.i)object).D(string2, hashMap);
    }

    private final RequestPostEntity buildRequest() {
        int n8;
        Object object = (hp.h)this.getMViewBinding();
        CharSequence charSequence = null;
        if (object != null && (object = ((hp.h)object).c) != null) {
            object = ((EditText)object).getText();
        } else {
            n8 = 0;
            object = null;
        }
        Object object2 = String.valueOf(object);
        int n9 = 4;
        String string2 = StringsKt.Q((String)object2, "\\n", "", false, n9, null);
        int n10 = 4;
        String string3 = "\\t";
        String string4 = "";
        object = StringsKt.Q(string2, string3, string4, false, n10, null);
        object2 = new RequestPostEntity();
        Object object3 = this.groupBean;
        Object object4 = "0";
        if (object3 == null || (object3 = ((GroupBean)object3).getGroupId()) == null) {
            object3 = object4;
        }
        ((RequestPostEntity)object2).setGroupId((String)object3);
        int n11 = this.postStar;
        object3 = String.valueOf(n11);
        ((RequestPostEntity)object2).setScore((String)object3);
        object3 = this.linkEntity;
        ((RequestPostEntity)object2).setLink((MediaLinkEntity)object3);
        object3 = this.mSubject;
        if (object3 != null && (object3 = ((Subject)object3).getSubjectId()) != null) {
            object4 = object3;
        }
        ((RequestPostEntity)object2).setSubjectId((String)object4);
        object3 = (hp.h)this.getMViewBinding();
        if (object3 != null && (object3 = ((hp.h)object3).d) != null) {
            charSequence = ((EditText)object3).getText();
        }
        charSequence = String.valueOf(charSequence);
        ((RequestPostEntity)object2).setTitle((String)charSequence);
        ((RequestPostEntity)object2).setContent((String)object);
        n8 = this.sourceType;
        ((RequestPostEntity)object2).setPublishType(n8);
        object = this.locationBean;
        double d9 = 0.0;
        double d10 = object != null && (object = ((LocationPlace)object).getLon()) != null ? (Double)object : d9;
        ((RequestPostEntity)object2).setLon(d10);
        object = this.locationBean;
        if (object != null && (object = ((LocationPlace)object).getLat()) != null) {
            d9 = (Double)object;
        }
        ((RequestPostEntity)object2).setLat(d9);
        object = this.locationBean;
        if (object == null || (object = ((LocationPlace)object).getName()) == null) {
            object = "";
        }
        ((RequestPostEntity)object2).setPoiName((String)object);
        this.detectionSelect((RequestPostEntity)object2);
        return object2;
    }

    public static /* synthetic */ void c0(FilmReviewFragment filmReviewFragment, FilmReviewFragment$d filmReviewFragment$d) {
        FilmReviewFragment.showActivityTips$lambda$14$lambda$13(filmReviewFragment, filmReviewFragment$d);
    }

    private final void checkBottomMargin() {
    }

    private final void checkCover(RequestPostMediaEntity requestPostMediaEntity) {
        Serializable serializable = this.coverPath;
        if (serializable != null) {
            int n8;
            serializable = new MediaCoverEntity();
            Object object = this.coverPath;
            if (object != null) {
                object = ((CoverEntity)object).getUrl();
            } else {
                n8 = 0;
                object = null;
            }
            ((MediaCoverEntity)serializable).setUrl((String)object);
            object = this.coverPath;
            long l8 = object != null && (object = ((CoverEntity)object).getSize()) != null ? (Long)object : 0L;
            ((MediaCoverEntity)serializable).setSize(l8);
            object = this.coverPath;
            int n9 = 0;
            if (object != null && (object = ((CoverEntity)object).getWidth()) != null) {
                n8 = (Integer)object;
            } else {
                n8 = 0;
                object = null;
            }
            ((MediaCoverEntity)serializable).setWidth(n8);
            object = this.coverPath;
            if (object != null && (object = ((CoverEntity)object).getHeight()) != null) {
                n9 = (Integer)object;
            }
            ((MediaCoverEntity)serializable).setHeight(n9);
            requestPostMediaEntity.setCover((MediaCoverEntity)serializable);
        }
    }

    private final boolean checkLogin() {
        boolean bl;
        Object object = this.getLoginApi();
        int n8 = 1;
        if (object != null && !(bl = object.a())) {
            androidx.activity.result.b b9 = this.loginLaunch;
            if (b9 == null) {
                this.isNeedShowLoginActivity = n8;
            }
            if (b9 != null) {
                Object object2 = this.requireContext();
                Intrinsics.g(object2, "requireContext(...)");
                object = object.o((Context)object2);
                n8 = R$string.post_login_title;
                object2 = this.getString(n8);
                String string2 = "title_name";
                ((Intent)object).putExtra(string2, (String)object2);
                b9.a(object);
            }
            return false;
        }
        return n8 != 0;
    }

    private final void checkVideoCover(RequestPostMediaEntity requestPostMediaEntity, VsMediaInfo object) {
        Object object2 = ((VsMediaInfo)object).getImagePath();
        boolean bl = TextUtils.isEmpty((CharSequence)object2);
        if (!bl) {
            object2 = ImageUtils.d(((VsMediaInfo)object).getImagePath());
            MediaCoverEntity mediaCoverEntity = new MediaCoverEntity();
            object = ((VsMediaInfo)object).getImagePath();
            mediaCoverEntity.setUrl((String)object);
            object = null;
            Object object3 = object2[0];
            int n8 = 1;
            Object object4 = object2[n8];
            reference var6_7 = object3 * object4;
            long l8 = (long)var6_7;
            mediaCoverEntity.setSize(l8);
            Object object5 = object2[0];
            mediaCoverEntity.setWidth((int)object5);
            object5 = object2[n8];
            mediaCoverEntity.setHeight((int)object5);
            requestPostMediaEntity.setCover(mediaCoverEntity);
        }
    }

    private final void clickPostTrace() {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("module_name", "post");
        hj.i i8 = hj.i.a;
        String string2 = this.getPageName();
        i8.p(string2, hashMap);
    }

    private final void clickTrace(String object) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("click", (String)object);
        object = hj.i.a;
        String string2 = this.getPageName();
        ((hj.i)object).p(string2, hashMap);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final void coverClearDialog() {
        int n8;
        Object object;
        Object object2 = "getString(...)";
        try {
            object = new TRDialog$a();
            n8 = R$string.cover_clear_des;
        }
        catch (Exception exception) {
            return;
        }
        String string2 = this.getString(n8);
        Intrinsics.g(string2, (String)object2);
        object = ((TRDialog$a)object).g(string2);
        n8 = R$string.cover_clear_left;
        string2 = this.getString(n8);
        Intrinsics.g(string2, (String)object2);
        object = ((TRDialog$a)object).e(string2);
        n8 = R$string.cover_clear_right;
        string2 = this.getString(n8);
        Intrinsics.g(string2, (String)object2);
        object2 = ((TRDialog$a)object).j(string2);
        int n9 = R$drawable.btn_bg_dialog_edit_selector;
        object2 = ((TRDialog$a)object2).h(n9);
        n9 = R$drawable.btn_bg_dialog_edit_selector;
        object2 = ((TRDialog$a)object2).c(n9);
        n9 = com.transsion.baseui.R$color.base_color_black;
        n9 = com.blankj.utilcode.util.h.a(n9);
        object2 = ((TRDialog$a)object2).i(n9);
        object2 = ((TRDialog$a)object2).f(this);
        object2 = ((TRDialog$a)object2).a();
        object = "clear_cover";
        ((TRBaseDialog)object2).d0(this, (String)object);
    }

    public static /* synthetic */ void d0(FilmReviewFragment filmReviewFragment, Uri uri) {
        FilmReviewFragment.initRegisterMediaSelector$lambda$31(filmReviewFragment, uri);
    }

    private final void deleteAudio() {
        int n8;
        int n9;
        com.transsion.publish.adapter.r r8 = null;
        this.coverPath = null;
        Object object = (hp.h)this.getMViewBinding();
        if (object != null && (object = ((hp.h)object).o) != null && (n9 = ((View)object).getVisibility()) == 0) {
            int n10;
            object = (hp.h)this.getMViewBinding();
            n8 = 8;
            if (object != null && (object = ((hp.h)object).o) != null) {
                ((View)object).setVisibility(n8);
            }
            if ((n9 = this.sourceType) == (n10 = 1)) {
                object = (hp.h)this.getMViewBinding();
                if (object != null && (object = ((hp.h)object).q) != null) {
                    ((View)object).setVisibility(0);
                }
            } else {
                object = (hp.h)this.getMViewBinding();
                if (object != null && (object = ((hp.h)object).q) != null) {
                    ((View)object).setVisibility(n8);
                }
            }
            if ((object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).g) != null) {
                ((ImageView)object).setImageResource(0);
            }
            if ((object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).g) != null) {
                ((View)object).setBackgroundResource(0);
            }
            if ((object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).j) != null) {
                ((View)object).requestLayout();
            }
        }
        if ((object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).m) != null) {
            ((OperationBarView)object).resetItem();
        }
        if ((object = this.operationMenu) != null) {
            if (object != null) {
                object = ((a)object).a();
            } else {
                n9 = 0;
                object = null;
            }
            if (object != null) {
                object = this.managerAdapter;
                if (object != null) {
                    Object object2 = this.operationMenu;
                    if (object2 != null) {
                        object2 = ((a)object2).a();
                    } else {
                        n8 = 0;
                        object2 = null;
                    }
                    Intrinsics.e(object2);
                    ((com.transsion.publish.adapter.r)object).I((in.a)object2);
                }
                this.operationMenu = null;
            }
        }
        if ((r8 = this.managerAdapter) != null) {
            r8.u();
        }
    }

    private final void deleteLocation() {
        Object object = this.operationMenu;
        if (object != null && (object = object != null ? ((a)object).g() : null) != null) {
            object = this.managerAdapter;
            if (object != null) {
                Object object2 = this.operationMenu;
                object2 = object2 != null ? ((a)object2).g() : null;
                Intrinsics.e(object2);
                ((com.transsion.publish.adapter.r)object).I((in.a)object2);
            }
            this.locationBean = null;
            this.operationMenu = null;
        }
    }

    private final void detectionSelect(RequestPostEntity object) {
        int n8;
        Object object2 = (hp.h)this.getMViewBinding();
        if (object2 != null && (object2 = ((hp.h)object2).m) != null) {
            object2 = ((OperationBarView)object2).getSelectItem();
        } else {
            n8 = 0;
            object2 = null;
        }
        RequestPostMediaEntity requestPostMediaEntity = new RequestPostMediaEntity();
        ((RequestPostEntity)object).setMedia(requestPostMediaEntity);
        if (object2 != null) {
            object2 = (Iterable)object2;
            object = object2.iterator();
            while ((n8 = object.hasNext()) != 0) {
                int n9;
                long l8;
                Object object3;
                Serializable serializable;
                boolean bl;
                Object object4;
                int n10;
                object2 = (Number)object.next();
                n8 = ((Number)object2).intValue();
                int n11 = 1;
                long l9 = 0L;
                if (n8 != 0) {
                    long l10;
                    n10 = 1000;
                    if (n8 != n11) {
                        n11 = 2;
                        if (n8 != n11) continue;
                        requestPostMediaEntity.setMediaType(n11);
                        object2 = new Object();
                        requestPostMediaEntity.setAudio((List)object2);
                        object2 = this.managerAdapter;
                        if (object2 != null && (object2 = ((com.transsion.publish.adapter.r)object2).v()) != null) {
                            object2 = ((Iterable)object2).iterator();
                            while ((n11 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                                object4 = (in.a)object2.next();
                                bl = object4 instanceof AudioEntity;
                                if (!bl) continue;
                                serializable = new MediaAudioEntity();
                                object4 = (AudioEntity)object4;
                                object3 = String.valueOf(((AudioEntity)object4).getLocalPath());
                                ((MediaAudioEntity)serializable).setUrl((String)object3);
                                l8 = ((AudioEntity)object4).getSize();
                                ((MediaAudioEntity)serializable).setSize(l8);
                                object3 = ((AudioEntity)object4).getDuration();
                                l8 = object3 != null ? (Long)object3 : l9;
                                n9 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
                                if (n9 > 0) {
                                    if ((object4 = ((AudioEntity)object4).getDuration()) != null) {
                                        l8 = (Long)object4;
                                        l10 = n10;
                                        l8 /= l10;
                                    } else {
                                        l8 = l9;
                                    }
                                    ((MediaAudioEntity)serializable).setDuration(l8);
                                }
                                ((MediaAudioEntity)serializable).setBitrate(l9);
                                object4 = requestPostMediaEntity.getAudio();
                                if (object4 == null) continue;
                                object4.add(serializable);
                            }
                        }
                        this.checkCover(requestPostMediaEntity);
                        continue;
                    }
                    n8 = 4;
                    requestPostMediaEntity.setMediaType(n8);
                    object2 = new Object();
                    requestPostMediaEntity.setVideo((List)object2);
                    object2 = this.videoAdapter;
                    if (object2 == null || (object2 = ((com.transsion.publish.adapter.v)object2).m()) == null) continue;
                    object2 = ((Iterable)object2).iterator();
                    while ((n11 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                        long l11;
                        object4 = (VsMediaInfo)object2.next();
                        bl = ((VsMediaInfo)object4).isAdd();
                        if (bl) continue;
                        serializable = new MediaVideoEntity();
                        object3 = String.valueOf(((VsMediaInfo)object4).getVideoPath());
                        ((MediaVideoEntity)serializable).setUrl((String)object3);
                        object3 = ((VsMediaInfo)object4).getImagePath();
                        ((MediaVideoEntity)serializable).setImagePath((String)object3);
                        n9 = ((VsMediaInfo)object4).getWidth();
                        if (n9 > 0) {
                            n9 = ((VsMediaInfo)object4).getWidth();
                            ((MediaVideoEntity)serializable).setWidth(n9);
                        }
                        if ((n9 = ((VsMediaInfo)object4).getHeight()) > 0) {
                            n9 = ((VsMediaInfo)object4).getHeight();
                            ((MediaVideoEntity)serializable).setHeight(n9);
                        }
                        if ((n9 = (int)((l11 = (l8 = ((VsMediaInfo)object4).getVideoDuration()) - l9) == 0L ? 0 : (l11 < 0L ? -1 : 1))) > 0) {
                            l8 = ((VsMediaInfo)object4).getVideoDuration();
                            l10 = n10;
                            ((MediaVideoEntity)serializable).setDuration(l8 /= l10);
                        }
                        l8 = ((VsMediaInfo)object4).getVideoSize();
                        ((MediaVideoEntity)serializable).setSize(l8);
                        n9 = 0;
                        ((MediaVideoEntity)serializable).setFps(0);
                        ((MediaVideoEntity)serializable).setBitrate(0);
                        ((MediaVideoEntity)serializable).setDefinition(0);
                        object3 = requestPostMediaEntity.getVideo();
                        if (object3 != null) {
                            object3.add(serializable);
                        }
                        this.checkVideoCover(requestPostMediaEntity, (VsMediaInfo)object4);
                    }
                    continue;
                }
                requestPostMediaEntity.setMediaType(n11);
                object2 = new Object();
                object4 = this.imageAdapter;
                if (object4 != null && (object4 = ((com.transsion.publish.adapter.g)object4).m()) != null) {
                    object4 = ((Iterable)object4).iterator();
                    while ((n10 = (int)(object4.hasNext() ? 1 : 0)) != 0) {
                        long l12;
                        Serializable serializable2 = (PhotoEntity)object4.next();
                        bl = serializable2.isAdd();
                        if (bl) continue;
                        serializable = new MediaImageEntity();
                        object3 = String.valueOf(serializable2.getLocalPath());
                        ((MediaImageEntity)serializable).setUrl((String)object3);
                        n9 = serializable2.getWidth();
                        if (n9 > 0) {
                            n9 = serializable2.getWidth();
                            object3 = n9;
                            ((MediaImageEntity)serializable).setWidth((Integer)object3);
                        }
                        if ((n9 = serializable2.getHeight()) > 0) {
                            n9 = serializable2.getHeight();
                            object3 = n9;
                            ((MediaImageEntity)serializable).setHeight((Integer)object3);
                        }
                        if ((n9 = (int)((l12 = (l8 = serializable2.getImageSize()) - l9) == 0L ? 0 : (l12 < 0L ? -1 : 1))) > 0) {
                            l8 = serializable2.getImageSize();
                            serializable2 = Long.valueOf(l8);
                            ((MediaImageEntity)serializable).setSize((Long)serializable2);
                        }
                        object2.add((Serializable)serializable);
                    }
                }
                requestPostMediaEntity.setImage((List)object2);
            }
        }
    }

    private final void disposeOperate(a object) {
        int n8;
        int n9;
        int n10;
        int n11;
        this.operationMenu = object;
        this.hideOpertaionDialog();
        Integer n12 = ((a)object).e();
        int n13 = 6;
        int n14 = 5;
        if (n12 != null && (n11 = n12.intValue()) == 0) {
            this.refreshImage((a)object);
        } else if (n12 != null && (n11 = n12.intValue()) == (n10 = 1)) {
            this.refreshVideo((a)object);
        } else if (n12 != null && (n11 = n12.intValue()) == (n10 = 2)) {
            this.refreshAudio((a)object);
        } else if (n12 != null && (n11 = n12.intValue()) == n14) {
            this.refreshCover((a)object);
        } else if (n12 != null && (n11 = n12.intValue()) == (n10 = 3)) {
            this.refreshWork((a)object);
        } else if (n12 != null && (n11 = n12.intValue()) == n13) {
            this.refreshGroup((a)object);
        } else if (n12 != null && (n11 = n12.intValue()) == (n10 = 4)) {
            this.refreshLink((a)object);
        } else if (n12 != null && (n9 = n12.intValue()) == (n11 = 8)) {
            this.refreshLocation((a)object);
        }
        n12 = ((a)object).e();
        if (n12 == null || (n9 = n12.intValue()) != n14 || (object = ((a)object).e()) == null || (n8 = ((Integer)object).intValue()) != n13) {
            this.checkBottomMargin();
        }
    }

    public static /* synthetic */ void e0(FilmReviewFragment filmReviewFragment) {
        FilmReviewFragment.refreshVideo$lambda$27(filmReviewFragment);
    }

    public static /* synthetic */ void f0(FilmReviewFragment filmReviewFragment) {
        FilmReviewFragment.initView$lambda$8$lambda$7(filmReviewFragment);
    }

    public static /* synthetic */ Unit g0(Context context, FilmReviewFragment filmReviewFragment, boolean bl) {
        return FilmReviewFragment.startLocation$lambda$33(context, filmReviewFragment, bl);
    }

    private final List getAddImageEntity() {
        ArrayList<PhotoEntity> arrayList = new ArrayList<PhotoEntity>();
        PhotoEntity photoEntity = new PhotoEntity();
        photoEntity.setAdd(true);
        arrayList.add(photoEntity);
        return arrayList;
    }

    private final List getAddVideoEntity() {
        ArrayList<VsMediaInfo> arrayList = new ArrayList<VsMediaInfo>();
        VsMediaInfo vsMediaInfo = new VsMediaInfo();
        vsMediaInfo.setAdd(true);
        arrayList.add(vsMediaInfo);
        return arrayList;
    }

    private final void getImageIconView() {
        Object object = (hp.h)this.getMViewBinding();
        if (object != null && (object = ((hp.h)object).m) != null && (object = ((OperationBarView)object).getRv()) != null) {
            l l8 = new l(this);
            ((View)object).post(l8);
        }
    }

    private static final void getImageIconView$lambda$11(FilmReviewFragment filmReviewFragment) {
        int n8;
        Object object = (hp.h)filmReviewFragment.getMViewBinding();
        if (object != null && (object = ((hp.h)object).m) != null && (object = ((OperationBarView)object).getRv()) != null) {
            n8 = 0;
            object = ((RecyclerView)object).findViewHolderForAdapterPosition(0);
        } else {
            object = null;
        }
        n8 = object instanceof op.f;
        if (n8 != 0) {
            object = ((op.f)object).itemView;
            n8 = R$id.image;
            filmReviewFragment.imageIcon = object = (ImageView)((View)object).findViewById(n8);
        }
    }

    private final ILoginApi getLoginApi() {
        return (ILoginApi)this.loginApi$delegate.getValue();
    }

    private final IRoomApi getMRoomApi() {
        return (IRoomApi)this.mRoomApi$delegate.getValue();
    }

    private final String getPageName() {
        return PAGE_NAME;
    }

    private final b getPublishModel() {
        return (b)this.publishModel$delegate.getValue();
    }

    private final void getVideoIconView() {
        Object object = (hp.h)this.getMViewBinding();
        if (object != null && (object = ((hp.h)object).m) != null && (object = ((OperationBarView)object).getRv()) != null) {
            k k8 = new k(this);
            ((View)object).post(k8);
        }
    }

    private static final void getVideoIconView$lambda$10(FilmReviewFragment filmReviewFragment) {
        int n8;
        Object object = (hp.h)filmReviewFragment.getMViewBinding();
        if (object != null && (object = ((hp.h)object).m) != null && (object = ((OperationBarView)object).getRv()) != null) {
            n8 = 1;
            object = ((RecyclerView)object).findViewHolderForAdapterPosition(n8);
        } else {
            object = null;
        }
        n8 = object instanceof op.f;
        if (n8 != 0) {
            object = ((op.f)object).itemView;
            n8 = R$id.image;
            filmReviewFragment.videoIcon = object = (ImageView)((View)object).findViewById(n8);
        }
    }

    public static /* synthetic */ void h0(FilmReviewFragment filmReviewFragment, View view, boolean bl) {
        FilmReviewFragment.initView$lambda$8(filmReviewFragment, view, bl);
    }

    private final void hideOpertaionDialog() {
    }

    public static /* synthetic */ void i0(FilmReviewFragment filmReviewFragment) {
        FilmReviewFragment.showActivityTips$lambda$14(filmReviewFragment);
    }

    private final void initImageAdapter() {
        Object object;
        Object object2 = this.imageAdapter;
        if (object2 == null) {
            int n8;
            this.imageAdapter = object2 = new com.transsion.publish.adapter.g();
            object2 = (hp.h)this.getMViewBinding();
            if (object2 != null && (object2 = ((hp.h)object2).s) != null) {
                Context context = this.getContext();
                n8 = 3;
                object = new NpaGridLayoutManager(context, n8);
                ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
            }
            if ((object2 = (hp.h)this.getMViewBinding()) != null && (object2 = ((hp.h)object2).s) != null) {
                float f9 = 2.0f;
                n8 = com.blankj.utilcode.util.a0.a(f9);
                int n9 = com.blankj.utilcode.util.a0.a(f9);
                float f10 = 8.0f;
                int n10 = com.blankj.utilcode.util.a0.a(f10);
                object = new ig.b(n8, n9, 0, n10);
                ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object);
            }
        }
        if ((object2 = (hp.h)this.getMViewBinding()) != null && (object2 = ((hp.h)object2).s) != null) {
            object = this.imageAdapter;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
        }
    }

    private final void initManagerAdapter() {
        Object object = this.managerAdapter;
        if (object == null) {
            Object object2;
            object = new com.transsion.publish.adapter.r();
            this.managerAdapter = object;
            object = (hp.h)this.getMViewBinding();
            if (object != null && (object = ((hp.h)object).r) != null) {
                FragmentActivity fragmentActivity = this.getActivity();
                int n8 = 1;
                object2 = new LinearLayoutManager(fragmentActivity, n8, false);
                ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            }
            if ((object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).r) != null) {
                object2 = this.managerAdapter;
                ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
            }
        }
    }

    private final void initRegisterMediaSelector() {
        boolean bl = this.underOS33;
        if (bl) {
            return;
        }
        Object object = this.requireActivity();
        f.g g9 = new f.g();
        t t8 = new t(this);
        this.videoSelectLauncher = object = ((ComponentActivity)object).registerForActivityResult(g9, t8);
    }

    private static final void initRegisterMediaSelector$lambda$31(FilmReviewFragment object, Uri uri) {
        if (uri != null) {
            a a9 = new a();
            int n8 = 1;
            Serializable serializable = Integer.valueOf(n8);
            a9.o((Integer)serializable);
            serializable = Integer.valueOf(n8);
            a9.n((Integer)serializable);
            serializable = new VsMediaInfo();
            Object object2 = g.a;
            Object object3 = ((Fragment)object).requireContext();
            String string2 = "requireContext(...)";
            Intrinsics.g(object3, string2);
            object2 = ((g)object2).b((Context)object3, uri);
            if (object2 != null) {
                object3 = ((gp.a)object2).c();
                ((VsMediaInfo)serializable).setVideoPath((String)object3);
                object3 = ((gp.a)object2).e();
                ((VsMediaInfo)serializable).setVideoTitle((String)object3);
                long l8 = ((gp.a)object2).a();
                ((VsMediaInfo)serializable).setVideoDuration(l8);
                int n9 = ((gp.a)object2).f();
                ((VsMediaInfo)serializable).setWidth(n9);
                n9 = ((gp.a)object2).b();
                ((VsMediaInfo)serializable).setHeight(n9);
                long l9 = ((gp.a)object2).d();
                ((VsMediaInfo)serializable).setVideoSize(l9);
            }
            a9.u((VsMediaInfo)serializable);
            ((FilmReviewFragment)object).refreshVideo(a9);
            object = ((Context)((Fragment)object).requireActivity()).getContentResolver();
            ((ContentResolver)object).takePersistableUriPermission(uri, n8);
        }
    }

    private final void initVideoAdapter() {
        Object object;
        Object object2 = this.videoAdapter;
        if (object2 == null) {
            int n8;
            this.videoAdapter = object2 = new com.transsion.publish.adapter.v();
            object2 = (hp.h)this.getMViewBinding();
            if (object2 != null && (object2 = ((hp.h)object2).s) != null) {
                Context context = this.getContext();
                n8 = 3;
                object = new NpaGridLayoutManager(context, n8);
                ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
            }
            if ((object2 = (hp.h)this.getMViewBinding()) != null && (object2 = ((hp.h)object2).s) != null) {
                float f9 = 2.0f;
                n8 = com.blankj.utilcode.util.a0.a(f9);
                int n9 = com.blankj.utilcode.util.a0.a(f9);
                float f10 = 8.0f;
                int n10 = com.blankj.utilcode.util.a0.a(f10);
                object = new ig.b(n8, n9, 0, n10);
                ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object);
            }
        }
        if ((object2 = (hp.h)this.getMViewBinding()) != null && (object2 = ((hp.h)object2).s) != null) {
            object = this.videoAdapter;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
        }
    }

    private static final void initView$lambda$3(FilmReviewFragment filmReviewFragment, RatingBar ratingBar, float f9, boolean bl) {
        int n8;
        filmReviewFragment.postStar = n8 = (int)f9;
    }

    private static final void initView$lambda$4(FilmReviewFragment list2, View object) {
        object = SelectImageActivity.q;
        Context context = ((Fragment)((Object)list2)).requireContext();
        String string2 = "requireContext(...)";
        Intrinsics.g(context, string2);
        list2 = ((FilmReviewFragment)((Object)list2)).imageAdapter;
        list2 = list2 != null ? ((com.transsion.publish.adapter.g)((Object)list2)).m() : null;
        ((SelectImageActivity$a)object).a(context, 5, 1, list2);
    }

    private static final void initView$lambda$5(FilmReviewFragment object, ActivityResult object2) {
        Object object3 = "it";
        Intrinsics.h(object2, (String)object3);
        int n8 = ((ActivityResult)object2).getResultCode();
        int n9 = -1;
        if (n8 == n9) {
            a$a a$a = lg.a.a;
            int n10 = 4;
            String string2 = "loginStatus";
            String string3 = "\u767b\u5f55\u6210\u529f";
            boolean bl = false;
            a$a.f(a$a, string2, string3, false, n10, null);
            object2 = com.tn.lib.widget.toast.core.h.a;
            object = ((FilmReviewFragment)object).getLoginApi();
            object = object != null ? object.b() : null;
            ((com.tn.lib.widget.toast.core.h)object2).l((CharSequence)object);
        } else {
            object3 = lg.a.a;
            int n11 = 4;
            boolean bl = false;
            String string4 = "loginStatus";
            String string5 = "\u767b\u5f55\u5931\u8d25\u6216\u8005\u53d6\u6d88";
            Object var8_12 = null;
            a$a.f((a$a)object3, string4, string5, false, n11, null);
        }
    }

    private static final void initView$lambda$6(FilmReviewFragment filmReviewFragment, View view, boolean bl) {
        view.dispatchWindowFocusChanged(bl);
        filmReviewFragment.hasFocus = bl;
        if (bl) {
            filmReviewFragment.hideOpertaionDialog();
        }
    }

    private static final void initView$lambda$8(FilmReviewFragment filmReviewFragment, View object, boolean bl) {
        ((View)object).dispatchWindowFocusChanged(bl);
        if (bl) {
            boolean bl2;
            filmReviewFragment.hideOpertaionDialog();
            object = (hp.h)filmReviewFragment.getMViewBinding();
            if (object != null && (object = ((hp.h)object).c) != null) {
                object = ((EditText)object).getText();
            } else {
                bl2 = false;
                object = null;
            }
            bl2 = TextUtils.isEmpty((CharSequence)object);
            if (bl2 && (object = (hp.h)filmReviewFragment.getMViewBinding()) != null && (object = ((hp.h)object).c) != null) {
                v v8 = new v(filmReviewFragment);
                ((View)object).post(v8);
            }
        }
    }

    private static final void initView$lambda$8$lambda$7(FilmReviewFragment object) {
        String string2;
        Object object2 = (hp.h)((BaseFragment)object).getMViewBinding();
        if (object2 != null && (object2 = ((hp.h)object2).c) != null) {
            string2 = "";
            ((TextView)object2).setText(string2);
        }
        if ((object2 = (hp.h)((BaseFragment)object).getMViewBinding()) != null && (object2 = ((hp.h)object2).c) != null) {
            string2 = null;
            ((EditText)object2).setSelection(0);
        }
        if ((object = (hp.h)((BaseFragment)object).getMViewBinding()) != null && (object = ((hp.h)object).c) != null) {
            ((View)object).requestFocus();
        }
    }

    private static final void initView$lambda$9(int n8) {
    }

    private final void initViewModel() {
        this.observe();
    }

    private final boolean isMoreThanADay(long l8, long l9) {
        int n8 = 604800000;
        long l10 = (l8 -= l9) - (l9 = (long)n8);
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        l11 = l11 > 0 ? (long)1 : (long)0;
        return (boolean)l11;
    }

    public static /* synthetic */ ILoginApi j0() {
        return FilmReviewFragment.loginApi_delegate$lambda$1();
    }

    public static /* synthetic */ void k0(FilmReviewFragment filmReviewFragment) {
        FilmReviewFragment.mRunnable$lambda$36(filmReviewFragment);
    }

    public static /* synthetic */ void l0(FilmReviewFragment filmReviewFragment) {
        FilmReviewFragment.getImageIconView$lambda$11(filmReviewFragment);
    }

    private static final ILoginApi loginApi_delegate$lambda$1() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    public static /* synthetic */ void m0(FilmReviewFragment filmReviewFragment) {
        FilmReviewFragment.getVideoIconView$lambda$10(filmReviewFragment);
    }

    private static final IRoomApi mRoomApi_delegate$lambda$0() {
        Object[] objectArray = new Object[]{};
        return (IRoomApi)TheRouter.d(IRoomApi.class, objectArray);
    }

    private static final void mRunnable$lambda$36(FilmReviewFragment object) {
        if ((object = (hp.h)((BaseFragment)object).getMViewBinding()) != null && (object = ((hp.h)object).c) != null) {
            ((View)object).clearFocus();
            ((View)object).requestFocus();
            KeyboardUtils.i((View)object);
        }
    }

    public static /* synthetic */ void n0(FilmReviewFragment filmReviewFragment, View view) {
        FilmReviewFragment.initView$lambda$4(filmReviewFragment, view);
    }

    public static /* synthetic */ void o0(FilmReviewFragment filmReviewFragment, RatingBar ratingBar, float f9, boolean bl) {
        FilmReviewFragment.initView$lambda$3(filmReviewFragment, ratingBar, f9, bl);
    }

    private final void observe() {
        Function1 function1 = new n(this);
        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
        Class<FlowEventBus> clazz = FlowEventBus.class;
        FlowEventBus flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
        String string2 = a.class.getName();
        String string3 = "getName(...)";
        Intrinsics.g(string2, string3);
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
        function1 = new o(this);
        flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
        string2 = BigImageBean.class.getName();
        Intrinsics.g(string2, string3);
        a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
    }

    private static final Unit observe$lambda$23(FilmReviewFragment filmReviewFragment, a a9) {
        Intrinsics.h(a9, "it");
        filmReviewFragment.disposeOperate(a9);
        return Unit.a;
    }

    private static final Unit observe$lambda$24(FilmReviewFragment filmReviewFragment, BigImageBean object) {
        int n8;
        int n9;
        Intrinsics.h(object, "it");
        Integer n10 = ((BigImageBean)object).getFrom();
        if (n10 == null || (n9 = n10.intValue()) != (n8 = 2)) {
            return Unit.a;
        }
        n10 = ((BigImageBean)object).getOperator();
        if (n10 != null && (n9 = n10.intValue()) == (n8 = 1)) {
            object = ((BigImageBean)object).getSelect();
            filmReviewFragment.selectPhotosDispose((List)object);
        }
        return Unit.a;
    }

    private final void openRoomList() {
        Navigator navigator = TheRouter.c("/room/list");
        int n8 = 1;
        navigator = navigator.z("is_select_room", n8 != 0).F("index", n8);
        Context context = this.requireContext();
        Navigator.x(navigator, context, null, 2, null);
    }

    public static /* synthetic */ Unit p0(FilmReviewFragment filmReviewFragment, LocationPlace locationPlace) {
        return FilmReviewFragment.requestCurrentLocation$lambda$15(filmReviewFragment, locationPlace);
    }

    private final void postService(RequestPostEntity requestPostEntity, int n8) {
        PublishService$a publishService$a = PublishService.e;
        Context context = this.requireContext();
        Intrinsics.g(context, "requireContext(...)");
        int n9 = this.sourceType;
        publishService$a.a(context, requestPostEntity, n9);
    }

    private static final b publishModel_delegate$lambda$2() {
        b b9 = new b();
        return b9;
    }

    public static /* synthetic */ void q0(FilmReviewFragment filmReviewFragment) {
        FilmReviewFragment.selectPhotosDispose$lambda$26(filmReviewFragment);
    }

    public static /* synthetic */ IRoomApi r0() {
        return FilmReviewFragment.mRoomApi_delegate$lambda$0();
    }

    private final void refreshAudio(a object) {
        int n8;
        int n9;
        int n10;
        Object object2 = ((a)object).d();
        int n11 = 2;
        if (object2 != null && (n10 = ((Integer)object2).intValue()) == (n9 = 1)) {
            int n12;
            object2 = ((a)object).a();
            if (object2 == null) {
                return;
            }
            object2 = (hp.h)this.getMViewBinding();
            if (object2 != null && (object2 = ((hp.h)object2).m) != null) {
                ((OperationBarView)object2).selectItem(n11);
            }
            this.initManagerAdapter();
            object2 = ((a)object).a();
            if (object2 != null) {
                ((in.a)object2).setType(n11);
            }
            if ((object2 = this.managerAdapter) != null) {
                object = ((a)object).a();
                ((com.transsion.publish.adapter.r)object2).J((in.a)object);
            }
            if ((object = (hp.h)this.getMViewBinding()) == null || (object = ((hp.h)object).o) == null || (n12 = ((View)object).getVisibility()) != 0) {
                int n13;
                object = (hp.h)this.getMViewBinding();
                if (object != null && (object = ((hp.h)object).o) != null) {
                    n13 = 0;
                    object2 = null;
                    ((View)object).setVisibility(0);
                }
                if ((object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).q) != null) {
                    n13 = 8;
                    ((View)object).setVisibility(n13);
                }
            }
        } else if (object2 != null && (n8 = ((Integer)object2).intValue()) == n11) {
            object = this.coverPath;
            if (object != null) {
                this.coverClearDialog();
            } else {
                this.deleteAudio();
            }
        }
    }

    private final void refreshCover(a object) {
        int n8;
        Object object2;
        Object object3 = ((a)object).b();
        if (object3 == null) {
            return;
        }
        object3 = this.coverPath;
        if (object3 == null) {
            object3 = new CoverEntity();
            this.coverPath = object3;
        }
        object3 = this.coverPath;
        ImageView imageView = null;
        if (object3 != null) {
            object2 = ((a)object).b();
            if (object2 != null) {
                object2 = ((PhotoEntity)object2).getLocalPath();
            } else {
                n8 = 0;
                object2 = null;
            }
            ((CoverEntity)object3).setUrl((String)object2);
        }
        if ((object3 = this.coverPath) != null) {
            object2 = ((a)object).b();
            if (object2 != null) {
                long l8 = ((PhotoEntity)object2).getImageSize();
                object2 = l8;
            } else {
                n8 = 0;
                object2 = null;
            }
            ((CoverEntity)object3).setSize((Long)object2);
        }
        if ((object3 = this.coverPath) != null) {
            object2 = ((a)object).b();
            if (object2 != null) {
                n8 = ((PhotoEntity)object2).getWidth();
                object2 = n8;
            } else {
                n8 = 0;
                object2 = null;
            }
            ((CoverEntity)object3).setWidth((Integer)object2);
        }
        if ((object3 = this.coverPath) != null) {
            object2 = ((a)object).b();
            if (object2 != null) {
                n8 = ((PhotoEntity)object2).getHeight();
                object2 = n8;
            } else {
                n8 = 0;
                object2 = null;
            }
            ((CoverEntity)object3).setHeight((Integer)object2);
        }
        if ((object3 = (hp.h)this.getMViewBinding()) != null && (object3 = ((hp.h)object3).g) != null) {
            n8 = 0;
            object2 = null;
            ((ImageView)object3).setVisibility(0);
        }
        object3 = f.a;
        object2 = this.requireContext();
        String string2 = "requireContext(...)";
        Intrinsics.g(object2, string2);
        object3 = ((f$a)object3).m((Context)object2);
        object = ((a)object).b();
        object = object != null ? ((PhotoEntity)object).getLocalPath() : null;
        object = ((f$b)object3).g((String)object);
        int n9 = R$color.color_ff999999;
        object = ((f$b)object).i(n9);
        object3 = (hp.h)this.getMViewBinding();
        if (object3 != null) {
            imageView = ((hp.h)object3).g;
        }
        Intrinsics.e(imageView);
        ((f$b)object).d(imageView);
    }

    private final void refreshGroup(a object) {
        int n8;
        int n9;
        int n10;
        int n11;
        Object object2 = ((a)object).c();
        this.groupBean = object2;
        object2 = ((a)object).d();
        String string2 = null;
        if (object2 != null && (n11 = ((Integer)object2).intValue()) == (n10 = 1)) {
            if ((object = ((a)object).c()) != null) {
                this.setGroup((GroupBean)object);
            }
        } else if (object2 != null && (n9 = ((Integer)object2).intValue()) == (n8 = 2)) {
            object = this.operationMenu;
            if (object != null) {
                if (object != null) {
                    object = ((a)object).c();
                } else {
                    n9 = 0;
                    object = null;
                }
                if (object != null) {
                    object = this.managerAdapter;
                    if (object != null) {
                        object2 = this.operationMenu;
                        if (object2 != null) {
                            object2 = ((a)object2).c();
                        } else {
                            n8 = 0;
                            object2 = null;
                        }
                        Intrinsics.e(object2);
                        ((com.transsion.publish.adapter.r)object).I((in.a)object2);
                    }
                    this.operationMenu = null;
                }
            }
            this.groupBean = null;
        }
        object = new HashMap();
        object2 = this.groupBean;
        if (object2 != null) {
            string2 = ((GroupBean)object2).getGroupId();
        }
        object2 = String.valueOf(string2);
        object.put("group_id", object2);
        object2 = hj.i.a;
        string2 = this.getPageName();
        ((hj.i)object2).p(string2, (Map)object);
    }

    /*
     * Unable to fully structure code
     */
    private final void refreshImage(a var1_1) {
        block16: {
            block15: {
                var2_2 = var1_1.d();
                var3_3 = 9;
                var4_4 = 0;
                var5_5 = 1;
                if (var2_2 == null || (var6_6 = var2_2.intValue()) != var5_5) break block15;
                var2_2 = this.imageAdapter;
                if (var2_2 != null && (var2_2 = var2_2.l()) != null) {
                    var4_4 = var2_2.size();
                }
                if (var4_4 < var3_3) {
                    var2_2 = this.imageAdapter;
                    if (var2_2 != null) {
                        var7_7 = var1_1.h();
                        if (var7_7 == null) {
                            var7_7 = new ArrayList<E>();
                        }
                        var2_2 = var2_2.l();
                        var7_7.addAll(var2_2);
                        var1_1.r(var7_7);
                    }
                    var1_1 = var1_1.h();
                    this.selectPhotosDispose((List)var1_1);
                }
                break block16;
            }
            if ((var1_1 = var1_1.d()) == null || (var8_8 = var1_1.intValue()) != (var6_6 = 2)) break block16;
            var1_1 = this.imageAdapter;
            if (var1_1 != null && (var1_1 = var1_1.l()) != null && (var8_8 = var1_1.size()) == 0) {
                var8_8 = var5_5;
            } else {
                var8_8 = 0;
                var1_1 = null;
            }
            if (var8_8 != 0) ** GOTO lbl-1000
            var1_1 = this.imageAdapter;
            if (var1_1 != null && (var1_1 = var1_1.l()) != null && (var8_8 = var1_1.size()) == var5_5) {
                var8_8 = var5_5;
            } else {
                var8_8 = 0;
                var1_1 = null;
            }
            if (var8_8 == 0) ** GOTO lbl-1000
            var1_1 = this.imageAdapter;
            if (var1_1 == null || (var1_1 = var1_1.l()) == null || (var1_1 = (PhotoEntity)var1_1.get(0)) == null || (var8_8 = (int)var1_1.isAdd()) != var5_5) {
                var5_5 = 0;
            }
            if (var5_5 == 0) lbl-1000:
            // 2 sources

            {
                if ((var1_1 = this.imageAdapter) != null && (var1_1 = var1_1.l()) != null) {
                    var8_8 = var1_1.size();
                } else {
                    var8_8 = 0;
                    var1_1 = null;
                }
                if (var8_8 < var3_3 && (var1_1 = (hp.h)this.getMViewBinding()) != null && (var1_1 = var1_1.m) != null) {
                    var1_1.selectItem(0);
                }
            } else if ((var1_1 = (hp.h)this.getMViewBinding()) != null && (var1_1 = var1_1.m) != null) {
                var1_1.resetItem();
            }
        }
        var1_1 = this.getActivity();
        Intrinsics.f(var1_1, "null cannot be cast to non-null type com.transsion.publish.ui.FilmReviewActivity");
        var1_1 = (FilmReviewActivity)var1_1;
        var6_6 = (int)this.isPostEnable();
        var1_1.m0((boolean)var6_6);
    }

    private final void refreshLink(a object) {
        int n8;
        int n9;
        int n10;
        Object object2 = ((a)object).d();
        int n11 = 1;
        if (object2 != null && (n10 = ((Integer)object2).intValue()) == n11) {
            int n12;
            Serializable serializable;
            object2 = ((a)object).f();
            if (object2 == null) {
                return;
            }
            object2 = (hp.h)this.getMViewBinding();
            if (object2 != null && (object2 = ((hp.h)object2).m) != null) {
                n10 = 4;
                ((OperationBarView)object2).selectItem(n10);
            }
            this.initManagerAdapter();
            object2 = this.managerAdapter;
            if (object2 != null) {
                serializable = ((a)object).f();
                ((com.transsion.publish.adapter.r)object2).J((in.a)((Object)serializable));
            }
            object2 = ((a)object).f();
            String string2 = null;
            String string3 = object2 != null ? ((LinkEntity)object2).getUrl() : null;
            String string4 = object2 != null ? ((LinkEntity)object2).getTitle() : null;
            if (object2 != null) {
                string2 = ((LinkEntity)object2).getCover();
            }
            serializable = new MediaLinkEntity(string3, string4, string2);
            this.linkEntity = serializable;
            if ((object = ((a)object).f()) != null && (n12 = ((LinkEntity)object).getLoading()) == n11) {
                object = com.tn.lib.widget.toast.core.h.a;
                int n13 = R$string.postint_state_added;
                ((com.tn.lib.widget.toast.core.h)object).k(n13);
            }
        } else if (object2 != null && (n9 = ((Integer)object2).intValue()) == (n8 = 2) && (object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).m) != null) {
            ((OperationBarView)object).resetItem(n11 != 0);
        }
    }

    private final void refreshLocation(a object) {
        int n8;
        int n9;
        int n10;
        int n11;
        Object object2 = ((a)object).g();
        this.locationBean = object2;
        object2 = ((a)object).d();
        if (object2 != null && (n11 = ((Integer)object2).intValue()) == (n10 = 1)) {
            object2 = ((a)object).g();
            if (object2 == null) {
                return;
            }
            object2 = (hp.h)this.getMViewBinding();
            n11 = 8;
            if (object2 != null && (object2 = ((hp.h)object2).m) != null) {
                ((OperationBarView)object2).selectItem(n11);
            }
            this.initManagerAdapter();
            object2 = ((a)object).g();
            if (object2 != null) {
                ((in.a)object2).setType(n11);
            }
            if ((object2 = this.managerAdapter) != null) {
                object = ((a)object).g();
                ((com.transsion.publish.adapter.r)object2).J((in.a)object);
            }
        } else if (object2 != null && (n9 = ((Integer)object2).intValue()) == (n8 = 2)) {
            this.deleteLocation();
        }
    }

    private final void refreshVideo(a object) {
        int n8;
        int n9;
        int n10;
        int n11;
        Object object2 = ((a)object).d();
        if (object2 != null && (n11 = ((Integer)object2).intValue()) == (n10 = 1)) {
            int n12;
            long l8;
            object2 = ((a)object).j();
            if (object2 == null) {
                return;
            }
            object2 = ((a)object).j();
            long l9 = object2 != null ? ((VsMediaInfo)object2).getVideoDuration() : 0L;
            long l10 = l9 - (l8 = 600000L);
            n9 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
            if (n9 > 0) {
                object = com.tn.lib.widget.toast.core.h.a;
                n9 = R$string.publish_video_limit;
                object2 = this.getString(n9);
                ((com.tn.lib.widget.toast.core.h)object).l((CharSequence)object2);
                return;
            }
            this.initVideoAdapter();
            object2 = new ArrayList();
            object = ((a)object).j();
            Intrinsics.e(object);
            object2.add(object);
            object = this.videoAdapter;
            if (object != null) {
                ((com.transsion.publish.adapter.v)object).setData((List)object2);
            }
            if ((object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).m) != null) {
                ((OperationBarView)object).selectItem(n10);
            }
            if ((object = this.videoAdapter) != null && (object = ((com.transsion.publish.adapter.v)object).l()) != null) {
                n12 = object.size();
            } else {
                n12 = 0;
                object = null;
            }
            if (n12 >= n10 && (object = this.videoIcon) != null) {
                object2 = new p(this);
                long l11 = 200L;
                ((View)object).postDelayed((Runnable)object2, l11);
            }
        } else if (object2 != null && (n8 = ((Integer)object2).intValue()) == (n9 = 2)) {
            n8 = 0;
            this.coverPath = null;
            object = this.videoAdapter;
            if (object != null) {
                ((com.transsion.publish.adapter.v)object).t();
            }
            if ((object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).m) != null) {
                ((OperationBarView)object).resetItem();
            }
        }
        object = this.getActivity();
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.publish.ui.FilmReviewActivity");
        object = (FilmReviewActivity)object;
        n9 = this.isPostEnable() ? 1 : 0;
        ((FilmReviewActivity)object).m0(n9 != 0);
    }

    private static final void refreshVideo$lambda$27(FilmReviewFragment object) {
        object = ((FilmReviewFragment)object).videoIcon;
        if (object != null) {
            int n8 = R$drawable.icon_post_video_unable;
            ((ImageView)object).setImageResource(n8);
        }
    }

    private final void refreshWork(a object) {
        int n8;
        int n9;
        int n10;
        Serializable serializable = ((a)object).i();
        this.mSubject = serializable;
        serializable = ((a)object).d();
        int n11 = 1;
        if (serializable != null && (n10 = ((Integer)serializable).intValue()) == n11) {
            serializable = ((a)object).i();
            if (serializable != null) {
                this.setSubject((Subject)serializable);
            }
            serializable = new HashMap();
            if ((object = ((a)object).i()) == null || (object = ((Subject)object).getSubjectId()) == null) {
                object = "";
            }
            serializable.put("subject_id", object);
            object = hj.i.a;
            String string2 = this.getPageName();
            ((hj.i)object).p(string2, (Map)((Object)serializable));
        } else if (serializable != null && (n9 = ((Integer)serializable).intValue()) == (n8 = 2) && (object = this.imageAdapter) != null && (n9 = (int)(((com.transsion.publish.adapter.g)object).n() ? 1 : 0)) == n11 && (object = this.videoAdapter) != null && (n9 = (int)(((com.transsion.publish.adapter.v)object).n() ? 1 : 0)) == n11 && (object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).m) != null) {
            ((OperationBarView)object).resetItem();
        }
    }

    private final void requestCurrentLocation() {
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity == null) {
            return;
        }
        Object object = c.a;
        Object object2 = "android.permission.ACCESS_FINE_LOCATION";
        boolean bl = ((c)object).f(fragmentActivity, (String)object2);
        if (bl && (object = this.getMRoomApi()) != null) {
            object2 = new z(this);
            object.b(fragmentActivity, (Function1)object2);
        }
    }

    private static final Unit requestCurrentLocation$lambda$15(FilmReviewFragment filmReviewFragment, LocationPlace locationPlace) {
        int n8;
        String string2;
        if (locationPlace != null) {
            string2 = locationPlace.getName();
        } else {
            n8 = 0;
            string2 = null;
        }
        if (string2 != null && (n8 = string2.length()) != 0) {
            filmReviewFragment.setLocation(locationPlace);
            return Unit.a;
        }
        return Unit.a;
    }

    public static /* synthetic */ void s0(FilmReviewFragment filmReviewFragment, ActivityResult activityResult) {
        FilmReviewFragment.initView$lambda$5(filmReviewFragment, activityResult);
    }

    private final void selectPhotosDispose(List object) {
        boolean bl;
        Object object2 = object;
        object2 = (Collection)object;
        if (object2 != null && !(bl = object2.isEmpty())) {
            int n8;
            this.initImageAdapter();
            object2 = this.imageAdapter;
            if (object2 != null) {
                if (object == null) {
                    object = new ArrayList();
                }
                ((com.transsion.publish.adapter.g)object2).setData((List)object);
            }
            object = this.imageAdapter;
            bl = false;
            object2 = null;
            if (object != null) {
                n8 = ((com.transsion.publish.adapter.g)object).getItemCount();
            } else {
                n8 = 0;
                object = null;
            }
            int n9 = 9;
            if (n8 < n9 && (object = this.imageAdapter) != null) {
                List list2 = this.getAddImageEntity();
                ((com.transsion.publish.adapter.g)object).addData(list2);
            }
            if ((object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).m) != null) {
                ((OperationBarView)object).selectItem(0);
            }
            if ((object = this.imageAdapter) != null && (object = ((com.transsion.publish.adapter.g)object).l()) != null) {
                n8 = object.size();
                object = n8;
            } else {
                n8 = 0;
                object = null;
            }
            Intrinsics.e(object);
            n8 = (Integer)object;
            if (n8 >= n9 && (object = this.imageIcon) != null) {
                object2 = new u(this);
                long l8 = 200L;
                ((View)object).postDelayed((Runnable)object2, l8);
            }
            return;
        }
        object = this.imageAdapter;
        if (object == null) {
            this.initImageAdapter();
        } else {
            if (object != null) {
                ((com.transsion.publish.adapter.g)object).u();
            }
            if ((object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).m) != null) {
                ((OperationBarView)object).resetItem();
            }
        }
    }

    private static final void selectPhotosDispose$lambda$26(FilmReviewFragment object) {
        object = ((FilmReviewFragment)object).imageIcon;
        if (object != null) {
            int n8 = R$drawable.icon_post_select_image_unable;
            ((ImageView)object).setImageResource(n8);
        }
    }

    private final void setGroup(GroupBean groupBean) {
        if (groupBean == null) {
            return;
        }
        this.initManagerAdapter();
        int n8 = 6;
        groupBean.setType(n8);
        com.transsion.publish.adapter.r r8 = this.managerAdapter;
        if (r8 != null) {
            r8.J(groupBean);
        }
    }

    private final void setLocation(LocationPlace locationPlace) {
        com.transsion.publish.adapter.r r8;
        this.locationBean = locationPlace;
        this.curLocationBean = locationPlace;
        this.initManagerAdapter();
        if (locationPlace != null) {
            int n8 = 8;
            locationPlace.setType(n8);
        }
        if ((r8 = this.managerAdapter) != null) {
            r8.J(locationPlace);
        }
    }

    private final void setStarTips(int n8) {
        Object object = (hp.h)this.getMViewBinding();
        if (object != null && (object = ((hp.h)object).v) != null) {
            ((TextView)object).setText(n8);
        }
    }

    private final void setSubject(Subject subject) {
        com.transsion.publish.adapter.r r8;
        if (subject == null) {
            return;
        }
        this.initManagerAdapter();
        subject.setType(3);
        boolean bl = this.sourceType;
        boolean bl2 = true;
        if (bl == bl2) {
            subject.setCorrelation(bl2);
        }
        if ((r8 = this.managerAdapter) != null) {
            r8.J(subject);
        }
    }

    private final void showActivityTips() {
        Object object = (hp.h)this.getMViewBinding();
        if (object != null && (object = ((hp.h)object).b) != null) {
            r r8 = new r(this);
            long l8 = 800L;
            ((View)object).postDelayed(r8, l8);
        }
    }

    private static final void showActivityTips$lambda$14(FilmReviewFragment filmReviewFragment) {
        long l8;
        String string2;
        Object object;
        long l9;
        long l10 = System.currentTimeMillis();
        boolean bl = filmReviewFragment.isMoreThanADay(l10, l9 = ((MMKV)(object = com.transsion.baselib.report.launch.b.a.b())).getLong(string2 = "publish_show_guide_time", l8 = 0L));
        if (!bl) {
            return;
        }
        Object object2 = filmReviewFragment.groupBean;
        if (object2 == null && (object2 = filmReviewFragment.mSubject) == null && (object2 = filmReviewFragment.locationBean) != null || (object2 = filmReviewFragment.mSubject) == null && (object2 = filmReviewFragment.locationBean) != null) {
            return;
        }
        object2 = new FilmReviewFragment$d(filmReviewFragment);
        Object object3 = (hp.h)filmReviewFragment.getMViewBinding();
        if (object3 != null && (object3 = ((hp.h)object3).m) != null && (object3 = ((OperationBarView)object3).getRv()) != null) {
            object = new m(filmReviewFragment, (FilmReviewFragment$d)object2);
            ((View)object3).post((Runnable)object);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static final void showActivityTips$lambda$14$lambda$13(FilmReviewFragment var0, FilmReviewFragment$d var1_1) {
        var2_2 = var0.isAdded();
        if (var2_2 != 0 && (var2_2 = var0.isDetached()) == 0 && (var2_2 = var0.isRemoving()) == 0) {
            var2_2 = R$string.publish_tip_text;
            var3_3 = var0.getString(var2_2);
            var4_4 = "getString(...)";
            Intrinsics.g(var3_3, var4_4);
            var5_5 = var0.groupBean;
            var6_6 = 2;
            var7_7 = 3;
            if (var5_5 == null && (var8_8 = var0.mSubject) == null) {
                var2_2 = R$string.publish_tip_text;
                var3_3 = var0.getString(var2_2);
                Intrinsics.g(var3_3, var4_4);
                var9_9 = 30.0f;
            } else {
                var8_8 = var0.mSubject;
                var10_10 = 6.0f;
                if (var8_8 == null) {
                    var2_2 = R$string.publish_tip_text_no_subject;
                    var3_3 = var0.getString(var2_2);
                    Intrinsics.g(var3_3, var4_4);
lbl22:
                    // 2 sources

                    while (true) {
                        var9_9 = var10_10;
                        break;
                    }
                } else {
                    if (var5_5 == null) {
                        var2_2 = R$string.publish_tip_text_no_group;
                        var3_3 = var0.getString(var2_2);
                        Intrinsics.g(var3_3, var4_4);
                        var7_7 = var6_6;
                        ** continue;
                    }
                    var9_9 = 0.0f;
                    var4_4 = null;
                    var7_7 = 0;
                }
            }
            var5_5 = (hp.h)var0.getMViewBinding();
            var5_5 = var5_5 != null && (var5_5 = var5_5.m) != null && (var5_5 = var5_5.getRv()) != null ? var5_5.getChildAt(var7_7) : null;
            var11_11 /* !! */  = new int[var6_6];
            if (var5_5 != null) {
                var5_5.getLocationOnScreen(var11_11 /* !! */ );
            }
            if ((var0 = (hp.h)var0.getMViewBinding()) != null && (var0 = var0.b) != null) {
                var1_1.start();
                var0.setVisibility(0);
                var1_1 = com.transsion.baselib.report.launch.b.a.b();
                var12_12 = System.currentTimeMillis();
                var1_1.putLong("publish_show_guide_time", var12_12);
                var0.setText((CharSequence)var3_3);
                var14_13 = var11_11 /* !! */ [0];
                var3_3 = oh.h.a;
                var5_5 = var0.getContext();
                var11_11 /* !! */  = (int[])"getContext(...)";
                Intrinsics.g(var5_5, (String)var11_11 /* !! */ );
                var2_2 = var3_3.a((Context)var5_5, var9_9);
                var15_14 = var14_13 += var2_2;
                var0.setArrowPosition(var15_14);
            }
        }
    }

    private final void showLinkEditInputDialog(Context object) {
        this.clickTrace("url");
        b$a b$a = new b$a((Context)object);
        object = (hp.h)this.getMViewBinding();
        object = object != null ? ((hp.h)object).p : null;
        object = b$a.a(this, (View)object);
        ((Dialog)object).show();
        boolean bl = true;
        ((Dialog)object).setCancelable(bl);
        ((Dialog)object).setCanceledOnTouchOutside(bl);
    }

    private static final void startLink$lambda$32(FilmReviewFragment filmReviewFragment) {
        filmReviewFragment.completeLoad();
    }

    private static final Unit startLocation$lambda$33(Context context, FilmReviewFragment serializable, boolean bl) {
        if (bl) {
            Object object = SelectLocationActivity.class;
            Intent intent = new Intent(context, (Class<?>)object);
            serializable = serializable.curLocationBean;
            if (serializable != null) {
                object = "location_data";
                intent.putExtra((String)object, serializable);
            }
            int n8 = 0x10000000;
            intent.setFlags(n8);
            context.startActivity(intent);
        }
        return Unit.a;
    }

    public static /* synthetic */ void t0(int n8) {
        FilmReviewFragment.initView$lambda$9(n8);
    }

    public static /* synthetic */ void u0(FilmReviewFragment filmReviewFragment, View view, boolean bl) {
        FilmReviewFragment.initView$lambda$6(filmReviewFragment, view, bl);
    }

    private final void userGrade() {
        int n8;
        float f9;
        int n9;
        int n10;
        this.publishType = n10 = 2;
        Object object = (hp.h)this.getMViewBinding();
        Float f10 = null;
        if (object != null && (object = ((hp.h)object).c) != null && (object = ((EditText)object).getText()) != null) {
            object = StringsKt.n1((CharSequence)object);
        } else {
            n9 = 0;
            object = null;
            f9 = 0.0f;
        }
        n9 = TextUtils.isEmpty((CharSequence)object);
        if (n9 != 0 && (object = this.managerAdapter) != null && (n9 = ((com.transsion.publish.adapter.r)object).B()) == (n8 = 1) && ((object = this.imageAdapter) == null || object != null && (n9 = ((com.transsion.publish.adapter.g)object).n()) == n8) && ((object = this.videoAdapter) == null || object != null && (n9 = ((com.transsion.publish.adapter.v)object).n()) == n8)) {
            object = (hp.h)this.getMViewBinding();
            if (object != null && (object = ((hp.h)object).n) != null) {
                f9 = ((RatingBar)object).getRating();
                f10 = Float.valueOf(f9);
            }
            Intrinsics.e(f10);
            f9 = f10.floatValue();
            f10 = null;
            float f11 = f9 - 0.0f;
            n9 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
            if (n9 > 0 && (object = this.coverPath) == null) {
                object = this.buildRequest();
                this.postService((RequestPostEntity)object, n10);
                FragmentActivity fragmentActivity = this.getActivity();
                if (fragmentActivity != null) {
                    fragmentActivity.finish();
                }
                return;
            }
        }
        if ((n9 = this.checkLogin()) == 0) {
            return;
        }
        object = this.buildRequest();
        this.postService((RequestPostEntity)object, n10);
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity != null) {
            fragmentActivity.finish();
        }
    }

    private final void userPost() {
        int n8;
        this.publishType = n8 = 1;
        boolean bl = this.checkLogin();
        if (!bl) {
            return;
        }
        RequestPostEntity requestPostEntity = this.buildRequest();
        this.postService(requestPostEntity, n8);
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity != null) {
            fragmentActivity.finish();
        }
    }

    public static /* synthetic */ Unit v0(FilmReviewFragment filmReviewFragment, BigImageBean bigImageBean) {
        return FilmReviewFragment.observe$lambda$24(filmReviewFragment, bigImageBean);
    }

    public static /* synthetic */ b w0() {
        return FilmReviewFragment.publishModel_delegate$lambda$2();
    }

    public final void checkPost() {
        int n8;
        Object object = nh.m.a;
        boolean n82 = ((nh.m)object).e();
        if (!n82) {
            object = com.tn.lib.widget.toast.core.h.a;
            int n10 = com.transsion.baseui.R$string.base_network_fail;
            ((com.tn.lib.widget.toast.core.h)object).k(n10);
            return;
        }
        this.clickPostTrace();
        KeyboardUtils.d(this.requireActivity());
        object = this.managerAdapter;
        int n9 = 1;
        if (object != null && (object = ((com.transsion.publish.adapter.r)object).w()) != null) {
            ty.b b9 = ty.b.a.a();
            b9.i(n9, (String)object);
        }
        if ((n8 = this.sourceType) != n9) {
            n9 = 2;
            if (n8 == n9) {
                this.userPost();
            }
        } else {
            this.userGrade();
        }
    }

    public final void closeAffirm() {
        boolean bl;
        boolean bl2;
        boolean bl3;
        boolean bl4;
        Object object = (hp.h)this.getMViewBinding();
        if (object != null && (object = ((hp.h)object).c) != null && (object = ((EditText)object).getText()) != null) {
            object = StringsKt.n1((CharSequence)object);
        } else {
            bl4 = false;
            object = null;
        }
        bl4 = TextUtils.isEmpty((CharSequence)object);
        com.transsion.publish.adapter.r r8 = this.managerAdapter;
        boolean bl5 = true;
        if (r8 != null && !(bl3 = r8.A())) {
            bl3 = bl5;
        } else {
            bl3 = false;
            r8 = null;
        }
        com.transsion.publish.adapter.g g9 = this.imageAdapter;
        if (g9 != null && !(bl2 = g9.n())) {
            bl2 = bl5;
        } else {
            bl2 = false;
            g9 = null;
        }
        com.transsion.publish.adapter.v v8 = this.videoAdapter;
        if (v8 == null || (bl = v8.n())) {
            bl5 = false;
        }
        if (bl4 && !bl3 && !bl2 && !bl5) {
            KeyboardUtils.d(this.requireActivity());
            object = this.getActivity();
            if (object != null) {
                ((Activity)object).finish();
            }
            return;
        }
        this.backSaveDialog();
    }

    public void completeLoad() {
        int n8;
        Object object = (hp.h)this.getMViewBinding();
        if ((object == null || (object = ((hp.h)object).m) == null || (n8 = ((View)object).getVisibility()) != 0) && (object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).m) != null) {
            jg.c.k((View)object);
        }
    }

    public hp.h getViewBinding(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = hp.h.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initView(View object, Bundle object2) {
        Object object3;
        Object object4;
        int n8;
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        int n9 = this.sourceType;
        int n10 = 1;
        Object object5 = null;
        if (n9 != n10) {
            n8 = 2;
            if (n9 == n8) {
                object = (hp.h)this.getMViewBinding();
                n8 = 8;
                if (object != null && (object = ((hp.h)object).u) != null) {
                    ((View)object).setVisibility(n8);
                }
                if ((object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).n) != null) {
                    ((View)object).setVisibility(n8);
                }
                if ((object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).q) != null) {
                    ((View)object).setVisibility(n8);
                }
                if ((object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).o) != null) {
                    object4 = new b0(this);
                    ((View)object).setOnClickListener((View.OnClickListener)object4);
                }
            }
        } else {
            object = (hp.h)this.getMViewBinding();
            if (object != null && (object = ((hp.h)object).n) != null) {
                object4 = new a0(this);
                ((RatingBar)object).setOnRatingBarChangeListener((RatingBar.OnRatingBarChangeListener)object4);
            }
            if ((object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).u) != null) {
                ((View)object).setVisibility(0);
            }
            if ((object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).n) != null) {
                ((View)object).setVisibility(0);
            }
            if ((object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).q) != null) {
                ((View)object).setVisibility(0);
            }
        }
        object = (hp.h)this.getMViewBinding();
        if (object != null && (object = ((hp.h)object).m) != null) {
            ((OperationBarView)object).setClickListener(this);
        }
        if ((object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).m) != null) {
            n8 = this.sourceType;
            object3 = this.groupBean;
            Subject subject = this.mSubject;
            ((OperationBarView)object).init(n8, (GroupBean)object3, subject);
        }
        object = new f.j();
        object4 = new c0(this);
        this.loginLaunch = object = this.registerForActivityResult((f.a)object, (androidx.activity.result.a)object4);
        object = new Ref$ObjectRef();
        object4 = (hp.h)this.getMViewBinding();
        object3 = null;
        if (object4 != null && (object4 = ((hp.h)object4).d) != null) {
            object4 = ((TextView)object4).getTypeface();
        } else {
            n8 = 0;
            object4 = null;
        }
        ((Ref$ObjectRef)object).element = object2 = Typeface.create((Typeface)object4, n10);
        object2 = new Ref$ObjectRef();
        object4 = (hp.h)this.getMViewBinding();
        if (object4 != null && (object4 = ((hp.h)object4).d) != null) {
            object3 = ((TextView)object4).getTypeface();
        }
        ((Ref$ObjectRef)object2).element = object5 = Typeface.create((Typeface)object3, 0);
        object5 = (hp.h)this.getMViewBinding();
        if (object5 != null && (object5 = ((hp.h)object5).d) != null) {
            object4 = new FilmReviewFragment$b(this, (Ref$ObjectRef)object, (Ref$ObjectRef)object2);
            ((TextView)object5).addTextChangedListener((TextWatcher)object4);
        }
        if ((object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).d) != null) {
            object2 = new d0(this);
            ((View)object).setOnFocusChangeListener((View.OnFocusChangeListener)object2);
        }
        if ((object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).c) != null) {
            object2 = new FilmReviewFragment$c(this);
            ((TextView)object).addTextChangedListener((TextWatcher)object2);
        }
        if ((object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).c) != null) {
            object2 = new i(this);
            ((View)object).setOnFocusChangeListener((View.OnFocusChangeListener)object2);
        }
        if ((object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).c) != null) {
            object2 = this.mRunnable;
            long l8 = 500L;
            ((View)object).postDelayed((Runnable)object2, l8);
        }
        if ((object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).t) != null) {
            object2 = new j();
            ((ObservableScrollView)object).setScrollListener((ObservableScrollView$a)object2);
        }
        this.requestCurrentLocation();
        this.showActivityTips();
        this.getVideoIconView();
        this.getImageIconView();
    }

    public final boolean isPostEnable() {
        int n8;
        Object object = this.imageAdapter;
        if (object != null && (n8 = ((com.transsion.publish.adapter.g)object).n()) == 0 || (object = this.videoAdapter) != null && (n8 = ((com.transsion.publish.adapter.v)object).n()) == 0 || (object = (hp.h)this.getMViewBinding()) != null && (object = ((hp.h)object).c) != null && (object = ((EditText)object).getText()) != null && (n8 = object.length()) != 0) {
            n8 = 1;
        } else {
            n8 = 0;
            object = null;
        }
        return n8 != 0;
    }

    public void lazyLoadData() {
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b(PAGE_NAME, false, 2, null);
        return b9;
    }

    public void onDestroy() {
        super.onDestroy();
        Object object = this.managerAdapter;
        if (object != null) {
            ((com.transsion.publish.adapter.r)object).u();
        }
        object = MMKV.I("kv_link_record");
        Intrinsics.g(object, "mmkvWithID(...)");
        ((MMKV)object).putString("link", "");
        a$a a$a = lg.a.a;
        String string2 = this.TAG;
        a$a.f(a$a, string2, "FilmReviewFragment onDestroy", false, 4, null);
    }

    public void onLeftButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
    }

    public void onPause() {
        super.onPause();
        System.currentTimeMillis();
    }

    public void onResume() {
        super.onResume();
    }

    public void onRightButtonClick(TRDialog object) {
        String string2 = "dialog";
        Intrinsics.h(object, string2);
        object = ((Fragment)object).getTag();
        if (object != null) {
            int n8;
            int n9 = ((String)object).hashCode();
            if (n9 != (n8 = -1257717947)) {
                boolean bl;
                n8 = 1335127509;
                if (n9 == n8 && (bl = ((String)object).equals(string2 = "back_save")) && (object = this.getActivity()) != null) {
                    ((Activity)object).finish();
                }
            } else {
                string2 = "clear_cover";
                boolean bl = ((String)object).equals(string2);
                if (bl) {
                    this.deleteAudio();
                }
            }
        }
    }

    public void onStop() {
        super.onStop();
        com.transsion.publish.adapter.r r8 = this.managerAdapter;
        if (r8 != null) {
            r8.H();
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        long l8;
        String string2;
        int n8;
        int n9;
        String string3;
        Intrinsics.h(view, "view");
        Object object = this.getArguments();
        Object object2 = null;
        if (object != null) {
            string3 = "sourceType";
            n9 = 2;
            n8 = ((BaseBundle)object).getInt(string3, n9);
            object = n8;
        } else {
            n8 = 0;
            object = null;
        }
        Intrinsics.e(object);
        this.sourceType = n8 = ((Integer)object).intValue();
        object = this.getArguments();
        if (object != null) {
            string3 = "sourceMode";
            n9 = 0;
            string2 = null;
            n8 = ((BaseBundle)object).getInt(string3, 0);
            object = n8;
        } else {
            n8 = 0;
            object = null;
        }
        Intrinsics.e(object);
        this.sourceMode = n8 = ((Integer)object).intValue();
        object = this.getArguments();
        int n10 = 1;
        if (object != null && (n8 = (int)(((BaseBundle)object).containsKey(string2 = "subject") ? 1 : 0)) == n10) {
            object = this.getArguments();
            if (object != null) {
                object = ((Bundle)object).getSerializable(string2);
            } else {
                n8 = 0;
                object = null;
            }
            if (object != null && (n9 = object instanceof Subject) != 0) {
                this.mSubject = object = (Subject)object;
            }
        }
        if ((object = this.getArguments()) != null && (n8 = (int)(((BaseBundle)object).containsKey(string2 = "group") ? 1 : 0)) == n10) {
            object = this.getArguments();
            if (object != null) {
                object2 = ((Bundle)object).getSerializable(string2);
            }
            if (object2 != null && (n8 = object2 instanceof GroupBean) != 0) {
                this.groupBean = object2 = (GroupBean)object2;
            }
        }
        super.onViewCreated(view, bundle);
        this.initViewModel();
        this.initRegisterMediaSelector();
        this.showTime = l8 = System.currentTimeMillis();
        object = lg.a.a;
        object2 = this.TAG;
        a$a.f((a$a)object, (String)object2, "FilmReviewFragment onViewCreated", false, 4, null);
    }

    public void put(Context object) {
        String string2 = "context";
        Intrinsics.h(object, string2);
        object = (hp.h)this.getMViewBinding();
        if (object != null && (object = ((hp.h)object).c) != null) {
            KeyboardUtils.e((View)object);
        }
    }

    public void startAudio(Context context) {
        Intrinsics.h(context, "context");
        this.clickTrace("audio");
        SelectMusicActivity.k.a(context);
    }

    public void startGroup(Context context) {
        Intrinsics.h(context, "context");
        this.openRoomList();
    }

    public void startLink(Context object) {
        int n8;
        Intrinsics.h(object, "context");
        Object object2 = (hp.h)this.getMViewBinding();
        if (object2 != null && (object2 = ((hp.h)object2).l) != null && (n8 = ((View)object2).getVisibility()) == 0) {
            object2 = (hp.h)this.getMViewBinding();
            if (object2 != null && (object2 = ((hp.h)object2).m) != null) {
                jg.c.g((View)object2);
            }
            this.hideOpertaionDialog();
            this.showLinkEditInputDialog((Context)object);
            object = (hp.h)this.getMViewBinding();
            if (object != null && (object = ((hp.h)object).c) != null) {
                object2 = new y(this);
                long l8 = 2000L;
                ((View)object).postDelayed((Runnable)object2, l8);
            }
        } else {
            this.showLinkEditInputDialog((Context)object);
        }
    }

    public void startLocation(Context context) {
        boolean bl;
        boolean bl2;
        Intrinsics.h(context, "context");
        Object object = this.getActivity();
        if (object == null) {
            return;
        }
        boolean n8 = this.isAdded();
        if (n8 && !(bl2 = this.isDetached()) && !(bl = this.isRemoving())) {
            Object object2 = c.a;
            Object object3 = "android.permission.ACCESS_FINE_LOCATION";
            boolean bl3 = ((c)object2).f((Context)object, (String)object3);
            if (bl3) {
                object = new Intent(context, SelectLocationActivity.class);
                object2 = this.curLocationBean;
                if (object2 != null) {
                    object3 = "location_data";
                    ((Intent)object).putExtra((String)object3, (Serializable)object2);
                }
                int n9 = 0x10000000;
                ((Intent)object).setFlags(n9);
                context.startActivity((Intent)object);
            } else {
                object2 = this.getMRoomApi();
                if (object2 != null) {
                    object3 = new q(context, this);
                    boolean bl4 = true;
                    object2.a((FragmentActivity)object, bl4, (Function1)object3);
                }
            }
        }
    }

    public void startPhoto(Context object) {
        int n8;
        int n9 = 1;
        Intrinsics.h(object, "context");
        ArrayList arrayList = this.imageAdapter;
        if (arrayList != null && (arrayList = ((com.transsion.publish.adapter.g)((Object)arrayList)).l()) != null) {
            n8 = arrayList.size();
        } else {
            n8 = 0;
            arrayList = null;
        }
        int n10 = 9;
        if (n8 >= n10) {
            object = this.getActivity();
            if (object == null || (object = ((Context)object).getString(n8 = R$string.add_img_max_tips)) == null) {
                object = "";
            }
            arrayList = StringCompanionObject.a;
            arrayList = n10;
            Object[] objectArray = new Object[n9];
            objectArray[0] = arrayList;
            Object[] objectArray2 = Arrays.copyOf(objectArray, n9);
            object = String.format((String)object, objectArray2);
            Intrinsics.g(object, "format(...)");
            com.tn.lib.widget.toast.core.h.a.l((CharSequence)object);
            return;
        }
        this.clickTrace("image");
        SelectImageActivity$a selectImageActivity$a = SelectImageActivity.q;
        arrayList = this.imageAdapter;
        if (arrayList != null && (arrayList = ((com.transsion.publish.adapter.g)((Object)arrayList)).l()) != null) {
            n8 = arrayList.size();
        } else {
            n8 = 0;
            arrayList = null;
        }
        arrayList = new ArrayList();
        selectImageActivity$a.a((Context)object, 0, n10 -= n8, arrayList);
    }

    public void startVideo(Context object) {
        int n8;
        int n9 = 1;
        Class<SelectVideoActivity> clazz = null;
        Intrinsics.h(object, "context");
        Object object2 = this.videoAdapter;
        if (object2 != null && (object2 = ((com.transsion.publish.adapter.v)object2).l()) != null) {
            n8 = object2.size();
        } else {
            n8 = 0;
            object2 = null;
        }
        if (n8 >= n9) {
            object = this.getActivity();
            if (object == null || (object = ((Context)object).getString(n8 = R$string.add_video_max_tips)) == null) {
                object = "";
            }
            object2 = StringCompanionObject.a;
            object2 = n9;
            Object[] objectArray = new Object[n9];
            objectArray[0] = object2;
            Object[] objectArray2 = Arrays.copyOf(objectArray, n9);
            object = String.format((String)object, objectArray2);
            Intrinsics.g(object, "format(...)");
            com.tn.lib.widget.toast.core.h.a.l((CharSequence)object);
            return;
        }
        Object object3 = "vidio";
        this.clickTrace((String)object3);
        n9 = this.underOS33;
        if (n9 != 0) {
            clazz = SelectVideoActivity.class;
            object3 = new Intent((Context)object, clazz);
            int n10 = 0x10000000;
            ((Intent)object3).setFlags(n10);
            this.startActivity((Intent)object3);
        } else {
            object = this.videoSelectLauncher;
            if (object != null) {
                object3 = g$e.a;
                int n11 = 14;
                clazz = null;
                n8 = 0;
                object2 = null;
                Object var6_7 = null;
                object3 = androidx.activity.result.f.b((g$f)object3, 0, false, null, n11, null);
                ((androidx.activity.result.b)object).a(object3);
            }
        }
    }

    public void startWork(Context object) {
        Intrinsics.h(object, "context");
        this.clickTrace("choose a subject");
        object = yj.a.a;
        Object object2 = yj.b.class;
        object = (yj.b)((yj.a$a)object).a((Class)object2);
        if (object != null) {
            object2 = this.requireContext();
            String string2 = "requireContext(...)";
            Intrinsics.g(object2, string2);
            object.e((Context)object2);
        }
    }
}

