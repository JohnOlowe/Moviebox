.class final LX/2056;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private final skipButton:Landroid/widget/Button;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x2e

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    return-void
.end method

.method constructor <init>(Landroid/widget/Button;)V
    .locals 51

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2056;->skipButton:Landroid/widget/Button;

    return-void
.end method

.method public static native socn(Ljava/lang/Object;)Landroid/widget/Button;
.end method


# virtual methods
.method public native run()V
.end method
