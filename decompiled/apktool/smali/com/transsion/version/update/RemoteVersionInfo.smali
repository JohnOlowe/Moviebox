.class public final Lcom/transsion/version/update/RemoteVersionInfo;
.super Ljava/lang/Object;
.source "source.java"

# interfaces
.implements Landroid/os/Parcelable;


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\"\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0087\u0008\u0018\u00002\u00020\u0001B}\u0012\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0008\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u0006\u0012\n\u0008\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\'\u001a\u00020\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u0006H\u00c6\u0003J\t\u0010)\u001a\u00020\u0006H\u00c6\u0003J\t\u0010*\u001a\u00020\tH\u00c6\u0003J\t\u0010+\u001a\u00020\u0006H\u00c6\u0003J\t\u0010,\u001a\u00020\tH\u00c6\u0003J\t\u0010-\u001a\u00020\u0006H\u00c6\u0003J\t\u0010.\u001a\u00020\tH\u00c6\u0003J\t\u0010/\u001a\u00020\u0006H\u00c6\u0003J\t\u00100\u001a\u00020\u0006H\u00c6\u0003J\t\u00101\u001a\u00020\u0006H\u00c6\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0012H\u00c6\u0003J\u008d\u0001\u00103\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0008\u001a\u00020\t2\u0008\u0008\u0002\u0010\n\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u000b\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u00062\u0008\u0008\u0002\u0010\r\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u00062\n\u0008\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u00c6\u0001J\u0006\u00104\u001a\u000205J\u0013\u00106\u001a\u00020\u00032\u0008\u00107\u001a\u0004\u0018\u000108H\u00d6\u0003J\t\u00109\u001a\u000205H\u00d6\u0001J\t\u0010:\u001a\u00020\u0006H\u00d6\u0001J\u0016\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u000205R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001a\u0010\u0019R\u0011\u0010\u0008\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001b\u0010\u001cR\u0011\u0010\n\u001a\u00020\u0006\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001d\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001e\u0010\u001cR\u0011\u0010\u000c\u001a\u00020\u0006\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001f\u0010\u0019R\u0011\u0010\r\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008 \u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u0006\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008!\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0006\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\"\u0010\u0019R\u0011\u0010\u0010\u001a\u00020\u0006\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008#\u0010\u0019R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008$\u0010%\u00a8\u0006@"
    }
    d2 = {
        "Lcom/transsion/version/update/RemoteVersionInfo;",
        "Landroid/os/Parcelable;",
        "hasUpdate",
        "",
        "forceUpdate",
        "patchUrl",
        "",
        "patchMd5",
        "patchSize",
        "",
        "installPkgUrl",
        "installPkgVersionCode",
        "installPkgMd5",
        "installPkgSize",
        "updateType",
        "appStoreUrl",
        "webDownloadUrl",
        "noticeConfig",
        "Lcom/transsion/version/update/NoticeConfig;",
        "<init>",
        "(ZZLjava/lang/String;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/version/update/NoticeConfig;)V",
        "getHasUpdate",
        "()Z",
        "getForceUpdate",
        "getPatchUrl",
        "()Ljava/lang/String;",
        "getPatchMd5",
        "getPatchSize",
        "()J",
        "getInstallPkgUrl",
        "getInstallPkgVersionCode",
        "getInstallPkgMd5",
        "getInstallPkgSize",
        "getUpdateType",
        "getAppStoreUrl",
        "getWebDownloadUrl",
        "getNoticeConfig",
        "()Lcom/transsion/version/update/NoticeConfig;",
        "component1",
        "component2",
        "component3",
        "component4",
        "component5",
        "component6",
        "component7",
        "component8",
        "component9",
        "component10",
        "component11",
        "component12",
        "component13",
        "copy",
        "describeContents",
        "",
        "equals",
        "other",
        "",
        "hashCode",
        "toString",
        "writeToParcel",
        "",
        "dest",
        "Landroid/os/Parcel;",
        "flags",
        "Update_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/transsion/version/update/RemoteVersionInfo;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final appStoreUrl:Ljava/lang/String;

.field private final forceUpdate:Z

.field private final hasUpdate:Z

.field private final installPkgMd5:Ljava/lang/String;

.field private final installPkgSize:J

.field private final installPkgUrl:Ljava/lang/String;

.field private final installPkgVersionCode:J

.field private final noticeConfig:Lcom/transsion/version/update/NoticeConfig;

.field private final patchMd5:Ljava/lang/String;

.field private final patchSize:J

.field private final patchUrl:Ljava/lang/String;

.field private final updateType:Ljava/lang/String;

.field private final webDownloadUrl:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    .line 2
    new-instance v0, Lcom/transsion/version/update/RemoteVersionInfo$a;

    .line 3
    .line 4
    .line 5
    invoke-direct {v0}, Lcom/transsion/version/update/RemoteVersionInfo$a;-><init>()V

    .line 6
    .line 7
    sput-object v0, Lcom/transsion/version/update/RemoteVersionInfo;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 8
    return-void
.end method

.method public constructor <init>(ZZLjava/lang/String;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/version/update/NoticeConfig;)V
    .locals 9

    move-object v0, p0

    move-object v1, p3

    move-object v2, p4

    move-object/from16 v3, p7

    move-object/from16 v4, p10

    move-object/from16 v5, p13

    move-object/from16 v6, p14

    move-object/from16 v7, p15

    const-string v8, "patchUrl"

    invoke-static {p3, v8}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "patchMd5"

    invoke-static {p4, v8}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "installPkgUrl"

    invoke-static {v3, v8}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "installPkgMd5"

    invoke-static {v4, v8}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "updateType"

    invoke-static {v5, v8}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "appStoreUrl"

    invoke-static {v6, v8}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "webDownloadUrl"

    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    move v8, p1

    .line 2
    iput-boolean v8, v0, Lcom/transsion/version/update/RemoteVersionInfo;->hasUpdate:Z

    move v8, p2

    .line 3
    iput-boolean v8, v0, Lcom/transsion/version/update/RemoteVersionInfo;->forceUpdate:Z

    .line 4
    iput-object v1, v0, Lcom/transsion/version/update/RemoteVersionInfo;->patchUrl:Ljava/lang/String;

    .line 5
    iput-object v2, v0, Lcom/transsion/version/update/RemoteVersionInfo;->patchMd5:Ljava/lang/String;

    move-wide v1, p5

    .line 6
    iput-wide v1, v0, Lcom/transsion/version/update/RemoteVersionInfo;->patchSize:J

    .line 7
    iput-object v3, v0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgUrl:Ljava/lang/String;

    move-wide/from16 v1, p8

    .line 8
    iput-wide v1, v0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgVersionCode:J

    .line 9
    iput-object v4, v0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgMd5:Ljava/lang/String;

    move-wide/from16 v1, p11

    .line 10
    iput-wide v1, v0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgSize:J

    .line 11
    iput-object v5, v0, Lcom/transsion/version/update/RemoteVersionInfo;->updateType:Ljava/lang/String;

    .line 12
    iput-object v6, v0, Lcom/transsion/version/update/RemoteVersionInfo;->appStoreUrl:Ljava/lang/String;

    .line 13
    iput-object v7, v0, Lcom/transsion/version/update/RemoteVersionInfo;->webDownloadUrl:Ljava/lang/String;

    move-object/from16 v1, p16

    .line 14
    iput-object v1, v0, Lcom/transsion/version/update/RemoteVersionInfo;->noticeConfig:Lcom/transsion/version/update/NoticeConfig;

    return-void
.end method

.method public synthetic constructor <init>(ZZLjava/lang/String;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/version/update/NoticeConfig;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 20

    move/from16 v0, p17

    and-int/lit8 v1, v0, 0x1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move v4, v2

    goto :goto_0

    :cond_0
    move/from16 v4, p1

    :goto_0
    and-int/lit8 v1, v0, 0x2

    if-eqz v1, :cond_1

    move v5, v2

    goto :goto_1

    :cond_1
    move/from16 v5, p2

    :goto_1
    and-int/lit16 v1, v0, 0x200

    if-eqz v1, :cond_2

    .line 15
    invoke-static {}, Lcom/transsion/version/update/b;->a()Ljava/lang/String;

    move-result-object v1

    move-object/from16 v16, v1

    goto :goto_2

    :cond_2
    move-object/from16 v16, p13

    :goto_2
    and-int/lit16 v1, v0, 0x400

    .line 16
    const-string v2, ""

    if-eqz v1, :cond_3

    move-object/from16 v17, v2

    goto :goto_3

    :cond_3
    move-object/from16 v17, p14

    :goto_3
    and-int/lit16 v1, v0, 0x800

    if-eqz v1, :cond_4

    move-object/from16 v18, v2

    goto :goto_4

    :cond_4
    move-object/from16 v18, p15

    :goto_4
    and-int/lit16 v0, v0, 0x1000

    if-eqz v0, :cond_5

    const/4 v0, 0x0

    move-object/from16 v19, v0

    goto :goto_5

    :cond_5
    move-object/from16 v19, p16

    :goto_5
    move-object/from16 v3, p0

    move-object/from16 v6, p3

    move-object/from16 v7, p4

    move-wide/from16 v8, p5

    move-object/from16 v10, p7

    move-wide/from16 v11, p8

    move-object/from16 v13, p10

    move-wide/from16 v14, p11

    invoke-direct/range {v3 .. v19}, Lcom/transsion/version/update/RemoteVersionInfo;-><init>(ZZLjava/lang/String;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/version/update/NoticeConfig;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/transsion/version/update/RemoteVersionInfo;ZZLjava/lang/String;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/version/update/NoticeConfig;ILjava/lang/Object;)Lcom/transsion/version/update/RemoteVersionInfo;
    .locals 16

    .line 1
    .line 2
    move-object/from16 v0, p0

    .line 3
    .line 4
    move/from16 v1, p17

    .line 5
    .line 6
    and-int/lit8 v2, v1, 0x1

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    iget-boolean v2, v0, Lcom/transsion/version/update/RemoteVersionInfo;->hasUpdate:Z

    .line 11
    goto :goto_0

    .line 12
    .line 13
    :cond_0
    move/from16 v2, p1

    .line 14
    .line 15
    :goto_0
    and-int/lit8 v3, v1, 0x2

    .line 16
    .line 17
    if-eqz v3, :cond_1

    .line 18
    .line 19
    iget-boolean v3, v0, Lcom/transsion/version/update/RemoteVersionInfo;->forceUpdate:Z

    .line 20
    goto :goto_1

    .line 21
    .line 22
    :cond_1
    move/from16 v3, p2

    .line 23
    .line 24
    :goto_1
    and-int/lit8 v4, v1, 0x4

    .line 25
    .line 26
    if-eqz v4, :cond_2

    .line 27
    .line 28
    iget-object v4, v0, Lcom/transsion/version/update/RemoteVersionInfo;->patchUrl:Ljava/lang/String;

    .line 29
    goto :goto_2

    .line 30
    .line 31
    :cond_2
    move-object/from16 v4, p3

    .line 32
    .line 33
    :goto_2
    and-int/lit8 v5, v1, 0x8

    .line 34
    .line 35
    if-eqz v5, :cond_3

    .line 36
    .line 37
    iget-object v5, v0, Lcom/transsion/version/update/RemoteVersionInfo;->patchMd5:Ljava/lang/String;

    .line 38
    goto :goto_3

    .line 39
    .line 40
    :cond_3
    move-object/from16 v5, p4

    .line 41
    .line 42
    :goto_3
    and-int/lit8 v6, v1, 0x10

    .line 43
    .line 44
    if-eqz v6, :cond_4

    .line 45
    .line 46
    iget-wide v6, v0, Lcom/transsion/version/update/RemoteVersionInfo;->patchSize:J

    .line 47
    goto :goto_4

    .line 48
    .line 49
    :cond_4
    move-wide/from16 v6, p5

    .line 50
    .line 51
    :goto_4
    and-int/lit8 v8, v1, 0x20

    .line 52
    .line 53
    if-eqz v8, :cond_5

    .line 54
    .line 55
    iget-object v8, v0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgUrl:Ljava/lang/String;

    .line 56
    goto :goto_5

    .line 57
    .line 58
    :cond_5
    move-object/from16 v8, p7

    .line 59
    .line 60
    :goto_5
    and-int/lit8 v9, v1, 0x40

    .line 61
    .line 62
    if-eqz v9, :cond_6

    .line 63
    .line 64
    iget-wide v9, v0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgVersionCode:J

    .line 65
    goto :goto_6

    .line 66
    .line 67
    :cond_6
    move-wide/from16 v9, p8

    .line 68
    .line 69
    :goto_6
    and-int/lit16 v11, v1, 0x80

    .line 70
    .line 71
    if-eqz v11, :cond_7

    .line 72
    .line 73
    iget-object v11, v0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgMd5:Ljava/lang/String;

    .line 74
    goto :goto_7

    .line 75
    .line 76
    :cond_7
    move-object/from16 v11, p10

    .line 77
    .line 78
    :goto_7
    and-int/lit16 v12, v1, 0x100

    .line 79
    .line 80
    if-eqz v12, :cond_8

    .line 81
    .line 82
    iget-wide v12, v0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgSize:J

    .line 83
    goto :goto_8

    .line 84
    .line 85
    :cond_8
    move-wide/from16 v12, p11

    .line 86
    .line 87
    :goto_8
    and-int/lit16 v14, v1, 0x200

    .line 88
    .line 89
    if-eqz v14, :cond_9

    .line 90
    .line 91
    iget-object v14, v0, Lcom/transsion/version/update/RemoteVersionInfo;->updateType:Ljava/lang/String;

    .line 92
    goto :goto_9

    .line 93
    .line 94
    :cond_9
    move-object/from16 v14, p13

    .line 95
    .line 96
    :goto_9
    and-int/lit16 v15, v1, 0x400

    .line 97
    .line 98
    if-eqz v15, :cond_a

    .line 99
    .line 100
    iget-object v15, v0, Lcom/transsion/version/update/RemoteVersionInfo;->appStoreUrl:Ljava/lang/String;

    .line 101
    goto :goto_a

    .line 102
    .line 103
    :cond_a
    move-object/from16 v15, p14

    .line 104
    .line 105
    :goto_a
    move-object/from16 p14, v15

    .line 106
    .line 107
    and-int/lit16 v15, v1, 0x800

    .line 108
    .line 109
    if-eqz v15, :cond_b

    .line 110
    .line 111
    iget-object v15, v0, Lcom/transsion/version/update/RemoteVersionInfo;->webDownloadUrl:Ljava/lang/String;

    .line 112
    goto :goto_b

    .line 113
    .line 114
    :cond_b
    move-object/from16 v15, p15

    .line 115
    .line 116
    :goto_b
    and-int/lit16 v1, v1, 0x1000

    .line 117
    .line 118
    if-eqz v1, :cond_c

    .line 119
    .line 120
    iget-object v1, v0, Lcom/transsion/version/update/RemoteVersionInfo;->noticeConfig:Lcom/transsion/version/update/NoticeConfig;

    .line 121
    goto :goto_c

    .line 122
    .line 123
    :cond_c
    move-object/from16 v1, p16

    .line 124
    .line 125
    :goto_c
    move/from16 p1, v2

    .line 126
    .line 127
    move/from16 p2, v3

    .line 128
    .line 129
    move-object/from16 p3, v4

    .line 130
    .line 131
    move-object/from16 p4, v5

    .line 132
    .line 133
    move-wide/from16 p5, v6

    .line 134
    .line 135
    move-object/from16 p7, v8

    .line 136
    .line 137
    move-wide/from16 p8, v9

    .line 138
    .line 139
    move-object/from16 p10, v11

    .line 140
    .line 141
    move-wide/from16 p11, v12

    .line 142
    .line 143
    move-object/from16 p13, v14

    .line 144
    .line 145
    move-object/from16 p15, v15

    .line 146
    .line 147
    move-object/from16 p16, v1

    .line 148
    .line 149
    .line 150
    invoke-virtual/range {p0 .. p16}, Lcom/transsion/version/update/RemoteVersionInfo;->copy(ZZLjava/lang/String;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/version/update/NoticeConfig;)Lcom/transsion/version/update/RemoteVersionInfo;

    .line 151
    move-result-object v0

    .line 152
    return-object v0
.end method


# virtual methods
.method public final component1()Z
    .locals 1

    .line 1
    .line 2
    iget-boolean v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->hasUpdate:Z

    .line 3
    return v0
.end method

.method public final component10()Ljava/lang/String;
    .locals 1

    .line 1
    .line 2
    iget-object v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->updateType:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final component11()Ljava/lang/String;
    .locals 1

    .line 1
    .line 2
    iget-object v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->appStoreUrl:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final component12()Ljava/lang/String;
    .locals 1

    .line 1
    .line 2
    iget-object v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->webDownloadUrl:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final component13()Lcom/transsion/version/update/NoticeConfig;
    .locals 1

    .line 1
    .line 2
    iget-object v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->noticeConfig:Lcom/transsion/version/update/NoticeConfig;

    .line 3
    return-object v0
.end method

.method public final component2()Z
    .locals 1

    .line 1
    .line 2
    iget-boolean v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->forceUpdate:Z

    .line 3
    return v0
.end method

.method public final component3()Ljava/lang/String;
    .locals 1

    .line 1
    .line 2
    iget-object v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->patchUrl:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final component4()Ljava/lang/String;
    .locals 1

    .line 1
    .line 2
    iget-object v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->patchMd5:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final component5()J
    .locals 2

    .line 1
    .line 2
    iget-wide v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->patchSize:J

    .line 3
    return-wide v0
.end method

.method public final component6()Ljava/lang/String;
    .locals 1

    .line 1
    .line 2
    iget-object v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgUrl:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final component7()J
    .locals 2

    .line 1
    .line 2
    iget-wide v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgVersionCode:J

    .line 3
    return-wide v0
.end method

.method public final component8()Ljava/lang/String;
    .locals 1

    .line 1
    .line 2
    iget-object v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgMd5:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final component9()J
    .locals 2

    .line 1
    .line 2
    iget-wide v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgSize:J

    .line 3
    return-wide v0
.end method

.method public final copy(ZZLjava/lang/String;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/version/update/NoticeConfig;)Lcom/transsion/version/update/RemoteVersionInfo;
    .locals 18

    .line 1
    .line 2
    move/from16 v1, p1

    .line 3
    .line 4
    move/from16 v2, p2

    .line 5
    .line 6
    move-object/from16 v3, p3

    .line 7
    .line 8
    move-object/from16 v4, p4

    .line 9
    .line 10
    move-wide/from16 v5, p5

    .line 11
    .line 12
    move-object/from16 v7, p7

    .line 13
    .line 14
    move-wide/from16 v8, p8

    .line 15
    .line 16
    move-object/from16 v10, p10

    .line 17
    .line 18
    move-wide/from16 v11, p11

    .line 19
    .line 20
    move-object/from16 v13, p13

    .line 21
    .line 22
    move-object/from16 v14, p14

    .line 23
    .line 24
    move-object/from16 v15, p15

    .line 25
    .line 26
    move-object/from16 v16, p16

    .line 27
    .line 28
    const-string v0, "patchUrl"

    .line 29
    .line 30
    move-object/from16 v1, p3

    .line 31
    .line 32
    .line 33
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    const-string v0, "patchMd5"

    .line 36
    .line 37
    move-object/from16 v1, p4

    .line 38
    .line 39
    .line 40
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    const-string v0, "installPkgUrl"

    .line 43
    .line 44
    move-object/from16 v1, p7

    .line 45
    .line 46
    .line 47
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    const-string v0, "installPkgMd5"

    .line 50
    .line 51
    move-object/from16 v1, p10

    .line 52
    .line 53
    .line 54
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    const-string v0, "updateType"

    .line 57
    .line 58
    move-object/from16 v1, p13

    .line 59
    .line 60
    .line 61
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    const-string v0, "appStoreUrl"

    .line 64
    .line 65
    move-object/from16 v1, p14

    .line 66
    .line 67
    .line 68
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    const-string v0, "webDownloadUrl"

    .line 71
    .line 72
    move-object/from16 v1, p15

    .line 73
    .line 74
    .line 75
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    new-instance v17, Lcom/transsion/version/update/RemoteVersionInfo;

    .line 78
    .line 79
    move-object/from16 v0, v17

    .line 80
    .line 81
    move/from16 v1, p1

    .line 82
    .line 83
    .line 84
    invoke-direct/range {v0 .. v16}, Lcom/transsion/version/update/RemoteVersionInfo;-><init>(ZZLjava/lang/String;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/version/update/NoticeConfig;)V

    .line 85
    return-object v17
.end method

.method public final describeContents()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    .line 3
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    .line 6
    :cond_0
    instance-of v1, p1, Lcom/transsion/version/update/RemoteVersionInfo;

    .line 7
    const/4 v2, 0x0

    .line 8
    .line 9
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    .line 12
    :cond_1
    check-cast p1, Lcom/transsion/version/update/RemoteVersionInfo;

    .line 13
    .line 14
    iget-boolean v1, p0, Lcom/transsion/version/update/RemoteVersionInfo;->hasUpdate:Z

    .line 15
    .line 16
    iget-boolean v3, p1, Lcom/transsion/version/update/RemoteVersionInfo;->hasUpdate:Z

    .line 17
    .line 18
    if-eq v1, v3, :cond_2

    .line 19
    return v2

    .line 20
    .line 21
    :cond_2
    iget-boolean v1, p0, Lcom/transsion/version/update/RemoteVersionInfo;->forceUpdate:Z

    .line 22
    .line 23
    iget-boolean v3, p1, Lcom/transsion/version/update/RemoteVersionInfo;->forceUpdate:Z

    .line 24
    .line 25
    if-eq v1, v3, :cond_3

    .line 26
    return v2

    .line 27
    .line 28
    :cond_3
    iget-object v1, p0, Lcom/transsion/version/update/RemoteVersionInfo;->patchUrl:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v3, p1, Lcom/transsion/version/update/RemoteVersionInfo;->patchUrl:Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    move-result v1

    .line 35
    .line 36
    if-nez v1, :cond_4

    .line 37
    return v2

    .line 38
    .line 39
    :cond_4
    iget-object v1, p0, Lcom/transsion/version/update/RemoteVersionInfo;->patchMd5:Ljava/lang/String;

    .line 40
    .line 41
    iget-object v3, p1, Lcom/transsion/version/update/RemoteVersionInfo;->patchMd5:Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 45
    move-result v1

    .line 46
    .line 47
    if-nez v1, :cond_5

    .line 48
    return v2

    .line 49
    .line 50
    :cond_5
    iget-wide v3, p0, Lcom/transsion/version/update/RemoteVersionInfo;->patchSize:J

    .line 51
    .line 52
    iget-wide v5, p1, Lcom/transsion/version/update/RemoteVersionInfo;->patchSize:J

    .line 53
    .line 54
    cmp-long v1, v3, v5

    .line 55
    .line 56
    if-eqz v1, :cond_6

    .line 57
    return v2

    .line 58
    .line 59
    :cond_6
    iget-object v1, p0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgUrl:Ljava/lang/String;

    .line 60
    .line 61
    iget-object v3, p1, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgUrl:Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    move-result v1

    .line 66
    .line 67
    if-nez v1, :cond_7

    .line 68
    return v2

    .line 69
    .line 70
    :cond_7
    iget-wide v3, p0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgVersionCode:J

    .line 71
    .line 72
    iget-wide v5, p1, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgVersionCode:J

    .line 73
    .line 74
    cmp-long v1, v3, v5

    .line 75
    .line 76
    if-eqz v1, :cond_8

    .line 77
    return v2

    .line 78
    .line 79
    :cond_8
    iget-object v1, p0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgMd5:Ljava/lang/String;

    .line 80
    .line 81
    iget-object v3, p1, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgMd5:Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 85
    move-result v1

    .line 86
    .line 87
    if-nez v1, :cond_9

    .line 88
    return v2

    .line 89
    .line 90
    :cond_9
    iget-wide v3, p0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgSize:J

    .line 91
    .line 92
    iget-wide v5, p1, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgSize:J

    .line 93
    .line 94
    cmp-long v1, v3, v5

    .line 95
    .line 96
    if-eqz v1, :cond_a

    .line 97
    return v2

    .line 98
    .line 99
    :cond_a
    iget-object v1, p0, Lcom/transsion/version/update/RemoteVersionInfo;->updateType:Ljava/lang/String;

    .line 100
    .line 101
    iget-object v3, p1, Lcom/transsion/version/update/RemoteVersionInfo;->updateType:Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 105
    move-result v1

    .line 106
    .line 107
    if-nez v1, :cond_b

    .line 108
    return v2

    .line 109
    .line 110
    :cond_b
    iget-object v1, p0, Lcom/transsion/version/update/RemoteVersionInfo;->appStoreUrl:Ljava/lang/String;

    .line 111
    .line 112
    iget-object v3, p1, Lcom/transsion/version/update/RemoteVersionInfo;->appStoreUrl:Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 116
    move-result v1

    .line 117
    .line 118
    if-nez v1, :cond_c

    .line 119
    return v2

    .line 120
    .line 121
    :cond_c
    iget-object v1, p0, Lcom/transsion/version/update/RemoteVersionInfo;->webDownloadUrl:Ljava/lang/String;

    .line 122
    .line 123
    iget-object v3, p1, Lcom/transsion/version/update/RemoteVersionInfo;->webDownloadUrl:Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 127
    move-result v1

    .line 128
    .line 129
    if-nez v1, :cond_d

    .line 130
    return v2

    .line 131
    .line 132
    :cond_d
    iget-object v1, p0, Lcom/transsion/version/update/RemoteVersionInfo;->noticeConfig:Lcom/transsion/version/update/NoticeConfig;

    .line 133
    .line 134
    iget-object p1, p1, Lcom/transsion/version/update/RemoteVersionInfo;->noticeConfig:Lcom/transsion/version/update/NoticeConfig;

    .line 135
    .line 136
    .line 137
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 138
    move-result p1

    .line 139
    .line 140
    if-nez p1, :cond_e

    .line 141
    return v2

    .line 142
    :cond_e
    return v0
.end method

.method public final getAppStoreUrl()Ljava/lang/String;
    .locals 1

    .line 1
    .line 2
    iget-object v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->appStoreUrl:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final getForceUpdate()Z
    .locals 1

    const/4 v0, 0x0

    return v0

    .line 1
    .line 2
    iget-boolean v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->forceUpdate:Z

    .line 3
    return v0
.end method

.method public final getHasUpdate()Z
    .locals 1

    const/4 v0, 0x0

    return v0

    .line 1
    .line 2
    iget-boolean v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->hasUpdate:Z

    .line 3
    return v0
.end method

.method public final getInstallPkgMd5()Ljava/lang/String;
    .locals 1

    .line 1
    .line 2
    iget-object v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgMd5:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final getInstallPkgSize()J
    .locals 2

    .line 1
    .line 2
    iget-wide v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgSize:J

    .line 3
    return-wide v0
.end method

.method public final getInstallPkgUrl()Ljava/lang/String;
    .locals 1

    .line 1
    .line 2
    iget-object v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgUrl:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final getInstallPkgVersionCode()J
    .locals 2

    .line 1
    .line 2
    iget-wide v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgVersionCode:J

    .line 3
    return-wide v0
.end method

.method public final getNoticeConfig()Lcom/transsion/version/update/NoticeConfig;
    .locals 1

    .line 1
    .line 2
    iget-object v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->noticeConfig:Lcom/transsion/version/update/NoticeConfig;

    .line 3
    return-object v0
.end method

.method public final getPatchMd5()Ljava/lang/String;
    .locals 1

    .line 1
    .line 2
    iget-object v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->patchMd5:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final getPatchSize()J
    .locals 2

    .line 1
    .line 2
    iget-wide v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->patchSize:J

    .line 3
    return-wide v0
.end method

.method public final getPatchUrl()Ljava/lang/String;
    .locals 1

    .line 1
    .line 2
    iget-object v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->patchUrl:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final getUpdateType()Ljava/lang/String;
    .locals 1

    .line 1
    .line 2
    iget-object v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->updateType:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final getWebDownloadUrl()Ljava/lang/String;
    .locals 1

    .line 1
    .line 2
    iget-object v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->webDownloadUrl:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    .line 2
    iget-boolean v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->hasUpdate:Z

    .line 3
    .line 4
    .line 5
    invoke-static {v0}, Landroidx/compose/foundation/e;->a(Z)I

    .line 6
    move-result v0

    .line 7
    .line 8
    mul-int/lit8 v0, v0, 0x1f

    .line 9
    .line 10
    iget-boolean v1, p0, Lcom/transsion/version/update/RemoteVersionInfo;->forceUpdate:Z

    .line 11
    .line 12
    .line 13
    invoke-static {v1}, Landroidx/compose/foundation/e;->a(Z)I

    .line 14
    move-result v1

    .line 15
    add-int/2addr v0, v1

    .line 16
    .line 17
    mul-int/lit8 v0, v0, 0x1f

    .line 18
    .line 19
    iget-object v1, p0, Lcom/transsion/version/update/RemoteVersionInfo;->patchUrl:Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 23
    move-result v1

    .line 24
    add-int/2addr v0, v1

    .line 25
    .line 26
    mul-int/lit8 v0, v0, 0x1f

    .line 27
    .line 28
    iget-object v1, p0, Lcom/transsion/version/update/RemoteVersionInfo;->patchMd5:Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 32
    move-result v1

    .line 33
    add-int/2addr v0, v1

    .line 34
    .line 35
    mul-int/lit8 v0, v0, 0x1f

    .line 36
    .line 37
    iget-wide v1, p0, Lcom/transsion/version/update/RemoteVersionInfo;->patchSize:J

    .line 38
    .line 39
    .line 40
    invoke-static {v1, v2}, Landroidx/collection/s;->a(J)I

    .line 41
    move-result v1

    .line 42
    add-int/2addr v0, v1

    .line 43
    .line 44
    mul-int/lit8 v0, v0, 0x1f

    .line 45
    .line 46
    iget-object v1, p0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgUrl:Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 50
    move-result v1

    .line 51
    add-int/2addr v0, v1

    .line 52
    .line 53
    mul-int/lit8 v0, v0, 0x1f

    .line 54
    .line 55
    iget-wide v1, p0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgVersionCode:J

    .line 56
    .line 57
    .line 58
    invoke-static {v1, v2}, Landroidx/collection/s;->a(J)I

    .line 59
    move-result v1

    .line 60
    add-int/2addr v0, v1

    .line 61
    .line 62
    mul-int/lit8 v0, v0, 0x1f

    .line 63
    .line 64
    iget-object v1, p0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgMd5:Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 68
    move-result v1

    .line 69
    add-int/2addr v0, v1

    .line 70
    .line 71
    mul-int/lit8 v0, v0, 0x1f

    .line 72
    .line 73
    iget-wide v1, p0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgSize:J

    .line 74
    .line 75
    .line 76
    invoke-static {v1, v2}, Landroidx/collection/s;->a(J)I

    .line 77
    move-result v1

    .line 78
    add-int/2addr v0, v1

    .line 79
    .line 80
    mul-int/lit8 v0, v0, 0x1f

    .line 81
    .line 82
    iget-object v1, p0, Lcom/transsion/version/update/RemoteVersionInfo;->updateType:Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 86
    move-result v1

    .line 87
    add-int/2addr v0, v1

    .line 88
    .line 89
    mul-int/lit8 v0, v0, 0x1f

    .line 90
    .line 91
    iget-object v1, p0, Lcom/transsion/version/update/RemoteVersionInfo;->appStoreUrl:Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 95
    move-result v1

    .line 96
    add-int/2addr v0, v1

    .line 97
    .line 98
    mul-int/lit8 v0, v0, 0x1f

    .line 99
    .line 100
    iget-object v1, p0, Lcom/transsion/version/update/RemoteVersionInfo;->webDownloadUrl:Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 104
    move-result v1

    .line 105
    add-int/2addr v0, v1

    .line 106
    .line 107
    mul-int/lit8 v0, v0, 0x1f

    .line 108
    .line 109
    iget-object v1, p0, Lcom/transsion/version/update/RemoteVersionInfo;->noticeConfig:Lcom/transsion/version/update/NoticeConfig;

    .line 110
    .line 111
    if-nez v1, :cond_0

    .line 112
    const/4 v1, 0x0

    .line 113
    goto :goto_0

    .line 114
    .line 115
    .line 116
    :cond_0
    invoke-virtual {v1}, Lcom/transsion/version/update/NoticeConfig;->hashCode()I

    .line 117
    move-result v1

    .line 118
    :goto_0
    add-int/2addr v0, v1

    .line 119
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 18

    .line 1
    .line 2
    move-object/from16 v0, p0

    .line 3
    .line 4
    iget-boolean v1, v0, Lcom/transsion/version/update/RemoteVersionInfo;->hasUpdate:Z

    .line 5
    .line 6
    iget-boolean v2, v0, Lcom/transsion/version/update/RemoteVersionInfo;->forceUpdate:Z

    .line 7
    .line 8
    iget-object v3, v0, Lcom/transsion/version/update/RemoteVersionInfo;->patchUrl:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v4, v0, Lcom/transsion/version/update/RemoteVersionInfo;->patchMd5:Ljava/lang/String;

    .line 11
    .line 12
    iget-wide v5, v0, Lcom/transsion/version/update/RemoteVersionInfo;->patchSize:J

    .line 13
    .line 14
    iget-object v7, v0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgUrl:Ljava/lang/String;

    .line 15
    .line 16
    iget-wide v8, v0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgVersionCode:J

    .line 17
    .line 18
    iget-object v10, v0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgMd5:Ljava/lang/String;

    .line 19
    .line 20
    iget-wide v11, v0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgSize:J

    .line 21
    .line 22
    iget-object v13, v0, Lcom/transsion/version/update/RemoteVersionInfo;->updateType:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v14, v0, Lcom/transsion/version/update/RemoteVersionInfo;->appStoreUrl:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v15, v0, Lcom/transsion/version/update/RemoteVersionInfo;->webDownloadUrl:Ljava/lang/String;

    .line 27
    .line 28
    move-object/from16 v16, v15

    .line 29
    .line 30
    iget-object v15, v0, Lcom/transsion/version/update/RemoteVersionInfo;->noticeConfig:Lcom/transsion/version/update/NoticeConfig;

    .line 31
    .line 32
    new-instance v0, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    move-object/from16 v17, v15

    .line 38
    .line 39
    const-string v15, "RemoteVersionInfo(hasUpdate="

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    const-string v1, ", forceUpdate="

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    const-string v1, ", patchUrl="

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    const-string v1, ", patchMd5="

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    const-string v1, ", patchSize="

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    const-string v1, ", installPkgUrl="

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    const-string v1, ", installPkgVersionCode="

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    const-string v1, ", installPkgMd5="

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    const-string v1, ", installPkgSize="

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    const-string v1, ", updateType="

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    const-string v1, ", appStoreUrl="

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    const-string v1, ", webDownloadUrl="

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    move-object/from16 v1, v16

    .line 133
    .line 134
    .line 135
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    const-string v1, ", noticeConfig="

    .line 138
    .line 139
    .line 140
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    move-object/from16 v1, v17

    .line 143
    .line 144
    .line 145
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    const-string v1, ")"

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    move-result-object v0

    .line 155
    return-object v0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 2

    .line 1
    .line 2
    const-string v0, "dest"

    .line 3
    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->hasUpdate:Z

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 11
    .line 12
    iget-boolean v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->forceUpdate:Z

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 16
    .line 17
    iget-object v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->patchUrl:Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 21
    .line 22
    iget-object v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->patchMd5:Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 26
    .line 27
    iget-wide v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->patchSize:J

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 31
    .line 32
    iget-object v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgUrl:Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 36
    .line 37
    iget-wide v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgVersionCode:J

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 41
    .line 42
    iget-object v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgMd5:Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 46
    .line 47
    iget-wide v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->installPkgSize:J

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 51
    .line 52
    iget-object v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->updateType:Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 56
    .line 57
    iget-object v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->appStoreUrl:Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 61
    .line 62
    iget-object v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->webDownloadUrl:Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 66
    .line 67
    iget-object v0, p0, Lcom/transsion/version/update/RemoteVersionInfo;->noticeConfig:Lcom/transsion/version/update/NoticeConfig;

    .line 68
    .line 69
    if-nez v0, :cond_0

    .line 70
    const/4 p2, 0x0

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 74
    goto :goto_0

    .line 75
    :cond_0
    const/4 v1, 0x1

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, p1, p2}, Lcom/transsion/version/update/NoticeConfig;->writeToParcel(Landroid/os/Parcel;I)V

    .line 82
    :goto_0
    return-void
.end method
