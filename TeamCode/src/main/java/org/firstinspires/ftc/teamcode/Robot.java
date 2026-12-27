package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.command.Scheduler;
import org.firstinspires.ftc.teamcode.event.EventBus;
import org.firstinspires.ftc.teamcode.event.ExceptionPolicy;
import org.firstinspires.ftc.teamcode.input.GamepadManager;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystem.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystem.Pinpoint;
import org.firstinspires.ftc.teamcode.subsystem.Shooter;
import org.firstinspires.ftc.teamcode.subsystem.Intake;
import org.firstinspires.ftc.teamcode.subsystem.Subsystem;
import org.firstinspires.ftc.teamcode.subsystem.Transfer;
import org.firstinspires.ftc.teamcode.util.LogPolicy;
import org.firstinspires.ftc.teamcode.util.Logger;
import org.firstinspires.ftc.teamcode.util.PoseSaver;

import java.util.ArrayList;
import java.util.List;

public class Robot {
    List<Subsystem> subsystem = new ArrayList<>();
    public final Scheduler scheduler;
    public final DriveTrain dt;
    public final Pinpoint pp;
    public Follower follower;
    public final Shooter sh;
    public final Transfer tr;
    public final Intake in;
    public final GamepadManager gamepad1;
    public final GamepadManager gamepad2;
    public final EventBus eventBus;
    public final Logger logger;
    public final PoseSaver saver;
    Coordinator coordinator;

    public Robot(HardwareMap hardwareMap, Gamepad rawGamepad1, Gamepad rawGamepad2, LogPolicy policy) {
        logger = new Logger();
        saver = new PoseSaver("pospos");
        follower = Constants.create(hardwareMap);
        eventBus = new EventBus(logger, policy);
        gamepad1 = new GamepadManager(rawGamepad1);
        gamepad2 = new GamepadManager(rawGamepad2);
        scheduler = new Scheduler(logger, policy);
        dt = new DriveTrain(hardwareMap, eventBus);
        pp = new Pinpoint(hardwareMap);
        sh = new Shooter(hardwareMap, eventBus);
        in = new Intake(hardwareMap, eventBus);
        tr = new Transfer(hardwareMap, eventBus);
        subsystem.add(tr);
        subsystem.add(dt);
        subsystem.add(sh);
        subsystem.add(in);
        subsystem.add(pp);
        coordinator = new Coordinator(eventBus, this);
    }

    public void updateInput() {
        gamepad1.update();
        gamepad2.update();
    }

    public void update() {
        scheduler.run();
        eventBus.dispatchPending();
        for (Subsystem sub : subsystem) {
            sub.update();
        }
    }

    public void init() {
        for (Subsystem sub : subsystem) {
            sub.init();
        }
    }

    public void stop() {
        scheduler.cancelAll();
        for (Subsystem sub : subsystem) {
            sub.stop();
        }
        eventBus.clear();
        logger.close();
    }
}
