package com.transsion.publish.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.util.Linkify;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ImageUtils;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.a0;
import com.cloud.tmc.integration.MiniAppConfigHelper;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.bubbleview.BubbleTextView;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.dialog.TRDialog;
import com.tn.lib.widget.dialog.TRDialogListener;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.publish.PublishManager;
import com.transsion.publish.PublishService;
import com.transsion.publish.R$drawable;
import com.transsion.publish.R$id;
import com.transsion.publish.R$string;
import com.transsion.publish.adapter.g;
import com.transsion.publish.adapter.r;
import com.transsion.publish.adapter.v;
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
import com.transsion.publish.ui.SelectImageActivity;
import com.transsion.publish.view.ObservableScrollView;
import com.transsion.publish.view.operation.OperationBarView;
import com.transsion.publish.view.operation.OperationVerticalBarView;
import com.transsion.room.api.IRoomApi;
import com.transsion.room.api.bean.LocationPlace;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import ej.f;
import f.g;
import f.j;
import hj.i;
import hp.h;
import ip.b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import op.f;
import org.mvel2.ast.ASTNode;

@SourceDebugExtension
@Metadata(d1 = {"\u0000¢\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 Ð\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0002Ñ\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0007J\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0007J\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0007J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0007J\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u000fH\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\bH\u0003¢\u0006\u0004\b)\u0010\u0007J\u000f\u0010*\u001a\u00020\bH\u0002¢\u0006\u0004\b*\u0010\u0007J\u0017\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\b2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b/\u0010.J\u0017\u00100\u001a\u00020\b2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b0\u0010.J\u000f\u00101\u001a\u00020\bH\u0002¢\u0006\u0004\b1\u0010\u0007J\u000f\u00102\u001a\u00020\bH\u0002¢\u0006\u0004\b2\u0010\u0007J\u0015\u00104\u001a\b\u0012\u0004\u0012\u00020#03H\u0002¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\b\u0012\u0004\u0012\u00020603H\u0002¢\u0006\u0004\b7\u00105J\u001f\u00109\u001a\u00020\b2\u000e\u00108\u001a\n\u0012\u0004\u0012\u000206\u0018\u000103H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\b2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b;\u0010.J\u0017\u0010<\u001a\u00020\b2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b<\u0010.J\u0017\u0010=\u001a\u00020\b2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b=\u0010.J\u0017\u0010>\u001a\u00020\b2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b>\u0010.J\u0017\u0010?\u001a\u00020\b2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b?\u0010.J\u0017\u0010B\u001a\u00020\b2\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010F\u001a\u00020\b2\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bF\u0010GJ\u0019\u0010J\u001a\u00020\b2\b\u0010I\u001a\u0004\u0018\u00010HH\u0002¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u00020\b2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\bL\u0010.J\u000f\u0010M\u001a\u00020\bH\u0002¢\u0006\u0004\bM\u0010\u0007J\u0017\u0010O\u001a\u00020\b2\u0006\u0010N\u001a\u00020\u0017H\u0002¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\bH\u0002¢\u0006\u0004\bQ\u0010\u0007J\u000f\u0010R\u001a\u00020\bH\u0002¢\u0006\u0004\bR\u0010\u0007J\u000f\u0010S\u001a\u00020\bH\u0002¢\u0006\u0004\bS\u0010\u0007J\u000f\u0010T\u001a\u00020\bH\u0002¢\u0006\u0004\bT\u0010\u0007J\u000f\u0010U\u001a\u00020\bH\u0002¢\u0006\u0004\bU\u0010\u0007J\u0017\u0010X\u001a\u00020\b2\u0006\u0010W\u001a\u00020VH\u0002¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\bH\u0002¢\u0006\u0004\bZ\u0010\u0007J\u0017\u0010]\u001a\u00020\b2\u0006\u0010\\\u001a\u00020[H\u0002¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020\bH\u0002¢\u0006\u0004\b_\u0010\u0007J\u000f\u0010`\u001a\u00020\bH\u0002¢\u0006\u0004\b`\u0010\u0007J\u000f\u0010a\u001a\u00020[H\u0002¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u00020\bH\u0002¢\u0006\u0004\bc\u0010\u0007J\u000f\u0010e\u001a\u00020dH\u0016¢\u0006\u0004\be\u0010fJ\u0017\u0010i\u001a\u00020\u00022\u0006\u0010h\u001a\u00020gH\u0016¢\u0006\u0004\bi\u0010jJ!\u0010o\u001a\u00020\b2\u0006\u0010l\u001a\u00020k2\b\u0010n\u001a\u0004\u0018\u00010mH\u0016¢\u0006\u0004\bo\u0010pJ!\u0010q\u001a\u00020\b2\u0006\u0010l\u001a\u00020k2\b\u0010n\u001a\u0004\u0018\u00010mH\u0016¢\u0006\u0004\bq\u0010pJ\r\u0010r\u001a\u00020\b¢\u0006\u0004\br\u0010\u0007J\r\u0010s\u001a\u00020\b¢\u0006\u0004\bs\u0010\u0007J\u000f\u0010t\u001a\u00020\bH\u0016¢\u0006\u0004\bt\u0010\u0007J\u000f\u0010u\u001a\u00020\bH\u0016¢\u0006\u0004\bu\u0010\u0007J\u0017\u0010x\u001a\u00020\b2\u0006\u0010w\u001a\u00020vH\u0016¢\u0006\u0004\bx\u0010yJ\u0017\u0010z\u001a\u00020\b2\u0006\u0010w\u001a\u00020vH\u0016¢\u0006\u0004\bz\u0010yJ\u0017\u0010{\u001a\u00020\b2\u0006\u0010W\u001a\u00020VH\u0016¢\u0006\u0004\b{\u0010YJ\u0017\u0010|\u001a\u00020\b2\u0006\u0010W\u001a\u00020VH\u0016¢\u0006\u0004\b|\u0010YJ\u0017\u0010}\u001a\u00020\b2\u0006\u0010W\u001a\u00020VH\u0016¢\u0006\u0004\b}\u0010YJ\u0017\u0010~\u001a\u00020\b2\u0006\u0010W\u001a\u00020VH\u0016¢\u0006\u0004\b~\u0010YJ\u0017\u0010\u001a\u00020\b2\u0006\u0010W\u001a\u00020VH\u0016¢\u0006\u0004\b\u0010YJ\u0019\u0010\u0001\u001a\u00020\b2\u0006\u0010W\u001a\u00020VH\u0016¢\u0006\u0005\b\u0001\u0010YJ\u0019\u0010\u0001\u001a\u00020\b2\u0006\u0010W\u001a\u00020VH\u0016¢\u0006\u0005\b\u0001\u0010YJ\u0019\u0010\u0001\u001a\u00020\b2\u0006\u0010W\u001a\u00020VH\u0016¢\u0006\u0005\b\u0001\u0010YJ\u0011\u0010\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0001\u0010\u0007J\u0011\u0010\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0001\u0010\u0007J\u0011\u0010\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0001\u0010\u0007J\u0011\u0010\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0001\u0010\u0007J\u000f\u0010\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u0001\u0010(R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bE\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010 \u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u0019\u0010¢\u0001\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u0019\u0010¤\u0001\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010£\u0001R\u0019\u0010¥\u0001\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010£\u0001R\u0017\u0010¦\u0001\u001a\u00020\u00178\u0002XD¢\u0006\b\n\u0006\b¦\u0001\u0010£\u0001R\u0017\u0010§\u0001\u001a\u00020\u00178\u0002XD¢\u0006\b\n\u0006\b§\u0001\u0010£\u0001R\u0019\u0010¨\u0001\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u0019\u0010ª\u0001\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bª\u0001\u0010£\u0001R\u0019\u0010«\u0001\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b«\u0001\u0010©\u0001R\u0019\u0010¬\u0001\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010­\u0001R\u0019\u0010®\u0001\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b®\u0001\u0010©\u0001R\u0019\u0010¯\u0001\u001a\u00020[8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R#\u0010¶\u0001\u001a\u0005\u0018\u00010±\u00018BX\u0002¢\u0006\u0010\n\u0006\b²\u0001\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001R#\u0010»\u0001\u001a\u0005\u0018\u00010·\u00018BX\u0002¢\u0006\u0010\n\u0006\b¸\u0001\u0010³\u0001\u001a\u0006\b¹\u0001\u0010º\u0001R!\u0010À\u0001\u001a\u00030¼\u00018BX\u0002¢\u0006\u0010\n\u0006\b½\u0001\u0010³\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001R#\u0010Ã\u0001\u001a\f\u0012\u0005\u0012\u00030Â\u0001\u0018\u00010Á\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u0019\u0010Å\u0001\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010©\u0001R\u001c\u0010Ç\u0001\u001a\u0005\u0018\u00010Æ\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u001c\u0010É\u0001\u001a\u0005\u0018\u00010Æ\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010È\u0001R\u0019\u0010Ê\u0001\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010©\u0001R#\u0010Ì\u0001\u001a\f\u0012\u0005\u0012\u00030Ë\u0001\u0018\u00010Á\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010Ä\u0001R\u0018\u0010Î\u0001\u001a\u00030Í\u00018\u0002X\u0004¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001¨\u0006Ò\u0001"}, d2 = {"Lcom/transsion/publish/ui/FilmReviewFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lhp/h;", "Lcom/tn/lib/widget/dialog/TRDialogListener;", "Lcom/transsion/publish/adapter/a;", "Lip/b$b;", "<init>", "()V", "", "getVideoIconView", "getImageIconView", "showActivityTips", "", "timestamp1", "timestamp2", "", "isMoreThanADay", "(JJ)Z", "requestCurrentLocation", "userPost", "userGrade", "Lcom/transsion/publish/api/bean/RequestPostEntity;", "request", "", "source", "postService", "(Lcom/transsion/publish/api/bean/RequestPostEntity;I)V", "buildRequest", "()Lcom/transsion/publish/api/bean/RequestPostEntity;", "detectionSelect", "(Lcom/transsion/publish/api/bean/RequestPostEntity;)V", "Lcom/transsion/publish/api/bean/RequestPostMediaEntity;", "mediaTypes", "checkCover", "(Lcom/transsion/publish/api/bean/RequestPostMediaEntity;)V", "Lcom/transsion/publish/api/VsMediaInfo;", "vsMediaInfo", "checkVideoCover", "(Lcom/transsion/publish/api/bean/RequestPostMediaEntity;Lcom/transsion/publish/api/VsMediaInfo;)V", "checkLogin", "()Z", "initViewModel", "observe", "Lfp/a;", "it", "disposeOperate", "(Lfp/a;)V", "refreshLocation", "refreshImage", "initImageAdapter", "initVideoAdapter", "", "getAddVideoEntity", "()Ljava/util/List;", "Lcom/transsion/publish/api/PhotoEntity;", "getAddImageEntity", "photoEntity", "selectPhotosDispose", "(Ljava/util/List;)V", "refreshAudio", "refreshVideo", "refreshCover", "refreshLink", "refreshWork", "Lcom/transsion/moviedetailapi/bean/Subject;", "subject", "setSubject", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "Lcom/transsion/publish/api/GroupBean;", "groupBean", "setGroup", "(Lcom/transsion/publish/api/GroupBean;)V", "Lcom/transsion/room/api/bean/LocationPlace;", "location", "setLocation", "(Lcom/transsion/room/api/bean/LocationPlace;)V", "refreshGroup", "initManagerAdapter", "text", "setStarTips", "(I)V", "deleteAudio", "deleteLocation", "coverClearDialog", "backSaveDialog", "initRegisterMediaSelector", "Landroid/content/Context;", "context", "showLinkEditInputDialog", "(Landroid/content/Context;)V", "checkBottomMargin", "", "value", "clickTrace", "(Ljava/lang/String;)V", "clickPostTrace", "openRoomList", "getPageName", "()Ljava/lang/String;", "hideOpertaionDialog", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Landroid/view/LayoutInflater;", "inflater", "getViewBinding", "(Landroid/view/LayoutInflater;)Lhp/h;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "initView", "closeAffirm", "checkPost", "lazyLoadData", "onDestroy", "Lcom/tn/lib/widget/dialog/TRDialog;", "dialog", "onLeftButtonClick", "(Lcom/tn/lib/widget/dialog/TRDialog;)V", "onRightButtonClick", "startPhoto", "startVideo", "startAudio", "startWork", "startLink", "startLocation", "startGroup", "put", "onPause", "completeLoad", "onStop", "onResume", "isPostEnable", "Lcom/transsion/publish/adapter/g;", "imageAdapter", "Lcom/transsion/publish/adapter/g;", "Lcom/transsion/publish/adapter/r;", "managerAdapter", "Lcom/transsion/publish/adapter/r;", "Lcom/transsion/publish/adapter/v;", "videoAdapter", "Lcom/transsion/publish/adapter/v;", "operationMenu", "Lfp/a;", "Lcom/transsion/publish/viewmodel/d;", "postViewModel", "Lcom/transsion/publish/viewmodel/d;", "Lcom/transsion/publish/bean/CoverEntity;", "coverPath", "Lcom/transsion/publish/bean/CoverEntity;", "Lcom/transsion/publish/api/GroupBean;", "mSubject", "Lcom/transsion/moviedetailapi/bean/Subject;", "locationBean", "Lcom/transsion/room/api/bean/LocationPlace;", "curLocationBean", "Lcom/transsion/publish/api/bean/MediaLinkEntity;", "linkEntity", "Lcom/transsion/publish/api/bean/MediaLinkEntity;", "publishType", "I", "sourceType", "sourceMode", "TITLE_MAX", "DESC_MAX", "requestGroup", "Z", "postStar", "isBold", "showTime", "J", "hasFocus", "TAG", "Ljava/lang/String;", "Lcom/transsion/room/api/IRoomApi;", "mRoomApi$delegate", "Lkotlin/Lazy;", "getMRoomApi", "()Lcom/transsion/room/api/IRoomApi;", "mRoomApi", "Lcom/transsnet/loginapi/ILoginApi;", "loginApi$delegate", "getLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "loginApi", "Lkp/b;", "publishModel$delegate", "getPublishModel", "()Lkp/b;", "publishModel", "Landroidx/activity/result/b;", "Landroid/content/Intent;", "loginLaunch", "Landroidx/activity/result/b;", "isNeedShowLoginActivity", "Landroid/widget/ImageView;", "videoIcon", "Landroid/widget/ImageView;", "imageIcon", "underOS33", "Landroidx/activity/result/e;", "videoSelectLauncher", "Ljava/lang/Runnable;", "mRunnable", "Ljava/lang/Runnable;", "Companion", "a", "Publish_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class FilmReviewFragment extends BaseFragment<h> implements TRDialogListener, com.transsion.publish.adapter.a, b.C0711b {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final String PAGE_NAME = "publish_post";
    /* access modifiers changed from: private */
    public final int DESC_MAX = 1000;
    private String TAG = PublishManager.TAG;
    /* access modifiers changed from: private */
    public final int TITLE_MAX = 100;
    private CoverEntity coverPath;
    private LocationPlace curLocationBean;
    private GroupBean groupBean;
    private boolean hasFocus;
    private g imageAdapter;
    private ImageView imageIcon;
    /* access modifiers changed from: private */
    public boolean isBold;
    private boolean isNeedShowLoginActivity;
    private MediaLinkEntity linkEntity;
    private LocationPlace locationBean;
    private final Lazy loginApi$delegate = LazyKt.b(new s());
    private androidx.activity.result.b loginLaunch;
    private final Lazy mRoomApi$delegate = LazyKt.b(new h());
    private final Runnable mRunnable;
    private Subject mSubject;
    private r managerAdapter;
    private fp.a operationMenu;
    private int postStar;
    private com.transsion.publish.viewmodel.d postViewModel;
    private final Lazy publishModel$delegate = LazyKt.b(new w());
    private int publishType;
    private boolean requestGroup;
    private long showTime;
    private int sourceMode;
    private int sourceType;
    private boolean underOS33;
    private v videoAdapter;
    private ImageView videoIcon;
    private androidx.activity.result.b videoSelectLauncher;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FilmReviewFragment a(int i11, Subject subject, int i12, GroupBean groupBean) {
            FilmReviewFragment filmReviewFragment = new FilmReviewFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("sourceType", i11);
            bundle.putInt("sourceMode", i12);
            if (subject != null) {
                bundle.putSerializable("subject", subject);
            }
            if (groupBean != null) {
                bundle.putSerializable("group", groupBean);
            }
            filmReviewFragment.setArguments(bundle);
            return filmReviewFragment;
        }

        private a() {
        }
    }

    public FilmReviewFragment() {
        boolean z10;
        if (Build.VERSION.SDK_INT < 33) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.underOS33 = z10;
        this.mRunnable = new x(this);
    }

    private final void backSaveDialog() {
        try {
            TRDialog.a aVar = new TRDialog.a();
            String string = getString(R$string.cover_save_des);
            Intrinsics.g(string, "getString(...)");
            TRDialog.a g11 = aVar.g(string);
            String string2 = getString(R$string.cover_save_right);
            Intrinsics.g(string2, "getString(...)");
            TRDialog.a e11 = g11.e(string2);
            String string3 = getString(R$string.cover_save_left);
            Intrinsics.g(string3, "getString(...)");
            e11.j(string3).h(R$drawable.btn_bg_dialog_edit_selector).c(R$drawable.btn_bg_dialog_edit_selector).i(com.blankj.utilcode.util.h.a(R$color.error_50)).f(this).a().d0(this, "back_save");
            HashMap hashMap = new HashMap();
            hashMap.put("module_name", "back_save_dialog");
            i.f61672a.D(getPageName(), hashMap);
        } catch (Exception unused) {
        }
    }

    private final RequestPostEntity buildRequest() {
        Editable editable;
        String str;
        double d11;
        String str2;
        Double lat;
        Double lon;
        EditText editText;
        String subjectId;
        EditText editText2;
        h hVar = (h) getMViewBinding();
        Editable editable2 = null;
        if (hVar == null || (editText2 = hVar.f61947c) == null) {
            editable = null;
        } else {
            editable = editText2.getText();
        }
        String Q = StringsKt.Q(StringsKt.Q(String.valueOf(editable), "\\n", "", false, 4, (Object) null), "\\t", "", false, 4, (Object) null);
        RequestPostEntity requestPostEntity = new RequestPostEntity();
        GroupBean groupBean2 = this.groupBean;
        String str3 = "0";
        if (groupBean2 == null || (str = groupBean2.getGroupId()) == null) {
            str = str3;
        }
        requestPostEntity.setGroupId(str);
        requestPostEntity.setScore(String.valueOf(this.postStar));
        requestPostEntity.setLink(this.linkEntity);
        Subject subject = this.mSubject;
        if (!(subject == null || (subjectId = subject.getSubjectId()) == null)) {
            str3 = subjectId;
        }
        requestPostEntity.setSubjectId(str3);
        h hVar2 = (h) getMViewBinding();
        if (!(hVar2 == null || (editText = hVar2.f61948d) == null)) {
            editable2 = editText.getText();
        }
        requestPostEntity.setTitle(String.valueOf(editable2));
        requestPostEntity.setContent(Q);
        requestPostEntity.setPublishType(this.sourceType);
        LocationPlace locationPlace = this.locationBean;
        double d12 = 0.0d;
        if (locationPlace == null || (lon = locationPlace.getLon()) == null) {
            d11 = 0.0d;
        } else {
            d11 = lon.doubleValue();
        }
        requestPostEntity.setLon(d11);
        LocationPlace locationPlace2 = this.locationBean;
        if (!(locationPlace2 == null || (lat = locationPlace2.getLat()) == null)) {
            d12 = lat.doubleValue();
        }
        requestPostEntity.setLat(d12);
        LocationPlace locationPlace3 = this.locationBean;
        if (locationPlace3 == null || (str2 = locationPlace3.getName()) == null) {
            str2 = "";
        }
        requestPostEntity.setPoiName(str2);
        detectionSelect(requestPostEntity);
        return requestPostEntity;
    }

    private final void checkCover(RequestPostMediaEntity requestPostMediaEntity) {
        String str;
        long j11;
        int i11;
        Integer height;
        Integer width;
        Long size;
        if (this.coverPath != null) {
            MediaCoverEntity mediaCoverEntity = new MediaCoverEntity();
            CoverEntity coverEntity = this.coverPath;
            if (coverEntity != null) {
                str = coverEntity.getUrl();
            } else {
                str = null;
            }
            mediaCoverEntity.setUrl(str);
            CoverEntity coverEntity2 = this.coverPath;
            if (coverEntity2 == null || (size = coverEntity2.getSize()) == null) {
                j11 = 0;
            } else {
                j11 = size.longValue();
            }
            mediaCoverEntity.setSize(j11);
            CoverEntity coverEntity3 = this.coverPath;
            int i12 = 0;
            if (coverEntity3 == null || (width = coverEntity3.getWidth()) == null) {
                i11 = 0;
            } else {
                i11 = width.intValue();
            }
            mediaCoverEntity.setWidth(i11);
            CoverEntity coverEntity4 = this.coverPath;
            if (!(coverEntity4 == null || (height = coverEntity4.getHeight()) == null)) {
                i12 = height.intValue();
            }
            mediaCoverEntity.setHeight(i12);
            requestPostMediaEntity.setCover(mediaCoverEntity);
        }
    }

    private final boolean checkLogin() {
        ILoginApi loginApi = getLoginApi();
        if (loginApi == null || loginApi.a()) {
            return true;
        }
        androidx.activity.result.b bVar = this.loginLaunch;
        if (bVar == null) {
            this.isNeedShowLoginActivity = true;
        }
        if (bVar == null) {
            return false;
        }
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        Intent o11 = loginApi.o(requireContext);
        o11.putExtra("title_name", getString(R$string.post_login_title));
        bVar.a(o11);
        return false;
    }

    private final void checkVideoCover(RequestPostMediaEntity requestPostMediaEntity, VsMediaInfo vsMediaInfo) {
        if (!TextUtils.isEmpty(vsMediaInfo.getImagePath())) {
            int[] d11 = ImageUtils.d(vsMediaInfo.getImagePath());
            MediaCoverEntity mediaCoverEntity = new MediaCoverEntity();
            mediaCoverEntity.setUrl(vsMediaInfo.getImagePath());
            mediaCoverEntity.setSize((long) (d11[0] * d11[1]));
            mediaCoverEntity.setWidth(d11[0]);
            mediaCoverEntity.setHeight(d11[1]);
            requestPostMediaEntity.setCover(mediaCoverEntity);
        }
    }

    private final void clickPostTrace() {
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", "post");
        i.f61672a.p(getPageName(), hashMap);
    }

    private final void clickTrace(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("click", str);
        i.f61672a.p(getPageName(), hashMap);
    }

    private final void coverClearDialog() {
        try {
            TRDialog.a aVar = new TRDialog.a();
            String string = getString(R$string.cover_clear_des);
            Intrinsics.g(string, "getString(...)");
            TRDialog.a g11 = aVar.g(string);
            String string2 = getString(R$string.cover_clear_left);
            Intrinsics.g(string2, "getString(...)");
            TRDialog.a e11 = g11.e(string2);
            String string3 = getString(R$string.cover_clear_right);
            Intrinsics.g(string3, "getString(...)");
            e11.j(string3).h(R$drawable.btn_bg_dialog_edit_selector).c(R$drawable.btn_bg_dialog_edit_selector).i(com.blankj.utilcode.util.h.a(com.transsion.baseui.R$color.base_color_black)).f(this).a().d0(this, "clear_cover");
        } catch (Exception unused) {
        }
    }

    private final void deleteAudio() {
        AudioEntity audioEntity;
        AudioEntity audioEntity2;
        OperationBarView operationBarView;
        RelativeLayout relativeLayout;
        LinearLayout linearLayout;
        ImageView imageView;
        ImageView imageView2;
        RelativeLayout relativeLayout2;
        RelativeLayout relativeLayout3;
        RelativeLayout relativeLayout4;
        this.coverPath = null;
        h hVar = (h) getMViewBinding();
        if (!(hVar == null || (relativeLayout = hVar.f61959o) == null || relativeLayout.getVisibility() != 0)) {
            h hVar2 = (h) getMViewBinding();
            if (!(hVar2 == null || (relativeLayout4 = hVar2.f61959o) == null)) {
                relativeLayout4.setVisibility(8);
            }
            if (this.sourceType == 1) {
                h hVar3 = (h) getMViewBinding();
                if (!(hVar3 == null || (relativeLayout3 = hVar3.f61961q) == null)) {
                    relativeLayout3.setVisibility(0);
                }
            } else {
                h hVar4 = (h) getMViewBinding();
                if (!(hVar4 == null || (relativeLayout2 = hVar4.f61961q) == null)) {
                    relativeLayout2.setVisibility(8);
                }
            }
            h hVar5 = (h) getMViewBinding();
            if (!(hVar5 == null || (imageView2 = hVar5.f61951g) == null)) {
                imageView2.setImageResource(0);
            }
            h hVar6 = (h) getMViewBinding();
            if (!(hVar6 == null || (imageView = hVar6.f61951g) == null)) {
                imageView.setBackgroundResource(0);
            }
            h hVar7 = (h) getMViewBinding();
            if (!(hVar7 == null || (linearLayout = hVar7.f61954j) == null)) {
                linearLayout.requestLayout();
            }
        }
        h hVar8 = (h) getMViewBinding();
        if (!(hVar8 == null || (operationBarView = hVar8.f61957m) == null)) {
            operationBarView.resetItem();
        }
        fp.a aVar = this.operationMenu;
        if (aVar != null) {
            if (aVar != null) {
                audioEntity = aVar.a();
            } else {
                audioEntity = null;
            }
            if (audioEntity != null) {
                r rVar = this.managerAdapter;
                if (rVar != null) {
                    fp.a aVar2 = this.operationMenu;
                    if (aVar2 != null) {
                        audioEntity2 = aVar2.a();
                    } else {
                        audioEntity2 = null;
                    }
                    Intrinsics.e(audioEntity2);
                    rVar.I(audioEntity2);
                }
                this.operationMenu = null;
            }
        }
        r rVar2 = this.managerAdapter;
        if (rVar2 != null) {
            rVar2.u();
        }
    }

    private final void deleteLocation() {
        LocationPlace locationPlace;
        LocationPlace locationPlace2;
        fp.a aVar = this.operationMenu;
        if (aVar != null) {
            if (aVar != null) {
                locationPlace = aVar.g();
            } else {
                locationPlace = null;
            }
            if (locationPlace != null) {
                r rVar = this.managerAdapter;
                if (rVar != null) {
                    fp.a aVar2 = this.operationMenu;
                    if (aVar2 != null) {
                        locationPlace2 = aVar2.g();
                    } else {
                        locationPlace2 = null;
                    }
                    Intrinsics.e(locationPlace2);
                    rVar.I(locationPlace2);
                }
                this.locationBean = null;
                this.operationMenu = null;
            }
        }
    }

    private final void detectionSelect(RequestPostEntity requestPostEntity) {
        List<Integer> list;
        List<PhotoEntity> m11;
        List<VsMediaInfo> m12;
        List<in.a> v11;
        long j11;
        long j12;
        OperationBarView operationBarView;
        h hVar = (h) getMViewBinding();
        if (hVar == null || (operationBarView = hVar.f61957m) == null) {
            list = null;
        } else {
            list = operationBarView.getSelectItem();
        }
        RequestPostMediaEntity requestPostMediaEntity = new RequestPostMediaEntity();
        requestPostEntity.setMedia(requestPostMediaEntity);
        if (list != null) {
            for (Number intValue : list) {
                int intValue2 = intValue.intValue();
                if (intValue2 == 0) {
                    requestPostMediaEntity.setMediaType(1);
                    ArrayList arrayList = new ArrayList();
                    g gVar = this.imageAdapter;
                    if (!(gVar == null || (m11 = gVar.m()) == null)) {
                        for (PhotoEntity photoEntity : m11) {
                            if (!photoEntity.isAdd()) {
                                MediaImageEntity mediaImageEntity = new MediaImageEntity();
                                mediaImageEntity.setUrl(String.valueOf(photoEntity.getLocalPath()));
                                if (photoEntity.getWidth() > 0) {
                                    mediaImageEntity.setWidth(Integer.valueOf(photoEntity.getWidth()));
                                }
                                if (photoEntity.getHeight() > 0) {
                                    mediaImageEntity.setHeight(Integer.valueOf(photoEntity.getHeight()));
                                }
                                if (photoEntity.getImageSize() > 0) {
                                    mediaImageEntity.setSize(Long.valueOf(photoEntity.getImageSize()));
                                }
                                arrayList.add(mediaImageEntity);
                            }
                        }
                    }
                    requestPostMediaEntity.setImage(arrayList);
                } else if (intValue2 == 1) {
                    requestPostMediaEntity.setMediaType(4);
                    requestPostMediaEntity.setVideo(new ArrayList());
                    v vVar = this.videoAdapter;
                    if (!(vVar == null || (m12 = vVar.m()) == null)) {
                        for (VsMediaInfo vsMediaInfo : m12) {
                            if (!vsMediaInfo.isAdd()) {
                                MediaVideoEntity mediaVideoEntity = new MediaVideoEntity();
                                mediaVideoEntity.setUrl(String.valueOf(vsMediaInfo.getVideoPath()));
                                mediaVideoEntity.setImagePath(vsMediaInfo.getImagePath());
                                if (vsMediaInfo.getWidth() > 0) {
                                    mediaVideoEntity.setWidth(vsMediaInfo.getWidth());
                                }
                                if (vsMediaInfo.getHeight() > 0) {
                                    mediaVideoEntity.setHeight(vsMediaInfo.getHeight());
                                }
                                if (vsMediaInfo.getVideoDuration() > 0) {
                                    mediaVideoEntity.setDuration(vsMediaInfo.getVideoDuration() / ((long) 1000));
                                }
                                mediaVideoEntity.setSize(vsMediaInfo.getVideoSize());
                                mediaVideoEntity.setFps(0);
                                mediaVideoEntity.setBitrate(0);
                                mediaVideoEntity.setDefinition(0);
                                List<MediaVideoEntity> video = requestPostMediaEntity.getVideo();
                                if (video != null) {
                                    video.add(mediaVideoEntity);
                                }
                                checkVideoCover(requestPostMediaEntity, vsMediaInfo);
                            }
                        }
                    }
                } else if (intValue2 == 2) {
                    requestPostMediaEntity.setMediaType(2);
                    requestPostMediaEntity.setAudio(new ArrayList());
                    r rVar = this.managerAdapter;
                    if (!(rVar == null || (v11 = rVar.v()) == null)) {
                        for (in.a aVar : v11) {
                            if (aVar instanceof AudioEntity) {
                                MediaAudioEntity mediaAudioEntity = new MediaAudioEntity();
                                AudioEntity audioEntity = (AudioEntity) aVar;
                                mediaAudioEntity.setUrl(String.valueOf(audioEntity.getLocalPath()));
                                mediaAudioEntity.setSize(audioEntity.getSize());
                                Long duration = audioEntity.getDuration();
                                if (duration != null) {
                                    j11 = duration.longValue();
                                } else {
                                    j11 = 0;
                                }
                                if (j11 > 0) {
                                    Long duration2 = audioEntity.getDuration();
                                    if (duration2 != null) {
                                        j12 = duration2.longValue() / ((long) 1000);
                                    } else {
                                        j12 = 0;
                                    }
                                    mediaAudioEntity.setDuration(j12);
                                }
                                mediaAudioEntity.setBitrate(0);
                                List<MediaAudioEntity> audio = requestPostMediaEntity.getAudio();
                                if (audio != null) {
                                    audio.add(mediaAudioEntity);
                                }
                            }
                        }
                    }
                    checkCover(requestPostMediaEntity);
                }
            }
        }
    }

    private final void disposeOperate(fp.a aVar) {
        Integer e11;
        this.operationMenu = aVar;
        hideOpertaionDialog();
        Integer e12 = aVar.e();
        if (e12 != null && e12.intValue() == 0) {
            refreshImage(aVar);
        } else if (e12 != null && e12.intValue() == 1) {
            refreshVideo(aVar);
        } else if (e12 != null && e12.intValue() == 2) {
            refreshAudio(aVar);
        } else if (e12 != null && e12.intValue() == 5) {
            refreshCover(aVar);
        } else if (e12 != null && e12.intValue() == 3) {
            refreshWork(aVar);
        } else if (e12 != null && e12.intValue() == 6) {
            refreshGroup(aVar);
        } else if (e12 != null && e12.intValue() == 4) {
            refreshLink(aVar);
        } else if (e12 != null && e12.intValue() == 8) {
            refreshLocation(aVar);
        }
        Integer e13 = aVar.e();
        if (e13 == null || e13.intValue() != 5 || (e11 = aVar.e()) == null || e11.intValue() != 6) {
            checkBottomMargin();
        }
    }

    private final List<PhotoEntity> getAddImageEntity() {
        ArrayList arrayList = new ArrayList();
        PhotoEntity photoEntity = new PhotoEntity();
        photoEntity.setAdd(true);
        arrayList.add(photoEntity);
        return arrayList;
    }

    private final List<VsMediaInfo> getAddVideoEntity() {
        ArrayList arrayList = new ArrayList();
        VsMediaInfo vsMediaInfo = new VsMediaInfo();
        vsMediaInfo.setAdd(true);
        arrayList.add(vsMediaInfo);
        return arrayList;
    }

    private final void getImageIconView() {
        OperationBarView operationBarView;
        RecyclerView rv2;
        h hVar = (h) getMViewBinding();
        if (hVar != null && (operationBarView = hVar.f61957m) != null && (rv2 = operationBarView.getRv()) != null) {
            rv2.post(new l(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void getImageIconView$lambda$11(FilmReviewFragment filmReviewFragment) {
        RecyclerView.b0 b0Var;
        OperationBarView operationBarView;
        RecyclerView rv2;
        h hVar = (h) filmReviewFragment.getMViewBinding();
        if (hVar == null || (operationBarView = hVar.f61957m) == null || (rv2 = operationBarView.getRv()) == null) {
            b0Var = null;
        } else {
            b0Var = rv2.findViewHolderForAdapterPosition(0);
        }
        if (b0Var instanceof f) {
            filmReviewFragment.imageIcon = (ImageView) ((f) b0Var).itemView.findViewById(R$id.image);
        }
    }

    private final ILoginApi getLoginApi() {
        return (ILoginApi) this.loginApi$delegate.getValue();
    }

    private final IRoomApi getMRoomApi() {
        return (IRoomApi) this.mRoomApi$delegate.getValue();
    }

    private final String getPageName() {
        return PAGE_NAME;
    }

    private final kp.b getPublishModel() {
        return (kp.b) this.publishModel$delegate.getValue();
    }

    private final void getVideoIconView() {
        OperationBarView operationBarView;
        RecyclerView rv2;
        h hVar = (h) getMViewBinding();
        if (hVar != null && (operationBarView = hVar.f61957m) != null && (rv2 = operationBarView.getRv()) != null) {
            rv2.post(new k(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void getVideoIconView$lambda$10(FilmReviewFragment filmReviewFragment) {
        RecyclerView.b0 b0Var;
        OperationBarView operationBarView;
        RecyclerView rv2;
        h hVar = (h) filmReviewFragment.getMViewBinding();
        if (hVar == null || (operationBarView = hVar.f61957m) == null || (rv2 = operationBarView.getRv()) == null) {
            b0Var = null;
        } else {
            b0Var = rv2.findViewHolderForAdapterPosition(1);
        }
        if (b0Var instanceof f) {
            filmReviewFragment.videoIcon = (ImageView) ((f) b0Var).itemView.findViewById(R$id.image);
        }
    }

    private final void initImageAdapter() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        if (this.imageAdapter == null) {
            this.imageAdapter = new g();
            h hVar = (h) getMViewBinding();
            if (!(hVar == null || (recyclerView3 = hVar.f61963s) == null)) {
                recyclerView3.setLayoutManager(new NpaGridLayoutManager(getContext(), 3));
            }
            h hVar2 = (h) getMViewBinding();
            if (!(hVar2 == null || (recyclerView2 = hVar2.f61963s) == null)) {
                recyclerView2.addItemDecoration(new ig.b(a0.a(2.0f), a0.a(2.0f), 0, a0.a(8.0f)));
            }
        }
        h hVar3 = (h) getMViewBinding();
        if (hVar3 != null && (recyclerView = hVar3.f61963s) != null) {
            recyclerView.setAdapter(this.imageAdapter);
        }
    }

    private final void initManagerAdapter() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        if (this.managerAdapter == null) {
            this.managerAdapter = new r();
            h hVar = (h) getMViewBinding();
            if (!(hVar == null || (recyclerView2 = hVar.f61962r) == null)) {
                recyclerView2.setLayoutManager(new LinearLayoutManager(getActivity(), 1, false));
            }
            h hVar2 = (h) getMViewBinding();
            if (hVar2 != null && (recyclerView = hVar2.f61962r) != null) {
                recyclerView.setAdapter(this.managerAdapter);
            }
        }
    }

    private final void initRegisterMediaSelector() {
        if (!this.underOS33) {
            this.videoSelectLauncher = requireActivity().registerForActivityResult(new f.g(), new t(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void initRegisterMediaSelector$lambda$31(FilmReviewFragment filmReviewFragment, Uri uri) {
        if (uri != null) {
            fp.a aVar = new fp.a();
            aVar.o(1);
            aVar.n(1);
            VsMediaInfo vsMediaInfo = new VsMediaInfo();
            mp.g gVar = mp.g.f62793a;
            Context requireContext = filmReviewFragment.requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            gp.a b11 = gVar.b(requireContext, uri);
            if (b11 != null) {
                vsMediaInfo.setVideoPath(b11.c());
                vsMediaInfo.setVideoTitle(b11.e());
                vsMediaInfo.setVideoDuration(b11.a());
                vsMediaInfo.setWidth(b11.f());
                vsMediaInfo.setHeight(b11.b());
                vsMediaInfo.setVideoSize(b11.d());
            }
            aVar.u(vsMediaInfo);
            filmReviewFragment.refreshVideo(aVar);
            filmReviewFragment.requireActivity().getContentResolver().takePersistableUriPermission(uri, 1);
        }
    }

    private final void initVideoAdapter() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        if (this.videoAdapter == null) {
            this.videoAdapter = new v();
            h hVar = (h) getMViewBinding();
            if (!(hVar == null || (recyclerView3 = hVar.f61963s) == null)) {
                recyclerView3.setLayoutManager(new NpaGridLayoutManager(getContext(), 3));
            }
            h hVar2 = (h) getMViewBinding();
            if (!(hVar2 == null || (recyclerView2 = hVar2.f61963s) == null)) {
                recyclerView2.addItemDecoration(new ig.b(a0.a(2.0f), a0.a(2.0f), 0, a0.a(8.0f)));
            }
        }
        h hVar3 = (h) getMViewBinding();
        if (hVar3 != null && (recyclerView = hVar3.f61963s) != null) {
            recyclerView.setAdapter(this.videoAdapter);
        }
    }

    /* access modifiers changed from: private */
    public static final void initView$lambda$3(FilmReviewFragment filmReviewFragment, RatingBar ratingBar, float f11, boolean z10) {
        filmReviewFragment.postStar = (int) f11;
    }

    /* access modifiers changed from: private */
    public static final void initView$lambda$4(FilmReviewFragment filmReviewFragment, View view) {
        List list;
        SelectImageActivity.a aVar = SelectImageActivity.f59382q;
        Context requireContext = filmReviewFragment.requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        g gVar = filmReviewFragment.imageAdapter;
        if (gVar != null) {
            list = gVar.m();
        } else {
            list = null;
        }
        aVar.a(requireContext, 5, 1, list);
    }

    /* access modifiers changed from: private */
    public static final void initView$lambda$5(FilmReviewFragment filmReviewFragment, ActivityResult activityResult) {
        String str;
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1) {
            a.C0299a.f(lg.a.f27369a, "loginStatus", "登录成功", false, 4, (Object) null);
            com.tn.lib.widget.toast.core.h hVar = com.tn.lib.widget.toast.core.h.f33286a;
            ILoginApi loginApi = filmReviewFragment.getLoginApi();
            if (loginApi != null) {
                str = loginApi.b();
            } else {
                str = null;
            }
            hVar.l(str);
            return;
        }
        a.C0299a.f(lg.a.f27369a, "loginStatus", "登录失败或者取消", false, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void initView$lambda$6(FilmReviewFragment filmReviewFragment, View view, boolean z10) {
        view.dispatchWindowFocusChanged(z10);
        filmReviewFragment.hasFocus = z10;
        if (z10) {
            filmReviewFragment.hideOpertaionDialog();
        }
    }

    /* access modifiers changed from: private */
    public static final void initView$lambda$8(FilmReviewFragment filmReviewFragment, View view, boolean z10) {
        Editable editable;
        h hVar;
        EditText editText;
        EditText editText2;
        view.dispatchWindowFocusChanged(z10);
        if (z10) {
            filmReviewFragment.hideOpertaionDialog();
            h hVar2 = (h) filmReviewFragment.getMViewBinding();
            if (hVar2 == null || (editText2 = hVar2.f61947c) == null) {
                editable = null;
            } else {
                editable = editText2.getText();
            }
            if (TextUtils.isEmpty(editable) && (hVar = (h) filmReviewFragment.getMViewBinding()) != null && (editText = hVar.f61947c) != null) {
                editText.post(new v(filmReviewFragment));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void initView$lambda$8$lambda$7(FilmReviewFragment filmReviewFragment) {
        EditText editText;
        EditText editText2;
        EditText editText3;
        h hVar = (h) filmReviewFragment.getMViewBinding();
        if (!(hVar == null || (editText3 = hVar.f61947c) == null)) {
            editText3.setText("");
        }
        h hVar2 = (h) filmReviewFragment.getMViewBinding();
        if (!(hVar2 == null || (editText2 = hVar2.f61947c) == null)) {
            editText2.setSelection(0);
        }
        h hVar3 = (h) filmReviewFragment.getMViewBinding();
        if (hVar3 != null && (editText = hVar3.f61947c) != null) {
            editText.requestFocus();
        }
    }

    @SuppressLint({"InflateParams"})
    private final void initViewModel() {
        observe();
    }

    private final boolean isMoreThanADay(long j11, long j12) {
        if (j11 - j12 > ((long) MiniAppConfigHelper.DEFAULT_MINI_SCOPE_REQUEST_DIFF)) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final ILoginApi loginApi_delegate$lambda$1() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final IRoomApi mRoomApi_delegate$lambda$0() {
        return (IRoomApi) TheRouter.d(IRoomApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final void mRunnable$lambda$36(FilmReviewFragment filmReviewFragment) {
        EditText editText;
        h hVar = (h) filmReviewFragment.getMViewBinding();
        if (hVar != null && (editText = hVar.f61947c) != null) {
            editText.clearFocus();
            editText.requestFocus();
            KeyboardUtils.i(editText);
        }
    }

    private final void observe() {
        n nVar = new n(this);
        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
        Class cls = FlowEventBus.class;
        String name = fp.a.class.getName();
        Intrinsics.g(name, "getName(...)");
        Lifecycle.State state = Lifecycle.State.CREATED;
        Lifecycle.State state2 = state;
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name, state2, y0.c().d(), false, nVar);
        o oVar = new o(this);
        String name2 = BigImageBean.class.getName();
        Intrinsics.g(name2, "getName(...)");
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name2, state2, y0.c().d(), false, oVar);
    }

    /* access modifiers changed from: private */
    public static final Unit observe$lambda$23(FilmReviewFragment filmReviewFragment, fp.a aVar) {
        Intrinsics.h(aVar, "it");
        filmReviewFragment.disposeOperate(aVar);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit observe$lambda$24(FilmReviewFragment filmReviewFragment, BigImageBean bigImageBean) {
        Intrinsics.h(bigImageBean, "it");
        Integer from = bigImageBean.getFrom();
        if (from == null || from.intValue() != 2) {
            return Unit.f74408a;
        }
        Integer operator = bigImageBean.getOperator();
        if (operator != null && operator.intValue() == 1) {
            filmReviewFragment.selectPhotosDispose(bigImageBean.getSelect());
        }
        return Unit.f74408a;
    }

    private final void openRoomList() {
        Navigator.x(TheRouter.c("/room/list").z("is_select_room", true).F("index", 1), requireContext(), (bg.c) null, 2, (Object) null);
    }

    private final void postService(RequestPostEntity requestPostEntity, int i11) {
        PublishService.a aVar = PublishService.f59190e;
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        aVar.a(requireContext, requestPostEntity, this.sourceType);
    }

    /* access modifiers changed from: private */
    public static final kp.b publishModel_delegate$lambda$2() {
        return new kp.b();
    }

    private final void refreshAudio(fp.a aVar) {
        RelativeLayout relativeLayout;
        RelativeLayout relativeLayout2;
        RelativeLayout relativeLayout3;
        OperationBarView operationBarView;
        Integer d11 = aVar.d();
        if (d11 != null && d11.intValue() == 1) {
            if (aVar.a() != null) {
                h hVar = (h) getMViewBinding();
                if (!(hVar == null || (operationBarView = hVar.f61957m) == null)) {
                    operationBarView.selectItem(2);
                }
                initManagerAdapter();
                AudioEntity a11 = aVar.a();
                if (a11 != null) {
                    a11.setType(2);
                }
                r rVar = this.managerAdapter;
                if (rVar != null) {
                    rVar.J(aVar.a());
                }
                h hVar2 = (h) getMViewBinding();
                if (hVar2 == null || (relativeLayout3 = hVar2.f61959o) == null || relativeLayout3.getVisibility() != 0) {
                    h hVar3 = (h) getMViewBinding();
                    if (!(hVar3 == null || (relativeLayout2 = hVar3.f61959o) == null)) {
                        relativeLayout2.setVisibility(0);
                    }
                    h hVar4 = (h) getMViewBinding();
                    if (hVar4 != null && (relativeLayout = hVar4.f61961q) != null) {
                        relativeLayout.setVisibility(8);
                    }
                }
            }
        } else if (d11 == null || d11.intValue() != 2) {
        } else {
            if (this.coverPath != null) {
                coverClearDialog();
            } else {
                deleteAudio();
            }
        }
    }

    private final void refreshCover(fp.a aVar) {
        String str;
        ImageView imageView;
        Integer num;
        Integer num2;
        Long l11;
        String str2;
        if (aVar.b() != null) {
            if (this.coverPath == null) {
                this.coverPath = new CoverEntity();
            }
            CoverEntity coverEntity = this.coverPath;
            ImageView imageView2 = null;
            if (coverEntity != null) {
                PhotoEntity b11 = aVar.b();
                if (b11 != null) {
                    str2 = b11.getLocalPath();
                } else {
                    str2 = null;
                }
                coverEntity.setUrl(str2);
            }
            CoverEntity coverEntity2 = this.coverPath;
            if (coverEntity2 != null) {
                PhotoEntity b12 = aVar.b();
                if (b12 != null) {
                    l11 = Long.valueOf(b12.getImageSize());
                } else {
                    l11 = null;
                }
                coverEntity2.setSize(l11);
            }
            CoverEntity coverEntity3 = this.coverPath;
            if (coverEntity3 != null) {
                PhotoEntity b13 = aVar.b();
                if (b13 != null) {
                    num2 = Integer.valueOf(b13.getWidth());
                } else {
                    num2 = null;
                }
                coverEntity3.setWidth(num2);
            }
            CoverEntity coverEntity4 = this.coverPath;
            if (coverEntity4 != null) {
                PhotoEntity b14 = aVar.b();
                if (b14 != null) {
                    num = Integer.valueOf(b14.getHeight());
                } else {
                    num = null;
                }
                coverEntity4.setHeight(num);
            }
            h hVar = (h) getMViewBinding();
            if (!(hVar == null || (imageView = hVar.f61951g) == null)) {
                imageView.setVisibility(0);
            }
            f.a aVar2 = ej.f.f61182a;
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            f.b m11 = aVar2.m(requireContext);
            PhotoEntity b15 = aVar.b();
            if (b15 != null) {
                str = b15.getLocalPath();
            } else {
                str = null;
            }
            f.b i11 = m11.g(str).i(com.transsion.publish.R$color.color_ff999999);
            h hVar2 = (h) getMViewBinding();
            if (hVar2 != null) {
                imageView2 = hVar2.f61951g;
            }
            Intrinsics.e(imageView2);
            i11.d(imageView2);
        }
    }

    private final void refreshGroup(fp.a aVar) {
        GroupBean groupBean2;
        GroupBean groupBean3;
        this.groupBean = aVar.c();
        Integer d11 = aVar.d();
        String str = null;
        if (d11 != null && d11.intValue() == 1) {
            GroupBean c11 = aVar.c();
            if (c11 != null) {
                setGroup(c11);
            }
        } else if (d11 != null && d11.intValue() == 2) {
            fp.a aVar2 = this.operationMenu;
            if (aVar2 != null) {
                if (aVar2 != null) {
                    groupBean2 = aVar2.c();
                } else {
                    groupBean2 = null;
                }
                if (groupBean2 != null) {
                    r rVar = this.managerAdapter;
                    if (rVar != null) {
                        fp.a aVar3 = this.operationMenu;
                        if (aVar3 != null) {
                            groupBean3 = aVar3.c();
                        } else {
                            groupBean3 = null;
                        }
                        Intrinsics.e(groupBean3);
                        rVar.I(groupBean3);
                    }
                    this.operationMenu = null;
                }
            }
            this.groupBean = null;
        }
        HashMap hashMap = new HashMap();
        GroupBean groupBean4 = this.groupBean;
        if (groupBean4 != null) {
            str = groupBean4.getGroupId();
        }
        hashMap.put("group_id", String.valueOf(str));
        i.f61672a.p(getPageName(), hashMap);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0098, code lost:
        if (r3 != false) goto L_0x00bd;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void refreshImage(fp.a r5) {
        /*
            r4 = this;
            java.lang.Integer r0 = r5.d()
            r1 = 9
            r2 = 0
            r3 = 1
            if (r0 != 0) goto L_0x000b
            goto L_0x0045
        L_0x000b:
            int r0 = r0.intValue()
            if (r0 != r3) goto L_0x0045
            com.transsion.publish.adapter.g r0 = r4.imageAdapter
            if (r0 == 0) goto L_0x001f
            java.util.List r0 = r0.l()
            if (r0 == 0) goto L_0x001f
            int r2 = r0.size()
        L_0x001f:
            if (r2 >= r1) goto L_0x00cc
            com.transsion.publish.adapter.g r0 = r4.imageAdapter
            if (r0 == 0) goto L_0x003c
            java.util.List r1 = r5.h()
            if (r1 != 0) goto L_0x0030
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L_0x0030:
            java.util.List r0 = r0.l()
            java.util.Collection r0 = (java.util.Collection) r0
            r1.addAll(r0)
            r5.r(r1)
        L_0x003c:
            java.util.List r5 = r5.h()
            r4.selectPhotosDispose(r5)
            goto L_0x00cc
        L_0x0045:
            java.lang.Integer r5 = r5.d()
            if (r5 != 0) goto L_0x004d
            goto L_0x00cc
        L_0x004d:
            int r5 = r5.intValue()
            r0 = 2
            if (r5 != r0) goto L_0x00cc
            com.transsion.publish.adapter.g r5 = r4.imageAdapter
            if (r5 == 0) goto L_0x0066
            java.util.List r5 = r5.l()
            if (r5 == 0) goto L_0x0066
            int r5 = r5.size()
            if (r5 != 0) goto L_0x0066
            r5 = r3
            goto L_0x0067
        L_0x0066:
            r5 = r2
        L_0x0067:
            if (r5 != 0) goto L_0x00bd
            com.transsion.publish.adapter.g r5 = r4.imageAdapter
            if (r5 == 0) goto L_0x007b
            java.util.List r5 = r5.l()
            if (r5 == 0) goto L_0x007b
            int r5 = r5.size()
            if (r5 != r3) goto L_0x007b
            r5 = r3
            goto L_0x007c
        L_0x007b:
            r5 = r2
        L_0x007c:
            if (r5 == 0) goto L_0x009b
            com.transsion.publish.adapter.g r5 = r4.imageAdapter
            if (r5 == 0) goto L_0x0097
            java.util.List r5 = r5.l()
            if (r5 == 0) goto L_0x0097
            java.lang.Object r5 = r5.get(r2)
            com.transsion.publish.api.PhotoEntity r5 = (com.transsion.publish.api.PhotoEntity) r5
            if (r5 == 0) goto L_0x0097
            boolean r5 = r5.isAdd()
            if (r5 != r3) goto L_0x0097
            goto L_0x0098
        L_0x0097:
            r3 = r2
        L_0x0098:
            if (r3 == 0) goto L_0x009b
            goto L_0x00bd
        L_0x009b:
            com.transsion.publish.adapter.g r5 = r4.imageAdapter
            if (r5 == 0) goto L_0x00aa
            java.util.List r5 = r5.l()
            if (r5 == 0) goto L_0x00aa
            int r5 = r5.size()
            goto L_0x00ab
        L_0x00aa:
            r5 = r2
        L_0x00ab:
            if (r5 >= r1) goto L_0x00cc
            g4.a r5 = r4.getMViewBinding()
            hp.h r5 = (hp.h) r5
            if (r5 == 0) goto L_0x00cc
            com.transsion.publish.view.operation.OperationBarView r5 = r5.f61957m
            if (r5 == 0) goto L_0x00cc
            r5.selectItem(r2)
            goto L_0x00cc
        L_0x00bd:
            g4.a r5 = r4.getMViewBinding()
            hp.h r5 = (hp.h) r5
            if (r5 == 0) goto L_0x00cc
            com.transsion.publish.view.operation.OperationBarView r5 = r5.f61957m
            if (r5 == 0) goto L_0x00cc
            r5.resetItem()
        L_0x00cc:
            androidx.fragment.app.FragmentActivity r5 = r4.getActivity()
            java.lang.String r0 = "null cannot be cast to non-null type com.transsion.publish.ui.FilmReviewActivity"
            kotlin.jvm.internal.Intrinsics.f(r5, r0)
            com.transsion.publish.ui.FilmReviewActivity r5 = (com.transsion.publish.ui.FilmReviewActivity) r5
            boolean r0 = r4.isPostEnable()
            r5.m0(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.publish.ui.FilmReviewFragment.refreshImage(fp.a):void");
    }

    private final void refreshLink(fp.a aVar) {
        h hVar;
        OperationBarView operationBarView;
        String str;
        String str2;
        OperationBarView operationBarView2;
        Integer d11 = aVar.d();
        if (d11 != null && d11.intValue() == 1) {
            if (aVar.f() != null) {
                h hVar2 = (h) getMViewBinding();
                if (!(hVar2 == null || (operationBarView2 = hVar2.f61957m) == null)) {
                    operationBarView2.selectItem(4);
                }
                initManagerAdapter();
                r rVar = this.managerAdapter;
                if (rVar != null) {
                    rVar.J(aVar.f());
                }
                LinkEntity f11 = aVar.f();
                String str3 = null;
                if (f11 != null) {
                    str = f11.getUrl();
                } else {
                    str = null;
                }
                if (f11 != null) {
                    str2 = f11.getTitle();
                } else {
                    str2 = null;
                }
                if (f11 != null) {
                    str3 = f11.getCover();
                }
                this.linkEntity = new MediaLinkEntity(str, str2, str3);
                LinkEntity f12 = aVar.f();
                if (f12 != null && f12.getLoading()) {
                    com.tn.lib.widget.toast.core.h.f33286a.k(R$string.postint_state_added);
                }
            }
        } else if (d11 != null && d11.intValue() == 2 && (hVar = (h) getMViewBinding()) != null && (operationBarView = hVar.f61957m) != null) {
            operationBarView.resetItem(true);
        }
    }

    private final void refreshLocation(fp.a aVar) {
        OperationBarView operationBarView;
        this.locationBean = aVar.g();
        Integer d11 = aVar.d();
        if (d11 != null && d11.intValue() == 1) {
            if (aVar.g() != null) {
                h hVar = (h) getMViewBinding();
                if (!(hVar == null || (operationBarView = hVar.f61957m) == null)) {
                    operationBarView.selectItem(8);
                }
                initManagerAdapter();
                LocationPlace g11 = aVar.g();
                if (g11 != null) {
                    g11.setType(8);
                }
                r rVar = this.managerAdapter;
                if (rVar != null) {
                    rVar.J(aVar.g());
                }
            }
        } else if (d11 != null && d11.intValue() == 2) {
            deleteLocation();
        }
    }

    private final void refreshVideo(fp.a aVar) {
        OperationBarView operationBarView;
        long j11;
        int i11;
        ImageView imageView;
        List l11;
        OperationBarView operationBarView2;
        Integer d11 = aVar.d();
        if (d11 != null && d11.intValue() == 1) {
            if (aVar.j() != null) {
                VsMediaInfo j12 = aVar.j();
                if (j12 != null) {
                    j11 = j12.getVideoDuration();
                } else {
                    j11 = 0;
                }
                if (j11 > 600000) {
                    com.tn.lib.widget.toast.core.h.f33286a.l(getString(R$string.publish_video_limit));
                    return;
                }
                initVideoAdapter();
                ArrayList arrayList = new ArrayList();
                VsMediaInfo j13 = aVar.j();
                Intrinsics.e(j13);
                arrayList.add(j13);
                v vVar = this.videoAdapter;
                if (vVar != null) {
                    vVar.setData(arrayList);
                }
                h hVar = (h) getMViewBinding();
                if (!(hVar == null || (operationBarView2 = hVar.f61957m) == null)) {
                    operationBarView2.selectItem(1);
                }
                v vVar2 = this.videoAdapter;
                if (vVar2 == null || (l11 = vVar2.l()) == null) {
                    i11 = 0;
                } else {
                    i11 = l11.size();
                }
                if (i11 >= 1 && (imageView = this.videoIcon) != null) {
                    imageView.postDelayed(new p(this), 200);
                }
            } else {
                return;
            }
        } else if (d11 != null && d11.intValue() == 2) {
            this.coverPath = null;
            v vVar3 = this.videoAdapter;
            if (vVar3 != null) {
                vVar3.t();
            }
            h hVar2 = (h) getMViewBinding();
            if (!(hVar2 == null || (operationBarView = hVar2.f61957m) == null)) {
                operationBarView.resetItem();
            }
        }
        FragmentActivity activity = getActivity();
        Intrinsics.f(activity, "null cannot be cast to non-null type com.transsion.publish.ui.FilmReviewActivity");
        ((FilmReviewActivity) activity).m0(isPostEnable());
    }

    /* access modifiers changed from: private */
    public static final void refreshVideo$lambda$27(FilmReviewFragment filmReviewFragment) {
        ImageView imageView = filmReviewFragment.videoIcon;
        if (imageView != null) {
            imageView.setImageResource(R$drawable.icon_post_video_unable);
        }
    }

    private final void refreshWork(fp.a aVar) {
        g gVar;
        v vVar;
        h hVar;
        OperationBarView operationBarView;
        String str;
        this.mSubject = aVar.i();
        Integer d11 = aVar.d();
        if (d11 != null && d11.intValue() == 1) {
            Subject i11 = aVar.i();
            if (i11 != null) {
                setSubject(i11);
            }
            HashMap hashMap = new HashMap();
            Subject i12 = aVar.i();
            if (i12 == null || (str = i12.getSubjectId()) == null) {
                str = "";
            }
            hashMap.put("subject_id", str);
            i.f61672a.p(getPageName(), hashMap);
        } else if (d11 != null && d11.intValue() == 2 && (gVar = this.imageAdapter) != null && gVar.n() && (vVar = this.videoAdapter) != null && vVar.n() && (hVar = (h) getMViewBinding()) != null && (operationBarView = hVar.f61957m) != null) {
            operationBarView.resetItem();
        }
    }

    private final void requestCurrentLocation() {
        IRoomApi mRoomApi;
        FragmentActivity activity = getActivity();
        if (activity != null && ye.c.f50041a.f(activity, "android.permission.ACCESS_FINE_LOCATION") && (mRoomApi = getMRoomApi()) != null) {
            mRoomApi.b(activity, new z(this));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit requestCurrentLocation$lambda$15(FilmReviewFragment filmReviewFragment, LocationPlace locationPlace) {
        String str;
        if (locationPlace != null) {
            str = locationPlace.getName();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            return Unit.f74408a;
        }
        filmReviewFragment.setLocation(locationPlace);
        return Unit.f74408a;
    }

    private final void selectPhotosDispose(List<PhotoEntity> list) {
        OperationBarView operationBarView;
        int i11;
        Integer num;
        ImageView imageView;
        List l11;
        OperationBarView operationBarView2;
        g gVar;
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            g gVar2 = this.imageAdapter;
            if (gVar2 == null) {
                initImageAdapter();
                return;
            }
            if (gVar2 != null) {
                gVar2.u();
            }
            h hVar = (h) getMViewBinding();
            if (hVar != null && (operationBarView = hVar.f61957m) != null) {
                operationBarView.resetItem();
                return;
            }
            return;
        }
        initImageAdapter();
        g gVar3 = this.imageAdapter;
        if (gVar3 != null) {
            if (list == null) {
                list = new ArrayList<>();
            }
            gVar3.setData(list);
        }
        g gVar4 = this.imageAdapter;
        if (gVar4 != null) {
            i11 = gVar4.getItemCount();
        } else {
            i11 = 0;
        }
        if (i11 < 9 && (gVar = this.imageAdapter) != null) {
            gVar.addData(getAddImageEntity());
        }
        h hVar2 = (h) getMViewBinding();
        if (!(hVar2 == null || (operationBarView2 = hVar2.f61957m) == null)) {
            operationBarView2.selectItem(0);
        }
        g gVar5 = this.imageAdapter;
        if (gVar5 == null || (l11 = gVar5.l()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(l11.size());
        }
        Intrinsics.e(num);
        if (num.intValue() >= 9 && (imageView = this.imageIcon) != null) {
            imageView.postDelayed(new u(this), 200);
        }
    }

    /* access modifiers changed from: private */
    public static final void selectPhotosDispose$lambda$26(FilmReviewFragment filmReviewFragment) {
        ImageView imageView = filmReviewFragment.imageIcon;
        if (imageView != null) {
            imageView.setImageResource(R$drawable.icon_post_select_image_unable);
        }
    }

    private final void setGroup(GroupBean groupBean2) {
        if (groupBean2 != null) {
            initManagerAdapter();
            groupBean2.setType(6);
            r rVar = this.managerAdapter;
            if (rVar != null) {
                rVar.J(groupBean2);
            }
        }
    }

    private final void setLocation(LocationPlace locationPlace) {
        this.locationBean = locationPlace;
        this.curLocationBean = locationPlace;
        initManagerAdapter();
        if (locationPlace != null) {
            locationPlace.setType(8);
        }
        r rVar = this.managerAdapter;
        if (rVar != null) {
            rVar.J(locationPlace);
        }
    }

    private final void setStarTips(int i11) {
        TextView textView;
        h hVar = (h) getMViewBinding();
        if (hVar != null && (textView = hVar.f61966v) != null) {
            textView.setText(i11);
        }
    }

    private final void setSubject(Subject subject) {
        if (subject != null) {
            initManagerAdapter();
            subject.setType(3);
            if (this.sourceType == 1) {
                subject.setCorrelation(true);
            }
            r rVar = this.managerAdapter;
            if (rVar != null) {
                rVar.J(subject);
            }
        }
    }

    private final void showActivityTips() {
        BubbleTextView bubbleTextView;
        h hVar = (h) getMViewBinding();
        if (hVar != null && (bubbleTextView = hVar.f61946b) != null) {
            bubbleTextView.postDelayed(new r(this), 800);
        }
    }

    /* access modifiers changed from: private */
    public static final void showActivityTips$lambda$14(FilmReviewFragment filmReviewFragment) {
        OperationBarView operationBarView;
        RecyclerView rv2;
        if (filmReviewFragment.isMoreThanADay(System.currentTimeMillis(), com.transsion.baselib.report.launch.b.f1681a.b().getLong("publish_show_guide_time", 0))) {
            if (filmReviewFragment.groupBean != null || filmReviewFragment.mSubject != null || filmReviewFragment.locationBean == null) {
                if (filmReviewFragment.mSubject != null || filmReviewFragment.locationBean == null) {
                    d dVar = new d(filmReviewFragment);
                    h hVar = (h) filmReviewFragment.getMViewBinding();
                    if (hVar != null && (operationBarView = hVar.f61957m) != null && (rv2 = operationBarView.getRv()) != null) {
                        rv2.post(new m(filmReviewFragment, dVar));
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void showActivityTips$lambda$14$lambda$13(FilmReviewFragment filmReviewFragment, d dVar) {
        float f11;
        View view;
        BubbleTextView bubbleTextView;
        OperationBarView operationBarView;
        RecyclerView rv2;
        if (filmReviewFragment.isAdded() && !filmReviewFragment.isDetached() && !filmReviewFragment.isRemoving()) {
            String string = filmReviewFragment.getString(R$string.publish_tip_text);
            Intrinsics.g(string, "getString(...)");
            GroupBean groupBean2 = filmReviewFragment.groupBean;
            int i11 = 3;
            if (groupBean2 == null && filmReviewFragment.mSubject == null) {
                string = filmReviewFragment.getString(R$string.publish_tip_text);
                Intrinsics.g(string, "getString(...)");
                f11 = 30.0f;
            } else {
                if (filmReviewFragment.mSubject == null) {
                    string = filmReviewFragment.getString(R$string.publish_tip_text_no_subject);
                    Intrinsics.g(string, "getString(...)");
                } else if (groupBean2 == null) {
                    string = filmReviewFragment.getString(R$string.publish_tip_text_no_group);
                    Intrinsics.g(string, "getString(...)");
                    i11 = 2;
                } else {
                    f11 = 0.0f;
                    i11 = 0;
                }
                f11 = 6.0f;
            }
            h hVar = (h) filmReviewFragment.getMViewBinding();
            if (hVar == null || (operationBarView = hVar.f61957m) == null || (rv2 = operationBarView.getRv()) == null) {
                view = null;
            } else {
                view = rv2.getChildAt(i11);
            }
            int[] iArr = new int[2];
            if (view != null) {
                view.getLocationOnScreen(iArr);
            }
            h hVar2 = (h) filmReviewFragment.getMViewBinding();
            if (hVar2 != null && (bubbleTextView = hVar2.f61946b) != null) {
                dVar.start();
                bubbleTextView.setVisibility(0);
                com.transsion.baselib.report.launch.b.f1681a.b().putLong("publish_show_guide_time", System.currentTimeMillis());
                bubbleTextView.setText(string);
                int i12 = iArr[0];
                oh.h hVar3 = oh.h.f34729a;
                Context context = bubbleTextView.getContext();
                Intrinsics.g(context, "getContext(...)");
                bubbleTextView.setArrowPosition((float) (i12 + hVar3.a(context, f11)));
            }
        }
    }

    private final void showLinkEditInputDialog(Context context) {
        RelativeLayout relativeLayout;
        clickTrace("url");
        b.a aVar = new b.a(context);
        h hVar = (h) getMViewBinding();
        if (hVar != null) {
            relativeLayout = hVar.f61960p;
        } else {
            relativeLayout = null;
        }
        ip.b a11 = aVar.a(this, relativeLayout);
        a11.show();
        a11.setCancelable(true);
        a11.setCanceledOnTouchOutside(true);
    }

    /* access modifiers changed from: private */
    public static final void startLink$lambda$32(FilmReviewFragment filmReviewFragment) {
        filmReviewFragment.completeLoad();
    }

    /* access modifiers changed from: private */
    public static final Unit startLocation$lambda$33(Context context, FilmReviewFragment filmReviewFragment, boolean z10) {
        if (z10) {
            Intent intent = new Intent(context, SelectLocationActivity.class);
            LocationPlace locationPlace = filmReviewFragment.curLocationBean;
            if (locationPlace != null) {
                intent.putExtra("location_data", locationPlace);
            }
            intent.setFlags(ASTNode.DEOP);
            context.startActivity(intent);
        }
        return Unit.f74408a;
    }

    private final void userGrade() {
        CharSequence charSequence;
        r rVar;
        g gVar;
        v vVar;
        RatingBar ratingBar;
        EditText editText;
        Editable text;
        this.publishType = 2;
        h hVar = (h) getMViewBinding();
        Float f11 = null;
        if (hVar == null || (editText = hVar.f61947c) == null || (text = editText.getText()) == null) {
            charSequence = null;
        } else {
            charSequence = StringsKt.n1(text);
        }
        if (TextUtils.isEmpty(charSequence) && (rVar = this.managerAdapter) != null && rVar.B() && (((gVar = this.imageAdapter) == null || (gVar != null && gVar.n())) && ((vVar = this.videoAdapter) == null || (vVar != null && vVar.n())))) {
            h hVar2 = (h) getMViewBinding();
            if (!(hVar2 == null || (ratingBar = hVar2.f61958n) == null)) {
                f11 = Float.valueOf(ratingBar.getRating());
            }
            Intrinsics.e(f11);
            if (f11.floatValue() > 0.0f && this.coverPath == null) {
                postService(buildRequest(), 2);
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
            }
        }
        if (checkLogin()) {
            postService(buildRequest(), 2);
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
        }
    }

    private final void userPost() {
        this.publishType = 1;
        if (checkLogin()) {
            postService(buildRequest(), 1);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    public final void checkPost() {
        String w11;
        if (!m.f34545a.e()) {
            com.tn.lib.widget.toast.core.h.f33286a.k(com.transsion.baseui.R$string.base_network_fail);
            return;
        }
        clickPostTrace();
        KeyboardUtils.d(requireActivity());
        r rVar = this.managerAdapter;
        if (!(rVar == null || (w11 = rVar.w()) == null)) {
            ty.b.f77254a.a().i(1, w11);
        }
        int i11 = this.sourceType;
        if (i11 == 1) {
            userGrade();
        } else if (i11 == 2) {
            userPost();
        }
    }

    public final void closeAffirm() {
        CharSequence charSequence;
        boolean z10;
        boolean z11;
        EditText editText;
        Editable text;
        h hVar = (h) getMViewBinding();
        if (hVar == null || (editText = hVar.f61947c) == null || (text = editText.getText()) == null) {
            charSequence = null;
        } else {
            charSequence = StringsKt.n1(text);
        }
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        r rVar = this.managerAdapter;
        boolean z12 = true;
        if (rVar == null || rVar.A()) {
            z10 = false;
        } else {
            z10 = true;
        }
        g gVar = this.imageAdapter;
        if (gVar == null || gVar.n()) {
            z11 = false;
        } else {
            z11 = true;
        }
        v vVar = this.videoAdapter;
        if (vVar == null || vVar.n()) {
            z12 = false;
        }
        if (!isEmpty || z10 || z11 || z12) {
            backSaveDialog();
            return;
        }
        KeyboardUtils.d(requireActivity());
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public void completeLoad() {
        h hVar;
        OperationBarView operationBarView;
        OperationBarView operationBarView2;
        h hVar2 = (h) getMViewBinding();
        if ((hVar2 == null || (operationBarView2 = hVar2.f61957m) == null || operationBarView2.getVisibility() != 0) && (hVar = (h) getMViewBinding()) != null && (operationBarView = hVar.f61957m) != null) {
            jg.c.k(operationBarView);
        }
    }

    public void initView(View view, Bundle bundle) {
        Typeface typeface;
        ObservableScrollView observableScrollView;
        EditText editText;
        EditText editText2;
        EditText editText3;
        EditText editText4;
        EditText editText5;
        EditText editText6;
        EditText editText7;
        OperationBarView operationBarView;
        OperationBarView operationBarView2;
        RelativeLayout relativeLayout;
        RatingBar ratingBar;
        TextView textView;
        RatingBar ratingBar2;
        RelativeLayout relativeLayout2;
        RelativeLayout relativeLayout3;
        RatingBar ratingBar3;
        TextView textView2;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        int i11 = this.sourceType;
        if (i11 == 1) {
            h hVar = (h) getMViewBinding();
            if (!(hVar == null || (ratingBar2 = hVar.f61958n) == null)) {
                ratingBar2.setOnRatingBarChangeListener(new a0(this));
            }
            h hVar2 = (h) getMViewBinding();
            if (!(hVar2 == null || (textView = hVar2.f61965u) == null)) {
                textView.setVisibility(0);
            }
            h hVar3 = (h) getMViewBinding();
            if (!(hVar3 == null || (ratingBar = hVar3.f61958n) == null)) {
                ratingBar.setVisibility(0);
            }
            h hVar4 = (h) getMViewBinding();
            if (!(hVar4 == null || (relativeLayout = hVar4.f61961q) == null)) {
                relativeLayout.setVisibility(0);
            }
        } else if (i11 == 2) {
            h hVar5 = (h) getMViewBinding();
            if (!(hVar5 == null || (textView2 = hVar5.f61965u) == null)) {
                textView2.setVisibility(8);
            }
            h hVar6 = (h) getMViewBinding();
            if (!(hVar6 == null || (ratingBar3 = hVar6.f61958n) == null)) {
                ratingBar3.setVisibility(8);
            }
            h hVar7 = (h) getMViewBinding();
            if (!(hVar7 == null || (relativeLayout3 = hVar7.f61961q) == null)) {
                relativeLayout3.setVisibility(8);
            }
            h hVar8 = (h) getMViewBinding();
            if (!(hVar8 == null || (relativeLayout2 = hVar8.f61959o) == null)) {
                relativeLayout2.setOnClickListener(new b0(this));
            }
        }
        h hVar9 = (h) getMViewBinding();
        if (!(hVar9 == null || (operationBarView2 = hVar9.f61957m) == null)) {
            operationBarView2.setClickListener(this);
        }
        h hVar10 = (h) getMViewBinding();
        if (!(hVar10 == null || (operationBarView = hVar10.f61957m) == null)) {
            operationBarView.init(this.sourceType, this.groupBean, this.mSubject);
        }
        this.loginLaunch = registerForActivityResult(new j(), new c0(this));
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        h hVar11 = (h) getMViewBinding();
        Typeface typeface2 = null;
        if (hVar11 == null || (editText7 = hVar11.f61948d) == null) {
            typeface = null;
        } else {
            typeface = editText7.getTypeface();
        }
        objectRef.element = Typeface.create(typeface, 1);
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        h hVar12 = (h) getMViewBinding();
        if (!(hVar12 == null || (editText6 = hVar12.f61948d) == null)) {
            typeface2 = editText6.getTypeface();
        }
        objectRef2.element = Typeface.create(typeface2, 0);
        h hVar13 = (h) getMViewBinding();
        if (!(hVar13 == null || (editText5 = hVar13.f61948d) == null)) {
            editText5.addTextChangedListener(new b(this, objectRef, objectRef2));
        }
        h hVar14 = (h) getMViewBinding();
        if (!(hVar14 == null || (editText4 = hVar14.f61948d) == null)) {
            editText4.setOnFocusChangeListener(new d0(this));
        }
        h hVar15 = (h) getMViewBinding();
        if (!(hVar15 == null || (editText3 = hVar15.f61947c) == null)) {
            editText3.addTextChangedListener(new c(this));
        }
        h hVar16 = (h) getMViewBinding();
        if (!(hVar16 == null || (editText2 = hVar16.f61947c) == null)) {
            editText2.setOnFocusChangeListener(new i(this));
        }
        h hVar17 = (h) getMViewBinding();
        if (!(hVar17 == null || (editText = hVar17.f61947c) == null)) {
            editText.postDelayed(this.mRunnable, 500);
        }
        h hVar18 = (h) getMViewBinding();
        if (!(hVar18 == null || (observableScrollView = hVar18.f61964t) == null)) {
            observableScrollView.setScrollListener(new j());
        }
        requestCurrentLocation();
        showActivityTips();
        getVideoIconView();
        getImageIconView();
    }

    public final boolean isPostEnable() {
        v vVar;
        h hVar;
        EditText editText;
        Editable text;
        g gVar = this.imageAdapter;
        if ((gVar == null || gVar.n()) && (((vVar = this.videoAdapter) == null || vVar.n()) && ((hVar = (h) getMViewBinding()) == null || (editText = hVar.f61947c) == null || (text = editText.getText()) == null || text.length() == 0))) {
            return false;
        }
        return true;
    }

    public hj.b newLogViewConfig() {
        return new hj.b(PAGE_NAME, false, 2, (DefaultConstructorMarker) null);
    }

    public void onDestroy() {
        super.onDestroy();
        r rVar = this.managerAdapter;
        if (rVar != null) {
            rVar.u();
        }
        MMKV I = MMKV.I("kv_link_record");
        Intrinsics.g(I, "mmkvWithID(...)");
        I.putString("link", "");
        a.C0299a.f(lg.a.f27369a, this.TAG, "FilmReviewFragment onDestroy", false, 4, (Object) null);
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

    public void onRightButtonClick(TRDialog tRDialog) {
        FragmentActivity activity;
        Intrinsics.h(tRDialog, "dialog");
        String tag = tRDialog.getTag();
        if (tag != null) {
            int hashCode = tag.hashCode();
            if (hashCode != -1257717947) {
                if (hashCode == 1335127509 && tag.equals("back_save") && (activity = getActivity()) != null) {
                    activity.finish();
                }
            } else if (tag.equals("clear_cover")) {
                deleteAudio();
            }
        }
    }

    public void onStop() {
        super.onStop();
        r rVar = this.managerAdapter;
        if (rVar != null) {
            rVar.H();
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Integer num;
        Integer num2;
        Serializable serializable;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Bundle arguments = getArguments();
        Serializable serializable2 = null;
        if (arguments != null) {
            num = Integer.valueOf(arguments.getInt("sourceType", 2));
        } else {
            num = null;
        }
        Intrinsics.e(num);
        this.sourceType = num.intValue();
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            num2 = Integer.valueOf(arguments2.getInt("sourceMode", 0));
        } else {
            num2 = null;
        }
        Intrinsics.e(num2);
        this.sourceMode = num2.intValue();
        Bundle arguments3 = getArguments();
        if (arguments3 != null && arguments3.containsKey("subject")) {
            Bundle arguments4 = getArguments();
            if (arguments4 != null) {
                serializable = arguments4.getSerializable("subject");
            } else {
                serializable = null;
            }
            if (serializable != null && (serializable instanceof Subject)) {
                this.mSubject = (Subject) serializable;
            }
        }
        Bundle arguments5 = getArguments();
        if (arguments5 != null && arguments5.containsKey("group")) {
            Bundle arguments6 = getArguments();
            if (arguments6 != null) {
                serializable2 = arguments6.getSerializable("group");
            }
            if (serializable2 != null && (serializable2 instanceof GroupBean)) {
                this.groupBean = (GroupBean) serializable2;
            }
        }
        super.onViewCreated(view, bundle);
        initViewModel();
        initRegisterMediaSelector();
        this.showTime = System.currentTimeMillis();
        a.C0299a.f(lg.a.f27369a, this.TAG, "FilmReviewFragment onViewCreated", false, 4, (Object) null);
    }

    public void put(Context context) {
        EditText editText;
        Intrinsics.h(context, "context");
        h hVar = (h) getMViewBinding();
        if (hVar != null && (editText = hVar.f61947c) != null) {
            KeyboardUtils.e(editText);
        }
    }

    public void startAudio(Context context) {
        Intrinsics.h(context, "context");
        clickTrace(MimeTypes.BASE_TYPE_AUDIO);
        SelectMusicActivity.f59413k.a(context);
    }

    public void startGroup(Context context) {
        Intrinsics.h(context, "context");
        openRoomList();
    }

    public void startLink(Context context) {
        OperationVerticalBarView operationVerticalBarView;
        EditText editText;
        OperationBarView operationBarView;
        Intrinsics.h(context, "context");
        h hVar = (h) getMViewBinding();
        if (hVar == null || (operationVerticalBarView = hVar.f61956l) == null || operationVerticalBarView.getVisibility() != 0) {
            showLinkEditInputDialog(context);
            return;
        }
        h hVar2 = (h) getMViewBinding();
        if (!(hVar2 == null || (operationBarView = hVar2.f61957m) == null)) {
            jg.c.g(operationBarView);
        }
        hideOpertaionDialog();
        showLinkEditInputDialog(context);
        h hVar3 = (h) getMViewBinding();
        if (hVar3 != null && (editText = hVar3.f61947c) != null) {
            editText.postDelayed(new y(this), 2000);
        }
    }

    public void startLocation(Context context) {
        Intrinsics.h(context, "context");
        FragmentActivity activity = getActivity();
        if (activity == null || !isAdded() || isDetached() || isRemoving()) {
            return;
        }
        if (ye.c.f50041a.f(activity, "android.permission.ACCESS_FINE_LOCATION")) {
            Intent intent = new Intent(context, SelectLocationActivity.class);
            LocationPlace locationPlace = this.curLocationBean;
            if (locationPlace != null) {
                intent.putExtra("location_data", locationPlace);
            }
            intent.setFlags(ASTNode.DEOP);
            context.startActivity(intent);
            return;
        }
        IRoomApi mRoomApi = getMRoomApi();
        if (mRoomApi != null) {
            mRoomApi.a(activity, true, new q(context, this));
        }
    }

    public void startPhoto(Context context) {
        int i11;
        int i12;
        List l11;
        String str;
        List l12;
        Intrinsics.h(context, "context");
        g gVar = this.imageAdapter;
        if (gVar == null || (l12 = gVar.l()) == null) {
            i11 = 0;
        } else {
            i11 = l12.size();
        }
        if (i11 >= 9) {
            FragmentActivity activity = getActivity();
            if (activity == null || (str = activity.getString(R$string.add_img_max_tips)) == null) {
                str = "";
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
            String format = String.format(str, Arrays.copyOf(new Object[]{9}, 1));
            Intrinsics.g(format, "format(...)");
            com.tn.lib.widget.toast.core.h.f33286a.l(format);
            return;
        }
        clickTrace("image");
        SelectImageActivity.a aVar = SelectImageActivity.f59382q;
        g gVar2 = this.imageAdapter;
        if (gVar2 == null || (l11 = gVar2.l()) == null) {
            i12 = 0;
        } else {
            i12 = l11.size();
        }
        aVar.a(context, 0, 9 - i12, new ArrayList());
    }

    public void startVideo(Context context) {
        int i11;
        String str;
        List l11;
        Intrinsics.h(context, "context");
        v vVar = this.videoAdapter;
        if (vVar == null || (l11 = vVar.l()) == null) {
            i11 = 0;
        } else {
            i11 = l11.size();
        }
        if (i11 >= 1) {
            FragmentActivity activity = getActivity();
            if (activity == null || (str = activity.getString(R$string.add_video_max_tips)) == null) {
                str = "";
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
            String format = String.format(str, Arrays.copyOf(new Object[]{1}, 1));
            Intrinsics.g(format, "format(...)");
            com.tn.lib.widget.toast.core.h.f33286a.l(format);
            return;
        }
        clickTrace("vidio");
        if (this.underOS33) {
            Intent intent = new Intent(context, SelectVideoActivity.class);
            intent.setFlags(ASTNode.DEOP);
            startActivity(intent);
            return;
        }
        androidx.activity.result.b bVar = this.videoSelectLauncher;
        if (bVar != null) {
            bVar.a(androidx.activity.result.f.b(g.e.f17860a, 0, false, (g.b) null, 14, (Object) null));
        }
    }

    public void startWork(Context context) {
        Intrinsics.h(context, "context");
        clickTrace("choose a subject");
        yj.b bVar = (yj.b) yj.a.f64358a.a(yj.b.class);
        if (bVar != null) {
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            bVar.e(requireContext);
        }
    }

    public h getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        h c11 = h.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    private final void checkBottomMargin() {
    }

    private final void hideOpertaionDialog() {
    }

    public void lazyLoadData() {
    }

    /* compiled from: source */
    public static final class d extends CountDownTimer {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FilmReviewFragment f59367a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(FilmReviewFragment filmReviewFragment) {
            super(5000, 1000);
            this.f59367a = filmReviewFragment;
        }

        public void onFinish() {
            BubbleTextView bubbleTextView;
            h hVar = (h) this.f59367a.getMViewBinding();
            if (hVar != null && (bubbleTextView = hVar.f61946b) != null) {
                bubbleTextView.setVisibility(8);
            }
        }

        public void onTick(long j11) {
        }
    }

    /* access modifiers changed from: private */
    public static final void initView$lambda$9(int i11) {
    }

    /* compiled from: source */
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FilmReviewFragment f59363a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f59364b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f59365c;

        b(FilmReviewFragment filmReviewFragment, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2) {
            this.f59363a = filmReviewFragment;
            this.f59364b = objectRef;
            this.f59365c = objectRef2;
        }

        public void afterTextChanged(Editable editable) {
            int i11;
            Integer num;
            EditText editText;
            EditText editText2;
            TextView textView;
            TextView textView2;
            TextView textView3;
            EditText editText3;
            EditText editText4;
            EditText editText5;
            EditText editText6;
            if (editable != null) {
                i11 = editable.length();
            } else {
                i11 = 0;
            }
            if (i11 <= 0) {
                this.f59363a.isBold = false;
                h hVar = (h) this.f59363a.getMViewBinding();
                if (!(hVar == null || (editText4 = hVar.f61948d) == null)) {
                    editText4.setTypeface((Typeface) this.f59365c.element, 0);
                }
                h hVar2 = (h) this.f59363a.getMViewBinding();
                if (!(hVar2 == null || (editText3 = hVar2.f61948d) == null)) {
                    editText3.invalidate();
                }
            } else if (!this.f59363a.isBold) {
                h hVar3 = (h) this.f59363a.getMViewBinding();
                if (!(hVar3 == null || (editText6 = hVar3.f61948d) == null)) {
                    editText6.setTypeface((Typeface) this.f59364b.element, 1);
                }
                h hVar4 = (h) this.f59363a.getMViewBinding();
                if (!(hVar4 == null || (editText5 = hVar4.f61948d) == null)) {
                    editText5.invalidate();
                }
                this.f59363a.isBold = true;
            }
            if (i11 < this.f59363a.TITLE_MAX - 20 || i11 > this.f59363a.TITLE_MAX) {
                h hVar5 = (h) this.f59363a.getMViewBinding();
                if (!(hVar5 == null || (textView = hVar5.f61967w) == null)) {
                    textView.setVisibility(8);
                }
            } else {
                h hVar6 = (h) this.f59363a.getMViewBinding();
                if (!(hVar6 == null || (textView3 = hVar6.f61967w) == null)) {
                    textView3.setVisibility(0);
                }
                h hVar7 = (h) this.f59363a.getMViewBinding();
                if (!(hVar7 == null || (textView2 = hVar7.f61967w) == null)) {
                    textView2.setText(String.valueOf(this.f59363a.TITLE_MAX - i11));
                }
            }
            if (i11 > this.f59363a.TITLE_MAX) {
                com.tn.lib.widget.toast.core.h.f33286a.k(R$string.post_title_length_max);
                if (!TextUtils.isEmpty(editable)) {
                    if (editable != null) {
                        num = Integer.valueOf(editable.length());
                    } else {
                        num = null;
                    }
                    Intrinsics.e(num);
                    if (num.intValue() > this.f59363a.TITLE_MAX) {
                        String obj = editable.subSequence(0, this.f59363a.TITLE_MAX).toString();
                        h hVar8 = (h) this.f59363a.getMViewBinding();
                        if (!(hVar8 == null || (editText2 = hVar8.f61948d) == null)) {
                            editText2.setText(obj);
                        }
                        h hVar9 = (h) this.f59363a.getMViewBinding();
                        if (hVar9 != null && (editText = hVar9.f61948d) != null) {
                            editText.setSelection(obj.length());
                        }
                    }
                }
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    /* compiled from: source */
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FilmReviewFragment f59366a;

        c(FilmReviewFragment filmReviewFragment) {
            this.f59366a = filmReviewFragment;
        }

        public void afterTextChanged(Editable editable) {
            Integer num;
            OperationBarView operationBarView;
            Integer num2;
            OperationBarView operationBarView2;
            h hVar;
            EditText editText;
            EditText editText2;
            OperationBarView operationBarView3;
            OperationBarView operationBarView4;
            EditText editText3;
            String str = null;
            if (editable != null) {
                num = Integer.valueOf(editable.length());
            } else {
                num = null;
            }
            h hVar2 = (h) this.f59366a.getMViewBinding();
            if (!(hVar2 == null || (editText3 = hVar2.f61947c) == null)) {
                Linkify.addLinks(editText3, 1);
            }
            int i11 = 0;
            if (num != null) {
                FragmentActivity activity = this.f59366a.getActivity();
                Intrinsics.f(activity, "null cannot be cast to non-null type com.transsion.publish.ui.FilmReviewActivity");
                ((FilmReviewActivity) activity).m0(this.f59366a.isPostEnable());
                if (num.intValue() >= 995) {
                    h hVar3 = (h) this.f59366a.getMViewBinding();
                    if (!(hVar3 == null || (operationBarView4 = hVar3.f61957m) == null)) {
                        operationBarView4.setInputLimitColor(R$color.error_50);
                    }
                } else {
                    h hVar4 = (h) this.f59366a.getMViewBinding();
                    if (!(hVar4 == null || (operationBarView3 = hVar4.f61957m) == null)) {
                        operationBarView3.setInputLimitColor(R$color.white_80);
                    }
                }
                if (num.intValue() >= this.f59366a.DESC_MAX) {
                    if (!TextUtils.isEmpty(editable)) {
                        if (editable != null) {
                            num2 = Integer.valueOf(editable.length());
                        } else {
                            num2 = null;
                        }
                        Intrinsics.e(num2);
                        if (num2.intValue() > this.f59366a.DESC_MAX) {
                            if (editable != null) {
                                str = editable.subSequence(0, this.f59366a.DESC_MAX).toString();
                            }
                            h hVar5 = (h) this.f59366a.getMViewBinding();
                            if (!(hVar5 == null || (editText2 = hVar5.f61947c) == null)) {
                                editText2.setText(str);
                            }
                            if (!(str == null || (hVar = (h) this.f59366a.getMViewBinding()) == null || (editText = hVar.f61947c) == null)) {
                                editText.setSelection(str.length());
                            }
                            h hVar6 = (h) this.f59366a.getMViewBinding();
                            if (hVar6 != null && (operationBarView2 = hVar6.f61957m) != null) {
                                if (str != null) {
                                    i11 = str.length();
                                }
                                operationBarView2.updateInputNum(i11);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            h hVar7 = (h) this.f59366a.getMViewBinding();
            if (hVar7 != null && (operationBarView = hVar7.f61957m) != null) {
                if (num != null) {
                    i11 = num.intValue();
                }
                operationBarView.updateInputNum(i11);
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
