package org.firstinspires.ftc.teamcode;
import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import static com.pedropathing.api.Paths.line;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.Shooter;

@Autonomous(name ="Red Shoot Auto W/ Garden", preselectTeleOp ="BiobuzzTeleop" )
public class RedScoringAuto extends OpMode {
    private Shooter shooter;
    private Follower follower;
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(58.6728, 8.8506, 90);
    private final Pose path1 = poseFactory.of(58.6347, 13.9923, 90);
    private final Pose point2 = poseFactory.of(8.5095, 8.1345, 180);
    private final Pose point2Control1 = poseFactory.of(58.3218, 7.5044, 0);
    private final Pose point3Start = poseFactory.of(8.5095, 8.1345, 180);
    private final Pose point3 = poseFactory.of(58.8832, 129.1502, 270);
    private final Pose point3Control1 = poseFactory.of(48.0562, 35.9352, 0);
    private final Pose point3Control2 = poseFactory.of(4.4977, 110.8973, 0);
    private final Pose point4Start = poseFactory.of(58.8832, 129.1502, 270);
    private final Pose point4 = poseFactory.of(10.6256, 109.6372, 0);

    public Path path1() {
        return Paths.line(start, path1).constant(path1);
    }

    public Path path2() {
        return Paths.curve(path1, point2Control1, point2).constant(point2);
    }

    public Path path3() {
        return Paths.curve(point3Start, point3Control1, point3Control2, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return Paths.line(point4Start, point4).linear(point4Start, point4);
    }
//change autoRoutine to add each path in order
    private Command autoRoutine() {
        return sequential(
                follow(follower, path1()),
                shooter.shootCommand(10),
                // Add mechanism commands here.
                follow(follower, path2()),
                follow(follower, path3()),
                follow(follower, path4())
        );
    }

    @Override
    public void init() {
        shooter = new Shooter(hardwareMap);
        Scheduler.reset();

        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();
    }

    @Override
    public void start()
    {
        schedule(autoRoutine());
        shooter.startFlywheel();
    }

    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();
        // add your other methods needed in the loop here

        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        telemetry.addData("Follower Mode", follower.mode());
        telemetry.update();
    }
}
