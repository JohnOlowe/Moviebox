.class public final LX/2097;
.super Ljava/lang/Object;


# static fields
.field private static volatile active:Z

.field private static volatile dispatchCompletedAt:J

.field private static volatile dispatchFailedAt:J

.field private static volatile dispatchSequence:J

.field private static volatile dispatchStartedAt:J

.field private static volatile failureCount:J

.field private static volatile lastActivityId:I

.field private static volatile lastDispatchTime:J

.field private static volatile lastModule:I

.field private static volatile ownerThreadId:J

.field private static volatile skippedCount:J

.field private static volatile successCount:J


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x60

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    return-void
.end method

.method public constructor <init>()V
    .locals 51

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static native beginDispatch()V
.end method

.method public static native cons()V
.end method

.method public static native coso()J
.end method

.method public static native csno()J
.end method

.method public static native dispatch(Landroid/app/Activity;)V
.end method

.method public static synchronized native dispatchNow(Landroid/app/Activity;)Z
.end method

.method private static native duplicate(Landroid/app/Activity;)Z
.end method

.method private static native finishFailure()V
.end method

.method private static native finishSuccess()V
.end method

.method private static native markModule(I)V
.end method

.method private static native markSkipped()V
.end method

.method public static native ncoo()V
.end method

.method public static native ncso()V
.end method

.method public static native nnsn()I
.end method

.method public static native nsoc()V
.end method

.method public static native ocon(Ljava/lang/Object;)Z
.end method

.method public static native onoc()J
.end method

.method public static native osoo()Z
.end method

.method public static native scno()J
.end method

.method public static native socn()Z
.end method

.method public static native sooc()J
.end method

.method public static native soso(I)V
.end method

.method public static native ssos()J
.end method

.method private static native staleActive()Z
.end method

.method public static native usable(Landroid/app/Activity;)Z
.end method
