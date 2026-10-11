package com.transsion.baselib.db.download;

import ak.g;
import ak.i;
import android.net.Uri;
import android.os.Environment;
import androidx.annotation.Keep;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.c0;
import com.hisavana.common.interfacz.TAdListener;
import com.hisavana.common.interfacz.TAdditionalListener;
import com.transsion.baselib.db.download.DownloadException;
import com.transsion.player.orplayer.f;
import com.transsion.search.bean.HotRankItem;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lj.i1;
import lj.m0;

@SourceDebugExtension
@Keep
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0003\b¾\u0001\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\bb\b\u0017\u0018\u0000 Ò\u00032\u00020\u00012\u00020\u0002:\u0002Ó\u0003B\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0014\u001a\u00020\b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0010\u0012\b\b\u0002\u0010 \u001a\u00020\u0010\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010%\u001a\u00020\b\u0012\b\b\u0002\u0010&\u001a\u00020\u0010\u0012\b\b\u0002\u0010'\u001a\u00020\u0010\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010*\u001a\u00020\b\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010-\u001a\u00020\b\u0012\b\b\u0002\u0010.\u001a\u00020\u0010\u0012\b\b\u0002\u0010/\u001a\u00020\b\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u00101\u001a\u00020\u0010\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u00105\u001a\u000204\u0012\b\b\u0002\u00106\u001a\u000204\u0012\b\b\u0002\u00107\u001a\u00020\u0010\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010G\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010K\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010L\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010M\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010O\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010P\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010R\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010S\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010T\u001a\u000204\u0012\n\b\u0002\u0010U\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010V\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\bW\u0010XJ\u001a\u0010[\u001a\u0002042\b\u0010Z\u001a\u0004\u0018\u00010YH\u0002¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\u0010H\u0016¢\u0006\u0004\b]\u0010^J\r\u0010_\u001a\u000204¢\u0006\u0004\b_\u0010`J\u0015\u0010b\u001a\u00020a2\u0006\u0010\u0011\u001a\u000204¢\u0006\u0004\bb\u0010cJ\u0017\u0010e\u001a\u00020\u00032\b\b\u0002\u0010d\u001a\u000204¢\u0006\u0004\be\u0010fJ\u0011\u0010g\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\bg\u0010hJ\u0011\u0010i\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\bi\u0010hJ\u0011\u0010j\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\bj\u0010hJ\u0011\u0010k\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\bk\u0010hJ\u0011\u0010l\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\bl\u0010hJ\u0011\u0010m\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\bm\u0010nJ\u0011\u0010o\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\bo\u0010hJ\u0011\u0010p\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\bp\u0010hJ\u0011\u0010q\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\bq\u0010hJ\u0011\u0010r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\br\u0010hJ\u000f\u0010s\u001a\u00020\u0010H\u0016¢\u0006\u0004\bs\u0010^J\u000f\u0010t\u001a\u000204H\u0016¢\u0006\u0004\bt\u0010`J\u0017\u0010v\u001a\u00020a2\u0006\u0010u\u001a\u000204H\u0016¢\u0006\u0004\bv\u0010cR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010w\u001a\u0004\bx\u0010h\"\u0004\by\u0010zR$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010w\u001a\u0004\b{\u0010h\"\u0004\b|\u0010zR$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010w\u001a\u0004\b}\u0010h\"\u0004\b~\u0010zR%\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0013\n\u0004\b\u0007\u0010w\u001a\u0004\b\u0010h\"\u0005\b\u0001\u0010zR(\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\t\u0010\u0001\u001a\u0005\b\u0001\u0010n\"\u0006\b\u0001\u0010\u0001R&\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\n\u0010w\u001a\u0005\b\u0001\u0010h\"\u0005\b\u0001\u0010zR&\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u000b\u0010w\u001a\u0005\b\u0001\u0010h\"\u0005\b\u0001\u0010zR&\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\f\u0010w\u001a\u0005\b\u0001\u0010h\"\u0005\b\u0001\u0010zR(\u0010\r\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\r\u0010\u0001\u001a\u0005\b\u0001\u0010n\"\u0006\b\u0001\u0010\u0001R(\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u000e\u0010\u0001\u001a\u0005\b\u0001\u0010n\"\u0006\b\u0001\u0010\u0001R'\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b\u000f\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R%\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0011\u0010\u0001\u001a\u0005\b\u0001\u0010^\"\u0005\bb\u0010\u0001R&\u0010\u0012\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u0012\u0010\u0001\u001a\u0005\b\u0001\u0010^\"\u0006\b\u0001\u0010\u0001R&\u0010\u0013\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u0013\u0010\u0001\u001a\u0005\b\u0001\u0010^\"\u0006\b\u0001\u0010\u0001R'\u0010\u0014\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b\u0014\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R'\u0010\u0015\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b\u0015\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R%\u0010\u0016\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0016\u0010\u0001\u001a\u0004\b\u0016\u0010^\"\u0006\b\u0001\u0010\u0001R&\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u0017\u0010\u0001\u001a\u0005\b \u0001\u0010^\"\u0006\b¡\u0001\u0010\u0001R&\u0010\u0018\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u0018\u0010\u0001\u001a\u0005\b¢\u0001\u0010^\"\u0006\b£\u0001\u0010\u0001R&\u0010\u0019\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u0019\u0010\u0001\u001a\u0005\b¤\u0001\u0010^\"\u0006\b¥\u0001\u0010\u0001R&\u0010\u001a\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u001a\u0010\u0001\u001a\u0005\b¦\u0001\u0010^\"\u0006\b§\u0001\u0010\u0001R&\u0010\u001b\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u001b\u0010\u0001\u001a\u0005\b¨\u0001\u0010^\"\u0006\b©\u0001\u0010\u0001R&\u0010\u001c\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u001c\u0010\u0001\u001a\u0005\bª\u0001\u0010^\"\u0006\b«\u0001\u0010\u0001R&\u0010\u001d\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u001d\u0010\u0001\u001a\u0005\b¬\u0001\u0010^\"\u0006\b­\u0001\u0010\u0001R&\u0010\u001e\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u001e\u0010\u0001\u001a\u0005\b®\u0001\u0010^\"\u0006\b¯\u0001\u0010\u0001R&\u0010\u001f\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u001f\u0010\u0001\u001a\u0005\b°\u0001\u0010^\"\u0006\b±\u0001\u0010\u0001R&\u0010 \u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b \u0010\u0001\u001a\u0005\b²\u0001\u0010^\"\u0006\b³\u0001\u0010\u0001R&\u0010!\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b!\u0010w\u001a\u0005\b´\u0001\u0010h\"\u0005\bµ\u0001\u0010zR&\u0010\"\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\"\u0010w\u001a\u0005\b¶\u0001\u0010h\"\u0005\b·\u0001\u0010zR&\u0010#\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b#\u0010w\u001a\u0005\b¸\u0001\u0010h\"\u0005\b¹\u0001\u0010zR&\u0010$\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b$\u0010w\u001a\u0005\bº\u0001\u0010h\"\u0005\b»\u0001\u0010zR'\u0010%\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b%\u0010\u0001\u001a\u0006\b¼\u0001\u0010\u0001\"\u0006\b½\u0001\u0010\u0001R&\u0010&\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b&\u0010\u0001\u001a\u0005\b¾\u0001\u0010^\"\u0006\b¿\u0001\u0010\u0001R&\u0010'\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b'\u0010\u0001\u001a\u0005\bÀ\u0001\u0010^\"\u0006\bÁ\u0001\u0010\u0001R&\u0010(\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b(\u0010w\u001a\u0005\bÂ\u0001\u0010h\"\u0005\bÃ\u0001\u0010zR&\u0010)\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b)\u0010w\u001a\u0005\bÄ\u0001\u0010h\"\u0005\bÅ\u0001\u0010zR'\u0010*\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b*\u0010\u0001\u001a\u0006\bÆ\u0001\u0010\u0001\"\u0006\bÇ\u0001\u0010\u0001R&\u0010+\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b+\u0010w\u001a\u0005\bÈ\u0001\u0010h\"\u0005\bÉ\u0001\u0010zR&\u0010,\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b,\u0010w\u001a\u0005\bÊ\u0001\u0010h\"\u0005\bË\u0001\u0010zR'\u0010-\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b-\u0010\u0001\u001a\u0006\bÌ\u0001\u0010\u0001\"\u0006\bÍ\u0001\u0010\u0001R&\u0010.\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b.\u0010\u0001\u001a\u0005\bÎ\u0001\u0010^\"\u0006\bÏ\u0001\u0010\u0001R'\u0010/\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b/\u0010\u0001\u001a\u0006\bÐ\u0001\u0010\u0001\"\u0006\bÑ\u0001\u0010\u0001R&\u00100\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b0\u0010w\u001a\u0005\bÒ\u0001\u0010h\"\u0005\bÓ\u0001\u0010zR&\u00101\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b1\u0010\u0001\u001a\u0005\bÔ\u0001\u0010^\"\u0006\bÕ\u0001\u0010\u0001R&\u00102\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b2\u0010w\u001a\u0005\bÖ\u0001\u0010h\"\u0005\b×\u0001\u0010zR&\u00103\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b3\u0010w\u001a\u0005\bØ\u0001\u0010h\"\u0005\bÙ\u0001\u0010zR$\u00105\u001a\u0002048\u0006@\u0006X\u000e¢\u0006\u0014\n\u0005\b5\u0010Ú\u0001\u001a\u0004\b5\u0010`\"\u0005\bÛ\u0001\u0010cR$\u00106\u001a\u0002048\u0006@\u0006X\u000e¢\u0006\u0014\n\u0005\b6\u0010Ú\u0001\u001a\u0004\b6\u0010`\"\u0005\bÜ\u0001\u0010cR&\u00107\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b7\u0010\u0001\u001a\u0005\bÝ\u0001\u0010^\"\u0006\bÞ\u0001\u0010\u0001R&\u00108\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b8\u0010w\u001a\u0005\bß\u0001\u0010h\"\u0005\bà\u0001\u0010zR)\u00109\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b9\u0010á\u0001\u001a\u0006\bâ\u0001\u0010ã\u0001\"\u0006\bä\u0001\u0010å\u0001R&\u0010:\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b:\u0010w\u001a\u0005\bæ\u0001\u0010h\"\u0005\bç\u0001\u0010zR&\u0010;\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b;\u0010w\u001a\u0005\bè\u0001\u0010h\"\u0005\bé\u0001\u0010zR&\u0010<\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b<\u0010w\u001a\u0005\bê\u0001\u0010h\"\u0005\bë\u0001\u0010zR&\u0010=\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b=\u0010w\u001a\u0005\bì\u0001\u0010h\"\u0005\bí\u0001\u0010zR&\u0010>\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b>\u0010w\u001a\u0005\bî\u0001\u0010h\"\u0005\bï\u0001\u0010zR&\u0010?\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b?\u0010w\u001a\u0005\bð\u0001\u0010h\"\u0005\bñ\u0001\u0010zR)\u0010@\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b@\u0010á\u0001\u001a\u0006\bò\u0001\u0010ã\u0001\"\u0006\bó\u0001\u0010å\u0001R&\u0010A\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\bA\u0010w\u001a\u0005\bô\u0001\u0010h\"\u0005\bõ\u0001\u0010zR&\u0010B\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\bB\u0010w\u001a\u0005\bö\u0001\u0010h\"\u0005\b÷\u0001\u0010zR(\u0010C\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\bC\u0010\u0001\u001a\u0005\bø\u0001\u0010n\"\u0006\bù\u0001\u0010\u0001R(\u0010D\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\bD\u0010\u0001\u001a\u0005\bú\u0001\u0010n\"\u0006\bû\u0001\u0010\u0001R&\u0010E\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\bE\u0010w\u001a\u0005\bü\u0001\u0010h\"\u0005\bý\u0001\u0010zR&\u0010F\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\bF\u0010w\u001a\u0005\bþ\u0001\u0010h\"\u0005\bÿ\u0001\u0010zR&\u0010G\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\bG\u0010w\u001a\u0005\b\u0002\u0010h\"\u0005\b\u0002\u0010zR&\u0010H\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\bH\u0010w\u001a\u0005\b\u0002\u0010h\"\u0005\b\u0002\u0010zR&\u0010I\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\bI\u0010w\u001a\u0005\b\u0002\u0010h\"\u0005\b\u0002\u0010zR)\u0010J\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\bJ\u0010á\u0001\u001a\u0006\b\u0002\u0010ã\u0001\"\u0006\b\u0002\u0010å\u0001R&\u0010K\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\bK\u0010w\u001a\u0005\b\u0002\u0010h\"\u0005\b\u0002\u0010zR)\u0010L\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\bL\u0010á\u0001\u001a\u0006\b\u0002\u0010ã\u0001\"\u0006\b\u0002\u0010å\u0001R)\u0010M\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\bM\u0010á\u0001\u001a\u0006\b\u0002\u0010ã\u0001\"\u0006\b\u0002\u0010å\u0001R)\u0010N\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\bN\u0010á\u0001\u001a\u0006\b\u0002\u0010ã\u0001\"\u0006\b\u0002\u0010å\u0001R)\u0010O\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\bO\u0010á\u0001\u001a\u0006\b\u0002\u0010ã\u0001\"\u0006\b\u0002\u0010å\u0001R&\u0010P\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\bP\u0010w\u001a\u0005\b\u0002\u0010h\"\u0005\b\u0002\u0010zR&\u0010Q\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\bQ\u0010w\u001a\u0005\b\u0002\u0010h\"\u0005\b\u0002\u0010zR&\u0010R\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\bR\u0010w\u001a\u0005\b\u0002\u0010h\"\u0005\b\u0002\u0010zR&\u0010S\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\bS\u0010w\u001a\u0005\b\u0002\u0010h\"\u0005\b\u0002\u0010zR%\u0010T\u001a\u0002048\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\bT\u0010Ú\u0001\u001a\u0005\b\u0002\u0010`\"\u0005\b\u0002\u0010cR&\u0010U\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\bU\u0010w\u001a\u0005\b\u0002\u0010h\"\u0005\b\u0002\u0010zR&\u0010V\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\bV\u0010w\u001a\u0005\b\u0002\u0010h\"\u0005\b\u0002\u0010zR,\u0010¡\u0002\u001a\u0005\u0018\u00010 \u00028\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b¡\u0002\u0010¢\u0002\u001a\u0006\b£\u0002\u0010¤\u0002\"\u0006\b¥\u0002\u0010¦\u0002R,\u0010¨\u0002\u001a\u0005\u0018\u00010§\u00028\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b¨\u0002\u0010©\u0002\u001a\u0006\bª\u0002\u0010«\u0002\"\u0006\b¬\u0002\u0010­\u0002R1\u0010°\u0002\u001a\n\u0012\u0005\u0012\u00030¯\u00020®\u00028\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b°\u0002\u0010±\u0002\u001a\u0006\b²\u0002\u0010³\u0002\"\u0006\b´\u0002\u0010µ\u0002R,\u0010·\u0002\u001a\u0005\u0018\u00010¶\u00028\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b·\u0002\u0010¸\u0002\u001a\u0006\b¹\u0002\u0010º\u0002\"\u0006\b»\u0002\u0010¼\u0002R'\u0010½\u0002\u001a\u0002048\u0006@\u0006X\u000e¢\u0006\u0016\n\u0006\b½\u0002\u0010Ú\u0001\u001a\u0005\b½\u0002\u0010`\"\u0005\b¾\u0002\u0010cR(\u0010¿\u0002\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0017\n\u0006\b¿\u0002\u0010\u0001\u001a\u0005\bÀ\u0002\u0010^\"\u0006\bÁ\u0002\u0010\u0001R'\u0010Â\u0002\u001a\u0002048\u0006@\u0006X\u000e¢\u0006\u0016\n\u0006\bÂ\u0002\u0010Ú\u0001\u001a\u0005\bÂ\u0002\u0010`\"\u0005\bÃ\u0002\u0010cR(\u0010Ä\u0002\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0017\n\u0006\bÄ\u0002\u0010\u0001\u001a\u0005\bÅ\u0002\u0010^\"\u0006\bÆ\u0002\u0010\u0001R(\u0010Ç\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\bÇ\u0002\u0010w\u001a\u0005\bÈ\u0002\u0010h\"\u0005\bÉ\u0002\u0010zR)\u0010Ê\u0002\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\bÊ\u0002\u0010\u0001\u001a\u0006\bË\u0002\u0010\u0001\"\u0006\bÌ\u0002\u0010\u0001R'\u0010Í\u0002\u001a\u0002048\u0006@\u0006X\u000e¢\u0006\u0016\n\u0006\bÍ\u0002\u0010Ú\u0001\u001a\u0005\bÍ\u0002\u0010`\"\u0005\bÎ\u0002\u0010cR(\u0010Ï\u0002\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0017\n\u0006\bÏ\u0002\u0010\u0001\u001a\u0005\bÐ\u0002\u0010^\"\u0006\bÑ\u0002\u0010\u0001R,\u0010Ó\u0002\u001a\u0005\u0018\u00010Ò\u00028\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\bÓ\u0002\u0010Ô\u0002\u001a\u0006\bÕ\u0002\u0010Ö\u0002\"\u0006\b×\u0002\u0010Ø\u0002R(\u0010Ù\u0002\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0017\n\u0006\bÙ\u0002\u0010\u0001\u001a\u0005\bÚ\u0002\u0010^\"\u0006\bÛ\u0002\u0010\u0001R(\u0010Ü\u0002\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0017\n\u0006\bÜ\u0002\u0010\u0001\u001a\u0005\bÝ\u0002\u0010^\"\u0006\bÞ\u0002\u0010\u0001R(\u0010ß\u0002\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0017\n\u0006\bß\u0002\u0010\u0001\u001a\u0005\bà\u0002\u0010^\"\u0006\bá\u0002\u0010\u0001R1\u0010ã\u0002\u001a\n\u0012\u0005\u0012\u00030â\u00020®\u00028\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\bã\u0002\u0010±\u0002\u001a\u0006\bä\u0002\u0010³\u0002\"\u0006\bå\u0002\u0010µ\u0002R'\u0010æ\u0002\u001a\u0002048\u0006@\u0006X\u000e¢\u0006\u0016\n\u0006\bæ\u0002\u0010Ú\u0001\u001a\u0005\bæ\u0002\u0010`\"\u0005\bç\u0002\u0010cR0\u0010è\u0002\u001a\t\u0012\u0004\u0012\u00020\u00000®\u00028\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\bè\u0002\u0010±\u0002\u001a\u0006\bé\u0002\u0010³\u0002\"\u0006\bê\u0002\u0010µ\u0002R,\u0010ì\u0002\u001a\u0005\u0018\u00010ë\u00028\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\bì\u0002\u0010í\u0002\u001a\u0006\bî\u0002\u0010ï\u0002\"\u0006\bð\u0002\u0010ñ\u0002R,\u0010ó\u0002\u001a\u0005\u0018\u00010ò\u00028\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\bó\u0002\u0010ô\u0002\u001a\u0006\bõ\u0002\u0010ö\u0002\"\u0006\b÷\u0002\u0010ø\u0002R$\u0010u\u001a\u0002048\u0006@\u0006X\u000e¢\u0006\u0014\n\u0005\bu\u0010Ú\u0001\u001a\u0004\bu\u0010`\"\u0005\bù\u0002\u0010cR)\u0010ú\u0002\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\bú\u0002\u0010\u0001\u001a\u0006\bû\u0002\u0010\u0001\"\u0006\bü\u0002\u0010\u0001R)\u0010ý\u0002\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\bý\u0002\u0010\u0001\u001a\u0006\bþ\u0002\u0010\u0001\"\u0006\bÿ\u0002\u0010\u0001R'\u0010\u0003\u001a\u0002048\u0006@\u0006X\u000e¢\u0006\u0016\n\u0006\b\u0003\u0010Ú\u0001\u001a\u0005\b\u0003\u0010`\"\u0005\b\u0003\u0010cR0\u0010\u0003\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u001f\n\u0006\b\u0003\u0010\u0001\u0012\u0006\b\u0003\u0010\u0003\u001a\u0005\b\u0003\u0010^\"\u0006\b\u0003\u0010\u0001R'\u0010\u0003\u001a\u0002048\u0006@\u0006X\u000e¢\u0006\u0016\n\u0006\b\u0003\u0010Ú\u0001\u001a\u0005\b\u0003\u0010`\"\u0005\b\u0003\u0010cR'\u0010\u0003\u001a\u0002048\u0006@\u0006X\u000e¢\u0006\u0016\n\u0006\b\u0003\u0010Ú\u0001\u001a\u0005\b\u0003\u0010`\"\u0005\b\u0003\u0010cR(\u0010\u0003\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0017\n\u0006\b\u0003\u0010\u0001\u001a\u0005\b\u0003\u0010^\"\u0006\b\u0003\u0010\u0001R(\u0010\u0003\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0017\n\u0006\b\u0003\u0010\u0001\u001a\u0005\b\u0003\u0010^\"\u0006\b\u0003\u0010\u0001R'\u0010\u0003\u001a\u0002048\u0006@\u0006X\u000e¢\u0006\u0016\n\u0006\b\u0003\u0010Ú\u0001\u001a\u0005\b\u0003\u0010`\"\u0005\b\u0003\u0010cR'\u0010\u0003\u001a\u0002048\u0006@\u0006X\u000e¢\u0006\u0016\n\u0006\b\u0003\u0010Ú\u0001\u001a\u0005\b\u0003\u0010`\"\u0005\b\u0003\u0010cR+\u0010\u0003\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0003\u0010á\u0001\u001a\u0006\b\u0003\u0010ã\u0001\"\u0006\b\u0003\u0010å\u0001R'\u0010\u0003\u001a\u0002048\u0006@\u0006X\u000e¢\u0006\u0016\n\u0006\b\u0003\u0010Ú\u0001\u001a\u0005\b\u0003\u0010`\"\u0005\b\u0003\u0010cR&\u0010\u0003\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0003\u0010w\u001a\u0005\b\u0003\u0010h\"\u0005\b\u0003\u0010zR'\u0010\u0003\u001a\u0002048\u0006@\u0006X\u000e¢\u0006\u0016\n\u0006\b\u0003\u0010Ú\u0001\u001a\u0005\b\u0003\u0010`\"\u0005\b\u0003\u0010cR'\u0010 \u0003\u001a\u0002048\u0006@\u0006X\u000e¢\u0006\u0016\n\u0006\b \u0003\u0010Ú\u0001\u001a\u0005\b \u0003\u0010`\"\u0005\b¡\u0003\u0010cR(\u0010¢\u0003\u001a\u00020\u00108\u0016@\u0016X\u000e¢\u0006\u0017\n\u0006\b¢\u0003\u0010\u0001\u001a\u0005\b£\u0003\u0010^\"\u0006\b¤\u0003\u0010\u0001R\u001a\u0010¥\u0003\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b¥\u0003\u0010wR\u001a\u0010¦\u0003\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b¦\u0003\u0010wR\u001a\u0010§\u0003\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b§\u0003\u0010wR\u001a\u0010¨\u0003\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b¨\u0003\u0010wR\u0013\u0010©\u0003\u001a\u0002048F¢\u0006\u0007\u001a\u0005\b©\u0003\u0010`R\u0013\u0010ª\u0003\u001a\u0002048F¢\u0006\u0007\u001a\u0005\bª\u0003\u0010`R\u0013\u0010«\u0003\u001a\u0002048F¢\u0006\u0007\u001a\u0005\b«\u0003\u0010`R\u0013\u0010¬\u0003\u001a\u0002048F¢\u0006\u0007\u001a\u0005\b¬\u0003\u0010`R\u0013\u0010­\u0003\u001a\u0002048F¢\u0006\u0007\u001a\u0005\b­\u0003\u0010`R\u0013\u0010®\u0003\u001a\u0002048F¢\u0006\u0007\u001a\u0005\b®\u0003\u0010`R\u0013\u0010¯\u0003\u001a\u0002048F¢\u0006\u0007\u001a\u0005\b¯\u0003\u0010`R\u0013\u0010°\u0003\u001a\u0002048F¢\u0006\u0007\u001a\u0005\b°\u0003\u0010`R\u0013\u0010±\u0003\u001a\u0002048F¢\u0006\u0007\u001a\u0005\b±\u0003\u0010`R\u0013\u0010³\u0003\u001a\u0002048F¢\u0006\u0007\u001a\u0005\b²\u0003\u0010`R\u0013\u0010´\u0003\u001a\u0002048F¢\u0006\u0007\u001a\u0005\b´\u0003\u0010`R\u0013\u0010µ\u0003\u001a\u0002048F¢\u0006\u0007\u001a\u0005\bµ\u0003\u0010`R\u0013\u0010¶\u0003\u001a\u0002048F¢\u0006\u0007\u001a\u0005\b¶\u0003\u0010`R\u0013\u0010¸\u0003\u001a\u00020\u00038F¢\u0006\u0007\u001a\u0005\b·\u0003\u0010hR\u0013\u0010º\u0003\u001a\u00020\u00038F¢\u0006\u0007\u001a\u0005\b¹\u0003\u0010hR\u0013\u0010¼\u0003\u001a\u00020\u00038F¢\u0006\u0007\u001a\u0005\b»\u0003\u0010hR\u0013\u0010¾\u0003\u001a\u00020\u00038F¢\u0006\u0007\u001a\u0005\b½\u0003\u0010hR\u0013\u0010À\u0003\u001a\u00020\u00038F¢\u0006\u0007\u001a\u0005\b¿\u0003\u0010hR\u0013\u0010Â\u0003\u001a\u00020\u00038F¢\u0006\u0007\u001a\u0005\bÁ\u0003\u0010hR\u0013\u0010Ã\u0003\u001a\u0002048F¢\u0006\u0007\u001a\u0005\bÃ\u0003\u0010`R\u0013\u0010Ä\u0003\u001a\u0002048F¢\u0006\u0007\u001a\u0005\bÄ\u0003\u0010`R\u0013\u0010Å\u0003\u001a\u0002048F¢\u0006\u0007\u001a\u0005\bÅ\u0003\u0010`R\u0013\u0010Æ\u0003\u001a\u0002048F¢\u0006\u0007\u001a\u0005\bÆ\u0003\u0010`R\u0013\u0010Ç\u0003\u001a\u0002048F¢\u0006\u0007\u001a\u0005\bÇ\u0003\u0010`R\u0013\u0010È\u0003\u001a\u0002048F¢\u0006\u0007\u001a\u0005\bÈ\u0003\u0010`R\u0013\u0010É\u0003\u001a\u0002048F¢\u0006\u0007\u001a\u0005\bÉ\u0003\u0010`R\u0013\u0010Ê\u0003\u001a\u0002048F¢\u0006\u0007\u001a\u0005\bÊ\u0003\u0010`R\u0013\u0010Ë\u0003\u001a\u0002048F¢\u0006\u0007\u001a\u0005\bË\u0003\u0010`R\u0013\u0010Ì\u0003\u001a\u0002048F¢\u0006\u0007\u001a\u0005\bÌ\u0003\u0010`R\u0013\u0010Î\u0003\u001a\u00020\u00038F¢\u0006\u0007\u001a\u0005\bÍ\u0003\u0010hR\u0013\u0010Ð\u0003\u001a\u00020\u00038F¢\u0006\u0007\u001a\u0005\bÏ\u0003\u0010hR\u0013\u0010Ñ\u0003\u001a\u0002048F¢\u0006\u0007\u001a\u0005\bÑ\u0003\u0010`¨\u0006Ô\u0003"}, d2 = {"Lcom/transsion/baselib/db/download/DownloadBean;", "Ln6/a;", "Llj/i1;", "", "url", "resourceId", "name", "cover", "", "size", "postId", "sizeFormat", "path", "duration", "updateTimeStamp", "progress", "", "supportRanges", "status", "type", "readProgress", "createAt", "isRead", "epse", "ep", "se", "resolution", "resourcePosition", "multiresolution", "videoWidth", "videoHeight", "downloadErrorCount", "subtitleStarted", "subjectId", "pageFrom", "lastPageFrom", "subjectName", "lastPlayTimeStamp", "fileType", "totalEpisode", "uploadBy", "sourceUrl", "urlCreateAt", "subtitleSelectId", "taskId", "sessionTime", "reportStatus", "downloadHeaderSize", "rootPath", "rootPathType", "thumbnail", "averageHueLight", "", "isTransferFailed", "isClosedTransferFailed", "subjectType", "genre", "subjectDurationSeconds", "currentDubLanName", "currentDubLanCode", "ops", "restrictLevel", "releaseDate", "countryName", "seNum", "subtitles", "imdbRate", "lastAdStartTimeStamp", "lastAdEndTimeStamp", "subtitleIdType", "ugcVideoCollectionId", "ugcVideoId", "ugcVideoName", "ugcVideoCollectionName", "ugcVideoPosition", "ugcVideoType", "ugcCateLev1Id", "ugcCateLev2Id", "ugcCateLev3Id", "ugcCateLev4Id", "ugcVideoTrackId", "ugcVideoParentVideoId", "ugcVideoParentTrackId", "ugcVideoEpTitle", "ugcVideoIsVertical", "originData", "kidId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;JIIIJJIIIIIIIIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIILjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;JIJLjava/lang/String;ILjava/lang/String;Ljava/lang/String;ZZILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "", "o", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "isSupportRanges", "()Z", "", "setSupportRanges", "(Z)V", "showSe", "getEpTitleName", "(Z)Ljava/lang/String;", "videoCoverUrl", "()Ljava/lang/String;", "videoThumbnail", "videoTitle", "videoEpTitle", "videoCorner", "videoDuration", "()Ljava/lang/Long;", "videoResourceId", "videoUGCId", "videoUGCType", "videoUGCWatchNum", "videoUGCPosition", "isVideoPlaying", "isPlaying", "setVideoIsPlaying", "Ljava/lang/String;", "getUrl", "setUrl", "(Ljava/lang/String;)V", "getResourceId", "setResourceId", "getName", "setName", "getCover", "setCover", "Ljava/lang/Long;", "getSize", "setSize", "(Ljava/lang/Long;)V", "getPostId", "setPostId", "getSizeFormat", "setSizeFormat", "getPath", "setPath", "getDuration", "setDuration", "getUpdateTimeStamp", "setUpdateTimeStamp", "J", "getProgress", "()J", "setProgress", "(J)V", "I", "getSupportRanges", "(I)V", "getStatus", "setStatus", "getType", "setType", "getReadProgress", "setReadProgress", "getCreateAt", "setCreateAt", "setRead", "getEpse", "setEpse", "getEp", "setEp", "getSe", "setSe", "getResolution", "setResolution", "getResourcePosition", "setResourcePosition", "getMultiresolution", "setMultiresolution", "getVideoWidth", "setVideoWidth", "getVideoHeight", "setVideoHeight", "getDownloadErrorCount", "setDownloadErrorCount", "getSubtitleStarted", "setSubtitleStarted", "getSubjectId", "setSubjectId", "getPageFrom", "setPageFrom", "getLastPageFrom", "setLastPageFrom", "getSubjectName", "setSubjectName", "getLastPlayTimeStamp", "setLastPlayTimeStamp", "getFileType", "setFileType", "getTotalEpisode", "setTotalEpisode", "getUploadBy", "setUploadBy", "getSourceUrl", "setSourceUrl", "getUrlCreateAt", "setUrlCreateAt", "getSubtitleSelectId", "setSubtitleSelectId", "getTaskId", "setTaskId", "getSessionTime", "setSessionTime", "getReportStatus", "setReportStatus", "getDownloadHeaderSize", "setDownloadHeaderSize", "getRootPath", "setRootPath", "getRootPathType", "setRootPathType", "getThumbnail", "setThumbnail", "getAverageHueLight", "setAverageHueLight", "Z", "setTransferFailed", "setClosedTransferFailed", "getSubjectType", "setSubjectType", "getGenre", "setGenre", "Ljava/lang/Integer;", "getSubjectDurationSeconds", "()Ljava/lang/Integer;", "setSubjectDurationSeconds", "(Ljava/lang/Integer;)V", "getCurrentDubLanName", "setCurrentDubLanName", "getCurrentDubLanCode", "setCurrentDubLanCode", "getOps", "setOps", "getRestrictLevel", "setRestrictLevel", "getReleaseDate", "setReleaseDate", "getCountryName", "setCountryName", "getSeNum", "setSeNum", "getSubtitles", "setSubtitles", "getImdbRate", "setImdbRate", "getLastAdStartTimeStamp", "setLastAdStartTimeStamp", "getLastAdEndTimeStamp", "setLastAdEndTimeStamp", "getSubtitleIdType", "setSubtitleIdType", "getUgcVideoCollectionId", "setUgcVideoCollectionId", "getUgcVideoId", "setUgcVideoId", "getUgcVideoName", "setUgcVideoName", "getUgcVideoCollectionName", "setUgcVideoCollectionName", "getUgcVideoPosition", "setUgcVideoPosition", "getUgcVideoType", "setUgcVideoType", "getUgcCateLev1Id", "setUgcCateLev1Id", "getUgcCateLev2Id", "setUgcCateLev2Id", "getUgcCateLev3Id", "setUgcCateLev3Id", "getUgcCateLev4Id", "setUgcCateLev4Id", "getUgcVideoTrackId", "setUgcVideoTrackId", "getUgcVideoParentVideoId", "setUgcVideoParentVideoId", "getUgcVideoParentTrackId", "setUgcVideoParentTrackId", "getUgcVideoEpTitle", "setUgcVideoEpTitle", "getUgcVideoIsVertical", "setUgcVideoIsVertical", "getOriginData", "setOriginData", "getKidId", "setKidId", "Lcom/transsion/baselib/db/download/VipInfo;", "vipInfo", "Lcom/transsion/baselib/db/download/VipInfo;", "getVipInfo", "()Lcom/transsion/baselib/db/download/VipInfo;", "setVipInfo", "(Lcom/transsion/baselib/db/download/VipInfo;)V", "Llj/m0;", "downloadListener", "Llj/m0;", "getDownloadListener", "()Llj/m0;", "setDownloadListener", "(Llj/m0;)V", "", "Lcom/transsion/baselib/db/download/DownloadRange;", "downloadRanges", "Ljava/util/List;", "getDownloadRanges", "()Ljava/util/List;", "setDownloadRanges", "(Ljava/util/List;)V", "Lcom/transsion/baselib/db/download/DownloadException;", "exception", "Lcom/transsion/baselib/db/download/DownloadException;", "getException", "()Lcom/transsion/baselib/db/download/DownloadException;", "setException", "(Lcom/transsion/baselib/db/download/DownloadException;)V", "isMore", "setMore", "count", "getCount", "setCount", "isCheck", "setCheck", "index", "getIndex", "setIndex", "groupId", "getGroupId", "setGroupId", "lastProgress", "getLastProgress", "setLastProgress", "isStartRequested", "setStartRequested", "audioStatus", "getAudioStatus", "setAudioStatus", "Lcom/transsion/player/orplayer/f;", "audioListener", "Lcom/transsion/player/orplayer/f;", "getAudioListener", "()Lcom/transsion/player/orplayer/f;", "setAudioListener", "(Lcom/transsion/player/orplayer/f;)V", "errorCount", "getErrorCount", "setErrorCount", "restartDownloadCount", "getRestartDownloadCount", "setRestartDownloadCount", "requestNewSourceCount", "getRequestNewSourceCount", "setRequestNewSourceCount", "Lcom/transsion/baselib/db/download/SubtitleBean;", "subtitleList", "getSubtitleList", "setSubtitleList", "isPreDownload", "setPreDownload", "seriesList", "getSeriesList", "setSeriesList", "Lcom/hisavana/common/interfacz/TAdListener;", "adProvide", "Lcom/hisavana/common/interfacz/TAdListener;", "getAdProvide", "()Lcom/hisavana/common/interfacz/TAdListener;", "setAdProvide", "(Lcom/hisavana/common/interfacz/TAdListener;)V", "Lcom/hisavana/common/interfacz/TAdditionalListener;", "wrapNativeManager", "Lcom/hisavana/common/interfacz/TAdditionalListener;", "getWrapNativeManager", "()Lcom/hisavana/common/interfacz/TAdditionalListener;", "setWrapNativeManager", "(Lcom/hisavana/common/interfacz/TAdditionalListener;)V", "setPlaying", "currentOffset", "getCurrentOffset", "setCurrentOffset", "currentDownloadSpeed", "getCurrentDownloadSpeed", "setCurrentDownloadSpeed", "reDownload", "getReDownload", "setReDownload", "preStatus", "getPreStatus", "setPreStatus", "getPreStatus$annotations", "()V", "isDownloadingPlay", "setDownloadingPlay", "isQuitDPRestart", "setQuitDPRestart", "preErrorCode", "getPreErrorCode", "setPreErrorCode", "position", "getPosition", "setPosition", "isStream", "setStream", "isStreamVideoDetail", "setStreamVideoDetail", "requireMemberType", "getRequireMemberType", "setRequireMemberType", "isAutoPause", "setAutoPause", "playingUrl", "getPlayingUrl", "setPlayingUrl", "isSeriesAllCheck", "setSeriesAllCheck", "isFroYouList", "setFroYouList", "itemType", "getItemType", "setItemType", "titleNameLocal", "titleNameReLocal", "epNameLocal", "totalTitleNameLocal", "isUnable", "isSeries", "isSeriesCollection", "isMultiresolution", "isPause", "isVideo", "isCompleted", "isRemoved", "isDownloading", "getCanPlay", "canPlay", "isOutside", "isInnerRes", "isInnerSubjectRes", "getTitleName", "titleName", "getTitleNameAppendResolution", "titleNameAppendResolution", "getEpName", "epName", "getTotalTitleName", "totalTitleName", "getFileName", "fileName", "getPostIdNotNull", "postIdNotNull", "isFileExist", "isAllFileExist", "isSaved", "isCNDError", "is4xxError", "isNoNetError", "isMusic", "isShotTV", "isShorts", "isDownloadInSDCard", "getSubtitleResId", "subtitleResId", "getCreateAtFormat", "createAtFormat", "isUGCVideo", "Companion", "a", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public class DownloadBean implements n6.a, i1 {
    public static final int AUDIO = 1;
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final int DOWNLOAD_ERROR_MAX_COUNT = 15;
    public static final int INNER = 1;
    public static final int MOVIE = 2;
    public static final int OUTSIDE = 2;
    public static final int PATH_TYPE_ALBUM = 3;
    public static final int PATH_TYPE_BM_INNER = 1;
    public static final int PATH_TYPE_SDCARD = 2;
    public static final int POST = 9;
    public static final int READ = 2;
    public static final int SERVER_AUDIO = 4;
    public static final int SERVER_EDUCATION = 5;
    public static final int SERVER_MOVIE = 1;
    public static final int SERVER_MUSIC = 6;
    public static final int SERVER_SHORT_TV = 7;
    public static final int SERVER_TV = 2;
    public static final int SERVER_VSHOW = 3;
    public static final int SHORT_TV = 8;
    public static final int STATUS_AD_ITEM = 13;
    public static final int STATUS_ALL_EP_BTN = 14;
    public static final int STATUS_COMPLETED = 5;
    public static final int STATUS_COMPLETED_REMOVED = 57;
    public static final int STATUS_DOWNLOADING = 2;
    public static final int STATUS_ERROR = 6;
    public static final int STATUS_HIDE_MORE = 12;
    public static final int STATUS_NONE = 0;
    public static final int STATUS_PATH = 15;
    public static final int STATUS_PAUSED = 4;
    public static final int STATUS_PREPARE_DOWNLOAD = 1;
    public static final int STATUS_REMOVED = 7;
    public static final int STATUS_SERIES = 10;
    public static final int STATUS_TITLE = 11;
    public static final int STATUS_WAIT = 3;
    public static final int TRANSFER_RECEIVED = 3;
    public static final int TV = 3;
    public static final int TYPE_EDUCATION = 5;
    public static final int TYPE_MUSIC = 6;
    public static final int TYPE_STREAM = 7;
    public static final int UNREAD = 1;
    private TAdListener adProvide;
    private f audioListener;
    private int audioStatus;
    private String averageHueLight;
    private int count;
    private String countryName;
    private String cover;
    private long createAt;
    private long currentDownloadSpeed;
    private String currentDubLanCode;
    private String currentDubLanName;
    private long currentOffset;
    private int downloadErrorCount;
    private long downloadHeaderSize;
    private m0 downloadListener;
    private List<DownloadRange> downloadRanges;
    private Long duration;

    /* renamed from: ep  reason: collision with root package name */
    private int f52318ep;
    private String epNameLocal;
    private int epse;
    private int errorCount;
    private DownloadException exception;
    private int fileType;
    private String genre;
    private String groupId;
    private String imdbRate;
    private int index;
    private boolean isAutoPause;
    private boolean isCheck;
    private boolean isClosedTransferFailed;
    private boolean isDownloadingPlay;
    private boolean isFroYouList;
    private boolean isMore;
    private boolean isPlaying;
    private boolean isPreDownload;
    private boolean isQuitDPRestart;
    private int isRead;
    private boolean isSeriesAllCheck;
    private boolean isStartRequested;
    private boolean isStream;
    private boolean isStreamVideoDetail;
    private boolean isTransferFailed;
    private int itemType;
    private String kidId;
    private Long lastAdEndTimeStamp;
    private Long lastAdStartTimeStamp;
    private String lastPageFrom;
    private long lastPlayTimeStamp;
    private long lastProgress;
    private int multiresolution;
    private String name;
    private String ops;
    private String originData;
    private String pageFrom;
    private String path;
    private String playingUrl;
    private int position;
    private String postId;
    private int preErrorCode;
    private int preStatus;
    private volatile long progress;
    private boolean reDownload;
    private long readProgress;
    private String releaseDate;
    private int reportStatus;
    private int requestNewSourceCount;
    private Integer requireMemberType;
    private int resolution;
    private String resourceId;
    private int resourcePosition;
    private int restartDownloadCount;
    private String restrictLevel;
    private String rootPath;
    private int rootPathType;

    /* renamed from: se  reason: collision with root package name */
    private int f52319se;
    private Integer seNum;
    private List<DownloadBean> seriesList;
    private long sessionTime;
    private Long size;
    private String sizeFormat;
    private String sourceUrl;
    private int status;
    private Integer subjectDurationSeconds;
    private String subjectId;
    private String subjectName;
    private int subjectType;
    private String subtitleIdType;
    private List<SubtitleBean> subtitleList;
    private String subtitleSelectId;
    private int subtitleStarted;
    private String subtitles;
    private int supportRanges;
    private String taskId;
    private String thumbnail;
    private String titleNameLocal;
    private String titleNameReLocal;
    private int totalEpisode;
    private String totalTitleNameLocal;
    private int type;
    private Integer ugcCateLev1Id;
    private Integer ugcCateLev2Id;
    private Integer ugcCateLev3Id;
    private Integer ugcCateLev4Id;
    private String ugcVideoCollectionId;
    private String ugcVideoCollectionName;
    private String ugcVideoEpTitle;
    private String ugcVideoId;
    private boolean ugcVideoIsVertical;
    private String ugcVideoName;
    private String ugcVideoParentTrackId;
    private String ugcVideoParentVideoId;
    private Integer ugcVideoPosition;
    private String ugcVideoTrackId;
    private String ugcVideoType;
    private Long updateTimeStamp;
    private String uploadBy;
    private String url;
    private long urlCreateAt;
    private int videoHeight;
    private int videoWidth;
    private VipInfo vipInfo;
    private TAdditionalListener wrapNativeManager;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(Integer num) {
            int i11 = 2;
            if (num != null && num.intValue() == 2) {
                return 1;
            }
            if (num == null || num.intValue() != 3) {
                if (num != null && num.intValue() == 1) {
                    return 4;
                }
                if (num != null && num.intValue() == 5) {
                    return 5;
                }
                if (num == null) {
                    return 1;
                }
                i11 = 6;
                if (num.intValue() != 6) {
                    return 1;
                }
            }
            return i11;
        }

        public final boolean b(int i11) {
            if (i11 == 2 || i11 == 3 || i11 == 5 || i11 == 6) {
                return true;
            }
            return false;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:15:0x002c, code lost:
            if (r6.intValue() == 5) goto L_0x002e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0038, code lost:
            if (r6.intValue() == 6) goto L_0x002e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
            return r3;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final int c(java.lang.Integer r6) {
            /*
                r5 = this;
                r0 = 2
                r1 = 1
                if (r6 != 0) goto L_0x0005
                goto L_0x000c
            L_0x0005:
                int r2 = r6.intValue()
                if (r2 != r1) goto L_0x000c
                goto L_0x0046
            L_0x000c:
                r2 = 3
                if (r6 != 0) goto L_0x0010
                goto L_0x0018
            L_0x0010:
                int r3 = r6.intValue()
                if (r3 != r0) goto L_0x0018
            L_0x0016:
                r0 = r2
                goto L_0x0046
            L_0x0018:
                if (r6 != 0) goto L_0x001b
                goto L_0x0024
            L_0x001b:
                int r3 = r6.intValue()
                r4 = 4
                if (r3 != r4) goto L_0x0024
                r0 = r1
                goto L_0x0046
            L_0x0024:
                if (r6 != 0) goto L_0x0027
                goto L_0x0030
            L_0x0027:
                int r1 = r6.intValue()
                r3 = 5
                if (r1 != r3) goto L_0x0030
            L_0x002e:
                r0 = r3
                goto L_0x0046
            L_0x0030:
                if (r6 != 0) goto L_0x0033
                goto L_0x003b
            L_0x0033:
                int r1 = r6.intValue()
                r3 = 6
                if (r1 != r3) goto L_0x003b
                goto L_0x002e
            L_0x003b:
                if (r6 != 0) goto L_0x003e
                goto L_0x0046
            L_0x003e:
                int r6 = r6.intValue()
                r1 = 7
                if (r6 != r1) goto L_0x0046
                goto L_0x0016
            L_0x0046:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.download.DownloadBean.a.c(java.lang.Integer):int");
        }

        private a() {
        }
    }

    public DownloadBean(String str, String str2, String str3, String str4, Long l11, String str5, String str6, String str7, Long l12, Long l13, long j11, int i11, int i12, int i13, long j12, long j13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, String str8, String str9, String str10, String str11, long j14, int i25, int i26, String str12, String str13, long j15, String str14, String str15, long j16, int i27, long j17, String str16, int i28, String str17, String str18, boolean z10, boolean z11, int i29, String str19, Integer num, String str20, String str21, String str22, String str23, String str24, String str25, Integer num2, String str26, String str27, Long l14, Long l15, String str28, String str29, String str30, String str31, String str32, Integer num3, String str33, Integer num4, Integer num5, Integer num6, Integer num7, String str34, String str35, String str36, String str37, boolean z12, String str38, String str39) {
        Intrinsics.h(str, "url");
        this.url = str;
        this.resourceId = str2;
        this.name = str3;
        this.cover = str4;
        this.size = l11;
        this.postId = str5;
        this.sizeFormat = str6;
        this.path = str7;
        this.duration = l12;
        this.updateTimeStamp = l13;
        this.progress = j11;
        this.supportRanges = i11;
        this.status = i12;
        this.type = i13;
        this.readProgress = j12;
        this.createAt = j13;
        this.isRead = i14;
        this.epse = i15;
        this.f52318ep = i16;
        this.f52319se = i17;
        this.resolution = i18;
        this.resourcePosition = i19;
        this.multiresolution = i20;
        this.videoWidth = i21;
        this.videoHeight = i22;
        this.downloadErrorCount = i23;
        this.subtitleStarted = i24;
        this.subjectId = str8;
        this.pageFrom = str9;
        this.lastPageFrom = str10;
        this.subjectName = str11;
        this.lastPlayTimeStamp = j14;
        this.fileType = i25;
        this.totalEpisode = i26;
        this.uploadBy = str12;
        this.sourceUrl = str13;
        this.urlCreateAt = j15;
        this.subtitleSelectId = str14;
        this.taskId = str15;
        this.sessionTime = j16;
        this.reportStatus = i27;
        this.downloadHeaderSize = j17;
        this.rootPath = str16;
        this.rootPathType = i28;
        this.thumbnail = str17;
        this.averageHueLight = str18;
        this.isTransferFailed = z10;
        this.isClosedTransferFailed = z11;
        this.subjectType = i29;
        this.genre = str19;
        this.subjectDurationSeconds = num;
        this.currentDubLanName = str20;
        this.currentDubLanCode = str21;
        this.ops = str22;
        this.restrictLevel = str23;
        this.releaseDate = str24;
        this.countryName = str25;
        this.seNum = num2;
        this.subtitles = str26;
        this.imdbRate = str27;
        this.lastAdStartTimeStamp = l14;
        this.lastAdEndTimeStamp = l15;
        this.subtitleIdType = str28;
        this.ugcVideoCollectionId = str29;
        this.ugcVideoId = str30;
        this.ugcVideoName = str31;
        this.ugcVideoCollectionName = str32;
        this.ugcVideoPosition = num3;
        this.ugcVideoType = str33;
        this.ugcCateLev1Id = num4;
        this.ugcCateLev2Id = num5;
        this.ugcCateLev3Id = num6;
        this.ugcCateLev4Id = num7;
        this.ugcVideoTrackId = str34;
        this.ugcVideoParentVideoId = str35;
        this.ugcVideoParentTrackId = str36;
        this.ugcVideoEpTitle = str37;
        this.ugcVideoIsVertical = z12;
        this.originData = str38;
        this.kidId = str39;
        this.downloadRanges = new CopyOnWriteArrayList();
        this.groupId = "";
        this.subtitleList = new CopyOnWriteArrayList();
        this.seriesList = new ArrayList();
        this.preErrorCode = -1;
        this.requireMemberType = 0;
        this.playingUrl = "";
        this.isSeriesAllCheck = true;
        this.itemType = this.status;
    }

    public static /* synthetic */ String getEpTitleName$default(DownloadBean downloadBean, boolean z10, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 1) != 0) {
                z10 = true;
            }
            return downloadBean.getEpTitleName(z10);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEpTitleName");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.c(getClass(), obj.getClass())) {
            return false;
        }
        return StringsKt.I(this.resourceId, ((DownloadBean) obj).resourceId, false, 2, (Object) null);
    }

    public final TAdListener getAdProvide() {
        return this.adProvide;
    }

    public final f getAudioListener() {
        return this.audioListener;
    }

    public final int getAudioStatus() {
        return this.audioStatus;
    }

    public final String getAverageHueLight() {
        return this.averageHueLight;
    }

    public final boolean getCanPlay() {
        int i11 = this.status;
        if (i11 == 0 || i11 == 7) {
            return false;
        }
        return true;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getCountryName() {
        return this.countryName;
    }

    public final String getCover() {
        return this.cover;
    }

    public final long getCreateAt() {
        return this.createAt;
    }

    public final String getCreateAtFormat() {
        String h11 = c0.h(this.createAt);
        Intrinsics.g(h11, "millis2String(...)");
        return h11;
    }

    public final long getCurrentDownloadSpeed() {
        return this.currentDownloadSpeed;
    }

    public final String getCurrentDubLanCode() {
        return this.currentDubLanCode;
    }

    public final String getCurrentDubLanName() {
        return this.currentDubLanName;
    }

    public final long getCurrentOffset() {
        return this.currentOffset;
    }

    public final int getDownloadErrorCount() {
        return this.downloadErrorCount;
    }

    public final long getDownloadHeaderSize() {
        return this.downloadHeaderSize;
    }

    public final m0 getDownloadListener() {
        return this.downloadListener;
    }

    public final List<DownloadRange> getDownloadRanges() {
        return this.downloadRanges;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final int getEp() {
        return this.f52318ep;
    }

    public final String getEpName() {
        String str = this.ugcVideoId;
        if (str != null && str.length() != 0) {
            return "";
        }
        String str2 = this.epNameLocal;
        if (str2 != null && str2.length() > 0) {
            String str3 = this.epNameLocal;
            Intrinsics.e(str3);
            return str3;
        } else if (!isSeries() || this.status == 10) {
            return "";
        } else {
            int i11 = this.f52318ep;
            if (i11 > 0) {
                String b11 = i.b(i11, this.f52319se, Integer.valueOf(this.type));
                this.epNameLocal = b11;
                Intrinsics.e(b11);
                return b11;
            }
            String c11 = i.c(this.epse, isVideo());
            this.epNameLocal = c11;
            Intrinsics.e(c11);
            return c11;
        }
    }

    public final String getEpTitleName(boolean z10) {
        if (this.subjectType == 5) {
            int i11 = this.f52318ep;
            String d11 = i.d(this.name);
            return "Lesson " + i11 + d11;
        } else if (z10) {
            String epName = getEpName();
            String d12 = i.d(this.name);
            return epName + d12;
        } else {
            String a11 = i.a(this.f52318ep);
            String d13 = i.d(this.name);
            return a11 + d13;
        }
    }

    public final int getEpse() {
        return this.epse;
    }

    public final int getErrorCount() {
        return this.errorCount;
    }

    public final DownloadException getException() {
        return this.exception;
    }

    public final String getFileName() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5 = "";
        if ((isSeries() || this.status == 10) && (str3 = this.subjectName) != null && str3.length() > 0) {
            String str6 = this.subjectName;
            if (str6 == null) {
                str6 = str5;
            }
            int i11 = this.resolution;
            if (i11 > 0) {
                str4 = "_" + i11 + "P";
            } else {
                str4 = str5;
            }
            str = str6 + str4;
        } else if (this.resolution <= 0 || (str2 = this.subjectName) == null || str2.length() <= 0) {
            str = this.name;
            if (str == null) {
                str = str5;
            }
        } else {
            str = this.subjectName + "_" + this.resolution + "P";
        }
        if (getEpName().length() > 0) {
            str5 = " " + getEpName();
        }
        return StringsKt.Q(str + str5, " ", "_", false, 4, (Object) null);
    }

    public final int getFileType() {
        return this.fileType;
    }

    public final String getGenre() {
        return this.genre;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getImdbRate() {
        return this.imdbRate;
    }

    public final int getIndex() {
        return this.index;
    }

    public int getItemType() {
        return this.itemType;
    }

    public final String getKidId() {
        return this.kidId;
    }

    public final Long getLastAdEndTimeStamp() {
        return this.lastAdEndTimeStamp;
    }

    public final Long getLastAdStartTimeStamp() {
        return this.lastAdStartTimeStamp;
    }

    public final String getLastPageFrom() {
        return this.lastPageFrom;
    }

    public final long getLastPlayTimeStamp() {
        return this.lastPlayTimeStamp;
    }

    public final long getLastProgress() {
        return this.lastProgress;
    }

    public final int getMultiresolution() {
        return this.multiresolution;
    }

    public final String getName() {
        return this.name;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getOriginData() {
        return this.originData;
    }

    public final String getPageFrom() {
        return this.pageFrom;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getPlayingUrl() {
        return this.playingUrl;
    }

    public final int getPosition() {
        return this.position;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final String getPostIdNotNull() {
        String str = this.postId;
        if (str != null) {
            return str;
        }
        String str2 = this.resourceId;
        if (str2 == null) {
            return String.valueOf(this.url.hashCode());
        }
        return str2;
    }

    public final int getPreErrorCode() {
        return this.preErrorCode;
    }

    public final int getPreStatus() {
        return this.preStatus;
    }

    public final long getProgress() {
        return this.progress;
    }

    public final boolean getReDownload() {
        return this.reDownload;
    }

    public final long getReadProgress() {
        return this.readProgress;
    }

    public final String getReleaseDate() {
        return this.releaseDate;
    }

    public final int getReportStatus() {
        return this.reportStatus;
    }

    public final int getRequestNewSourceCount() {
        return this.requestNewSourceCount;
    }

    public final Integer getRequireMemberType() {
        return this.requireMemberType;
    }

    public final int getResolution() {
        return this.resolution;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final int getResourcePosition() {
        return this.resourcePosition;
    }

    public final int getRestartDownloadCount() {
        return this.restartDownloadCount;
    }

    public final String getRestrictLevel() {
        return this.restrictLevel;
    }

    public final String getRootPath() {
        return this.rootPath;
    }

    public final int getRootPathType() {
        return this.rootPathType;
    }

    public final int getSe() {
        return this.f52319se;
    }

    public final Integer getSeNum() {
        return this.seNum;
    }

    public final List<DownloadBean> getSeriesList() {
        return this.seriesList;
    }

    public final long getSessionTime() {
        return this.sessionTime;
    }

    public final Long getSize() {
        return this.size;
    }

    public final String getSizeFormat() {
        return this.sizeFormat;
    }

    public final String getSourceUrl() {
        return this.sourceUrl;
    }

    public final int getStatus() {
        return this.status;
    }

    public final Integer getSubjectDurationSeconds() {
        return this.subjectDurationSeconds;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getSubjectName() {
        return this.subjectName;
    }

    public final int getSubjectType() {
        return this.subjectType;
    }

    public final String getSubtitleIdType() {
        return this.subtitleIdType;
    }

    public final List<SubtitleBean> getSubtitleList() {
        return this.subtitleList;
    }

    public final String getSubtitleResId() {
        int i11;
        if (isUGCVideo()) {
            String str = this.ugcVideoId;
            String str2 = this.subtitleIdType;
            return str + "_" + str2;
        }
        String str3 = this.subjectId;
        int i12 = this.f52319se;
        int i13 = this.f52318ep;
        if (this.isStream) {
            i11 = 2;
        } else {
            i11 = 1;
        }
        return str3 + "_" + i12 + "_" + i13 + "_en_" + i11;
    }

    public final String getSubtitleSelectId() {
        return this.subtitleSelectId;
    }

    public final int getSubtitleStarted() {
        return this.subtitleStarted;
    }

    public final String getSubtitles() {
        return this.subtitles;
    }

    public final int getSupportRanges() {
        return this.supportRanges;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002e, code lost:
        if (r0 == null) goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x003e, code lost:
        if (r0 == null) goto L_0x0040;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0042, code lost:
        if (r0 == null) goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0083, code lost:
        if (r0 == null) goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0088, code lost:
        if (r0 == null) goto L_0x0030;
     */
    /* JADX WARNING: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getTitleName() {
        /*
            r4 = this;
            java.lang.String r0 = r4.titleNameLocal
            java.lang.String r1 = ""
            if (r0 == 0) goto L_0x0015
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0015
            java.lang.String r0 = r4.titleNameLocal
            if (r0 != 0) goto L_0x0012
            goto L_0x008f
        L_0x0012:
            r1 = r0
            goto L_0x008f
        L_0x0015:
            boolean r0 = r4.isUGCVideo()
            r2 = 10
            if (r0 == 0) goto L_0x0045
            int r0 = r4.status
            if (r0 != r2) goto L_0x0032
            java.lang.String r0 = r4.ugcVideoCollectionName
            if (r0 == 0) goto L_0x0032
            int r0 = r0.length()
            if (r0 != 0) goto L_0x002c
            goto L_0x0032
        L_0x002c:
            java.lang.String r0 = r4.ugcVideoCollectionName
            if (r0 != 0) goto L_0x008b
        L_0x0030:
            r0 = r1
            goto L_0x008b
        L_0x0032:
            java.lang.String r0 = r4.ugcVideoName
            if (r0 == 0) goto L_0x0040
            boolean r2 = kotlin.text.StringsKt.q0(r0)
            if (r2 != 0) goto L_0x003d
            goto L_0x003e
        L_0x003d:
            r0 = 0
        L_0x003e:
            if (r0 != 0) goto L_0x008b
        L_0x0040:
            java.lang.String r0 = r4.name
            if (r0 != 0) goto L_0x008b
            goto L_0x0030
        L_0x0045:
            boolean r0 = r4.isSeries()
            if (r0 != 0) goto L_0x0086
            int r0 = r4.status
            if (r0 != r2) goto L_0x005a
            java.lang.String r0 = r4.subjectName
            if (r0 == 0) goto L_0x005a
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x005a
            goto L_0x0086
        L_0x005a:
            int r0 = r4.resolution
            if (r0 <= 0) goto L_0x0081
            java.lang.String r0 = r4.subjectName
            if (r0 == 0) goto L_0x0081
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0081
            int r0 = r4.resolution
            java.lang.String r2 = r4.subjectName
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            java.lang.String r0 = "P "
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = r3.toString()
            goto L_0x008b
        L_0x0081:
            java.lang.String r0 = r4.name
            if (r0 != 0) goto L_0x008b
            goto L_0x0030
        L_0x0086:
            java.lang.String r0 = r4.subjectName
            if (r0 != 0) goto L_0x008b
            goto L_0x0030
        L_0x008b:
            r4.titleNameLocal = r0
            if (r0 != 0) goto L_0x0012
        L_0x008f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.download.DownloadBean.getTitleName():java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002e, code lost:
        if (r0 == null) goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x003f, code lost:
        if (r0 == null) goto L_0x0041;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0043, code lost:
        if (r0 == null) goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0084, code lost:
        if (r0 == null) goto L_0x0030;
     */
    /* JADX WARNING: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getTitleNameAppendResolution() {
        /*
            r5 = this;
            java.lang.String r0 = r5.titleNameReLocal
            java.lang.String r1 = ""
            if (r0 == 0) goto L_0x0015
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0015
            java.lang.String r0 = r5.titleNameReLocal
            if (r0 != 0) goto L_0x0012
            goto L_0x00bb
        L_0x0012:
            r1 = r0
            goto L_0x00bb
        L_0x0015:
            boolean r0 = r5.isUGCVideo()
            r2 = 10
            if (r0 == 0) goto L_0x0046
            int r0 = r5.status
            if (r0 != r2) goto L_0x0033
            java.lang.String r0 = r5.ugcVideoCollectionName
            if (r0 == 0) goto L_0x0033
            int r0 = r0.length()
            if (r0 != 0) goto L_0x002c
            goto L_0x0033
        L_0x002c:
            java.lang.String r0 = r5.ugcVideoCollectionName
            if (r0 != 0) goto L_0x00b7
        L_0x0030:
            r0 = r1
            goto L_0x00b7
        L_0x0033:
            java.lang.String r0 = r5.ugcVideoName
            if (r0 == 0) goto L_0x0041
            boolean r2 = kotlin.text.StringsKt.q0(r0)
            if (r2 != 0) goto L_0x003e
            goto L_0x003f
        L_0x003e:
            r0 = 0
        L_0x003f:
            if (r0 != 0) goto L_0x00b7
        L_0x0041:
            java.lang.String r0 = r5.name
            if (r0 != 0) goto L_0x00b7
            goto L_0x0030
        L_0x0046:
            boolean r0 = r5.isSeries()
            if (r0 != 0) goto L_0x0087
            int r0 = r5.status
            if (r0 != r2) goto L_0x005b
            java.lang.String r0 = r5.subjectName
            if (r0 == 0) goto L_0x005b
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x005b
            goto L_0x0087
        L_0x005b:
            int r0 = r5.resolution
            if (r0 <= 0) goto L_0x0082
            java.lang.String r0 = r5.subjectName
            if (r0 == 0) goto L_0x0082
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0082
            int r0 = r5.resolution
            java.lang.String r2 = r5.subjectName
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            java.lang.String r0 = "P "
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = r3.toString()
            goto L_0x00b7
        L_0x0082:
            java.lang.String r0 = r5.name
            if (r0 != 0) goto L_0x00b7
            goto L_0x0030
        L_0x0087:
            java.lang.String r0 = r5.subjectName
            if (r0 != 0) goto L_0x008c
            r0 = r1
        L_0x008c:
            int r2 = r5.resolution
            if (r2 <= 0) goto L_0x00a7
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = " "
            r3.append(r4)
            r3.append(r2)
            java.lang.String r2 = "P"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            goto L_0x00a8
        L_0x00a7:
            r2 = r1
        L_0x00a8:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = r3.toString()
        L_0x00b7:
            r5.titleNameReLocal = r0
            if (r0 != 0) goto L_0x0012
        L_0x00bb:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.download.DownloadBean.getTitleNameAppendResolution():java.lang.String");
    }

    public final int getTotalEpisode() {
        return this.totalEpisode;
    }

    public final String getTotalTitleName() {
        String str = this.totalTitleNameLocal;
        if (str == null || str.length() <= 0) {
            String str2 = getTitleName() + " " + getEpName();
            this.totalTitleNameLocal = str2;
            Intrinsics.e(str2);
            return str2;
        }
        String str3 = this.totalTitleNameLocal;
        Intrinsics.e(str3);
        return str3;
    }

    public final int getType() {
        return this.type;
    }

    public final Integer getUgcCateLev1Id() {
        return this.ugcCateLev1Id;
    }

    public final Integer getUgcCateLev2Id() {
        return this.ugcCateLev2Id;
    }

    public final Integer getUgcCateLev3Id() {
        return this.ugcCateLev3Id;
    }

    public final Integer getUgcCateLev4Id() {
        return this.ugcCateLev4Id;
    }

    public final String getUgcVideoCollectionId() {
        return this.ugcVideoCollectionId;
    }

    public final String getUgcVideoCollectionName() {
        return this.ugcVideoCollectionName;
    }

    public final String getUgcVideoEpTitle() {
        return this.ugcVideoEpTitle;
    }

    public final String getUgcVideoId() {
        return this.ugcVideoId;
    }

    public final boolean getUgcVideoIsVertical() {
        return this.ugcVideoIsVertical;
    }

    public final String getUgcVideoName() {
        return this.ugcVideoName;
    }

    public final String getUgcVideoParentTrackId() {
        return this.ugcVideoParentTrackId;
    }

    public final String getUgcVideoParentVideoId() {
        return this.ugcVideoParentVideoId;
    }

    public final Integer getUgcVideoPosition() {
        return this.ugcVideoPosition;
    }

    public final String getUgcVideoTrackId() {
        return this.ugcVideoTrackId;
    }

    public final String getUgcVideoType() {
        return this.ugcVideoType;
    }

    public final Long getUpdateTimeStamp() {
        return this.updateTimeStamp;
    }

    public final String getUploadBy() {
        return this.uploadBy;
    }

    public final String getUrl() {
        return this.url;
    }

    public final long getUrlCreateAt() {
        return this.urlCreateAt;
    }

    public final int getVideoHeight() {
        return this.videoHeight;
    }

    public final int getVideoWidth() {
        return this.videoWidth;
    }

    public final VipInfo getVipInfo() {
        return this.vipInfo;
    }

    public final TAdditionalListener getWrapNativeManager() {
        return this.wrapNativeManager;
    }

    public int hashCode() {
        String str = this.resourceId;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final boolean is4xxError() {
        int i11;
        DownloadException downloadException = this.exception;
        if (downloadException != null) {
            i11 = downloadException.getResponseCode();
        } else {
            i11 = 0;
        }
        if (400 > i11 || i11 >= 500) {
            return false;
        }
        return true;
    }

    public final boolean isAllFileExist() {
        if (this.status != 10) {
            return isFileExist();
        }
        for (DownloadBean isFileExist : this.seriesList) {
            if (isFileExist.isFileExist()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isAutoPause() {
        return this.isAutoPause;
    }

    public final boolean isCNDError() {
        int i11;
        int i12;
        DownloadException.a aVar = DownloadException.Companion;
        DownloadException downloadException = this.exception;
        if (downloadException != null) {
            i11 = downloadException.getCode();
        } else {
            i11 = 0;
        }
        if (!aVar.c(i11)) {
            DownloadException downloadException2 = this.exception;
            if (downloadException2 != null) {
                i12 = downloadException2.getResponseCode();
            } else {
                i12 = 0;
            }
            if (500 > i12 || i12 >= 600) {
                return false;
            }
        }
        return true;
    }

    public final boolean isCheck() {
        return this.isCheck;
    }

    public final boolean isClosedTransferFailed() {
        return this.isClosedTransferFailed;
    }

    public final boolean isCompleted() {
        if (this.status == 5) {
            return true;
        }
        return false;
    }

    public final boolean isDownloadInSDCard() {
        if (this.rootPathType == 2) {
            return true;
        }
        return false;
    }

    public final boolean isDownloading() {
        int i11 = this.status;
        if (i11 == 1 || i11 == 2) {
            return true;
        }
        return false;
    }

    public final boolean isDownloadingPlay() {
        return this.isDownloadingPlay;
    }

    public final boolean isFileExist() {
        String str = this.path;
        if (str == null || str.length() == 0) {
            return false;
        }
        String str2 = this.path;
        Intrinsics.e(str2);
        if (StringsKt.W(str2, "content", false, 2, (Object) null)) {
            k1.a g11 = k1.a.g(Utils.a(), Uri.parse(this.path));
            if (g11 != null) {
                return g11.e();
            }
        } else {
            String str3 = this.path;
            Intrinsics.e(str3);
            File file = new File(str3);
            if (!file.exists() || file.length() <= 0) {
                return false;
            }
        }
        return true;
    }

    public final boolean isFroYouList() {
        return this.isFroYouList;
    }

    public final boolean isInnerRes() {
        if (this.fileType == 1) {
            return true;
        }
        return false;
    }

    public final boolean isInnerSubjectRes() {
        Long l11;
        if (this.fileType == 1) {
            String str = this.resourceId;
            if (str != null) {
                l11 = StringsKt.x(str);
            } else {
                l11 = null;
            }
            if (l11 != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean isMore() {
        return this.isMore;
    }

    public final boolean isMultiresolution() {
        if (this.multiresolution > 0) {
            return true;
        }
        return false;
    }

    public final boolean isMusic() {
        String str = this.ugcVideoId;
        if (str != null && str.length() != 0) {
            return Intrinsics.c(this.ugcVideoType, HotRankItem.CATE_MUSIC);
        }
        if (this.type == 6) {
            return true;
        }
        return false;
    }

    public final boolean isNoNetError() {
        String str;
        DownloadException downloadException = this.exception;
        if (downloadException != null) {
            str = downloadException.getMessage();
        } else {
            str = null;
        }
        return Intrinsics.c(str, DownloadException.EXCEPTION_MESSAGE_NO_NET);
    }

    public final boolean isOutside() {
        if (this.fileType == 2) {
            return true;
        }
        return false;
    }

    public final boolean isPause() {
        int i11 = this.status;
        if (i11 == 4 || i11 == 6 || i11 == 7 || i11 == 3) {
            return true;
        }
        return false;
    }

    public final boolean isPlaying() {
        return this.isPlaying;
    }

    public final boolean isPreDownload() {
        return this.isPreDownload;
    }

    public final boolean isQuitDPRestart() {
        return this.isQuitDPRestart;
    }

    public final int isRead() {
        return this.isRead;
    }

    public final boolean isRemoved() {
        if (this.status == 7) {
            return true;
        }
        return false;
    }

    public final boolean isSaved() {
        String str;
        String str2 = this.path;
        if (str2 == null || str2.length() == 0) {
            return false;
        }
        String str3 = this.path;
        if (str3 == null || (str = StringsKt.f1(str3, "/", (String) null, 2, (Object) null)) == null) {
            str = "";
        }
        String absolutePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath();
        char c11 = File.separatorChar;
        File file = new File(absolutePath + c11 + "MovieBox", str);
        if (!file.exists() || file.length() <= 0) {
            return false;
        }
        return true;
    }

    public final boolean isSeries() {
        if (this.epse > 0 || this.f52318ep > 0 || this.totalEpisode > 1) {
            return true;
        }
        return false;
    }

    public final boolean isSeriesAllCheck() {
        return this.isSeriesAllCheck;
    }

    public final boolean isSeriesCollection() {
        if (this.status == 10) {
            return true;
        }
        return false;
    }

    public final boolean isShorts() {
        if (this.type == 9) {
            return true;
        }
        return false;
    }

    public final boolean isShotTV() {
        if (this.subjectType == 7 || Intrinsics.c(this.ugcVideoType, "ShortTV")) {
            return true;
        }
        return false;
    }

    public final boolean isStartRequested() {
        return this.isStartRequested;
    }

    public final boolean isStream() {
        return this.isStream;
    }

    public final boolean isStreamVideoDetail() {
        return this.isStreamVideoDetail;
    }

    public final boolean isSupportRanges() {
        if (this.supportRanges == 0) {
            return true;
        }
        return false;
    }

    public final boolean isTransferFailed() {
        return this.isTransferFailed;
    }

    public final boolean isUGCVideo() {
        String str = this.ugcVideoId;
        if ((str == null || str.length() == 0) && (!g.f50097a.b() || isInnerRes())) {
            return false;
        }
        return true;
    }

    public final boolean isUnable() {
        int i11 = this.status;
        if (i11 == 0 || i11 == 7) {
            return false;
        }
        return true;
    }

    public final boolean isVideo() {
        return Companion.b(this.type);
    }

    public boolean isVideoPlaying() {
        return this.isPlaying;
    }

    public final void setAdProvide(TAdListener tAdListener) {
        this.adProvide = tAdListener;
    }

    public final void setAudioListener(f fVar) {
        this.audioListener = fVar;
    }

    public final void setAudioStatus(int i11) {
        this.audioStatus = i11;
    }

    public final void setAutoPause(boolean z10) {
        this.isAutoPause = z10;
    }

    public final void setAverageHueLight(String str) {
        this.averageHueLight = str;
    }

    public final void setCheck(boolean z10) {
        this.isCheck = z10;
    }

    public final void setClosedTransferFailed(boolean z10) {
        this.isClosedTransferFailed = z10;
    }

    public final void setCount(int i11) {
        this.count = i11;
    }

    public final void setCountryName(String str) {
        this.countryName = str;
    }

    public final void setCover(String str) {
        this.cover = str;
    }

    public final void setCreateAt(long j11) {
        this.createAt = j11;
    }

    public final void setCurrentDownloadSpeed(long j11) {
        this.currentDownloadSpeed = j11;
    }

    public final void setCurrentDubLanCode(String str) {
        this.currentDubLanCode = str;
    }

    public final void setCurrentDubLanName(String str) {
        this.currentDubLanName = str;
    }

    public final void setCurrentOffset(long j11) {
        this.currentOffset = j11;
    }

    public final void setDownloadErrorCount(int i11) {
        this.downloadErrorCount = i11;
    }

    public final void setDownloadHeaderSize(long j11) {
        this.downloadHeaderSize = j11;
    }

    public final void setDownloadListener(m0 m0Var) {
        this.downloadListener = m0Var;
    }

    public final void setDownloadRanges(List<DownloadRange> list) {
        Intrinsics.h(list, "<set-?>");
        this.downloadRanges = list;
    }

    public final void setDownloadingPlay(boolean z10) {
        this.isDownloadingPlay = z10;
    }

    public final void setDuration(Long l11) {
        this.duration = l11;
    }

    public final void setEp(int i11) {
        this.f52318ep = i11;
    }

    public final void setEpse(int i11) {
        this.epse = i11;
    }

    public final void setErrorCount(int i11) {
        this.errorCount = i11;
    }

    public final void setException(DownloadException downloadException) {
        this.exception = downloadException;
    }

    public final void setFileType(int i11) {
        this.fileType = i11;
    }

    public final void setFroYouList(boolean z10) {
        this.isFroYouList = z10;
    }

    public final void setGenre(String str) {
        this.genre = str;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setImdbRate(String str) {
        this.imdbRate = str;
    }

    public final void setIndex(int i11) {
        this.index = i11;
    }

    public void setItemType(int i11) {
        this.itemType = i11;
    }

    public final void setKidId(String str) {
        this.kidId = str;
    }

    public final void setLastAdEndTimeStamp(Long l11) {
        this.lastAdEndTimeStamp = l11;
    }

    public final void setLastAdStartTimeStamp(Long l11) {
        this.lastAdStartTimeStamp = l11;
    }

    public final void setLastPageFrom(String str) {
        this.lastPageFrom = str;
    }

    public final void setLastPlayTimeStamp(long j11) {
        this.lastPlayTimeStamp = j11;
    }

    public final void setLastProgress(long j11) {
        this.lastProgress = j11;
    }

    public final void setMore(boolean z10) {
        this.isMore = z10;
    }

    public final void setMultiresolution(int i11) {
        this.multiresolution = i11;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setOps(String str) {
        this.ops = str;
    }

    public final void setOriginData(String str) {
        this.originData = str;
    }

    public final void setPageFrom(String str) {
        this.pageFrom = str;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public final void setPlaying(boolean z10) {
        this.isPlaying = z10;
    }

    public final void setPlayingUrl(String str) {
        Intrinsics.h(str, "<set-?>");
        this.playingUrl = str;
    }

    public final void setPosition(int i11) {
        this.position = i11;
    }

    public final void setPostId(String str) {
        this.postId = str;
    }

    public final void setPreDownload(boolean z10) {
        this.isPreDownload = z10;
    }

    public final void setPreErrorCode(int i11) {
        this.preErrorCode = i11;
    }

    public final void setPreStatus(int i11) {
        this.preStatus = i11;
    }

    public final void setProgress(long j11) {
        this.progress = j11;
    }

    public final void setQuitDPRestart(boolean z10) {
        this.isQuitDPRestart = z10;
    }

    public final void setReDownload(boolean z10) {
        this.reDownload = z10;
    }

    public final void setRead(int i11) {
        this.isRead = i11;
    }

    public final void setReadProgress(long j11) {
        this.readProgress = j11;
    }

    public final void setReleaseDate(String str) {
        this.releaseDate = str;
    }

    public final void setReportStatus(int i11) {
        this.reportStatus = i11;
    }

    public final void setRequestNewSourceCount(int i11) {
        this.requestNewSourceCount = i11;
    }

    public final void setRequireMemberType(Integer num) {
        this.requireMemberType = num;
    }

    public final void setResolution(int i11) {
        this.resolution = i11;
    }

    public final void setResourceId(String str) {
        this.resourceId = str;
    }

    public final void setResourcePosition(int i11) {
        this.resourcePosition = i11;
    }

    public final void setRestartDownloadCount(int i11) {
        this.restartDownloadCount = i11;
    }

    public final void setRestrictLevel(String str) {
        this.restrictLevel = str;
    }

    public final void setRootPath(String str) {
        this.rootPath = str;
    }

    public final void setRootPathType(int i11) {
        this.rootPathType = i11;
    }

    public final void setSe(int i11) {
        this.f52319se = i11;
    }

    public final void setSeNum(Integer num) {
        this.seNum = num;
    }

    public final void setSeriesAllCheck(boolean z10) {
        this.isSeriesAllCheck = z10;
    }

    public final void setSeriesList(List<DownloadBean> list) {
        Intrinsics.h(list, "<set-?>");
        this.seriesList = list;
    }

    public final void setSessionTime(long j11) {
        this.sessionTime = j11;
    }

    public final void setSize(Long l11) {
        this.size = l11;
    }

    public final void setSizeFormat(String str) {
        this.sizeFormat = str;
    }

    public final void setSourceUrl(String str) {
        this.sourceUrl = str;
    }

    public final void setStartRequested(boolean z10) {
        this.isStartRequested = z10;
    }

    public final void setStatus(int i11) {
        this.status = i11;
    }

    public final void setStream(boolean z10) {
        this.isStream = z10;
    }

    public final void setStreamVideoDetail(boolean z10) {
        this.isStreamVideoDetail = z10;
    }

    public final void setSubjectDurationSeconds(Integer num) {
        this.subjectDurationSeconds = num;
    }

    public final void setSubjectId(String str) {
        this.subjectId = str;
    }

    public final void setSubjectName(String str) {
        this.subjectName = str;
    }

    public final void setSubjectType(int i11) {
        this.subjectType = i11;
    }

    public final void setSubtitleIdType(String str) {
        this.subtitleIdType = str;
    }

    public final void setSubtitleList(List<SubtitleBean> list) {
        Intrinsics.h(list, "<set-?>");
        this.subtitleList = list;
    }

    public final void setSubtitleSelectId(String str) {
        this.subtitleSelectId = str;
    }

    public final void setSubtitleStarted(int i11) {
        this.subtitleStarted = i11;
    }

    public final void setSubtitles(String str) {
        this.subtitles = str;
    }

    public final void setSupportRanges(int i11) {
        this.supportRanges = i11;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }

    public final void setThumbnail(String str) {
        this.thumbnail = str;
    }

    public final void setTotalEpisode(int i11) {
        this.totalEpisode = i11;
    }

    public final void setTransferFailed(boolean z10) {
        this.isTransferFailed = z10;
    }

    public final void setType(int i11) {
        this.type = i11;
    }

    public final void setUgcCateLev1Id(Integer num) {
        this.ugcCateLev1Id = num;
    }

    public final void setUgcCateLev2Id(Integer num) {
        this.ugcCateLev2Id = num;
    }

    public final void setUgcCateLev3Id(Integer num) {
        this.ugcCateLev3Id = num;
    }

    public final void setUgcCateLev4Id(Integer num) {
        this.ugcCateLev4Id = num;
    }

    public final void setUgcVideoCollectionId(String str) {
        this.ugcVideoCollectionId = str;
    }

    public final void setUgcVideoCollectionName(String str) {
        this.ugcVideoCollectionName = str;
    }

    public final void setUgcVideoEpTitle(String str) {
        this.ugcVideoEpTitle = str;
    }

    public final void setUgcVideoId(String str) {
        this.ugcVideoId = str;
    }

    public final void setUgcVideoIsVertical(boolean z10) {
        this.ugcVideoIsVertical = z10;
    }

    public final void setUgcVideoName(String str) {
        this.ugcVideoName = str;
    }

    public final void setUgcVideoParentTrackId(String str) {
        this.ugcVideoParentTrackId = str;
    }

    public final void setUgcVideoParentVideoId(String str) {
        this.ugcVideoParentVideoId = str;
    }

    public final void setUgcVideoPosition(Integer num) {
        this.ugcVideoPosition = num;
    }

    public final void setUgcVideoTrackId(String str) {
        this.ugcVideoTrackId = str;
    }

    public final void setUgcVideoType(String str) {
        this.ugcVideoType = str;
    }

    public final void setUpdateTimeStamp(Long l11) {
        this.updateTimeStamp = l11;
    }

    public final void setUploadBy(String str) {
        this.uploadBy = str;
    }

    public final void setUrl(String str) {
        Intrinsics.h(str, "<set-?>");
        this.url = str;
    }

    public final void setUrlCreateAt(long j11) {
        this.urlCreateAt = j11;
    }

    public final void setVideoHeight(int i11) {
        this.videoHeight = i11;
    }

    public void setVideoIsPlaying(boolean z10) {
        this.isPlaying = z10;
    }

    public final void setVideoWidth(int i11) {
        this.videoWidth = i11;
    }

    public final void setVipInfo(VipInfo vipInfo2) {
        this.vipInfo = vipInfo2;
    }

    public final void setWrapNativeManager(TAdditionalListener tAdditionalListener) {
        this.wrapNativeManager = tAdditionalListener;
    }

    public String videoCorner() {
        return null;
    }

    public String videoCoverUrl() {
        return this.cover;
    }

    public Long videoDuration() {
        Long l11 = this.duration;
        if (l11 != null) {
            return Long.valueOf(l11.longValue() / 1000);
        }
        return null;
    }

    public String videoEpTitle() {
        return this.ugcVideoEpTitle;
    }

    public String videoResourceId() {
        return this.resourceId;
    }

    public String videoThumbnail() {
        return this.thumbnail;
    }

    public String videoTitle() {
        return getTitleName();
    }

    public String videoUGCId() {
        String str = this.ugcVideoId;
        if (str == null) {
            return this.resourceId;
        }
        return str;
    }

    public int videoUGCPosition() {
        Integer num = this.ugcVideoPosition;
        if (num != null) {
            return num.intValue();
        }
        return 1;
    }

    public String videoUGCType() {
        return this.ugcVideoType;
    }

    public String videoUGCWatchNum() {
        return null;
    }

    public final void setSupportRanges(boolean z10) {
        this.supportRanges = z10 ^ true ? 1 : 0;
    }

    public static /* synthetic */ void getPreStatus$annotations() {
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ DownloadBean(java.lang.String r94, java.lang.String r95, java.lang.String r96, java.lang.String r97, java.lang.Long r98, java.lang.String r99, java.lang.String r100, java.lang.String r101, java.lang.Long r102, java.lang.Long r103, long r104, int r106, int r107, int r108, long r109, long r111, int r113, int r114, int r115, int r116, int r117, int r118, int r119, int r120, int r121, int r122, int r123, java.lang.String r124, java.lang.String r125, java.lang.String r126, java.lang.String r127, long r128, int r130, int r131, java.lang.String r132, java.lang.String r133, long r134, java.lang.String r136, java.lang.String r137, long r138, int r140, long r141, java.lang.String r143, int r144, java.lang.String r145, java.lang.String r146, boolean r147, boolean r148, int r149, java.lang.String r150, java.lang.Integer r151, java.lang.String r152, java.lang.String r153, java.lang.String r154, java.lang.String r155, java.lang.String r156, java.lang.String r157, java.lang.Integer r158, java.lang.String r159, java.lang.String r160, java.lang.Long r161, java.lang.Long r162, java.lang.String r163, java.lang.String r164, java.lang.String r165, java.lang.String r166, java.lang.String r167, java.lang.Integer r168, java.lang.String r169, java.lang.Integer r170, java.lang.Integer r171, java.lang.Integer r172, java.lang.Integer r173, java.lang.String r174, java.lang.String r175, java.lang.String r176, java.lang.String r177, boolean r178, java.lang.String r179, java.lang.String r180, int r181, int r182, int r183, kotlin.jvm.internal.DefaultConstructorMarker r184) {
        /*
            r93 = this;
            r0 = r181
            r1 = r182
            r2 = r183
            r3 = r0 & 32
            java.lang.String r4 = ""
            if (r3 == 0) goto L_0x000e
            r11 = r4
            goto L_0x0010
        L_0x000e:
            r11 = r99
        L_0x0010:
            r3 = r0 & 64
            if (r3 == 0) goto L_0x0016
            r12 = r4
            goto L_0x0018
        L_0x0016:
            r12 = r100
        L_0x0018:
            r3 = r0 & 128(0x80, float:1.8E-43)
            if (r3 == 0) goto L_0x001e
            r13 = r4
            goto L_0x0020
        L_0x001e:
            r13 = r101
        L_0x0020:
            r3 = r0 & 256(0x100, float:3.59E-43)
            r5 = 0
            if (r3 == 0) goto L_0x002c
            java.lang.Long r3 = java.lang.Long.valueOf(r5)
            r14 = r3
            goto L_0x002e
        L_0x002c:
            r14 = r102
        L_0x002e:
            r3 = r0 & 512(0x200, float:7.17E-43)
            if (r3 == 0) goto L_0x003c
            long r7 = java.lang.System.currentTimeMillis()
            java.lang.Long r3 = java.lang.Long.valueOf(r7)
            r15 = r3
            goto L_0x003e
        L_0x003c:
            r15 = r103
        L_0x003e:
            r3 = r0 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L_0x0045
            r16 = r5
            goto L_0x0047
        L_0x0045:
            r16 = r104
        L_0x0047:
            r3 = r0 & 2048(0x800, float:2.87E-42)
            r7 = 0
            if (r3 == 0) goto L_0x004f
            r18 = r7
            goto L_0x0051
        L_0x004f:
            r18 = r106
        L_0x0051:
            r3 = r0 & 4096(0x1000, float:5.74E-42)
            if (r3 == 0) goto L_0x0058
            r19 = r7
            goto L_0x005a
        L_0x0058:
            r19 = r107
        L_0x005a:
            r3 = r0 & 8192(0x2000, float:1.148E-41)
            if (r3 == 0) goto L_0x0062
            r3 = 2
            r20 = r3
            goto L_0x0064
        L_0x0062:
            r20 = r108
        L_0x0064:
            r3 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r3 == 0) goto L_0x006b
            r21 = r5
            goto L_0x006d
        L_0x006b:
            r21 = r109
        L_0x006d:
            r3 = 32768(0x8000, float:4.5918E-41)
            r8 = r0 & r3
            if (r8 == 0) goto L_0x007b
            long r8 = java.lang.System.currentTimeMillis()
            r23 = r8
            goto L_0x007d
        L_0x007b:
            r23 = r111
        L_0x007d:
            r8 = 65536(0x10000, float:9.1835E-41)
            r9 = r0 & r8
            r10 = 1
            if (r9 == 0) goto L_0x0087
            r25 = r10
            goto L_0x0089
        L_0x0087:
            r25 = r113
        L_0x0089:
            r9 = 131072(0x20000, float:1.83671E-40)
            r26 = r0 & r9
            if (r26 == 0) goto L_0x0092
            r26 = r7
            goto L_0x0094
        L_0x0092:
            r26 = r114
        L_0x0094:
            r27 = 262144(0x40000, float:3.67342E-40)
            r28 = r0 & r27
            if (r28 == 0) goto L_0x009d
            r28 = r7
            goto L_0x009f
        L_0x009d:
            r28 = r115
        L_0x009f:
            r29 = 524288(0x80000, float:7.34684E-40)
            r30 = r0 & r29
            if (r30 == 0) goto L_0x00a8
            r30 = r7
            goto L_0x00aa
        L_0x00a8:
            r30 = r116
        L_0x00aa:
            r31 = 1048576(0x100000, float:1.469368E-39)
            r32 = r0 & r31
            if (r32 == 0) goto L_0x00b3
            r32 = r7
            goto L_0x00b5
        L_0x00b3:
            r32 = r117
        L_0x00b5:
            r33 = 2097152(0x200000, float:2.938736E-39)
            r33 = r0 & r33
            if (r33 == 0) goto L_0x00be
            r33 = r7
            goto L_0x00c0
        L_0x00be:
            r33 = r118
        L_0x00c0:
            r34 = 4194304(0x400000, float:5.877472E-39)
            r34 = r0 & r34
            if (r34 == 0) goto L_0x00c9
            r34 = r7
            goto L_0x00cb
        L_0x00c9:
            r34 = r119
        L_0x00cb:
            r35 = 8388608(0x800000, float:1.1754944E-38)
            r35 = r0 & r35
            if (r35 == 0) goto L_0x00d4
            r35 = r7
            goto L_0x00d6
        L_0x00d4:
            r35 = r120
        L_0x00d6:
            r36 = 16777216(0x1000000, float:2.3509887E-38)
            r36 = r0 & r36
            if (r36 == 0) goto L_0x00df
            r36 = r7
            goto L_0x00e1
        L_0x00df:
            r36 = r121
        L_0x00e1:
            r37 = 33554432(0x2000000, float:9.403955E-38)
            r37 = r0 & r37
            if (r37 == 0) goto L_0x00ea
            r37 = r7
            goto L_0x00ec
        L_0x00ea:
            r37 = r122
        L_0x00ec:
            r38 = 67108864(0x4000000, float:1.5046328E-36)
            r38 = r0 & r38
            if (r38 == 0) goto L_0x00f5
            r38 = r7
            goto L_0x00f7
        L_0x00f5:
            r38 = r123
        L_0x00f7:
            r39 = 134217728(0x8000000, float:3.85186E-34)
            r39 = r0 & r39
            if (r39 == 0) goto L_0x0100
            r39 = r4
            goto L_0x0102
        L_0x0100:
            r39 = r124
        L_0x0102:
            r40 = 268435456(0x10000000, float:2.524355E-29)
            r40 = r0 & r40
            if (r40 == 0) goto L_0x010b
            r40 = r4
            goto L_0x010d
        L_0x010b:
            r40 = r125
        L_0x010d:
            r41 = 536870912(0x20000000, float:1.0842022E-19)
            r41 = r0 & r41
            if (r41 == 0) goto L_0x0116
            r41 = r4
            goto L_0x0118
        L_0x0116:
            r41 = r126
        L_0x0118:
            r42 = 1073741824(0x40000000, float:2.0)
            r42 = r0 & r42
            if (r42 == 0) goto L_0x0121
            r42 = r4
            goto L_0x0123
        L_0x0121:
            r42 = r127
        L_0x0123:
            r43 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r43
            if (r0 == 0) goto L_0x012c
            r43 = r5
            goto L_0x012e
        L_0x012c:
            r43 = r128
        L_0x012e:
            r0 = r1 & 1
            if (r0 == 0) goto L_0x0134
            r0 = r10
            goto L_0x0136
        L_0x0134:
            r0 = r130
        L_0x0136:
            r45 = r1 & 2
            if (r45 == 0) goto L_0x013d
            r45 = r10
            goto L_0x013f
        L_0x013d:
            r45 = r131
        L_0x013f:
            r46 = r1 & 4
            if (r46 == 0) goto L_0x0146
            r46 = r4
            goto L_0x0148
        L_0x0146:
            r46 = r132
        L_0x0148:
            r47 = r1 & 8
            if (r47 == 0) goto L_0x014f
            r47 = r4
            goto L_0x0151
        L_0x014f:
            r47 = r133
        L_0x0151:
            r48 = r1 & 16
            if (r48 == 0) goto L_0x0158
            r48 = r5
            goto L_0x015a
        L_0x0158:
            r48 = r134
        L_0x015a:
            r50 = r1 & 32
            if (r50 == 0) goto L_0x0161
            r50 = r4
            goto L_0x0163
        L_0x0161:
            r50 = r136
        L_0x0163:
            r51 = r1 & 64
            if (r51 == 0) goto L_0x016a
            r51 = r4
            goto L_0x016c
        L_0x016a:
            r51 = r137
        L_0x016c:
            r5 = r1 & 128(0x80, float:1.8E-43)
            if (r5 == 0) goto L_0x0173
            r52 = 0
            goto L_0x0175
        L_0x0173:
            r52 = r138
        L_0x0175:
            r5 = r1 & 256(0x100, float:3.59E-43)
            if (r5 == 0) goto L_0x017c
            r54 = r7
            goto L_0x017e
        L_0x017c:
            r54 = r140
        L_0x017e:
            r5 = r1 & 512(0x200, float:7.17E-43)
            if (r5 == 0) goto L_0x0185
            r55 = 0
            goto L_0x0187
        L_0x0185:
            r55 = r141
        L_0x0187:
            r5 = r1 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L_0x018e
            r57 = r4
            goto L_0x0190
        L_0x018e:
            r57 = r143
        L_0x0190:
            r5 = r1 & 2048(0x800, float:2.87E-42)
            if (r5 == 0) goto L_0x0197
            r58 = r10
            goto L_0x0199
        L_0x0197:
            r58 = r144
        L_0x0199:
            r5 = r1 & 4096(0x1000, float:5.74E-42)
            if (r5 == 0) goto L_0x01a0
            r59 = r4
            goto L_0x01a2
        L_0x01a0:
            r59 = r145
        L_0x01a2:
            r5 = r1 & 8192(0x2000, float:1.148E-41)
            r6 = 0
            if (r5 == 0) goto L_0x01aa
            r60 = r6
            goto L_0x01ac
        L_0x01aa:
            r60 = r146
        L_0x01ac:
            r5 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r5 == 0) goto L_0x01b3
            r61 = r7
            goto L_0x01b5
        L_0x01b3:
            r61 = r147
        L_0x01b5:
            r5 = r1 & r3
            if (r5 == 0) goto L_0x01bc
            r62 = r7
            goto L_0x01be
        L_0x01bc:
            r62 = r148
        L_0x01be:
            r5 = r1 & r8
            if (r5 == 0) goto L_0x01c5
            r63 = r10
            goto L_0x01c7
        L_0x01c5:
            r63 = r149
        L_0x01c7:
            r5 = r1 & r9
            if (r5 == 0) goto L_0x01ce
            r64 = r6
            goto L_0x01d0
        L_0x01ce:
            r64 = r150
        L_0x01d0:
            r5 = r1 & r27
            if (r5 == 0) goto L_0x01db
            java.lang.Integer r5 = java.lang.Integer.valueOf(r7)
            r65 = r5
            goto L_0x01dd
        L_0x01db:
            r65 = r151
        L_0x01dd:
            r5 = r1 & r29
            if (r5 == 0) goto L_0x01e4
            r66 = r6
            goto L_0x01e6
        L_0x01e4:
            r66 = r152
        L_0x01e6:
            r5 = r1 & r31
            if (r5 == 0) goto L_0x01ed
            r67 = r6
            goto L_0x01ef
        L_0x01ed:
            r67 = r153
        L_0x01ef:
            r5 = 2097152(0x200000, float:2.938736E-39)
            r5 = r5 & r1
            if (r5 == 0) goto L_0x01f5
            goto L_0x01f7
        L_0x01f5:
            r4 = r154
        L_0x01f7:
            r5 = 4194304(0x400000, float:5.877472E-39)
            r5 = r5 & r1
            if (r5 == 0) goto L_0x01ff
            r68 = r6
            goto L_0x0201
        L_0x01ff:
            r68 = r155
        L_0x0201:
            r5 = 8388608(0x800000, float:1.1754944E-38)
            r5 = r5 & r1
            if (r5 == 0) goto L_0x0209
            r69 = r6
            goto L_0x020b
        L_0x0209:
            r69 = r156
        L_0x020b:
            r5 = 16777216(0x1000000, float:2.3509887E-38)
            r5 = r5 & r1
            if (r5 == 0) goto L_0x0213
            r70 = r6
            goto L_0x0215
        L_0x0213:
            r70 = r157
        L_0x0215:
            r5 = 33554432(0x2000000, float:9.403955E-38)
            r5 = r5 & r1
            if (r5 == 0) goto L_0x0221
            java.lang.Integer r5 = java.lang.Integer.valueOf(r7)
            r71 = r5
            goto L_0x0223
        L_0x0221:
            r71 = r158
        L_0x0223:
            r5 = 67108864(0x4000000, float:1.5046328E-36)
            r5 = r5 & r1
            if (r5 == 0) goto L_0x022b
            r72 = r6
            goto L_0x022d
        L_0x022b:
            r72 = r159
        L_0x022d:
            r5 = 134217728(0x8000000, float:3.85186E-34)
            r5 = r5 & r1
            if (r5 == 0) goto L_0x0235
            r73 = r6
            goto L_0x0237
        L_0x0235:
            r73 = r160
        L_0x0237:
            r5 = 268435456(0x10000000, float:2.524355E-29)
            r5 = r5 & r1
            if (r5 == 0) goto L_0x023f
            r74 = r6
            goto L_0x0241
        L_0x023f:
            r74 = r161
        L_0x0241:
            r5 = 536870912(0x20000000, float:1.0842022E-19)
            r5 = r5 & r1
            if (r5 == 0) goto L_0x0249
            r75 = r6
            goto L_0x024b
        L_0x0249:
            r75 = r162
        L_0x024b:
            r5 = 1073741824(0x40000000, float:2.0)
            r5 = r5 & r1
            if (r5 == 0) goto L_0x0253
            r76 = r6
            goto L_0x0255
        L_0x0253:
            r76 = r163
        L_0x0255:
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r5
            if (r1 == 0) goto L_0x025c
            r1 = r6
            goto L_0x025e
        L_0x025c:
            r1 = r164
        L_0x025e:
            r5 = r2 & 1
            if (r5 == 0) goto L_0x0265
            r77 = r6
            goto L_0x0267
        L_0x0265:
            r77 = r165
        L_0x0267:
            r5 = r2 & 2
            if (r5 == 0) goto L_0x026e
            r78 = r6
            goto L_0x0270
        L_0x026e:
            r78 = r166
        L_0x0270:
            r5 = r2 & 4
            if (r5 == 0) goto L_0x0277
            r79 = r6
            goto L_0x0279
        L_0x0277:
            r79 = r167
        L_0x0279:
            r5 = r2 & 8
            if (r5 == 0) goto L_0x0280
            r80 = r6
            goto L_0x0282
        L_0x0280:
            r80 = r168
        L_0x0282:
            r5 = r2 & 16
            if (r5 == 0) goto L_0x0289
            r81 = r6
            goto L_0x028b
        L_0x0289:
            r81 = r169
        L_0x028b:
            r5 = r2 & 32
            if (r5 == 0) goto L_0x0292
            r82 = r6
            goto L_0x0294
        L_0x0292:
            r82 = r170
        L_0x0294:
            r5 = r2 & 64
            if (r5 == 0) goto L_0x029b
            r83 = r6
            goto L_0x029d
        L_0x029b:
            r83 = r171
        L_0x029d:
            r5 = r2 & 128(0x80, float:1.8E-43)
            if (r5 == 0) goto L_0x02a4
            r84 = r6
            goto L_0x02a6
        L_0x02a4:
            r84 = r172
        L_0x02a6:
            r5 = r2 & 256(0x100, float:3.59E-43)
            if (r5 == 0) goto L_0x02ad
            r85 = r6
            goto L_0x02af
        L_0x02ad:
            r85 = r173
        L_0x02af:
            r5 = r2 & 512(0x200, float:7.17E-43)
            if (r5 == 0) goto L_0x02b6
            r86 = r6
            goto L_0x02b8
        L_0x02b6:
            r86 = r174
        L_0x02b8:
            r5 = r2 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L_0x02bf
            r87 = r6
            goto L_0x02c1
        L_0x02bf:
            r87 = r175
        L_0x02c1:
            r5 = r2 & 2048(0x800, float:2.87E-42)
            if (r5 == 0) goto L_0x02c8
            r88 = r6
            goto L_0x02ca
        L_0x02c8:
            r88 = r176
        L_0x02ca:
            r5 = r2 & 4096(0x1000, float:5.74E-42)
            if (r5 == 0) goto L_0x02d1
            r89 = r6
            goto L_0x02d3
        L_0x02d1:
            r89 = r177
        L_0x02d3:
            r5 = r2 & 8192(0x2000, float:1.148E-41)
            if (r5 == 0) goto L_0x02da
            r90 = r7
            goto L_0x02dc
        L_0x02da:
            r90 = r178
        L_0x02dc:
            r5 = r2 & 16384(0x4000, float:2.2959E-41)
            if (r5 == 0) goto L_0x02e3
            r91 = r6
            goto L_0x02e5
        L_0x02e3:
            r91 = r179
        L_0x02e5:
            r2 = r2 & r3
            if (r2 == 0) goto L_0x02eb
            r92 = r6
            goto L_0x02ed
        L_0x02eb:
            r92 = r180
        L_0x02ed:
            r5 = r93
            r6 = r94
            r7 = r95
            r8 = r96
            r9 = r97
            r10 = r98
            r27 = r28
            r28 = r30
            r29 = r32
            r30 = r33
            r31 = r34
            r32 = r35
            r33 = r36
            r34 = r37
            r35 = r38
            r36 = r39
            r37 = r40
            r38 = r41
            r39 = r42
            r40 = r43
            r42 = r0
            r43 = r45
            r44 = r46
            r45 = r47
            r46 = r48
            r48 = r50
            r49 = r51
            r50 = r52
            r52 = r54
            r53 = r55
            r55 = r57
            r56 = r58
            r57 = r59
            r58 = r60
            r59 = r61
            r60 = r62
            r61 = r63
            r62 = r64
            r63 = r65
            r64 = r66
            r65 = r67
            r66 = r4
            r67 = r68
            r68 = r69
            r69 = r70
            r70 = r71
            r71 = r72
            r72 = r73
            r73 = r74
            r74 = r75
            r75 = r76
            r76 = r1
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r18, r19, r20, r21, r23, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r42, r43, r44, r45, r46, r48, r49, r50, r52, r53, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.download.DownloadBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Long, java.lang.String, java.lang.String, java.lang.String, java.lang.Long, java.lang.Long, long, int, int, int, long, long, int, int, int, int, int, int, int, int, int, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, int, int, java.lang.String, java.lang.String, long, java.lang.String, java.lang.String, long, int, long, java.lang.String, int, java.lang.String, java.lang.String, boolean, boolean, int, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.Long, java.lang.Long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, int, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
